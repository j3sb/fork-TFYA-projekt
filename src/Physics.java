public class Physics {
    Vector2D spring(double k, double x0, Point2D A, Point2D B){
        double delta_x = x0 - A.distance(B);

        return A.sub(B).scale(k * delta_x);
    }

    Vector2D coloumb(double k, Particle A, Particle B){
        return A.sub(B).scale(k * A.getCharge() * B.getCharge() / A.distance(B));
    }

//    Vector2D lorentz(Particle A, Vector2D B){
//        return A.cross(B).scale(A.getCharge());
//    }
}
