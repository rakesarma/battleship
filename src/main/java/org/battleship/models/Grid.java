package org.battleship.models;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;

@Getter
@Setter
public class Grid {
    private ArrayList<ArrayList<Cell>> grid;
    private int gridDimension;

    public Grid(int gridDimension)
    {
        this.gridDimension = gridDimension;
        ArrayList<ArrayList<Cell>> newGrid = new ArrayList<>();

        for(int i = 0; i < gridDimension; i++)
        {
            newGrid.add(new ArrayList<>());
            for(int j = 0; j< gridDimension; j++)
            {
                newGrid.get(i).add(new Cell(i, j, CellState.EMPTY));
            }
        }
        this.grid = newGrid;
    }

}
