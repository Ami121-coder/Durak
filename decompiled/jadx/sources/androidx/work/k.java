package androidx.work;

import android.util.Log;

/* loaded from: classes.dex */
public abstract class k {
    private static k a = null;

    /* renamed from: b, reason: collision with root package name */
    private static final int f8663b = 20;

    /* loaded from: classes.dex */
    public static class a extends k {

        /* renamed from: c, reason: collision with root package name */
        private int f8664c;

        public a(int i4) {
            super(i4);
            this.f8664c = i4;
        }

        @Override // androidx.work.k
        public void a(String str, String str2, Throwable... thArr) {
            if (this.f8664c <= 3) {
                if (thArr == null || thArr.length < 1) {
                    Log.d(str, str2);
                } else {
                    Log.d(str, str2, thArr[0]);
                }
            }
        }

        @Override // androidx.work.k
        public void b(String str, String str2, Throwable... thArr) {
            if (this.f8664c <= 6) {
                if (thArr == null || thArr.length < 1) {
                    Log.e(str, str2);
                } else {
                    Log.e(str, str2, thArr[0]);
                }
            }
        }

        @Override // androidx.work.k
        public void d(String str, String str2, Throwable... thArr) {
            if (this.f8664c <= 4) {
                if (thArr == null || thArr.length < 1) {
                    Log.i(str, str2);
                } else {
                    Log.i(str, str2, thArr[0]);
                }
            }
        }

        @Override // androidx.work.k
        public void g(String str, String str2, Throwable... thArr) {
            if (this.f8664c <= 2) {
                if (thArr == null || thArr.length < 1) {
                    Log.v(str, str2);
                } else {
                    Log.v(str, str2, thArr[0]);
                }
            }
        }

        @Override // androidx.work.k
        public void h(String str, String str2, Throwable... thArr) {
            if (this.f8664c <= 5) {
                if (thArr == null || thArr.length < 1) {
                    Log.w(str, str2);
                } else {
                    Log.w(str, str2, thArr[0]);
                }
            }
        }
    }

    public k(int i4) {
    }

    public static synchronized k c() {
        k kVar;
        synchronized (k.class) {
            try {
                if (a == null) {
                    a = new a(3);
                }
                kVar = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return kVar;
    }

    public static synchronized void e(k kVar) {
        synchronized (k.class) {
            a = kVar;
        }
    }

    public static String f(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        int i4 = f8663b;
        if (length >= i4) {
            sb.append(str.substring(0, i4));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public abstract void a(String str, String str2, Throwable... thArr);

    public abstract void b(String str, String str2, Throwable... thArr);

    public abstract void d(String str, String str2, Throwable... thArr);

    public abstract void g(String str, String str2, Throwable... thArr);

    public abstract void h(String str, String str2, Throwable... thArr);
}
