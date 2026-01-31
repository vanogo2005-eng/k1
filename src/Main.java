import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    private static final Pattern INPUT_PATTERN = Pattern.compile(
            "^(I|II|III|IV|V|VI|VII|VIII|IX|X|[1-9]|10)\\s*([+\\-*/])\\s*(I|II|III|IV|V|VI|VII|VIII|IX|X|[1-9]|10)$"
    );

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("(☞ﾟヮﾟ)☞-МИНИ-КАЛЬКУЛЯТОР-☜(ﾟヮﾟ☜) (арабские и римские числа от 1 до 10)");
            System.out.println("Пример: 5 + 3 или II * II");
            System.out.println("Для выхода введите 'exit'");

            while (true) {
                System.out.print("Введите числа: ");
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase("exit")) {
                    break;
                }

                if (input.isEmpty()) {
                    System.out.println("Ошибка: пустая строка!");
                    continue;
                }

                // Проверяем формат ввода
                if (!INPUT_PATTERN.matcher(input).matches()) {
                    throw new IllegalArgumentException(
                            "Ошибка: неверный формат! Используйте: число1 операция число2\n" +
                                    "Числа от 1 до 10 (арабские или римские), операция: +, -, *, /"
                    );
                }

                // Парсим и вычисляем
                String[] parts = input.split("\\s+");
                if (parts.length != 3) {
                    throw new IllegalArgumentException("Ошибка: неверный формат выражения!");
                }

                String num1Str = parts[0];
                String operation = parts[1];
                String num2Str = parts[2];

                // Проверяем, что оба числа одного типа
                boolean isRoman = isRomanNumeral(num1Str) && isRomanNumeral(num2Str);
                boolean isArabic = !isRomanNumeral(num1Str) && !isRomanNumeral(num2Str);

                if (!isRoman && !isArabic) {
                    throw new IllegalArgumentException(
                            "Ошибка: используйте только арабские или только римские числа!"
                    );
                }

                // Конвертируем в арабские числа
                int num1 = convertToArabic(num1Str);
                int num2 = convertToArabic(num2Str);

                // Проверяем диапазон
                if (num1 < 1 || num1 > 10 || num2 < 1 || num2 > 10) {
                    throw new IllegalArgumentException("Ошибка: числа должны быть от 1 до 10!");
                }

                // Выполняем операцию
                int result = performOperation(num1, num2, operation);

                // Выводим результат
                if (isRoman) {
                    String romanResult = convertToRoman(result);
                    System.out.println(num1Str + " " + operation + " " + num2Str + " = " + romanResult);
                } else {
                    System.out.println(num1Str + " " + operation + " " + num2Str + " = " + result);
                }

            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
            System.out.println("Программа завершена.");
        } finally {
            scanner.close();
        }
    }

    /**
     * Проверяет, является ли строка римским числом
     */
    private static boolean isRomanNumeral(String str) {
        return str.matches("^(I|II|III|IV|V|VI|VII|VIII|IX|X)$");
    }

    /**
     * Конвертирует римское число в арабское
     */
    private static int convertToArabic(String roman) {
        switch (roman.toUpperCase()) {
            case "I": return 1;
            case "II": return 2;
            case "III": return 3;
            case "IV": return 4;
            case "V": return 5;
            case "VI": return 6;
            case "VII": return 7;
            case "VIII": return 8;
            case "IX": return 9;
            case "X": return 10;
            default:
                // Если не римское, пробуем арабское
                try {
                    return Integer.parseInt(roman);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Ошибка: неверное число - " + roman);
                }
        }
    }

    /**
     * Конвертирует арабское число в римское
     */
    private static String convertToRoman(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Ошибка: результат не может быть отрицательным или нулевым!");
        }

        String[] romanNumerals = {
                "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"
        };
        int[] arabicNumerals = {
                100, 90, 50, 40, 10, 9, 5, 4, 1
        };

        StringBuilder result = new StringBuilder();
        int i = 0;

        while (number > 0) {
            while (number >= arabicNumerals[i]) {
                result.append(romanNumerals[i]);
                number -= arabicNumerals[i];
            }
            i++;
        }

        return result.toString();
    }

    /**
     * Выполняет арифметическую операцию
     */
    private static int performOperation(int a, int b, String operation) {
        switch (operation) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    throw new ArithmeticException("Ошибка: деление на ноль!");
                }
                return a / b; // Целочисленное деление
            default:
                throw new IllegalArgumentException("Ошибка: неизвестная операция - " + operation);
        }
    }
}
