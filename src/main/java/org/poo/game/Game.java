package org.poo.game;

import org.poo.fileio.ActionsInput;
import org.poo.fileio.GameInput;
import org.poo.fileio.StartGameInput;

import java.util.ArrayList;

public class Game {
    private StartGameInput startGame;
    private ArrayList<ActionsInput> actions;

    public Game(final GameInput gameInput) {
        this.setStartGame(gameInput.getStartGame());
        ArrayList<ActionsInput> actionsList = gameInput.getActions();
        this.setActions(new ArrayList<>(actionsList.size()));
        for (ActionsInput action : actionsList) {
            this.getActions().add(action);
        }
    }

    public final ArrayList<ActionsInput> getActions() {
        return actions;
    }

    public final void setActions(final ArrayList<ActionsInput> actions) {
        this.actions = actions;
    }

    public final StartGameInput getStartGame() {
        return startGame;
    }

    public final void setStartGame(final StartGameInput startGame) {
        this.startGame = startGame;
    }

}
