package androidx.media3.datasource.cache;

import androidx.media3.datasource.cache.Cache;
import b1.d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import y0.n;
import y0.n0;

/* loaded from: classes.dex */
public final class CacheDataSink implements b1.d {
    private final Cache a;

    /* renamed from: b, reason: collision with root package name */
    private final long f5973b;

    /* renamed from: c, reason: collision with root package name */
    private final int f5974c;

    /* renamed from: d, reason: collision with root package name */
    private b1.h f5975d;

    /* renamed from: e, reason: collision with root package name */
    private long f5976e;

    /* renamed from: f, reason: collision with root package name */
    private File f5977f;

    /* renamed from: g, reason: collision with root package name */
    private OutputStream f5978g;

    /* renamed from: h, reason: collision with root package name */
    private long f5979h;

    /* renamed from: i, reason: collision with root package name */
    private long f5980i;

    /* renamed from: j, reason: collision with root package name */
    private g f5981j;

    /* loaded from: classes.dex */
    public static final class CacheDataSinkException extends Cache.CacheException {
        public CacheDataSinkException(IOException iOException) {
            super(iOException);
        }
    }

    /* loaded from: classes.dex */
    public static final class a implements d.a {
        private Cache a;

        /* renamed from: b, reason: collision with root package name */
        private long f5982b = 5242880;

        /* renamed from: c, reason: collision with root package name */
        private int f5983c = 20480;

        @Override // b1.d.a
        public b1.d a() {
            return new CacheDataSink((Cache) y0.a.e(this.a), this.f5982b, this.f5983c);
        }

        public a b(Cache cache) {
            this.a = cache;
            return this;
        }
    }

    public CacheDataSink(Cache cache, long j2, int i4) {
        y0.a.h(j2 > 0 || j2 == -1, "fragmentSize must be positive or C.LENGTH_UNSET.");
        if (j2 != -1 && j2 < 2097152) {
            n.h("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
        }
        this.a = (Cache) y0.a.e(cache);
        this.f5973b = j2 == -1 ? Long.MAX_VALUE : j2;
        this.f5974c = i4;
    }

    private void a() {
        OutputStream outputStream = this.f5978g;
        if (outputStream == null) {
            return;
        }
        try {
            outputStream.flush();
            n0.l(this.f5978g);
            this.f5978g = null;
            File file = (File) n0.h(this.f5977f);
            this.f5977f = null;
            this.a.h(file, this.f5979h);
        } catch (Throwable th) {
            n0.l(this.f5978g);
            this.f5978g = null;
            File file2 = (File) n0.h(this.f5977f);
            this.f5977f = null;
            file2.delete();
            throw th;
        }
    }

    private void b(b1.h hVar) {
        long j2 = hVar.f8691h;
        this.f5977f = this.a.a((String) n0.h(hVar.f8692i), hVar.f8690g + this.f5980i, j2 != -1 ? Math.min(j2 - this.f5980i, this.f5976e) : -1L);
        FileOutputStream fileOutputStream = new FileOutputStream(this.f5977f);
        if (this.f5974c > 0) {
            g gVar = this.f5981j;
            if (gVar == null) {
                this.f5981j = new g(fileOutputStream, this.f5974c);
            } else {
                gVar.a(fileOutputStream);
            }
            this.f5978g = this.f5981j;
        } else {
            this.f5978g = fileOutputStream;
        }
        this.f5979h = 0L;
    }

    @Override // b1.d
    public void close() {
        if (this.f5975d == null) {
            return;
        }
        try {
            a();
        } catch (IOException e4) {
            throw new CacheDataSinkException(e4);
        }
    }

    @Override // b1.d
    public void open(b1.h hVar) {
        y0.a.e(hVar.f8692i);
        if (hVar.f8691h == -1 && hVar.d(2)) {
            this.f5975d = null;
            return;
        }
        this.f5975d = hVar;
        this.f5976e = hVar.d(4) ? this.f5973b : Long.MAX_VALUE;
        this.f5980i = 0L;
        try {
            b(hVar);
        } catch (IOException e4) {
            throw new CacheDataSinkException(e4);
        }
    }

    @Override // b1.d
    public void write(byte[] bArr, int i4, int i5) {
        b1.h hVar = this.f5975d;
        if (hVar == null) {
            return;
        }
        int i6 = 0;
        while (i6 < i5) {
            try {
                if (this.f5979h == this.f5976e) {
                    a();
                    b(hVar);
                }
                int min = (int) Math.min(i5 - i6, this.f5976e - this.f5979h);
                ((OutputStream) n0.h(this.f5978g)).write(bArr, i4 + i6, min);
                i6 += min;
                long j2 = min;
                this.f5979h += j2;
                this.f5980i += j2;
            } catch (IOException e4) {
                throw new CacheDataSinkException(e4);
            }
        }
    }
}
