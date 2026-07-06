package w;

import androidx.constraintlayout.motion.widget.n;
import s.k;
import s.m;

/* loaded from: classes.dex */
public class b extends n {
    private s.n a;

    /* renamed from: b, reason: collision with root package name */
    private k f14347b;

    /* renamed from: c, reason: collision with root package name */
    private m f14348c;

    public b() {
        s.n nVar = new s.n();
        this.a = nVar;
        this.f14348c = nVar;
    }

    @Override // androidx.constraintlayout.motion.widget.n
    public float a() {
        return this.f14348c.a();
    }

    public void b(float f4, float f5, float f6, float f7, float f8, float f9) {
        s.n nVar = this.a;
        this.f14348c = nVar;
        nVar.d(f4, f5, f6, f7, f8, f9);
    }

    public boolean c() {
        return this.f14348c.b();
    }

    public void d(float f4, float f5, float f6, float f7, float f8, float f9, float f10, int i4) {
        if (this.f14347b == null) {
            this.f14347b = new k();
        }
        k kVar = this.f14347b;
        this.f14348c = kVar;
        kVar.d(f4, f5, f6, f7, f8, f9, f10, i4);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f4) {
        return this.f14348c.getInterpolation(f4);
    }
}
