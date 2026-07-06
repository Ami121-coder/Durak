package androidx.profileinstaller;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class f {
    static final byte[] a = {112, 114, 111, 0};

    /* renamed from: b, reason: collision with root package name */
    static final byte[] f7640b = {112, 114, 109, 0};

    private static void A(byte[] bArr, int i4, int i5, c cVar) {
        int m4 = m(i4, i5, cVar.f7636g);
        int i6 = m4 / 8;
        bArr[i6] = (byte) ((1 << (m4 % 8)) | bArr[i6]);
    }

    private static void B(InputStream inputStream) {
        d.h(inputStream);
        int j2 = d.j(inputStream);
        if (j2 == 6 || j2 == 7) {
            return;
        }
        while (j2 > 0) {
            d.j(inputStream);
            for (int j4 = d.j(inputStream); j4 > 0; j4--) {
                d.h(inputStream);
            }
            j2--;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean C(OutputStream outputStream, byte[] bArr, c[] cVarArr) {
        if (Arrays.equals(bArr, h.a)) {
            P(outputStream, cVarArr);
            return true;
        }
        if (Arrays.equals(bArr, h.f7649b)) {
            O(outputStream, cVarArr);
            return true;
        }
        if (Arrays.equals(bArr, h.f7651d)) {
            M(outputStream, cVarArr);
            return true;
        }
        if (Arrays.equals(bArr, h.f7650c)) {
            N(outputStream, cVarArr);
            return true;
        }
        if (!Arrays.equals(bArr, h.f7652e)) {
            return false;
        }
        L(outputStream, cVarArr);
        return true;
    }

    private static void D(OutputStream outputStream, c cVar) {
        int[] iArr = cVar.f7637h;
        int length = iArr.length;
        int i4 = 0;
        int i5 = 0;
        while (i4 < length) {
            int i6 = iArr[i4];
            d.p(outputStream, i6 - i5);
            i4++;
            i5 = i6;
        }
    }

    private static i E(c[] cVarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            d.p(byteArrayOutputStream, cVarArr.length);
            int i4 = 2;
            for (c cVar : cVarArr) {
                d.q(byteArrayOutputStream, cVar.f7632c);
                d.q(byteArrayOutputStream, cVar.f7633d);
                d.q(byteArrayOutputStream, cVar.f7636g);
                String j2 = j(cVar.a, cVar.f7631b, h.a);
                int k4 = d.k(j2);
                d.p(byteArrayOutputStream, k4);
                i4 = i4 + 14 + k4;
                d.n(byteArrayOutputStream, j2);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i4 == byteArray.length) {
                i iVar = new i(FileSectionType.DEX_FILES, i4, byteArray, false);
                byteArrayOutputStream.close();
                return iVar;
            }
            throw d.c("Expected size " + i4 + ", does not match actual size " + byteArray.length);
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void F(OutputStream outputStream, byte[] bArr) {
        outputStream.write(a);
        outputStream.write(bArr);
    }

    private static void G(OutputStream outputStream, c cVar) {
        K(outputStream, cVar);
        D(outputStream, cVar);
        I(outputStream, cVar);
    }

    private static void H(OutputStream outputStream, c cVar, String str) {
        d.p(outputStream, d.k(str));
        d.p(outputStream, cVar.f7634e);
        d.q(outputStream, cVar.f7635f);
        d.q(outputStream, cVar.f7632c);
        d.q(outputStream, cVar.f7636g);
        d.n(outputStream, str);
    }

    private static void I(OutputStream outputStream, c cVar) {
        byte[] bArr = new byte[k(cVar.f7636g)];
        for (Map.Entry entry : cVar.f7638i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                A(bArr, 2, intValue, cVar);
            }
            if ((intValue2 & 4) != 0) {
                A(bArr, 4, intValue, cVar);
            }
        }
        outputStream.write(bArr);
    }

    private static void J(OutputStream outputStream, int i4, c cVar) {
        byte[] bArr = new byte[l(i4, cVar.f7636g)];
        for (Map.Entry entry : cVar.f7638i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i5 = 0;
            for (int i6 = 1; i6 <= 4; i6 <<= 1) {
                if (i6 != 1 && (i6 & i4) != 0) {
                    if ((i6 & intValue2) == i6) {
                        int i7 = (cVar.f7636g * i5) + intValue;
                        int i8 = i7 / 8;
                        bArr[i8] = (byte) ((1 << (i7 % 8)) | bArr[i8]);
                    }
                    i5++;
                }
            }
        }
        outputStream.write(bArr);
    }

    private static void K(OutputStream outputStream, c cVar) {
        int i4 = 0;
        for (Map.Entry entry : cVar.f7638i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                d.p(outputStream, intValue - i4);
                d.p(outputStream, 0);
                i4 = intValue;
            }
        }
    }

    private static void L(OutputStream outputStream, c[] cVarArr) {
        d.p(outputStream, cVarArr.length);
        for (c cVar : cVarArr) {
            String j2 = j(cVar.a, cVar.f7631b, h.f7652e);
            d.p(outputStream, d.k(j2));
            d.p(outputStream, cVar.f7638i.size());
            d.p(outputStream, cVar.f7637h.length);
            d.q(outputStream, cVar.f7632c);
            d.n(outputStream, j2);
            Iterator it = cVar.f7638i.keySet().iterator();
            while (it.hasNext()) {
                d.p(outputStream, ((Integer) it.next()).intValue());
            }
            for (int i4 : cVar.f7637h) {
                d.p(outputStream, i4);
            }
        }
    }

    private static void M(OutputStream outputStream, c[] cVarArr) {
        d.r(outputStream, cVarArr.length);
        for (c cVar : cVarArr) {
            int size = cVar.f7638i.size() * 4;
            String j2 = j(cVar.a, cVar.f7631b, h.f7651d);
            d.p(outputStream, d.k(j2));
            d.p(outputStream, cVar.f7637h.length);
            d.q(outputStream, size);
            d.q(outputStream, cVar.f7632c);
            d.n(outputStream, j2);
            Iterator it = cVar.f7638i.keySet().iterator();
            while (it.hasNext()) {
                d.p(outputStream, ((Integer) it.next()).intValue());
                d.p(outputStream, 0);
            }
            for (int i4 : cVar.f7637h) {
                d.p(outputStream, i4);
            }
        }
    }

    private static void N(OutputStream outputStream, c[] cVarArr) {
        byte[] b2 = b(cVarArr, h.f7650c);
        d.r(outputStream, cVarArr.length);
        d.m(outputStream, b2);
    }

    private static void O(OutputStream outputStream, c[] cVarArr) {
        byte[] b2 = b(cVarArr, h.f7649b);
        d.r(outputStream, cVarArr.length);
        d.m(outputStream, b2);
    }

    private static void P(OutputStream outputStream, c[] cVarArr) {
        Q(outputStream, cVarArr);
    }

    private static void Q(OutputStream outputStream, c[] cVarArr) {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(E(cVarArr));
        arrayList.add(c(cVarArr));
        arrayList.add(d(cVarArr));
        long length2 = h.a.length + a.length + 4 + (arrayList.size() * 16);
        d.q(outputStream, arrayList.size());
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            i iVar = (i) arrayList.get(i4);
            d.q(outputStream, iVar.a.b());
            d.q(outputStream, length2);
            if (iVar.f7657d) {
                byte[] bArr = iVar.f7656c;
                long length3 = bArr.length;
                byte[] b2 = d.b(bArr);
                arrayList2.add(b2);
                d.q(outputStream, b2.length);
                d.q(outputStream, length3);
                length = b2.length;
            } else {
                arrayList2.add(iVar.f7656c);
                d.q(outputStream, iVar.f7656c.length);
                d.q(outputStream, 0L);
                length = iVar.f7656c.length;
            }
            length2 += length;
        }
        for (int i5 = 0; i5 < arrayList2.size(); i5++) {
            outputStream.write((byte[]) arrayList2.get(i5));
        }
    }

    private static int a(c cVar) {
        Iterator it = cVar.f7638i.entrySet().iterator();
        int i4 = 0;
        while (it.hasNext()) {
            i4 |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
        }
        return i4;
    }

    private static byte[] b(c[] cVarArr, byte[] bArr) {
        int i4 = 0;
        int i5 = 0;
        for (c cVar : cVarArr) {
            i5 += d.k(j(cVar.a, cVar.f7631b, bArr)) + 16 + (cVar.f7634e * 2) + cVar.f7635f + k(cVar.f7636g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i5);
        if (Arrays.equals(bArr, h.f7650c)) {
            int length = cVarArr.length;
            while (i4 < length) {
                c cVar2 = cVarArr[i4];
                H(byteArrayOutputStream, cVar2, j(cVar2.a, cVar2.f7631b, bArr));
                G(byteArrayOutputStream, cVar2);
                i4++;
            }
        } else {
            for (c cVar3 : cVarArr) {
                H(byteArrayOutputStream, cVar3, j(cVar3.a, cVar3.f7631b, bArr));
            }
            int length2 = cVarArr.length;
            while (i4 < length2) {
                G(byteArrayOutputStream, cVarArr[i4]);
                i4++;
            }
        }
        if (byteArrayOutputStream.size() == i5) {
            return byteArrayOutputStream.toByteArray();
        }
        throw d.c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i5);
    }

    private static i c(c[] cVarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i4 = 0;
        for (int i5 = 0; i5 < cVarArr.length; i5++) {
            try {
                c cVar = cVarArr[i5];
                d.p(byteArrayOutputStream, i5);
                d.p(byteArrayOutputStream, cVar.f7634e);
                i4 = i4 + 4 + (cVar.f7634e * 2);
                D(byteArrayOutputStream, cVar);
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i4 == byteArray.length) {
            i iVar = new i(FileSectionType.CLASSES, i4, byteArray, true);
            byteArrayOutputStream.close();
            return iVar;
        }
        throw d.c("Expected size " + i4 + ", does not match actual size " + byteArray.length);
    }

    private static i d(c[] cVarArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i4 = 0;
        for (int i5 = 0; i5 < cVarArr.length; i5++) {
            try {
                c cVar = cVarArr[i5];
                int a3 = a(cVar);
                byte[] e4 = e(a3, cVar);
                byte[] f4 = f(cVar);
                d.p(byteArrayOutputStream, i5);
                int length = e4.length + 2 + f4.length;
                d.q(byteArrayOutputStream, length);
                d.p(byteArrayOutputStream, a3);
                byteArrayOutputStream.write(e4);
                byteArrayOutputStream.write(f4);
                i4 = i4 + 6 + length;
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i4 == byteArray.length) {
            i iVar = new i(FileSectionType.METHODS, i4, byteArray, true);
            byteArrayOutputStream.close();
            return iVar;
        }
        throw d.c("Expected size " + i4 + ", does not match actual size " + byteArray.length);
    }

    private static byte[] e(int i4, c cVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            J(byteArrayOutputStream, i4, cVar);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static byte[] f(c cVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            K(byteArrayOutputStream, cVar);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static String g(String str, String str2) {
        return "!".equals(str2) ? str.replace(":", "!") : ":".equals(str2) ? str.replace("!", ":") : str;
    }

    private static String h(String str) {
        int indexOf = str.indexOf("!");
        if (indexOf < 0) {
            indexOf = str.indexOf(":");
        }
        return indexOf > 0 ? str.substring(indexOf + 1) : str;
    }

    private static c i(c[] cVarArr, String str) {
        if (cVarArr.length <= 0) {
            return null;
        }
        String h4 = h(str);
        for (int i4 = 0; i4 < cVarArr.length; i4++) {
            if (cVarArr[i4].f7631b.equals(h4)) {
                return cVarArr[i4];
            }
        }
        return null;
    }

    private static String j(String str, String str2, byte[] bArr) {
        String a3 = h.a(bArr);
        if (str.length() <= 0) {
            return g(str2, a3);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return g(str2, a3);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + h.a(bArr) + str2;
    }

    private static int k(int i4) {
        return z(i4 * 2) / 8;
    }

    private static int l(int i4, int i5) {
        return z(Integer.bitCount(i4 & (-2)) * i5) / 8;
    }

    private static int m(int i4, int i5, int i6) {
        if (i4 == 1) {
            throw d.c("HOT methods are not stored in the bitmap");
        }
        if (i4 == 2) {
            return i5;
        }
        if (i4 == 4) {
            return i5 + i6;
        }
        throw d.c("Unexpected flag: " + i4);
    }

    private static int[] n(InputStream inputStream, int i4) {
        int[] iArr = new int[i4];
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            i5 += d.h(inputStream);
            iArr[i6] = i5;
        }
        return iArr;
    }

    private static int o(BitSet bitSet, int i4, int i5) {
        int i6 = bitSet.get(m(2, i4, i5)) ? 2 : 0;
        return bitSet.get(m(4, i4, i5)) ? i6 | 4 : i6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static byte[] p(InputStream inputStream, byte[] bArr) {
        if (Arrays.equals(bArr, d.d(inputStream, bArr.length))) {
            return d.d(inputStream, h.f7649b.length);
        }
        throw d.c("Invalid magic");
    }

    private static void q(InputStream inputStream, c cVar) {
        int available = inputStream.available() - cVar.f7635f;
        int i4 = 0;
        while (inputStream.available() > available) {
            i4 += d.h(inputStream);
            cVar.f7638i.put(Integer.valueOf(i4), 1);
            for (int h4 = d.h(inputStream); h4 > 0; h4--) {
                B(inputStream);
            }
        }
        if (inputStream.available() != available) {
            throw d.c("Read too much data during profile line parse");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c[] r(InputStream inputStream, byte[] bArr, byte[] bArr2, c[] cVarArr) {
        if (Arrays.equals(bArr, h.f7653f)) {
            if (Arrays.equals(h.a, bArr2)) {
                throw d.c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return s(inputStream, bArr, cVarArr);
        }
        if (Arrays.equals(bArr, h.f7654g)) {
            return u(inputStream, bArr2, cVarArr);
        }
        throw d.c("Unsupported meta version");
    }

    static c[] s(InputStream inputStream, byte[] bArr, c[] cVarArr) {
        if (!Arrays.equals(bArr, h.f7653f)) {
            throw d.c("Unsupported meta version");
        }
        int j2 = d.j(inputStream);
        byte[] e4 = d.e(inputStream, (int) d.i(inputStream), (int) d.i(inputStream));
        if (inputStream.read() > 0) {
            throw d.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(e4);
        try {
            c[] t4 = t(byteArrayInputStream, j2, cVarArr);
            byteArrayInputStream.close();
            return t4;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static c[] t(InputStream inputStream, int i4, c[] cVarArr) {
        if (inputStream.available() == 0) {
            return new c[0];
        }
        if (i4 != cVarArr.length) {
            throw d.c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i4];
        int[] iArr = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int h4 = d.h(inputStream);
            iArr[i5] = d.h(inputStream);
            strArr[i5] = d.f(inputStream, h4);
        }
        for (int i6 = 0; i6 < i4; i6++) {
            c cVar = cVarArr[i6];
            if (!cVar.f7631b.equals(strArr[i6])) {
                throw d.c("Order of dexfiles in metadata did not match baseline");
            }
            int i7 = iArr[i6];
            cVar.f7634e = i7;
            cVar.f7637h = n(inputStream, i7);
        }
        return cVarArr;
    }

    static c[] u(InputStream inputStream, byte[] bArr, c[] cVarArr) {
        int h4 = d.h(inputStream);
        byte[] e4 = d.e(inputStream, (int) d.i(inputStream), (int) d.i(inputStream));
        if (inputStream.read() > 0) {
            throw d.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(e4);
        try {
            c[] v4 = v(byteArrayInputStream, bArr, h4, cVarArr);
            byteArrayInputStream.close();
            return v4;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static c[] v(InputStream inputStream, byte[] bArr, int i4, c[] cVarArr) {
        if (inputStream.available() == 0) {
            return new c[0];
        }
        if (i4 != cVarArr.length) {
            throw d.c("Mismatched number of dex files found in metadata");
        }
        for (int i5 = 0; i5 < i4; i5++) {
            d.h(inputStream);
            String f4 = d.f(inputStream, d.h(inputStream));
            long i6 = d.i(inputStream);
            int h4 = d.h(inputStream);
            c i7 = i(cVarArr, f4);
            if (i7 == null) {
                throw d.c("Missing profile key: " + f4);
            }
            i7.f7633d = i6;
            int[] n4 = n(inputStream, h4);
            if (Arrays.equals(bArr, h.f7652e)) {
                i7.f7634e = h4;
                i7.f7637h = n4;
            }
        }
        return cVarArr;
    }

    private static void w(InputStream inputStream, c cVar) {
        BitSet valueOf = BitSet.valueOf(d.d(inputStream, d.a(cVar.f7636g * 2)));
        int i4 = 0;
        while (true) {
            int i5 = cVar.f7636g;
            if (i4 >= i5) {
                return;
            }
            int o2 = o(valueOf, i4, i5);
            if (o2 != 0) {
                Integer num = (Integer) cVar.f7638i.get(Integer.valueOf(i4));
                if (num == null) {
                    num = 0;
                }
                cVar.f7638i.put(Integer.valueOf(i4), Integer.valueOf(o2 | num.intValue()));
            }
            i4++;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c[] x(InputStream inputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, h.f7649b)) {
            throw d.c("Unsupported version");
        }
        int j2 = d.j(inputStream);
        byte[] e4 = d.e(inputStream, (int) d.i(inputStream), (int) d.i(inputStream));
        if (inputStream.read() > 0) {
            throw d.c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(e4);
        try {
            c[] y4 = y(byteArrayInputStream, str, j2);
            byteArrayInputStream.close();
            return y4;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static c[] y(InputStream inputStream, String str, int i4) {
        if (inputStream.available() == 0) {
            return new c[0];
        }
        c[] cVarArr = new c[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            int h4 = d.h(inputStream);
            int h5 = d.h(inputStream);
            cVarArr[i5] = new c(str, d.f(inputStream, h4), d.i(inputStream), 0L, h5, (int) d.i(inputStream), (int) d.i(inputStream), new int[h5], new TreeMap());
        }
        for (int i6 = 0; i6 < i4; i6++) {
            c cVar = cVarArr[i6];
            q(inputStream, cVar);
            cVar.f7637h = n(inputStream, cVar.f7634e);
            w(inputStream, cVar);
        }
        return cVarArr;
    }

    private static int z(int i4) {
        return (i4 + 7) & (-8);
    }
}
