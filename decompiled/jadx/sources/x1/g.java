package x1;

import androidx.media3.common.a;
import com.google.common.collect.ImmutableList;
import y0.b0;
import y0.n;
import y0.n0;

/* loaded from: classes.dex */
final class g implements a {
    public final androidx.media3.common.a a;

    public g(androidx.media3.common.a aVar) {
        this.a = aVar;
    }

    private static String a(int i4) {
        switch (i4) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return "video/mp4v-es";
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    private static String b(int i4) {
        if (i4 == 1) {
            return "audio/raw";
        }
        if (i4 == 85) {
            return "audio/mpeg";
        }
        if (i4 == 255) {
            return "audio/mp4a-latm";
        }
        if (i4 == 8192) {
            return "audio/ac3";
        }
        if (i4 != 8193) {
            return null;
        }
        return "audio/vnd.dts";
    }

    private static a c(b0 b0Var) {
        b0Var.V(4);
        int u2 = b0Var.u();
        int u4 = b0Var.u();
        b0Var.V(4);
        int u5 = b0Var.u();
        String a = a(u5);
        if (a != null) {
            a.b bVar = new a.b();
            bVar.v0(u2).Y(u4).o0(a);
            return new g(bVar.K());
        }
        n.h("StreamFormatChunk", "Ignoring track with unsupported compression " + u5);
        return null;
    }

    public static a d(int i4, b0 b0Var) {
        if (i4 == 2) {
            return c(b0Var);
        }
        if (i4 == 1) {
            return e(b0Var);
        }
        n.h("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + n0.n0(i4));
        return null;
    }

    private static a e(b0 b0Var) {
        int z4 = b0Var.z();
        String b2 = b(z4);
        if (b2 == null) {
            n.h("StreamFormatChunk", "Ignoring track with unsupported format tag " + z4);
            return null;
        }
        int z5 = b0Var.z();
        int u2 = b0Var.u();
        b0Var.V(6);
        int c02 = n0.c0(b0Var.z());
        int z6 = b0Var.a() > 0 ? b0Var.z() : 0;
        byte[] bArr = new byte[z6];
        b0Var.l(bArr, 0, z6);
        a.b bVar = new a.b();
        bVar.o0(b2).N(z5).p0(u2);
        if ("audio/raw".equals(b2) && c02 != 0) {
            bVar.i0(c02);
        }
        if ("audio/mp4a-latm".equals(b2) && z6 > 0) {
            bVar.b0(ImmutableList.of(bArr));
        }
        return new g(bVar.K());
    }

    @Override // x1.a
    public int getType() {
        return 1718776947;
    }
}
