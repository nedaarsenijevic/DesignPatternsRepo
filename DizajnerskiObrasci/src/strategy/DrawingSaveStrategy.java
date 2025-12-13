package strategy;

import java.util.ArrayList;
import geometry.Shape;

public interface DrawingSaveStrategy {

    void save(ArrayList<Shape> shapes, String path);

}
