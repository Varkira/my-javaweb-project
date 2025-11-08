package com.musichub.util;

import java.security.MessageDigest;
import java.util.Random;

public class MD5Util {
    public static String generateSalt() {
        Random r = new Random();
        StringBuilder sb = new StringBuilder(32);
        for (int i = 0; i < 32; i++) {
            sb.append(Integer.toHexString(r.nextInt(16)));
        }
        return sb.toString();
    }

    public static String md5(String input, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update((input + salt).getBytes());
            byte[] bytes = md.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}