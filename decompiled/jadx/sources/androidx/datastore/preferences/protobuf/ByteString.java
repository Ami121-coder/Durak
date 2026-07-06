package androidx.datastore.preferences.protobuf;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class ByteString implements Iterable<Byte>, Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final ByteString f4882b = new LiteralByteString(u.f5092d);

    /* renamed from: c, reason: collision with root package name */
    private static final e f4883c;

    /* renamed from: d, reason: collision with root package name */
    private static final Comparator f4884d;
    private static final long serialVersionUID = 1;
    private int hash = 0;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class BoundedByteString extends LiteralByteString {
        private static final long serialVersionUID = 1;
        private final int bytesLength;
        private final int bytesOffset;

        BoundedByteString(byte[] bArr, int i4, int i5) {
            super(bArr);
            ByteString.e(i4, i4 + i5, bArr.length);
            this.bytesOffset = i4;
            this.bytesLength = i5;
        }

        private void readObject(ObjectInputStream objectInputStream) {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public byte b(int i4) {
            ByteString.d(i4, size());
            return this.bytes[this.bytesOffset + i4];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        protected void i(byte[] bArr, int i4, int i5, int i6) {
            System.arraycopy(this.bytes, v() + i4, bArr, i5, i6);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        byte j(int i4) {
            return this.bytes[this.bytesOffset + i4];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public int size() {
            return this.bytesLength;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString
        protected int v() {
            return this.bytesOffset;
        }

        Object writeReplace() {
            return ByteString.r(o());
        }
    }

    /* loaded from: classes.dex */
    static abstract class LeafByteString extends ByteString {
        private static final long serialVersionUID = 1;

        private LeafByteString() {
        }

        /* synthetic */ LeafByteString(a aVar) {
            this();
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class LiteralByteString extends LeafByteString {
        private static final long serialVersionUID = 1;
        protected final byte[] bytes;

        LiteralByteString(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.bytes = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public byte b(int i4) {
            return this.bytes[i4];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteString) || size() != ((ByteString) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof LiteralByteString)) {
                return obj.equals(this);
            }
            LiteralByteString literalByteString = (LiteralByteString) obj;
            int m4 = m();
            int m5 = literalByteString.m();
            if (m4 == 0 || m5 == 0 || m4 == m5) {
                return u(literalByteString, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        protected void i(byte[] bArr, int i4, int i5, int i6) {
            System.arraycopy(this.bytes, i4, bArr, i5, i6);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        byte j(int i4) {
            return this.bytes[i4];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        protected final int l(int i4, int i5, int i6) {
            return u.g(i4, this.bytes, v() + i5, i6);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final ByteString n(int i4, int i5) {
            int e4 = ByteString.e(i4, i5, size());
            return e4 == 0 ? ByteString.f4882b : new BoundedByteString(this.bytes, v() + i4, e4);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public int size() {
            return this.bytes.length;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        final void t(androidx.datastore.preferences.protobuf.f fVar) {
            fVar.a(this.bytes, v(), size());
        }

        final boolean u(ByteString byteString, int i4, int i5) {
            if (i5 > byteString.size()) {
                throw new IllegalArgumentException("Length too large: " + i5 + size());
            }
            int i6 = i4 + i5;
            if (i6 > byteString.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i4 + ", " + i5 + ", " + byteString.size());
            }
            if (!(byteString instanceof LiteralByteString)) {
                return byteString.n(i4, i6).equals(n(0, i5));
            }
            LiteralByteString literalByteString = (LiteralByteString) byteString;
            byte[] bArr = this.bytes;
            byte[] bArr2 = literalByteString.bytes;
            int v4 = v() + i5;
            int v5 = v();
            int v6 = literalByteString.v() + i4;
            while (v5 < v4) {
                if (bArr[v5] != bArr2[v6]) {
                    return false;
                }
                v5++;
                v6++;
            }
            return true;
        }

        protected int v() {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends c {

        /* renamed from: b, reason: collision with root package name */
        private int f4885b = 0;

        /* renamed from: c, reason: collision with root package name */
        private final int f4886c;

        a() {
            this.f4886c = ByteString.this.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4885b < this.f4886c;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.f
        public byte nextByte() {
            int i4 = this.f4885b;
            if (i4 >= this.f4886c) {
                throw new NoSuchElementException();
            }
            this.f4885b = i4 + 1;
            return ByteString.this.j(i4);
        }
    }

    /* loaded from: classes.dex */
    class b implements Comparator {
        b() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ByteString byteString, ByteString byteString2) {
            f k4 = byteString.k();
            f k5 = byteString2.k();
            while (k4.hasNext() && k5.hasNext()) {
                int compareTo = Integer.valueOf(ByteString.p(k4.nextByte())).compareTo(Integer.valueOf(ByteString.p(k5.nextByte())));
                if (compareTo != 0) {
                    return compareTo;
                }
            }
            return Integer.valueOf(byteString.size()).compareTo(Integer.valueOf(byteString2.size()));
        }
    }

    /* loaded from: classes.dex */
    static abstract class c implements f {
        c() {
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* loaded from: classes.dex */
    private static final class d implements e {
        private d() {
        }

        /* synthetic */ d(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.e
        public byte[] copyFrom(byte[] bArr, int i4, int i5) {
            return Arrays.copyOfRange(bArr, i4, i5 + i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface e {
        byte[] copyFrom(byte[] bArr, int i4, int i5);
    }

    /* loaded from: classes.dex */
    public interface f extends Iterator {
        byte nextByte();
    }

    /* loaded from: classes.dex */
    private static final class g implements e {
        private g() {
        }

        /* synthetic */ g(a aVar) {
            this();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.e
        public byte[] copyFrom(byte[] bArr, int i4, int i5) {
            byte[] bArr2 = new byte[i5];
            System.arraycopy(bArr, i4, bArr2, 0, i5);
            return bArr2;
        }
    }

    static {
        a aVar = null;
        f4883c = androidx.datastore.preferences.protobuf.d.c() ? new g(aVar) : new d(aVar);
        f4884d = new b();
    }

    ByteString() {
    }

    static void d(int i4, int i5) {
        if (((i5 - (i4 + 1)) | i4) < 0) {
            if (i4 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i4);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i4 + ", " + i5);
        }
    }

    static int e(int i4, int i5, int i6) {
        int i7 = i5 - i4;
        if ((i4 | i5 | i7 | (i6 - i5)) >= 0) {
            return i7;
        }
        if (i4 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i4 + " < 0");
        }
        if (i5 < i4) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i4 + ", " + i5);
        }
        throw new IndexOutOfBoundsException("End index: " + i5 + " >= " + i6);
    }

    public static ByteString f(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public static ByteString g(byte[] bArr, int i4, int i5) {
        e(i4, i4 + i5, bArr.length);
        return new LiteralByteString(f4883c.copyFrom(bArr, i4, i5));
    }

    public static ByteString h(String str) {
        return new LiteralByteString(str.getBytes(u.f5090b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int p(byte b2) {
        return b2 & 255;
    }

    private String q() {
        if (size() <= 50) {
            return b1.a(this);
        }
        return b1.a(n(0, 47)) + "...";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ByteString r(byte[] bArr) {
        return new LiteralByteString(bArr);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ByteString s(byte[] bArr, int i4, int i5) {
        return new BoundedByteString(bArr, i4, i5);
    }

    public abstract byte b(int i4);

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int i4 = this.hash;
        if (i4 == 0) {
            int size = size();
            i4 = l(size, 0, size);
            if (i4 == 0) {
                i4 = 1;
            }
            this.hash = i4;
        }
        return i4;
    }

    protected abstract void i(byte[] bArr, int i4, int i5, int i6);

    abstract byte j(int i4);

    public f k() {
        return new a();
    }

    protected abstract int l(int i4, int i5, int i6);

    protected final int m() {
        return this.hash;
    }

    public abstract ByteString n(int i4, int i5);

    public final byte[] o() {
        int size = size();
        if (size == 0) {
            return u.f5092d;
        }
        byte[] bArr = new byte[size];
        i(bArr, 0, 0, size);
        return bArr;
    }

    public abstract int size();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void t(androidx.datastore.preferences.protobuf.f fVar);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), q());
    }
}
