package androidx.media3.exoplayer;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.DefaultAudioSink;
import androidx.media3.exoplayer.mediacodec.h;
import j1.c;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class t implements u2 {
    private final Context a;

    /* renamed from: b, reason: collision with root package name */
    private final androidx.media3.exoplayer.mediacodec.g f7080b;

    /* renamed from: e, reason: collision with root package name */
    private boolean f7083e;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7085g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7086h;

    /* renamed from: c, reason: collision with root package name */
    private int f7081c = 0;

    /* renamed from: d, reason: collision with root package name */
    private long f7082d = 5000;

    /* renamed from: f, reason: collision with root package name */
    private androidx.media3.exoplayer.mediacodec.l f7084f = androidx.media3.exoplayer.mediacodec.l.a;

    public t(Context context) {
        this.a = context;
        this.f7080b = new androidx.media3.exoplayer.mediacodec.g(context);
    }

    @Override // androidx.media3.exoplayer.u2
    public q2[] a(Handler handler, androidx.media3.exoplayer.video.i iVar, androidx.media3.exoplayer.audio.e eVar, p1.h hVar, l1.b bVar) {
        ArrayList arrayList = new ArrayList();
        i(this.a, this.f7081c, this.f7084f, this.f7083e, handler, iVar, this.f7082d, arrayList);
        AudioSink c2 = c(this.a, this.f7085g, this.f7086h);
        if (c2 != null) {
            b(this.a, this.f7081c, this.f7084f, this.f7083e, c2, handler, eVar, arrayList);
        }
        h(this.a, hVar, handler.getLooper(), this.f7081c, arrayList);
        f(this.a, bVar, handler.getLooper(), this.f7081c, arrayList);
        d(this.a, this.f7081c, arrayList);
        e(arrayList);
        g(this.a, handler, this.f7081c, arrayList);
        return (q2[]) arrayList.toArray(new q2[0]);
    }

    protected void b(Context context, int i4, androidx.media3.exoplayer.mediacodec.l lVar, boolean z4, AudioSink audioSink, Handler handler, androidx.media3.exoplayer.audio.e eVar, ArrayList arrayList) {
        int i5;
        int i6;
        int i7;
        arrayList.add(new androidx.media3.exoplayer.audio.l(context, j(), lVar, z4, handler, eVar, audioSink));
        if (i4 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i4 == 2) {
            size--;
        }
        try {
            try {
                i5 = size + 1;
            } catch (ClassNotFoundException unused) {
            }
            try {
                arrayList.add(size, (q2) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class).newInstance(context));
                y0.n.f("DefaultRenderersFactory", "Loaded MidiRenderer.");
            } catch (ClassNotFoundException unused2) {
                size = i5;
                i5 = size;
                try {
                    i6 = i5 + 1;
                    try {
                        arrayList.add(i5, (q2) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.e.class, AudioSink.class).newInstance(handler, eVar, audioSink));
                        y0.n.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i5 = i6;
                        i6 = i5;
                        try {
                            i7 = i6 + 1;
                            arrayList.add(i6, (q2) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.e.class, AudioSink.class).newInstance(handler, eVar, audioSink));
                            y0.n.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                        } catch (ClassNotFoundException unused4) {
                        }
                        arrayList.add(i7, (q2) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.e.class, AudioSink.class).newInstance(handler, eVar, audioSink));
                        y0.n.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                    }
                } catch (ClassNotFoundException unused5) {
                }
                try {
                    i7 = i6 + 1;
                    arrayList.add(i6, (q2) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.e.class, AudioSink.class).newInstance(handler, eVar, audioSink));
                    y0.n.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                    arrayList.add(i7, (q2) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.e.class, AudioSink.class).newInstance(handler, eVar, audioSink));
                    y0.n.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                } catch (Exception e4) {
                    throw new RuntimeException("Error instantiating FLAC extension", e4);
                }
            }
            try {
                i6 = i5 + 1;
                arrayList.add(i5, (q2) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.e.class, AudioSink.class).newInstance(handler, eVar, audioSink));
                y0.n.f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                i7 = i6 + 1;
                try {
                    arrayList.add(i6, (q2) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.e.class, AudioSink.class).newInstance(handler, eVar, audioSink));
                    y0.n.f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                } catch (ClassNotFoundException unused6) {
                    i6 = i7;
                    i7 = i6;
                    arrayList.add(i7, (q2) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.e.class, AudioSink.class).newInstance(handler, eVar, audioSink));
                    y0.n.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                }
                try {
                    arrayList.add(i7, (q2) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, androidx.media3.exoplayer.audio.e.class, AudioSink.class).newInstance(handler, eVar, audioSink));
                    y0.n.f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
                } catch (ClassNotFoundException unused7) {
                } catch (Exception e5) {
                    throw new RuntimeException("Error instantiating FFmpeg extension", e5);
                }
            } catch (Exception e6) {
                throw new RuntimeException("Error instantiating Opus extension", e6);
            }
        } catch (Exception e7) {
            throw new RuntimeException("Error instantiating MIDI extension", e7);
        }
    }

    protected AudioSink c(Context context, boolean z4, boolean z5) {
        return new DefaultAudioSink.f(context).k(z4).j(z5).i();
    }

    protected void d(Context context, int i4, ArrayList arrayList) {
        arrayList.add(new u1.b());
    }

    protected void e(ArrayList arrayList) {
        arrayList.add(new j1.f(c.a.a, null));
    }

    protected void f(Context context, l1.b bVar, Looper looper, int i4, ArrayList arrayList) {
        arrayList.add(new l1.c(bVar, looper));
    }

    protected void g(Context context, Handler handler, int i4, ArrayList arrayList) {
    }

    protected void h(Context context, p1.h hVar, Looper looper, int i4, ArrayList arrayList) {
        arrayList.add(new p1.i(hVar, looper));
    }

    protected void i(Context context, int i4, androidx.media3.exoplayer.mediacodec.l lVar, boolean z4, Handler handler, androidx.media3.exoplayer.video.i iVar, long j2, ArrayList arrayList) {
        int i5;
        arrayList.add(new androidx.media3.exoplayer.video.f(context, j(), lVar, j2, z4, handler, iVar, 50));
        if (i4 == 0) {
            return;
        }
        int size = arrayList.size();
        if (i4 == 2) {
            size--;
        }
        try {
            try {
                i5 = size + 1;
                try {
                    arrayList.add(size, (q2) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, androidx.media3.exoplayer.video.i.class, Integer.TYPE).newInstance(Long.valueOf(j2), handler, iVar, 50));
                    y0.n.f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i5;
                    i5 = size;
                    try {
                        int i6 = i5 + 1;
                        try {
                            arrayList.add(i5, (q2) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, androidx.media3.exoplayer.video.i.class, Integer.TYPE).newInstance(Long.valueOf(j2), handler, iVar, 50));
                            y0.n.f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
                        } catch (ClassNotFoundException unused2) {
                            i5 = i6;
                            i6 = i5;
                            arrayList.add(i6, (q2) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(Long.TYPE, Handler.class, androidx.media3.exoplayer.video.i.class, Integer.TYPE).newInstance(Long.valueOf(j2), handler, iVar, 50));
                            y0.n.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                        }
                        arrayList.add(i6, (q2) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(Long.TYPE, Handler.class, androidx.media3.exoplayer.video.i.class, Integer.TYPE).newInstance(Long.valueOf(j2), handler, iVar, 50));
                        y0.n.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
                    } catch (Exception e4) {
                        throw new RuntimeException("Error instantiating AV1 extension", e4);
                    }
                }
            } catch (ClassNotFoundException unused3) {
            }
            try {
                int i62 = i5 + 1;
                arrayList.add(i5, (q2) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, androidx.media3.exoplayer.video.i.class, Integer.TYPE).newInstance(Long.valueOf(j2), handler, iVar, 50));
                y0.n.f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
            } catch (ClassNotFoundException unused4) {
            }
            try {
                arrayList.add(i62, (q2) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(Long.TYPE, Handler.class, androidx.media3.exoplayer.video.i.class, Integer.TYPE).newInstance(Long.valueOf(j2), handler, iVar, 50));
                y0.n.f("DefaultRenderersFactory", "Loaded FfmpegVideoRenderer.");
            } catch (ClassNotFoundException unused5) {
            } catch (Exception e5) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e5);
            }
        } catch (Exception e6) {
            throw new RuntimeException("Error instantiating VP9 extension", e6);
        }
    }

    protected h.b j() {
        return this.f7080b;
    }

    public final t k(boolean z4) {
        this.f7083e = z4;
        return this;
    }
}
