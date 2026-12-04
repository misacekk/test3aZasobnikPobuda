import java.awt.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cesta cesta = new Cesta();

        Misto m1 = new Misto("Itálie", "Evropa", 24);
        Misto m2 = new Misto("Německo", "Evropa", 4);
        Misto m3 = new Misto("Kalifornie", "Amerika", 13);
        Misto m4 = new Misto("Japonsko", "Asie", 17);

        try {
            cesta.pridaniMista(m1);
            cesta.pridaniMista(m2);
            cesta.pridaniMista(m3);
            cesta.pridaniMista(m4);
        } catch (Exception e) {
            e.printStackTrace();
        }

        boolean bezi = true;
        while (bezi) {
            System.out.println("--- MENU ---");
            System.out.println("1. Přidej místo, které chceš navštívit");
            System.out.println("2. Realizuj cestu na místo, které je v zásobníku na řadě");
            System.out.println("3. Zobraz místo, kam by se měl cestovatel podívat příště");
            System.out.println("4. Vypiš seznam přání cestovatele");
            System.out.println("5. Spočti průměrnou délku pobytu ze zásobníku");
            System.out.println("6. Ulož cesty do souboru");
            System.out.println("0. Konec");

            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.println("Zadej název místa: ");
                    String nmista = sc.nextLine();
                    System.out.println("Zadej název kontinentu: ");
                    String nkontinentu = sc.nextLine();
                    System.out.println("Zadej předpokládanou délku pobytu: ");
                    int pdpobytu = sc.nextInt();
                    Misto mistecko = new Misto(nmista, nkontinentu, pdpobytu);
                    cesta.pridaniMista(mistecko);
                    System.out.println("------------------------------------");
                    break;
                case 2:
                    cesta.vyjmiMisto();
                    System.out.println("------------------------------------");
                    break;
                case 3:
                    cesta.nakoukniNaDalsi();
                    System.out.println("------------------------------------");
                    break;
                case 4:
                    cesta.zobrazVsechnaMista();
                    System.out.println("------------------------------------");
                    break;
                case 5:
                    cesta.spoctiPrumernouDelkuPlanovaneCesty();
                    System.out.println("------------------------------------");
                    break;
                case 6:
                    Path path = Path.of("data","cesty.txt");
                    try{
                        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
                        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
                        cesta.zobrazVsechnaMista();
                        bw.write(path.toString());
                        bw.write(cesta.top);
                        bw.newLine();
                        System.out.println("Data byla zapsána.");
                    }catch(Exception e){
                        e.printStackTrace();
                    }
                    break;
                case 0:
                    bezi = false;
                    return;
            }
        }
    }
}