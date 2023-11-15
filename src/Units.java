public class Units {
    // time
    final static double s = 1.0;
    final static double ms = s/1000;
    final static double min = s*60;
    final static double h = min*60;
    final static double day = h*24;
    final static double week = day*7;
    final static double month = day*30;
    final static double year = day*365;

    // distance
    final static double m = 1.0;
    final static double mm = m / 1000;
    final static double km = m * 1000;
    // screen space scaling
    final static double scale = m / (3844 * Units.km); // 1 pixel

    // mass
    final static double kg = 1.0;
    final static double g = kg / 1000;
    final static double t = kg * 1000;

    // electrical charge
    final static double C = 1;
}
