package s;

import java.util.Arrays;

/* loaded from: classes.dex */
public class c {

    /* renamed from: b, reason: collision with root package name */
    static c f13453b = new c();

    /* renamed from: c, reason: collision with root package name */
    public static String[] f13454c = {"standard", "accelerate", "decelerate", "linear"};
    String a = "identity";

    /* loaded from: classes.dex */
    static class a extends c {

        /* renamed from: h, reason: collision with root package name */
        private static double f13455h = 0.01d;

        /* renamed from: i, reason: collision with root package name */
        private static double f13456i = 1.0E-4d;

        /* renamed from: d, reason: collision with root package name */
        double f13457d;

        /* renamed from: e, reason: collision with root package name */
        double f13458e;

        /* renamed from: f, reason: collision with root package name */
        double f13459f;

        /* renamed from: g, reason: collision with root package name */
        double f13460g;

        a(String str) {
            this.a = str;
            int indexOf = str.indexOf(40);
            int indexOf2 = str.indexOf(44, indexOf);
            this.f13457d = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
            int i4 = indexOf2 + 1;
            int indexOf3 = str.indexOf(44, i4);
            this.f13458e = Double.parseDouble(str.substring(i4, indexOf3).trim());
            int i5 = indexOf3 + 1;
            int indexOf4 = str.indexOf(44, i5);
            this.f13459f = Double.parseDouble(str.substring(i5, indexOf4).trim());
            int i6 = indexOf4 + 1;
            this.f13460g = Double.parseDouble(str.substring(i6, str.indexOf(41, i6)).trim());
        }

        private double d(double d3) {
            double d4 = 1.0d - d3;
            double d5 = 3.0d * d4;
            return (this.f13457d * d4 * d5 * d3) + (this.f13459f * d5 * d3 * d3) + (d3 * d3 * d3);
        }

        private double e(double d3) {
            double d4 = 1.0d - d3;
            double d5 = 3.0d * d4;
            return (this.f13458e * d4 * d5 * d3) + (this.f13460g * d5 * d3 * d3) + (d3 * d3 * d3);
        }

        @Override // s.c
        public double a(double d3) {
            if (d3 <= 0.0d) {
                return 0.0d;
            }
            if (d3 >= 1.0d) {
                return 1.0d;
            }
            double d4 = 0.5d;
            double d5 = 0.5d;
            while (d4 > f13455h) {
                d4 *= 0.5d;
                d5 = d(d5) < d3 ? d5 + d4 : d5 - d4;
            }
            double d6 = d5 - d4;
            double d7 = d(d6);
            double d8 = d5 + d4;
            double d9 = d(d8);
            double e4 = e(d6);
            return (((e(d8) - e4) * (d3 - d7)) / (d9 - d7)) + e4;
        }

        @Override // s.c
        public double b(double d3) {
            double d4 = 0.5d;
            double d5 = 0.5d;
            while (d4 > f13456i) {
                d4 *= 0.5d;
                d5 = d(d5) < d3 ? d5 + d4 : d5 - d4;
            }
            double d6 = d5 - d4;
            double d7 = d5 + d4;
            return (e(d7) - e(d6)) / (d(d7) - d(d6));
        }
    }

    public static c c(String str) {
        if (str == null) {
            return null;
        }
        if (str.startsWith("cubic")) {
            return new a(str);
        }
        if (str.startsWith("spline")) {
            return new l(str);
        }
        if (str.startsWith("Schlick")) {
            return new i(str);
        }
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1354466595:
                if (str.equals("accelerate")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1263948740:
                if (str.equals("decelerate")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1197605014:
                if (str.equals("anticipate")) {
                    c2 = 2;
                    break;
                }
                break;
            case -1102672091:
                if (str.equals("linear")) {
                    c2 = 3;
                    break;
                }
                break;
            case -749065269:
                if (str.equals("overshoot")) {
                    c2 = 4;
                    break;
                }
                break;
            case 1312628413:
                if (str.equals("standard")) {
                    c2 = 5;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return new a("cubic(0.4, 0.05, 0.8, 0.7)");
            case 1:
                return new a("cubic(0.0, 0.0, 0.2, 0.95)");
            case 2:
                return new a("cubic(0.36, 0, 0.66, -0.56)");
            case 3:
                return new a("cubic(1, 1, 0, 0)");
            case 4:
                return new a("cubic(0.34, 1.56, 0.64, 1)");
            case 5:
                return new a("cubic(0.4, 0.0, 0.2, 1)");
            default:
                System.err.println("transitionEasing syntax error syntax:transitionEasing=\"cubic(1.0,0.5,0.0,0.6)\" or " + Arrays.toString(f13454c));
                return f13453b;
        }
    }

    public double a(double d3) {
        return d3;
    }

    public double b(double d3) {
        return 1.0d;
    }

    public String toString() {
        return this.a;
    }
}
