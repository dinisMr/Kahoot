package PCDProjects;

import com.google.gson.Gson;

import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class funcions {


    public static Quiz loadFromFile(String filename) throws Exception {
        Gson gson = new Gson();
        try (Reader reader = new FileReader(filename)) {
            // Converte o JSON (reader) num objeto Java (Quiz.class)
            Quiz quiz = gson.fromJson(reader, Quiz.class);
            return quiz;
        } catch (Exception e) {
            throw new Exception("Erro ao ler o ficheiro JSON: " + e.getMessage());
        }
    }

}
