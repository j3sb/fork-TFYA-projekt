public class Physics {
    Vector2D spring(double k, double x0, Point2D A, Point2D B){
        double delta_x = x0 - A.distance(B);

        return k * delta_x * (A - B);
    }
}
