package androidx.media3.exoplayer.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL31;
import v0.u;
import y0.n0;

/* loaded from: classes.dex */
public final class j {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6662b;

    /* renamed from: c, reason: collision with root package name */
    public final String f6663c;

    /* renamed from: d, reason: collision with root package name */
    public final MediaCodecInfo.CodecCapabilities f6664d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f6665e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f6666f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f6667g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f6668h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f6669i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f6670j;

    /* renamed from: k, reason: collision with root package name */
    private final boolean f6671k;

    j(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.a = (String) y0.a.e(str);
        this.f6662b = str2;
        this.f6663c = str3;
        this.f6664d = codecCapabilities;
        this.f6668h = z4;
        this.f6669i = z5;
        this.f6670j = z6;
        this.f6665e = z7;
        this.f6666f = z8;
        this.f6667g = z9;
        this.f6671k = u.q(str2);
    }

    private static boolean A(String str, int i4) {
        if ("video/hevc".equals(str) && 2 == i4) {
            String str2 = n0.b;
            if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean B(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(n0.b)) ? false : true;
    }

    public static j C(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        return new j(str, str2, str3, codecCapabilities, z4, z5, z6, (z7 || codecCapabilities == null || !h(codecCapabilities) || z(str)) ? false : true, codecCapabilities != null && s(codecCapabilities), z8 || (codecCapabilities != null && q(codecCapabilities)));
    }

    private static int a(String str, String str2, int i4) {
        if (i4 > 1 || ((n0.a >= 26 && i4 > 0) || "audio/mpeg".equals(str2) || "audio/3gpp".equals(str2) || "audio/amr-wb".equals(str2) || "audio/mp4a-latm".equals(str2) || "audio/vorbis".equals(str2) || "audio/opus".equals(str2) || "audio/raw".equals(str2) || "audio/flac".equals(str2) || "audio/g711-alaw".equals(str2) || "audio/g711-mlaw".equals(str2) || "audio/gsm".equals(str2))) {
            return i4;
        }
        int i5 = "audio/ac3".equals(str2) ? 6 : "audio/eac3".equals(str2) ? 16 : 30;
        y0.n.h("MediaCodecInfo", "AssumedMaxChannelAdjustment: " + str + ", [" + i4 + " to " + i5 + "]");
        return i5;
    }

    private static Point c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i4, int i5) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(n0.j(i4, widthAlignment) * widthAlignment, n0.j(i5, heightAlignment) * heightAlignment);
    }

    private static boolean d(MediaCodecInfo.VideoCapabilities videoCapabilities, int i4, int i5, double d3) {
        Point c2 = c(videoCapabilities, i4, i5);
        int i6 = c2.x;
        int i7 = c2.y;
        return (d3 == -1.0d || d3 < 1.0d) ? videoCapabilities.isSizeSupported(i6, i7) : videoCapabilities.areSizeAndRateSupported(i6, i7, Math.floor(d3));
    }

    private static MediaCodecInfo.CodecProfileLevel[] f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int intValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : videoCapabilities.getBitrateRange().getUpper().intValue();
        int i4 = intValue >= 180000000 ? 1024 : intValue >= 120000000 ? 512 : intValue >= 60000000 ? 256 : intValue >= 30000000 ? 128 : intValue >= 18000000 ? 64 : intValue >= 12000000 ? 32 : intValue >= 7200000 ? 16 : intValue >= 3600000 ? 8 : intValue >= 1800000 ? 4 : intValue >= 800000 ? 2 : 1;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i4;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    private static boolean h(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    private boolean k(androidx.media3.common.a aVar, boolean z4) {
        Pair r4 = MediaCodecUtil.r(aVar);
        if (r4 == null) {
            return true;
        }
        int intValue = ((Integer) r4.first).intValue();
        int intValue2 = ((Integer) r4.second).intValue();
        if ("video/dolby-vision".equals(aVar.f5726n)) {
            if (!"video/avc".equals(this.f6662b)) {
                intValue = "video/hevc".equals(this.f6662b) ? 2 : 8;
            }
            intValue2 = 0;
        }
        if (!this.f6671k && intValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] g4 = g();
        if (n0.a <= 23 && "video/x-vnd.on2.vp9".equals(this.f6662b) && g4.length == 0) {
            g4 = f(this.f6664d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : g4) {
            if (codecProfileLevel.profile == intValue && ((codecProfileLevel.level >= intValue2 || !z4) && !A(this.f6662b, intValue))) {
                return true;
            }
        }
        w("codec.profileLevel, " + aVar.f5722j + ", " + this.f6663c);
        return false;
    }

    private boolean o(androidx.media3.common.a aVar) {
        return this.f6662b.equals(aVar.f5726n) || this.f6662b.equals(MediaCodecUtil.m(aVar));
    }

    private static boolean q(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return n0.a >= 21 && r(codecCapabilities);
    }

    private static boolean r(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    private static boolean s(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return n0.a >= 21 && t(codecCapabilities);
    }

    private static boolean t(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    private void v(String str) {
        y0.n.b("MediaCodecInfo", "AssumedSupport [" + str + "] [" + this.a + ", " + this.f6662b + "] [" + n0.e + "]");
    }

    private void w(String str) {
        y0.n.b("MediaCodecInfo", "NoSupport [" + str + "] [" + this.a + ", " + this.f6662b + "] [" + n0.e + "]");
    }

    private static boolean x(String str) {
        return "audio/opus".equals(str);
    }

    private static boolean y(String str) {
        return n0.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    private static boolean z(String str) {
        if (n0.a <= 22) {
            String str2 = n0.d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    public Point b(int i4, int i5) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f6664d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return c(videoCapabilities, i4, i5);
    }

    public androidx.media3.exoplayer.p e(androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        int i4 = !n0.c(aVar.f5726n, aVar2.f5726n) ? 8 : 0;
        if (this.f6671k) {
            if (aVar.f5735w != aVar2.f5735w) {
                i4 |= 1024;
            }
            if (!this.f6665e && (aVar.f5732t != aVar2.f5732t || aVar.f5733u != aVar2.f5733u)) {
                i4 |= 512;
            }
            if ((!v0.h.h(aVar.A) || !v0.h.h(aVar2.A)) && !n0.c(aVar.A, aVar2.A)) {
                i4 |= GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT;
            }
            if (y(this.a) && !aVar.e(aVar2)) {
                i4 |= 2;
            }
            if (i4 == 0) {
                return new androidx.media3.exoplayer.p(this.a, aVar, aVar2, aVar.e(aVar2) ? 3 : 2, 0);
            }
        } else {
            if (aVar.B != aVar2.B) {
                i4 |= 4096;
            }
            if (aVar.C != aVar2.C) {
                i4 |= GL31.GL_SHADER_STORAGE_BARRIER_BIT;
            }
            if (aVar.D != aVar2.D) {
                i4 |= GL20.GL_COLOR_BUFFER_BIT;
            }
            if (i4 == 0 && "audio/mp4a-latm".equals(this.f6662b)) {
                Pair r4 = MediaCodecUtil.r(aVar);
                Pair r5 = MediaCodecUtil.r(aVar2);
                if (r4 != null && r5 != null) {
                    int intValue = ((Integer) r4.first).intValue();
                    int intValue2 = ((Integer) r5.first).intValue();
                    if (intValue == 42 && intValue2 == 42) {
                        return new androidx.media3.exoplayer.p(this.a, aVar, aVar2, 3, 0);
                    }
                }
            }
            if (!aVar.e(aVar2)) {
                i4 |= 32;
            }
            if (x(this.f6662b)) {
                i4 |= 2;
            }
            if (i4 == 0) {
                return new androidx.media3.exoplayer.p(this.a, aVar, aVar2, 1, 0);
            }
        }
        return new androidx.media3.exoplayer.p(this.a, aVar, aVar2, 0, i4);
    }

    public MediaCodecInfo.CodecProfileLevel[] g() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f6664d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    public boolean i(int i4) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f6664d;
        if (codecCapabilities == null) {
            w("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            w("channelCount.aCaps");
            return false;
        }
        if (a(this.a, this.f6662b, audioCapabilities.getMaxInputChannelCount()) >= i4) {
            return true;
        }
        w("channelCount.support, " + i4);
        return false;
    }

    public boolean j(int i4) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f6664d;
        if (codecCapabilities == null) {
            w("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            w("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i4)) {
            return true;
        }
        w("sampleRate.support, " + i4);
        return false;
    }

    public boolean l(androidx.media3.common.a aVar) {
        return o(aVar) && k(aVar, false);
    }

    public boolean m(androidx.media3.common.a aVar) {
        int i4;
        if (!o(aVar) || !k(aVar, true)) {
            return false;
        }
        if (!this.f6671k) {
            if (n0.a >= 21) {
                int i5 = aVar.C;
                if (i5 != -1 && !j(i5)) {
                    return false;
                }
                int i6 = aVar.B;
                if (i6 != -1 && !i(i6)) {
                    return false;
                }
            }
            return true;
        }
        int i7 = aVar.f5732t;
        if (i7 <= 0 || (i4 = aVar.f5733u) <= 0) {
            return true;
        }
        if (n0.a >= 21) {
            return u(i7, i4, aVar.f5734v);
        }
        boolean z4 = i7 * i4 <= MediaCodecUtil.P();
        if (!z4) {
            w("legacyFrameSize, " + aVar.f5732t + "x" + aVar.f5733u);
        }
        return z4;
    }

    public boolean n() {
        if (n0.a >= 29 && "video/x-vnd.on2.vp9".equals(this.f6662b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean p(androidx.media3.common.a aVar) {
        if (this.f6671k) {
            return this.f6665e;
        }
        Pair r4 = MediaCodecUtil.r(aVar);
        return r4 != null && ((Integer) r4.first).intValue() == 42;
    }

    public String toString() {
        return this.a;
    }

    public boolean u(int i4, int i5, double d3) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f6664d;
        if (codecCapabilities == null) {
            w("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            w("sizeAndRate.vCaps");
            return false;
        }
        if (n0.a >= 29) {
            int c2 = k.c(videoCapabilities, i4, i5, d3);
            if (c2 == 2) {
                return true;
            }
            if (c2 == 1) {
                w("sizeAndRate.cover, " + i4 + "x" + i5 + "@" + d3);
                return false;
            }
        }
        if (!d(videoCapabilities, i4, i5, d3)) {
            if (i4 >= i5 || !B(this.a) || !d(videoCapabilities, i5, i4, d3)) {
                w("sizeAndRate.support, " + i4 + "x" + i5 + "@" + d3);
                return false;
            }
            v("sizeAndRate.rotated, " + i4 + "x" + i5 + "@" + d3);
        }
        return true;
    }
}
