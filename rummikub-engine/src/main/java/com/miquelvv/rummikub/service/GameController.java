package com.miquelvv.rummikub.service;

import java.util.stream.Collectors;
import java.util.List;

import com.miquelvv.rummikub.exceptions.*;
import com.miquelvv.rummikub.core.*;
import com.miquelvv.rummikub.data.PlayerRepository;

/**
 * This defines the api of the domain layer.
 * 
 */

public class GameController {
    private final PlayerRepository playerRepository;
    private Game game;

    /**
     * The default constructer.
     */
    public GameController() {
        playerRepository = new PlayerRepository();
    }

    /**
     * <strong>startSpel</strong> zal een nieuw spel aanmaken met het gekozen aantal
     * deelnemers.
     * 
     * @param aantalSpelers Het aantal spelers dat aan het spel zullen deelnemen
     *                      (min 2, max 5)
     */
    public void startGame(int aantalSpelers) {
        // UC1
        this.game = new RummikubGame(aantalSpelers);
    }

    /**
     * <strong>meldAan</strong> zal een speler met gegeven naam en wachtwoord
     * ophalen uit de database
     * en de speler toevoegen aan het reeds gestarte spel.
     * 
     * @param naam Naam van de speler die zich wenst aan te melden.
     * @throws AlreadyAddedException Indien speler al geassocieerd is met het
     *                               spel.
     */
    public void logOn(String naam) throws AlreadyAddedException {
        Player s = playerRepository.getPlayer(naam);
        ((RummikubGame) game).addPlayer(s);
    }

    /**
     * <strong>geefSpelers</strong> zal alle spelers van een gestart spel ophalen en
     * de namen teruggeven.
     * 
     * @return De namen van de spelers geassocieerd met een gestart spel. Gescheiden
     *         met een 'carriage return'
     */
    public String returnPlayers() {
        // UC1
        List<Player> spelers = ((RummikubGame) game).getPlayers();
        return spelers.stream()
                .map(Player::getName)
                .collect(Collectors.joining("\n"));
    }

    /**
     * <strong>spelIsVol</strong> zal kijken of het gestarte spel alle spelers heeft
     * die het verwacht.
     * 
     * @return True als het spel alle spelers heeft, false als er spelers ontbreken.
     */
    public boolean gameIsFull() {
        // UC1
        return ((RummikubGame) game).isGameFull();
    }

    public void startGame() throws Exception {
        ((RummikubGame) game).startGame();
    }

    public Player giveActivePlayer() {
        Player speler = ((RummikubGame) game).returnCurrentPlayer();
        return speler;
    }

    public String giveScore() {
        StringBuilder sb = new StringBuilder();
        List<Player> players = ((RummikubGame) game).getPlayers();

        for (Player player : players) {
            sb.append(player.getName() + " heeft momenteel" + player.getValueOfStones() + "punten.\n");
        }

        return sb.toString();
    }

    /**
     * <strong>speelBeurt</strong> geeft aan dat de huidige speler klaar is met zijn
     * beurt;
     */
    public void playTurn() {
        ((RummikubGame) game).stopTurn();
    }

    /**
     * <strong>stopBeurt</strong> geeft door aan spel dat de gebruiker klaar is met
     * zijn beurt.
     */
    public void stopTurn() {
        ((RummikubGame) game).stopTurn();
    }

    /**
     * <strong>beurtBevatActies</strong> kijkt of er reeds acties geregistreerd zijn
     * in de huidige beurt
     * 
     * @return true als er reeds acties gebeurden.
     */
    public boolean turnContainsActions() {
        return ((RummikubGame) game).turnContainsActions();
    }

    /**
     * <strong>maakActieOngedaan</strong> haalt de laatst uitgevoerde actie op en
     * maakt deze ongedaan
     */
    public void undoAction() {
        ((RummikubGame) game).undoActions();
    }

    /**
     * <strong>maakAlleActiesOngedaan</strong> loopt alle uitgevoerde acties ad en
     * maakt deze allemaak ongedaan
     */
    public void undoAllActions() {
        ((RummikubGame) game).undoAllActions();
    }

    /**
     * <strong>legAan</strong> krijgt een steen en een reeks waaraan deze steen
     * toegevoegd wordt
     * 
     * @param steen   is de toe te voegen steen
     * @param reeksId is het id van de reeks waaraan de steen toegevoegd dient te
     *                worden
     */
    public void layStone(Stone steen, int reeksId) {
        ((RummikubGame) game).layStone(steen, reeksId);
    }

    /**
     * <strong>splitsReeks</strong> krijgt een reeks en de steen vanaf waar de reeks
     * gesplitst wordt
     * 
     * @param steen   vanaf waar de reeks gesplitst wordt
     * @param reeksId is het id van de reeks die gesplitst wordt
     */
    public void splitCollection(Stone steen, int reeksId) {
        ((RummikubGame) game).splitSequence(steen, reeksId);
    }

    /**
     * <strong>vervangJoker</strong> vervangt een joker uit het speelveld met een
     * steen van de Speler of uit het werkveld
     * 
     * @param steen   is een steen uit werkveld of van de speler
     * @param reeksId is het id van de reeks waarin de joker zich bevindt
     */
    public void replaceJoker(Stone steen, int reeksId) {
        ((RummikubGame) game).replaceJoker(steen, reeksId);
    }

    /**
     * <strong>verplaatsNaarWerkveld</strong> veplaatst een steen uit het speelveld
     * naar het werkveld
     * 
     * @param steen   die verplaatst moet worden
     * @param reeksId is het id van de reeks waaruit deze afkomstig is
     */
    public void moveStoneToPlayerBoard(Stone steen, int reeksId) {
        ((RummikubGame) game).moveToPlayerBoard(steen, reeksId);
    }

    public void resetTurn() {
        ((RummikubGame) game).resetTurn();
    }

    public List<StoneCollection> giveCollectionsInGame() {
        return ((RummikubGame) game).getSequencesInGameBoard();
    }

}
