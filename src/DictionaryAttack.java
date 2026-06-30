import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
// Dictionary Attack - ek common cracking technique
// Isme ek pehle se bani hui common passwords ki list (dictionary.txt) leke
// har word ka hash nikalte hain aur target hash se match karte hain
// Real attackers isi tarah leaked password lists (rockyou.txt jaisi) use karte hain
public class DictionaryAttack{
    public static void main(String[]args)throws Exception{
        // Maan lo ye target hash humein kahin se mila hai (jaise leaked database se)
        // Ye hash "iloveyou" ka SHA-256 hash hai (dictionary.txt me ye word hai)
        String targetHash = getSHA256("iloveyou");
        System.out.println(" Dictionary Attack Demo ");
        System.out.println("Target Hash (crack karna hai): " + targetHash);
        System.out.println("Dictionary file se match dhoondh rahe hain...\n");
        String dictionaryPath = "../dictionary.txt";
        boolean found = false;
        BufferedReader reader = new BufferedReader(new FileReader(dictionaryPath));
        String word;
        int attempts = 0;
        while ((word = reader.readLine()) != null){
            attempts++;
            String hashedWord = getSHA256(word.trim());
            if (hashedWord.equals(targetHash)){
                System.out.println("Password mil gaya: \"" + word.trim() + "\"");
                System.out.println("Total attempts lage: " + attempts);
                found = true;
                break;
            }
        }
        reader.close();
        if (!found){
            System.out.println("Dictionary me match nahi mila. Total words try kiye: " + attempts);
        }
        System.out.println("\nNote: Ye demo isliye fast hai kyunki dictionary chhoti hai.");
        System.out.println("Real attacks me lakhon-crore words try hote hain, isi liye strong/unique");
        System.out.println("passwords use karna important hai - common dictionary words avoid karo.");
    }
    public static String getSHA256(String data)throws NoSuchAlgorithmException{
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hashBytes = digest.digest(data.getBytes());
        StringBuilder hexString = new StringBuilder();
        for (byte b : hashBytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
