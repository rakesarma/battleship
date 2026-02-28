package org.battleship.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Cell {
    private int row;
    private int col;
    private CellState cellState;
    private Ship ship;

    public Cell(int row, int col, CellState cellState)
    {
        this.row = row;
        this.col = col;
        this.cellState = cellState;
    }
}
