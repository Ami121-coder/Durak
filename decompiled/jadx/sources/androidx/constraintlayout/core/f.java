package androidx.constraintlayout.core;

/* loaded from: classes.dex */
class f implements e {
    private final Object[] a;

    /* renamed from: b, reason: collision with root package name */
    private int f3257b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(int i4) {
        if (i4 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.a = new Object[i4];
    }

    @Override // androidx.constraintlayout.core.e
    public boolean a(Object obj) {
        int i4 = this.f3257b;
        Object[] objArr = this.a;
        if (i4 >= objArr.length) {
            return false;
        }
        objArr[i4] = obj;
        this.f3257b = i4 + 1;
        return true;
    }

    @Override // androidx.constraintlayout.core.e
    public Object b() {
        int i4 = this.f3257b;
        if (i4 <= 0) {
            return null;
        }
        int i5 = i4 - 1;
        Object[] objArr = this.a;
        Object obj = objArr[i5];
        objArr[i5] = null;
        this.f3257b = i4 - 1;
        return obj;
    }

    @Override // androidx.constraintlayout.core.e
    public void c(Object[] objArr, int i4) {
        if (i4 > objArr.length) {
            i4 = objArr.length;
        }
        for (int i5 = 0; i5 < i4; i5++) {
            Object obj = objArr[i5];
            int i6 = this.f3257b;
            Object[] objArr2 = this.a;
            if (i6 < objArr2.length) {
                objArr2[i6] = obj;
                this.f3257b = i6 + 1;
            }
        }
    }
}
