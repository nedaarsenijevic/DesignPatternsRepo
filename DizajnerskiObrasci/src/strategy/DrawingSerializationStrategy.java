package strategy;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import geometry.Shape;

public class DrawingSerializationStrategy implements DrawingSaveStrategy {

    @Override
    public void save(ArrayList<Shape> shapes, String path) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(shapes);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
