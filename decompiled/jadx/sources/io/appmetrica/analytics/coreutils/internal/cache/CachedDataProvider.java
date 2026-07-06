package io.appmetrica.analytics.coreutils.internal.cache;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public interface CachedDataProvider {

    /* loaded from: classes4.dex */
    public static class CachedData<T> {
        private final String a;

        /* renamed from: b, reason: collision with root package name */
        private volatile long f9760b;

        /* renamed from: c, reason: collision with root package name */
        private volatile long f9761c;

        /* renamed from: d, reason: collision with root package name */
        private long f9762d = 0;

        /* renamed from: e, reason: collision with root package name */
        private Object f9763e = null;

        public CachedData(long j2, long j4, String str) {
            this.a = String.format(Application.s("\uf5c6"), str);
            this.f9760b = j2;
            this.f9761c = j4;
        }

        public T getData() {
            return (T) this.f9763e;
        }

        public long getExpiryTime() {
            return this.f9761c;
        }

        public long getRefreshTime() {
            return this.f9760b;
        }

        public final boolean isEmpty() {
            return this.f9763e == null;
        }

        public void setData(T t4) {
            this.f9763e = t4;
            this.f9762d = System.currentTimeMillis();
        }

        public void setExpirationPolicy(long j2, long j4) {
            this.f9760b = j2;
            this.f9761c = j4;
        }

        public final boolean shouldClearData() {
            if (this.f9762d == 0) {
                return false;
            }
            long currentTimeMillis = System.currentTimeMillis() - this.f9762d;
            return currentTimeMillis > this.f9761c || currentTimeMillis < 0;
        }

        public final boolean shouldUpdateData() {
            long currentTimeMillis = System.currentTimeMillis() - this.f9762d;
            return currentTimeMillis > this.f9760b || currentTimeMillis < 0;
        }

        public String toString() {
            return Application.s("\uf5c7") + this.a + Application.s("\uf5c8") + this.f9760b + Application.s("\uf5c9") + this.f9761c + Application.s("\uf5ca") + this.f9762d + Application.s("\uf5cb") + this.f9763e + '}';
        }
    }
}
