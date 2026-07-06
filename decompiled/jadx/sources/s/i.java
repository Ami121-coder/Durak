package s;

/* loaded from: classes.dex */
public class i extends c {

    /* renamed from: d, reason: collision with root package name */
    double f13502d;

    /* renamed from: e, reason: collision with root package name */
    double f13503e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(String str) {
        this.a = str;
        int indexOf = str.indexOf(40);
        int indexOf2 = str.indexOf(44, indexOf);
        this.f13502d = Double.parseDouble(str.substring(indexOf + 1, indexOf2).trim());
        int i4 = indexOf2 + 1;
        this.f13503e = Double.parseDouble(str.substring(i4, str.indexOf(44, i4)).trim());
    }

    private double d(double d3) {
        double d4 = this.f13503e;
        if (d3 < d4) {
            double d5 = this.f13502d;
            return ((d5 * d4) * d4) / ((((d4 - d3) * d5) + d3) * ((d5 * (d4 - d3)) + d3));
        }
        double d6 = this.f13502d;
        return (((d4 - 1.0d) * d6) * (d4 - 1.0d)) / (((((-d6) * (d4 - d3)) - d3) + 1.0d) * ((((-d6) * (d4 - d3)) - d3) + 1.0d));
    }

    private double e(double d3) {
        double d4 = this.f13503e;
        return d3 < d4 ? (d4 * d3) / (d3 + (this.f13502d * (d4 - d3))) : ((1.0d - d4) * (d3 - 1.0d)) / ((1.0d - d3) - (this.f13502d * (d4 - d3)));
    }

    @Override // s.c
    public double a(double d3) {
        return e(d3);
    }

    @Override // s.c
    public double b(double d3) {
        return d(d3);
    }
}
