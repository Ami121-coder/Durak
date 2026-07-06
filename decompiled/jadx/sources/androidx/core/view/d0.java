package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* loaded from: classes.dex */
public class d0 {
    private ViewParent a;

    /* renamed from: b, reason: collision with root package name */
    private ViewParent f4645b;

    /* renamed from: c, reason: collision with root package name */
    private final View f4646c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f4647d;

    /* renamed from: e, reason: collision with root package name */
    private int[] f4648e;

    public d0(View view) {
        this.f4646c = view;
    }

    private boolean h(int i4, int i5, int i6, int i7, int[] iArr, int i8, int[] iArr2) {
        ViewParent i9;
        int i10;
        int i11;
        int[] iArr3;
        if (!m() || (i9 = i(i8)) == null) {
            return false;
        }
        if (i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f4646c.getLocationInWindow(iArr);
            i10 = iArr[0];
            i11 = iArr[1];
        } else {
            i10 = 0;
            i11 = 0;
        }
        if (iArr2 == null) {
            int[] j2 = j();
            j2[0] = 0;
            j2[1] = 0;
            iArr3 = j2;
        } else {
            iArr3 = iArr2;
        }
        d1.d(i9, this.f4646c, i4, i5, i6, i7, i8, iArr3);
        if (iArr != null) {
            this.f4646c.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i10;
            iArr[1] = iArr[1] - i11;
        }
        return true;
    }

    private ViewParent i(int i4) {
        if (i4 == 0) {
            return this.a;
        }
        if (i4 != 1) {
            return null;
        }
        return this.f4645b;
    }

    private int[] j() {
        if (this.f4648e == null) {
            this.f4648e = new int[2];
        }
        return this.f4648e;
    }

    private void o(int i4, ViewParent viewParent) {
        if (i4 == 0) {
            this.a = viewParent;
        } else {
            if (i4 != 1) {
                return;
            }
            this.f4645b = viewParent;
        }
    }

    public boolean a(float f4, float f5, boolean z4) {
        ViewParent i4;
        if (!m() || (i4 = i(0)) == null) {
            return false;
        }
        return d1.a(i4, this.f4646c, f4, f5, z4);
    }

    public boolean b(float f4, float f5) {
        ViewParent i4;
        if (!m() || (i4 = i(0)) == null) {
            return false;
        }
        return d1.b(i4, this.f4646c, f4, f5);
    }

    public boolean c(int i4, int i5, int[] iArr, int[] iArr2) {
        return d(i4, i5, iArr, iArr2, 0);
    }

    public boolean d(int i4, int i5, int[] iArr, int[] iArr2, int i6) {
        ViewParent i7;
        int i8;
        int i9;
        if (!m() || (i7 = i(i6)) == null) {
            return false;
        }
        if (i4 == 0 && i5 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        if (iArr2 != null) {
            this.f4646c.getLocationInWindow(iArr2);
            i8 = iArr2[0];
            i9 = iArr2[1];
        } else {
            i8 = 0;
            i9 = 0;
        }
        if (iArr == null) {
            iArr = j();
        }
        iArr[0] = 0;
        iArr[1] = 0;
        d1.c(i7, this.f4646c, i4, i5, iArr, i6);
        if (iArr2 != null) {
            this.f4646c.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i8;
            iArr2[1] = iArr2[1] - i9;
        }
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public void e(int i4, int i5, int i6, int i7, int[] iArr, int i8, int[] iArr2) {
        h(i4, i5, i6, i7, iArr, i8, iArr2);
    }

    public boolean f(int i4, int i5, int i6, int i7, int[] iArr) {
        return h(i4, i5, i6, i7, iArr, 0, null);
    }

    public boolean g(int i4, int i5, int i6, int i7, int[] iArr, int i8) {
        return h(i4, i5, i6, i7, iArr, i8, null);
    }

    public boolean k() {
        return l(0);
    }

    public boolean l(int i4) {
        return i(i4) != null;
    }

    public boolean m() {
        return this.f4647d;
    }

    public void n(boolean z4) {
        if (this.f4647d) {
            x0.F0(this.f4646c);
        }
        this.f4647d = z4;
    }

    public boolean p(int i4) {
        return q(i4, 0);
    }

    public boolean q(int i4, int i5) {
        if (l(i5)) {
            return true;
        }
        if (!m()) {
            return false;
        }
        View view = this.f4646c;
        for (ViewParent parent = this.f4646c.getParent(); parent != null; parent = parent.getParent()) {
            if (d1.f(parent, view, this.f4646c, i4, i5)) {
                o(i5, parent);
                d1.e(parent, view, this.f4646c, i4, i5);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    public void r() {
        s(0);
    }

    public void s(int i4) {
        ViewParent i5 = i(i4);
        if (i5 != null) {
            d1.g(i5, this.f4646c, i4);
            o(i4, null);
        }
    }
}
