package androidx.media3.datasource.cache;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.database.DatabaseIOException;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.UnmodifiableIterator;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import y0.n0;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f {
    private final HashMap a;

    /* renamed from: b, reason: collision with root package name */
    private final SparseArray f6018b;

    /* renamed from: c, reason: collision with root package name */
    private final SparseBooleanArray f6019c;

    /* renamed from: d, reason: collision with root package name */
    private final SparseBooleanArray f6020d;

    /* renamed from: e, reason: collision with root package name */
    private c f6021e;

    /* renamed from: f, reason: collision with root package name */
    private c f6022f;

    /* loaded from: classes.dex */
    private static final class a implements c {

        /* renamed from: e, reason: collision with root package name */
        private static final String[] f6023e = {"id", "key", "metadata"};
        private final a1.a a;

        /* renamed from: b, reason: collision with root package name */
        private final SparseArray f6024b = new SparseArray();

        /* renamed from: c, reason: collision with root package name */
        private String f6025c;

        /* renamed from: d, reason: collision with root package name */
        private String f6026d;

        public a(a1.a aVar) {
            this.a = aVar;
        }

        private void h(SQLiteDatabase sQLiteDatabase, e eVar) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            f.r(eVar.c(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(eVar.a));
            contentValues.put("key", eVar.f6013b);
            contentValues.put("metadata", byteArray);
            sQLiteDatabase.replaceOrThrow((String) y0.a.e(this.f6026d), null, contentValues);
        }

        private static void i(a1.a aVar, String str) {
            try {
                String m4 = m(str);
                SQLiteDatabase writableDatabase = aVar.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    a1.d.c(writableDatabase, 1, str);
                    k(writableDatabase, m4);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e4) {
                throw new DatabaseIOException(e4);
            }
        }

        private void j(SQLiteDatabase sQLiteDatabase, int i4) {
            sQLiteDatabase.delete((String) y0.a.e(this.f6026d), "id = ?", new String[]{Integer.toString(i4)});
        }

        private static void k(SQLiteDatabase sQLiteDatabase, String str) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        private Cursor l() {
            return this.a.getReadableDatabase().query((String) y0.a.e(this.f6026d), f6023e, null, null, null, null, null);
        }

        private static String m(String str) {
            return "ExoPlayerCacheIndex" + str;
        }

        private void n(SQLiteDatabase sQLiteDatabase) {
            a1.d.d(sQLiteDatabase, 1, (String) y0.a.e(this.f6025c), 1);
            k(sQLiteDatabase, (String) y0.a.e(this.f6026d));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.f6026d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }

        @Override // androidx.media3.datasource.cache.f.c
        public boolean a() {
            try {
                return a1.d.b(this.a.getReadableDatabase(), 1, (String) y0.a.e(this.f6025c)) != -1;
            } catch (SQLException e4) {
                throw new DatabaseIOException(e4);
            }
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void b(HashMap hashMap) {
            if (this.f6024b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i4 = 0; i4 < this.f6024b.size(); i4++) {
                    try {
                        e eVar = (e) this.f6024b.valueAt(i4);
                        if (eVar == null) {
                            j(writableDatabase, this.f6024b.keyAt(i4));
                        } else {
                            h(writableDatabase, eVar);
                        }
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f6024b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e4) {
                throw new DatabaseIOException(e4);
            }
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void c(long j2) {
            String hexString = Long.toHexString(j2);
            this.f6025c = hexString;
            this.f6026d = m(hexString);
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void d(e eVar, boolean z4) {
            if (z4) {
                this.f6024b.delete(eVar.a);
            } else {
                this.f6024b.put(eVar.a, null);
            }
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void delete() {
            i(this.a, (String) y0.a.e(this.f6025c));
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void e(HashMap hashMap) {
            try {
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    n(writableDatabase);
                    Iterator it = hashMap.values().iterator();
                    while (it.hasNext()) {
                        h(writableDatabase, (e) it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f6024b.clear();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            } catch (SQLException e4) {
                throw new DatabaseIOException(e4);
            }
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void f(e eVar) {
            this.f6024b.put(eVar.a, eVar);
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void g(HashMap hashMap, SparseArray sparseArray) {
            y0.a.g(this.f6024b.size() == 0);
            try {
                if (a1.d.b(this.a.getReadableDatabase(), 1, (String) y0.a.e(this.f6025c)) != 1) {
                    SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        n(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th) {
                        writableDatabase.endTransaction();
                        throw th;
                    }
                }
                Cursor l4 = l();
                while (l4.moveToNext()) {
                    try {
                        e eVar = new e(l4.getInt(0), (String) y0.a.e(l4.getString(1)), f.o(new DataInputStream(new ByteArrayInputStream(l4.getBlob(2)))));
                        hashMap.put(eVar.f6013b, eVar);
                        sparseArray.put(eVar.a, eVar.f6013b);
                    } finally {
                    }
                }
                l4.close();
            } catch (SQLiteException e4) {
                hashMap.clear();
                sparseArray.clear();
                throw new DatabaseIOException(e4);
            }
        }
    }

    /* loaded from: classes.dex */
    private static class b implements c {
        private final boolean a;

        /* renamed from: b, reason: collision with root package name */
        private final Cipher f6027b;

        /* renamed from: c, reason: collision with root package name */
        private final SecretKeySpec f6028c;

        /* renamed from: d, reason: collision with root package name */
        private final SecureRandom f6029d;

        /* renamed from: e, reason: collision with root package name */
        private final y0.b f6030e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f6031f;

        /* renamed from: g, reason: collision with root package name */
        private g f6032g;

        public b(File file, byte[] bArr, boolean z4) {
            Cipher cipher;
            SecretKeySpec secretKeySpec;
            y0.a.g((bArr == null && z4) ? false : true);
            if (bArr != null) {
                y0.a.a(bArr.length == 16);
                try {
                    cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e4) {
                    throw new IllegalStateException(e4);
                }
            } else {
                y0.a.a(!z4);
                cipher = null;
                secretKeySpec = null;
            }
            this.a = z4;
            this.f6027b = cipher;
            this.f6028c = secretKeySpec;
            this.f6029d = z4 ? new SecureRandom() : null;
            this.f6030e = new y0.b(file);
        }

        private int h(e eVar, int i4) {
            int i5;
            int hashCode;
            int hashCode2 = (eVar.a * 31) + eVar.f6013b.hashCode();
            if (i4 < 2) {
                long a = c1.e.a(eVar.c());
                i5 = hashCode2 * 31;
                hashCode = (int) (a ^ (a >>> 32));
            } else {
                i5 = hashCode2 * 31;
                hashCode = eVar.c().hashCode();
            }
            return i5 + hashCode;
        }

        private e i(int i4, DataInputStream dataInputStream) {
            c1.h o2;
            int readInt = dataInputStream.readInt();
            String readUTF = dataInputStream.readUTF();
            if (i4 < 2) {
                long readLong = dataInputStream.readLong();
                c1.g gVar = new c1.g();
                c1.g.g(gVar, readLong);
                o2 = c1.h.f8758c.e(gVar);
            } else {
                o2 = f.o(dataInputStream);
            }
            return new e(readInt, readUTF, o2);
        }

        private boolean j(HashMap hashMap, SparseArray sparseArray) {
            BufferedInputStream bufferedInputStream;
            DataInputStream dataInputStream;
            if (!this.f6030e.c()) {
                return true;
            }
            DataInputStream dataInputStream2 = null;
            try {
                bufferedInputStream = new BufferedInputStream(this.f6030e.d());
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                int readInt = dataInputStream.readInt();
                if (readInt >= 0 && readInt <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f6027b == null) {
                            n0.l(dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f6027b.init(2, (Key) n0.h(this.f6028c), new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f6027b));
                        } catch (InvalidAlgorithmParameterException e4) {
                            e = e4;
                            throw new IllegalStateException(e);
                        } catch (InvalidKeyException e5) {
                            e = e5;
                            throw new IllegalStateException(e);
                        }
                    } else if (this.a) {
                        this.f6031f = true;
                    }
                    int readInt2 = dataInputStream.readInt();
                    int i4 = 0;
                    for (int i5 = 0; i5 < readInt2; i5++) {
                        e i6 = i(readInt, dataInputStream);
                        hashMap.put(i6.f6013b, i6);
                        sparseArray.put(i6.a, i6.f6013b);
                        i4 += h(i6, readInt);
                    }
                    int readInt3 = dataInputStream.readInt();
                    boolean z4 = dataInputStream.read() == -1;
                    if (readInt3 == i4 && z4) {
                        n0.l(dataInputStream);
                        return true;
                    }
                    n0.l(dataInputStream);
                    return false;
                }
                n0.l(dataInputStream);
                return false;
            } catch (IOException unused2) {
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    n0.l(dataInputStream2);
                }
                return false;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    n0.l(dataInputStream2);
                }
                throw th;
            }
        }

        private void k(e eVar, DataOutputStream dataOutputStream) {
            dataOutputStream.writeInt(eVar.a);
            dataOutputStream.writeUTF(eVar.f6013b);
            f.r(eVar.c(), dataOutputStream);
        }

        private void l(HashMap hashMap) {
            g gVar;
            DataOutputStream dataOutputStream;
            Closeable closeable = null;
            try {
                OutputStream f4 = this.f6030e.f();
                g gVar2 = this.f6032g;
                if (gVar2 == null) {
                    this.f6032g = new g(f4);
                } else {
                    gVar2.a(f4);
                }
                gVar = this.f6032g;
                dataOutputStream = new DataOutputStream(gVar);
            } catch (Throwable th) {
                th = th;
            }
            try {
                dataOutputStream.writeInt(2);
                int i4 = 0;
                dataOutputStream.writeInt(this.a ? 1 : 0);
                if (this.a) {
                    byte[] bArr = new byte[16];
                    ((SecureRandom) n0.h(this.f6029d)).nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        ((Cipher) n0.h(this.f6027b)).init(1, (Key) n0.h(this.f6028c), new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        dataOutputStream = new DataOutputStream(new CipherOutputStream(gVar, this.f6027b));
                    } catch (InvalidAlgorithmParameterException e4) {
                        e = e4;
                        throw new IllegalStateException(e);
                    } catch (InvalidKeyException e5) {
                        e = e5;
                        throw new IllegalStateException(e);
                    }
                }
                dataOutputStream.writeInt(hashMap.size());
                for (e eVar : hashMap.values()) {
                    k(eVar, dataOutputStream);
                    i4 += h(eVar, 2);
                }
                dataOutputStream.writeInt(i4);
                this.f6030e.b(dataOutputStream);
                n0.l((Closeable) null);
            } catch (Throwable th2) {
                th = th2;
                closeable = dataOutputStream;
                n0.l(closeable);
                throw th;
            }
        }

        @Override // androidx.media3.datasource.cache.f.c
        public boolean a() {
            return this.f6030e.c();
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void b(HashMap hashMap) {
            if (this.f6031f) {
                e(hashMap);
            }
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void c(long j2) {
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void d(e eVar, boolean z4) {
            this.f6031f = true;
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void delete() {
            this.f6030e.a();
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void e(HashMap hashMap) {
            l(hashMap);
            this.f6031f = false;
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void f(e eVar) {
            this.f6031f = true;
        }

        @Override // androidx.media3.datasource.cache.f.c
        public void g(HashMap hashMap, SparseArray sparseArray) {
            y0.a.g(!this.f6031f);
            if (j(hashMap, sparseArray)) {
                return;
            }
            hashMap.clear();
            sparseArray.clear();
            this.f6030e.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface c {
        boolean a();

        void b(HashMap hashMap);

        void c(long j2);

        void d(e eVar, boolean z4);

        void delete();

        void e(HashMap hashMap);

        void f(e eVar);

        void g(HashMap hashMap, SparseArray sparseArray);
    }

    public f(a1.a aVar, File file, byte[] bArr, boolean z4, boolean z5) {
        y0.a.g((aVar == null && file == null) ? false : true);
        this.a = new HashMap();
        this.f6018b = new SparseArray();
        this.f6019c = new SparseBooleanArray();
        this.f6020d = new SparseBooleanArray();
        a aVar2 = aVar != null ? new a(aVar) : null;
        b bVar = file != null ? new b(new File(file, "cached_content_index.exi"), bArr, z4) : null;
        if (aVar2 == null || (bVar != null && z5)) {
            this.f6021e = (c) n0.h(bVar);
            this.f6022f = aVar2;
        } else {
            this.f6021e = aVar2;
            this.f6022f = bVar;
        }
    }

    private e c(String str) {
        int j2 = j(this.f6018b);
        e eVar = new e(j2, str);
        this.a.put(str, eVar);
        this.f6018b.put(j2, str);
        this.f6020d.put(j2, true);
        this.f6021e.f(eVar);
        return eVar;
    }

    static int j(SparseArray sparseArray) {
        int size = sparseArray.size();
        int i4 = 0;
        int keyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (keyAt >= 0) {
            return keyAt;
        }
        while (i4 < size && i4 == sparseArray.keyAt(i4)) {
            i4++;
        }
        return i4;
    }

    public static boolean m(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static c1.h o(DataInputStream dataInputStream) {
        int readInt = dataInputStream.readInt();
        HashMap hashMap = new HashMap();
        for (int i4 = 0; i4 < readInt; i4++) {
            String readUTF = dataInputStream.readUTF();
            int readInt2 = dataInputStream.readInt();
            if (readInt2 < 0) {
                throw new IOException("Invalid value size: " + readInt2);
            }
            int min = Math.min(readInt2, 10485760);
            byte[] bArr = n0.f;
            int i5 = 0;
            while (i5 != readInt2) {
                int i6 = i5 + min;
                bArr = Arrays.copyOf(bArr, i6);
                dataInputStream.readFully(bArr, i5, min);
                min = Math.min(readInt2 - i6, 10485760);
                i5 = i6;
            }
            hashMap.put(readUTF, bArr);
        }
        return new c1.h(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(c1.h hVar, DataOutputStream dataOutputStream) {
        Set<Map.Entry> f4 = hVar.f();
        dataOutputStream.writeInt(f4.size());
        for (Map.Entry entry : f4) {
            dataOutputStream.writeUTF((String) entry.getKey());
            byte[] bArr = (byte[]) entry.getValue();
            dataOutputStream.writeInt(bArr.length);
            dataOutputStream.write(bArr);
        }
    }

    public void d(String str, c1.g gVar) {
        e k4 = k(str);
        if (k4.b(gVar)) {
            this.f6021e.f(k4);
        }
    }

    public int e(String str) {
        return k(str).a;
    }

    public e f(String str) {
        return (e) this.a.get(str);
    }

    public Collection g() {
        return Collections.unmodifiableCollection(this.a.values());
    }

    public c1.f h(String str) {
        e f4 = f(str);
        return f4 != null ? f4.c() : c1.h.f8758c;
    }

    public String i(int i4) {
        return (String) this.f6018b.get(i4);
    }

    public e k(String str) {
        e eVar = (e) this.a.get(str);
        return eVar == null ? c(str) : eVar;
    }

    public void l(long j2) {
        c cVar;
        this.f6021e.c(j2);
        c cVar2 = this.f6022f;
        if (cVar2 != null) {
            cVar2.c(j2);
        }
        if (this.f6021e.a() || (cVar = this.f6022f) == null || !cVar.a()) {
            this.f6021e.g(this.a, this.f6018b);
        } else {
            this.f6022f.g(this.a, this.f6018b);
            this.f6021e.e(this.a);
        }
        c cVar3 = this.f6022f;
        if (cVar3 != null) {
            cVar3.delete();
            this.f6022f = null;
        }
    }

    public void n(String str) {
        e eVar = (e) this.a.get(str);
        if (eVar != null && eVar.f() && eVar.h()) {
            this.a.remove(str);
            int i4 = eVar.a;
            boolean z4 = this.f6020d.get(i4);
            this.f6021e.d(eVar, z4);
            if (z4) {
                this.f6018b.remove(i4);
                this.f6020d.delete(i4);
            } else {
                this.f6018b.put(i4, null);
                this.f6019c.put(i4, true);
            }
        }
    }

    public void p() {
        UnmodifiableIterator it = ImmutableSet.copyOf(this.a.keySet()).iterator();
        while (it.hasNext()) {
            n((String) it.next());
        }
    }

    public void q() {
        this.f6021e.b(this.a);
        int size = this.f6019c.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.f6018b.remove(this.f6019c.keyAt(i4));
        }
        this.f6019c.clear();
        this.f6020d.clear();
    }
}
