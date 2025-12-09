package PCDProjects;

/**
 * Classe de dados simples para representar um Jogador.
 */
public class Player {
    String username;
    String teamId;
    int score; // Pontuação individual

    public Player(String username, String teamId) {
        this.username = username;
        this.teamId = teamId;
        this.score = 0;
    }

    // Getters
    public String getUsername() { return username; }
    public String getTeamId() { return teamId; }
    public int getScore() { return score; }
}
