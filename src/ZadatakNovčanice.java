import java.util.Scanner;

public class ZadatakNovčanice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Unesite iznos u eurima: ");
        double iznos = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));

        // Radimo u centima da izbjegnemo greške zaokruživanja (npr. 0.10).
        int centi = (int) Math.round(iznos * 100);

        int[] vrijednostiUCentima = {
                50000, 20000, 10000, 5000, 2000, 1000, 500,
                200, 100, 50, 20, 10, 5, 2, 1
        };
        String[] oznake = {
                "500", "200", "100", "50", "20", "10", "5",
                "2", "1", "0.50", "0.20", "0.10", "0.05", "0.02", "0.01"
        };

        System.out.println("Morate uzvratiti:");
        for (int i = 0; i < vrijednostiUCentima.length; i++) {
            int kolicina = centi / vrijednostiUCentima[i];
            if (kolicina > 0) {
                System.out.println("- " + kolicina + "*" + oznake[i]);
                centi %= vrijednostiUCentima[i];
            }
        }

        sc.close();
    }
}
