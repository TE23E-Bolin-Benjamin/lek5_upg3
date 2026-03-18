import java.util.*;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        HashMap<String, Vara> sortiment = new HashMap<>();
        double vinst = 0.0;

        // Initiera sortimentet [cite: 193-198]
        sortiment.put("kaffe", new Vara("Kaffe", 25.0, 5));
        sortiment.put("bulle", new Vara("Bulle", 20.0, 5));
        sortiment.put("läsk", new Vara("Läsk", 15.0, 3));
        sortiment.put("glass", new Vara("Glass", 10.0, 3));
        sortiment.put("godispåse", new Vara("Godispåse", 10.0, 3));

        while (true) {
            IO.println("\n--- Kioskens varuregister ---");
            IO.println(sortiment); 
            System.out.printf("Total vinst: %.2f kr\n", vinst); 
            IO.println("ANGE SÅLD VARA (tom för avslut): "); 
            
            String sökord = sc.nextLine().toLowerCase().trim();
            if (sökord.isEmpty()) break;

            if (sortiment.containsKey(sökord)) {
                Vara valdVara = sortiment.get(sökord);
                
                if (valdVara.sälj()) { 
                    vinst += valdVara.getPris(); 
                    IO.println("Sålt: 1 st " + valdVara.getNamn());
                } else {
                    // Varan är slut, fråga om inköp
                    IO.println(valdVara.getNamn() + " är slut!");
                    IO.println("Vill du köpa in nytt? (j/n): ");
                    if (sc.nextLine().equalsIgnoreCase("j")) {
                        System.out.print("Hur många?: ");
                        int antalIn = sc.nextInt();
                        sc.nextLine(); // Rensa buffert

                        valdVara.köp_in(antalIn); 
                        // Inköpspris är hälften (1/2) av försäljningspriset 
                        double inköpskostnad = (valdVara.getPris() * 0.5) * antalIn;
                        vinst -= inköpskostnad; 
                        IO.println("Inköp klart. Kostnad: " + inköpskostnad + " kr");
                    }
                }
            } else {
                IO.println("Varan finns inte i sortimentet.");
            }
        }
        IO.println("Programmet avslutat. Slutgiltig vinst: " + vinst + " kr");
    }
}