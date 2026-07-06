package androidx.appcompat.widget;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
class i0 {
    private int a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f2904b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f2905c = RecyclerView.UNDEFINED_DURATION;

    /* renamed from: d, reason: collision with root package name */
    private int f2906d = RecyclerView.UNDEFINED_DURATION;

    /* renamed from: e, reason: collision with root package name */
    private int f2907e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f2908f = 0;

    /* renamed from: g, reason: collision with root package name */
    private boolean f2909g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f2910h = false;

    public int a() {
        return this.f2909g ? this.a : this.f2904b;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.f2904b;
    }

    public int d() {
        return this.f2909g ? this.f2904b : this.a;
    }

    public void e(int i4, int i5) {
        this.f2910h = false;
        if (i4 != Integer.MIN_VALUE) {
            this.f2907e = i4;
            this.a = i4;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f2908f = i5;
            this.f2904b = i5;
        }
    }

    public void f(boolean z4) {
        if (z4 == this.f2909g) {
            return;
        }
        this.f2909g = z4;
        if (!this.f2910h) {
            this.a = this.f2907e;
            this.f2904b = this.f2908f;
            return;
        }
        if (z4) {
            int i4 = this.f2906d;
            if (i4 == Integer.MIN_VALUE) {
                i4 = this.f2907e;
            }
            this.a = i4;
            int i5 = this.f2905c;
            if (i5 == Integer.MIN_VALUE) {
                i5 = this.f2908f;
            }
            this.f2904b = i5;
            return;
        }
        int i6 = this.f2905c;
        if (i6 == Integer.MIN_VALUE) {
            i6 = this.f2907e;
        }
        this.a = i6;
        int i7 = this.f2906d;
        if (i7 == Integer.MIN_VALUE) {
            i7 = this.f2908f;
        }
        this.f2904b = i7;
    }

    public void g(int i4, int i5) {
        this.f2905c = i4;
        this.f2906d = i5;
        this.f2910h = true;
        if (this.f2909g) {
            if (i5 != Integer.MIN_VALUE) {
                this.a = i5;
            }
            if (i4 != Integer.MIN_VALUE) {
                this.f2904b = i4;
                return;
            }
            return;
        }
        if (i4 != Integer.MIN_VALUE) {
            this.a = i4;
        }
        if (i5 != Integer.MIN_VALUE) {
            this.f2904b = i5;
        }
    }
}
