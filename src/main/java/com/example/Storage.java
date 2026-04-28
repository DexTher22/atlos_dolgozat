/*
* File: Storage.java
* Author: Magyar Márk
* Copyright: 2026, Magyar Márk
* Group: Szoft I/N
* Date: 2026-04-28
* Github: https://github.com/DexTher22/atlos_dolgozat
* Licenc: MIT
*/


package com.example;

import java.io.FileWriter;
import java.io.IOException;

public class Storage {

    public static void writeFile(String line) {
        try {
            tryWriteFile(line);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }
    private static void tryWriteFile(String line) throws IOException {
        FileWriter fileWriter = new FileWriter("adatok.txt", true);
        fileWriter.write(line);
        fileWriter.close();

    }
}
