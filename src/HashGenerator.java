import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
// Ye class simple hashing dikhata hai - BINA salt ke
// Isse pata chalega ki agar same password do alag users ka ho,
// toh unka hash bhi EXACT same banega - jo ek security weakness hai
public class HashGenerator{
    public static void main(String[]args)throws NoSuchAlgorithmException{
        String password1 = "password123";
        String password2 = "password123"; // Same password, different user maan lo
        System.out.println("  Plain Hashing Demo (Without Salt) ");
        System.out.println("User A ka password: " + password1);
        System.out.println("User A ka hash: " + getSHA256(password1));
        System.out.println("\nUser B ka password: " + password2);
        System.out.println("User B ka hash: " + getSHA256(password2));
        System.out.println("\nDekho dono hash EXACT same hain!");
        System.out.println("Agar database leak ho jaaye, toh attacker ko pata chal jaayega");
        System.out.println("ki dono users ka password same hai - ye risky hai.");
        System.out.println("Isi problem ko solve karne ke liye 'Salting' use karte hain (SaltedHashDemo.java dekho).");
    }
    public static String getSHA256(String data)throws NoSuchAlgorithmException{
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(data.getBytes());
        StringBuilder hexString = new StringBuilder();
        for (byte b : hashBytes){
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
