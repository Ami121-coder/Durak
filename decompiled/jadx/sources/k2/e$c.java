package k2;

import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import com.badlogic.gdx.net.HttpStatus;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import v1.s0;
import v1.t0;
import y0.b0;
import y0.n;

/* loaded from: classes.dex */
protected final class e$c {
    public byte[] O;
    public t0 U;
    public boolean V;
    public s0 Y;
    public int Z;
    public String a;

    /* renamed from: b, reason: collision with root package name */
    public String f12578b;

    /* renamed from: c, reason: collision with root package name */
    public int f12579c;

    /* renamed from: d, reason: collision with root package name */
    public int f12580d;

    /* renamed from: e, reason: collision with root package name */
    public int f12581e;

    /* renamed from: f, reason: collision with root package name */
    public int f12582f;

    /* renamed from: g, reason: collision with root package name */
    private int f12583g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f12584h;

    /* renamed from: i, reason: collision with root package name */
    public byte[] f12585i;

    /* renamed from: j, reason: collision with root package name */
    public s0.a f12586j;

    /* renamed from: k, reason: collision with root package name */
    public byte[] f12587k;

    /* renamed from: l, reason: collision with root package name */
    public DrmInitData f12588l;

    /* renamed from: m, reason: collision with root package name */
    public int f12589m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f12590n = -1;

    /* renamed from: o, reason: collision with root package name */
    public int f12591o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f12592p = -1;

    /* renamed from: q, reason: collision with root package name */
    public int f12593q = -1;

    /* renamed from: r, reason: collision with root package name */
    public int f12594r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f12595s = -1;

    /* renamed from: t, reason: collision with root package name */
    public float f12596t = 0.0f;

    /* renamed from: u, reason: collision with root package name */
    public float f12597u = 0.0f;

    /* renamed from: v, reason: collision with root package name */
    public float f12598v = 0.0f;

    /* renamed from: w, reason: collision with root package name */
    public byte[] f12599w = null;

    /* renamed from: x, reason: collision with root package name */
    public int f12600x = -1;

    /* renamed from: y, reason: collision with root package name */
    public boolean f12601y = false;

    /* renamed from: z, reason: collision with root package name */
    public int f12602z = -1;
    public int A = -1;
    public int B = -1;
    public int C = AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT;
    public int D = HttpStatus.SC_OK;
    public float E = -1.0f;
    public float F = -1.0f;
    public float G = -1.0f;
    public float H = -1.0f;
    public float I = -1.0f;
    public float J = -1.0f;
    public float K = -1.0f;
    public float L = -1.0f;
    public float M = -1.0f;
    public float N = -1.0f;
    public int P = 1;
    public int Q = -1;
    public int R = 8000;
    public long S = 0;
    public long T = 0;
    public boolean W = true;
    private String X = "eng";

    protected e$c() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        y0.a.e(this.Y);
    }

    private byte[] g(String str) {
        byte[] bArr = this.f12587k;
        if (bArr != null) {
            return bArr;
        }
        throw ParserException.a("Missing CodecPrivate for codec " + str, null);
    }

    private byte[] h() {
        if (this.E == -1.0f || this.F == -1.0f || this.G == -1.0f || this.H == -1.0f || this.I == -1.0f || this.J == -1.0f || this.K == -1.0f || this.L == -1.0f || this.M == -1.0f || this.N == -1.0f) {
            return null;
        }
        byte[] bArr = new byte[25];
        ByteBuffer order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        order.put((byte) 0);
        order.putShort((short) ((this.E * 50000.0f) + 0.5f));
        order.putShort((short) ((this.F * 50000.0f) + 0.5f));
        order.putShort((short) ((this.G * 50000.0f) + 0.5f));
        order.putShort((short) ((this.H * 50000.0f) + 0.5f));
        order.putShort((short) ((this.I * 50000.0f) + 0.5f));
        order.putShort((short) ((this.J * 50000.0f) + 0.5f));
        order.putShort((short) ((this.K * 50000.0f) + 0.5f));
        order.putShort((short) ((this.L * 50000.0f) + 0.5f));
        order.putShort((short) (this.M + 0.5f));
        order.putShort((short) (this.N + 0.5f));
        order.putShort((short) this.C);
        order.putShort((short) this.D);
        return bArr;
    }

    private static Pair k(b0 b0Var) {
        try {
            b0Var.V(16);
            long x4 = b0Var.x();
            if (x4 == 1482049860) {
                return new Pair("video/divx", null);
            }
            if (x4 == 859189832) {
                return new Pair("video/3gpp", null);
            }
            if (x4 != 826496599) {
                n.h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair("video/x-unknown", null);
            }
            byte[] e4 = b0Var.e();
            for (int f4 = b0Var.f() + 20; f4 < e4.length - 4; f4++) {
                if (e4[f4] == 0 && e4[f4 + 1] == 0 && e4[f4 + 2] == 1 && e4[f4 + 3] == 15) {
                    return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(e4, f4, e4.length)));
                }
            }
            throw ParserException.a("Failed to find FourCC VC1 initialization data", null);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw ParserException.a("Error parsing FourCC private data", null);
        }
    }

    private static boolean l(b0 b0Var) {
        try {
            int z4 = b0Var.z();
            if (z4 == 1) {
                return true;
            }
            if (z4 != 65534) {
                return false;
            }
            b0Var.U(24);
            if (b0Var.A() == e.h().getMostSignificantBits()) {
                if (b0Var.A() == e.h().getLeastSignificantBits()) {
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw ParserException.a("Error parsing MS/ACM codec private", null);
        }
    }

    private static List m(byte[] bArr) {
        int i4;
        int i5;
        try {
            if (bArr[0] != 2) {
                throw ParserException.a("Error parsing vorbis codec private", null);
            }
            int i6 = 0;
            int i7 = 1;
            while (true) {
                i4 = bArr[i7];
                if ((i4 & 255) != 255) {
                    break;
                }
                i6 += 255;
                i7++;
            }
            int i8 = i7 + 1;
            int i9 = i6 + (i4 & 255);
            int i10 = 0;
            while (true) {
                i5 = bArr[i8];
                if ((i5 & 255) != 255) {
                    break;
                }
                i10 += 255;
                i8++;
            }
            int i11 = i8 + 1;
            int i12 = i10 + (i5 & 255);
            if (bArr[i11] != 1) {
                throw ParserException.a("Error parsing vorbis codec private", null);
            }
            byte[] bArr2 = new byte[i9];
            System.arraycopy(bArr, i11, bArr2, 0, i9);
            int i13 = i11 + i9;
            if (bArr[i13] != 3) {
                throw ParserException.a("Error parsing vorbis codec private", null);
            }
            int i14 = i13 + i12;
            if (bArr[i14] != 5) {
                throw ParserException.a("Error parsing vorbis codec private", null);
            }
            byte[] bArr3 = new byte[bArr.length - i14];
            System.arraycopy(bArr, i14, bArr3, 0, bArr.length - i14);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(bArr2);
            arrayList.add(bArr3);
            return arrayList;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw ParserException.a("Error parsing vorbis codec private", null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(boolean z4) {
        return "A_OPUS".equals(this.f12578b) ? z4 : this.f12582f > 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x01dd. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x045a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i(v1.t r20, int r21) {
        /*
            Method dump skipped, instructions count: 1722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: k2.e$c.i(v1.t, int):void");
    }

    public void j() {
        t0 t0Var = this.U;
        if (t0Var != null) {
            t0Var.a(this.Y, this.f12586j);
        }
    }

    public void n() {
        t0 t0Var = this.U;
        if (t0Var != null) {
            t0Var.b();
        }
    }
}
