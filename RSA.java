// import java.math.BigInteger;
// import java.nio.charset.StandardCharsets;
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Scanner;

// public class RSA {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         // Input prime numbers
//         System.out.print("Enter prime number p: ");
//         int p = sc.nextInt();
//         System.out.print("Enter prime number q: ");
//         int q = sc.nextInt();
//         sc.nextLine(); // consume newline

//         // Calculate modulus and totient
//         int n = p * q;
//         int z = (p - 1) * (q - 1);

//         // Find public exponent e (coprime with z)
//         int e = 0;
//         for (int i = 2; i < z; i++) {
//             if (gcd(i, z) == 1) {
//                 e = i;
//                 break;
//             }
//         }

//         // Find private exponent d
//         int d = 0;
//         for (int i = 1; i < z; i++) {
//             if ((i * e) % z == 1) {
//                 d = i;
//                 break;
//             }
//         }

//         System.out.println("Public key (e, n): (" + e + ", " + n + ")");
//         System.out.println("Private key (d, n): (" + d + ", " + n + ")");

//         // Input plaintext
//         System.out.print("Enter a plaintext message: ");
//         String message = sc.nextLine();
//         sc.close();

//         // Convert message into bytes
//         byte[] messageBytes = message.getBytes(StandardCharsets.UTF_8);

//         // Encrypt each byte as a block
//         List<BigInteger> encryptedBlocks = new ArrayList<>();
//         for (byte b : messageBytes) {
//             BigInteger block = BigInteger.valueOf(b & 0xFF);
//             BigInteger encrypted = block.modPow(BigInteger.valueOf(e), BigInteger.valueOf(n));
//             encryptedBlocks.add(encrypted);
//         }

//         System.out.println("Encrypted blocks: " + encryptedBlocks);

//         // Decrypt each block
//         StringBuilder decryptedMessage = new StringBuilder();
//         for (BigInteger encryptedBlock : encryptedBlocks) {
//             BigInteger decrypted = encryptedBlock.modPow(BigInteger.valueOf(d), BigInteger.valueOf(n));
//             decryptedMessage.append((char) decrypted.intValue());
//         }

//         System.out.println("Decrypted message: " + decryptedMessage);
//     }

//     // Greatest Common Divisor
//     static int gcd(int a, int b) {
//         if (a == 0) return b;
//         return gcd(b % a, a);
//     }
// }

import java.math.BigInteger;
import java.util.Scanner;

public class RSA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input prime numbers
        System.out.print("Enter prime number p: ");
        int p = sc.nextInt();
        System.out.print("Enter prime number q: ");
        int q = sc.nextInt();

        // Calculate modulus and totient
        int n = p * q;
        int z = (p - 1) * (q - 1);

        // Find public exponent e (coprime with z)
        int e = 0;
        for (int i = 2; i < z; i++) {
            if (gcd(i, z) == 1) {
                e = i;
                break;
            }
        }

        // Find private exponent d
        int d = 0;
        for (int i = 1; i < z; i++) {
            if ((i * e) % z == 1) {
                d = i;
                break;
            }
        }

        System.out.println("Public key (e, n): (" + e + ", " + n + ")");
        System.out.println("Private key (d, n): (" + d + ", " + n + ")");

        // Input numeric plaintext
        System.out.print("Enter numeric plaintext: ");
        BigInteger msg = sc.nextBigInteger();
        sc.close();

        // Encrypt: c = msg^e mod n
        BigInteger N = BigInteger.valueOf(n);
        BigInteger C = msg.modPow(BigInteger.valueOf(e), N);
        System.out.println("Encrypted message: " + C);

        // Decrypt: m = c^d mod n
        BigInteger decrypted = C.modPow(BigInteger.valueOf(d), N);
        System.out.println("Decrypted message: " + decrypted);
    }

    // Greatest Common Divisor
    static int gcd(int a, int b) {
        if (a == 0) return b;
        return gcd(b % a, a);
    }
}
