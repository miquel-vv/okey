package com.miquelvv.rummikub.data;

import com.miquelvv.rummikub.core.Player;
import com.miquelvv.rummikub.core.RummikubPlayer;

/**
 * De SpelerRepository zorgt voor de communicatie met de persistentielaag.
 *
 */
public class PlayerRepository {

    /**
     * <strong>getSpelerMetNaamEnWachtwoord</strong> Haalt een speler op uit de
     * mapper met dezelfde naam, controleert het wachtwoord en
     * geeft de speler terug indien het wachtwoord klopt.
     * 
     * @param naam Naam van de speler die gezocht wordt.
     */
    public Player getPlayer(String naam) {
        return new RummikubPlayer(naam);
    }
}
