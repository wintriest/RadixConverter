# 💻 Radix Converter (Base 2–16)
![status](https://img.shields.io/badge/status-Alpha-blue)

A **Java program** that converts numbers between **any bases from 2 to 16**.  
Supports a wide range of inputs including:

- **Integer and fractional numbers** in any base (e.g., `101.101` in base 2, `A.F` in base 16)  
- **Decimal expressions** (e.g., `3! + sqrt(16) * 2`)  
- **Negative numbers** (e.g., `-5!`)  
- **Mathematical constants** (`pi`/`π`, `e`)  
- **Trigonometric functions** (`sin`, `cos`, `tan`)  
- **Logarithmic and exponential functions** (`ln`, `log`)  
- **Square roots** (`sqrt`) and **factorials** (`!`)  
- **Scientific notation** (e.g., `1.5e2`)

---

## 🧪 How It Works

1. **Input Parsing**  
   - Asks for an **origin base** (2–16)  
   - Accepts **numbers or decimal expressions**  

2. **Expression Evaluation**  
   - Only evaluates expressions for **base 10 inputs** or **non-pure radix numbers**  
   - Handles **operators** (`+`, `-`, `*`, `/`, `^`)  
   - Supports **parentheses** and **nested expressions**  
   - Supports **functions and constants** (`sqrt`, `sin`, `cos`, `tan`, `log`, `ln`, `abs`, `pi`, `e`)  

3. **Base Conversion**  
   - Separates the **integer and fractional parts**  
   - Converts each part to target bases **2 through 16**  
   - Preserves **fractional precision** (configurable via `FRACTION_PRECISION`)  

---

## 📊 Sample Output

```text
=====================================
|          Radix Converter          |
=====================================
| > Converts any number (base 2-16) |
|   to all bases between 2 and 16.  |
|       [Type 'STOP' to exit]       |
=====================================

> Enter origin base (2-16): 10
> Enter number in base 10: 3! + sqrt(16) * 2

>> Conversion results for '3! + SQRT(16) * 2' (base 10):
   Base  2: 1110
   Base  3: 112
   Base  4: 32
   Base  5: 24
   Base  6: 22
   Base  7: 20
   Base  8: 16
   Base  9: 15
   Base 10: 14
   Base 11: 13
   Base 12: 12
   Base 13: 11
   Base 14: 10
   Base 15: E
   Base 16: E

> Enter origin base (2-16): 16
> Enter number in base 16: F.A

>> Conversion results for 'F.A' (base 16):
   Base  2: 1111.101
   Base  3: 120.1212121212
   Base  4: 33.22
   Base  5: 30.3030303030
   Base  6: 23.343
   Base  7: 21.4242424242
   Base  8: 17.5
   Base  9: 16.5555555555
   Base 10: 15.625
   Base 11: 14.6969696969
   Base 12: 13.76
   Base 13: 12.8181818181
   Base 14: 11.8A7
   Base 15: 10.9595959595
   Base 16: F.A

> Enter origin base (2-16): 2
> Enter number in base 2: 101.1 + 10.01

>> Conversion results for '101.1 + 10.01' (base 2):
   Base  2: 1101111.0001110000
   Base  3: 11010.0022220120
   Base  4: 1233.0130022033
   Base  5: 421.0233333333
   Base  6: 303.0354320543
   Base  7: 216.0525052505
   Base  8: 157.0702436560
   Base  9: 133.0881634527
   Base 10: 111.1099999999
   Base 11: A1.12345678A0
   Base 12: 93.13A0B62A68
   Base 13: 87.157892CB40
   Base 14: 7D.177BA8D623
   Base 15: 76.19B3B3B3B3
   Base 16: 6F.1C28F5C28F

> Enter origin base (2-16): 10
> Enter number in base 10: pi * 2^3 + ln(e)

>> Conversion results for 'PI * 2^3 + LN(E)' (base 10):
   Base  2: 11010.0010000111
   Base  3: 222.0101202022
   Base  4: 122.0201332311
   Base  5: 101.0312440201
   Base  6: 42.0444011014
   Base  7: 35.0633466052
   Base  8: 32.1037552421
   Base  9: 28.1166821156
   Base 10: 26.1327412287
   Base 11: 24.1507512028
   Base 12: 22.171463227A
   Base 13: 20.19582B7329
   Base 14: 1C.1C0355C08A
   Base 15: 1B.1ED0058597
   Base 16: 1A.21FB54442D
