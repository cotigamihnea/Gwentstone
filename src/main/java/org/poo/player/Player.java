package org.poo.player;

import org.poo.cards.Minion;
import org.poo.cards.Hero;

import java.util.ArrayList;

public class Player {
    private Hero hero;
    private int mana;
    private ArrayList<Minion> deck;
    private int nrCardsInDeck;
    private ArrayList<Minion> hand;

    public Player(final Hero hero, final int mana, final ArrayList<Minion> deck,
                  final int nrCardsInDeck) {
        this.setHero(hero);
        this.setMana(mana);
        this.setDeck(deck);
        this.setNrCardsInDeck(nrCardsInDeck);
        this.setHand(new ArrayList<>());
    }

    public Player() {

    }

    /**
     * Draws a card from the player's deck and adds it to their hand.
     * If the deck is empty, no card is drawn.
     */
    public void drawCard() {
        if (!this.getDeck().isEmpty()) {
            this.getHand().add(this.getDeck().get(0));
            this.getDeck().remove(0);
        }
    }

    public final Hero getHero() {
        return hero;
    }

    public final void setHero(final Hero hero) {
        this.hero = hero;
    }

    public final int getMana() {
        return mana;
    }

    public final void setMana(final int mana) {
        this.mana = mana;
    }

    public final ArrayList<Minion> getDeck() {
        return deck;
    }

    public final void setDeck(final ArrayList<Minion> deck) {
        this.deck = deck;
    }

    public final int getNrCardsInDeck() {
        return nrCardsInDeck;
    }

    public final void setNrCardsInDeck(final int nrCardsInDeck) {
        this.nrCardsInDeck = nrCardsInDeck;
    }

    public final ArrayList<Minion> getHand() {
        return hand;
    }

    public final void setHand(final ArrayList<Minion> hand) {
        this.hand = hand;
    }


}
