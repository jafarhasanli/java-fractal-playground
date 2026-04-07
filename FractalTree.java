import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class FractalTree extends Canvas {
    private static boolean slowMode;

    private volatile boolean running = true;
    private final AtomicInteger tasks = new AtomicInteger(1);
    private final BlockingQueue<LineInfo> drawQueue = new ArrayBlockingQueue<>(1024);
    private final ExecutorService executor = Executors.newFixedThreadPool(128);
    private final List<LineInfo> lines = new ArrayList<>();

    record LineInfo(int x1, int y1, int x2, int y2, Color color) {}

    public void makeFractalTree(int x, int y, int angle, int height) {
        if (slowMode) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
                return;
            }
        }

        if (height == 0) {
            return;
        }

        int x2 = x + (int) (Math.cos(Math.toRadians(angle)) * height * 8);
        int y2 = y + (int) (Math.sin(Math.toRadians(angle)) * height * 8);

        try {
            drawQueue.put(new LineInfo(x, y, x2, y2, height < 5 ? Color.GREEN : Color.BLACK));
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
            return;
        }

        tasks.incrementAndGet();
        executor.submit(() -> {
            try {
                makeFractalTree(x2, y2, angle - 20, height - 1);
            } finally {
                if (tasks.decrementAndGet() == 0) {
                    synchronized (FractalTree.this) {
                        FractalTree.this.notifyAll();
                    }
                }
            }
        });

        makeFractalTree(x2, y2, angle + 20, height - 1);
    }

    @Override
    public void paint(Graphics g) {
        if (!running) {
            synchronized (lines) {
                for (LineInfo line : lines) {
                    g.setColor(line.color());
                    g.drawLine(line.x1(), line.y1(), line.x2(), line.y2());
                }
            }
            return;
        }

        try {
            while (running) {
                LineInfo line = drawQueue.poll(50, TimeUnit.MILLISECONDS);
                if (line != null) {
                    g.setColor(line.color());
                    g.drawLine(line.x1(), line.y1(), line.x2(), line.y2());
                    synchronized (lines) {
                        lines.add(line);
                    }
                }
            }
        } catch (InterruptedException ie) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        slowMode = args.length != 0 && Boolean.parseBoolean(args[0]);
        slowMode = true;

        FractalTree tree = new FractalTree();
        JFrame frame = new JFrame("Fractal Tree");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.add(tree);
        frame.setVisible(true);

        tree.executor.submit(() -> {
            try {
                tree.makeFractalTree(390, 480, -90, 10);
            } finally {
                if (tree.tasks.decrementAndGet() == 0) {
                    synchronized (tree) {
                        tree.notifyAll();
                    }
                }
            }
        });

        synchronized (tree) {
            while (tree.tasks.get() > 0) {
                tree.wait();
            }
        }

        while (!tree.drawQueue.isEmpty()) {
            Thread.sleep(100);
        }

        tree.running = false;
        tree.executor.shutdown();
        System.out.println("Main has finished");
    }
}