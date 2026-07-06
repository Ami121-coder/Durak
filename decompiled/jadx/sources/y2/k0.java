package y2;

import android.util.SparseArray;
import androidx.recyclerview.widget.RecyclerView;
import com.badlogic.gdx.graphics.GL31;
import java.util.Collections;
import java.util.List;
import y0.b0;

/* loaded from: classes.dex */
public interface k0 {

    /* loaded from: classes.dex */
    public static final class a {
        public final String a;

        /* renamed from: b, reason: collision with root package name */
        public final int f14717b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f14718c;

        public a(String str, int i4, byte[] bArr) {
            this.a = str;
            this.f14717b = i4;
            this.f14718c = bArr;
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final String f14719b;

        /* renamed from: c, reason: collision with root package name */
        public final int f14720c;

        /* renamed from: d, reason: collision with root package name */
        public final List f14721d;

        /* renamed from: e, reason: collision with root package name */
        public final byte[] f14722e;

        public b(int i4, String str, int i5, List list, byte[] bArr) {
            this.a = i4;
            this.f14719b = str;
            this.f14720c = i5;
            this.f14721d = list == null ? Collections.emptyList() : Collections.unmodifiableList(list);
            this.f14722e = bArr;
        }

        public int a() {
            int i4 = this.f14720c;
            return i4 != 2 ? i4 != 3 ? 0 : 512 : GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT;
        }
    }

    /* loaded from: classes.dex */
    public interface c {
        k0 a(int i4, b bVar);

        SparseArray b();
    }

    /* loaded from: classes.dex */
    public static final class d {
        private final String a;

        /* renamed from: b, reason: collision with root package name */
        private final int f14723b;

        /* renamed from: c, reason: collision with root package name */
        private final int f14724c;

        /* renamed from: d, reason: collision with root package name */
        private int f14725d;

        /* renamed from: e, reason: collision with root package name */
        private String f14726e;

        public d(int i4, int i5) {
            this(RecyclerView.UNDEFINED_DURATION, i4, i5);
        }

        public d(int i4, int i5, int i6) {
            String str;
            if (i4 != Integer.MIN_VALUE) {
                str = i4 + "/";
            } else {
                str = "";
            }
            this.a = str;
            this.f14723b = i5;
            this.f14724c = i6;
            this.f14725d = RecyclerView.UNDEFINED_DURATION;
            this.f14726e = "";
        }

        private void d() {
            if (this.f14725d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void a() {
            int i4 = this.f14725d;
            this.f14725d = i4 == Integer.MIN_VALUE ? this.f14723b : i4 + this.f14724c;
            this.f14726e = this.a + this.f14725d;
        }

        public String b() {
            d();
            return this.f14726e;
        }

        public int c() {
            d();
            return this.f14725d;
        }
    }

    void a(b0 b0Var, int i4);

    void b(y0.g0 g0Var, v1.t tVar, d dVar);

    void c();
}
