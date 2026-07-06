package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioManager;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.audio.d;
import f1.u;
import f1.v;
import y0.n0;

/* loaded from: classes.dex */
public final class i implements DefaultAudioSink.d {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private Boolean f6212b;

    /* loaded from: classes.dex */
    private static final class a {
        public static d a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z4) {
            return !u.a(audioFormat, audioAttributes) ? d.f6168d : new d.b().e(true).g(z4).d();
        }
    }

    /* loaded from: classes.dex */
    private static final class b {
        public static d a(AudioFormat audioFormat, AudioAttributes audioAttributes, boolean z4) {
            int a = v.a(audioFormat, audioAttributes);
            if (a == 0) {
                return d.f6168d;
            }
            return new d.b().e(true).f(n0.a > 32 && a == 2).g(z4).d();
        }
    }

    public i(Context context) {
        this.a = context;
    }

    private boolean b(Context context) {
        Boolean bool = this.f6212b;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context != null) {
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            if (audioManager != null) {
                String parameters = audioManager.getParameters("offloadVariableRateSupported");
                this.f6212b = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                this.f6212b = Boolean.FALSE;
            }
        } else {
            this.f6212b = Boolean.FALSE;
        }
        return this.f6212b.booleanValue();
    }

    @Override // androidx.media3.exoplayer.audio.DefaultAudioSink.d
    public d a(androidx.media3.common.a aVar, v0.b bVar) {
        y0.a.e(aVar);
        y0.a.e(bVar);
        int i4 = n0.a;
        if (i4 < 29 || aVar.C == -1) {
            return d.f6168d;
        }
        boolean b2 = b(this.a);
        int d3 = v0.u.d((String) y0.a.e(aVar.f5726n), aVar.f5722j);
        if (d3 == 0 || i4 < n0.J(d3)) {
            return d.f6168d;
        }
        int L = n0.L(aVar.B);
        if (L == 0) {
            return d.f6168d;
        }
        try {
            AudioFormat K = n0.K(aVar.C, L, d3);
            return i4 >= 31 ? b.a(K, bVar.a().a, b2) : a.a(K, bVar.a().a, b2);
        } catch (IllegalArgumentException unused) {
            return d.f6168d;
        }
    }
}
