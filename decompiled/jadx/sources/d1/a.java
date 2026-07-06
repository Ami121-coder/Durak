package d1;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: b, reason: collision with root package name */
    private int f8869b;

    public final void f(int i4) {
        this.f8869b = i4 | this.f8869b;
    }

    public void g() {
        this.f8869b = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final boolean h(int i4) {
        return (this.f8869b & i4) == i4;
    }

    public final boolean i() {
        return h(268435456);
    }

    public final boolean j() {
        return h(4);
    }

    public final boolean k() {
        return h(134217728);
    }

    public final boolean l() {
        return h(1);
    }

    public final boolean m() {
        return h(536870912);
    }

    public final void n(int i4) {
        this.f8869b = i4;
    }
}
