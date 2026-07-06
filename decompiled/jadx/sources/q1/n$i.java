package q1;

import java.util.List;

/* JADX INFO: Access modifiers changed from: private */
/* loaded from: classes.dex */
public abstract class n$i {

    /* renamed from: b, reason: collision with root package name */
    public final int f13222b;

    /* renamed from: c, reason: collision with root package name */
    public final v0.c0 f13223c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13224d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.media3.common.a f13225e;

    /* loaded from: classes.dex */
    public interface a {
        List a(int i4, v0.c0 c0Var, int[] iArr);
    }

    public n$i(int i4, v0.c0 c0Var, int i5) {
        this.f13222b = i4;
        this.f13223c = c0Var;
        this.f13224d = i5;
        this.f13225e = c0Var.a(i5);
    }

    public abstract int a();

    public abstract boolean b(n$i n_i);
}
