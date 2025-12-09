package PCDProjects;

import javax.swing.*;
import java.awt.*;

/**
 * Versão MUITO SIMPLES da GUI do Cliente.
 * Foco total na funcionalidade, sem design, cores ou extras.
 */
public class ClienteKahootGui extends JFrame {

    // Componentes visuais essenciais
    private JTextArea questionArea;
    private JButton[] optionButtons;

    public ClienteKahootGui() {

        setTitle("Kahoot");
        setSize(500, 400); // Janela mais pequena
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5)); // Layout simples com 5px de espaço

        // Área Central pergunta
        questionArea = new JTextArea("Aqui aparecerá a pergunta.");
        questionArea.setEditable(false);
        questionArea.setWrapStyleWord(true);
        questionArea.setLineWrap(true);


        add(new JScrollPane(questionArea), BorderLayout.CENTER);

        // Painel Inferior botoes Resposta) ---
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 5, 5)); // Grelha 2x2 com 5px de espaço

        optionButtons = new JButton[4];

        optionButtons[0] = new JButton("Opção 1");
        optionButtons[1] = new JButton("Opção 2");
        optionButtons[2] = new JButton("Opção 3");
        optionButtons[3] = new JButton("Opção 4");

        for (JButton button : optionButtons) {
            buttonPanel.add(button);
        }

        add(buttonPanel, BorderLayout.SOUTH);
    }

    /**
     * Método público para atualizar a pergunta (essencial)
     */
    public void setQuestion(String questionText, String[] options) {
        questionArea.setText(questionText);
        for (int i = 0; i < optionButtons.length; i++) {
            if (i < options.length) {
                optionButtons[i].setText(options[i]);
            }
        }
    }

}
//    public static void main(String[] args) {
//        // Lança a GUI na thread correta
//        SwingUtilities.invokeLater(() -> {
//
//            ClienteKahootGui gui = new ClienteKahootGui();
//
//            // Torna a janela visível
//            gui.setVisible(true);
//
//            // Teste para ver se o setQuestion funciona
//            String[] opcoesTeste = {"Sim", "Não", "Talvez", "Pode ser"};
//            gui.setQuestion("Esta é a versão mais simples possível da GUI do Kahoot?", opcoesTeste);
//        });
//    }
//}