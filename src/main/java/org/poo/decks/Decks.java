package org.poo.decks;

import org.poo.cards.Minion;
import org.poo.fileio.CardInput;
import org.poo.fileio.DecksInput;

import java.util.ArrayList;

public class Decks {
    private int nrCardsInDeck;
    private int nrDecks;
    private ArrayList<ArrayList<Minion>> decks;

    public Decks(final DecksInput decksInput) {
        this.nrCardsInDeck = decksInput.getNrCardsInDeck();
        this.nrDecks = decksInput.getNrDecks();
        this.decks = new ArrayList<>();
        for (ArrayList<CardInput> deck : decksInput.getDecks()) {
            ArrayList<Minion> newDeck = new ArrayList<>();
            for (CardInput cardInput : deck) {
                Minion card = new Minion(cardInput);
                newDeck.add(card);
            }
            this.decks.add(newDeck);
        }


    }

    public final int getNrCardsInDeck() {
        return nrCardsInDeck;
    }

    public final void setNrCardsInDeck(final int nrCardsInDeck) {
        this.nrCardsInDeck = nrCardsInDeck;
    }

    public final ArrayList<ArrayList<Minion>> getDecks() {
        return decks;
    }

    public final void setDecks(final ArrayList<ArrayList<Minion>> decks) {
        this.decks = decks;
    }

    public final int getNrDecks() {
        return nrDecks;
    }

    public final void setNrDecks(final int nrDecks) {
        this.nrDecks = nrDecks;
    }

}
