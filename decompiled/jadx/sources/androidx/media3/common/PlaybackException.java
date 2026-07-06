package androidx.media3.common;

import android.os.Bundle;
import y0.n0;

/* loaded from: classes.dex */
public abstract class PlaybackException extends Exception {

    /* renamed from: b, reason: collision with root package name */
    private static final String f5683b = n0.t0(0);

    /* renamed from: c, reason: collision with root package name */
    private static final String f5684c = n0.t0(1);

    /* renamed from: d, reason: collision with root package name */
    private static final String f5685d = n0.t0(2);

    /* renamed from: e, reason: collision with root package name */
    private static final String f5686e = n0.t0(3);

    /* renamed from: f, reason: collision with root package name */
    private static final String f5687f = n0.t0(4);

    /* renamed from: g, reason: collision with root package name */
    private static final String f5688g = n0.t0(5);
    public final int errorCode;
    public final Bundle extras;
    public final long timestampMs;

    /* JADX INFO: Access modifiers changed from: protected */
    public PlaybackException(String str, Throwable th, int i4, Bundle bundle, long j2) {
        super(str, th);
        this.errorCode = i4;
        this.extras = bundle;
        this.timestampMs = j2;
    }
}
