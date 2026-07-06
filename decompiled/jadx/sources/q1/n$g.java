package q1;

import android.content.Context;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;
import android.os.Handler;
import android.os.Looper;
import f1.m0;
import java.util.Objects;
import v0.b;
import y0.n0;

/* JADX INFO: Access modifiers changed from: private */
/* loaded from: classes.dex */
public class n$g {
    private final Spatializer a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f13209b;

    /* renamed from: c, reason: collision with root package name */
    private Handler f13210c;

    /* renamed from: d, reason: collision with root package name */
    private Spatializer$OnSpatializerStateChangedListener f13211d;

    /* loaded from: classes.dex */
    class a implements Spatializer$OnSpatializerStateChangedListener {
        final /* synthetic */ n a;

        a(n nVar) {
            this.a = nVar;
        }

        public void onSpatializerAvailableChanged(Spatializer spatializer, boolean z4) {
            n.A(this.a);
        }

        public void onSpatializerEnabledChanged(Spatializer spatializer, boolean z4) {
            n.A(this.a);
        }
    }

    private n$g(Spatializer spatializer) {
        this.a = spatializer;
        this.f13209b = p.a(spatializer) != 0;
    }

    public static n$g g(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return new n$g(o.a(audioManager));
    }

    public boolean a(b bVar, androidx.media3.common.a aVar) {
        int L = n0.L(("audio/eac3-joc".equals(aVar.f5726n) && aVar.B == 16) ? 12 : aVar.B);
        if (L == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(L);
        int i4 = aVar.C;
        if (i4 != -1) {
            channelMask.setSampleRate(i4);
        }
        return u.a(this.a, bVar.a().a, channelMask.build());
    }

    public void b(n nVar, Looper looper) {
        if (this.f13211d == null && this.f13210c == null) {
            this.f13211d = new a(nVar);
            Handler handler = new Handler(looper);
            this.f13210c = handler;
            Spatializer spatializer = this.a;
            Objects.requireNonNull(handler);
            q.a(spatializer, new m0(handler), this.f13211d);
        }
    }

    public boolean c() {
        return s.a(this.a);
    }

    public boolean d() {
        return t.a(this.a);
    }

    public boolean e() {
        return this.f13209b;
    }

    public void f() {
        Spatializer$OnSpatializerStateChangedListener spatializer$OnSpatializerStateChangedListener = this.f13211d;
        if (spatializer$OnSpatializerStateChangedListener == null || this.f13210c == null) {
            return;
        }
        r.a(this.a, spatializer$OnSpatializerStateChangedListener);
        ((Handler) n0.h(this.f13210c)).removeCallbacksAndMessages(null);
        this.f13210c = null;
        this.f13211d = null;
    }
}
