package androidx.recyclerview.widget;

import android.view.View;

/* loaded from: classes.dex */
class v {
    final b a;

    /* renamed from: b, reason: collision with root package name */
    a f7958b = new a();

    /* loaded from: classes.dex */
    static class a {
        int a = 0;

        /* renamed from: b, reason: collision with root package name */
        int f7959b;

        /* renamed from: c, reason: collision with root package name */
        int f7960c;

        /* renamed from: d, reason: collision with root package name */
        int f7961d;

        /* renamed from: e, reason: collision with root package name */
        int f7962e;

        a() {
        }

        void a(int i4) {
            this.a = i4 | this.a;
        }

        boolean b() {
            int i4 = this.a;
            if ((i4 & 7) != 0 && (i4 & c(this.f7961d, this.f7959b)) == 0) {
                return false;
            }
            int i5 = this.a;
            if ((i5 & 112) != 0 && (i5 & (c(this.f7961d, this.f7960c) << 4)) == 0) {
                return false;
            }
            int i6 = this.a;
            if ((i6 & 1792) != 0 && (i6 & (c(this.f7962e, this.f7959b) << 8)) == 0) {
                return false;
            }
            int i7 = this.a;
            return (i7 & 28672) == 0 || (i7 & (c(this.f7962e, this.f7960c) << 12)) != 0;
        }

        int c(int i4, int i5) {
            if (i4 > i5) {
                return 1;
            }
            return i4 == i5 ? 2 : 4;
        }

        void d() {
            this.a = 0;
        }

        void e(int i4, int i5, int i6, int i7) {
            this.f7959b = i4;
            this.f7960c = i5;
            this.f7961d = i6;
            this.f7962e = i7;
        }
    }

    /* loaded from: classes.dex */
    interface b {
        View a(int i4);

        int b(View view);

        int c();

        int d();

        int e(View view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public v(b bVar) {
        this.a = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View a(int i4, int i5, int i6, int i7) {
        int c2 = this.a.c();
        int d3 = this.a.d();
        int i8 = i5 > i4 ? 1 : -1;
        View view = null;
        while (i4 != i5) {
            View a3 = this.a.a(i4);
            this.f7958b.e(c2, d3, this.a.b(a3), this.a.e(a3));
            if (i6 != 0) {
                this.f7958b.d();
                this.f7958b.a(i6);
                if (this.f7958b.b()) {
                    return a3;
                }
            }
            if (i7 != 0) {
                this.f7958b.d();
                this.f7958b.a(i7);
                if (this.f7958b.b()) {
                    view = a3;
                }
            }
            i4 += i8;
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(View view, int i4) {
        this.f7958b.e(this.a.c(), this.a.d(), this.a.b(view), this.a.e(view));
        if (i4 == 0) {
            return false;
        }
        this.f7958b.d();
        this.f7958b.a(i4);
        return this.f7958b.b();
    }
}
