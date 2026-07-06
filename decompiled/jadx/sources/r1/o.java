package r1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* loaded from: classes.dex */
public class o {

    /* renamed from: h, reason: collision with root package name */
    private static final Comparator f13340h = new m();

    /* renamed from: i, reason: collision with root package name */
    private static final Comparator f13341i = new n();
    private final int a;

    /* renamed from: e, reason: collision with root package name */
    private int f13345e;

    /* renamed from: f, reason: collision with root package name */
    private int f13346f;

    /* renamed from: g, reason: collision with root package name */
    private int f13347g;

    /* renamed from: c, reason: collision with root package name */
    private final b[] f13343c = new b[5];

    /* renamed from: b, reason: collision with root package name */
    private final ArrayList f13342b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private int f13344d = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b {
        public int a;

        /* renamed from: b, reason: collision with root package name */
        public int f13348b;

        /* renamed from: c, reason: collision with root package name */
        public float f13349c;

        private b() {
        }
    }

    public o(int i4) {
        this.a = i4;
    }

    private void d() {
        if (this.f13344d != 1) {
            Collections.sort(this.f13342b, f13340h);
            this.f13344d = 1;
        }
    }

    private void e() {
        if (this.f13344d != 0) {
            Collections.sort(this.f13342b, f13341i);
            this.f13344d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int g(b bVar, b bVar2) {
        return bVar.a - bVar2.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int h(b bVar, b bVar2) {
        return Float.compare(bVar.f13349c, bVar2.f13349c);
    }

    public void c(int i4, float f4) {
        b bVar;
        d();
        int i5 = this.f13347g;
        if (i5 > 0) {
            b[] bVarArr = this.f13343c;
            int i6 = i5 - 1;
            this.f13347g = i6;
            bVar = bVarArr[i6];
        } else {
            bVar = new b();
        }
        int i7 = this.f13345e;
        this.f13345e = i7 + 1;
        bVar.a = i7;
        bVar.f13348b = i4;
        bVar.f13349c = f4;
        this.f13342b.add(bVar);
        this.f13346f += i4;
        while (true) {
            int i8 = this.f13346f;
            int i9 = this.a;
            if (i8 <= i9) {
                return;
            }
            int i10 = i8 - i9;
            b bVar2 = (b) this.f13342b.get(0);
            int i11 = bVar2.f13348b;
            if (i11 <= i10) {
                this.f13346f -= i11;
                this.f13342b.remove(0);
                int i12 = this.f13347g;
                if (i12 < 5) {
                    b[] bVarArr2 = this.f13343c;
                    this.f13347g = i12 + 1;
                    bVarArr2[i12] = bVar2;
                }
            } else {
                bVar2.f13348b = i11 - i10;
                this.f13346f -= i10;
            }
        }
    }

    public float f(float f4) {
        e();
        float f5 = f4 * this.f13346f;
        int i4 = 0;
        for (int i5 = 0; i5 < this.f13342b.size(); i5++) {
            b bVar = (b) this.f13342b.get(i5);
            i4 += bVar.f13348b;
            if (i4 >= f5) {
                return bVar.f13349c;
            }
        }
        if (this.f13342b.isEmpty()) {
            return Float.NaN;
        }
        return ((b) this.f13342b.get(r5.size() - 1)).f13349c;
    }

    public void i() {
        this.f13342b.clear();
        this.f13344d = -1;
        this.f13345e = 0;
        this.f13346f = 0;
    }
}
