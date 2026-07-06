package v0;

import y0.n0;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: d, reason: collision with root package name */
    public static final v f14109d = new v(1.0f);

    /* renamed from: e, reason: collision with root package name */
    private static final String f14110e = n0.t0(0);

    /* renamed from: f, reason: collision with root package name */
    private static final String f14111f = n0.t0(1);
    public final float a;

    /* renamed from: b, reason: collision with root package name */
    public final float f14112b;

    /* renamed from: c, reason: collision with root package name */
    private final int f14113c;

    public v(float f4) {
        this(f4, 1.0f);
    }

    public v(float f4, float f5) {
        y0.a.a(f4 > 0.0f);
        y0.a.a(f5 > 0.0f);
        this.a = f4;
        this.f14112b = f5;
        this.f14113c = Math.round(f4 * 1000.0f);
    }

    public long a(long j2) {
        return j2 * this.f14113c;
    }

    public v b(float f4) {
        return new v(f4, this.f14112b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v.class != obj.getClass()) {
            return false;
        }
        v vVar = (v) obj;
        return this.a == vVar.a && this.f14112b == vVar.f14112b;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.a)) * 31) + Float.floatToRawIntBits(this.f14112b);
    }

    public String toString() {
        return n0.F("PlaybackParameters(speed=%.2f, pitch=%.2f)", new Object[]{Float.valueOf(this.a), Float.valueOf(this.f14112b)});
    }
}
