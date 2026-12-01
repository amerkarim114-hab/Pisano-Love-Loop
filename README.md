# Pisano Love Loop

Fibonacci numbers repeat in a loop when you keep only the remainder; this finds the loop length.

An endless HTML5 canvas page (JavaScript): it keeps cycling through examples by itself, accepts your own input, saves it in localStorage, and pauses when the tab is hidden. `?warm=N` pre-runs N frames.

The algorithm is written once and shipped in five languages in `code/` (Python, C++, Go, Java, JavaScript). `bash code/run_all.sh` runs all five and checks that they print identical output. GitHub Actions runs the same check on every push.

## What the algorithm does
Generates Fibonacci numbers modulo m until the pair (0,1) appears again. The number of steps is the Pisano period. The program prints the periods for m = 2..13 and the sequence for your m.

Built with JavaScript, HTML5 Canvas, Python, C++, Go, Java, GitHub Actions. Author: Amer Karim.
