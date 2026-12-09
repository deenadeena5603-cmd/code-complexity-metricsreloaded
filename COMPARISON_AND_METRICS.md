# Tool Comparison, Merits/Demerits & Metric Results

Extracted from **SWE2020 - Software Metrics Final Review** (*Measuring Code Complexity Using MetricsReloaded*).

---

## 1. Comparison: MetricsReloaded vs. Radon vs. SonarQube

| Feature / Aspect | MetricsReloaded | Radon | SonarQube |
|---|---|---|---|
| **Primary Language Focus** | Java and object-oriented languages | Python | Multi-language (Java, Python, JavaScript, etc.) |
| **IDE Integration** | Fully integrated with IntelliJ IDEA | Command-line only; no IDE integration | Separate server with IDE plugins (limited in-IDE) |
| **Metrics Coverage** | Extensive Java metrics (complexity, cohesion, coupling, LOC) | Basic metrics (cyclomatic complexity, maintainability, Halstead) | Broad (complexity, duplication, security, coverage) |
| **Object-Oriented Metrics** | Yes (Coupling, Cohesion, Inheritance Depth, WMC) | Limited | Yes, but less Java-focused |
| **Setup Complexity** | Easy (plugin installation in IntelliJ) | Simple (install and run from CLI) | Moderate to High (requires server setup) |
| **Real-Time Feedback** | Yes, within IntelliJ IDEA | No | No (feedback usually after commit) |
| **Customization of Metrics** | High (customizable profiles within IntelliJ) | Limited | High (custom rules with admin configuration) |
| **Usability for Small Projects** | Excellent (lightweight, direct in IDE) | Good (quick CLI results) | Moderate (overhead may be high for small projects) |
| **Enterprise Suitability** | Suitable for individual/small teams | Limited | Excellent (robust reporting, CI/CD integration) |
| **Cohesion & Coupling Analysis** | Yes, with dedicated metrics | No | Yes |
| **Security Analysis** | No | No | Yes (detects security vulnerabilities) |
| **Cost** | Free as IntelliJ plugin | Free (open source) | Free (Community); Paid (Enterprise features) |
| **Best For** | Java developers in IntelliJ wanting real-time analysis | Python developers needing quick CLI metrics | Enterprise teams, multi-language, CI/CD pipelines |

---

## 2. Merits & Demerits of MetricsReloaded

### Merits
1. Comprehensive metrics suite (`CogC`, `ev(G)`, `iv(G)`, `v(G)`, Halstead, OO metrics).
2. Seamless IntelliJ IDEA integration with real-time feedback.
3. Focus on readability and maintainability via Cognitive Complexity.
4. Customizable metric profiles and detailed drill-down reports (method → project).
5. Scales well across large multi-module Java codebases.

### Demerits
1. Tied to IntelliJ IDEA (not available in other IDEs).
2. Steep learning curve for developers unfamiliar with formal complexity metrics.
3. Heavy analyses on very large projects can slow down the IDE.
4. No built-in CI/CD pipeline or cross-platform CLI support.
5. Primarily tailored to OOP languages (less suited for procedural/functional code).

---

## 3. Observed Radon Output on `python/calci.py`

- **Cyclomatic Complexity (`radon cc calci.py`):** `F 2:0 fibonacci - A`
- **Maintainability Index (`radon mi calci.py`):** `calci.py - A`
- **Halstead Metrics (`radon hal calci.py`):**
  - `h1: 2`, `h2: 5`, `N1: 3`, `N2: 6`
  - `vocabulary: 7`, `length: 9`, `calculated_length: 13.6096`
  - `volume: 25.2662`, `difficulty: 1.2`, `effort: 30.3194`
  - `time: 1.6844`, `bugs: 0.00842`
