package org.poo.commands;

import org.poo.cards.Minion;
import org.poo.cards.Hero;
import org.poo.table.Table;
import org.poo.player.Player;


public class Commands {
    private int errorcode;
    private static final int INFINITY = 99999;
    private static final int ERROR_CODE_3 = 3;
    private static final int ERROR_CODE_4 = 4;
    private static final int ERROR_CODE_5 = 5;

    public Commands() {
        this.errorcode = 0;
    }

    /**
     * Places a card from the player's hand onto the game table.
     *
     * @param cardIndex the index of the card in the player's hand
     * @param table the game table
     * @param player the player placing the card
     */
    public void placeCardPlayer(final int cardIndex, final Table table, final Player player) {
        if (table.getActivePlayer() == 1) {

                Minion card = new Minion(player.getHand().get(cardIndex));
                if (card.getMana() > player.getMana()) {
                    this.errorcode = 1;
                    return;
                }
                int row = card.getName().equals("Goliath") || card.getName().equals("Warden")
                        || card.getName().equals("The Ripper") || card.getName().equals("Miraj") ? 2 : ERROR_CODE_3;
                if (table.getGameTable().get(row).size() >= ERROR_CODE_5) {
                    this.errorcode = 2;
                    return;
                }
                table.getGameTable().get(row).add(card);
                player.getHand().remove(cardIndex);
                player.setMana(player.getMana() - card.getMana());

        } else {
            Minion card = new Minion(player.getHand().get(cardIndex));
            if (card.getMana() > player.getMana()) {
                this.errorcode = 1;
                return;
            }
            int row = card.getName().equals("Goliath") || card.getName().equals("Warden")
                    || card.getName().equals("The Ripper") || card.getName().equals("Miraj") ? 1 : 0;
            if (table.getGameTable().get(row).size() >= ERROR_CODE_5) {
                this.errorcode = 2;
                return;
            }
            table.getGameTable().get(row).add(card);
            player.getHand().remove(cardIndex);
            player.setMana(player.getMana() - card.getMana());
        }
    }

    /**
     * Attacks a card on the game table.
     *
     * @param attackerX the x-coordinate of the attacking card
     * @param attackerY the y-coordinate of the attacking card
     * @param victimX the x-coordinate of the victim card
     * @param victimY the y-coordinate of the victim card
     * @param table the game table
     */
    public void cardAttack(final int attackerX, final int attackerY, final int victimX,
                           final int victimY, final Table table) {

        if ((attackerX == 0 || attackerX == 1) && (victimX == 0 || victimX == 1)) {
            this.errorcode = 1;
            return;
        }
        if ((attackerX == 2 || attackerX == ERROR_CODE_3)
                && (victimX == 2 || victimX == ERROR_CODE_3)) {
            this.errorcode = 1;
            return;
        }

        Minion attacker = table.getCard(attackerX, attackerY);
        if (attacker == null) {
            return;
        }
        Minion target = table.getCard(victimX, victimY);
        if (target == null) {
            return;
        }
        if (table.getGameTable().get(attackerX).get(attackerY).isHasAttacked()) {
            this.errorcode = 2;
            return;
        }
        if (attackerX == 0 || attackerX == 1) {
            if (isThereATaunt(table, 2) && !target.isTaunt()) {
                this.errorcode = ERROR_CODE_3;
                return;
            }
        }
        if (attackerX == 2 || attackerX == ERROR_CODE_3) {
            if (isThereATaunt(table, 1) && !target.isTaunt()) {
                this.errorcode = ERROR_CODE_3;
                return;
            }
        }
        if (table.getGameTable().get(attackerX).get(attackerY).isFrozen()) {
            this.errorcode = ERROR_CODE_4;
            return;
        }
        table.getGameTable().get(victimX).get(victimY).setHealth(
                target.getHealth() - attacker.getAttackDamage());
        if (table.getGameTable().get(victimX).get(victimY).getHealth() <= 0) {
            table.removeCard(victimX, victimY);
        }
        table.getGameTable().get(attackerX).get(attackerY).setHasAttacked(true);
    }

    /**
     * Uses the ability of a card on the game table.
     *
     * @param attackerX the x-coordinate of the attacking card
     * @param attackerY the y-coordinate of the attacking card
     * @param victimX the x-coordinate of the victim card
     * @param victimY the y-coordinate of the victim card
     * @param table the game table
     */
    public final void cardAbility(final int attackerX, final int attackerY, final int victimX,
                            final int victimY, final Table table) {

        Minion attacker = table.getCard(attackerX, attackerY);
        if (attacker == null) {
            return;
        }
        if (table.getGameTable().get(attackerX).get(attackerY).isFrozen()) {
            this.errorcode = 1;
            return;
        }
        if (table.getGameTable().get(attackerX).get(attackerY).isHasAttacked()) {
            this.errorcode = 2;
            return;
        }
        Minion target = table.getCard(victimX, victimY);
        if (target == null) {
            return;
        }
        if (attacker.getName().equals("The Ripper")) {
            if ((attackerX == 0 || attackerX == 1) && (victimX == 0 || victimX == 1)) {
                this.errorcode = ERROR_CODE_4;
                return;
            }
            if ((attackerX == 2 || attackerX == ERROR_CODE_3)
                    && (victimX == 2 || victimX == ERROR_CODE_3)) {
                this.errorcode = ERROR_CODE_4;
                return;
            }
            if (attackerX == 0 || attackerX == 1) {
                if (isThereATaunt(table, 2) && !target.isTaunt()) {
                    this.errorcode = ERROR_CODE_5;
                    return;
                }
            }
            if (attackerX == 2 || attackerX == ERROR_CODE_3) {
                if (isThereATaunt(table, 1) && !target.isTaunt()) {
                    this.errorcode = ERROR_CODE_5;
                    return;
                }
            }
            if (table.getGameTable().get(victimX).get(victimY).getAttackDamage() >= 2) {
                table.getGameTable().get(victimX).get(victimY).setAttackDamage(
                        table.getGameTable().get(victimX).get(victimY).getAttackDamage() - 2);
            } else {
                table.getGameTable().get(victimX).get(victimY).setAttackDamage(0);
            }
        }
        if (attacker.getName().equals("Miraj")) {
            if ((attackerX == 0 || attackerX == 1) && (victimX == 0 || victimX == 1)) {
                this.errorcode = ERROR_CODE_4;
                return;
            }
            if ((attackerX == 2 || attackerX == ERROR_CODE_3)
                    && (victimX == 2 || victimX == ERROR_CODE_3)) {
                this.errorcode = ERROR_CODE_4;
                return;
            }
            if (attackerX == 0 || attackerX == 1) {
                if (isThereATaunt(table, 2) && !target.isTaunt()) {
                    this.errorcode = ERROR_CODE_5;
                    return;
                }
            }
            if (attackerX == 2 || attackerX == ERROR_CODE_3) {
                if (isThereATaunt(table, 1) && !target.isTaunt()) {
                    this.errorcode = ERROR_CODE_5;
                    return;
                }
            }
            int aux = table.getGameTable().get(victimX).get(victimY).getHealth();
            table.getGameTable().get(victimX).get(victimY).setHealth(
                    table.getGameTable().get(attackerX).get(attackerY).getHealth());
            table.getGameTable().get(attackerX).get(attackerY).setHealth(aux);
        }
        if (attacker.getName().equals("The Cursed One")) {
            if ((attackerX == 0 || attackerX == 1) && (victimX == 0 || victimX == 1)) {
                this.errorcode = ERROR_CODE_4;
                return;
            }
            if ((attackerX == 2 || attackerX == ERROR_CODE_3)
                    && (victimX == 2 || victimX == ERROR_CODE_3)) {
                this.errorcode = ERROR_CODE_4;
                return;
            }
            if (attackerX == 0 || attackerX == 1) {
                if (isThereATaunt(table, 2) && !target.isTaunt()) {
                    this.errorcode = ERROR_CODE_5;
                    return;
                }
            }
            if (attackerX == 2 || attackerX == ERROR_CODE_3) {
                if (isThereATaunt(table, 1) && !target.isTaunt()) {
                    this.errorcode = ERROR_CODE_5;
                    return;
                }
            }
            int aux = table.getGameTable().get(victimX).get(victimY).getAttackDamage();
            table.getGameTable().get(victimX).get(victimY).setAttackDamage(
                    table.getGameTable().get(victimX).get(victimY).getHealth());
            table.getGameTable().get(victimX).get(victimY).setHealth(aux);
            if (table.getGameTable().get(victimX).get(victimY).getHealth() <= 0) {
                table.removeCard(victimX, victimY);
            }
        }
        if (attacker.getName().equals("Disciple")) {
            if ((attackerX == 0 || attackerX == 1)
                    && (victimX == 2 || victimX == ERROR_CODE_3)) {
                this.errorcode = ERROR_CODE_3;
                return;
            }
            if ((attackerX == 2 || attackerX == ERROR_CODE_3)
                    && (victimX == 0 || victimX == 1)) {
                this.errorcode = ERROR_CODE_3;
                return;
            }
            table.getGameTable().get(victimX).get(victimY).setHealth(
                    table.getGameTable().get(victimX).get(victimY).getHealth() + 2);
        }
        table.getGameTable().get(attackerX).get(attackerY).setHasAttacked(true);
    }

    /**
     * Attacks the hero with a minion.
     *
     * @param attackerX the x-coordinate of the attacking minion
     * @param attackerY the y-coordinate of the attacking minion
     * @param hero the hero being attacked
     * @param table the game table
     */
    public final void attackHero(final int attackerX, final int attackerY,
                           final Hero hero, final Table table) {
        Minion attacker = table.getCard(attackerX, attackerY);
        if (attacker == null) {
            return;
        }
        if (table.getGameTable().get(attackerX).get(attackerY).isFrozen()) {
            this.errorcode = 1;
            return;
        }
        if (table.getGameTable().get(attackerX).get(attackerY).isHasAttacked()) {
            this.errorcode = 2;
            return;
        }
        if (attackerX == 0 || attackerX == 1) {
            if (isThereATaunt(table, 2)) {
                this.errorcode = ERROR_CODE_3;
                return;
            }
        }
        if (attackerX == 2 || attackerX == ERROR_CODE_3) {
            if (isThereATaunt(table, 1)) {
                this.errorcode = ERROR_CODE_3;
                return;
            }
        }
        hero.setHealth(hero.getHealth()
                - table.getGameTable().get(attackerX).get(attackerY).getAttackDamage());
        if (hero.getHealth() <= 0) {
            hero.setHealth(0);
            this.errorcode = ERROR_CODE_4;
            return;
        }
        table.getGameTable().get(attackerX).get(attackerY).setHasAttacked(true);
    }

    /**
     * Uses the ability of a hero.
     *
     * @param player the player using the hero ability
     * @param row the row in which the ability is used
     * @param table the game table
     * @param playerIndex the index of the player using the ability
     */
    public final void heroAbility(final Player player, final int row,
                            final Table table, final int playerIndex) {
        if (player.getMana() < player.getHero().getMana()) {
            this.errorcode = 1;
            return;
        }
        if (player.getHero().isHasAttacked()) {
            this.errorcode = 2;
            return;
        }
        if (player.getHero().getName().equals("Lord Royce")) {
            if (playerIndex == 1 && (row == 2 || row == ERROR_CODE_3)) {
                this.errorcode = ERROR_CODE_3;
                return;
            }
            if (playerIndex == 2 && (row == 0 || row == 1)) {
                this.errorcode = ERROR_CODE_3;
                return;
            }
            for (Minion cards : table.getGameTable().get(row)) {
                cards.setFrozen(true);
            }
        }
        if (player.getHero().getName().equals("Empress Thorina")) {
            if (playerIndex == 1 && (row == 2 || row == ERROR_CODE_3)) {
                this.errorcode = ERROR_CODE_3;
                return;
            }
            if (playerIndex == 2 && (row == 0 || row == 1)) {
                this.errorcode = ERROR_CODE_3;
                return;
            }
            int aux = 0, y = 0;
            for (Minion cards : table.getGameTable().get(row)) {
                if (cards.getHealth() > aux) {
                    aux = cards.getHealth();
                }
            }
            for (Minion cards : table.getGameTable().get(row)) {
                if (cards.getHealth() == aux) {
                    y = table.getGameTable().get(row).indexOf(cards);
                    aux = INFINITY;
                }
            }
            if (y >= 0 && y < table.getGameTable().get(row).size()) {
                table.removeCard(row, y);
            }
        }
        if (player.getHero().getName().equals("King Mudface")) {
            if (playerIndex == 1 && (row == 0 || row == 1)) {
                this.errorcode = ERROR_CODE_4;
                return;
            }
            if (playerIndex == 2 && (row == 2 || row == ERROR_CODE_3)) {
                this.errorcode = ERROR_CODE_4;
                return;
            }
            for (Minion cards : table.getGameTable().get(row)) {
                cards.setHealth(cards.getHealth() + 1);
            }
        }
        if (player.getHero().getName().equals("General Kocioraw")) {
            if (playerIndex == 1 && (row == 0 || row == 1)) {
                this.errorcode = ERROR_CODE_4;
                return;
            }
            if (playerIndex == 2 && (row == 2 || row == ERROR_CODE_3)) {
                this.errorcode = ERROR_CODE_4;
                return;
            }
            for (Minion cards : table.getGameTable().get(row)) {
                cards.setAttackDamage(cards.getAttackDamage() + 1);
            }
        }
        player.getHero().setHasAttacked(true);
        player.setMana(player.getMana() - player.getHero().getMana());
    }

    /**
     * Checks if there is a taunt minion on the game table.
     *
     * @param table the game table
     * @param tauntRow the row in which the taunt minion is checked
     * @return true if there is a taunt minion, false otherwise
     */
    public final boolean isThereATaunt(final Table table, final int tauntRow) {
        for (Minion cards : table.getGameTable().get(tauntRow)) {
            if (cards.isTaunt()) {
                return true;
            }
        }
        return false;
    }

    public final int getErrorcode() {
        return errorcode;
    }
}
