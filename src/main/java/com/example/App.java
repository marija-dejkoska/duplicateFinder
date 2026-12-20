package com.example;
import java.nio.file.Path;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Path path = Path.of("/Users/marijad/Desktop/TestDirectory");
        DirectoryScanner scanner = new DirectoryScanner();
        scanner.directoryReciever(path);
        DirectoryScanner.printDuplicates(DirectoryScanner.hashing(scanner.map));
    }
}
