package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.source.r;
import java.io.IOException;

/* loaded from: classes.dex */
public final class ExoPlaybackException extends PlaybackException {

    /* renamed from: h, reason: collision with root package name */
    private static final String f6059h = y0.n0.t0(1001);

    /* renamed from: i, reason: collision with root package name */
    private static final String f6060i = y0.n0.t0(1002);

    /* renamed from: j, reason: collision with root package name */
    private static final String f6061j = y0.n0.t0(1003);

    /* renamed from: k, reason: collision with root package name */
    private static final String f6062k = y0.n0.t0(1004);

    /* renamed from: l, reason: collision with root package name */
    private static final String f6063l = y0.n0.t0(1005);

    /* renamed from: m, reason: collision with root package name */
    private static final String f6064m = y0.n0.t0(1006);
    final boolean isRecoverable;
    public final r.b mediaPeriodId;
    public final androidx.media3.common.a rendererFormat;
    public final int rendererFormatSupport;
    public final int rendererIndex;
    public final String rendererName;
    public final int type;

    private ExoPlaybackException(int i4, Throwable th, int i5) {
        this(i4, th, null, i5, null, -1, null, 4, false);
    }

    private ExoPlaybackException(int i4, Throwable th, String str, int i5, String str2, int i6, androidx.media3.common.a aVar, int i7, boolean z4) {
        this(f(i4, str, str2, i6, aVar, i7), th, i5, i4, str2, i6, aVar, i7, null, SystemClock.elapsedRealtime(), z4);
    }

    private ExoPlaybackException(String str, Throwable th, int i4, int i5, String str2, int i6, androidx.media3.common.a aVar, int i7, r.b bVar, long j2, boolean z4) {
        super(str, th, i4, Bundle.EMPTY, j2);
        y0.a.a(!z4 || i5 == 1);
        y0.a.a(th != null || i5 == 3);
        this.type = i5;
        this.rendererName = str2;
        this.rendererIndex = i6;
        this.rendererFormat = aVar;
        this.rendererFormatSupport = i7;
        this.mediaPeriodId = bVar;
        this.isRecoverable = z4;
    }

    public static ExoPlaybackException b(String str) {
        return new ExoPlaybackException(3, null, str, 1001, null, -1, null, 4, false);
    }

    public static ExoPlaybackException c(Throwable th, String str, int i4, androidx.media3.common.a aVar, int i5, boolean z4, int i6) {
        return new ExoPlaybackException(1, th, null, i6, str, i4, aVar, aVar == null ? 4 : i5, z4);
    }

    public static ExoPlaybackException d(IOException iOException, int i4) {
        return new ExoPlaybackException(0, iOException, i4);
    }

    public static ExoPlaybackException e(RuntimeException runtimeException, int i4) {
        return new ExoPlaybackException(2, runtimeException, i4);
    }

    private static String f(int i4, String str, String str2, int i5, androidx.media3.common.a aVar, int i6) {
        String str3;
        if (i4 == 0) {
            str3 = "Source error";
        } else if (i4 != 1) {
            str3 = i4 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i5 + ", format=" + aVar + ", format_supported=" + y0.n0.W(i6);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ExoPlaybackException a(r.b bVar) {
        return new ExoPlaybackException((String) y0.n0.h(getMessage()), getCause(), this.errorCode, this.type, this.rendererName, this.rendererIndex, this.rendererFormat, this.rendererFormatSupport, bVar, this.timestampMs, this.isRecoverable);
    }
}
