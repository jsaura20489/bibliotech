package validadors;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class validadors {

    public static int validarIntegerMenu(Scanner sc) {
        while (true) {
            try {
                int numero = Integer.parseInt(sc.nextLine());
                if (numero < 0 || numero > 9) {
                    System.out.print("Opcio no valida. Introdueix un numero del 0 al 9: ");
                    continue;
                }
                return numero;
            } catch (NumberFormatException e) {
                System.out.print("Introdueix un numero valid: ");
            }
        }
    }

    public static int validarInteger(Scanner sc) {
        int numero;
        while (true) {
            try {
                numero = Integer.parseInt(sc.nextLine());
                if (numero <= 0) {
                    System.out.print("Introdueix un numero positiu: ");
                    continue;
                }
                return numero;
            } catch (NumberFormatException e) {
                System.out.print("Valor incorrecte. Torna-ho a provar: ");
            }
        }
    }

    public static String validarText(Scanner sc) {
        String text = sc.nextLine().trim();
        while (text.isEmpty()) {
            System.out.print("Aquest camp no pot estar buit. Torna-ho a provar: ");
            text = sc.nextLine().trim();
        }
        return text;
    }

    public static int validarAny(Scanner sc) {
        int any;
        while (true) {
            try {
                any = Integer.parseInt(sc.nextLine());

                if (any <= 0 || any > LocalDate.now().getYear()) {
                    System.out.print("Any no valid. Torna-ho a introduir: ");
                    continue;
                }
                return any;

            } catch (NumberFormatException e) {
                System.out.print("Introdueix un any numeric: ");
            }
        }
    }


    public static LocalDate validarData(Scanner sc) {
        LocalDate data;
        while (true) {
            try {
                data = LocalDate.parse(sc.nextLine());
                return data;

            } catch (DateTimeParseException e) {
                System.out.print("Data no valida (AAAA-MM-DD). Torna-ho a provar: ");
            }
        }
    }

    public static boolean comprovaISBN(String isbn) {
        return isbn.matches("[0-9Xx-]{10,20}");
    }

}
