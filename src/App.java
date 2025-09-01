import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        boolean Avsluta = false;
        Scanner tangentbord = new Scanner(System.in);

        while(!Avsluta)
        {
        System.out.println("Meny:");
        System.out.println("1.Addition");
        System.out.println("2.Subrtraktion:");
        System.out.println("3.Multiplikation:");
        System.out.println("4.Division");
        System.out.println("5.Avsluta");
        System.out.print("Ange val:");

        int val = tangentbord.nextInt();

        if (val == 5)
        {
            Avsluta = true;
            System.out.println("Avslutar");
            tangentbord.close();
            break;
        }

        System.out.print("Ange tal 1:");
        double tal1 = tangentbord.nextDouble();
        System.out.print("Ange tal 2:");
        double tal2 = tangentbord.nextDouble();

        if (val == 1)
        {
            double resultat = tal1 + tal2;
            System.out.println(tal1 + "+" + tal2 + "=" + resultat);
        }
        else if (val == 2)
        {
            double resultat = tal1 - tal2;
            System.out.println(tal1 + "-" + tal2 + "=" + resultat);
        }
        else if (val == 3)
        {
            double resultat = tal1 * tal2;
            System.out.println(tal1 + "*" + tal2 + "=" + resultat);
        }
        else if (val == 4)
        {
            if (tal2 == 0)
            {
                System.out.println("Fel: Division med noll är inte tillåten.");
            }
            else
            {
                double resultat = (double) tal1 / tal2;
                System.out.println(tal1 + "/" + tal2 + "=" + resultat);
            
        }

        }
        else
        {
            System.out.println("Du måste ange ett tal mellan 1-5 :C");
        }
        System.out.println("Tryck på Enter knapp för att fortsätta..");
        tangentbord.nextLine();
        tangentbord.nextLine();
    }
}
}
