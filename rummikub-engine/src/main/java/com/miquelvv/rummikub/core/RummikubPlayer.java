package com.miquelvv.rummikub.core;

import java.util.List;

import com.miquelvv.rummikub.exceptions.IncorrectPasswordException;

/**
 * 
 * De klasse speler.
 *
 */
public class RummikubPlayer implements Player {

    private String name;
    private Hand hand;

    /**
     * De constructor van speler zal een speler aanmaken met gegeven naam en
     * wachtwoord.
     * 
     * @param name     Naam van de speler
     * @param password Wachtwoord van de speler
     */
    public RummikubPlayer(String name) {
        setName(name);
        hand = new Hand();
    }

    private void setName(String naam) {
        if (naam == null || naam.isBlank()) {
            throw new IllegalArgumentException("Geen geldige naam, mag niet leeg zijn");
        }
        this.name = naam;
    }

    public void setStones(List<Stone> stenen) {
        hand.setStenen(stenen);
    }

    /**
     * Getter voor de naam van de speler.
     * 
     * @return Naam van de speler.
     */
    public String getName() {
        return this.name;
    }

    public Stone[] getStones() {
        return this.hand.getStones();
    }

    public void takeStone(Stone stone) {
        hand.addStone(stone);
    }

    public int getValueOfStones() {
        return hand.getWaardeStenen();
    }

    public Stone removeStone(Stone stone) {
        return hand.removeStone(stone);
    }

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof Player)) {
            return false;
        }
        return this.name.equals(((Player) other).getName());
    }
}
