package androidx.media3.datasource.cache;

import java.io.File;
import java.io.IOException;

/* loaded from: classes.dex */
public interface Cache {

    /* loaded from: classes.dex */
    public static class CacheException extends IOException {
        public CacheException(String str) {
            super(str);
        }

        public CacheException(String str, Throwable th) {
            super(str, th);
        }

        public CacheException(Throwable th) {
            super(th);
        }
    }

    /* loaded from: classes.dex */
    public interface a {
        void a(Cache cache, c1.d dVar);

        void d(Cache cache, c1.d dVar);

        void f(Cache cache, c1.d dVar, c1.d dVar2);
    }

    File a(String str, long j2, long j4);

    void b(c1.d dVar);

    c1.f c(String str);

    void d(String str, c1.g gVar);

    c1.d e(String str, long j2, long j4);

    void f(c1.d dVar);

    c1.d g(String str, long j2, long j4);

    void h(File file, long j2);
}
