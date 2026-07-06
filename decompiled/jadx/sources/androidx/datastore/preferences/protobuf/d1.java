package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.Writer;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class d1 {

    /* renamed from: f, reason: collision with root package name */
    private static final d1 f5001f = new d1(0, new int[0], new Object[0], false);
    private int a;

    /* renamed from: b, reason: collision with root package name */
    private int[] f5002b;

    /* renamed from: c, reason: collision with root package name */
    private Object[] f5003c;

    /* renamed from: d, reason: collision with root package name */
    private int f5004d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f5005e;

    private d1() {
        this(0, new int[8], new Object[8], true);
    }

    private d1(int i4, int[] iArr, Object[] objArr, boolean z4) {
        this.f5004d = -1;
        this.a = i4;
        this.f5002b = iArr;
        this.f5003c = objArr;
        this.f5005e = z4;
    }

    private void b(int i4) {
        int[] iArr = this.f5002b;
        if (i4 > iArr.length) {
            int i5 = this.a;
            int i6 = i5 + (i5 / 2);
            if (i6 >= i4) {
                i4 = i6;
            }
            if (i4 < 8) {
                i4 = 8;
            }
            this.f5002b = Arrays.copyOf(iArr, i4);
            this.f5003c = Arrays.copyOf(this.f5003c, i4);
        }
    }

    public static d1 c() {
        return f5001f;
    }

    private static int f(int[] iArr, int i4) {
        int i5 = 17;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        return i5;
    }

    private static int g(Object[] objArr, int i4) {
        int i5 = 17;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 = (i5 * 31) + objArr[i6].hashCode();
        }
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d1 j(d1 d1Var, d1 d1Var2) {
        int i4 = d1Var.a + d1Var2.a;
        int[] copyOf = Arrays.copyOf(d1Var.f5002b, i4);
        System.arraycopy(d1Var2.f5002b, 0, copyOf, d1Var.a, d1Var2.a);
        Object[] copyOf2 = Arrays.copyOf(d1Var.f5003c, i4);
        System.arraycopy(d1Var2.f5003c, 0, copyOf2, d1Var.a, d1Var2.a);
        return new d1(i4, copyOf, copyOf2, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static d1 k() {
        return new d1();
    }

    private static boolean l(Object[] objArr, Object[] objArr2, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            if (!objArr[i5].equals(objArr2[i5])) {
                return false;
            }
        }
        return true;
    }

    private static boolean o(int[] iArr, int[] iArr2, int i4) {
        for (int i5 = 0; i5 < i4; i5++) {
            if (iArr[i5] != iArr2[i5]) {
                return false;
            }
        }
        return true;
    }

    private static void q(int i4, Object obj, Writer writer) {
        int a = WireFormat.a(i4);
        int b2 = WireFormat.b(i4);
        if (b2 == 0) {
            writer.writeInt64(a, ((Long) obj).longValue());
            return;
        }
        if (b2 == 1) {
            writer.writeFixed64(a, ((Long) obj).longValue());
            return;
        }
        if (b2 == 2) {
            writer.b(a, (ByteString) obj);
            return;
        }
        if (b2 != 3) {
            if (b2 != 5) {
                throw new RuntimeException(InvalidProtocolBufferException.e());
            }
            writer.writeFixed32(a, ((Integer) obj).intValue());
        } else if (writer.fieldOrder() == Writer.FieldOrder.ASCENDING) {
            writer.writeStartGroup(a);
            ((d1) obj).r(writer);
            writer.writeEndGroup(a);
        } else {
            writer.writeEndGroup(a);
            ((d1) obj).r(writer);
            writer.writeStartGroup(a);
        }
    }

    void a() {
        if (!this.f5005e) {
            throw new UnsupportedOperationException();
        }
    }

    public int d() {
        int R;
        int i4 = this.f5004d;
        if (i4 != -1) {
            return i4;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.a; i6++) {
            int i7 = this.f5002b[i6];
            int a = WireFormat.a(i7);
            int b2 = WireFormat.b(i7);
            if (b2 == 0) {
                R = CodedOutputStream.R(a, ((Long) this.f5003c[i6]).longValue());
            } else if (b2 == 1) {
                R = CodedOutputStream.n(a, ((Long) this.f5003c[i6]).longValue());
            } else if (b2 == 2) {
                R = CodedOutputStream.f(a, (ByteString) this.f5003c[i6]);
            } else if (b2 == 3) {
                R = (CodedOutputStream.O(a) * 2) + ((d1) this.f5003c[i6]).d();
            } else {
                if (b2 != 5) {
                    throw new IllegalStateException(InvalidProtocolBufferException.e());
                }
                R = CodedOutputStream.l(a, ((Integer) this.f5003c[i6]).intValue());
            }
            i5 += R;
        }
        this.f5004d = i5;
        return i5;
    }

    public int e() {
        int i4 = this.f5004d;
        if (i4 != -1) {
            return i4;
        }
        int i5 = 0;
        for (int i6 = 0; i6 < this.a; i6++) {
            i5 += CodedOutputStream.D(WireFormat.a(this.f5002b[i6]), (ByteString) this.f5003c[i6]);
        }
        this.f5004d = i5;
        return i5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        int i4 = this.a;
        return i4 == d1Var.a && o(this.f5002b, d1Var.f5002b, i4) && l(this.f5003c, d1Var.f5003c, this.a);
    }

    public void h() {
        if (this.f5005e) {
            this.f5005e = false;
        }
    }

    public int hashCode() {
        int i4 = this.a;
        return ((((527 + i4) * 31) + f(this.f5002b, i4)) * 31) + g(this.f5003c, this.a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d1 i(d1 d1Var) {
        if (d1Var.equals(c())) {
            return this;
        }
        a();
        int i4 = this.a + d1Var.a;
        b(i4);
        System.arraycopy(d1Var.f5002b, 0, this.f5002b, this.a, d1Var.a);
        System.arraycopy(d1Var.f5003c, 0, this.f5003c, this.a, d1Var.a);
        this.a = i4;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void m(StringBuilder sb, int i4) {
        for (int i5 = 0; i5 < this.a; i5++) {
            k0.d(sb, i4, String.valueOf(WireFormat.a(this.f5002b[i5])), this.f5003c[i5]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(int i4, Object obj) {
        a();
        b(this.a + 1);
        int[] iArr = this.f5002b;
        int i5 = this.a;
        iArr[i5] = i4;
        this.f5003c[i5] = obj;
        this.a = i5 + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(Writer writer) {
        if (writer.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            for (int i4 = this.a - 1; i4 >= 0; i4--) {
                writer.writeMessageSetItem(WireFormat.a(this.f5002b[i4]), this.f5003c[i4]);
            }
            return;
        }
        for (int i5 = 0; i5 < this.a; i5++) {
            writer.writeMessageSetItem(WireFormat.a(this.f5002b[i5]), this.f5003c[i5]);
        }
    }

    public void r(Writer writer) {
        if (this.a == 0) {
            return;
        }
        if (writer.fieldOrder() == Writer.FieldOrder.ASCENDING) {
            for (int i4 = 0; i4 < this.a; i4++) {
                q(this.f5002b[i4], this.f5003c[i4], writer);
            }
            return;
        }
        for (int i5 = this.a - 1; i5 >= 0; i5--) {
            q(this.f5002b[i5], this.f5003c[i5], writer);
        }
    }
}
