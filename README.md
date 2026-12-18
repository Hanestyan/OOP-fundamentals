# Java OOP Fundamentals

A collection of Java programming exercises, Object-Oriented Programming (OOP) concepts, and mini-projects organized by topic.

## Repository Structure

| Folder | Topic | Description |
| :--- | :--- | :--- |
| `00_Java_Basics` | Java Fundamentals | Arrays, basic programs, control flow (`if/else`, `switch`, loops), and `String` manipulation. |
| `01_Class_Object_Encapsulation` | Classes, Objects & Encapsulation | Introductory OOP exercises covering constructors, methods, access modifiers, and domain models (e.g., `Buku`, `Kalender`, `Perbankan_v1`, `Segiempat_Shape`, `Tabungan_Latihan`). |
| `02_Inheritance` | Inheritance | Single/multilevel inheritance, `super` keyword, method overriding, and class hierarchies (e.g., `Dosen_Orang`, `Kendaraan_Hierarchy`, `Pegawai_Inheritance`, `Perbankan_Inheritance`). |
| `03_Polymorphism` | Polymorphism | Method overloading (`Overloading`) and runtime polymorphism exercises (`Polymorphism_Exercises`). |
| `04_Abstraction_Interface` | Abstraction & Interfaces | Abstract classes, interfaces, and applied case studies (`Abstract_And_Interface_Exercises`, `Layanan_Perjalanan`, `Pemesanan_Pengiriman`). |
| `05_Projects` | Projects & Notes | Larger OOP projects (`Bioskop_UTS`, `PowerHop` EV fleet & battery-swap system with UML diagram) and practice notes (`Notes_And_Misc`). |

## Modules Overview

### `00_Java_Basics`
- `Arrays/` — 1D/2D arrays, array copying, searching, and student score exercises.
- `Basic_Programs/` — Leap year, prime check, Fibonacci, factorial, cube area, and CLI arguments.
- `Control_Flow/` — `for`, `while`, `switch`, `break`, and `continue` examples.
- `Strings/` — String comparison, concatenation, character counting, and replacement.

### `01_Class_Object_Encapsulation`
- `Buku/`, `Class1/`, `Kalender/`, `Kendaraan_Mobil/`, `Konversi_Suhu/`, `Location/`, `Perbankan_v1/`, `Segiempat_Shape/`, `Siswa/`, `Tabungan_Latihan/`

### `02_Inheritance`
- `Base_Sup_Over/`, `Class_XYZ/`, `Dosen_Orang/`, `Katak_Kecebong/`, `Kendaraan_Hierarchy/`, `Parent_Child/`, `Pegawai_Inheritance/`, `Perbankan_Inheritance/`, `Perkuliahan/`

### `03_Polymorphism`
- `Overloading/`
- `Polymorphism_Exercises/`

### `04_Abstraction_Interface`
- `Abstract_And_Interface_Exercises/`
- `Layanan_Perjalanan/`
- `Pemesanan_Pengiriman/`

### `05_Projects`
- `Bioskop_UTS/` — Cinema ticketing system (`Film`, `Jadwal`, `Studio`, `Tiket`, `Pesanan`, `Pembayaran`, `Promo`, `Kasir`, `Pelanggan`).
- `PowerHop/` — EV fleet & battery-swap rental system using State and Strategy design patterns, complete with `powerhop uml.png`.
- `Notes_And_Misc/` — UML practice notes and miscellaneous exercises.

## Prerequisites

- **Java Development Kit (JDK)** (JDK 8 or newer recommended)

## How to Compile and Run

### Single-file or default-package exercises
Navigate to the exercise directory, compile the `.java` file(s), and run the class containing `main`:

```bash
cd 01_Class_Object_Encapsulation/Buku
javac *.java
java TesBuku
```

### Packaged project (`PowerHop`)
From `05_Projects/PowerHop`:

```bash
javac -d bin src/evfleet/**/*.java src/evfleet/*.java
java -cp bin evfleet.MainApp
```

On Windows PowerShell:

```powershell
cd 05_Projects\PowerHop
Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName } | javac -d bin @-
java -cp bin evfleet.MainApp
```
