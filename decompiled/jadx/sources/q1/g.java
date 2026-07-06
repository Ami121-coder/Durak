package q1;

import java.util.List;
import q1.n$i;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements n$i.a {
    public final /* synthetic */ n a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n$e f13165b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f13166c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int[] f13167d;

    public /* synthetic */ g(n nVar, n$e n_e, boolean z4, int[] iArr) {
        this.a = nVar;
        this.f13165b = n_e;
        this.f13166c = z4;
        this.f13167d = iArr;
    }

    @Override // q1.n$i.a
    public final List a(int i4, v0.c0 c0Var, int[] iArr) {
        return n.r(this.a, this.f13165b, this.f13166c, this.f13167d, i4, c0Var, iArr);
    }
}
