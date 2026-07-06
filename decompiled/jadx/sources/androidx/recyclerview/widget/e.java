package androidx.recyclerview.widget;

/* loaded from: classes.dex */
public class e implements n {
    final n a;

    /* renamed from: b, reason: collision with root package name */
    int f7835b = 0;

    /* renamed from: c, reason: collision with root package name */
    int f7836c = -1;

    /* renamed from: d, reason: collision with root package name */
    int f7837d = -1;

    /* renamed from: e, reason: collision with root package name */
    Object f7838e = null;

    public e(n nVar) {
        this.a = nVar;
    }

    public void a() {
        int i4 = this.f7835b;
        if (i4 == 0) {
            return;
        }
        if (i4 == 1) {
            this.a.onInserted(this.f7836c, this.f7837d);
        } else if (i4 == 2) {
            this.a.onRemoved(this.f7836c, this.f7837d);
        } else if (i4 == 3) {
            this.a.onChanged(this.f7836c, this.f7837d, this.f7838e);
        }
        this.f7838e = null;
        this.f7835b = 0;
    }

    @Override // androidx.recyclerview.widget.n
    public void onChanged(int i4, int i5, Object obj) {
        int i6;
        if (this.f7835b == 3) {
            int i7 = this.f7836c;
            int i8 = this.f7837d;
            if (i4 <= i7 + i8 && (i6 = i4 + i5) >= i7 && this.f7838e == obj) {
                this.f7836c = Math.min(i4, i7);
                this.f7837d = Math.max(i8 + i7, i6) - this.f7836c;
                return;
            }
        }
        a();
        this.f7836c = i4;
        this.f7837d = i5;
        this.f7838e = obj;
        this.f7835b = 3;
    }

    @Override // androidx.recyclerview.widget.n
    public void onInserted(int i4, int i5) {
        int i6;
        if (this.f7835b == 1 && i4 >= (i6 = this.f7836c)) {
            int i7 = this.f7837d;
            if (i4 <= i6 + i7) {
                this.f7837d = i7 + i5;
                this.f7836c = Math.min(i4, i6);
                return;
            }
        }
        a();
        this.f7836c = i4;
        this.f7837d = i5;
        this.f7835b = 1;
    }

    @Override // androidx.recyclerview.widget.n
    public void onMoved(int i4, int i5) {
        a();
        this.a.onMoved(i4, i5);
    }

    @Override // androidx.recyclerview.widget.n
    public void onRemoved(int i4, int i5) {
        int i6;
        if (this.f7835b == 2 && (i6 = this.f7836c) >= i4 && i6 <= i4 + i5) {
            this.f7837d += i5;
            this.f7836c = i4;
        } else {
            a();
            this.f7836c = i4;
            this.f7837d = i5;
            this.f7835b = 2;
        }
    }
}
