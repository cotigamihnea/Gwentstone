package org.poo.cards;

import org.poo.fileio.CardInput;

public class Minion extends Card {
    private boolean hasAttacked;
    private boolean isFrozen;
    private boolean isTaunt;

    public Minion(final CardInput cardInput) {
        super(cardInput);
        this.hasAttacked = false;
        this.isFrozen = false;
        this.isTaunt = cardInput.getName().equals("Goliath")
                || cardInput.getName().equals("Warden");
    }

    public Minion(final Minion card) {
        this.setMana(card.getMana());
        this.setAttackDamage(card.getAttackDamage());
        this.setHealth(card.getHealth());
        this.setDescription(card.getDescription());
        this.setColors(card.getColors());
        this.setName(card.getName());
        this.hasAttacked = card.hasAttacked;
        this.isFrozen = card.isFrozen;
        this.isTaunt = card.isTaunt;
    }


    public Minion() {
    }

    public final boolean isHasAttacked() {
        return hasAttacked;
    }

    public final void setHasAttacked(final boolean hasAttacked) {
        this.hasAttacked = hasAttacked;
    }

    public final boolean isFrozen() {
        return isFrozen;
    }

    public final void setFrozen(final boolean frozen) {
        isFrozen = frozen;
    }

    public final boolean isTaunt() {
        return isTaunt;
    }
}

