package strategy;

import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;

import geometry.Shape;

public class DrawingSerializationLoadStrategy {

    public ArrayList<Shape> load(String path) {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(path))) {

            return (ArrayList<Shape>) ois.readObject();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
