package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f {
    final b a;

    /* renamed from: e, reason: collision with root package name */
    private View f7842e;

    /* renamed from: d, reason: collision with root package name */
    private int f7841d = 0;

    /* renamed from: b, reason: collision with root package name */
    final a f7839b = new a();

    /* renamed from: c, reason: collision with root package name */
    final List f7840c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        long a = 0;

        /* renamed from: b, reason: collision with root package name */
        a f7843b;

        a() {
        }

        private void c() {
            if (this.f7843b == null) {
                this.f7843b = new a();
            }
        }

        void a(int i4) {
            if (i4 < 64) {
                this.a &= ~(1 << i4);
                return;
            }
            a aVar = this.f7843b;
            if (aVar != null) {
                aVar.a(i4 - 64);
            }
        }

        int b(int i4) {
            a aVar = this.f7843b;
            return aVar == null ? i4 >= 64 ? Long.bitCount(this.a) : Long.bitCount(this.a & ((1 << i4) - 1)) : i4 < 64 ? Long.bitCount(this.a & ((1 << i4) - 1)) : aVar.b(i4 - 64) + Long.bitCount(this.a);
        }

        boolean d(int i4) {
            if (i4 < 64) {
                return (this.a & (1 << i4)) != 0;
            }
            c();
            return this.f7843b.d(i4 - 64);
        }

        void e(int i4, boolean z4) {
            if (i4 >= 64) {
                c();
                this.f7843b.e(i4 - 64, z4);
                return;
            }
            long j2 = this.a;
            boolean z5 = (Long.MIN_VALUE & j2) != 0;
            long j4 = (1 << i4) - 1;
            this.a = ((j2 & (~j4)) << 1) | (j2 & j4);
            if (z4) {
                h(i4);
            } else {
                a(i4);
            }
            if (z5 || this.f7843b != null) {
                c();
                this.f7843b.e(0, z5);
            }
        }

        boolean f(int i4) {
            if (i4 >= 64) {
                c();
                return this.f7843b.f(i4 - 64);
            }
            long j2 = 1 << i4;
            long j4 = this.a;
            boolean z4 = (j4 & j2) != 0;
            long j5 = j4 & (~j2);
            this.a = j5;
            long j6 = j2 - 1;
            this.a = (j5 & j6) | Long.rotateRight((~j6) & j5, 1);
            a aVar = this.f7843b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f7843b.f(0);
            }
            return z4;
        }

        void g() {
            this.a = 0L;
            a aVar = this.f7843b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i4) {
            if (i4 < 64) {
                this.a |= 1 << i4;
            } else {
                c();
                this.f7843b.h(i4 - 64);
            }
        }

        public String toString() {
            if (this.f7843b == null) {
                return Long.toBinaryString(this.a);
            }
            return this.f7843b.toString() + "xx" + Long.toBinaryString(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        View a(int i4);

        void b(View view);

        int c();

        RecyclerView.b0 d(View view);

        void e(int i4);

        void f(View view, int i4);

        void g();

        int h(View view);

        void i(View view);

        void j(int i4);

        void k(View view, int i4, ViewGroup.LayoutParams layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(b bVar) {
        this.a = bVar;
    }

    private int h(int i4) {
        if (i4 < 0) {
            return -1;
        }
        int c2 = this.a.c();
        int i5 = i4;
        while (i5 < c2) {
            int b2 = i4 - (i5 - this.f7839b.b(i5));
            if (b2 == 0) {
                while (this.f7839b.d(i5)) {
                    i5++;
                }
                return i5;
            }
            i5 += b2;
        }
        return -1;
    }

    private void l(View view) {
        this.f7840c.add(view);
        this.a.b(view);
    }

    private boolean t(View view) {
        if (!this.f7840c.remove(view)) {
            return false;
        }
        this.a.i(view);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(View view, int i4, boolean z4) {
        int c2 = i4 < 0 ? this.a.c() : h(i4);
        this.f7839b.e(c2, z4);
        if (z4) {
            l(view);
        }
        this.a.f(view, c2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(View view, boolean z4) {
        a(view, -1, z4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(View view, int i4, ViewGroup.LayoutParams layoutParams, boolean z4) {
        int c2 = i4 < 0 ? this.a.c() : h(i4);
        this.f7839b.e(c2, z4);
        if (z4) {
            l(view);
        }
        this.a.k(view, c2, layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(int i4) {
        int h4 = h(i4);
        this.f7839b.f(h4);
        this.a.e(h4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View e(int i4) {
        int size = this.f7840c.size();
        for (int i5 = 0; i5 < size; i5++) {
            View view = (View) this.f7840c.get(i5);
            RecyclerView.b0 d3 = this.a.d(view);
            if (d3.getLayoutPosition() == i4 && !d3.isInvalid() && !d3.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View f(int i4) {
        return this.a.a(h(i4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.a.c() - this.f7840c.size();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View i(int i4) {
        return this.a.a(i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k(View view) {
        int h4 = this.a.h(view);
        if (h4 >= 0) {
            this.f7839b.h(h4);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int m(View view) {
        int h4 = this.a.h(view);
        if (h4 == -1 || this.f7839b.d(h4)) {
            return -1;
        }
        return h4 - this.f7839b.b(h4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean n(View view) {
        return this.f7840c.contains(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void o() {
        this.f7839b.g();
        for (int size = this.f7840c.size() - 1; size >= 0; size--) {
            this.a.i((View) this.f7840c.get(size));
            this.f7840c.remove(size);
        }
        this.a.g();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(View view) {
        int i4 = this.f7841d;
        if (i4 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i4 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            this.f7841d = 1;
            this.f7842e = view;
            int h4 = this.a.h(view);
            if (h4 < 0) {
                this.f7841d = 0;
                this.f7842e = null;
                return;
            }
            if (this.f7839b.f(h4)) {
                t(view);
            }
            this.a.j(h4);
            this.f7841d = 0;
            this.f7842e = null;
        } catch (Throwable th) {
            this.f7841d = 0;
            this.f7842e = null;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(int i4) {
        int i5 = this.f7841d;
        if (i5 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i5 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            int h4 = h(i4);
            View a3 = this.a.a(h4);
            if (a3 == null) {
                this.f7841d = 0;
                this.f7842e = null;
                return;
            }
            this.f7841d = 1;
            this.f7842e = a3;
            if (this.f7839b.f(h4)) {
                t(a3);
            }
            this.a.j(h4);
            this.f7841d = 0;
            this.f7842e = null;
        } catch (Throwable th) {
            this.f7841d = 0;
            this.f7842e = null;
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r(View view) {
        int i4 = this.f7841d;
        if (i4 == 1) {
            if (this.f7842e == view) {
                return false;
            }
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeView(At) for a different view");
        }
        if (i4 == 2) {
            throw new IllegalStateException("Cannot call removeViewIfHidden within removeViewIfHidden");
        }
        try {
            this.f7841d = 2;
            int h4 = this.a.h(view);
            if (h4 == -1) {
                t(view);
                return true;
            }
            if (!this.f7839b.d(h4)) {
                return false;
            }
            this.f7839b.f(h4);
            t(view);
            this.a.j(h4);
            return true;
        } finally {
            this.f7841d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s(View view) {
        int h4 = this.a.h(view);
        if (h4 < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f7839b.d(h4)) {
            this.f7839b.a(h4);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f7839b.toString() + ", hidden list:" + this.f7840c.size();
    }
}
