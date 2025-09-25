package org.poo.table;

import org.poo.cards.Minion;
import org.poo.player.Player;

import java.util.ArrayList;

public class Table {
    private ArrayList<ArrayList<Minion>> gameTable;
    private int activePlayer;
    private int round;
    private int roundCounter;
    final static private int ERROR_CODE_4 = 4;
    final static private int MAX_MANA = 10;

    public Table() {
        this.gameTable = new ArrayList<>();
        for (int i = 0; i < ERROR_CODE_4; i++) {
            gameTable.add(new ArrayList<>());
        }
        this.activePlayer = 1;
        this.roundCounter = 0;
        this.round = 0;
    }

    /**
     * Ends the current player's turn and switches to the other player.
     * Resets the attack and frozen status of the minions and the hero.
     *
     * @param player1 The first player.
     * @param player2 The second player.
     */
    public final void endTurn(final Player player1, final Player player2) {
        if (round == 0) {
            round = 1;
        } else {
            round = 0;
            newRound(player1, player2);
        }
        if (activePlayer == 1) {
            activePlayer = 2;
            for (int i = 2; i < ERROR_CODE_4; i++) {
                for (int j = 0; j < gameTable.get(i).size(); j++) {
                    gameTable.get(i).get(j).setHasAttacked(false);
                }
            }
            for (int i = 2; i < ERROR_CODE_4; i++) {
                for (int j = 0; j < gameTable.get(i).size(); j++) {
                    gameTable.get(i).get(j).setFrozen(false);
                }
            }
            player1.getHero().setHasAttacked(false);
        } else {
            activePlayer = 1;
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < gameTable.get(i).size(); j++) {
                    gameTable.get(i).get(j).setHasAttacked(false);
                }
            }
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < gameTable.get(i).size(); j++) {
                    gameTable.get(i).get(j).setFrozen(false);
                }
            }
            player2.getHero().setHasAttacked(false);
        }
    }

    /**
     * Starts a new round.
     * Draws a card for each player and increases their mana.
     *
     * @param player1 The first player.
     * @param player2 The second player.
     */
    public final void newRound(final Player player1, final Player player2) {
        player1.drawCard();
        player2.drawCard();
        this.roundCounter++;
        if (roundCounter > MAX_MANA) {
            player1.setMana(player1.getMana() + MAX_MANA);
            player2.setMana(player2.getMana() + MAX_MANA);
        } else {
            player1.setMana(player1.getMana() + roundCounter);
            player2.setMana(player2.getMana() + roundCounter);
        }
    }

    /**
     * Removes a card from the game table at the specified position.
     *
     * @param i The row index of the card to be removed.
     * @param j The column index of the card to be removed.
     */
    public final void removeCard(final int i, final int j) {
        gameTable.get(i).remove(j);
    }

    /**
     * Gets a card to the game table at the specified position.
     *
     * @param i    The row index of the card to be added.
     * @param j    The column index of the card to be added.
     */
    public final Minion getCard(final int i, final int j) {
        if (gameTable.get(i).size() <= j) {
            return null;
        }
        return gameTable.get(i).get(j);
    }

    public final void emptyTable() {
        for (int i = 0; i < ERROR_CODE_4; i++) {
            gameTable.get(i).clear();
        }
    }

    public final ArrayList<ArrayList<Minion>> getGameTable() {
        return gameTable;
    }

    public final int getActivePlayer() {
        return activePlayer;
    }

    public final void setActivePlayer(final int activePlayer) {
        this.activePlayer = activePlayer;
    }

    public final int getRound() {
        return round;
    }

    public final void setRound(final int round) {
        this.round = round;
    }

    public final int getRoundCounter() {
        return roundCounter;
    }

    public final void setRoundCounter(final int roundCounter) {
        this.roundCounter = roundCounter;
    }

    public final void setGameTable(final ArrayList<ArrayList<Minion>> gameTable) {
        this.gameTable = gameTable;
    }



}


