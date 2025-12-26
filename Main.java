import java.util.Locale;

public class Main {

    static double f(double x) {
        return x * x * x + x + 1;
    }

    static double bisection(double a, double b, double eps) {
        double fa = f(a);
        double fb = f(b);

        if (fa == 0) return a;
        if (fb == 0) return b;
        if (fa * fb > 0) {
            throw new RuntimeException("На отрезке нет смены знака, бисекция неприменима.");
        }

        while ((b - a) > eps) {
            double m = (a + b) / 2.0;
            double fm = f(m);

            if (fm == 0) return m;

            if (fa * fm < 0) {
                b = m;
                fb = fm;
            } else {
                a = m;
                fa = fm;
            }
        }
        return (a + b) / 2.0;
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        double a = -1.0;
        double b = 0.0;
        double eps = 1e-7;

        double x = bisection(a, b, eps);

        System.out.printf("Корень на [%.1f, %.1f] ≈ %.10f%n", a, b, x);
        System.out.printf("Проверка f(x) ≈ %.10f%n", f(x));
    }
}
