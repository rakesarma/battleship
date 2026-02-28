package org.battleship.models;

import lombok.Getter;
import lombok.Setter;
import org.battleship.exceptions.OverlappingShipException;

import java.util.List;

@Getter
@Setter
public class Player extends BaseModel{
    private String name;
    private List<Ship> ships;
    private Grid attacks;
    private Grid fleet;

    public Player(String name, List<Ship> ships)
    {
        this.name = name;
        this.ships = ships;
        // Initialize grids using gridDimension from BaseModel
        this.fleet = new Grid(this.getGridDimension());
        this.attacks = new Grid(this.getGridDimension());
    }

    public boolean isDefeated()
    {
        return ships.stream().allMatch(ship -> ship.getShipState() == ShipState.SUNK);
    }

    public void arrangeShips() throws OverlappingShipException {
        for(Ship ship: ships)
        {
            Cell start = ship.getStartCell();
            Cell end = ship.getEndCell();

            int rowStart = Math.min(start.getRow(), end.getRow());
            int rowEnd = Math.max(start.getRow(), end.getRow());
            int colStart = Math.min(start.getRow(), end.getRow());
            int colEnd = Math.max(start.getRow(), end.getRow());

            for(int row = rowStart; row <= rowEnd; row++)
            {
                for(int col = colStart; col <= colEnd; col++)
                {
                    if(fleet.getGrid().get(row).get(col).getCellState() != CellState.EMPTY)
                    {
                        throw new OverlappingShipException("Ships overlap at row: " + row + " col: " + col);
                    }
                }
            }

            for(int row = rowStart; row <= rowEnd; row++)
            {
                for(int col = colStart; col <= colEnd; col++)
                {
                    fleet.getGrid().get(row).get(col).setCellState(CellState.SHIP_PRESENT);
                    fleet.getGrid().get(row).get(col).setShip(ship);
                }
            }
        }
    }

    public void attack(Player currentPlayer, Player opponent, Cell cell)
    {
        //update currentPlayer's attack grid
        if(opponent.getFleet().getGrid().get(cell.getRow()).get(cell.getCol()).getCellState() == CellState.SHIP_PRESENT)
        {
            currentPlayer.getAttacks().getGrid().get(cell.getRow()).get(cell.getCol()).setCellState(CellState.HIT);
            opponent.getFleet().getGrid().get(cell.getRow()).get(cell.getCol()).setCellState(CellState.HIT);

            Ship shipHit = opponent.getFleet().getGrid().get(cell.getRow()).get(cell.getCol()).getShip();
            int hitsTakenByShip = shipHit.getHitsTaken();
            int updatedHistsTakenByShip = hitsTakenByShip + 1;
            shipHit.setHitsTaken(updatedHistsTakenByShip);

            if(hitsTakenByShip >= shipHit.getSize())
            {
                shipHit.setShipState(ShipState.SUNK);
            }

        }
        else
        {
            currentPlayer.getAttacks().getGrid().get(cell.getRow()).get(cell.getCol()).setCellState(CellState.MISS);
            opponent.getFleet().getGrid().get(cell.getRow()).get(cell.getCol()).setCellState(CellState.MISS);
        }
    }
}
