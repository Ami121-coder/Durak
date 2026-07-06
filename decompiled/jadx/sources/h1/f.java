package h1;

import androidx.media3.extractor.metadata.emsg.EventMessage;

/* loaded from: classes.dex */
public final class f {
    public final EventMessage[] a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f9340b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9341c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9342d;

    /* renamed from: e, reason: collision with root package name */
    public final long f9343e;

    public f(String str, String str2, long j2, long[] jArr, EventMessage[] eventMessageArr) {
        this.f9341c = str;
        this.f9342d = str2;
        this.f9343e = j2;
        this.f9340b = jArr;
        this.a = eventMessageArr;
    }

    public String a() {
        return this.f9341c + "/" + this.f9342d;
    }
}
