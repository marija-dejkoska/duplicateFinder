package com.example;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

public class FileHasher {
    /*
    - now create a method that
    1. receives the path of one file
    2. opens the file for reading
    3. reads its contents in chunks
    4. calculate SHA-256 hash based on its contents
    5. return the hash as a hexadecimal string

    - point is that two files with identical contents
    ~ should introduce identical hashes
    ~ regardless of their names or locations
    */

    public static String hashOneFile(Path path)
        throws IOException, NoSuchAlgorithmException {
        // u can open a file directly using its path
        try (InputStream is = Files.newInputStream(path)){
            byte[] buffer = new byte[8192]; //8KB
            /*
            1. read one byte at a time is too slow
            2. read entire file at once is too high mem consumption
            3. read chunks into a byte array is eff for both speed and memory
             */
            int bytesRead;
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            while((bytesRead = is.read(buffer)) != -1){
                md.update(buffer, 0, bytesRead);
            }

            byte[] hash = md.digest();
            HexFormat hx = HexFormat.of();
            String hashString = hx.formatHex(hash);
            
            return hashString;
        } 
        
    }
}
