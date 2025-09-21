import java.awt.*;
import java.util.ArrayList;
import java.util.Scanner;

public class BigRecLister {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<Rectangle> rect = new ArrayList<>();

        rect.add(new Rectangle(2,1));
        rect.add(new Rectangle(4,1));
        rect.add(new Rectangle(3,1));
        rect.add(new Rectangle(0,1));
        rect.add(new Rectangle(-1,1));
        rect.add(new Rectangle(6,1));
        rect.add(new Rectangle(8,1));
        rect.add(new Rectangle(9,1));
        rect.add(new Rectangle(7,1));
        rect.add(new Rectangle(10,1));


        System.out.println("Rectangles with big perimeters:");
        for (Rectangle r : rect) {
            int perimeter = 2 * (r.width + r.height);
            if (perimeter > 10) {
                System.out.println("Rectangle(perimeter = " + perimeter + ")");
    }
}
}
}
