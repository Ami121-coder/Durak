package p0;

import android.content.res.AssetManager;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.GL31;
import com.badlogic.gdx.graphics.GL32;
import com.badlogic.gdx.net.HttpStatus;
import com.badlogic.gdx.utils.compression.lzma.Base;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import p0.b;

/* loaded from: classes.dex */
public class a {
    private static final SimpleDateFormat U;
    private static final SimpleDateFormat V;
    private static final d[] Z;

    /* renamed from: a0, reason: collision with root package name */
    private static final d[] f13017a0;

    /* renamed from: b0, reason: collision with root package name */
    private static final d[] f13018b0;

    /* renamed from: c0, reason: collision with root package name */
    private static final d[] f13019c0;

    /* renamed from: d0, reason: collision with root package name */
    private static final d[] f13020d0;

    /* renamed from: e0, reason: collision with root package name */
    private static final d f13021e0;

    /* renamed from: f0, reason: collision with root package name */
    private static final d[] f13022f0;

    /* renamed from: g0, reason: collision with root package name */
    private static final d[] f13023g0;

    /* renamed from: h0, reason: collision with root package name */
    private static final d[] f13024h0;

    /* renamed from: i0, reason: collision with root package name */
    private static final d[] f13025i0;

    /* renamed from: j0, reason: collision with root package name */
    static final d[][] f13026j0;

    /* renamed from: k0, reason: collision with root package name */
    private static final d[] f13027k0;

    /* renamed from: l0, reason: collision with root package name */
    private static final HashMap[] f13028l0;

    /* renamed from: m0, reason: collision with root package name */
    private static final HashMap[] f13029m0;

    /* renamed from: n0, reason: collision with root package name */
    private static final Set f13030n0;

    /* renamed from: o0, reason: collision with root package name */
    private static final HashMap f13031o0;

    /* renamed from: p0, reason: collision with root package name */
    private static final Charset f13032p0;

    /* renamed from: q0, reason: collision with root package name */
    static final byte[] f13033q0;
    private static final byte[] r0;

    /* renamed from: s0, reason: collision with root package name */
    private static final Pattern f13034s0;

    /* renamed from: t0, reason: collision with root package name */
    private static final Pattern f13035t0;

    /* renamed from: u0, reason: collision with root package name */
    private static final Pattern f13036u0;

    /* renamed from: v0, reason: collision with root package name */
    private static final Pattern f13038v0;
    private String a;

    /* renamed from: b, reason: collision with root package name */
    private FileDescriptor f13043b;

    /* renamed from: c, reason: collision with root package name */
    private AssetManager.AssetInputStream f13044c;

    /* renamed from: d, reason: collision with root package name */
    private int f13045d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f13046e;

    /* renamed from: f, reason: collision with root package name */
    private final HashMap[] f13047f;

    /* renamed from: g, reason: collision with root package name */
    private Set f13048g;

    /* renamed from: h, reason: collision with root package name */
    private ByteOrder f13049h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f13050i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f13051j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f13052k;

    /* renamed from: l, reason: collision with root package name */
    private int f13053l;

    /* renamed from: m, reason: collision with root package name */
    private int f13054m;

    /* renamed from: n, reason: collision with root package name */
    private byte[] f13055n;

    /* renamed from: o, reason: collision with root package name */
    private int f13056o;

    /* renamed from: p, reason: collision with root package name */
    private int f13057p;

    /* renamed from: q, reason: collision with root package name */
    private int f13058q;

    /* renamed from: r, reason: collision with root package name */
    private int f13059r;

    /* renamed from: s, reason: collision with root package name */
    private int f13060s;

    /* renamed from: t, reason: collision with root package name */
    private c f13061t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f13062u;

    /* renamed from: v, reason: collision with root package name */
    private static final boolean f13037v = Log.isLoggable("ExifInterface", 3);

    /* renamed from: w, reason: collision with root package name */
    private static final List f13039w = Arrays.asList(1, 6, 3, 8);

    /* renamed from: x, reason: collision with root package name */
    private static final List f13040x = Arrays.asList(2, 7, 4, 5);

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f13041y = {8, 8, 8};

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f13042z = {4};
    public static final int[] A = {8};
    static final byte[] B = {-1, -40, -1};
    private static final byte[] C = {102, 116, 121, 112};
    private static final byte[] D = {109, 105, 102, 49};
    private static final byte[] E = {104, 101, 105, 99};
    private static final byte[] F = {97, 118, 105, 102};
    private static final byte[] G = {97, 118, 105, 115};
    private static final byte[] H = {79, 76, 89, 77, 80, 0};
    private static final byte[] I = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    private static final byte[] J = {-119, 80, 78, 71, 13, 10, 26, 10};
    static final byte[] K = "XML:com.adobe.xmp\u0000\u0000\u0000\u0000\u0000".getBytes(StandardCharsets.UTF_8);
    private static final byte[] L = {82, 73, 70, 70};
    private static final byte[] M = {87, 69, 66, 80};
    private static final byte[] N = {69, 88, 73, 70};
    private static final byte[] O = {-99, 1, 42};
    private static final byte[] P = "VP8X".getBytes(Charset.defaultCharset());
    private static final byte[] Q = "VP8L".getBytes(Charset.defaultCharset());
    private static final byte[] R = "VP8 ".getBytes(Charset.defaultCharset());
    private static final byte[] S = "ANIM".getBytes(Charset.defaultCharset());
    private static final byte[] T = "ANMF".getBytes(Charset.defaultCharset());
    private static final String[] W = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    private static final int[] X = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    private static final byte[] Y = {65, 83, 67, 73, 73, 0, 0, 0};

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: p0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0120a extends MediaDataSource {

        /* renamed from: b, reason: collision with root package name */
        long f13063b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f13064c;

        C0120a(f fVar) {
            this.f13064c = fVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // android.media.MediaDataSource
        public long getSize() {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j2, byte[] bArr, int i4, int i5) {
            if (i5 == 0) {
                return 0;
            }
            if (j2 < 0) {
                return -1;
            }
            try {
                long j4 = this.f13063b;
                if (j4 != j2) {
                    if (j4 >= 0 && j2 >= j4 + this.f13064c.available()) {
                        return -1;
                    }
                    this.f13064c.j(j2);
                    this.f13063b = j2;
                }
                if (i5 > this.f13064c.available()) {
                    i5 = this.f13064c.available();
                }
                int read = this.f13064c.read(bArr, i4, i5);
                if (read >= 0) {
                    this.f13063b += read;
                    return read;
                }
            } catch (IOException unused) {
            }
            this.f13063b = -1L;
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends InputStream implements DataInput {

        /* renamed from: b, reason: collision with root package name */
        protected final DataInputStream f13066b;

        /* renamed from: c, reason: collision with root package name */
        protected int f13067c;

        /* renamed from: d, reason: collision with root package name */
        private ByteOrder f13068d;

        /* renamed from: e, reason: collision with root package name */
        private byte[] f13069e;

        /* renamed from: f, reason: collision with root package name */
        private int f13070f;

        b(InputStream inputStream) {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        b(InputStream inputStream, ByteOrder byteOrder) {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.f13066b = dataInputStream;
            dataInputStream.mark(0);
            this.f13067c = 0;
            this.f13068d = byteOrder;
            this.f13070f = inputStream instanceof b ? ((b) inputStream).a() : -1;
        }

        b(byte[] bArr) {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
            this.f13070f = bArr.length;
        }

        public int a() {
            return this.f13070f;
        }

        @Override // java.io.InputStream
        public int available() {
            return this.f13066b.available();
        }

        public int b() {
            return this.f13067c;
        }

        public byte[] c() {
            byte[] bArr = new byte[1024];
            int i4 = 0;
            while (true) {
                if (i4 == bArr.length) {
                    bArr = Arrays.copyOf(bArr, bArr.length * 2);
                }
                int read = this.f13066b.read(bArr, i4, bArr.length - i4);
                if (read == -1) {
                    return Arrays.copyOf(bArr, i4);
                }
                i4 += read;
                this.f13067c += read;
            }
        }

        public long e() {
            return readInt() & 4294967295L;
        }

        public void f(ByteOrder byteOrder) {
            this.f13068d = byteOrder;
        }

        public void g(int i4) {
            int i5 = 0;
            while (i5 < i4) {
                int i6 = i4 - i5;
                int skip = (int) this.f13066b.skip(i6);
                if (skip <= 0) {
                    if (this.f13069e == null) {
                        this.f13069e = new byte[GL31.GL_SHADER_STORAGE_BARRIER_BIT];
                    }
                    skip = this.f13066b.read(this.f13069e, 0, Math.min(GL31.GL_SHADER_STORAGE_BARRIER_BIT, i6));
                    if (skip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i4 + " bytes.");
                    }
                }
                i5 += skip;
            }
            this.f13067c += i5;
        }

        @Override // java.io.InputStream
        public void mark(int i4) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        @Override // java.io.InputStream
        public int read() {
            this.f13067c++;
            return this.f13066b.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i4, int i5) {
            int read = this.f13066b.read(bArr, i4, i5);
            this.f13067c += read;
            return read;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() {
            this.f13067c++;
            return this.f13066b.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() {
            this.f13067c++;
            int read = this.f13066b.read();
            if (read >= 0) {
                return (byte) read;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() {
            this.f13067c += 2;
            return this.f13066b.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) {
            this.f13067c += bArr.length;
            this.f13066b.readFully(bArr);
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i4, int i5) {
            this.f13067c += i5;
            this.f13066b.readFully(bArr, i4, i5);
        }

        @Override // java.io.DataInput
        public int readInt() {
            this.f13067c += 4;
            int read = this.f13066b.read();
            int read2 = this.f13066b.read();
            int read3 = this.f13066b.read();
            int read4 = this.f13066b.read();
            if ((read | read2 | read3 | read4) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f13068d;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (read << 24) + (read2 << 16) + (read3 << 8) + read4;
            }
            throw new IOException("Invalid byte order: " + this.f13068d);
        }

        @Override // java.io.DataInput
        public String readLine() {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() {
            this.f13067c += 8;
            int read = this.f13066b.read();
            int read2 = this.f13066b.read();
            int read3 = this.f13066b.read();
            int read4 = this.f13066b.read();
            int read5 = this.f13066b.read();
            int read6 = this.f13066b.read();
            int read7 = this.f13066b.read();
            int read8 = this.f13066b.read();
            if ((read | read2 | read3 | read4 | read5 | read6 | read7 | read8) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f13068d;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (read8 << 56) + (read7 << 48) + (read6 << 40) + (read5 << 32) + (read4 << 24) + (read3 << 16) + (read2 << 8) + read;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (read << 56) + (read2 << 48) + (read3 << 40) + (read4 << 32) + (read5 << 24) + (read6 << 16) + (read7 << 8) + read8;
            }
            throw new IOException("Invalid byte order: " + this.f13068d);
        }

        @Override // java.io.DataInput
        public short readShort() {
            this.f13067c += 2;
            int read = this.f13066b.read();
            int read2 = this.f13066b.read();
            if ((read | read2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f13068d;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (short) ((read2 << 8) + read);
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (short) ((read << 8) + read2);
            }
            throw new IOException("Invalid byte order: " + this.f13068d);
        }

        @Override // java.io.DataInput
        public String readUTF() {
            this.f13067c += 2;
            return this.f13066b.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            this.f13067c++;
            return this.f13066b.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() {
            this.f13067c += 2;
            int read = this.f13066b.read();
            int read2 = this.f13066b.read();
            if ((read | read2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f13068d;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                return (read2 << 8) + read;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                return (read << 8) + read2;
            }
            throw new IOException("Invalid byte order: " + this.f13068d);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        @Override // java.io.DataInput
        public int skipBytes(int i4) {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class c {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final int f13071b;

        /* renamed from: c, reason: collision with root package name */
        public final long f13072c;

        /* renamed from: d, reason: collision with root package name */
        public final byte[] f13073d;

        c(int i4, int i5, long j2, byte[] bArr) {
            this.a = i4;
            this.f13071b = i5;
            this.f13072c = j2;
            this.f13073d = bArr;
        }

        c(int i4, int i5, byte[] bArr) {
            this(i4, i5, -1L, bArr);
        }

        public static c a(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.f13032p0);
            return new c(2, bytes.length, bytes);
        }

        public static c b(long j2, ByteOrder byteOrder) {
            return c(new long[]{j2}, byteOrder);
        }

        public static c c(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.X[4] * jArr.length]);
            wrap.order(byteOrder);
            for (long j2 : jArr) {
                wrap.putInt((int) j2);
            }
            return new c(4, jArr.length, wrap.array());
        }

        public static c d(e eVar, ByteOrder byteOrder) {
            return e(new e[]{eVar}, byteOrder);
        }

        public static c e(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.X[5] * eVarArr.length]);
            wrap.order(byteOrder);
            for (e eVar : eVarArr) {
                wrap.putInt((int) eVar.a);
                wrap.putInt((int) eVar.f13077b);
            }
            return new c(5, eVarArr.length, wrap.array());
        }

        public static c f(int i4, ByteOrder byteOrder) {
            return g(new int[]{i4}, byteOrder);
        }

        public static c g(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer wrap = ByteBuffer.wrap(new byte[a.X[3] * iArr.length]);
            wrap.order(byteOrder);
            for (int i4 : iArr) {
                wrap.putShort((short) i4);
            }
            return new c(3, iArr.length, wrap.array());
        }

        public double h(ByteOrder byteOrder) {
            Object k4 = k(byteOrder);
            if (k4 == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (k4 instanceof String) {
                return Double.parseDouble((String) k4);
            }
            if (k4 instanceof long[]) {
                if (((long[]) k4).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (k4 instanceof int[]) {
                if (((int[]) k4).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (k4 instanceof double[]) {
                double[] dArr = (double[]) k4;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(k4 instanceof e[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            e[] eVarArr = (e[]) k4;
            if (eVarArr.length == 1) {
                return eVarArr[0].a();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int i(ByteOrder byteOrder) {
            Object k4 = k(byteOrder);
            if (k4 == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (k4 instanceof String) {
                return Integer.parseInt((String) k4);
            }
            if (k4 instanceof long[]) {
                long[] jArr = (long[]) k4;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(k4 instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) k4;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String j(ByteOrder byteOrder) {
            Object k4 = k(byteOrder);
            if (k4 == null) {
                return null;
            }
            if (k4 instanceof String) {
                return (String) k4;
            }
            StringBuilder sb = new StringBuilder();
            int i4 = 0;
            if (k4 instanceof long[]) {
                long[] jArr = (long[]) k4;
                while (i4 < jArr.length) {
                    sb.append(jArr[i4]);
                    i4++;
                    if (i4 != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (k4 instanceof int[]) {
                int[] iArr = (int[]) k4;
                while (i4 < iArr.length) {
                    sb.append(iArr[i4]);
                    i4++;
                    if (i4 != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (k4 instanceof double[]) {
                double[] dArr = (double[]) k4;
                while (i4 < dArr.length) {
                    sb.append(dArr[i4]);
                    i4++;
                    if (i4 != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(k4 instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) k4;
            while (i4 < eVarArr.length) {
                sb.append(eVarArr[i4].a);
                sb.append('/');
                sb.append(eVarArr[i4].f13077b);
                i4++;
                if (i4 != eVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Not initialized variable reg: 5, insn: 0x0030: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:166:0x0030 */
        /* JADX WARN: Removed duplicated region for block: B:169:0x01a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        java.lang.Object k(java.nio.ByteOrder r14) {
            /*
                Method dump skipped, instructions count: 454
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.a.c.k(java.nio.ByteOrder):java.lang.Object");
        }

        public String toString() {
            return "(" + a.W[this.a] + ", data length:" + this.f13073d.length + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class d {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final String f13074b;

        /* renamed from: c, reason: collision with root package name */
        public final int f13075c;

        /* renamed from: d, reason: collision with root package name */
        public final int f13076d;

        d(String str, int i4, int i5) {
            this.f13074b = str;
            this.a = i4;
            this.f13075c = i5;
            this.f13076d = -1;
        }

        d(String str, int i4, int i5, int i6) {
            this.f13074b = str;
            this.a = i4;
            this.f13075c = i5;
            this.f13076d = i6;
        }

        boolean a(int i4) {
            int i5;
            int i6 = this.f13075c;
            if (i6 == 7 || i4 == 7 || i6 == i4 || (i5 = this.f13076d) == i4) {
                return true;
            }
            if ((i6 == 4 || i5 == 4) && i4 == 3) {
                return true;
            }
            if ((i6 == 9 || i5 == 9) && i4 == 8) {
                return true;
            }
            return (i6 == 12 || i5 == 12) && i4 == 11;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class e {
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final long f13077b;

        private e(long j2, long j4) {
            if (j4 == 0) {
                this.a = 0L;
                this.f13077b = 1L;
            } else {
                this.a = j2;
                this.f13077b = j4;
            }
        }

        /* synthetic */ e(long j2, long j4, C0120a c0120a) {
            this(j2, j4);
        }

        public double a() {
            return this.a / this.f13077b;
        }

        public String toString() {
            return this.a + "/" + this.f13077b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class f extends b {
        f(InputStream inputStream) {
            super(inputStream);
            if (!inputStream.markSupported()) {
                throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            }
            this.f13066b.mark(Integer.MAX_VALUE);
        }

        f(byte[] bArr) {
            super(bArr);
            this.f13066b.mark(Integer.MAX_VALUE);
        }

        public void j(long j2) {
            int i4 = this.f13067c;
            if (i4 > j2) {
                this.f13067c = 0;
                this.f13066b.reset();
            } else {
                j2 -= i4;
            }
            g((int) j2);
        }
    }

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", Base.kNumLenSymbols, 2), new d("StripOffsets", Base.kMatchMaxLen, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", HttpStatus.SC_MOVED_PERMANENTLY, 3), new d("Software", HttpStatus.SC_USE_PROXY, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", GL20.GL_LESS, 4), new d("JPEGInterchangeFormatLength", GL20.GL_EQUAL, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", GL30.GL_DRAW_BUFFER0, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7), new d("Xmp", 700, 1)};
        Z = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", GL30.GL_MAX_DRAW_BUFFERS, 2), new d("PhotographicSensitivity", GL30.GL_DRAW_BUFFER2, 3), new d("OECF", GL30.GL_DRAW_BUFFER3, 7), new d("SensitivityType", GL30.GL_DRAW_BUFFER11, 3), new d("StandardOutputSensitivity", GL30.GL_DRAW_BUFFER12, 4), new d("RecommendedExposureIndex", GL30.GL_DRAW_BUFFER13, 4), new d("ISOSpeed", GL30.GL_DRAW_BUFFER14, 4), new d("ISOSpeedLatitudeyyy", GL30.GL_DRAW_BUFFER15, 4), new d("ISOSpeedLatitudezzz", 34869, 4), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("OffsetTime", 36880, 2), new d("OffsetTimeOriginal", 36881, 2), new d("OffsetTimeDigitized", 36882, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", GL32.GL_TEXTURE_2D_MULTISAMPLE_ARRAY, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("CameraOwnerName", 42032, 2), new d("BodySerialNumber", 42033, 2), new d("LensSpecification", 42034, 5), new d("LensMake", 42035, 2), new d("LensModel", 42036, 2), new d("Gamma", 42240, 5), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f13017a0 = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5, 10), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5, 10), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3), new d("GPSHPositioningError", 31, 5)};
        f13018b0 = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        f13019c0 = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", Base.kNumLenSymbols, 2), new d("StripOffsets", Base.kMatchMaxLen, 3, 4), new d("ThumbnailOrientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", HttpStatus.SC_MOVED_PERMANENTLY, 3), new d("Software", HttpStatus.SC_USE_PROXY, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", GL20.GL_LESS, 4), new d("JPEGInterchangeFormatLength", GL20.GL_EQUAL, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", GL30.GL_DRAW_BUFFER0, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        f13020d0 = dVarArr5;
        f13021e0 = new d("StripOffsets", Base.kMatchMaxLen, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        f13022f0 = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        f13023g0 = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        f13024h0 = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        f13025i0 = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        f13026j0 = dVarArr10;
        f13027k0 = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", GL30.GL_DRAW_BUFFER0, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        f13028l0 = new HashMap[dVarArr10.length];
        f13029m0 = new HashMap[dVarArr10.length];
        f13030n0 = Collections.unmodifiableSet(new HashSet(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance")));
        f13031o0 = new HashMap();
        Charset forName = Charset.forName("US-ASCII");
        f13032p0 = forName;
        f13033q0 = "Exif\u0000\u0000".getBytes(forName);
        r0 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(forName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        U = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        V = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i4 = 0;
        while (true) {
            d[][] dVarArr11 = f13026j0;
            if (i4 >= dVarArr11.length) {
                HashMap hashMap = f13031o0;
                d[] dVarArr12 = f13027k0;
                hashMap.put(Integer.valueOf(dVarArr12[0].a), 5);
                hashMap.put(Integer.valueOf(dVarArr12[1].a), 1);
                hashMap.put(Integer.valueOf(dVarArr12[2].a), 2);
                hashMap.put(Integer.valueOf(dVarArr12[3].a), 3);
                hashMap.put(Integer.valueOf(dVarArr12[4].a), 7);
                hashMap.put(Integer.valueOf(dVarArr12[5].a), 8);
                f13034s0 = Pattern.compile(".*[1-9].*");
                f13035t0 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                f13036u0 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                f13038v0 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f13028l0[i4] = new HashMap();
            f13029m0[i4] = new HashMap();
            for (d dVar : dVarArr11[i4]) {
                f13028l0[i4].put(Integer.valueOf(dVar.a), dVar);
                f13029m0[i4].put(dVar.f13074b, dVar);
            }
            i4++;
        }
    }

    public a(InputStream inputStream) {
        this(inputStream, 0);
    }

    public a(InputStream inputStream, int i4) {
        d[][] dVarArr = f13026j0;
        this.f13047f = new HashMap[dVarArr.length];
        this.f13048g = new HashSet(dVarArr.length);
        this.f13049h = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new NullPointerException("inputStream cannot be null");
        }
        this.a = null;
        boolean z4 = i4 == 1;
        this.f13046e = z4;
        if (z4) {
            this.f13044c = null;
            this.f13043b = null;
        } else if (inputStream instanceof AssetManager.AssetInputStream) {
            this.f13044c = (AssetManager.AssetInputStream) inputStream;
            this.f13043b = null;
        } else {
            if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (D(fileInputStream.getFD())) {
                    this.f13044c = null;
                    this.f13043b = fileInputStream.getFD();
                }
            }
            this.f13044c = null;
            this.f13043b = null;
        }
        H(inputStream);
    }

    public a(String str) {
        d[][] dVarArr = f13026j0;
        this.f13047f = new HashMap[dVarArr.length];
        this.f13048g = new HashSet(dVarArr.length);
        this.f13049h = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        w(str);
    }

    private boolean A(byte[] bArr) {
        int i4 = 0;
        while (true) {
            byte[] bArr2 = J;
            if (i4 >= bArr2.length) {
                return true;
            }
            if (bArr[i4] != bArr2[i4]) {
                return false;
            }
            i4++;
        }
    }

    private boolean B(byte[] bArr) {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i4 = 0; i4 < bytes.length; i4++) {
            if (bArr[i4] != bytes[i4]) {
                return false;
            }
        }
        return true;
    }

    private boolean C(byte[] bArr) {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder K2 = K(bVar2);
                this.f13049h = K2;
                bVar2.f(K2);
                boolean z4 = bVar2.readShort() == 85;
                bVar2.close();
                return z4;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean D(FileDescriptor fileDescriptor) {
        try {
            Os.lseek(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            if (!f13037v) {
                return false;
            }
            Log.d("ExifInterface", "The file descriptor for the given input is not seekable");
            return false;
        }
    }

    private boolean E(HashMap hashMap) {
        c cVar;
        int i4;
        c cVar2 = (c) hashMap.get("BitsPerSample");
        if (cVar2 != null) {
            int[] iArr = (int[]) cVar2.k(this.f13049h);
            int[] iArr2 = f13041y;
            if (Arrays.equals(iArr2, iArr)) {
                return true;
            }
            if (this.f13045d == 3 && (cVar = (c) hashMap.get("PhotometricInterpretation")) != null && (((i4 = cVar.i(this.f13049h)) == 1 && Arrays.equals(iArr, A)) || (i4 == 6 && Arrays.equals(iArr, iArr2)))) {
                return true;
            }
        }
        if (!f13037v) {
            return false;
        }
        Log.d("ExifInterface", "Unsupported data type value");
        return false;
    }

    private boolean F(HashMap hashMap) {
        c cVar = (c) hashMap.get("ImageLength");
        c cVar2 = (c) hashMap.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.i(this.f13049h) <= 512 && cVar2.i(this.f13049h) <= 512;
    }

    private boolean G(byte[] bArr) {
        int i4 = 0;
        while (true) {
            byte[] bArr2 = L;
            if (i4 >= bArr2.length) {
                int i5 = 0;
                while (true) {
                    byte[] bArr3 = M;
                    if (i5 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[L.length + i5 + 4] != bArr3[i5]) {
                        return false;
                    }
                    i5++;
                }
            } else {
                if (bArr[i4] != bArr2[i4]) {
                    return false;
                }
                i4++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00af A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #2 {all -> 0x0013, blocks: (B:3:0x0002, B:5:0x0007, B:7:0x001c, B:9:0x0020, B:10:0x002e, B:12:0x0036, B:14:0x003f, B:22:0x0071, B:28:0x0050, B:35:0x005e, B:38:0x0066, B:39:0x006a, B:40:0x006e, B:41:0x007b, B:43:0x0085, B:46:0x008d, B:49:0x0095, B:52:0x009d, B:61:0x00ab, B:63:0x00af), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void H(java.io.InputStream r5) {
        /*
            r4 = this;
            r0 = 0
            r1 = r0
        L2:
            p0.a$d[][] r2 = p0.a.f13026j0     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            int r2 = r2.length     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            if (r1 >= r2) goto L1c
            java.util.HashMap[] r2 = r4.f13047f     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            r3.<init>()     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            r2[r1] = r3     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            int r1 = r1 + 1
            goto L2
        L13:
            r5 = move-exception
            goto Lbd
        L16:
            r5 = move-exception
            goto Lab
        L19:
            r5 = move-exception
            goto Lab
        L1c:
            boolean r1 = r4.f13046e     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            if (r1 != 0) goto L2e
            java.io.BufferedInputStream r1 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            r2 = 5000(0x1388, float:7.006E-42)
            r1.<init>(r5, r2)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            int r5 = r4.k(r1)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            r4.f13045d = r5     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            r5 = r1
        L2e:
            int r1 = r4.f13045d     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            boolean r1 = Q(r1)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            if (r1 == 0) goto L7b
            p0.a$f r0 = new p0.a$f     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            boolean r5 = r4.f13046e     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            if (r5 == 0) goto L50
            boolean r5 = r4.r(r0)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            if (r5 != 0) goto L71
            r4.e()
            boolean r5 = p0.a.f13037v
            if (r5 == 0) goto L4f
            r4.J()
        L4f:
            return
        L50:
            int r5 = r4.f13045d     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            r1 = 12
            if (r5 == r1) goto L6e
            r1 = 15
            if (r5 != r1) goto L5b
            goto L6e
        L5b:
            r1 = 7
            if (r5 != r1) goto L62
            r4.l(r0)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            goto L71
        L62:
            r1 = 10
            if (r5 != r1) goto L6a
            r4.q(r0)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            goto L71
        L6a:
            r4.o(r0)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            goto L71
        L6e:
            r4.i(r0, r5)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
        L71:
            int r5 = r4.f13057p     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            long r1 = (long) r5     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            r0.j(r1)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            r4.P(r0)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            goto La0
        L7b:
            p0.a$b r1 = new p0.a$b     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            r1.<init>(r5)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            int r5 = r4.f13045d     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            r2 = 4
            if (r5 != r2) goto L89
            r4.j(r1, r0, r0)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            goto La0
        L89:
            r0 = 13
            if (r5 != r0) goto L91
            r4.m(r1)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            goto La0
        L91:
            r0 = 9
            if (r5 != r0) goto L99
            r4.n(r1)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
            goto La0
        L99:
            r0 = 14
            if (r5 != r0) goto La0
            r4.s(r1)     // Catch: java.lang.Throwable -> L13 java.lang.UnsupportedOperationException -> L16 java.io.IOException -> L19
        La0:
            r4.e()
            boolean r5 = p0.a.f13037v
            if (r5 == 0) goto Lbc
        La7:
            r4.J()
            goto Lbc
        Lab:
            boolean r0 = p0.a.f13037v     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto Lb6
            java.lang.String r1 = "ExifInterface"
            java.lang.String r2 = "Invalid image: ExifInterface got an unsupported image format file (ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface."
            android.util.Log.w(r1, r2, r5)     // Catch: java.lang.Throwable -> L13
        Lb6:
            r4.e()
            if (r0 == 0) goto Lbc
            goto La7
        Lbc:
            return
        Lbd:
            r4.e()
            boolean r0 = p0.a.f13037v
            if (r0 == 0) goto Lc7
            r4.J()
        Lc7:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.H(java.io.InputStream):void");
    }

    private void I(b bVar) {
        ByteOrder K2 = K(bVar);
        this.f13049h = K2;
        bVar.f(K2);
        int readUnsignedShort = bVar.readUnsignedShort();
        int i4 = this.f13045d;
        if (i4 != 7 && i4 != 10 && readUnsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(readUnsignedShort));
        }
        int readInt = bVar.readInt();
        if (readInt < 8) {
            throw new IOException("Invalid first Ifd offset: " + readInt);
        }
        int i5 = readInt - 8;
        if (i5 > 0) {
            bVar.g(i5);
        }
    }

    private void J() {
        for (int i4 = 0; i4 < this.f13047f.length; i4++) {
            Log.d("ExifInterface", "The size of tag group[" + i4 + "]: " + this.f13047f[i4].size());
            for (Map.Entry entry : this.f13047f[i4].entrySet()) {
                c cVar = (c) entry.getValue();
                Log.d("ExifInterface", "tagName: " + ((String) entry.getKey()) + ", tagType: " + cVar.toString() + ", tagValue: '" + cVar.j(this.f13049h) + "'");
            }
        }
    }

    private ByteOrder K(b bVar) {
        short readShort = bVar.readShort();
        if (readShort == 18761) {
            if (f13037v) {
                Log.d("ExifInterface", "readExifSegment: Byte Align II");
            }
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (readShort == 19789) {
            if (f13037v) {
                Log.d("ExifInterface", "readExifSegment: Byte Align MM");
            }
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(readShort));
    }

    private void L(byte[] bArr, int i4) {
        f fVar = new f(bArr);
        I(fVar);
        M(fVar, i4);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0243  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void M(p0.a.f r29, int r30) {
        /*
            Method dump skipped, instructions count: 985
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.M(p0.a$f, int):void");
    }

    private void N(int i4, String str, String str2) {
        if (this.f13047f[i4].isEmpty() || this.f13047f[i4].get(str) == null) {
            return;
        }
        HashMap hashMap = this.f13047f[i4];
        hashMap.put(str2, (c) hashMap.get(str));
        this.f13047f[i4].remove(str);
    }

    private void O(f fVar, int i4) {
        c cVar = (c) this.f13047f[i4].get("ImageLength");
        c cVar2 = (c) this.f13047f[i4].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            c cVar3 = (c) this.f13047f[i4].get("JPEGInterchangeFormat");
            c cVar4 = (c) this.f13047f[i4].get("JPEGInterchangeFormatLength");
            if (cVar3 == null || cVar4 == null) {
                return;
            }
            int i5 = cVar3.i(this.f13049h);
            int i6 = cVar3.i(this.f13049h);
            fVar.j(i5);
            byte[] bArr = new byte[i6];
            fVar.readFully(bArr);
            j(new b(bArr), i5, i4);
        }
    }

    private void P(b bVar) {
        HashMap hashMap = this.f13047f[4];
        c cVar = (c) hashMap.get("Compression");
        if (cVar == null) {
            this.f13056o = 6;
            u(bVar, hashMap);
            return;
        }
        int i4 = cVar.i(this.f13049h);
        this.f13056o = i4;
        if (i4 != 1) {
            if (i4 == 6) {
                u(bVar, hashMap);
                return;
            } else if (i4 != 7) {
                return;
            }
        }
        if (E(hashMap)) {
            v(bVar, hashMap);
        }
    }

    private static boolean Q(int i4) {
        return (i4 == 4 || i4 == 9 || i4 == 13 || i4 == 14) ? false : true;
    }

    private void R(int i4, int i5) {
        if (this.f13047f[i4].isEmpty() || this.f13047f[i5].isEmpty()) {
            if (f13037v) {
                Log.d("ExifInterface", "Cannot perform swap since only one image data exists");
                return;
            }
            return;
        }
        c cVar = (c) this.f13047f[i4].get("ImageLength");
        c cVar2 = (c) this.f13047f[i4].get("ImageWidth");
        c cVar3 = (c) this.f13047f[i5].get("ImageLength");
        c cVar4 = (c) this.f13047f[i5].get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            if (f13037v) {
                Log.d("ExifInterface", "First image does not contain valid size information");
                return;
            }
            return;
        }
        if (cVar3 == null || cVar4 == null) {
            if (f13037v) {
                Log.d("ExifInterface", "Second image does not contain valid size information");
                return;
            }
            return;
        }
        int i6 = cVar.i(this.f13049h);
        int i7 = cVar2.i(this.f13049h);
        int i8 = cVar3.i(this.f13049h);
        int i9 = cVar4.i(this.f13049h);
        if (i6 >= i8 || i7 >= i9) {
            return;
        }
        HashMap[] hashMapArr = this.f13047f;
        HashMap hashMap = hashMapArr[i4];
        hashMapArr[i4] = hashMapArr[i5];
        hashMapArr[i5] = hashMap;
    }

    private static void S(CRC32 crc32, int i4) {
        crc32.update(i4 >>> 24);
        crc32.update(i4 >>> 16);
        crc32.update(i4 >>> 8);
        crc32.update(i4);
    }

    private void T(f fVar, int i4) {
        c f4;
        c f5;
        c cVar = (c) this.f13047f[i4].get("DefaultCropSize");
        c cVar2 = (c) this.f13047f[i4].get("SensorTopBorder");
        c cVar3 = (c) this.f13047f[i4].get("SensorLeftBorder");
        c cVar4 = (c) this.f13047f[i4].get("SensorBottomBorder");
        c cVar5 = (c) this.f13047f[i4].get("SensorRightBorder");
        if (cVar == null) {
            if (cVar2 == null || cVar3 == null || cVar4 == null || cVar5 == null) {
                O(fVar, i4);
                return;
            }
            int i5 = cVar2.i(this.f13049h);
            int i6 = cVar4.i(this.f13049h);
            int i7 = cVar5.i(this.f13049h);
            int i8 = cVar3.i(this.f13049h);
            if (i6 <= i5 || i7 <= i8) {
                return;
            }
            c f6 = c.f(i6 - i5, this.f13049h);
            c f7 = c.f(i7 - i8, this.f13049h);
            this.f13047f[i4].put("ImageLength", f6);
            this.f13047f[i4].put("ImageWidth", f7);
            return;
        }
        if (cVar.a == 5) {
            e[] eVarArr = (e[]) cVar.k(this.f13049h);
            if (eVarArr == null || eVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                return;
            }
            f4 = c.d(eVarArr[0], this.f13049h);
            f5 = c.d(eVarArr[1], this.f13049h);
        } else {
            int[] iArr = (int[]) cVar.k(this.f13049h);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            f4 = c.f(iArr[0], this.f13049h);
            f5 = c.f(iArr[1], this.f13049h);
        }
        this.f13047f[i4].put("ImageWidth", f4);
        this.f13047f[i4].put("ImageLength", f5);
    }

    private void U() {
        R(0, 5);
        R(0, 4);
        R(5, 4);
        c cVar = (c) this.f13047f[1].get("PixelXDimension");
        c cVar2 = (c) this.f13047f[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.f13047f[0].put("ImageWidth", cVar);
            this.f13047f[0].put("ImageLength", cVar2);
        }
        if (this.f13047f[4].isEmpty() && F(this.f13047f[5])) {
            HashMap[] hashMapArr = this.f13047f;
            hashMapArr[4] = hashMapArr[5];
            hashMapArr[5] = new HashMap();
        }
        if (!F(this.f13047f[4])) {
            Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
        }
        N(0, "ThumbnailOrientation", "Orientation");
        N(0, "ThumbnailImageLength", "ImageLength");
        N(0, "ThumbnailImageWidth", "ImageWidth");
        N(5, "ThumbnailOrientation", "Orientation");
        N(5, "ThumbnailImageLength", "ImageLength");
        N(5, "ThumbnailImageWidth", "ImageWidth");
        N(4, "Orientation", "ThumbnailOrientation");
        N(4, "ImageLength", "ThumbnailImageLength");
        N(4, "ImageWidth", "ThumbnailImageWidth");
    }

    private void e() {
        String f4 = f("DateTimeOriginal");
        if (f4 != null && f("DateTime") == null) {
            this.f13047f[0].put("DateTime", c.a(f4));
        }
        if (f("ImageWidth") == null) {
            this.f13047f[0].put("ImageWidth", c.b(0L, this.f13049h));
        }
        if (f("ImageLength") == null) {
            this.f13047f[0].put("ImageLength", c.b(0L, this.f13049h));
        }
        if (f("Orientation") == null) {
            this.f13047f[0].put("Orientation", c.b(0L, this.f13049h));
        }
        if (f("LightSource") == null) {
            this.f13047f[1].put("LightSource", c.b(0L, this.f13049h));
        }
    }

    private c h(String str) {
        c cVar;
        c cVar2;
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ("ISOSpeedRatings".equals(str)) {
            if (f13037v) {
                Log.d("ExifInterface", "getExifAttribute: Replacing TAG_ISO_SPEED_RATINGS with TAG_PHOTOGRAPHIC_SENSITIVITY.");
            }
            str = "PhotographicSensitivity";
        }
        if ("Xmp".equals(str) && t(this.f13045d) == 2 && (cVar2 = this.f13061t) != null) {
            return cVar2;
        }
        for (int i4 = 0; i4 < f13026j0.length; i4++) {
            c cVar3 = (c) this.f13047f[i4].get(str);
            if (cVar3 != null) {
                return cVar3;
            }
        }
        if (!"Xmp".equals(str) || (cVar = this.f13061t) == null) {
            return null;
        }
        return cVar;
    }

    private void i(f fVar, int i4) {
        String str;
        String str2;
        String str3;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIC files is supported from SDK 28 and above");
        }
        if (i4 == 15 && i5 < 31) {
            throw new UnsupportedOperationException("Reading EXIF from AVIF files is supported from SDK 31 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                b.a.a(mediaMetadataRetriever, new C0120a(fVar));
                String extractMetadata = mediaMetadataRetriever.extractMetadata(33);
                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(34);
                String extractMetadata3 = mediaMetadataRetriever.extractMetadata(26);
                String extractMetadata4 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(extractMetadata3)) {
                    str = mediaMetadataRetriever.extractMetadata(29);
                    str3 = mediaMetadataRetriever.extractMetadata(30);
                    str2 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(extractMetadata4)) {
                    str = mediaMetadataRetriever.extractMetadata(18);
                    str3 = mediaMetadataRetriever.extractMetadata(19);
                    str2 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    str = null;
                    str2 = null;
                    str3 = null;
                }
                if (str != null) {
                    this.f13047f[0].put("ImageWidth", c.f(Integer.parseInt(str), this.f13049h));
                }
                if (str3 != null) {
                    this.f13047f[0].put("ImageLength", c.f(Integer.parseInt(str3), this.f13049h));
                }
                if (str2 != null) {
                    int parseInt = Integer.parseInt(str2);
                    this.f13047f[0].put("Orientation", c.f(parseInt != 90 ? parseInt != 180 ? parseInt != 270 ? 1 : 8 : 3 : 6, this.f13049h));
                }
                if (extractMetadata != null && extractMetadata2 != null) {
                    int parseInt2 = Integer.parseInt(extractMetadata);
                    int parseInt3 = Integer.parseInt(extractMetadata2);
                    if (parseInt3 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    fVar.j(parseInt2);
                    byte[] bArr = new byte[6];
                    fVar.readFully(bArr);
                    int i6 = parseInt2 + 6;
                    int i7 = parseInt3 - 6;
                    if (!Arrays.equals(bArr, f13033q0)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i7];
                    fVar.readFully(bArr2);
                    this.f13057p = i6;
                    L(bArr2, 0);
                }
                String extractMetadata5 = mediaMetadataRetriever.extractMetadata(41);
                String extractMetadata6 = mediaMetadataRetriever.extractMetadata(42);
                if (extractMetadata5 != null && extractMetadata6 != null) {
                    int parseInt4 = Integer.parseInt(extractMetadata5);
                    int parseInt5 = Integer.parseInt(extractMetadata6);
                    long j2 = parseInt4;
                    fVar.j(j2);
                    byte[] bArr3 = new byte[parseInt5];
                    fVar.readFully(bArr3);
                    this.f13061t = new c(1, parseInt5, j2, bArr3);
                    this.f13062u = true;
                }
                if (f13037v) {
                    Log.d("ExifInterface", "Heif meta: " + str + "x" + str3 + ", rotation " + str2);
                }
                try {
                    mediaMetadataRetriever.release();
                } catch (IOException unused) {
                }
            } catch (RuntimeException e4) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.", e4);
            }
        } catch (Throwable th) {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException unused2) {
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x016e, code lost:
    
        r21.f(r20.f13049h);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0173, code lost:
    
        return;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x00a7. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x00aa. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x00ad. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:32:0x015c A[LOOP:0: B:9:0x0037->B:32:0x015c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b5 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(p0.a.b r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.a.j(p0.a$b, int, int):void");
    }

    private int k(BufferedInputStream bufferedInputStream) {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (y(bArr)) {
            return 4;
        }
        if (B(bArr)) {
            return 9;
        }
        int x4 = x(bArr);
        if (x4 != 0) {
            return x4;
        }
        if (z(bArr)) {
            return 7;
        }
        if (C(bArr)) {
            return 10;
        }
        if (A(bArr)) {
            return 13;
        }
        return G(bArr) ? 14 : 0;
    }

    private void l(f fVar) {
        int i4;
        int i5;
        o(fVar);
        c cVar = (c) this.f13047f[1].get("MakerNote");
        if (cVar != null) {
            f fVar2 = new f(cVar.f13073d);
            fVar2.f(this.f13049h);
            byte[] bArr = H;
            byte[] bArr2 = new byte[bArr.length];
            fVar2.readFully(bArr2);
            fVar2.j(0L);
            byte[] bArr3 = I;
            byte[] bArr4 = new byte[bArr3.length];
            fVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                fVar2.j(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                fVar2.j(12L);
            }
            M(fVar2, 6);
            c cVar2 = (c) this.f13047f[7].get("PreviewImageStart");
            c cVar3 = (c) this.f13047f[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                this.f13047f[5].put("JPEGInterchangeFormat", cVar2);
                this.f13047f[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = (c) this.f13047f[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.k(this.f13049h);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i6 = iArr[2];
                int i7 = iArr[0];
                if (i6 <= i7 || (i4 = iArr[3]) <= (i5 = iArr[1])) {
                    return;
                }
                int i8 = (i6 - i7) + 1;
                int i9 = (i4 - i5) + 1;
                if (i8 < i9) {
                    int i10 = i8 + i9;
                    i9 = i10 - i9;
                    i8 = i10 - i9;
                }
                c f4 = c.f(i8, this.f13049h);
                c f5 = c.f(i9, this.f13049h);
                this.f13047f[0].put("ImageWidth", f4);
                this.f13047f[0].put("ImageLength", f5);
            }
        }
    }

    private void m(b bVar) {
        if (f13037v) {
            Log.d("ExifInterface", "getPngAttributes starting with: " + bVar);
        }
        bVar.f(ByteOrder.BIG_ENDIAN);
        int b2 = bVar.b();
        bVar.g(J.length);
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            if (z4 && z5) {
                break;
            }
            try {
                int readInt = bVar.readInt();
                int readInt2 = bVar.readInt();
                int b5 = bVar.b() + readInt + 4;
                if (bVar.b() - b2 == 16 && readInt2 != 1229472850) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appear as the first chunk");
                }
                if (readInt2 == 1229278788) {
                    break;
                }
                if (readInt2 == 1700284774 && !z4) {
                    this.f13057p = bVar.b() - b2;
                    byte[] bArr = new byte[readInt];
                    bVar.readFully(bArr);
                    int readInt3 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    S(crc32, readInt2);
                    crc32.update(bArr);
                    if (((int) crc32.getValue()) != readInt3) {
                        throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + readInt3 + ", calculated CRC value: " + crc32.getValue());
                    }
                    L(bArr, 0);
                    U();
                    P(new b(bArr));
                    z4 = true;
                } else if (readInt2 == 1767135348 && !z5) {
                    byte[] bArr2 = K;
                    if (readInt >= bArr2.length) {
                        int length = bArr2.length;
                        byte[] bArr3 = new byte[length];
                        bVar.readFully(bArr3);
                        if (Arrays.equals(bArr3, bArr2)) {
                            int b6 = bVar.b() - b2;
                            int i4 = readInt - length;
                            byte[] bArr4 = new byte[i4];
                            bVar.readFully(bArr4);
                            this.f13061t = new c(1, i4, b6, bArr4);
                            z5 = true;
                        }
                    }
                }
                bVar.g(b5 - bVar.b());
            } catch (EOFException e4) {
                throw new IOException("Encountered corrupt PNG file.", e4);
            }
        }
        this.f13062u = z5;
    }

    private void n(b bVar) {
        boolean z4 = f13037v;
        if (z4) {
            Log.d("ExifInterface", "getRafAttributes starting with: " + bVar);
        }
        bVar.g(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.readFully(bArr);
        bVar.readFully(bArr2);
        bVar.readFully(bArr3);
        int i4 = ByteBuffer.wrap(bArr).getInt();
        int i5 = ByteBuffer.wrap(bArr2).getInt();
        int i6 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i5];
        bVar.g(i4 - bVar.b());
        bVar.readFully(bArr4);
        j(new b(bArr4), i4, 5);
        bVar.g(i6 - bVar.b());
        bVar.f(ByteOrder.BIG_ENDIAN);
        int readInt = bVar.readInt();
        if (z4) {
            Log.d("ExifInterface", "numberOfDirectoryEntry: " + readInt);
        }
        for (int i7 = 0; i7 < readInt; i7++) {
            int readUnsignedShort = bVar.readUnsignedShort();
            int readUnsignedShort2 = bVar.readUnsignedShort();
            if (readUnsignedShort == f13021e0.a) {
                short readShort = bVar.readShort();
                short readShort2 = bVar.readShort();
                c f4 = c.f(readShort, this.f13049h);
                c f5 = c.f(readShort2, this.f13049h);
                this.f13047f[0].put("ImageLength", f4);
                this.f13047f[0].put("ImageWidth", f5);
                if (f13037v) {
                    Log.d("ExifInterface", "Updated to length: " + ((int) readShort) + ", width: " + ((int) readShort2));
                    return;
                }
                return;
            }
            bVar.g(readUnsignedShort2);
        }
    }

    private void o(f fVar) {
        c cVar;
        I(fVar);
        M(fVar, 0);
        T(fVar, 0);
        T(fVar, 5);
        T(fVar, 4);
        U();
        if (this.f13045d != 8 || (cVar = (c) this.f13047f[1].get("MakerNote")) == null) {
            return;
        }
        f fVar2 = new f(cVar.f13073d);
        fVar2.f(this.f13049h);
        fVar2.g(6);
        M(fVar2, 9);
        c cVar2 = (c) this.f13047f[9].get("ColorSpace");
        if (cVar2 != null) {
            this.f13047f[1].put("ColorSpace", cVar2);
        }
    }

    private void q(f fVar) {
        if (f13037v) {
            Log.d("ExifInterface", "getRw2Attributes starting with: " + fVar);
        }
        o(fVar);
        c cVar = (c) this.f13047f[0].get("JpgFromRaw");
        if (cVar != null) {
            j(new b(cVar.f13073d), (int) cVar.f13072c, 5);
        }
        c cVar2 = (c) this.f13047f[0].get("ISO");
        c cVar3 = (c) this.f13047f[1].get("PhotographicSensitivity");
        if (cVar2 == null || cVar3 != null) {
            return;
        }
        this.f13047f[1].put("PhotographicSensitivity", cVar2);
    }

    private boolean r(f fVar) {
        byte[] bArr = f13033q0;
        byte[] bArr2 = new byte[bArr.length];
        fVar.readFully(bArr2);
        if (!Arrays.equals(bArr2, bArr)) {
            Log.w("ExifInterface", "Given data is not EXIF-only.");
            return false;
        }
        byte[] c2 = fVar.c();
        this.f13057p = bArr.length;
        L(c2, 0);
        return true;
    }

    private void s(b bVar) {
        if (f13037v) {
            Log.d("ExifInterface", "getWebpAttributes starting with: " + bVar);
        }
        bVar.f(ByteOrder.LITTLE_ENDIAN);
        bVar.g(L.length);
        int readInt = bVar.readInt() + 8;
        byte[] bArr = M;
        bVar.g(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                bVar.readFully(bArr2);
                int readInt2 = bVar.readInt();
                int i4 = length + 8;
                if (Arrays.equals(N, bArr2)) {
                    byte[] bArr3 = new byte[readInt2];
                    bVar.readFully(bArr3);
                    byte[] bArr4 = f13033q0;
                    if (p0.b.c(bArr3, bArr4)) {
                        bArr3 = Arrays.copyOfRange(bArr3, bArr4.length, readInt2);
                    }
                    this.f13057p = i4;
                    L(bArr3, 0);
                    P(new b(bArr3));
                    return;
                }
                if (readInt2 % 2 == 1) {
                    readInt2++;
                }
                length = i4 + readInt2;
                if (length == readInt) {
                    return;
                }
                if (length > readInt) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.g(readInt2);
            } catch (EOFException e4) {
                throw new IOException("Encountered corrupt WebP file.", e4);
            }
        }
    }

    private static int t(int i4) {
        if (i4 != 4) {
            return (i4 == 9 || i4 == 15 || i4 == 12 || i4 == 13) ? 2 : 1;
        }
        return 3;
    }

    private void u(b bVar, HashMap hashMap) {
        c cVar = (c) hashMap.get("JPEGInterchangeFormat");
        c cVar2 = (c) hashMap.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int i4 = cVar.i(this.f13049h);
        int i5 = cVar2.i(this.f13049h);
        if (this.f13045d == 7) {
            i4 += this.f13058q;
        }
        if (i4 > 0 && i5 > 0) {
            this.f13050i = true;
            if (this.a == null && this.f13044c == null && this.f13043b == null) {
                byte[] bArr = new byte[i5];
                bVar.g(i4);
                bVar.readFully(bArr);
                this.f13055n = bArr;
            }
            this.f13053l = i4;
            this.f13054m = i5;
        }
        if (f13037v) {
            Log.d("ExifInterface", "Setting thumbnail attributes with offset: " + i4 + ", length: " + i5);
        }
    }

    private void v(b bVar, HashMap hashMap) {
        byte[] bArr;
        c cVar = (c) hashMap.get("StripOffsets");
        c cVar2 = (c) hashMap.get("StripByteCounts");
        if (cVar == null || cVar2 == null) {
            return;
        }
        long[] b2 = p0.b.b(cVar.k(this.f13049h));
        long[] b5 = p0.b.b(cVar2.k(this.f13049h));
        if (b2 == null || b2.length == 0) {
            Log.w("ExifInterface", "stripOffsets should not be null or have zero length.");
            return;
        }
        if (b5 == null || b5.length == 0) {
            Log.w("ExifInterface", "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (b2.length != b5.length) {
            Log.w("ExifInterface", "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j2 = 0;
        for (long j4 : b5) {
            j2 += j4;
        }
        int i4 = (int) j2;
        byte[] bArr2 = new byte[i4];
        this.f13052k = true;
        this.f13051j = true;
        this.f13050i = true;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i5 < b2.length) {
            int i8 = (int) b2[i5];
            int i9 = (int) b5[i5];
            if (i5 < b2.length - 1) {
                bArr = bArr2;
                if (i8 + i9 != b2[i5 + 1]) {
                    this.f13052k = false;
                }
            } else {
                bArr = bArr2;
            }
            int i10 = i8 - i6;
            if (i10 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
                return;
            }
            try {
                bVar.g(i10);
                int i11 = i6 + i10;
                byte[] bArr3 = new byte[i9];
                try {
                    bVar.readFully(bArr3);
                    i6 = i11 + i9;
                    byte[] bArr4 = bArr;
                    System.arraycopy(bArr3, 0, bArr4, i7, i9);
                    i7 += i9;
                    i5++;
                    bArr2 = bArr4;
                } catch (EOFException unused) {
                    Log.d("ExifInterface", "Failed to read " + i9 + " bytes.");
                    return;
                }
            } catch (EOFException unused2) {
                Log.d("ExifInterface", "Failed to skip " + i10 + " bytes.");
                return;
            }
        }
        this.f13055n = bArr2;
        if (this.f13052k) {
            this.f13053l = (int) b2[0];
            this.f13054m = i4;
        }
    }

    private void w(String str) {
        FileInputStream fileInputStream;
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream2 = null;
        this.f13044c = null;
        this.a = str;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (D(fileInputStream.getFD())) {
                this.f13043b = fileInputStream.getFD();
            } else {
                this.f13043b = null;
            }
            H(fileInputStream);
            p0.b.a(fileInputStream);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            p0.b.a(fileInputStream2);
            throw th;
        }
    }

    private int x(byte[] bArr) {
        b bVar;
        long readInt;
        byte[] bArr2;
        long j2;
        b bVar2 = null;
        try {
            try {
                bVar = new b(bArr);
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            readInt = bVar.readInt();
            bArr2 = new byte[4];
            bVar.readFully(bArr2);
        } catch (Exception e5) {
            e = e5;
            bVar2 = bVar;
            if (f13037v) {
                Log.d("ExifInterface", "Exception parsing HEIF file type box.", e);
            }
            if (bVar2 != null) {
                bVar2.close();
            }
            return 0;
        } catch (Throwable th2) {
            th = th2;
            bVar2 = bVar;
            if (bVar2 != null) {
                bVar2.close();
            }
            throw th;
        }
        if (!Arrays.equals(bArr2, C)) {
            bVar.close();
            return 0;
        }
        if (readInt == 1) {
            readInt = bVar.readLong();
            j2 = 16;
            if (readInt < 16) {
                bVar.close();
                return 0;
            }
        } else {
            j2 = 8;
        }
        if (readInt > bArr.length) {
            readInt = bArr.length;
        }
        long j4 = readInt - j2;
        if (j4 < 8) {
            bVar.close();
            return 0;
        }
        byte[] bArr3 = new byte[4];
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        for (long j5 = 0; j5 < j4 / 4; j5++) {
            try {
                bVar.readFully(bArr3);
                if (j5 != 1) {
                    if (Arrays.equals(bArr3, D)) {
                        z4 = true;
                    } else if (Arrays.equals(bArr3, E)) {
                        z5 = true;
                    } else if (Arrays.equals(bArr3, F) || Arrays.equals(bArr3, G)) {
                        z6 = true;
                    }
                    if (!z4) {
                        continue;
                    } else {
                        if (z5) {
                            bVar.close();
                            return 12;
                        }
                        if (z6) {
                            bVar.close();
                            return 15;
                        }
                    }
                }
            } catch (EOFException unused) {
                bVar.close();
                return 0;
            }
        }
        bVar.close();
        return 0;
    }

    private static boolean y(byte[] bArr) {
        int i4 = 0;
        while (true) {
            byte[] bArr2 = B;
            if (i4 >= bArr2.length) {
                return true;
            }
            if (bArr[i4] != bArr2[i4]) {
                return false;
            }
            i4++;
        }
    }

    private boolean z(byte[] bArr) {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder K2 = K(bVar2);
                this.f13049h = K2;
                bVar2.f(K2);
                short readShort = bVar2.readShort();
                boolean z4 = readShort == 20306 || readShort == 21330;
                bVar2.close();
                return z4;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public String f(String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c h4 = h(str);
        if (h4 == null) {
            return null;
        }
        if (!str.equals("GPSTimeStamp")) {
            if (!f13030n0.contains(str)) {
                return h4.j(this.f13049h);
            }
            try {
                return Double.toString(h4.h(this.f13049h));
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        int i4 = h4.a;
        if (i4 != 5 && i4 != 10) {
            Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + h4.a);
            return null;
        }
        e[] eVarArr = (e[]) h4.k(this.f13049h);
        if (eVarArr == null || eVarArr.length != 3) {
            Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
            return null;
        }
        e eVar = eVarArr[0];
        Integer valueOf = Integer.valueOf((int) (((float) eVar.a) / ((float) eVar.f13077b)));
        e eVar2 = eVarArr[1];
        Integer valueOf2 = Integer.valueOf((int) (((float) eVar2.a) / ((float) eVar2.f13077b)));
        e eVar3 = eVarArr[2];
        return String.format("%02d:%02d:%02d", valueOf, valueOf2, Integer.valueOf((int) (((float) eVar3.a) / ((float) eVar3.f13077b))));
    }

    public int g(String str, int i4) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        c h4 = h(str);
        if (h4 == null) {
            return i4;
        }
        try {
            return h4.i(this.f13049h);
        } catch (NumberFormatException unused) {
            return i4;
        }
    }

    public int p() {
        switch (g("Orientation", 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }
}
