package v1;

import androidx.media3.common.DrmInitData;
import androidx.media3.common.a;
import com.badlogic.gdx.graphics.GL31;
import com.badlogic.gdx.net.HttpStatus;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public abstract class c {
    private static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT, 960, 800, 800, 480, HttpStatus.SC_BAD_REQUEST, HttpStatus.SC_BAD_REQUEST, GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT};

    /* loaded from: classes.dex */
    public static final class b {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14160b;

        /* renamed from: c, reason: collision with root package name */
        public final int f14161c;

        /* renamed from: d, reason: collision with root package name */
        public final int f14162d;

        /* renamed from: e, reason: collision with root package name */
        public final int f14163e;

        private b(int i4, int i5, int i6, int i7, int i8) {
            this.a = i4;
            this.f14161c = i5;
            this.f14160b = i6;
            this.f14162d = i7;
            this.f14163e = i8;
        }
    }

    public static void a(int i4, y0.b0 b0Var) {
        b0Var.Q(7);
        byte[] e4 = b0Var.e();
        e4[0] = -84;
        e4[1] = 64;
        e4[2] = -1;
        e4[3] = -1;
        e4[4] = (byte) ((i4 >> 16) & 255);
        e4[5] = (byte) ((i4 >> 8) & 255);
        e4[6] = (byte) (i4 & 255);
    }

    public static androidx.media3.common.a b(y0.b0 b0Var, String str, String str2, DrmInitData drmInitData) {
        b0Var.V(1);
        return new a.b().a0(str).o0("audio/ac4").N(2).p0(((b0Var.H() & 32) >> 5) == 1 ? 48000 : 44100).U(drmInitData).e0(str2).K();
    }

    public static int c(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[16];
        int position = byteBuffer.position();
        byteBuffer.get(bArr);
        byteBuffer.position(position);
        return d(new y0.a0(bArr)).f14163e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0080, code lost:
    
        if (r11 != 11) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0088, code lost:
    
        if (r11 != 11) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008d, code lost:
    
        if (r11 != 8) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static v1.c.b d(y0.a0 r11) {
        /*
            r0 = 16
            int r1 = r11.h(r0)
            int r0 = r11.h(r0)
            r2 = 65535(0xffff, float:9.1834E-41)
            r3 = 4
            if (r0 != r2) goto L18
            r0 = 24
            int r0 = r11.h(r0)
            r2 = 7
            goto L19
        L18:
            r2 = r3
        L19:
            int r0 = r0 + r2
            r2 = 44097(0xac41, float:6.1793E-41)
            if (r1 != r2) goto L21
            int r0 = r0 + 2
        L21:
            r8 = r0
            r0 = 2
            int r1 = r11.h(r0)
            r2 = 3
            if (r1 != r2) goto L2f
            int r4 = f(r11, r0)
            int r1 = r1 + r4
        L2f:
            r5 = r1
            r1 = 10
            int r1 = r11.h(r1)
            boolean r4 = r11.g()
            if (r4 == 0) goto L45
            int r4 = r11.h(r2)
            if (r4 <= 0) goto L45
            r11.r(r0)
        L45:
            boolean r4 = r11.g()
            r6 = 44100(0xac44, float:6.1797E-41)
            r7 = 48000(0xbb80, float:6.7262E-41)
            if (r4 == 0) goto L53
            r9 = r7
            goto L54
        L53:
            r9 = r6
        L54:
            int r11 = r11.h(r3)
            if (r9 != r6) goto L63
            r4 = 13
            if (r11 != r4) goto L63
            int[] r0 = v1.c.a
            r11 = r0[r11]
            goto L91
        L63:
            if (r9 != r7) goto L90
            int[] r4 = v1.c.a
            int r6 = r4.length
            if (r11 >= r6) goto L90
            r4 = r4[r11]
            int r1 = r1 % 5
            r6 = 8
            r7 = 1
            if (r1 == r7) goto L8b
            r7 = 11
            if (r1 == r0) goto L86
            if (r1 == r2) goto L8b
            if (r1 == r3) goto L7c
            goto L84
        L7c:
            if (r11 == r2) goto L82
            if (r11 == r6) goto L82
            if (r11 != r7) goto L84
        L82:
            int r4 = r4 + 1
        L84:
            r11 = r4
            goto L91
        L86:
            if (r11 == r6) goto L82
            if (r11 != r7) goto L84
            goto L82
        L8b:
            if (r11 == r2) goto L82
            if (r11 != r6) goto L84
            goto L82
        L90:
            r11 = 0
        L91:
            v1.c$b r0 = new v1.c$b
            r6 = 2
            r10 = 0
            r4 = r0
            r7 = r9
            r9 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v1.c.d(y0.a0):v1.c$b");
    }

    public static int e(byte[] bArr, int i4) {
        int i5 = 7;
        if (bArr.length < 7) {
            return -1;
        }
        int i6 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
        if (i6 == 65535) {
            i6 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
        } else {
            i5 = 4;
        }
        if (i4 == 44097) {
            i5 += 2;
        }
        return i6 + i5;
    }

    private static int f(y0.a0 a0Var, int i4) {
        int i5 = 0;
        while (true) {
            int h4 = i5 + a0Var.h(i4);
            if (!a0Var.g()) {
                return h4;
            }
            i5 = (h4 + 1) << i4;
        }
    }
}
