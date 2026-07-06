package r2;

import android.util.SparseArray;

/* loaded from: classes.dex */
final class a$f {
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13365b;

    /* renamed from: c, reason: collision with root package name */
    public final int f13366c;

    /* renamed from: d, reason: collision with root package name */
    public final int f13367d;

    /* renamed from: e, reason: collision with root package name */
    public final int f13368e;

    /* renamed from: f, reason: collision with root package name */
    public final int f13369f;

    /* renamed from: g, reason: collision with root package name */
    public final int f13370g;

    /* renamed from: h, reason: collision with root package name */
    public final int f13371h;

    /* renamed from: i, reason: collision with root package name */
    public final int f13372i;

    /* renamed from: j, reason: collision with root package name */
    public final int f13373j;

    /* renamed from: k, reason: collision with root package name */
    public final SparseArray f13374k;

    public a$f(int i4, boolean z4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, SparseArray sparseArray) {
        this.a = i4;
        this.f13365b = z4;
        this.f13366c = i5;
        this.f13367d = i6;
        this.f13368e = i7;
        this.f13369f = i8;
        this.f13370g = i9;
        this.f13371h = i10;
        this.f13372i = i11;
        this.f13373j = i12;
        this.f13374k = sparseArray;
    }

    public void a(a$f a_f) {
        SparseArray sparseArray = a_f.f13374k;
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            this.f13374k.put(sparseArray.keyAt(i4), (a$g) sparseArray.valueAt(i4));
        }
    }
}
