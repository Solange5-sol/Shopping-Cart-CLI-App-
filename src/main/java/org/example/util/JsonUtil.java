package org.example.util;
import com.google.gson.Gson;
import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class JsonUtil {
    private static final Gson gson = new Gson();
    private static final String FILE_PATH = "src/main/resources/cart.json";
    public static void saveToFile(List<?> list) {
        try (Writer writer = new FileWriter(FILE_PATH)) {
            gson.toJson(list, writer);
        } catch (IOException e) {
            System.out.println(" Error saving data: " + e.getMessage());
        }
    }
    public static <T> List<T> loadFromFile(Type type) {
        try {
            File file = new File(FILE_PATH);
            if (!file.exists()) {
                Files.createDirectories(Paths.get("src/main/resources"));
                Files.write(Paths.get(FILE_PATH), "[]".getBytes());
            }
            try (Reader reader = new FileReader(file)) {
                List<T> data = gson.fromJson(reader, type);
                return data != null ? data : new ArrayList<>();
            }
        } catch (IOException e) {
            System.out.println(" Error loading data: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
