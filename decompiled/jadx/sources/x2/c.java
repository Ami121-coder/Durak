package x2;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: f, reason: collision with root package name */
    private int f14506f;

    /* renamed from: h, reason: collision with root package name */
    private int f14508h;

    /* renamed from: o, reason: collision with root package name */
    private float f14515o;
    private String a = "";

    /* renamed from: b, reason: collision with root package name */
    private String f14502b = "";

    /* renamed from: c, reason: collision with root package name */
    private Set f14503c = Collections.emptySet();

    /* renamed from: d, reason: collision with root package name */
    private String f14504d = "";

    /* renamed from: e, reason: collision with root package name */
    private String f14505e = null;

    /* renamed from: g, reason: collision with root package name */
    private boolean f14507g = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f14509i = false;

    /* renamed from: j, reason: collision with root package name */
    private int f14510j = -1;

    /* renamed from: k, reason: collision with root package name */
    private int f14511k = -1;

    /* renamed from: l, reason: collision with root package name */
    private int f14512l = -1;

    /* renamed from: m, reason: collision with root package name */
    private int f14513m = -1;

    /* renamed from: n, reason: collision with root package name */
    private int f14514n = -1;

    /* renamed from: p, reason: collision with root package name */
    private int f14516p = -1;

    /* renamed from: q, reason: collision with root package name */
    private boolean f14517q = false;

    private static int B(int i4, String str, String str2, int i5) {
        if (str.isEmpty() || i4 == -1) {
            return i4;
        }
        if (str.equals(str2)) {
            return i4 + i5;
        }
        return -1;
    }

    public c A(boolean z4) {
        this.f14511k = z4 ? 1 : 0;
        return this;
    }

    public int a() {
        if (this.f14509i) {
            return this.f14508h;
        }
        throw new IllegalStateException("Background color not defined.");
    }

    public boolean b() {
        return this.f14517q;
    }

    public int c() {
        if (this.f14507g) {
            return this.f14506f;
        }
        throw new IllegalStateException("Font color not defined");
    }

    public String d() {
        return this.f14505e;
    }

    public float e() {
        return this.f14515o;
    }

    public int f() {
        return this.f14514n;
    }

    public int g() {
        return this.f14516p;
    }

    public int h(String str, String str2, Set set, String str3) {
        if (this.a.isEmpty() && this.f14502b.isEmpty() && this.f14503c.isEmpty() && this.f14504d.isEmpty()) {
            return TextUtils.isEmpty(str2) ? 1 : 0;
        }
        int B = B(B(B(0, this.a, str, 1073741824), this.f14502b, str2, 2), this.f14504d, str3, 4);
        if (B == -1 || !set.containsAll(this.f14503c)) {
            return 0;
        }
        return B + (this.f14503c.size() * 4);
    }

    public int i() {
        int i4 = this.f14512l;
        if (i4 == -1 && this.f14513m == -1) {
            return -1;
        }
        return (i4 == 1 ? 1 : 0) | (this.f14513m == 1 ? 2 : 0);
    }

    public boolean j() {
        return this.f14509i;
    }

    public boolean k() {
        return this.f14507g;
    }

    public boolean l() {
        return this.f14510j == 1;
    }

    public boolean m() {
        return this.f14511k == 1;
    }

    public c n(int i4) {
        this.f14508h = i4;
        this.f14509i = true;
        return this;
    }

    public c o(boolean z4) {
        this.f14512l = z4 ? 1 : 0;
        return this;
    }

    public c p(boolean z4) {
        this.f14517q = z4;
        return this;
    }

    public c q(int i4) {
        this.f14506f = i4;
        this.f14507g = true;
        return this;
    }

    public c r(String str) {
        this.f14505e = str == null ? null : Ascii.toLowerCase(str);
        return this;
    }

    public c s(float f4) {
        this.f14515o = f4;
        return this;
    }

    public c t(int i4) {
        this.f14514n = i4;
        return this;
    }

    public c u(boolean z4) {
        this.f14513m = z4 ? 1 : 0;
        return this;
    }

    public c v(int i4) {
        this.f14516p = i4;
        return this;
    }

    public void w(String[] strArr) {
        this.f14503c = new HashSet(Arrays.asList(strArr));
    }

    public void x(String str) {
        this.a = str;
    }

    public void y(String str) {
        this.f14502b = str;
    }

    public void z(String str) {
        this.f14504d = str;
    }
}
