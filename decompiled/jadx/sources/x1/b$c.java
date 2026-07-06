package x1;

import androidx.media3.common.ParserException;
import y0.b0;

/* loaded from: classes.dex */
class b$c {
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public int f14477b;

    /* renamed from: c, reason: collision with root package name */
    public int f14478c;

    private b$c() {
    }

    public void a(b0 b0Var) {
        this.a = b0Var.u();
        this.f14477b = b0Var.u();
        this.f14478c = 0;
    }

    public void b(b0 b0Var) {
        a(b0Var);
        if (this.a == 1414744396) {
            this.f14478c = b0Var.u();
            return;
        }
        throw ParserException.a("LIST expected, found: " + this.a, null);
    }
}
