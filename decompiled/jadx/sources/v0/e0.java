package v0;

import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Booleans;
import java.util.Arrays;
import java.util.List;
import y0.n0;

/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: b, reason: collision with root package name */
    public static final e0 f13915b = new e0(ImmutableList.of());

    /* renamed from: c, reason: collision with root package name */
    private static final String f13916c = n0.t0(0);
    private final ImmutableList a;

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: f, reason: collision with root package name */
        private static final String f13917f = n0.t0(0);

        /* renamed from: g, reason: collision with root package name */
        private static final String f13918g = n0.t0(1);

        /* renamed from: h, reason: collision with root package name */
        private static final String f13919h = n0.t0(3);

        /* renamed from: i, reason: collision with root package name */
        private static final String f13920i = n0.t0(4);
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        private final c0 f13921b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f13922c;

        /* renamed from: d, reason: collision with root package name */
        private final int[] f13923d;

        /* renamed from: e, reason: collision with root package name */
        private final boolean[] f13924e;

        public a(c0 c0Var, boolean z4, int[] iArr, boolean[] zArr) {
            int i4 = c0Var.a;
            this.a = i4;
            boolean z5 = false;
            y0.a.a(i4 == iArr.length && i4 == zArr.length);
            this.f13921b = c0Var;
            if (z4 && i4 > 1) {
                z5 = true;
            }
            this.f13922c = z5;
            this.f13923d = (int[]) iArr.clone();
            this.f13924e = (boolean[]) zArr.clone();
        }

        public androidx.media3.common.a a(int i4) {
            return this.f13921b.a(i4);
        }

        public int b() {
            return this.f13921b.f13844c;
        }

        public boolean c() {
            return Booleans.contains(this.f13924e, true);
        }

        public boolean d(int i4) {
            return this.f13924e[i4];
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f13922c == aVar.f13922c && this.f13921b.equals(aVar.f13921b) && Arrays.equals(this.f13923d, aVar.f13923d) && Arrays.equals(this.f13924e, aVar.f13924e);
        }

        public int hashCode() {
            return (((((this.f13921b.hashCode() * 31) + (this.f13922c ? 1 : 0)) * 31) + Arrays.hashCode(this.f13923d)) * 31) + Arrays.hashCode(this.f13924e);
        }
    }

    public e0(List list) {
        this.a = ImmutableList.copyOf(list);
    }

    public ImmutableList a() {
        return this.a;
    }

    public boolean b(int i4) {
        for (int i5 = 0; i5 < this.a.size(); i5++) {
            a aVar = (a) this.a.get(i5);
            if (aVar.c() && aVar.b() == i4) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e0.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((e0) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
