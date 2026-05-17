<div align="center">

<img src="assets/banner.svg" width="100%" alt="MEDPHARMA"/>

</div>

---

<div align="center"><sub>— TABLE OF CONTENTS —</sub></div>

&nbsp;[Overview](#overview) &nbsp;·&nbsp; [Features](#features) &nbsp;·&nbsp; [Architecture](#architecture) &nbsp;·&nbsp; [Project Structure](#project-structure) &nbsp;·&nbsp; [Build & Run](#build--run) &nbsp;·&nbsp; [Team](#team)

---

## Overview

**MedPharma** is a desktop Point of Sale system for pharmacy management, built in **Java Swing** using **Eclipse IDE** for **CS3004: Software Design & Analysis** at **FAST NUCES Islamabad**.

The application provides a full billing and inventory interface — medicine stock management, invoice generation, expiry date tracking, discount calculation, and receipt printing — all within a single Java Swing GUI.

---

## Features

### Main POS Window
- **Invoice fields** — invoice number, customer name, date
- **Medicine entry** — brand, ID, type, dosage, mg/ml, quantity, trade price, retail price
- **Medicine table** — live billing table with add/remove per item
- **Stock table** — current inventory view alongside the billing panel
- **Totals panel** — auto-calculated total, discount (% and amount), net total, cash tendered, balance due

### Sub-windows
| Window | Description |
|--------|-------------|
| **InvoiceFrame** | Formatted pharmacy receipt — `LIOYDS PHARMACY` style printout with zoom controls and pagination |
| **ExpiryFrame** | Table of medicines with their expiry dates |
| **RemoveMedicineFrame** | List-based medicine removal from inventory |

### Actions
- **New** — clear form for new transaction
- **Modify** — edit existing entry
- **Save** — persist current transaction
- **List** — view all medicines
- **BarCode** — barcode lookup
- **Expiry Dates** — open expiry tracker
- **Calculator** — built-in calc
- **Remove Med** — open removal dialog
- **Cancel** — discard current
- **Print** — generate invoice
- **Remove** — remove selected item from bill

---

## Architecture

Single-class design (`posUI extends JFrame`) with three inner frame classes:

```
posUI (JFrame)
├── RemoveMedicineFrame (JFrame)  — medicine removal dialog
├── InvoiceFrame (JFrame)         — formatted receipt viewer
└── ExpiryFrame (JFrame)          — expiry date tracker

Data:
├── DefaultTableModel m_table_data   — medicine/billing table
└── DefaultTableModel s_table_data   — stock table
```

Built with standard **Java Swing** components — `JFrame`, `JPanel`, `JTable`, `JTextField`, `JButton`, `JToolBar`, `JComboBox`, `JList`, `JTextPane` — no external dependencies.

---

## Project Structure

```
medpharma/
│
├── assets/
│   └── banner.svg
│
├── src/
│   ├── module-info.java
│   └── pos/
│       └── posUI.java          # Full application — UI + logic
│
├── bin/
│   └── pos/
│       ├── posUI.class
│       ├── posUI$InvoiceFrame.class
│       ├── posUI$ExpiryFrame.class
│       └── posUI$RemoveMedicineFrame.class
│
├── .classpath
├── .project
├── ui.png                      # UI screenshot
└── README.md
```

---

## Build & Run

**Developed in Eclipse IDE.**

### Prerequisites
- **Java 11+**
- **Eclipse IDE** (any recent version) — [eclipse.org](https://www.eclipse.org/downloads/)

### Steps

```
1. Open Eclipse
2. File → Import → Existing Projects into Workspace
3. Select the MedPharma folder → Finish
4. Right-click posUI.java → Run As → Java Application
```

### Run from terminal

```bash
# From the project root
javac -d bin src/pos/posUI.java
java -cp bin pos.posUI
```

---

## Team

<div align="center">

| | Name | Roll No. |
|--|------|----------|
| `>` | **Ruhan Kamran** | 23i-0062 |
| `>` | **Muhammad Rafique** | 23i-0747 |
| `>` | **Abdullah** | 23i-0646 |

**CS3004 — Software Design & Analysis · 2025 · FAST NUCES Islamabad**

</div>

---

<div align="center">
<sub>github.com/ruhank-dev</sub>
</div>
