package org.battleship.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Ship {

    private Cell startCell;
    private Cell endCell;
    private int size;
    private int hitsTaken = 0;
    private ShipState shipState = ShipState.AFLOAT;

    public Ship(Cell startCell, Cell endCell, int size)
    {
        if(!validateShipPlacement(startCell, endCell))
        {
            throw new IllegalArgumentException("Invalid ship placement");
        }
        this.startCell = startCell;
        this.endCell = endCell;
        this.size = size;

    }

    public boolean validateShipPlacement(Cell startCell, Cell endCell)
    {
        //validate if the ship is placed either horizontally or vertically and the size matches the distance between start and end cells
        return isPlacedHorizontally(startCell, endCell) || isPlacedVertically(startCell, endCell);
    }

    public boolean isPlacedHorizontally(Cell startCell, Cell endCell)
    {
        return (startCell.getRow() == endCell.getRow() && Math.abs(startCell.getCol() - endCell.getCol()) + 1 == size);
    }

    public boolean isPlacedVertically(Cell startCell, Cell endCell)
    {
        return (startCell.getCol() == endCell.getCol() && Math.abs(startCell.getRow() - endCell.getRow()) + 1 == size);
    }
}
