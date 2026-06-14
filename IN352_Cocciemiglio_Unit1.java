import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HexFormat;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;


public class IN352_Cocciemiglio_Unit1{
    // Hash function
    public String hashAlg(String text){
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashedMessage = md.digest(text.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hashedMessage);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    // Check if hashes match function
    public static boolean hashMatch(String hash1, String hash2){
        return (hash1.equals(hash2));
         
    }

    public static void main(String[] args) {
        IN352_Cocciemiglio_Unit1 p1t1= new IN352_Cocciemiglio_Unit1();
        String p1t1String = "data1";
        String p1t2String = "data2";
        String p1t3String = "hello world";

        String p1t1_2String = "hello_world";
        

        System.out.print("\n\n");
        System.out.println("-----Problem 1 Part 1-----");
        System.out.println("Input: " + p1t1String + "\n" + "Hash: "  + p1t1.hashAlg(p1t1String) + "\n");
        System.out.println("Input: " + p1t2String + "\n" + "Hash: "  + p1t1.hashAlg(p1t2String) + "\n");
        System.out.println("Input: " + p1t3String + "\n" + "Hash: "  + p1t1.hashAlg(p1t3String));

        System.out.print("\n\n");
        System.out.println("-----Problem 1 Part 2-----");
        System.out.println("Original Data: " + p1t3String + "\n" + "Original Hash: "  + p1t1.hashAlg(p1t3String) + "\n");
        System.out.println("Tampered Data: " + p1t1_2String + "\n" + "Modified Hash: "  + p1t1.hashAlg(p1t1_2String) + "\n");

        if (hashMatch(p1t1.hashAlg(p1t3String),p1t1.hashAlg(p1t1_2String))){
            System.out.println("Hash Match: Yes (No tampering detected");
        }else{
            System.out.println("Hash Match: No (Tampering detected)");
        }

        // LinkedList
        System.out.print("\n\n\n\n");
        System.out.println("-----Problem 2 Part 1-----");
        LinkedList<String> p2p1 = new LinkedList<>();
        p2p1.add("Image1.jpg: cat");
        p2p1.add("Image2.jpg: dog");
        p2p1.add("User42: score=88");
        p2p1.add("Transaction1: $20");
        p2p1.add("Sensor: temperature=72");

        HashMap<String,String> hashMap = new HashMap<>();
        for( String i : p2p1){
            String j = p1t1.hashAlg(i);
            hashMap.put(i,j);
            System.out.println(i + "\n" + "Hash: "+j + "\n");
        }

        // Queue
        System.out.println("-----Problem 2 Part 2-----");
        Queue<String> queue = new LinkedList<>(p2p1);

        while(!queue.isEmpty()){
            String toHash = queue.poll();
            String reHashed = p1t1.hashAlg(toHash);
            
            System.out.println("Dequeued: " + toHash + "\n");
            System.out.println("Recalcualted Hash: : " + reHashed + "\n");
            if (reHashed.equals(hashMap.get(toHash))){
                System.out.println("Hash Match: Yes" + "\n\n");
            }else{
                System.out.println("Hash Match: No" + "\n\n");
            }
        }
    


        // Stack
        System.out.println("-----Problem 2 Part 3-----");

        
        Stack<String> stack = new Stack<>();
        for (String i : p2p1){
            stack.push(i);
        }

        String toRemove = stack.pop();
        p2p1.remove(toRemove);
        System.out.println("Updated List: ");
        for(String i : p2p1){
            System.out.println(i + "\n");
        }
    }
}