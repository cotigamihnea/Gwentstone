package org.poo.input_of_the_game;

import org.poo.fileio.DecksInput;
import org.poo.fileio.GameInput;
import org.poo.fileio.Input;

import java.util.ArrayList;

public class InputOfTheGame {
    private DecksInput playerOneDecks;
    private DecksInput playerTwoDecks;
    private ArrayList<GameInput> games;

    public InputOfTheGame(final Input Input) {
        this.setPlayerOneDecks(Input.getPlayerOneDecks());
        this.setPlayerTwoDecks(Input.getPlayerTwoDecks());
        ArrayList<GameInput> gamesInput = Input.getGames();
        this.setGames(new ArrayList<>(gamesInput.size()));
        for (GameInput game : gamesInput) {
            this.getGames().add(game);
        }
    }

    public final DecksInput getPlayerOneDecks() {
        return playerOneDecks;
    }

    public final void setPlayerOneDecks(final DecksInput playerOneDecks) {
        this.playerOneDecks = playerOneDecks;
    }

    public final DecksInput getPlayerTwoDecks() {
        return playerTwoDecks;
    }

    public final void setPlayerTwoDecks(final DecksInput playerTwoDecks) {
        this.playerTwoDecks = playerTwoDecks;
    }

    public final ArrayList<GameInput> getGames() {
        return games;
    }

    public final void setGames(final ArrayList<GameInput> games) {
        this.games = games;
    }

}
