package org.poo.cards;

import org.poo.fileio.CardInput;

public class Hero extends Card {

    private boolean hasAttacked;
    private static final int HERO_HEALTH = 30;
    public Hero(final CardInput cardInput) {
        super(cardInput);
        this.setHealth(HERO_HEALTH);
        this.hasAttacked = false;
    }

    public final boolean isHasAttacked() {
        return hasAttacked;
    }

    public final void setHasAttacked(final boolean hasAttacked) {
        this.hasAttacked = hasAttacked;
    }

}
