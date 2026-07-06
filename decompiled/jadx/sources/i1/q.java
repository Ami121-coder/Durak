package i1;

import d1.b;
import java.util.UUID;
import y0.n0;

/* loaded from: classes.dex */
public final class q implements b {

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f9476d;
    public final UUID a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f9477b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f9478c;

    static {
        boolean z4;
        if ("Amazon".equals(n0.c)) {
            String str = n0.d;
            if ("AFTM".equals(str) || "AFTB".equals(str)) {
                z4 = true;
                f9476d = z4;
            }
        }
        z4 = false;
        f9476d = z4;
    }

    public q(UUID uuid, byte[] bArr, boolean z4) {
        this.a = uuid;
        this.f9477b = bArr;
        this.f9478c = z4;
    }
}
