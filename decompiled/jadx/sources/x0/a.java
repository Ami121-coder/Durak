package x0;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.google.common.base.Objects;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import y0.n0;

/* loaded from: classes.dex */
public final class a {
    public final CharSequence a;

    /* renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f14428b;

    /* renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f14429c;

    /* renamed from: d, reason: collision with root package name */
    public final Bitmap f14430d;

    /* renamed from: e, reason: collision with root package name */
    public final float f14431e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14432f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14433g;

    /* renamed from: h, reason: collision with root package name */
    public final float f14434h;

    /* renamed from: i, reason: collision with root package name */
    public final int f14435i;

    /* renamed from: j, reason: collision with root package name */
    public final float f14436j;

    /* renamed from: k, reason: collision with root package name */
    public final float f14437k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f14438l;

    /* renamed from: m, reason: collision with root package name */
    public final int f14439m;

    /* renamed from: n, reason: collision with root package name */
    public final int f14440n;

    /* renamed from: o, reason: collision with root package name */
    public final float f14441o;

    /* renamed from: p, reason: collision with root package name */
    public final int f14442p;

    /* renamed from: q, reason: collision with root package name */
    public final float f14443q;

    /* renamed from: r, reason: collision with root package name */
    public static final a f14419r = new b().o("").a();

    /* renamed from: s, reason: collision with root package name */
    private static final String f14420s = n0.t0(0);

    /* renamed from: t, reason: collision with root package name */
    private static final String f14421t = n0.t0(17);

    /* renamed from: u, reason: collision with root package name */
    private static final String f14422u = n0.t0(1);

    /* renamed from: v, reason: collision with root package name */
    private static final String f14423v = n0.t0(2);

    /* renamed from: w, reason: collision with root package name */
    private static final String f14424w = n0.t0(3);

    /* renamed from: x, reason: collision with root package name */
    private static final String f14425x = n0.t0(18);

    /* renamed from: y, reason: collision with root package name */
    private static final String f14426y = n0.t0(4);

    /* renamed from: z, reason: collision with root package name */
    private static final String f14427z = n0.t0(5);
    private static final String A = n0.t0(6);
    private static final String B = n0.t0(7);
    private static final String C = n0.t0(8);
    private static final String D = n0.t0(9);
    private static final String E = n0.t0(10);
    private static final String F = n0.t0(11);
    private static final String G = n0.t0(12);
    private static final String H = n0.t0(13);
    private static final String I = n0.t0(14);
    private static final String J = n0.t0(15);
    private static final String K = n0.t0(16);

    /* loaded from: classes.dex */
    public static final class b {
        private CharSequence a;

        /* renamed from: b, reason: collision with root package name */
        private Bitmap f14444b;

        /* renamed from: c, reason: collision with root package name */
        private Layout.Alignment f14445c;

        /* renamed from: d, reason: collision with root package name */
        private Layout.Alignment f14446d;

        /* renamed from: e, reason: collision with root package name */
        private float f14447e;

        /* renamed from: f, reason: collision with root package name */
        private int f14448f;

        /* renamed from: g, reason: collision with root package name */
        private int f14449g;

        /* renamed from: h, reason: collision with root package name */
        private float f14450h;

        /* renamed from: i, reason: collision with root package name */
        private int f14451i;

        /* renamed from: j, reason: collision with root package name */
        private int f14452j;

        /* renamed from: k, reason: collision with root package name */
        private float f14453k;

        /* renamed from: l, reason: collision with root package name */
        private float f14454l;

        /* renamed from: m, reason: collision with root package name */
        private float f14455m;

        /* renamed from: n, reason: collision with root package name */
        private boolean f14456n;

        /* renamed from: o, reason: collision with root package name */
        private int f14457o;

        /* renamed from: p, reason: collision with root package name */
        private int f14458p;

        /* renamed from: q, reason: collision with root package name */
        private float f14459q;

        public b() {
            this.a = null;
            this.f14444b = null;
            this.f14445c = null;
            this.f14446d = null;
            this.f14447e = -3.4028235E38f;
            this.f14448f = RecyclerView.UNDEFINED_DURATION;
            this.f14449g = RecyclerView.UNDEFINED_DURATION;
            this.f14450h = -3.4028235E38f;
            this.f14451i = RecyclerView.UNDEFINED_DURATION;
            this.f14452j = RecyclerView.UNDEFINED_DURATION;
            this.f14453k = -3.4028235E38f;
            this.f14454l = -3.4028235E38f;
            this.f14455m = -3.4028235E38f;
            this.f14456n = false;
            this.f14457o = -16777216;
            this.f14458p = RecyclerView.UNDEFINED_DURATION;
        }

        private b(a aVar) {
            this.a = aVar.a;
            this.f14444b = aVar.f14430d;
            this.f14445c = aVar.f14428b;
            this.f14446d = aVar.f14429c;
            this.f14447e = aVar.f14431e;
            this.f14448f = aVar.f14432f;
            this.f14449g = aVar.f14433g;
            this.f14450h = aVar.f14434h;
            this.f14451i = aVar.f14435i;
            this.f14452j = aVar.f14440n;
            this.f14453k = aVar.f14441o;
            this.f14454l = aVar.f14436j;
            this.f14455m = aVar.f14437k;
            this.f14456n = aVar.f14438l;
            this.f14457o = aVar.f14439m;
            this.f14458p = aVar.f14442p;
            this.f14459q = aVar.f14443q;
        }

        public a a() {
            return new a(this.a, this.f14445c, this.f14446d, this.f14444b, this.f14447e, this.f14448f, this.f14449g, this.f14450h, this.f14451i, this.f14452j, this.f14453k, this.f14454l, this.f14455m, this.f14456n, this.f14457o, this.f14458p, this.f14459q);
        }

        public b b() {
            this.f14456n = false;
            return this;
        }

        public int c() {
            return this.f14449g;
        }

        public int d() {
            return this.f14451i;
        }

        public CharSequence e() {
            return this.a;
        }

        public b f(Bitmap bitmap) {
            this.f14444b = bitmap;
            return this;
        }

        public b g(float f4) {
            this.f14455m = f4;
            return this;
        }

        public b h(float f4, int i4) {
            this.f14447e = f4;
            this.f14448f = i4;
            return this;
        }

        public b i(int i4) {
            this.f14449g = i4;
            return this;
        }

        public b j(Layout.Alignment alignment) {
            this.f14446d = alignment;
            return this;
        }

        public b k(float f4) {
            this.f14450h = f4;
            return this;
        }

        public b l(int i4) {
            this.f14451i = i4;
            return this;
        }

        public b m(float f4) {
            this.f14459q = f4;
            return this;
        }

        public b n(float f4) {
            this.f14454l = f4;
            return this;
        }

        public b o(CharSequence charSequence) {
            this.a = charSequence;
            return this;
        }

        public b p(Layout.Alignment alignment) {
            this.f14445c = alignment;
            return this;
        }

        public b q(float f4, int i4) {
            this.f14453k = f4;
            this.f14452j = i4;
            return this;
        }

        public b r(int i4) {
            this.f14458p = i4;
            return this;
        }

        public b s(int i4) {
            this.f14457o = i4;
            this.f14456n = true;
            return this;
        }
    }

    private a(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f4, int i4, int i5, float f5, int i6, int i7, float f6, float f7, float f8, boolean z4, int i8, int i9, float f9) {
        if (charSequence == null) {
            y0.a.e(bitmap);
        } else {
            y0.a.a(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.a = charSequence.toString();
        } else {
            this.a = null;
        }
        this.f14428b = alignment;
        this.f14429c = alignment2;
        this.f14430d = bitmap;
        this.f14431e = f4;
        this.f14432f = i4;
        this.f14433g = i5;
        this.f14434h = f5;
        this.f14435i = i6;
        this.f14436j = f7;
        this.f14437k = f8;
        this.f14438l = z4;
        this.f14439m = i8;
        this.f14440n = i7;
        this.f14441o = f6;
        this.f14442p = i9;
        this.f14443q = f9;
    }

    public static a b(Bundle bundle) {
        b bVar = new b();
        CharSequence charSequence = bundle.getCharSequence(f14420s);
        if (charSequence != null) {
            bVar.o(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f14421t);
            if (parcelableArrayList != null) {
                SpannableString valueOf = SpannableString.valueOf(charSequence);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    c.c((Bundle) it.next(), valueOf);
                }
                bVar.o(valueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f14422u);
        if (alignment != null) {
            bVar.p(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(f14423v);
        if (alignment2 != null) {
            bVar.j(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(f14424w);
        if (bitmap != null) {
            bVar.f(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(f14425x);
            if (byteArray != null) {
                bVar.f(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = f14426y;
        if (bundle.containsKey(str)) {
            String str2 = f14427z;
            if (bundle.containsKey(str2)) {
                bVar.h(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = A;
        if (bundle.containsKey(str3)) {
            bVar.i(bundle.getInt(str3));
        }
        String str4 = B;
        if (bundle.containsKey(str4)) {
            bVar.k(bundle.getFloat(str4));
        }
        String str5 = C;
        if (bundle.containsKey(str5)) {
            bVar.l(bundle.getInt(str5));
        }
        String str6 = E;
        if (bundle.containsKey(str6)) {
            String str7 = D;
            if (bundle.containsKey(str7)) {
                bVar.q(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = F;
        if (bundle.containsKey(str8)) {
            bVar.n(bundle.getFloat(str8));
        }
        String str9 = G;
        if (bundle.containsKey(str9)) {
            bVar.g(bundle.getFloat(str9));
        }
        String str10 = H;
        if (bundle.containsKey(str10)) {
            bVar.s(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(I, false)) {
            bVar.b();
        }
        String str11 = J;
        if (bundle.containsKey(str11)) {
            bVar.r(bundle.getInt(str11));
        }
        String str12 = K;
        if (bundle.containsKey(str12)) {
            bVar.m(bundle.getFloat(str12));
        }
        return bVar.a();
    }

    private Bundle c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.a;
        if (charSequence != null) {
            bundle.putCharSequence(f14420s, charSequence);
            CharSequence charSequence2 = this.a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<? extends Parcelable> a = c.a((Spanned) charSequence2);
                if (!a.isEmpty()) {
                    bundle.putParcelableArrayList(f14421t, a);
                }
            }
        }
        bundle.putSerializable(f14422u, this.f14428b);
        bundle.putSerializable(f14423v, this.f14429c);
        bundle.putFloat(f14426y, this.f14431e);
        bundle.putInt(f14427z, this.f14432f);
        bundle.putInt(A, this.f14433g);
        bundle.putFloat(B, this.f14434h);
        bundle.putInt(C, this.f14435i);
        bundle.putInt(D, this.f14440n);
        bundle.putFloat(E, this.f14441o);
        bundle.putFloat(F, this.f14436j);
        bundle.putFloat(G, this.f14437k);
        bundle.putBoolean(I, this.f14438l);
        bundle.putInt(H, this.f14439m);
        bundle.putInt(J, this.f14442p);
        bundle.putFloat(K, this.f14443q);
        return bundle;
    }

    public b a() {
        return new b();
    }

    public Bundle d() {
        Bundle c2 = c();
        if (this.f14430d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            y0.a.g(this.f14430d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            c2.putByteArray(f14425x, byteArrayOutputStream.toByteArray());
        }
        return c2;
    }

    public boolean equals(Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return TextUtils.equals(this.a, aVar.a) && this.f14428b == aVar.f14428b && this.f14429c == aVar.f14429c && ((bitmap = this.f14430d) != null ? !((bitmap2 = aVar.f14430d) == null || !bitmap.sameAs(bitmap2)) : aVar.f14430d == null) && this.f14431e == aVar.f14431e && this.f14432f == aVar.f14432f && this.f14433g == aVar.f14433g && this.f14434h == aVar.f14434h && this.f14435i == aVar.f14435i && this.f14436j == aVar.f14436j && this.f14437k == aVar.f14437k && this.f14438l == aVar.f14438l && this.f14439m == aVar.f14439m && this.f14440n == aVar.f14440n && this.f14441o == aVar.f14441o && this.f14442p == aVar.f14442p && this.f14443q == aVar.f14443q;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.a, this.f14428b, this.f14429c, this.f14430d, Float.valueOf(this.f14431e), Integer.valueOf(this.f14432f), Integer.valueOf(this.f14433g), Float.valueOf(this.f14434h), Integer.valueOf(this.f14435i), Float.valueOf(this.f14436j), Float.valueOf(this.f14437k), Boolean.valueOf(this.f14438l), Integer.valueOf(this.f14439m), Integer.valueOf(this.f14440n), Float.valueOf(this.f14441o), Integer.valueOf(this.f14442p), Float.valueOf(this.f14443q)});
    }
}
