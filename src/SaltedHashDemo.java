import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
// Ye class dikhata hai ki "Salting" kaise kaam karta hai
// Salt ek random string hota hai jo password ke saath jod ke hash banaya jaata hai
// Isse same password bhi alag-alag hash banata hai (kyunki salt different hota hai)
public class SaltedHashDemo{
    public static void main(String[]args)throws NoSuchAlgorithmException{
        String password1 = "password123";
        String password2 = "password123"; // Same password, but ab salt alag hoga
        // Step 1: Dono users ke liye alag-alag random salt generate karo
        String salt1 = generateSalt();
        String salt2 = generateSalt();
        // Step 2: Password + Salt ko mila ke hash banao
        String hash1 = getSaltedHash(password1, salt1);
        String hash2 = getSaltedHash(password2, salt2);
        System.out.println("===== Salted Hashing Demo =====");
        System.out.println("User A ka password: " + password1);
        System.out.println("User A ka salt: " + salt1);
        System.out.println("User A ka final hash: " + hash1);
        System.out.println("\nUser B ka password: " + password2);
        System.out.println("User B ka salt: " + salt2);
        System.out.println("User B ka final hash: " + hash2);
        System.out.println("\nAb dono hash ALAG hain, jabki password same tha!");
        System.out.println("Isi wajah se real-world systems me hamesha salting ke saath hashing use hoti hai,");
        System.out.println("taaki attacker ko pattern se kuch pata na chal sake. Database me hash ke saath");
        System.out.println("uska salt bhi store karte hain, taaki login ke time verify kar sakein.");
    }
    // Random salt generate karne wala function
    public static String generateSalt(){
        SecureRandom random = new SecureRandom();
        byte[] saltBytes = new byte[16];
        random.nextBytes(saltBytes);
        return Base64.getEncoder().encodeToString(saltBytes);
    }
    // Password + Salt ko jod ke SHA-256 hash banane wala function
    public static String getSaltedHash(String password, String salt)throws NoSuchAlgorithmException{
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        String combined = password + salt; // Password ke peeche salt jod diya
        byte[] hashBytes = digest.digest(combined.getBytes());
        StringBuilder hexString = new StringBuilder();
        for (byte b : hashBytes){
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
