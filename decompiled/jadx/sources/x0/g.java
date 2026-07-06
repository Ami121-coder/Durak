package x0;

import android.os.Bundle;
import y0.n0;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: d, reason: collision with root package name */
    private static final String f14471d = n0.t0(0);

    /* renamed from: e, reason: collision with root package name */
    private static final String f14472e = n0.t0(1);

    /* renamed from: f, reason: collision with root package name */
    private static final String f14473f = n0.t0(2);
    public int a;

    /* renamed from: b, reason: collision with root package name */
    public int f14474b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14475c;

    public g(int i4, int i5, int i6) {
        this.a = i4;
        this.f14474b = i5;
        this.f14475c = i6;
    }

    public static g a(Bundle bundle) {
        return new g(bundle.getInt(f14471d), bundle.getInt(f14472e), bundle.getInt(f14473f));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putInt(f14471d, this.a);
        bundle.putInt(f14472e, this.f14474b);
        bundle.putInt(f14473f, this.f14475c);
        return bundle;
    }
}
