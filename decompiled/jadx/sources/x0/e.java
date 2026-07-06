package x0;

import android.os.Bundle;
import y0.n0;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    private static final String f14468c = n0.t0(0);

    /* renamed from: d, reason: collision with root package name */
    private static final String f14469d = n0.t0(1);
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final int f14470b;

    public e(String str, int i4) {
        this.a = str;
        this.f14470b = i4;
    }

    public static e a(Bundle bundle) {
        return new e((String) y0.a.e(bundle.getString(f14468c)), bundle.getInt(f14469d));
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(f14468c, this.a);
        bundle.putInt(f14469d, this.f14470b);
        return bundle;
    }
}
