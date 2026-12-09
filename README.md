# Measuring Code Complexity Using MetricsReloaded

[![Course](https://img.shields.io/badge/VIT-SWE2020%20Software%20Metrics-blue.svg)](#team--guidance)
[![Semester](https://img.shields.io/badge/Semester-Winter%202024--25-purple.svg)](#team--guidance)
[![Java](https://img.shields.io/badge/Java-JDK%2017%2B-orange.svg)](#how-to-compile--run)
[![Python](https://img.shields.io/badge/Python-Radon%206.0%2B-green.svg)](#how-to-compile--run)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

An evaluation and implementation study on **software complexity and quality metrics** using **MetricsReloaded** (IntelliJ IDEA), **Radon** (Python CLI), and a custom **Java Swing Metrics Analyzer**, applied to an AI-driven Educational System codebase.

Developed as the **Final Review** project for **SWE2020 - Software Metrics** (Winter Semester 2024–25, Slot `B1`) at **Vellore Institute of Technology (VIT)**, School of Computer Science Engineering and Information Systems.

---

## Table of Contents

- [Project Overview](#project-overview)
- [Included Source Code](#included-source-code)
- [MetricsReloaded Metrics Covered](#metricsreloaded-metrics-covered)
- [Tool Comparison Summary](#tool-comparison-summary)
- [Documentation & Reports](#documentation--reports)
- [How to Compile & Run](#how-to-compile--run)
- [Repository Structure](#repository-structure)
- [Team & Guidance](#team--guidance)

---

## Project Overview

AI-driven educational platforms (personalized learning paths, automated grading, adaptive quizzes, and student analytics) require strong maintainability, scalability, and code quality over time. This project:
1. Implements **`EducationSystem.java`** (8 modular educational features) and evaluates it in IntelliJ IDEA using **MetricsReloaded** across **Method, Class, Package, Module, and Project** levels.
2. Builds **`MetricsAnalyzer.java`**, a standalone Java Swing GUI tool inspired by MetricsReloaded that analyzes `.java` files for classes, methods, LOC, fields, cyclomatic complexity, `CogC`, `ev(G)`, `iv(G)`, `v(G)`, and code smells.
3. Benchmarks Python code complexity, Maintainability Index, and Halstead metrics using **Radon** on `python/calci.py`, and compares **MetricsReloaded vs. Radon vs. SonarQube**.

---

## Included Source Code

| Component | Path | Description |
|---|---|---|
| **AI Education System (Java)** | [`java/src/EducationSystem.java`](java/src/EducationSystem.java) | 8-module Java application evaluated in MetricsReloaded (grading, learning paths, analytics, feedback, recommendations, scheduling, adaptive quiz, engagement) |
| **Java Metrics Analyzer GUI** | [`java/src/MetricsAnalyzer.java`](java/src/MetricsAnalyzer.java) | Swing GUI (`JTable` + `JFileChooser`) analyzing `.java` source metrics and code smells |
| **Python Radon Benchmark** | [`python/calci.py`](python/calci.py) | Fibonacci generator analyzed with `radon cc`, `radon mi`, and `radon hal` |
| **Automated Java Tests** | [`java/test/TestMetricsAndEducation.java`](java/test/TestMetricsAndEducation.java) | Verification suite for `EducationSystem` and `MetricsAnalyzer` metrics logic |

---

## MetricsReloaded Metrics Covered

- **Method Metrics:** Cognitive Complexity (`CogC`), Essential Complexity (`ev(G)`), Module Design Complexity (`iv(G)`), Cyclomatic Complexity (`v(G)`), Lines of Code (`LOC`), Non-Commenting LOC (`NCLOC`), Halstead metrics (`N`, `n`, `V`, `D`, `E`).
- **Class Metrics:** `WMC`, `RFC`, `LCOM`, `CBO`, `DIT`, `NOC`, `LOC`.
- **Package, Module & Project Metrics:** `A`, `Ca`, `Ce`, `I`, `D`, `COM_RAT`, `TEST_RAT`, `v(G)avg`, `v(G)tot`, `MHF`, `MIF`, `CF`.

---

## Tool Comparison Summary

| Aspect | MetricsReloaded | Radon | SonarQube |
|---|---|---|---|
| **Language Focus** | Java & JVM OOP languages | Python | Multi-language |
| **Integration** | IntelliJ IDEA plugin | CLI only | Separate server + CI/CD & IDE plugins |
| **Real-Time IDE Feedback** | Yes | No | Limited (typically post-commit) |
| **OO Metrics (LCOM, CBO, WMC)** | Yes | Limited | Yes (less Java-specific) |
| **Security Vulnerability Scan** | No | No | Yes |

Full 13-point comparison, merits/demerits, and sample Radon outputs are in [`docs/COMPARISON_AND_METRICS.md`](docs/COMPARISON_AND_METRICS.md).

---

## Documentation & Reports

| Document | Path |
|---|---|
| **Full Final Review Report (PDF, 37 Pages)** | [`docs/SWE2020_MetricsReloaded_Final_Review.pdf`](docs/SWE2020_MetricsReloaded_Final_Review.pdf) |
| **Tool Comparison, Merits/Demerits & Outputs** | [`docs/COMPARISON_AND_METRICS.md`](docs/COMPARISON_AND_METRICS.md) |
| **19-Paper Literature Survey & References** | [`docs/LITERATURE_SURVEY.md`](docs/LITERATURE_SURVEY.md) |

---

## How to Compile & Run

### 1. Compile and Run Java Programs (JDK 17+ / 21)
```bash
# Compile all Java files
javac -d java/out java/src/EducationSystem.java java/src/MetricsAnalyzer.java java/test/TestMetricsAndEducation.java

# Run automated verification tests
java -cp java/out TestMetricsAndEducation

# Run interactive EducationSystem console app
java -cp java/out EducationSystem

# Launch the Swing MetricsAnalyzer GUI
java -cp java/out MetricsAnalyzer
```

### 2. Run Python & Radon Complexity Analysis
```bash
python python/calci.py

pip install -r python/requirements.txt
radon cc python/calci.py -s
radon mi python/calci.py -s
radon hal python/calci.py
```

---

## Repository Structure

```text
.
├── README.md
├── LICENSE
├── .gitignore
├── docs/
│   ├── COMPARISON_AND_METRICS.md                  # MetricsReloaded vs Radon vs SonarQube
│   ├── LITERATURE_SURVEY.md                       # 19 surveyed papers & references
│   └── SWE2020_MetricsReloaded_Final_Review.pdf   # Final review report (37 pages)
├── java/
│   ├── src/
│   │   ├── EducationSystem.java                   # 8-module Java education system
│   │   └── MetricsAnalyzer.java                   # Swing static metrics analyzer GUI
│   └── test/
│       └── TestMetricsAndEducation.java           # Unit tests for Java modules
└── python/
    ├── calci.py                                   # Fibonacci code analyzed with Radon
    └── requirements.txt
```

---

## Team & Guidance

**Vellore Institute of Technology (VIT)** — School of Computer Science Engineering and Information Systems
Course: **SWE2020 - Software Metrics** (2024–2025) | Winter Semester 2024–25 | Slot: `B1`

| S.No | Name | Registration Number |
|---|---|---|
| 1 | **Daniel** | `22MIS0500` |
| 2 | **Deena Dayalan V** | `22MIS0445` |
| 3 | **Rohan** | `22MIS0466` |

**Faculty:** Prof. Deenadayalan T
