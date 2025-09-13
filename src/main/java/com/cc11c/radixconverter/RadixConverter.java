/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.cc11c.radixconverter;

/**
 *
 * @author M304User
 */
import java.util.Scanner;

public class RadixConverter {
    private static final String DIGITS = "0123456789ABCDEF";
    private static final int FRACTION_PRECISION = 10;

    // ========================= MAIN =========================
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("=====================================");
            System.out.println("|          Radix Converter          |");
            System.out.println("=====================================");
            System.out.println("| > Converts any number (base 2-16) |");
            System.out.println("|   to all bases between 2 and 16.  |");
            System.out.println("|       [Type 'STOP' to exit]       |");
            System.out.println("=====================================\n");

            while (true) {
                System.out.print("> Enter origin base (2-16): ");
                String baseInput = scanner.nextLine().trim();
                if (baseInput.equalsIgnoreCase("STOP")) break;

                int originBase;
                try {
                    originBase = Integer.parseInt(baseInput);
                    if (originBase < 2 || originBase > 16) {
                        System.out.println(">> Invalid base. Enter 2-16.\n");
                        continue;
                    }
                } catch (NumberFormatException e) {
                    System.out.println(">> Invalid input. Enter 2-16.\n");
                    continue;
                }

                System.out.print("> Enter number in base " + originBase + ": ");
                String numberInput = scanner.nextLine().trim();
                if (numberInput.equalsIgnoreCase("STOP")) break;

                double decimalValue;
                try {
                    // Only evaluate expression if origin base is 10 or input is not a pure radix number
                    if (originBase == 10 || !numberInput.matches("[0-9A-Fa-f]+(\\.[0-9A-Fa-f]+)?")) {
                        decimalValue = evaluateExpression(numberInput);
                    } else {
                        decimalValue = toDecimal(numberInput, originBase);
                    }
                } catch (Exception e) {
                    System.out.println(">> Invalid input: " + e.getMessage() + "\n");
                    continue;
                }

                System.out.println("\n>> Conversion results for '" + numberInput.toUpperCase() + "' (base " + originBase + "):");
                for (int targetBase = 2; targetBase <= 16; targetBase++) {
                    String converted = fromDecimal(decimalValue, targetBase, FRACTION_PRECISION).toUpperCase();
                    System.out.printf("   Base %2d: %s%n", targetBase, converted);
                }
                System.out.println();
            }
        }
    }

    // ========================= DECIMAL ⇄ RADIX =========================
    public static String fromDecimal(double decimal, int base, int precision) {
        if (decimal == 0) return "0";
        boolean negative = decimal < 0;
        decimal = Math.abs(decimal);

        long wholePart = (long) decimal;
        double fracPart = decimal - wholePart;

        StringBuilder sb = new StringBuilder();

        if (wholePart == 0) sb.append('0');
        else {
            StringBuilder wholeStr = new StringBuilder();
            while (wholePart > 0) {
                wholeStr.append(DIGITS.charAt((int) (wholePart % base)));
                wholePart /= base;
            }
            sb.append(wholeStr.reverse());
        }

        if (fracPart > 0) {
            sb.append('.');
            int count = 0;
            while (fracPart > 0 && count < precision) {
                fracPart *= base;
                int digit = (int) fracPart;
                sb.append(DIGITS.charAt(digit));
                fracPart -= digit;
                count++;
            }
        }

        return negative ? "-" + sb.toString() : sb.toString();
    }

    public static double toDecimal(String number, int base) {
        number = number.toUpperCase();
        String[] parts = number.split("\\.");
        double result = 0;

        for (char c : parts[0].toCharArray()) {
            int digit = DIGITS.indexOf(c);
            if (digit == -1 || digit >= base) throw new NumberFormatException("Invalid digit '" + c + "' for base " + base);
            result = result * base + digit;
        }

        if (parts.length > 1) {
            double frac = 0;
            double power = base;
            for (char c : parts[1].toCharArray()) {
                int digit = DIGITS.indexOf(c);
                if (digit == -1 || digit >= base) throw new NumberFormatException("Invalid digit '" + c + "' for base " + base);
                frac += digit / power;
                power *= base;
            }
            result += frac;
        }

        return result;
    }

    // ========================= EXPRESSION EVALUATION =========================
    public static double evaluateExpression(String expr) {
        return new Object() {
            int pos = -1, ch;

            void nextChar() { ch = (++pos < expr.length()) ? expr.charAt(pos) : -1; }

            boolean eat(int charToEat) {
                while (ch == ' ') nextChar();
                if (ch == charToEat) { nextChar(); return true; }
                return false;
            }

            double parse() {
                nextChar();
                double x = parseExpression();
                if (pos < expr.length()) throw new RuntimeException("Unexpected: " + (char)ch);
                return x;
            }

            double parseExpression() {
                double x = parseTerm();
                while (true) {
                    if      (eat('+')) x += parseTerm();
                    else if (eat('-')) x -= parseTerm();
                    else return x;
                }
            }

            double parseTerm() {
                double x = parseFactor();
                while (true) {
                    if      (eat('*')) x *= parseFactor();
                    else if (eat('/')) x /= parseFactor();
                    else return x;
                }
            }

            double parseFactor() {
                if (eat('+')) return parseFactor();
                if (eat('-')) return -parseFactor();

                double x;
                int startPos = this.pos;

                if (eat('(')) { x = parseExpression(); eat(')'); }
                else if ((ch >= '0' && ch <= '9') || ch == '.') {
                    while ((ch >= '0' && ch <= '9') || ch == '.' || ch == 'e' || ch == 'E') {
                        if (ch == 'e' || ch == 'E') { nextChar(); if (ch == '+' || ch == '-') nextChar(); }
                        else nextChar();
                    }
                    x = Double.parseDouble(expr.substring(startPos, this.pos));
                }
                else if (Character.isLetter(ch) || ch == 'π') {
                    while (Character.isLetter(ch) || ch == 'π') nextChar();
                    String func = expr.substring(startPos, this.pos);
                    switch (func.toLowerCase()) {
                        case "pi", "π" -> x = Math.PI;
                        case "e" -> x = Math.E;
                        case "sqrt" -> x = Math.sqrt(parseFactor());
                        case "sin"  -> x = Math.sin(parseFactor());
                        case "cos"  -> x = Math.cos(parseFactor());
                        case "tan"  -> x = Math.tan(parseFactor());
                        case "log"  -> x = Math.log10(parseFactor());
                        case "ln"   -> x = Math.log(parseFactor());
                        case "abs"  -> x = Math.abs(parseFactor());
                        default -> throw new RuntimeException("Unknown function: " + func);
                    }
                } else throw new RuntimeException("Unexpected: " + (char)ch);

                if (eat('^')) x = Math.pow(x, parseFactor());

                if (eat('!')) {
                    if (x < 0) throw new IllegalArgumentException("Factorial of negative number not defined.");
                    long f = 1;
                    for (int i = 2; i <= (int)x; i++) f *= i;
                    x = f;
                }

                return x;
            }
        }.parse();
    }
}
