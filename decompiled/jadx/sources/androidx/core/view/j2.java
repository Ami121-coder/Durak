package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.GL31;

/* loaded from: classes.dex */
public final class j2 {
    private final e a;

    /* loaded from: classes.dex */
    private static class a extends e {
        protected final Window a;

        /* renamed from: b, reason: collision with root package name */
        private final m0 f4653b;

        a(Window window, m0 m0Var) {
            this.a = window;
            this.f4653b = m0Var;
        }

        private void c(int i4) {
            if (i4 == 1) {
                d(4);
            } else if (i4 == 2) {
                d(2);
            } else {
                if (i4 != 8) {
                    return;
                }
                this.f4653b.a();
            }
        }

        @Override // androidx.core.view.j2.e
        void a(int i4) {
            for (int i5 = 1; i5 <= 256; i5 <<= 1) {
                if ((i4 & i5) != 0) {
                    c(i5);
                }
            }
        }

        @Override // androidx.core.view.j2.e
        void b(int i4) {
            if (i4 == 0) {
                e(GL30.GL_COLOR);
                return;
            }
            if (i4 == 1) {
                e(4096);
                d(GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT);
            } else {
                if (i4 != 2) {
                    return;
                }
                e(GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT);
                d(4096);
            }
        }

        protected void d(int i4) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility(i4 | decorView.getSystemUiVisibility());
        }

        protected void e(int i4) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility((~i4) & decorView.getSystemUiVisibility());
        }
    }

    /* loaded from: classes.dex */
    private static class b extends a {
        b(Window window, m0 m0Var) {
            super(window, m0Var);
        }
    }

    /* loaded from: classes.dex */
    private static class c extends b {
        c(Window window, m0 m0Var) {
            super(window, m0Var);
        }
    }

    /* loaded from: classes.dex */
    private static class d extends e {
        final j2 a;

        /* renamed from: b, reason: collision with root package name */
        final WindowInsetsController f4654b;

        /* renamed from: c, reason: collision with root package name */
        final m0 f4655c;

        /* renamed from: d, reason: collision with root package name */
        private final androidx.collection.h f4656d;

        /* renamed from: e, reason: collision with root package name */
        protected Window f4657e;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        d(android.view.Window r2, androidx.core.view.j2 r3, androidx.core.view.m0 r4) {
            /*
                r1 = this;
                android.view.WindowInsetsController r0 = androidx.core.view.k2.a(r2)
                r1.<init>(r0, r3, r4)
                r1.f4657e = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.j2.d.<init>(android.view.Window, androidx.core.view.j2, androidx.core.view.m0):void");
        }

        d(WindowInsetsController windowInsetsController, j2 j2Var, m0 m0Var) {
            this.f4656d = new androidx.collection.h();
            this.f4654b = windowInsetsController;
            this.a = j2Var;
            this.f4655c = m0Var;
        }

        @Override // androidx.core.view.j2.e
        void a(int i4) {
            if ((i4 & 8) != 0) {
                this.f4655c.a();
            }
            this.f4654b.hide(i4 & (-9));
        }

        @Override // androidx.core.view.j2.e
        void b(int i4) {
            this.f4654b.setSystemBarsBehavior(i4);
        }
    }

    /* loaded from: classes.dex */
    private static class e {
        e() {
        }

        abstract void a(int i4);

        abstract void b(int i4);
    }

    public j2(Window window, View view) {
        m0 m0Var = new m0(view);
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            this.a = new d(window, this, m0Var);
        } else if (i4 >= 26) {
            this.a = new c(window, m0Var);
        } else {
            this.a = new b(window, m0Var);
        }
    }

    public void a(int i4) {
        this.a.a(i4);
    }

    public void b(int i4) {
        this.a.b(i4);
    }
}
