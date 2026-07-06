package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;

/* loaded from: classes.dex */
public class p {

    /* renamed from: d, reason: collision with root package name */
    private static final ThreadLocal f5233d = new ThreadLocal();
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final n f5234b;

    /* renamed from: c, reason: collision with root package name */
    private volatile int f5235c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p(n nVar, int i4) {
        this.f5234b = nVar;
        this.a = i4;
    }

    private n0.a g() {
        ThreadLocal threadLocal = f5233d;
        n0.a aVar = (n0.a) threadLocal.get();
        if (aVar == null) {
            aVar = new n0.a();
            threadLocal.set(aVar);
        }
        this.f5234b.d().j(aVar, this.a);
        return aVar;
    }

    public void a(Canvas canvas, float f4, float f5, Paint paint) {
        Typeface g4 = this.f5234b.g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(g4);
        canvas.drawText(this.f5234b.c(), this.a * 2, 2, f4, f5, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i4) {
        return g().h(i4);
    }

    public int c() {
        return g().i();
    }

    public int d() {
        return this.f5235c & 3;
    }

    public int e() {
        return g().k();
    }

    public int f() {
        return g().l();
    }

    public short h() {
        return g().m();
    }

    public int i() {
        return g().n();
    }

    public boolean j() {
        return g().j();
    }

    public boolean k() {
        return (this.f5235c & 4) > 0;
    }

    public void l(boolean z4) {
        int d3 = d();
        if (z4) {
            this.f5235c = d3 | 4;
        } else {
            this.f5235c = d3;
        }
    }

    public void m(boolean z4) {
        int i4 = this.f5235c & 4;
        this.f5235c = z4 ? i4 | 2 : i4 | 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(f()));
        sb.append(", codepoints:");
        int c2 = c();
        for (int i4 = 0; i4 < c2; i4++) {
            sb.append(Integer.toHexString(b(i4)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
