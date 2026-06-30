import java.util.Scanner;
// Ye file saari demos (Hashing, Salting, Dictionary Attack, Brute Force) ko
// ek interactive terminal menu me jodti hai - ek hi program se sab test ho sake
public class CrackerMenu{
    public static void main(String[]args)throws Exception{
        Scanner sc = new Scanner(System.in);
        int choice;
        do{
            System.out.println("\n Password Cracking & Hashing Toolkit");
            System.out.println("1. Plain Hashing Demo (Without Salt)");
            System.out.println("2. Salted Hashing Demo");
            System.out.println("3. Dictionary Attack Demo");
            System.out.println("4. Brute Force Attack Demo (4-digit numeric)");
            System.out.println("5. Exit");
            System.out.print("Apna choice daalo (1-5): ");
            choice = sc.nextInt();
            switch (choice){
                case 1:
                    HashGenerator.main(new String[]{});
                    break;
                case 2:
                    SaltedHashDemo.main(new String[]{});
                    break;
                case 3:
                    DictionaryAttack.main(new String[]{});
                    break;
                case 4:
                    BruteForceCracker.main(new String[]{});
                    break;
                case 5:
                    System.out.println("its the end...!");
                    break;
                default:
                    System.out.println("Galat choice daala hai, dobara try karo...");
            }
        } while (choice != 5);
        sc.close();
    }
}
