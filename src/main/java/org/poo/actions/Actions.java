package org.poo.actions;

import org.poo.fileio.ActionsInput;
import org.poo.fileio.Coordinates;

public class Actions {
    private String command;
    private int handIdx;
    private Coordinates cardAttacker;
    private Coordinates cardAttacked;
    private int affectedRow;
    private int playerIdx;
    private int x;
    private int y;

    public Actions(final ActionsInput ActionsInput) {
        this.command = ActionsInput.getCommand();
        this.handIdx = ActionsInput.getHandIdx();
        this.cardAttacker = ActionsInput.getCardAttacker();
        this.cardAttacked = ActionsInput.getCardAttacked();
        this.affectedRow = ActionsInput.getAffectedRow();
        this.playerIdx = ActionsInput.getPlayerIdx();
        this.x = ActionsInput.getX();
        this.y = ActionsInput.getY();
    }

    public final Coordinates getCardAttacker() {
        return cardAttacker;
    }

    public final void setCardAttacker(final Coordinates cardAttacker) {
        this.cardAttacker = cardAttacker;
    }

    public final int getHandIdx() {
        return handIdx;
    }

    public final void setHandIdx(final int handIdx) {
        this.handIdx = handIdx;
    }

    public final String getCommand() {
        return command;
    }

    public final void setCommand(final String command) {
        this.command = command;
    }

    public final int getAffectedRow() {
        return affectedRow;
    }

    public final void setAffectedRow(final int affectedRow) {
        this.affectedRow = affectedRow;
    }

    public final Coordinates getCardAttacked() {
        return cardAttacked;
    }

    public final void setCardAttacked(final Coordinates cardAttacked) {
        this.cardAttacked = cardAttacked;
    }

    public final int getPlayerIdx() {
        return playerIdx;
    }

    public final void setPlayerIdx(final int playerIdx) {
        this.playerIdx = playerIdx;
    }

    public final int getX() {
        return x;
    }

    public final void setX(final int x) {
        this.x = x;
    }

    public final int getY() {
        return y;
    }

    public final void setY(final int y) {
        this.y = y;
    }
}
