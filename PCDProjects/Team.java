package PCDProjects;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe de dados simples para representar uma Equipa e o seu placar.
 */
public class Team {
    String teamId;
    int totalScore;
    List<Player> members;

    public Team(String teamId) {
        this.teamId = teamId;
        this.totalScore = 0;
        this.members = new ArrayList<>();
    }

    public void addMember(Player player) {
        members.add(player);
    }

    // Getters
    public String getTeamId() { return teamId; }
    public int getTotalScore() { return totalScore; }
    public List<Player> getMembers() { return members; }
}
