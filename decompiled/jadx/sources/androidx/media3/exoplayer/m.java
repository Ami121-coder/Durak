package androidx.media3.exoplayer;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.exoplayer.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class m {
    private final AudioManager a;

    /* renamed from: b, reason: collision with root package name */
    private final a f6504b;

    /* renamed from: c, reason: collision with root package name */
    private b f6505c;

    /* renamed from: d, reason: collision with root package name */
    private v0.b f6506d;

    /* renamed from: f, reason: collision with root package name */
    private int f6508f;

    /* renamed from: h, reason: collision with root package name */
    private AudioFocusRequest f6510h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f6511i;

    /* renamed from: g, reason: collision with root package name */
    private float f6509g = 1.0f;

    /* renamed from: e, reason: collision with root package name */
    private int f6507e = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class a implements AudioManager.OnAudioFocusChangeListener {
        private final Handler a;

        public a(Handler handler) {
            this.a = handler;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i4) {
            m.this.h(i4);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i4) {
            this.a.post(new Runnable() { // from class: androidx.media3.exoplayer.l
                @Override // java.lang.Runnable
                public final void run() {
                    m.a.this.b(i4);
                }
            });
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void D(float f4);

        void E(int i4);
    }

    public m(Context context, Handler handler, b bVar) {
        this.a = (AudioManager) y0.a.e((AudioManager) context.getApplicationContext().getSystemService("audio"));
        this.f6505c = bVar;
        this.f6504b = new a(handler);
    }

    private void a() {
        this.a.abandonAudioFocus(this.f6504b);
    }

    private void b() {
        int i4 = this.f6507e;
        if (i4 == 1 || i4 == 0) {
            return;
        }
        if (y0.n0.a >= 26) {
            c();
        } else {
            a();
        }
    }

    private void c() {
        AudioFocusRequest audioFocusRequest = this.f6510h;
        if (audioFocusRequest != null) {
            this.a.abandonAudioFocusRequest(audioFocusRequest);
        }
    }

    private static int e(v0.b bVar) {
        if (bVar == null) {
            return 0;
        }
        switch (bVar.f13794c) {
            case 0:
                y0.n.h("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                return 1;
            case 1:
            case 14:
                return 1;
            case 2:
            case 4:
                return 2;
            case 3:
                return 0;
            case 11:
                if (bVar.a == 1) {
                    return 2;
                }
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 13:
                return 3;
            case 15:
            default:
                y0.n.h("AudioFocusManager", "Unidentified audio usage: " + bVar.f13794c);
                return 0;
            case 16:
                return 4;
        }
    }

    private void f(int i4) {
        b bVar = this.f6505c;
        if (bVar != null) {
            bVar.E(i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(int i4) {
        if (i4 == -3 || i4 == -2) {
            if (i4 != -2 && !q()) {
                n(4);
                return;
            } else {
                f(0);
                n(3);
                return;
            }
        }
        if (i4 == -1) {
            f(-1);
            b();
            n(1);
        } else if (i4 == 1) {
            n(2);
            f(1);
        } else {
            y0.n.h("AudioFocusManager", "Unknown focus change type: " + i4);
        }
    }

    private int j() {
        if (this.f6507e == 2) {
            return 1;
        }
        if ((y0.n0.a >= 26 ? l() : k()) == 1) {
            n(2);
            return 1;
        }
        n(1);
        return -1;
    }

    private int k() {
        return this.a.requestAudioFocus(this.f6504b, y0.n0.i0(((v0.b) y0.a.e(this.f6506d)).f13794c), this.f6508f);
    }

    private int l() {
        AudioFocusRequest.Builder a3;
        AudioFocusRequest.Builder audioAttributes;
        AudioFocusRequest.Builder willPauseWhenDucked;
        AudioFocusRequest.Builder onAudioFocusChangeListener;
        AudioFocusRequest build;
        int requestAudioFocus;
        AudioFocusRequest audioFocusRequest = this.f6510h;
        if (audioFocusRequest == null || this.f6511i) {
            if (audioFocusRequest == null) {
                e.a();
                a3 = c.a(this.f6508f);
            } else {
                e.a();
                a3 = d.a(this.f6510h);
            }
            boolean q4 = q();
            audioAttributes = a3.setAudioAttributes(((v0.b) y0.a.e(this.f6506d)).a().a);
            willPauseWhenDucked = audioAttributes.setWillPauseWhenDucked(q4);
            onAudioFocusChangeListener = willPauseWhenDucked.setOnAudioFocusChangeListener(this.f6504b);
            build = onAudioFocusChangeListener.build();
            this.f6510h = build;
            this.f6511i = false;
        }
        requestAudioFocus = this.a.requestAudioFocus(this.f6510h);
        return requestAudioFocus;
    }

    private void n(int i4) {
        if (this.f6507e == i4) {
            return;
        }
        this.f6507e = i4;
        float f4 = i4 == 4 ? 0.2f : 1.0f;
        if (this.f6509g == f4) {
            return;
        }
        this.f6509g = f4;
        b bVar = this.f6505c;
        if (bVar != null) {
            bVar.D(f4);
        }
    }

    private boolean o(int i4) {
        return i4 != 1 && this.f6508f == 1;
    }

    private boolean q() {
        v0.b bVar = this.f6506d;
        return bVar != null && bVar.a == 1;
    }

    public float g() {
        return this.f6509g;
    }

    public void i() {
        this.f6505c = null;
        b();
        n(0);
    }

    public void m(v0.b bVar) {
        if (y0.n0.c(this.f6506d, bVar)) {
            return;
        }
        this.f6506d = bVar;
        int e4 = e(bVar);
        this.f6508f = e4;
        boolean z4 = true;
        if (e4 != 1 && e4 != 0) {
            z4 = false;
        }
        y0.a.b(z4, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public int p(boolean z4, int i4) {
        if (!o(i4)) {
            b();
            n(0);
            return 1;
        }
        if (z4) {
            return j();
        }
        int i5 = this.f6507e;
        if (i5 != 1) {
            return i5 != 3 ? 1 : 0;
        }
        return -1;
    }
}
