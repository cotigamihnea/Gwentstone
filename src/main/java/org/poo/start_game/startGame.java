package org.poo.start_game;

import org.poo.fileio.CardInput;
import org.poo.fileio.StartGameInput;

public class startGame {
    private int playerOneDeckIdx;
    private int playerTwoDeckIdx;
    private int shuffleSeed;
    private CardInput playerOneHero;
    private CardInput playerTwoHero;
    private int startingPlayer;

    public startGame(final StartGameInput startGameInput) {
        this.setPlayerOneDeckIdx(startGameInput.getPlayerOneDeckIdx());
        this.setPlayerTwoDeckIdx(startGameInput.getPlayerTwoDeckIdx());
        this.setShuffleSeed(startGameInput.getShuffleSeed());
        this.setPlayerOneHero(startGameInput.getPlayerOneHero());
        this.setPlayerTwoHero(startGameInput.getPlayerTwoHero());
        this.setStartingPlayer(startGameInput.getStartingPlayer());
    }


    public final int getPlayerOneDeckIdx() {
        return playerOneDeckIdx;
    }

    public final void setPlayerOneDeckIdx(final int playerOneDeckIdx) {
        this.playerOneDeckIdx = playerOneDeckIdx;
    }

    public final int getPlayerTwoDeckIdx() {
        return playerTwoDeckIdx;
    }

    public final void setPlayerTwoDeckIdx(final int playerTwoDeckIdx) {
        this.playerTwoDeckIdx = playerTwoDeckIdx;
    }

    public final CardInput getPlayerOneHero() {
        return playerOneHero;
    }

    public final void setPlayerOneHero(final CardInput playerOneHero) {
        this.playerOneHero = playerOneHero;
    }

    public final int getShuffleSeed() {
        return shuffleSeed;
    }

    public final void setShuffleSeed(final int shuffleSeed) {
        this.shuffleSeed = shuffleSeed;
    }

    public final CardInput getPlayerTwoHero() {
        return playerTwoHero;
    }

    public final void setPlayerTwoHero(final CardInput playerTwoHero) {
        this.playerTwoHero = playerTwoHero;
    }

    public final int getStartingPlayer() {
        return startingPlayer;
    }

    public final void setStartingPlayer(final int startingPlayer) {
        this.startingPlayer = startingPlayer;
    }

}
