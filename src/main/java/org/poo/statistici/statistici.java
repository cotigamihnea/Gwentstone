package org.poo.statistici;

public class statistici {
    private int totalGamesPlayed;
    private int totalPlayer1wins;
    private int totalPlayer2wins;

    public statistici() {
        this.totalGamesPlayed = 0;
        this.totalPlayer1wins = 0;
        this.totalPlayer2wins = 0;
    }

    public final int getTotalGamesPlayed() {
        return totalGamesPlayed;
    }

    public final void setTotalGamesPlayed(final int totalGamesPlayed) {
        this.totalGamesPlayed = totalGamesPlayed;
    }

    public final int getTotalPlayer1wins() {
        return totalPlayer1wins;
    }

    public final void setTotalPlayer1wins(final int totalPlayer1wins) {
        this.totalPlayer1wins = totalPlayer1wins;
    }

    public final int getTotalPlayer2wins() {
        return totalPlayer2wins;
    }

    public final void setTotalPlayer2wins(final int totalPlayer2wins) {
        this.totalPlayer2wins = totalPlayer2wins;
    }
}
