package org.poo.play_game;

import org.poo.actions.Actions;
import org.poo.cards.Minion;
import org.poo.statistici.statistici;
import org.poo.player.Player;
import org.poo.table.Table;
import org.poo.cards.Card;
import org.poo.cards.Hero;
import org.poo.commands.Commands;
import org.poo.decks.Decks;
import org.poo.input_of_the_game.InputOfTheGame;
import org.poo.fileio.ActionsInput;
import org.poo.fileio.GameInput;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;


import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class PlayGame {

    //private Player playerOne;
    //private Player playerTwo;
    private static final int ERROR_CODE_3 = 3;
    private static final int ERROR_CODE_4 = 4;
    private static final int ERROR_CODE_5 = 5;

    /**
     * @param input  inputul jocului
     * @param output outputul jocului
     */
    public void PlayGames(final InputOfTheGame input, final ArrayNode output) {
        statistici statistici = new statistici();
        Decks playerOneDecks = new Decks(input.getPlayerOneDecks());
        Decks playerTwoDecks = new Decks(input.getPlayerTwoDecks());
        for (GameInput game : input.getGames()) {
            ArrayList<Actions> actions = new ArrayList<>();
            Table gameTable = new Table();
            Hero hero1 = new Hero(game.getStartGame().getPlayerOneHero());
            Hero hero2 = new Hero(game.getStartGame().getPlayerTwoHero());
            ArrayList<Minion> deck1 = new ArrayList<>();
            ArrayList<Minion> deck2 = new ArrayList<>();
            for (Minion minion : playerOneDecks.getDecks().get(game.getStartGame().getPlayerOneDeckIdx())) {
                deck1.add(minion);
            }
            for (Minion minion : playerTwoDecks.getDecks().get(game.getStartGame().getPlayerTwoDeckIdx())) {
                deck2.add(minion);
            }
            Collections.shuffle(deck1, new Random(game.getStartGame().getShuffleSeed()));
            Collections.shuffle(deck2, new Random(game.getStartGame().getShuffleSeed()));
            Player playerOne = new Player(hero1, 0, deck1, playerOneDecks.getNrCardsInDeck());
            Player playerTwo = new Player(hero2, 0, deck2, playerTwoDecks.getNrCardsInDeck());
            for (ActionsInput action : game.getActions()) {
                actions.add(new Actions(action));
            }
            gameTable.setActivePlayer(game.getStartGame().getStartingPlayer());
            gameTable.newRound(playerOne, playerTwo);
            for (Actions action : actions) {
                switch (action.getCommand()) {
                    case "getPlayerDeck" -> {
                        ObjectMapper objectMapper = new ObjectMapper();
                        int a = action.getPlayerIdx();
                        if (a == 1) {
                            ObjectNode deck = objectMapper.createObjectNode();
                            deck.put("command", action.getCommand());
                            deck.put("playerIdx", a);
                            ArrayNode cards = objectMapper.createArrayNode();
                            for (Card card : playerOne.getDeck()) {
                                ObjectNode cardNode = objectMapper.createObjectNode();
                                cardNode.put("mana", card.getMana());
                                cardNode.put("attackDamage", card.getAttackDamage());
                                cardNode.put("health", card.getHealth());
                                cardNode.put("description", card.getDescription());
                                ArrayNode colors = objectMapper.createArrayNode();
                                for (String color : card.getColors()) {
                                    colors.add(color);
                                }
                                cardNode.putPOJO("colors", colors);
                                cardNode.put("name", card.getName());
                                cards.add(cardNode);
                            }
                            deck.putPOJO("output", cards);
                            output.add(deck);
                        } else if (a == 2) {
                            ObjectNode deck = objectMapper.createObjectNode();
                            deck.put("command", action.getCommand());
                            deck.put("playerIdx", a);
                            ArrayNode cards = objectMapper.createArrayNode();
                            for (Card card : playerTwo.getDeck()) {
                                ObjectNode cardNode = objectMapper.createObjectNode();
                                cardNode.put("mana", card.getMana());
                                cardNode.put("attackDamage", card.getAttackDamage());
                                cardNode.put("health", card.getHealth());
                                cardNode.put("description", card.getDescription());
                                ArrayNode colors = objectMapper.createArrayNode();
                                for (String color : card.getColors()) {
                                    colors.add(color);
                                }
                                cardNode.putPOJO("colors", colors);
                                cardNode.put("name", card.getName());
                                cards.add(cardNode);
                            }
                            deck.putPOJO("output", cards);
                            output.add(deck);
                        }

                    }
                    case "getPlayerHero" -> {
                        ObjectMapper objectMapper = new ObjectMapper();
                        ObjectNode objectNode = objectMapper.createObjectNode();
                        int a = action.getPlayerIdx();
                        objectNode.put("command", action.getCommand());
                        objectNode.put("playerIdx", a);
                        if (a == 1) {
                            ObjectNode hero = objectMapper.createObjectNode();
                            hero.put("mana", playerOne.getHero().getMana());
                            hero.put("description", playerOne.getHero().getDescription());
                            ArrayNode colors = objectMapper.createArrayNode();
                            for (String color : playerOne.getHero().getColors()) {
                                colors.add(color);
                            }
                            hero.putPOJO("colors", colors);
                            hero.put("name", playerOne.getHero().getName());
                            hero.put("health", playerOne.getHero().getHealth());
                            objectNode.set("output", hero);
                            output.add(objectNode);
                        } else if (a == 2) {
                            ObjectNode hero = objectMapper.createObjectNode();
                            hero.put("mana", playerTwo.getHero().getMana());
                            hero.put("description", playerTwo.getHero().getDescription());
                            ArrayNode colors = objectMapper.createArrayNode();
                            for (String color : playerTwo.getHero().getColors()) {
                                colors.add(color);
                            }
                            hero.putPOJO("colors", colors);
                            hero.put("name", playerTwo.getHero().getName());
                            hero.put("health", playerTwo.getHero().getHealth());
                            objectNode.set("output", hero);
                            output.add(objectNode);
                        }
                    }
                    case "getPlayerTurn" -> {
                        ObjectMapper objectMapper = new ObjectMapper();
                        ObjectNode objectNode = objectMapper.createObjectNode();
                        objectNode.put("command", action.getCommand());
                        objectNode.put("output", gameTable.getActivePlayer());
                        output.add(objectNode);
                    }
                    case "endPlayerTurn" -> gameTable.endTurn(playerOne, playerTwo);
                    case "placeCard" -> {
                        Commands commands = new Commands();
                        if (gameTable.getActivePlayer() == 1) {
                            commands.placeCardPlayer(action.getHandIdx(), gameTable, playerOne);
                            if (commands.getErrorcode() == 1) {
                                ObjectMapper objectMapper = new ObjectMapper();
                                ObjectNode objectNode = objectMapper.createObjectNode();
                                objectNode.put("command", action.getCommand());
                                objectNode.put("handIdx", action.getHandIdx());
                                objectNode.put("error", "Not enough mana to place card on table.");
                                output.add(objectNode);
                            }
                            if (commands.getErrorcode() == 2) {
                                ObjectMapper objectMapper = new ObjectMapper();
                                ObjectNode objectNode = objectMapper.createObjectNode();
                                objectNode.put("command", action.getCommand());
                                objectNode.put("handIdx", action.getHandIdx());
                                objectNode.put("error",
                                        "Cannot place card on table since row is full.");
                                output.add(objectNode);
                            }
                        } else if (gameTable.getActivePlayer() == 2) {
                            commands.placeCardPlayer(action.getHandIdx(), gameTable, playerTwo);
                            if (commands.getErrorcode() == 1) {
                                ObjectMapper objectMapper = new ObjectMapper();
                                ObjectNode objectNode = objectMapper.createObjectNode();
                                objectNode.put("command", action.getCommand());
                                objectNode.put("handIdx", action.getHandIdx());
                                objectNode.put("error", "Not enough mana to place card on table.");
                                output.add(objectNode);
                            }
                            if (commands.getErrorcode() == 2) {
                                ObjectMapper objectMapper = new ObjectMapper();
                                ObjectNode objectNode = objectMapper.createObjectNode();
                                objectNode.put("command", action.getCommand());
                                objectNode.put("handIdx", action.getHandIdx());
                                objectNode.put("error",
                                        "Cannot place card on table since row is full.");
                                output.add(objectNode);
                            }
                        }
                    }
                    case "getCardsInHand" -> {
                        ObjectMapper objectMapper = new ObjectMapper();
                        int a = action.getPlayerIdx();
                        if (a == 1) {
                            ObjectNode hand = objectMapper.createObjectNode();
                            ArrayNode cards = objectMapper.createArrayNode();
                            for (Card card : playerOne.getHand()) {
                                ObjectNode cardNode = objectMapper.createObjectNode();
                                cardNode.put("mana", card.getMana());
                                cardNode.put("attackDamage", card.getAttackDamage());
                                cardNode.put("health", card.getHealth());
                                cardNode.put("description", card.getDescription());
                                ArrayNode colors = objectMapper.createArrayNode();
                                for (String color : card.getColors()) {
                                    colors.add(color);
                                }
                                cardNode.putPOJO("colors", colors);
                                cardNode.put("name", card.getName());
                                cards.add(cardNode);
                            }
                            hand.put("command", action.getCommand());
                            hand.put("playerIdx", a);
                            hand.putPOJO("output", cards);
                            output.add(hand);
                        } else if (a == 2) {
                            ObjectNode hand = objectMapper.createObjectNode();
                            ArrayNode cards = objectMapper.createArrayNode();
                            for (Card card : playerTwo.getHand()) {
                                ObjectNode cardNode = objectMapper.createObjectNode();
                                cardNode.put("mana", card.getMana());
                                cardNode.put("attackDamage", card.getAttackDamage());
                                cardNode.put("health", card.getHealth());
                                cardNode.put("description", card.getDescription());
                                ArrayNode colors = objectMapper.createArrayNode();
                                for (String color : card.getColors()) {
                                    colors.add(color);
                                }
                                cardNode.putPOJO("colors", colors);
                                cardNode.put("name", card.getName());
                                cards.add(cardNode);
                            }
                            hand.put("command", action.getCommand());
                            hand.put("playerIdx", a);
                            hand.putPOJO("output", cards);
                            output.add(hand);
                        }
                    }
                    case "getCardsOnTable" -> {
                        ObjectMapper objectMapper = new ObjectMapper();
                        ObjectNode objectNode = objectMapper.createObjectNode();
                        objectNode.put("command", action.getCommand());
                        ArrayNode cards = objectMapper.createArrayNode();
                        for (int i = 0; i < ERROR_CODE_4; i++) {
                            ArrayNode cardArray = objectMapper.createArrayNode();
                            for (int j = 0; j < gameTable.getGameTable().get(i).size(); j++) {
                                ObjectNode cardNode = objectMapper.createObjectNode();
                                cardNode.put("mana", gameTable.getGameTable()
                                        .get(i).get(j).getMana());
                                cardNode.put("attackDamage", gameTable.getGameTable()
                                        .get(i).get(j).getAttackDamage());
                                cardNode.put("health", gameTable.getGameTable()
                                        .get(i).get(j).getHealth());
                                cardNode.put("description", gameTable.getGameTable()
                                        .get(i).get(j).getDescription());
                                ArrayNode colors = objectMapper.createArrayNode();
                                for (String color : gameTable.getGameTable().
                                        get(i).get(j).getColors()) {
                                    colors.add(color);
                                }
                                cardNode.putPOJO("colors", colors);
                                cardNode.put("name", gameTable.getGameTable()
                                        .get(i).get(j).getName());
                                cardArray.add(cardNode);
                            }
                            cards.add(cardArray);
                        }
                        objectNode.putPOJO("output", cards);
                        output.add(objectNode);
                    }
                    case "getPlayerMana" -> {
                        ObjectMapper objectMapper = new ObjectMapper();
                        ObjectNode objectNode = objectMapper.createObjectNode();
                        int a = action.getPlayerIdx();
                        objectNode.put("command", action.getCommand());
                        objectNode.put("playerIdx", a);
                        if (a == 1) {
                            objectNode.put("output", playerOne.getMana());
                            output.add(objectNode);
                        } else if (a == 2) {
                            objectNode.put("output", playerTwo.getMana());
                            output.add(objectNode);
                        }
                    }
                    case "cardUsesAttack" -> {
                        Commands commands = new Commands();
                        commands.cardAttack(action.getCardAttacker().getX(),
                                action.getCardAttacker().getY(), action.getCardAttacked().getX(),
                                action.getCardAttacked().getY(), gameTable);
                        if (commands.getErrorcode() == 1) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.putPOJO("cardAttacker",
                                    action.getCardAttacker());
                            objectNode.putPOJO("cardAttacked",
                                    action.getCardAttacked());
                            objectNode.put("error",
                                    "Attacked card does not belong to the enemy.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == 2) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.putPOJO("cardAttacker", action.getCardAttacker());
                            objectNode.putPOJO("cardAttacked", action.getCardAttacked());
                            objectNode.put("error",
                                    "Attacker card has already attacked this turn.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == ERROR_CODE_3) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.putPOJO("cardAttacker", action.getCardAttacker());
                            objectNode.putPOJO("cardAttacked", action.getCardAttacked());
                            objectNode.put("error",
                                    "Attacked card is not of type 'Tank'.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == ERROR_CODE_4) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.putPOJO("cardAttacker", action.getCardAttacker());
                            objectNode.putPOJO("cardAttacked", action.getCardAttacked());
                            objectNode.put("error", "Attacker card is frozen.");
                            output.add(objectNode);
                        }
                    }
                    case "getCardAtPosition" -> {
                        if (action.getX() < ERROR_CODE_4 && action.getX() >= 0 && action.getY()
                                < gameTable.getGameTable().get(action.getX()).size()) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.put("x", action.getX());
                            objectNode.put("y", action.getY());
                            ObjectNode cardNode = objectMapper.createObjectNode();
                            cardNode.put("mana", gameTable.getCard(action.getX(),
                                    action.getY()).getMana());
                            cardNode.put("attackDamage", gameTable.getCard(action.getX(),
                                    action.getY()).getAttackDamage());
                            cardNode.put("health", gameTable.getCard(action.getX(),
                                    action.getY()).getHealth());
                            cardNode.put("description", gameTable.getCard(action.getX(),
                                    action.getY()).getDescription());
                            ArrayNode colors = objectMapper.createArrayNode();
                            for (String color : gameTable.getCard(action.getX(),
                                    action.getY()).getColors()) {
                                colors.add(color);
                            }
                            cardNode.putPOJO("colors", colors);
                            cardNode.put("name", gameTable.getCard(action.getX(),
                                    action.getY()).getName());
                            objectNode.putPOJO("output", cardNode);
                            output.add(objectNode);
                        } else {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.put("x", action.getX());
                            objectNode.put("y", action.getY());
                            objectNode.put("output",
                                    "No card available at that position.");
                            output.add(objectNode);
                        }
                    }
                    case "cardUsesAbility" -> {
                        Commands commands = new Commands();
                        commands.cardAbility(action.getCardAttacker().getX(),
                                action.getCardAttacker().getY(), action.getCardAttacked().getX(),
                                action.getCardAttacked().getY(), gameTable);
                        if (commands.getErrorcode() == 1) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.putPOJO("cardAttacker", action.getCardAttacker());
                            objectNode.putPOJO("cardAttacked", action.getCardAttacked());
                            objectNode.put("error", "Attacker card is frozen.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == 2) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.putPOJO("cardAttacker", action.getCardAttacker());
                            objectNode.putPOJO("cardAttacked", action.getCardAttacked());
                            objectNode.put("error",
                                    "Attacker card has already attacked this turn.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == ERROR_CODE_3) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.putPOJO("cardAttacker", action.getCardAttacker());
                            objectNode.putPOJO("cardAttacked", action.getCardAttacked());
                            objectNode.put("error",
                                    "Attacked card does not belong to the current player.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == ERROR_CODE_4) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.putPOJO("cardAttacker", action.getCardAttacker());
                            objectNode.putPOJO("cardAttacked", action.getCardAttacked());
                            objectNode.put("error",
                                    "Attacked card does not belong to the enemy.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == ERROR_CODE_5) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.putPOJO("cardAttacker", action.getCardAttacker());
                            objectNode.putPOJO("cardAttacked", action.getCardAttacked());
                            objectNode.put("error", "Attacked card is not of type 'Tank'.");
                            output.add(objectNode);
                        }
                    }
                    case "useAttackHero" -> {
                        Commands commands = new Commands();
                        if (gameTable.getActivePlayer() == 1) {
                            commands.attackHero(action.getCardAttacker().getX(),
                                    action.getCardAttacker().getY(), playerTwo.getHero(),
                                    gameTable);
                        } else {
                            commands.attackHero(action.getCardAttacker().getX(),
                                    action.getCardAttacker().getY(), playerOne.getHero(),
                                    gameTable);
                        }
                        if (commands.getErrorcode() == 1) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.putPOJO("cardAttacker", action.getCardAttacker());
                            objectNode.put("error", "Attacker card is frozen.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == 2) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.putPOJO("cardAttacker", action.getCardAttacker());
                            objectNode.put("error",
                                    "Attacker card has already attacked this turn.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == ERROR_CODE_3) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("command", action.getCommand());
                            objectNode.putPOJO("cardAttacker", action.getCardAttacker());
                            objectNode.put("error", "Attacked card is not of type 'Tank'.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == ERROR_CODE_4) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            if (gameTable.getActivePlayer() == 1) {
                                objectNode.put("gameEnded",
                                        "Player one killed the enemy hero.");
                            } else {
                                objectNode.put("gameEnded",
                                        "Player two killed the enemy hero.");
                            }
                            output.add(objectNode);
                        }
                        if (playerOne.getHero().getHealth() <= 0) {
                            statistici.setTotalGamesPlayed(statistici.getTotalGamesPlayed() + 1);
                            statistici.setTotalPlayer2wins(statistici.getTotalPlayer2wins() + 1);
                        }
                        if (playerTwo.getHero().getHealth() <= 0) {
                            statistici.setTotalGamesPlayed(statistici.getTotalGamesPlayed() + 1);
                            statistici.setTotalPlayer1wins(statistici.getTotalPlayer1wins() + 1);
                        }
                    }
                    case "useHeroAbility" -> {
                        Commands commands = new Commands();
                        if (gameTable.getActivePlayer() == 1) {
                            commands.heroAbility(playerOne, action.getAffectedRow(),
                                    gameTable, gameTable.getActivePlayer());
                        } else {
                            commands.heroAbility(playerTwo, action.getAffectedRow(),
                                    gameTable, gameTable.getActivePlayer());
                        }
                        if (commands.getErrorcode() == 1) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("affectedRow", action.getAffectedRow());
                            objectNode.put("command", action.getCommand());
                            objectNode.put("error",
                                    "Not enough mana to use hero's ability.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == 2) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("affectedRow", action.getAffectedRow());
                            objectNode.put("command", action.getCommand());
                            objectNode.put("error",
                                    "Hero has already attacked this turn.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == ERROR_CODE_3) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("affectedRow", action.getAffectedRow());
                            objectNode.put("command", action.getCommand());
                            objectNode.put("error",
                                    "Selected row does not belong to the enemy.");
                            output.add(objectNode);
                        }
                        if (commands.getErrorcode() == ERROR_CODE_4) {
                            ObjectMapper objectMapper = new ObjectMapper();
                            ObjectNode objectNode = objectMapper.createObjectNode();
                            objectNode.put("affectedRow", action.getAffectedRow());
                            objectNode.put("command", action.getCommand());
                            objectNode.put("error",
                                    "Selected row does not belong to the current player.");
                            output.add(objectNode);
                        }
                    }
                    case "getFrozenCardsOnTable" -> {
                        ObjectMapper objectMapper = new ObjectMapper();
                        ObjectNode objectNode = objectMapper.createObjectNode();
                        objectNode.put("command", action.getCommand());
                        ArrayNode cards = objectMapper.createArrayNode();
                        for (int i = 0; i < ERROR_CODE_4; i++) {
                            for (int j = 0; j < gameTable.getGameTable().get(i).size(); j++) {
                                if ((gameTable.getGameTable().get(i).get(j)).isFrozen()) {
                                    ObjectNode cardNode = objectMapper.createObjectNode();
                                    cardNode.put("mana",
                                            gameTable.getGameTable().get(i).get(j).
                                                    getMana());
                                    cardNode.put("attackDamage",
                                            gameTable.getGameTable().get(i).get(j).
                                                    getAttackDamage());
                                    cardNode.put("health",
                                            gameTable.getGameTable().get(i).get(j).
                                                    getHealth());
                                    cardNode.put("description",
                                            gameTable.getGameTable().get(i).get(j).
                                                    getDescription());
                                    ArrayNode colors = objectMapper.createArrayNode();
                                    for (String color : gameTable.getGameTable().
                                            get(i).get(j).getColors()) {
                                        colors.add(color);
                                    }
                                    cardNode.putPOJO("colors", colors);
                                    cardNode.put("name", gameTable.getGameTable().
                                            get(i).get(j).getName());
                                    cards.add(cardNode);
                                }

                            }
                        }
                        objectNode.putPOJO("output", cards);
                        output.add(objectNode);
                    }
                    case "getTotalGamesPlayed" -> {
                        ObjectMapper objectMapper = new ObjectMapper();
                        ObjectNode objectNode = objectMapper.createObjectNode();
                        objectNode.put("command", action.getCommand());
                        objectNode.put("output", statistici.getTotalGamesPlayed());
                        output.add(objectNode);
                    }
                    case "getPlayerOneWins" -> {
                        ObjectMapper objectMapper = new ObjectMapper();
                        ObjectNode objectNode = objectMapper.createObjectNode();
                        objectNode.put("command", action.getCommand());
                        objectNode.put("output", statistici.getTotalPlayer1wins());
                        output.add(objectNode);
                    }
                    case "getPlayerTwoWins" -> {
                        ObjectMapper objectMapper = new ObjectMapper();
                        ObjectNode objectNode = objectMapper.createObjectNode();
                        objectNode.put("command", action.getCommand());
                        objectNode.put("output", statistici.getTotalPlayer2wins());
                        output.add(objectNode);
                    }
                }
            }
        }
    }
}
