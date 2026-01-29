package utils;

import java.nio.file.Files;
import java.nio.file.Path;

import org.json.JSONObject;

public class JSONReader {
    
    public static JSONObject readFromFile(String filePath) {
        try {
            var url = JSONReader.class.getClassLoader().getResource(filePath);
            var path = Path.of(url.toURI());
            return new JSONObject(Files.readString(path));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new JSONObject();
    }
}
