package com.example;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class DirectoryScanner {
    // it's responsibility will be to 
    // discover files in a given directory

    /*

    implement a method that
    1. recieves a directory path as a parameter
    2. checks whether the directory exists
    3. checks whether the path actually represents a directory
    4. prints the names of all its immediate contents

    look into the following java classes:
    1. java.nio.file.Path
    2. java.nio.file.Files

    */

    HashMap<Long, List<Path>> map = new HashMap<>();
    //Long here is the size
    //List<Path> is all file locs associated w the size
   
    public void directoryReciever(Path path){

        /*

        package java.nio.file defines interfaces and classes
        for the Java virtual machine
        to access files, file attributes, and file systems
        
        Path represents a filesystem location.
        Files provides operations on that location.

        */

       //guard clause for DNE
       boolean exists = Files.exists(path);
       if(!exists){
        System.out.println("Directory does not exist");
        return;
       }

       //guard clause for directory
       boolean itsDirectory = Files.isDirectory(path);
       if(!itsDirectory) {
        System.out.println("Not a directory. Stop.");
        return;
       } 

       try (DirectoryStream<Path> stream = Files.newDirectoryStream(path)){
        for (Path entry: stream){
            boolean isInteralDirectory = Files.isDirectory(entry);
            

            if(Files.isSymbolicLink(entry)){
                continue;
            } else if (isInteralDirectory){
                directoryReciever(entry);
            } else if (Files.isRegularFile(entry)){
                Long s = Files.size(entry);
                if(map.containsKey(s)){
                    List<Path> l = map.get(s);
                    l.add(entry);
                    // map.put(s, l); unnecessary
                }
                else {
                List<Path> l0 = new ArrayList<>();
                l0.add(entry);
                map.put(s, l0); }
        
                System.out.println(entry.getFileName());
            }
            
        }
       } catch (IOException e) {
        System.out.println("Could not access directory.");
       }




       
        System.out.println("here we will print the content");
    }

    public void potentialDuplicates(/*u dont need attribute here since all methods have access to the map itself since it is an attribute of the class */){
        for(Map.Entry<Long, List<Path>> entry : map.entrySet()){
            Long fileSize = entry.getKey();
            List<Path> currList = entry.getValue();
            if(currList.size() > 1) {
                System.out.println("File size is: " + fileSize);
                for(Path p : currList){
                    System.out.println("Path: "+p);
                }
            }
        }
    }

    public static HashMap<String, List<Path>> hashing(HashMap<Long, List<Path>> map){
        // map e starata mapa
        // hm e novata mapa
        HashMap<String, List<Path>> hm = new HashMap<>();
        //this is the map after we have hashed everything
        for(Map.Entry<Long, List<Path>> e : map.entrySet()){
            List<Path> currList = e.getValue();
            if(currList.size() > 1){
                for(Path p : currList){
                    try {
                        String separateHash = FileHasher.hashOneFile(p);
                        if(hm.containsKey(separateHash)){
                            hm.get(separateHash).add(p);
                        } else {
                            List<Path> newL = new ArrayList<>();
                            newL.add(p);
                            hm.put(separateHash, newL);
                        }
                    } catch (IOException | NoSuchAlgorithmException err) {
                        System.out.println(err.getMessage());
                    }

                }
            }
        }
        return hm;
    }

    public static void printDuplicates(HashMap<String, List<Path>> hm){
        for(Map.Entry<String, List<Path>> e : hm.entrySet()){
            List<Path> currList = e.getValue();
            if(currList.size() > 1) {
                String ourHash = e.getKey();
                System.out.println("Hash " + ourHash);
                for(Path p : currList){
                    System.out.println("Path " + p);
                    System.out.println();
                }
            }
        }
    }

}
