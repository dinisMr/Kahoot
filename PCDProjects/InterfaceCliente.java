package PCDProjects;

import javax.swing.*;
import java.awt.*;

public class InterfaceCliente {

    private JFrame frame;
    private JLabel question;

    public InterfaceCliente() {
        frame = new JFrame("Kahoot");

        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);


        frame.setLayout(new BorderLayout());

        frame.add(BorderLayout.NORTH, new JLabel("Kahoot"));

        JTextArea questionArea = new JTextArea("Aqui aparecerá o texto da sua pergunta.\n\nPode ter várias linhas.");
        questionArea.setEditable(false); // Para o utilizador não poder escrever
        questionArea.setLineWrap(true);  // Faz o texto passar para a linha de baixo
        questionArea.setWrapStyleWord(true);
        frame.add(BorderLayout.CENTER, questionArea);


    }

    public void addQuestions(String questionText)
    {
        question = new JLabel(questionText);

    }

    public void open() {
        // para abrir a janela (torna-la visivel)
        frame.pack();
        frame.setVisible(true);
    }

    public static void main(String[] args) {
        InterfaceCliente window = new InterfaceCliente();

        window.open();
    }

    private void addFrameQuestion()
    {



    }

}
