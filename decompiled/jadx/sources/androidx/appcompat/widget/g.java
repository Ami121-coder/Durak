package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.appcompat.widget.g0;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f2886b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    private static g f2887c;
    private g0 a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements g0.f {
        private final int[] a = {g.e.R, g.e.P, g.e.a};

        /* renamed from: b, reason: collision with root package name */
        private final int[] f2888b = {g.e.f9106o, g.e.B, g.e.f9111t, g.e.f9107p, g.e.f9108q, g.e.f9110s, g.e.f9109r};

        /* renamed from: c, reason: collision with root package name */
        private final int[] f2889c = {g.e.O, g.e.Q, g.e.f9102k, g.e.K, g.e.L, g.e.M, g.e.N};

        /* renamed from: d, reason: collision with root package name */
        private final int[] f2890d = {g.e.f9114w, g.e.f9100i, g.e.f9113v};

        /* renamed from: e, reason: collision with root package name */
        private final int[] f2891e = {g.e.J, g.e.S};

        /* renamed from: f, reason: collision with root package name */
        private final int[] f2892f = {g.e.f9094c, g.e.f9098g, g.e.f9095d, g.e.f9099h};

        a() {
        }

        private boolean f(int[] iArr, int i4) {
            for (int i5 : iArr) {
                if (i5 == i4) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i4) {
            int c2 = l0.c(context, g.a.f9067t);
            return new ColorStateList(new int[][]{l0.f2935b, l0.f2938e, l0.f2936c, l0.f2942i}, new int[]{l0.b(context, g.a.f9065r), androidx.core.graphics.a.d(c2, i4), androidx.core.graphics.a.d(c2, i4), i4});
        }

        private ColorStateList i(Context context) {
            return h(context, l0.c(context, g.a.f9064q));
        }

        private ColorStateList j(Context context) {
            return h(context, l0.c(context, g.a.f9065r));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            int i4 = g.a.f9070w;
            ColorStateList e4 = l0.e(context, i4);
            if (e4 == null || !e4.isStateful()) {
                iArr[0] = l0.f2935b;
                iArr2[0] = l0.b(context, i4);
                iArr[1] = l0.f2939f;
                iArr2[1] = l0.c(context, g.a.f9066s);
                iArr[2] = l0.f2942i;
                iArr2[2] = l0.c(context, i4);
            } else {
                int[] iArr3 = l0.f2935b;
                iArr[0] = iArr3;
                iArr2[0] = e4.getColorForState(iArr3, 0);
                iArr[1] = l0.f2939f;
                iArr2[1] = l0.c(context, g.a.f9066s);
                iArr[2] = l0.f2942i;
                iArr2[2] = e4.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(g0 g0Var, Context context, int i4) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i4);
            Drawable j2 = g0Var.j(context, g.e.F);
            Drawable j4 = g0Var.j(context, g.e.G);
            if ((j2 instanceof BitmapDrawable) && j2.getIntrinsicWidth() == dimensionPixelSize && j2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) j2;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                j2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j2.draw(canvas);
                bitmapDrawable = new BitmapDrawable(createBitmap);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((j4 instanceof BitmapDrawable) && j4.getIntrinsicWidth() == dimensionPixelSize && j4.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) j4;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                j4.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j4.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i4, PorterDuff.Mode mode) {
            Drawable mutate = drawable.mutate();
            if (mode == null) {
                mode = g.f2886b;
            }
            mutate.setColorFilter(g.e(i4, mode));
        }

        @Override // androidx.appcompat.widget.g0.f
        public Drawable a(g0 g0Var, Context context, int i4) {
            if (i4 == g.e.f9101j) {
                return new LayerDrawable(new Drawable[]{g0Var.j(context, g.e.f9100i), g0Var.j(context, g.e.f9102k)});
            }
            if (i4 == g.e.f9116y) {
                return l(g0Var, context, g.d.f9086g);
            }
            if (i4 == g.e.f9115x) {
                return l(g0Var, context, g.d.f9087h);
            }
            if (i4 == g.e.f9117z) {
                return l(g0Var, context, g.d.f9088i);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.g0.f
        public ColorStateList b(Context context, int i4) {
            if (i4 == g.e.f9104m) {
                return h.a.a(context, g.c.f9077e);
            }
            if (i4 == g.e.I) {
                return h.a.a(context, g.c.f9080h);
            }
            if (i4 == g.e.H) {
                return k(context);
            }
            if (i4 == g.e.f9097f) {
                return j(context);
            }
            if (i4 == g.e.f9093b) {
                return g(context);
            }
            if (i4 == g.e.f9096e) {
                return i(context);
            }
            if (i4 == g.e.D || i4 == g.e.E) {
                return h.a.a(context, g.c.f9079g);
            }
            if (f(this.f2888b, i4)) {
                return l0.e(context, g.a.f9068u);
            }
            if (f(this.f2891e, i4)) {
                return h.a.a(context, g.c.f9076d);
            }
            if (f(this.f2892f, i4)) {
                return h.a.a(context, g.c.f9075c);
            }
            if (i4 == g.e.A) {
                return h.a.a(context, g.c.f9078f);
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0066 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0051  */
        @Override // androidx.appcompat.widget.g0.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean c(android.content.Context r8, int r9, android.graphics.drawable.Drawable r10) {
            /*
                r7 = this;
                android.graphics.PorterDuff$Mode r0 = androidx.appcompat.widget.g.a()
                int[] r1 = r7.a
                boolean r1 = r7.f(r1, r9)
                r2 = 1
                r3 = 0
                r4 = -1
                if (r1 == 0) goto L15
                int r9 = g.a.f9068u
            L11:
                r1 = r0
                r5 = r2
            L13:
                r0 = r4
                goto L4f
            L15:
                int[] r1 = r7.f2889c
                boolean r1 = r7.f(r1, r9)
                if (r1 == 0) goto L20
                int r9 = g.a.f9066s
                goto L11
            L20:
                int[] r1 = r7.f2890d
                boolean r1 = r7.f(r1, r9)
                r5 = 16842801(0x1010031, float:2.3693695E-38)
                if (r1 == 0) goto L32
                android.graphics.PorterDuff$Mode r0 = android.graphics.PorterDuff.Mode.MULTIPLY
            L2d:
                r1 = r0
                r0 = r4
                r9 = r5
                r5 = r2
                goto L4f
            L32:
                int r1 = g.e.f9112u
                if (r9 != r1) goto L46
                r9 = 1109603123(0x42233333, float:40.8)
                int r9 = java.lang.Math.round(r9)
                r1 = 16842800(0x1010030, float:2.3693693E-38)
                r5 = r2
                r6 = r0
                r0 = r9
                r9 = r1
                r1 = r6
                goto L4f
            L46:
                int r1 = g.e.f9103l
                if (r9 != r1) goto L4b
                goto L2d
            L4b:
                r1 = r0
                r9 = r3
                r5 = r9
                goto L13
            L4f:
                if (r5 == 0) goto L66
                android.graphics.drawable.Drawable r10 = r10.mutate()
                int r8 = androidx.appcompat.widget.l0.c(r8, r9)
                android.graphics.PorterDuffColorFilter r8 = androidx.appcompat.widget.g.e(r8, r1)
                r10.setColorFilter(r8)
                if (r0 == r4) goto L65
                r10.setAlpha(r0)
            L65:
                return r2
            L66:
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.g.a.c(android.content.Context, int, android.graphics.drawable.Drawable):boolean");
        }

        @Override // androidx.appcompat.widget.g0.f
        public PorterDuff.Mode d(int i4) {
            if (i4 == g.e.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.g0.f
        public boolean e(Context context, int i4, Drawable drawable) {
            if (i4 == g.e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i5 = g.a.f9068u;
                m(findDrawableByLayerId, l0.c(context, i5), g.f2886b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), l0.c(context, i5), g.f2886b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), l0.c(context, g.a.f9066s), g.f2886b);
                return true;
            }
            if (i4 != g.e.f9116y && i4 != g.e.f9115x && i4 != g.e.f9117z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), l0.b(context, g.a.f9068u), g.f2886b);
            Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i6 = g.a.f9066s;
            m(findDrawableByLayerId2, l0.c(context, i6), g.f2886b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), l0.c(context, i6), g.f2886b);
            return true;
        }
    }

    public static synchronized g b() {
        g gVar;
        synchronized (g.class) {
            try {
                if (f2887c == null) {
                    h();
                }
                gVar = f2887c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static synchronized PorterDuffColorFilter e(int i4, PorterDuff.Mode mode) {
        PorterDuffColorFilter l4;
        synchronized (g.class) {
            l4 = g0.l(i4, mode);
        }
        return l4;
    }

    public static synchronized void h() {
        synchronized (g.class) {
            if (f2887c == null) {
                g gVar = new g();
                f2887c = gVar;
                gVar.a = g0.h();
                f2887c.a.u(new a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void i(Drawable drawable, n0 n0Var, int[] iArr) {
        g0.w(drawable, n0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i4) {
        return this.a.j(context, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Drawable d(Context context, int i4, boolean z4) {
        return this.a.k(context, i4, z4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized ColorStateList f(Context context, int i4) {
        return this.a.m(context, i4);
    }

    public synchronized void g(Context context) {
        this.a.s(context);
    }
}
