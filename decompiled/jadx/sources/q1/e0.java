package q1;

import androidx.media3.exoplayer.t2;
import y0.n0;

/* loaded from: classes.dex */
public final class e0 {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final t2[] f13161b;

    /* renamed from: c, reason: collision with root package name */
    public final y[] f13162c;

    /* renamed from: d, reason: collision with root package name */
    public final v0.e0 f13163d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f13164e;

    public e0(t2[] t2VarArr, y[] yVarArr, v0.e0 e0Var, Object obj) {
        y0.a.a(t2VarArr.length == yVarArr.length);
        this.f13161b = t2VarArr;
        this.f13162c = (y[]) yVarArr.clone();
        this.f13163d = e0Var;
        this.f13164e = obj;
        this.a = t2VarArr.length;
    }

    public boolean a(e0 e0Var) {
        if (e0Var == null || e0Var.f13162c.length != this.f13162c.length) {
            return false;
        }
        for (int i4 = 0; i4 < this.f13162c.length; i4++) {
            if (!b(e0Var, i4)) {
                return false;
            }
        }
        return true;
    }

    public boolean b(e0 e0Var, int i4) {
        return e0Var != null && n0.c(this.f13161b[i4], e0Var.f13161b[i4]) && n0.c(this.f13162c[i4], e0Var.f13162c[i4]);
    }

    public boolean c(int i4) {
        return this.f13161b[i4] != null;
    }
}
