package island;

import java.util.ArrayList;
import java.util.List;

public class Cell {
    private List<Object> livingBeings = new ArrayList<>();

    public Cell() {
        this.livingBeings = new ArrayList<>();
    }

    public void addLivingBeing(Object being) {
        livingBeings.add(being);
    }

    public void removeLivingBeing(Object being) {
        livingBeings.remove(being);
    }

    public List<Object> getLivingBeings() {
        return livingBeings;
    }
}