package m2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import y0.b0;

/* loaded from: classes.dex */
abstract class a {
    public final int a;

    /* renamed from: m2.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0115a extends a {

        /* renamed from: b, reason: collision with root package name */
        public final long f12690b;

        /* renamed from: c, reason: collision with root package name */
        public final List f12691c;

        /* renamed from: d, reason: collision with root package name */
        public final List f12692d;

        public C0115a(int i4, long j2) {
            super(i4);
            this.f12690b = j2;
            this.f12691c = new ArrayList();
            this.f12692d = new ArrayList();
        }

        public void d(C0115a c0115a) {
            this.f12692d.add(c0115a);
        }

        public void e(b bVar) {
            this.f12691c.add(bVar);
        }

        public C0115a f(int i4) {
            int size = this.f12692d.size();
            for (int i5 = 0; i5 < size; i5++) {
                C0115a c0115a = (C0115a) this.f12692d.get(i5);
                if (c0115a.a == i4) {
                    return c0115a;
                }
            }
            return null;
        }

        public b g(int i4) {
            int size = this.f12691c.size();
            for (int i5 = 0; i5 < size; i5++) {
                b bVar = (b) this.f12691c.get(i5);
                if (bVar.a == i4) {
                    return bVar;
                }
            }
            return null;
        }

        @Override // m2.a
        public String toString() {
            return a.a(this.a) + " leaves: " + Arrays.toString(this.f12691c.toArray()) + " containers: " + Arrays.toString(this.f12692d.toArray());
        }
    }

    /* loaded from: classes.dex */
    static final class b extends a {

        /* renamed from: b, reason: collision with root package name */
        public final b0 f12693b;

        public b(int i4, b0 b0Var) {
            super(i4);
            this.f12693b = b0Var;
        }
    }

    public a(int i4) {
        this.a = i4;
    }

    public static String a(int i4) {
        return "" + ((char) ((i4 >> 24) & 255)) + ((char) ((i4 >> 16) & 255)) + ((char) ((i4 >> 8) & 255)) + ((char) (i4 & 255));
    }

    public static int b(int i4) {
        return i4 & 16777215;
    }

    public static int c(int i4) {
        return (i4 >> 24) & 255;
    }

    public String toString() {
        return a(this.a);
    }
}
