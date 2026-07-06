package y0;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: b, reason: collision with root package name */
    private static int f14606b = 0;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f14607c = true;
    private static final Object a = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static a f14608d = a.a;

    /* loaded from: classes.dex */
    public interface a {
        public static final a a = new C0147a();

        /* renamed from: y0.n$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0147a implements a {
            C0147a() {
            }

            @Override // y0.n.a
            public void a(String str, String str2, Throwable th) {
                Log.d(str, n.a(str2, th));
            }

            @Override // y0.n.a
            public void b(String str, String str2, Throwable th) {
                Log.w(str, n.a(str2, th));
            }

            @Override // y0.n.a
            public void c(String str, String str2, Throwable th) {
                Log.e(str, n.a(str2, th));
            }

            @Override // y0.n.a
            public void d(String str, String str2, Throwable th) {
                Log.i(str, n.a(str2, th));
            }
        }

        void a(String str, String str2, Throwable th);

        void b(String str, String str2, Throwable th);

        void c(String str, String str2, Throwable th);

        void d(String str, String str2, Throwable th);
    }

    public static String a(String str, Throwable th) {
        String e4 = e(th);
        if (TextUtils.isEmpty(e4)) {
            return str;
        }
        return str + "\n  " + e4.replace("\n", "\n  ") + '\n';
    }

    public static void b(String str, String str2) {
        synchronized (a) {
            try {
                if (f14606b == 0) {
                    f14608d.a(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void c(String str, String str2) {
        synchronized (a) {
            try {
                if (f14606b <= 3) {
                    f14608d.c(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void d(String str, String str2, Throwable th) {
        synchronized (a) {
            try {
                if (f14606b <= 3) {
                    f14608d.c(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static String e(Throwable th) {
        if (th == null) {
            return null;
        }
        synchronized (a) {
            try {
                if (g(th)) {
                    return "UnknownHostException (no network)";
                }
                if (f14607c) {
                    return Log.getStackTraceString(th).trim().replace("\t", "    ");
                }
                return th.getMessage();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static void f(String str, String str2) {
        synchronized (a) {
            try {
                if (f14606b <= 1) {
                    f14608d.d(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static boolean g(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    public static void h(String str, String str2) {
        synchronized (a) {
            try {
                if (f14606b <= 2) {
                    f14608d.b(str, str2, null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void i(String str, String str2, Throwable th) {
        synchronized (a) {
            try {
                if (f14606b <= 2) {
                    f14608d.b(str, str2, th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
