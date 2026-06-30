# PasswordCracker - Password Cracking & Hashing Algorithms (Java)

**Internship:** Codec Technologies - Cybersecurity Internship
**Project:** 2 of 2
**Domain:** Password Security & Cryptographic Hashing

## Objective
This is the second project of my Cybersecurity Internship at Codec Technologies. Is project me maine password hashing concepts ko deeply explore kiya hai - kaise passwords hash hote hain, salting kaise unhe secure banata hai, aur attackers dictionary attack ya brute force attack se passwords kaise crack karne ki koshish karte hain. The goal was to understand cracking techniques from an ethical/defensive standpoint, taaki secure systems design karne ki samajh aaye.

## Tech Stack
- Java (core JDK only - `java.security` package for hashing)
- No external libraries required, everything is built into the JDK

## Project Structure
1. **HashGenerator.java** - Plain SHA-256 hashing without salt, dikhata hai ki same password se same hash kaise banta hai (security risk)
2. **SaltedHashDemo.java** - Salted hashing implementation, jisme random salt password ke saath jod ke unique hash banaya jaata hai
3. **DictionaryAttack.java** - Common password list (`dictionary.txt`) ke against target hash ko match karne ki koshish karta hai
4. **BruteForceCracker.java** - 4-digit numeric combinations try karke ek hash ko crack karta hai (demo ke liye small range rakha hai)
5. **CrackerMenu.java** - Saari demos ko ek interactive terminal menu me combine kiya hai

## How to Run

Run the following commands in the VS Code terminal:

```
cd src
javac *.java
java CrackerMenu
```

The menu will open, jisme tu number daal ke (1-5) Plain Hashing, Salted Hashing, Dictionary Attack, ya Brute Force Attack me se koi bhi try kar sakta hai.

To run an individual file directly:

```
java HashGenerator
java SaltedHashDemo
java DictionaryAttack
java BruteForceCracker
```

Note: `DictionaryAttack.java` ko run karne ke liye `dictionary.txt` file `src` folder ke ek level upar honi chahiye (jaisa is repo me already structured hai) - isliye `src` folder ke andar se hi commands run karna.

## Sample Output

![PasswordCracker Output](output.png)

## Key Learnings

- Plain hashing (without salt) ek major security risk hai kyunki same password hamesha same hash generate karta hai - agar database leak ho jaaye, toh attacker pattern dekh ke common passwords easily guess kar sakta hai.
- Salting is solution to this problem - har user ke password me ek unique random salt add karne se same password bhi alag-alag hash generate karta hai, jisse attacker ke liye pattern matching mushkil ho jaata hai.
- Dictionary attacks effective hote hain jab users weak ya common passwords (jaise "password123", "iloveyou") use karte hain, kyunki attackers ke paas leaked password lists already available hoti hain.
- Brute force attacks theoretically har password crack kar sakte hain, lekin time complexity password ki length aur character set ke saath exponentially badhti hai - isi liye long, complex, aur unique passwords recommend kiye jaate hain.
- In real-world systems, hashing algorithms jaise bcrypt, scrypt, ya Argon2 use kiye jaate hain (na ki plain SHA-256), kyunki ye specifically slow design kiye gaye hain taaki brute force attacks impractical ho jaayein.

## Future Scope
- bcrypt/Argon2 jaisa adaptive hashing algorithm implement kiya ja sakta hai (third-party library ke through)
- Brute force ka range numeric se badha ke alphanumeric kiya ja sakta hai (demo purpose se abhi limited rakha hai)
- Rate-limiting aur account lockout mechanism simulate kiya ja sakta hai, jo real systems brute force se bachne ke liye use karte hain

## Internship Context
This project has been developed as part of my **Cybersecurity Internship at Codec Technologies**, as the second and final project of the internship. Pehle project (SecureCrypt) me maine encryption (AES, RSA) aur basic hashing (SHA) implement kiya tha, aur is project me usi hashing concept ko aage badhate hue password security aur cracking techniques explore ki hain - taaki overall ek complete picture bane defensive aur offensive security dono perspectives ki.

## Disclaimer
Ye project sirf educational aur internship learning purpose ke liye banaya gaya hai. Isme use ki gayi techniques (dictionary attack, brute force) sirf apne hi generated sample data par demonstrate ki gayi hain, kisi real system ya kisi aur ke data par unauthorized tarike se use nahi ki gayi hain.

## Author 
Raunak Mishra