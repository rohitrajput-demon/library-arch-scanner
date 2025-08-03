# Library Architecture Scanner - Java CLI Tool

[![GitHub Repo](https://img.shields.io/badge/GitHub-rohitrajput--demon%2Flibrary--arch--scanner-blue?logo=github)](https://github.com/rohitrajput-demon/library-arch-scanner)

## 📌 Overview
This Java command-line utility scans a specified directory for native shared libraries (`.so` files) and detects their target architecture by reading the ELF headers. It supports classification into the following ABI categories:

- `armeabi-v7a`
- `arm64-v8a`
- `x86`
- `x86-64`
- `mips`

This tool is useful for Android developers or build engineers who need to verify native dependencies across different ABIs.

---

## 🛠 Technologies Used
- Java (Standard Edition)
- File I/O, Binary Parsing (no external dependencies)

---

## 📂 Project Structure
```
.
├── LibraryArchScanner.java     # Main utility
├── README.md                   # Documentation
├── run.sh                      # Shell script to compile and run
```

---

## 🚀 How to Compile and Run

### 1. Compile:
```bash
javac LibraryArchScanner.java
```

### 2. Run:
```bash
java LibraryArchScanner /path/to/folder
```

Example:
```bash
java LibraryArchScanner ./sample_libs
```

---

## 📤 Sample Output
```
Total number of libraries: 6

File                    ArchType
====                    ========
libanw.14.so            armeabi-v7a
libudev.so              armeabi-v7a
libanw.18.so            x86
libiomx.13.so           mips
libARMClientService_arm64-v8a.so  arm64-v8a
libjniloader.so         x86-64
```

---

## 🧪 Notes & Assumptions
- Only `.so` files are processed
- ELF validation is done using the magic number (0x7F, 'E', 'L', 'F')
- `e_machine` value is parsed to detect architecture
- Non-ELF or unreadable files are safely ignored

---

## ⚠️ Constraints Followed
- No use of system/exec commands
- No JNI or NDK
- No third-party libraries
- Works in Linux or Android terminals (e.g., Termux)

---

## 👨‍💻 Author
Rohit Pardeshi  
(Prepared for the BlueStacks Android Developer Assessment)

