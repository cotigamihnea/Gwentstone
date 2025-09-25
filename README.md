
# Gwentstone

Acest proiect Java conține mai multe clase și funcționalități pentru gestionarea unui joc de cărți. Mai jos este o descriere detaliată a structurii și funcționalităților din folderul `src`.

## Descrierea Claselor și Funcționalităților

### `Actions.java`

- **Actions**: Constructorul inițializează clasa pentru gestionarea acțiunilor.
- **attack**: Metodă pentru atacarea unui minion sau a unui erou.
- **useAbility**: Metodă pentru utilizarea unei abilități speciale.

### `Minion.java`

- **Minion**: Constructorul inițializează un minion cu atributele specificate.
- **getHealth**: Returnează sănătatea minionului.
- **setHealth**: Setează sănătatea minionului.
- **getAttackDamage**: Returnează daunele de atac ale minionului.
- **setAttackDamage**: Setează daunele de atac ale minionului.
- **isTaunt**: Verifică dacă minionul are taunt.
- **setHasAttacked**: Setează starea de atac a minionului.
- **setFrozen**: Setează starea de îngheț a minionului.

### `Commands.java`

- **Commands**: Constructorul inițializează clasa cu codul de eroare.
- **isThereATaunt**: Verifică dacă există un minion cu taunt pe tabla de joc în rândul specificat.
- **getErrorcode**: Returnează codul de eroare.

### `Deck.java`

- **Deck**: Constructorul inițializează un pachet de cărți.
- **shuffle**: Amestecă pachetul de cărți.
- **drawCard**: Trage o carte din pachet.

### `Game.java`

- **Game**: Constructorul inițializează jocul.
- **start**: Începe jocul.
- **end**: Termină jocul.


### `Player.java`

- **Player**: Constructorul inițializează un jucător cu mana, eroul și pachetul de cărți specificate.
- **getMana**: Returnează mana jucătorului.
- **setMana**: Setează mana jucătorului.
- **getHero**: Returnează eroul jucătorului.
- **getDeck**: Returnează pachetul de cărți al jucătorului.
- **drawCard**: Trage o carte din pachetul de cărți al jucătorului.

### `StartGame.java`

- **StartGame**: Constructorul inițializează clasa pentru începerea jocului.
- **initialize**: Inițializează starea inițială a jocului.

### `Statistics.java`

- **Statistics**: Constructorul inițializează clasa pentru gestionarea statisticilor.
- **updateScore**: Actualizează scorul jucătorilor.
- **getPerformance**: Returnează performanțele jucătorilor.

### `Table.java`

- **Table**: Constructorul inițializează tabla de joc cu 4 rânduri și setează jucătorul activ și contorul de runde.
- **endTurn**: Termină tura jucătorului curent și schimbă la celălalt jucător, resetând starea de atac și înghețare a minionilor și eroului.
- **newRound**: Începe o rundă nouă, trage o carte pentru fiecare jucător și crește mana acestora.
- **removeCard**: Elimină o carte de pe tablă la poziția specificată.
- **getCard**: Obține o carte de pe tablă la poziția specificată.
- **emptyTable**: Golește tabla de joc.
- **getGameTable**: Returnează tabla de joc.
- **getActivePlayer**: Returnează jucătorul activ.
- **setActivePlayer**: Setează jucătorul activ.

### `PlayGame.java`
Clasa PlayGame din fișierul src/play_game/PlayGame.java gestionează logica principală a desfășurării jocului. Aceasta include inițializarea jucătorilor, gestionarea acțiunilor și actualizarea stării jocului. Mai jos este o descriere detaliată a structurii și funcționalităților acestei clase:  
Atribute
private Player playerOne; - Reprezintă primul jucător.
private Player playerTwo; - Reprezintă al doilea jucător.

Metoda parcurge fiecare joc din lista de jocuri și execută următoarele operațiuni:  
Inițializarea statisticilor și a pachetelor de cărți ale jucătorilor  

Parcurgerea fiecărui joc din lista de jocuri  

Executarea acțiunilor: Metoda parcurge fiecare acțiune din lista de acțiuni și execută comanda corespunzătoare. Exemple de comenzi:  
getPlayerDeck - Obține pachetul de cărți al unui jucător.
getPlayerHero - Obține eroul unui jucător.
getPlayerTurn - Obține jucătorul activ.
endPlayerTurn - Termină tura jucătorului curent.
placeCard - Plasează o carte pe tablă.
getCardsInHand - Obține cărțile din mâna unui jucător.
getCardsOnTable - Obține cărțile de pe tablă.
getPlayerMana - Obține mana unui jucător.
cardUsesAttack - Execută un atac cu o carte.
getCardAtPosition - Obține o carte de la o poziție specificată pe tablă.
cardUsesAbility - Utilizează abilitatea unei cărți.
useAttackHero - Atacă eroul adversarului.
useHeroAbility - Utilizează abilitatea eroului.
getFrozenCardsOnTable - Obține cărțile înghețate de pe tablă.
getTotalGamesPlayed - Obține numărul total de jocuri jucate.
getPlayerOneWins - Obține numărul de victorii ale jucătorului unu.
getPlayerTwoWins - Obține numărul de victorii ale jucătorului doi.
Fiecare comandă este gestionată printr-un bloc switch, iar rezultatele sunt adăugate în output folosind ObjectMapper pentru a crea noduri JSON.  

Clasa PlayGame este esențială pentru gestionarea logicii jocului, incluzând inițializarea jucătorilor, gestionarea acțiunilor și actualizarea stării jocului. Aceasta utilizează diverse clase și metode pentru a asigura desfășurarea corectă a jocului și pentru a genera rezultatele în format JSON.

proiect realizat in decembrie 2024
