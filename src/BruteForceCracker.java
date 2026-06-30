import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
// Brute Force Attack - sabse basic lekin slow cracking technique
// Isme har possible combination try karte hain jab tak match na mil jaaye
// Demo ke liye sirf 4-digit numeric password try kar rahe hain (0000 se 9999 tak)
// taaki jaldi result dikh jaaye - warna real brute force me hours/days lag sakte hain
public class BruteForceCracker{
    public static void main(String[]args)throws NoSuchAlgorithmException{
        // Maan lo target password "7421" hai aur humein sirf iska hash pata hai
        String actualPassword = "7421";
        String targetHash = getSHA256(actualPassword);
        System.out.println("===== Brute Force Attack Demo =====");
        System.out.println("Target Hash (crack karna hai): " + targetHash);
        System.out.println("4-digit numeric combinations try kar rahe hain (0000-9999)...\n");
        long startTime = System.currentTimeMillis();
        boolean found = false;
        int attempts = 0;
        // 0000 se 9999 tak saare combinations try karenge
        for (int i = 0; i <= 9999; i++) {
            attempts++;
            String guess = String.format("%04d", i); // 4-digit format me convert kiya (e.g. 0007)
            String guessHash = getSHA256(guess);
            if (guessHash.equals(targetHash)) {
                long endTime = System.currentTimeMillis();
                System.out.println("Password mil gaya: \"" + guess + "\"");
                System.out.println("Total attempts lage: " + attempts);
                System.out.println("Time lagaa: " + (endTime - startTime) + " ms");
                found = true;
                break;
            }
        }
        if (!found){
            System.out.println("Match nahi mila is range me.");
        }
        System.out.println("\nNote: Yahan sirf 4-digit numeric range (10,000 combinations) try kiya hai,");
        System.out.println("isi liye itni jaldi crack ho gaya. Agar password me letters + symbols bhi hote,");
        System.out.println("toh combinations exponentially badh jaate aur crack karna bahut mushkil ho jaata.");
        System.out.println("Yahi wajah hai ki long aur complex passwords use karne ki salah di jaati hai.");
    }
    public static String getSHA256(String data)throws NoSuchAlgorithmException{
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(data.getBytes());
        StringBuilder hexString = new StringBuilder();
        for(byte b : hashBytes){
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
