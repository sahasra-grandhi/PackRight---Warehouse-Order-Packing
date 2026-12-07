README.md

Project Title: PackRight: Warehouse Order Packing

Team Members:
1. 2620030611 - Nagasai Sahasra G
2. 2620030219 - A. Akshitha Goud

Supervisor's Name: Rakesh K

Abstract: PackRight: Warehouse Order Packing is a console-based Java application that models how fulfilment centres pack orders into boxes and allocate loads to trucks under tight deadlines using foundational DSA concepts from Modules 1 to 3. In this project, we will take order details, item weights or counts, deadlines, and box or truck capacities via Scanner input, store them using primitive types, arrays, and strings, and simulate packing and dispatch decisions. We chose this project because warehouse order packing naturally connects classroom DSA with real-world logistics where slow code causes missed dispatch windows. Following a brute-force-to-optimised mindset with worst-case Big-O time and space analysis and input-size feasibility checks, we will use prefix sums for fast range weight queries, sliding windows for contiguous order batches, hashing/counting for item frequencies and lookups, recursion with memoisation/DP to avoid redundant sub-problem work, and search on answer to find feasible capacity thresholds under deadlines. This helps warehouse staff, students, and logistics learners see how clean algorithmic choices speed up packing plans, prevent capacity overloads, and meet delivery deadlines reliably.
Current Phase Status: Phase 1 / Review-1.

Project Structure:
PackRight-Warehouse-Order-Packing | README.md | src | PackRight.java | docs | data | results | reports

Execution Instructions:
javac PackRight.java
java PackRight

Git Commands:
- git init
- git add .
- git commit -m "Initial commit for PackRight: Warehouse Order Packing"
- git branch -M main
- git remote add origin <https://github.com/sahasra-grandhi/PackRight---Warehouse-Order-Packing>
- git push -u origin main
