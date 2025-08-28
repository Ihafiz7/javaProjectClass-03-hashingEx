package com.hafiz.HashingExample;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashGenarator {
    private static String bytesToHex(byte[] hash){
        StringBuilder hexString = new StringBuilder();
        for (byte b : hash) {
            hexString.append(String.format("%02x",b));
        }
        return hexString.toString();
    }
    
    private static String generateHash(String hash, String algorithm){
        try {
            MessageDigest md = MessageDigest.getInstance(algorithm);
            byte[] hashbytes = md.digest(hash.getBytes());
            return bytesToHex(hashbytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException();
        }
    }
    
    public static void main(String[] args) {
        String str = "Hafiz@123";
        String MD5 = generateHash(str, "MD5");
        System.out.println("MD-5 Hash Code: " + MD5);
        
        String SHA256 = generateHash(str, "SHA-256");
        System.out.println("MD-5 Hash Code: " + SHA256);
    }
}
