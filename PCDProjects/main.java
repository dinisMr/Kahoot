package PCDProjects;

import javax.swing.SwingUtilities;

/**
 * Classe principal para TESTAR a GUI (Fase 1) com os dados do GSON (Fase 3).
 */
public class main {

    public static void main(String[] args) {

        Quiz meuQuiz = null;
        try {
            // 1. Tenta carregar o ficheiro JSON da raiz do projeto
            meuQuiz = Quiz.loadFromFile("quizzes.json");

            System.out.println("Quiz carregado com sucesso: " + meuQuiz.getName());
            System.out.println("Número de perguntas: " + meuQuiz.getQuestions().size());

        } catch (Exception e) {
            System.err.println("ERRO: Não foi possível carregar o 'perguntas.json'!");
            e.printStackTrace();
            return; // Não executa a GUI se o ficheiro falhar
        }


        final Quiz quizParaGui = meuQuiz;

        SwingUtilities.invokeLater(() -> {

            ClienteKahootGui gui = new ClienteKahootGui();
            gui.setVisible(true);


            //Primeira pergunta
            Question primeiraPergunta = quizParaGui.getQuestions().get(0);


            String[] opcoesArray = primeiraPergunta.getOptions().toArray(new String[0]);

            gui.setQuestion(primeiraPergunta.getQuestion(), opcoesArray);
        });
    }
}