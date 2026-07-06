package androidx.media3.exoplayer.audio;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import y0.n0;

/* loaded from: classes.dex */
public final class b {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final f f6157b;

    /* renamed from: c, reason: collision with root package name */
    private final Handler f6158c;

    /* renamed from: d, reason: collision with root package name */
    private final c f6159d;

    /* renamed from: e, reason: collision with root package name */
    private final BroadcastReceiver f6160e;

    /* renamed from: f, reason: collision with root package name */
    private final d f6161f;

    /* renamed from: g, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.a f6162g;

    /* renamed from: h, reason: collision with root package name */
    private androidx.media3.exoplayer.audio.c f6163h;

    /* renamed from: i, reason: collision with root package name */
    private v0.b f6164i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f6165j;

    /* renamed from: androidx.media3.exoplayer.audio.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0054b {
        public static void a(Context context, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            ((AudioManager) y0.a.e((AudioManager) context.getSystemService("audio"))).registerAudioDeviceCallback(audioDeviceCallback, handler);
        }

        public static void b(Context context, AudioDeviceCallback audioDeviceCallback) {
            ((AudioManager) y0.a.e((AudioManager) context.getSystemService("audio"))).unregisterAudioDeviceCallback(audioDeviceCallback);
        }
    }

    /* loaded from: classes.dex */
    private final class c extends AudioDeviceCallback {
        private c() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            b bVar = b.this;
            bVar.f(androidx.media3.exoplayer.audio.a.g(bVar.a, b.this.f6164i, b.this.f6163h));
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (n0.r(audioDeviceInfoArr, b.this.f6163h)) {
                b.this.f6163h = null;
            }
            b bVar = b.this;
            bVar.f(androidx.media3.exoplayer.audio.a.g(bVar.a, b.this.f6164i, b.this.f6163h));
        }
    }

    /* loaded from: classes.dex */
    private final class d extends ContentObserver {
        private final ContentResolver a;

        /* renamed from: b, reason: collision with root package name */
        private final Uri f6166b;

        public d(Handler handler, ContentResolver contentResolver, Uri uri) {
            super(handler);
            this.a = contentResolver;
            this.f6166b = uri;
        }

        public void a() {
            this.a.registerContentObserver(this.f6166b, false, this);
        }

        public void b() {
            this.a.unregisterContentObserver(this);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z4) {
            b bVar = b.this;
            bVar.f(androidx.media3.exoplayer.audio.a.g(bVar.a, b.this.f6164i, b.this.f6163h));
        }
    }

    /* loaded from: classes.dex */
    private final class e extends BroadcastReceiver {
        private e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (isInitialStickyBroadcast()) {
                return;
            }
            b bVar = b.this;
            bVar.f(androidx.media3.exoplayer.audio.a.f(context, intent, bVar.f6164i, b.this.f6163h));
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        void a(androidx.media3.exoplayer.audio.a aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public b(Context context, f fVar, v0.b bVar, androidx.media3.exoplayer.audio.c cVar) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f6157b = (f) y0.a.e(fVar);
        this.f6164i = bVar;
        this.f6163h = cVar;
        Handler B = n0.B();
        this.f6158c = B;
        int i4 = n0.a;
        Object[] objArr = 0;
        this.f6159d = i4 >= 23 ? new c() : null;
        this.f6160e = i4 >= 21 ? new e() : null;
        Uri j2 = androidx.media3.exoplayer.audio.a.j();
        this.f6161f = j2 != null ? new d(B, applicationContext.getContentResolver(), j2) : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(androidx.media3.exoplayer.audio.a aVar) {
        if (!this.f6165j || aVar.equals(this.f6162g)) {
            return;
        }
        this.f6162g = aVar;
        this.f6157b.a(aVar);
    }

    public androidx.media3.exoplayer.audio.a g() {
        c cVar;
        if (this.f6165j) {
            return (androidx.media3.exoplayer.audio.a) y0.a.e(this.f6162g);
        }
        this.f6165j = true;
        d dVar = this.f6161f;
        if (dVar != null) {
            dVar.a();
        }
        if (n0.a >= 23 && (cVar = this.f6159d) != null) {
            C0054b.a(this.a, cVar, this.f6158c);
        }
        androidx.media3.exoplayer.audio.a f4 = androidx.media3.exoplayer.audio.a.f(this.a, this.f6160e != null ? this.a.registerReceiver(this.f6160e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, this.f6158c) : null, this.f6164i, this.f6163h);
        this.f6162g = f4;
        return f4;
    }

    public void h(v0.b bVar) {
        this.f6164i = bVar;
        f(androidx.media3.exoplayer.audio.a.g(this.a, bVar, this.f6163h));
    }

    public void i(AudioDeviceInfo audioDeviceInfo) {
        androidx.media3.exoplayer.audio.c cVar = this.f6163h;
        if (n0.c(audioDeviceInfo, cVar == null ? null : cVar.a)) {
            return;
        }
        androidx.media3.exoplayer.audio.c cVar2 = audioDeviceInfo != null ? new androidx.media3.exoplayer.audio.c(audioDeviceInfo) : null;
        this.f6163h = cVar2;
        f(androidx.media3.exoplayer.audio.a.g(this.a, this.f6164i, cVar2));
    }

    public void j() {
        c cVar;
        if (this.f6165j) {
            this.f6162g = null;
            if (n0.a >= 23 && (cVar = this.f6159d) != null) {
                C0054b.b(this.a, cVar);
            }
            BroadcastReceiver broadcastReceiver = this.f6160e;
            if (broadcastReceiver != null) {
                this.a.unregisterReceiver(broadcastReceiver);
            }
            d dVar = this.f6161f;
            if (dVar != null) {
                dVar.b();
            }
            this.f6165j = false;
        }
    }
}
