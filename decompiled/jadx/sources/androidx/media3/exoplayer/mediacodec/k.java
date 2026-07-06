package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodecInfo;
import androidx.media3.common.a;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import com.badlogic.gdx.graphics.GL20;
import java.util.List;
import y0.n0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class k {
    private static Boolean a;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i4, int i5, double d3) {
            List a = k1.g.a(videoCapabilities);
            if (a == null || a.isEmpty()) {
                return 0;
            }
            k1.f.a();
            int b2 = b(a, k1.e.a(i4, i5, (int) d3));
            if (b2 == 1 && k.a == null) {
                Boolean unused = k.a = Boolean.valueOf(c());
                if (k.a.booleanValue()) {
                    return 0;
                }
            }
            return b2;
        }

        private static int b(List list, MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                if (k1.i.a(k1.h.a(list.get(i4)), performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }

        private static boolean c() {
            List a;
            if (n0.a >= 35) {
                return false;
            }
            try {
                androidx.media3.common.a K = new a.b().o0("video/avc").K();
                if (K.f5726n != null) {
                    List v4 = MediaCodecUtil.v(l.a, K, false, false);
                    for (int i4 = 0; i4 < v4.size(); i4++) {
                        if (((j) v4.get(i4)).f6664d != null && ((j) v4.get(i4)).f6664d.getVideoCapabilities() != null && (a = k1.g.a(((j) v4.get(i4)).f6664d.getVideoCapabilities())) != null && !a.isEmpty()) {
                            k1.f.a();
                            return b(a, k1.e.a(GL20.GL_INVALID_ENUM, 720, 60)) == 1;
                        }
                    }
                }
            } catch (MediaCodecUtil.DecoderQueryException unused) {
            }
            return true;
        }
    }

    public static int c(MediaCodecInfo.VideoCapabilities videoCapabilities, int i4, int i5, double d3) {
        if (n0.a < 29) {
            return 0;
        }
        Boolean bool = a;
        if (bool == null || !bool.booleanValue()) {
            return a.a(videoCapabilities, i4, i5, d3);
        }
        return 0;
    }
}
