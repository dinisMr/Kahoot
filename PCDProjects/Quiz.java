package PCDProjects;

import com.google.gson.Gson;

import java.io.FileReader;
import java.io.Reader;
import java.util.List;

public class Quiz
{
    String name;
    List<Question> questions;

    public static Quiz loadFromFile(String filename) throws Exception {
        Gson gson = new Gson();
        try (Reader reader = new FileReader(filename)) {
            // Converte o JSON (lido do 'reader') num objeto Java (Quiz.class)
            Quiz quiz = gson.fromJson(reader, Quiz.class);
            return quiz;
        }
    }

    public  String getName()
    {
        return name;
    }

    public List<Question> getQuestions()
    {
        return questions;
    }


}
