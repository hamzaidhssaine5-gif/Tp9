package com.example.tp;

import java.io.*;
import java.util.*;

public class FileUtil {

    public static List<Integer> readNumbers(String path) {
        List<Integer> list = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;
                list.add(Integer.parseInt(line));
            }
        } catch (IOException | NumberFormatException e) {
            LoggerUtil.logError(e);
            System.err.println("Erreur lecture fichier : " + e.getMessage());
        }
        return list;
    }
}
