package a06.e2;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;

public class LogicsImpl implements Logics {

    private final List<List<Integer>> cells;

    public LogicsImpl(final int size) {
        this.cells = new ArrayList<>(size);
        for (int i=0; i<size; i++){
            this.cells.add(new ArrayList<>());
            for (int j=0; j<size; j++){
                this.cells.get(i).add(ThreadLocalRandom.current().nextInt(1, 3));
            }
        }
    }

    @Override
    public int getValue(final int i, final int j) {
        return this.cells.get(i).get(j);
    }

    @Override
    public void fire() {
        for (int col = 0; col < this.cells.size(); col++) {
            for (int row = this.cells.size()-1; row > 0; row--) {
                final int current = this.cells.get(row).get(col);
                final int up = this.cells.get(row-1).get(col);
                if (current != 0 && Objects.equals(up, current)) {
                    this.cells.get(row).set(col, current + up);
                    // Uses '0' as an empty position identifier.
                    this.cells.get(row-1).set(col, 0);
                    break;
                }
            }
        }
        this.gravity();
    }

    /* By ensuring the fire() method has only one valid '0' among valid numbers, gravity() method loops 
    through the column swapping each 0 with the value above it until it reaches the other '0's. */
    private void gravity() {
        for (int col = 0; col < this.cells.size(); col++) {
            for (int row = this.cells.size()-2; row > 0; row--) {
                final int current = this.cells.get(row).get(col);
                final int up = this.cells.get(row-1).get(col);
                if (current == 0) {
                    final int tmp = Integer.valueOf(current);
                    this.cells.get(row).set(col, up);
                    this.cells.get(row-1).set(col, tmp);
                }
            }
        }       
    }

    @Override
    public boolean isOver() {
        for (int col = 0; col < this.cells.size(); col++) {
            for (int row = this.cells.size()-1; row > 0; row--) {
                final int current = this.cells.get(row).get(col);
                final int up = this.cells.get(row-1).get(col);
                if (current != 0 && Objects.equals(up, current)) {
                    return false;
                }
            }
        } 
        return true;       
    }

}
