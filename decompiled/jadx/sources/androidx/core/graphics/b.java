package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f4574e = new b(0, 0, 0, 0);
    public final int a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4575b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4576c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4577d;

    /* loaded from: classes.dex */
    static class a {
        static Insets a(int i4, int i5, int i6, int i7) {
            return Insets.of(i4, i5, i6, i7);
        }
    }

    private b(int i4, int i5, int i6, int i7) {
        this.a = i4;
        this.f4575b = i5;
        this.f4576c = i6;
        this.f4577d = i7;
    }

    public static b a(b bVar, b bVar2) {
        return b(Math.max(bVar.a, bVar2.a), Math.max(bVar.f4575b, bVar2.f4575b), Math.max(bVar.f4576c, bVar2.f4576c), Math.max(bVar.f4577d, bVar2.f4577d));
    }

    public static b b(int i4, int i5, int i6, int i7) {
        return (i4 == 0 && i5 == 0 && i6 == 0 && i7 == 0) ? f4574e : new b(i4, i5, i6, i7);
    }

    public static b c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static b d(Insets insets) {
        int i4;
        int i5;
        int i6;
        int i7;
        i4 = insets.left;
        i5 = insets.top;
        i6 = insets.right;
        i7 = insets.bottom;
        return b(i4, i5, i6, i7);
    }

    public Insets e() {
        return a.a(this.a, this.f4575b, this.f4576c, this.f4577d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return this.f4577d == bVar.f4577d && this.a == bVar.a && this.f4576c == bVar.f4576c && this.f4575b == bVar.f4575b;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.f4575b) * 31) + this.f4576c) * 31) + this.f4577d;
    }

    public String toString() {
        return "Insets{left=" + this.a + ", top=" + this.f4575b + ", right=" + this.f4576c + ", bottom=" + this.f4577d + '}';
    }
}
