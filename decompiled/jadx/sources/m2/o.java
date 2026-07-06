package m2;

import java.nio.ByteBuffer;
import java.util.UUID;
import y0.b0;

/* loaded from: classes.dex */
public abstract class o {

    /* loaded from: classes.dex */
    public static final class a {
        public final UUID a;

        /* renamed from: b, reason: collision with root package name */
        public final int f12745b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f12746c;

        /* renamed from: d, reason: collision with root package name */
        public final UUID[] f12747d;

        a(UUID uuid, int i4, byte[] bArr, UUID[] uuidArr) {
            this.a = uuid;
            this.f12745b = i4;
            this.f12746c = bArr;
            this.f12747d = uuidArr;
        }
    }

    public static byte[] a(UUID uuid, byte[] bArr) {
        return b(uuid, null, bArr);
    }

    public static byte[] b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer allocate = ByteBuffer.allocate(length);
        allocate.putInt(length);
        allocate.putInt(1886614376);
        allocate.putInt(uuidArr != null ? 16777216 : 0);
        allocate.putLong(uuid.getMostSignificantBits());
        allocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            allocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                allocate.putLong(uuid2.getMostSignificantBits());
                allocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr == null || bArr.length == 0) {
            allocate.putInt(0);
        } else {
            allocate.putInt(bArr.length);
            allocate.put(bArr);
        }
        return allocate.array();
    }

    public static boolean c(byte[] bArr) {
        return d(bArr) != null;
    }

    public static a d(byte[] bArr) {
        UUID[] uuidArr;
        b0 b0Var = new b0(bArr);
        if (b0Var.g() < 32) {
            return null;
        }
        b0Var.U(0);
        int a3 = b0Var.a();
        int q4 = b0Var.q();
        if (q4 != a3) {
            y0.n.h("PsshAtomUtil", "Advertised atom size (" + q4 + ") does not match buffer size: " + a3);
            return null;
        }
        int q5 = b0Var.q();
        if (q5 != 1886614376) {
            y0.n.h("PsshAtomUtil", "Atom type is not pssh: " + q5);
            return null;
        }
        int c2 = m2.a.c(b0Var.q());
        if (c2 > 1) {
            y0.n.h("PsshAtomUtil", "Unsupported pssh version: " + c2);
            return null;
        }
        UUID uuid = new UUID(b0Var.A(), b0Var.A());
        if (c2 == 1) {
            int L = b0Var.L();
            uuidArr = new UUID[L];
            for (int i4 = 0; i4 < L; i4++) {
                uuidArr[i4] = new UUID(b0Var.A(), b0Var.A());
            }
        } else {
            uuidArr = null;
        }
        int L2 = b0Var.L();
        int a5 = b0Var.a();
        if (L2 == a5) {
            byte[] bArr2 = new byte[L2];
            b0Var.l(bArr2, 0, L2);
            return new a(uuid, c2, bArr2, uuidArr);
        }
        y0.n.h("PsshAtomUtil", "Atom data size (" + L2 + ") does not match the bytes left: " + a5);
        return null;
    }

    public static byte[] e(byte[] bArr, UUID uuid) {
        a d3 = d(bArr);
        if (d3 == null) {
            return null;
        }
        if (uuid.equals(d3.a)) {
            return d3.f12746c;
        }
        y0.n.h("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + d3.a + ".");
        return null;
    }

    public static UUID f(byte[] bArr) {
        a d3 = d(bArr);
        if (d3 == null) {
            return null;
        }
        return d3.a;
    }

    public static int g(byte[] bArr) {
        a d3 = d(bArr);
        if (d3 == null) {
            return -1;
        }
        return d3.f12745b;
    }
}
