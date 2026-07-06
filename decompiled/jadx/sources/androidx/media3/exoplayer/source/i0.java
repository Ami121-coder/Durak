package androidx.media3.exoplayer.source;

import android.util.SparseArray;

/* loaded from: classes.dex */
final class i0 {

    /* renamed from: c, reason: collision with root package name */
    private final y0.h f7014c;

    /* renamed from: b, reason: collision with root package name */
    private final SparseArray f7013b = new SparseArray();
    private int a = -1;

    public i0(y0.h hVar) {
        this.f7014c = hVar;
    }

    public void a(int i4, Object obj) {
        if (this.a == -1) {
            y0.a.g(this.f7013b.size() == 0);
            this.a = 0;
        }
        if (this.f7013b.size() > 0) {
            SparseArray sparseArray = this.f7013b;
            int keyAt = sparseArray.keyAt(sparseArray.size() - 1);
            y0.a.a(i4 >= keyAt);
            if (keyAt == i4) {
                y0.h hVar = this.f7014c;
                SparseArray sparseArray2 = this.f7013b;
                hVar.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.f7013b.append(i4, obj);
    }

    public void b() {
        for (int i4 = 0; i4 < this.f7013b.size(); i4++) {
            this.f7014c.accept(this.f7013b.valueAt(i4));
        }
        this.a = -1;
        this.f7013b.clear();
    }

    public void c(int i4) {
        for (int size = this.f7013b.size() - 1; size >= 0 && i4 < this.f7013b.keyAt(size); size--) {
            this.f7014c.accept(this.f7013b.valueAt(size));
            this.f7013b.removeAt(size);
        }
        this.a = this.f7013b.size() > 0 ? Math.min(this.a, this.f7013b.size() - 1) : -1;
    }

    public void d(int i4) {
        int i5 = 0;
        while (i5 < this.f7013b.size() - 1) {
            int i6 = i5 + 1;
            if (i4 < this.f7013b.keyAt(i6)) {
                return;
            }
            this.f7014c.accept(this.f7013b.valueAt(i5));
            this.f7013b.removeAt(i5);
            int i7 = this.a;
            if (i7 > 0) {
                this.a = i7 - 1;
            }
            i5 = i6;
        }
    }

    public Object e(int i4) {
        if (this.a == -1) {
            this.a = 0;
        }
        while (true) {
            int i5 = this.a;
            if (i5 <= 0 || i4 >= this.f7013b.keyAt(i5)) {
                break;
            }
            this.a--;
        }
        while (this.a < this.f7013b.size() - 1 && i4 >= this.f7013b.keyAt(this.a + 1)) {
            this.a++;
        }
        return this.f7013b.valueAt(this.a);
    }

    public Object f() {
        return this.f7013b.valueAt(r0.size() - 1);
    }

    public boolean g() {
        return this.f7013b.size() == 0;
    }
}
