import java.util.Scanner; // 1. Toome sisse Scanner tööriista, et saaksime kasutajalt sisendit küsida

public class Harjutus1 {

    public static void main(String[] args) {
        // 2. Loome lugeja, mis loeb klaviatuurilt (System.in):
        Scanner sisend = new Scanner(System.in);

        System.out.print("Sisestage nimi: ");
        // 3. Ootame, kuni kasutaja kirjutab nime ja vajutab Enter:
        String mangijaNimi = sisend.nextLine();

        // 4. Saadame sisestatud nime parameetrina meie meetodisse:
        tervitaMangijat(mangijaNimi);
        sisend.close(); // Sulgeme sisendit
    }
    
    // See meetod võtab sisse parameetri "nimi" ja prindib selle välja
    public static void tervitaMangijat(String nimi) {
        System.out.println("Tere tulemast mängu, " + nimi + "!");
        }
    
}   
