package main.generics;

public class Units {
    // time
    final static public double s = 1.0;
    final static public double ms = s / 1000;
    final static public double min = s * 60;
    final static public double h = min * 60;
    final static public double day = h * 24;
    final static public double week = day * 7;
    final static public double month = day * 30;
    final static public double year = day * 365;

    // distance
    final static public double m = 1.0;
    final static public double mm = m / 1000;
    final static public double km = m * 1000;
    // screen space scaling
    final static public double scale = m / (3844 * Units.km); // 1 pixel

    // mass
    final static public double kg = 1.0;
    final static public double g = kg / 1000;
    final static public double t = kg * 1000;

    // electrical charge
    final static public double C = 1;

    // angle
    final static public double rad = 1;
}
