package org.battleship.models;

import java.util.List;

public class Game {
    private int nextPlayerIndex = 0;
    private Player[] players;
    private GameStatus status;
    private List<Ship> ships;

    public Game(Player[] players, List<Ship> ships)
    {
        this.players = players;
        this.ships = List.of();
        this.status = GameStatus.IN_PROGRESS;
    }

}
