package org.battleship.models;

public class ShipFactory {

    public static Ship addShip(Cell startCell, Cell endCell, ShipType shipType)
    {
        return switch(shipType.toString().toLowerCase())
        {
            case "carrier" -> new Carrier(startCell, endCell);
            case "battleship" -> new Battleship(startCell, endCell);
            case "cruiser" -> new Cruiser(startCell, endCell);
            case "submarine" -> new Submarine(startCell, endCell);
            case "destroyer" -> new Destroyer(startCell, endCell);
            default -> throw new IllegalArgumentException("Invalid ship type: " + shipType);
        };
    }
}
