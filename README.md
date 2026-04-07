# Java Fractal Playground

A simple Java application for generating and exploring different types of fractals interactively.

## Preview

### Fractal Tree
![Tree](tree.png)

### Mandelbrot Set
![Mandelbrot](Mandelbrot.png)

### Julia Set
![Julia](Julia.png)

---

## 🎯 Overview

This project provides a graphical interface to generate and explore three types of fractals:
- **Fractal Tree** - A recursive tree structure
- **Mandelbrot Set** - The classic Mandelbrot fractal
- **Julia Set** - Julia sets with adjustable parameters

---

## ✨ Features

- **Interactive GUI** - Switch between fractal types in real-time
- **Adjustable Parameters** - Modify iteration depth, zoom level, and position
- **Real-time Rendering** - See fractals generate progressively
- **Multi-threaded** - Uses parallel processing for faster rendering
- **Cancel Operation** - Stop long-running renders anytime

---

## 🚀 Getting Started

### Prerequisites
- Java 8 or higher
- Any Java IDE (Eclipse, IntelliJ, VS Code) or command line

### Running the Application

**Option 1: Using FractalAppExt (Full Application)**
```
javac FractalAppExt.java
java FractalAppExt
```

**Option 2: Using FractalTree (Simple Tree Demo)**
```
javac FractalTree.java
java FractalTree
```

---

## 📁 Project Structure

```
java-fractal-playground/
│
├── FractalAppExt.java          # Main application with GUI and all fractal types
├── FractalTree.java            # Simple fractal tree demonstration
├── tree.png                    # Fractal tree screenshot
├── Mandelbrot.png              # Mandelbrot set screenshot
├── Julia.png                   # Julia set screenshot
├── README.md
└── .gitignore
```

---

## 🎮 How to Use

### FractalAppExt Controls

| Control | Description |
|---------|-------------|
| **Fractal Type** | Choose between Tree, Mandelbrot, or Julia |
| **Iter/Depth** | Iteration count (Mandelbrot/Julia) or recursion depth (Tree) |
| **Julia c (re, im)** | Complex constant for Julia sets |
| **Tree angle** | Branching angle for fractal tree |
| **View scale** | Zoom level |
| **Center (x, y)** | Pan the view |
| **Generate** | Start rendering |
| **Cancel** | Stop current render |

### Parameters for Different Fractals

**Fractal Tree**
- Depth: 8-15 (higher = more branches)
- Angle: 15-30 degrees
- Scale: 0.6-0.9

**Mandelbrot Set**
- Iterations: 100-1000
- Start view: Center (-0.5, 0), Scale 3.0

**Julia Set**
- Iterations: 100-1000
- Try c = (-0.8, 0.156) for classic Julia

---

## 🧪 Example Usage

**Create a fractal tree:**
1. Select "TREE" from dropdown
2. Set Depth to 12
3. Set Angle to 22
4. Click Generate

**Explore Mandelbrot:**
1. Select "MANDELBROT"
2. Set Iterations to 500
3. Click Generate
4. Zoom in by reducing Scale (e.g., 0.5)

---

## ⚙️ Technical Details

- **Multi-threaded rendering** using ExecutorService
- **Progressive display** with BlockingQueue for real-time updates
- **Smooth color mapping** using HSB color space
- **Cancellation support** via AtomicBoolean flags

---

## 📝 Notes

- The `FractalTree.java` file is a simpler standalone version
- `FractalAppExt.java` contains the complete application with GUI
- For best performance, iteration counts between 100-1000 are recommended

---

## 🤝 Contributing

Feel free to experiment with the code, add new fractal types, or improve the rendering algorithms!

---

## Author

**Jafar Hasanli**
ELTE – Computer Science