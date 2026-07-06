package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.badlogic.gdx.graphics.GL20;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class p {

    /* loaded from: classes.dex */
    public static class a {
        final Bundle a;

        /* renamed from: b, reason: collision with root package name */
        private IconCompat f4446b;

        /* renamed from: c, reason: collision with root package name */
        private final x[] f4447c;

        /* renamed from: d, reason: collision with root package name */
        private final x[] f4448d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f4449e;

        /* renamed from: f, reason: collision with root package name */
        boolean f4450f;

        /* renamed from: g, reason: collision with root package name */
        private final int f4451g;

        /* renamed from: h, reason: collision with root package name */
        private final boolean f4452h;

        /* renamed from: i, reason: collision with root package name */
        public int f4453i;

        /* renamed from: j, reason: collision with root package name */
        public CharSequence f4454j;

        /* renamed from: k, reason: collision with root package name */
        public PendingIntent f4455k;

        /* renamed from: l, reason: collision with root package name */
        private boolean f4456l;

        /* renamed from: androidx.core.app.p$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0018a {
            private final IconCompat a;

            /* renamed from: b, reason: collision with root package name */
            private final CharSequence f4457b;

            /* renamed from: c, reason: collision with root package name */
            private final PendingIntent f4458c;

            /* renamed from: d, reason: collision with root package name */
            private boolean f4459d;

            /* renamed from: e, reason: collision with root package name */
            private final Bundle f4460e;

            /* renamed from: f, reason: collision with root package name */
            private ArrayList f4461f;

            /* renamed from: g, reason: collision with root package name */
            private int f4462g;

            /* renamed from: h, reason: collision with root package name */
            private boolean f4463h;

            /* renamed from: i, reason: collision with root package name */
            private boolean f4464i;

            /* renamed from: j, reason: collision with root package name */
            private boolean f4465j;

            public C0018a(int i4, CharSequence charSequence, PendingIntent pendingIntent) {
                this(i4 != 0 ? IconCompat.c(null, "", i4) : null, charSequence, pendingIntent, new Bundle(), null, true, 0, true, false, false);
            }

            private C0018a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, x[] xVarArr, boolean z4, int i4, boolean z5, boolean z6, boolean z7) {
                this.f4459d = true;
                this.f4463h = true;
                this.a = iconCompat;
                this.f4457b = e.e(charSequence);
                this.f4458c = pendingIntent;
                this.f4460e = bundle;
                this.f4461f = xVarArr == null ? null : new ArrayList(Arrays.asList(xVarArr));
                this.f4459d = z4;
                this.f4462g = i4;
                this.f4463h = z5;
                this.f4464i = z6;
                this.f4465j = z7;
            }

            private void c() {
                if (this.f4464i && this.f4458c == null) {
                    throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
                }
            }

            public C0018a a(x xVar) {
                if (this.f4461f == null) {
                    this.f4461f = new ArrayList();
                }
                if (xVar != null) {
                    this.f4461f.add(xVar);
                }
                return this;
            }

            public a b() {
                c();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = this.f4461f;
                if (arrayList3 != null) {
                    Iterator it = arrayList3.iterator();
                    while (it.hasNext()) {
                        x xVar = (x) it.next();
                        if (xVar.k()) {
                            arrayList.add(xVar);
                        } else {
                            arrayList2.add(xVar);
                        }
                    }
                }
                return new a(this.a, this.f4457b, this.f4458c, this.f4460e, arrayList2.isEmpty() ? null : (x[]) arrayList2.toArray(new x[arrayList2.size()]), arrayList.isEmpty() ? null : (x[]) arrayList.toArray(new x[arrayList.size()]), this.f4459d, this.f4462g, this.f4463h, this.f4464i, this.f4465j);
            }
        }

        public a(int i4, CharSequence charSequence, PendingIntent pendingIntent) {
            this(i4 != 0 ? IconCompat.c(null, "", i4) : null, charSequence, pendingIntent);
        }

        public a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent) {
            this(iconCompat, charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false);
        }

        a(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, x[] xVarArr, x[] xVarArr2, boolean z4, int i4, boolean z5, boolean z6, boolean z7) {
            this.f4450f = true;
            this.f4446b = iconCompat;
            if (iconCompat != null && iconCompat.g() == 2) {
                this.f4453i = iconCompat.e();
            }
            this.f4454j = e.e(charSequence);
            this.f4455k = pendingIntent;
            this.a = bundle == null ? new Bundle() : bundle;
            this.f4447c = xVarArr;
            this.f4448d = xVarArr2;
            this.f4449e = z4;
            this.f4451g = i4;
            this.f4450f = z5;
            this.f4452h = z6;
            this.f4456l = z7;
        }

        public PendingIntent a() {
            return this.f4455k;
        }

        public boolean b() {
            return this.f4449e;
        }

        public Bundle c() {
            return this.a;
        }

        public IconCompat d() {
            int i4;
            if (this.f4446b == null && (i4 = this.f4453i) != 0) {
                this.f4446b = IconCompat.c(null, "", i4);
            }
            return this.f4446b;
        }

        public x[] e() {
            return this.f4447c;
        }

        public int f() {
            return this.f4451g;
        }

        public boolean g() {
            return this.f4450f;
        }

        public CharSequence h() {
            return this.f4454j;
        }

        public boolean i() {
            return this.f4456l;
        }

        public boolean j() {
            return this.f4452h;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends f {

        /* renamed from: e, reason: collision with root package name */
        private IconCompat f4466e;

        /* renamed from: f, reason: collision with root package name */
        private IconCompat f4467f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f4468g;

        /* renamed from: h, reason: collision with root package name */
        private CharSequence f4469h;

        /* renamed from: i, reason: collision with root package name */
        private boolean f4470i;

        /* loaded from: classes.dex */
        private static class a {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigLargeIcon(icon);
            }
        }

        /* renamed from: androidx.core.app.p$b$b, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0019b {
            static void a(Notification.BigPictureStyle bigPictureStyle, Icon icon) {
                bigPictureStyle.bigPicture(icon);
            }

            static void b(Notification.BigPictureStyle bigPictureStyle, CharSequence charSequence) {
                bigPictureStyle.setContentDescription(charSequence);
            }

            static void c(Notification.BigPictureStyle bigPictureStyle, boolean z4) {
                bigPictureStyle.showBigPictureWhenCollapsed(z4);
            }
        }

        @Override // androidx.core.app.p.f
        public void b(o oVar) {
            Notification.BigPictureStyle bigContentTitle = new Notification.BigPictureStyle(oVar.a()).setBigContentTitle(this.f4497b);
            IconCompat iconCompat = this.f4466e;
            if (iconCompat != null) {
                if (Build.VERSION.SDK_INT >= 31) {
                    C0019b.a(bigContentTitle, this.f4466e.m(oVar instanceof q ? ((q) oVar).f() : null));
                } else if (iconCompat.g() == 1) {
                    bigContentTitle = bigContentTitle.bigPicture(this.f4466e.d());
                }
            }
            if (this.f4468g) {
                if (this.f4467f == null) {
                    bigContentTitle.bigLargeIcon((Bitmap) null);
                } else {
                    a.a(bigContentTitle, this.f4467f.m(oVar instanceof q ? ((q) oVar).f() : null));
                }
            }
            if (this.f4499d) {
                bigContentTitle.setSummaryText(this.f4498c);
            }
            if (Build.VERSION.SDK_INT >= 31) {
                C0019b.c(bigContentTitle, this.f4470i);
                C0019b.b(bigContentTitle, this.f4469h);
            }
        }

        @Override // androidx.core.app.p.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigPictureStyle";
        }

        public b h(Bitmap bitmap) {
            this.f4467f = bitmap == null ? null : IconCompat.b(bitmap);
            this.f4468g = true;
            return this;
        }

        public b i(Bitmap bitmap) {
            this.f4466e = bitmap == null ? null : IconCompat.b(bitmap);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static class c extends f {

        /* renamed from: e, reason: collision with root package name */
        private CharSequence f4471e;

        @Override // androidx.core.app.p.f
        public void a(Bundle bundle) {
            super.a(bundle);
        }

        @Override // androidx.core.app.p.f
        public void b(o oVar) {
            Notification.BigTextStyle bigText = new Notification.BigTextStyle(oVar.a()).setBigContentTitle(this.f4497b).bigText(this.f4471e);
            if (this.f4499d) {
                bigText.setSummaryText(this.f4498c);
            }
        }

        @Override // androidx.core.app.p.f
        protected String c() {
            return "androidx.core.app.NotificationCompat$BigTextStyle";
        }

        public c h(CharSequence charSequence) {
            this.f4471e = e.e(charSequence);
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static final class d {
        public static Notification.BubbleMetadata a(d dVar) {
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static class e {
        boolean A;
        boolean B;
        String C;
        Bundle D;
        int E;
        int F;
        Notification G;
        RemoteViews H;
        RemoteViews I;
        RemoteViews J;
        String K;
        int L;
        String M;
        long N;
        int O;
        int P;
        boolean Q;
        Notification R;
        boolean S;
        Object T;
        public ArrayList U;
        public Context a;

        /* renamed from: b, reason: collision with root package name */
        public ArrayList f4472b;

        /* renamed from: c, reason: collision with root package name */
        public ArrayList f4473c;

        /* renamed from: d, reason: collision with root package name */
        ArrayList f4474d;

        /* renamed from: e, reason: collision with root package name */
        CharSequence f4475e;

        /* renamed from: f, reason: collision with root package name */
        CharSequence f4476f;

        /* renamed from: g, reason: collision with root package name */
        PendingIntent f4477g;

        /* renamed from: h, reason: collision with root package name */
        PendingIntent f4478h;

        /* renamed from: i, reason: collision with root package name */
        RemoteViews f4479i;

        /* renamed from: j, reason: collision with root package name */
        IconCompat f4480j;

        /* renamed from: k, reason: collision with root package name */
        CharSequence f4481k;

        /* renamed from: l, reason: collision with root package name */
        int f4482l;

        /* renamed from: m, reason: collision with root package name */
        int f4483m;

        /* renamed from: n, reason: collision with root package name */
        boolean f4484n;

        /* renamed from: o, reason: collision with root package name */
        boolean f4485o;

        /* renamed from: p, reason: collision with root package name */
        f f4486p;

        /* renamed from: q, reason: collision with root package name */
        CharSequence f4487q;

        /* renamed from: r, reason: collision with root package name */
        CharSequence f4488r;

        /* renamed from: s, reason: collision with root package name */
        CharSequence[] f4489s;

        /* renamed from: t, reason: collision with root package name */
        int f4490t;

        /* renamed from: u, reason: collision with root package name */
        int f4491u;

        /* renamed from: v, reason: collision with root package name */
        boolean f4492v;

        /* renamed from: w, reason: collision with root package name */
        String f4493w;

        /* renamed from: x, reason: collision with root package name */
        boolean f4494x;

        /* renamed from: y, reason: collision with root package name */
        String f4495y;

        /* renamed from: z, reason: collision with root package name */
        boolean f4496z;

        /* loaded from: classes.dex */
        static class a {
            static AudioAttributes a(AudioAttributes.Builder builder) {
                return builder.build();
            }

            static AudioAttributes.Builder b() {
                return new AudioAttributes.Builder();
            }

            static AudioAttributes.Builder c(AudioAttributes.Builder builder, int i4) {
                return builder.setContentType(i4);
            }

            static AudioAttributes.Builder d(AudioAttributes.Builder builder, int i4) {
                return builder.setLegacyStreamType(i4);
            }

            static AudioAttributes.Builder e(AudioAttributes.Builder builder, int i4) {
                return builder.setUsage(i4);
            }
        }

        public e(Context context) {
            this(context, null);
        }

        public e(Context context, String str) {
            this.f4472b = new ArrayList();
            this.f4473c = new ArrayList();
            this.f4474d = new ArrayList();
            this.f4484n = true;
            this.f4496z = false;
            this.E = 0;
            this.F = 0;
            this.L = 0;
            this.O = 0;
            this.P = 0;
            Notification notification = new Notification();
            this.R = notification;
            this.a = context;
            this.K = str;
            notification.when = System.currentTimeMillis();
            this.R.audioStreamType = -1;
            this.f4483m = 0;
            this.U = new ArrayList();
            this.Q = true;
        }

        protected static CharSequence e(CharSequence charSequence) {
            return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, GL20.GL_BYTE) : charSequence;
        }

        private void n(int i4, boolean z4) {
            if (z4) {
                Notification notification = this.R;
                notification.flags = i4 | notification.flags;
            } else {
                Notification notification2 = this.R;
                notification2.flags = (~i4) & notification2.flags;
            }
        }

        public e A(int i4) {
            this.F = i4;
            return this;
        }

        public e B(long j2) {
            this.R.when = j2;
            return this;
        }

        public e a(int i4, CharSequence charSequence, PendingIntent pendingIntent) {
            this.f4472b.add(new a(i4, charSequence, pendingIntent));
            return this;
        }

        public e b(a aVar) {
            if (aVar != null) {
                this.f4472b.add(aVar);
            }
            return this;
        }

        public Notification c() {
            return new q(this).c();
        }

        public Bundle d() {
            if (this.D == null) {
                this.D = new Bundle();
            }
            return this.D;
        }

        public e f(boolean z4) {
            n(16, z4);
            return this;
        }

        public e g(String str) {
            this.K = str;
            return this;
        }

        public e h(int i4) {
            this.E = i4;
            return this;
        }

        public e i(PendingIntent pendingIntent) {
            this.f4477g = pendingIntent;
            return this;
        }

        public e j(CharSequence charSequence) {
            this.f4476f = e(charSequence);
            return this;
        }

        public e k(CharSequence charSequence) {
            this.f4475e = e(charSequence);
            return this;
        }

        public e l(int i4) {
            Notification notification = this.R;
            notification.defaults = i4;
            if ((i4 & 4) != 0) {
                notification.flags |= 1;
            }
            return this;
        }

        public e m(PendingIntent pendingIntent) {
            this.R.deleteIntent = pendingIntent;
            return this;
        }

        public e o(Bitmap bitmap) {
            this.f4480j = bitmap == null ? null : IconCompat.b(p.b(this.a, bitmap));
            return this;
        }

        public e p(int i4, int i5, int i6) {
            Notification notification = this.R;
            notification.ledARGB = i4;
            notification.ledOnMS = i5;
            notification.ledOffMS = i6;
            notification.flags = ((i5 == 0 || i6 == 0) ? 0 : 1) | (notification.flags & (-2));
            return this;
        }

        public e q(boolean z4) {
            this.f4496z = z4;
            return this;
        }

        public e r(int i4) {
            this.f4482l = i4;
            return this;
        }

        public e s(boolean z4) {
            n(8, z4);
            return this;
        }

        public e t(int i4) {
            this.f4483m = i4;
            return this;
        }

        public e u(boolean z4) {
            this.f4484n = z4;
            return this;
        }

        public e v(int i4) {
            this.R.icon = i4;
            return this;
        }

        public e w(Uri uri) {
            Notification notification = this.R;
            notification.sound = uri;
            notification.audioStreamType = -1;
            AudioAttributes.Builder e4 = a.e(a.c(a.b(), 4), 5);
            this.R.audioAttributes = a.a(e4);
            return this;
        }

        public e x(f fVar) {
            if (this.f4486p != fVar) {
                this.f4486p = fVar;
                if (fVar != null) {
                    fVar.g(this);
                }
            }
            return this;
        }

        public e y(CharSequence charSequence) {
            this.R.tickerText = e(charSequence);
            return this;
        }

        public e z(long[] jArr) {
            this.R.vibrate = jArr;
            return this;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f {
        protected e a;

        /* renamed from: b, reason: collision with root package name */
        CharSequence f4497b;

        /* renamed from: c, reason: collision with root package name */
        CharSequence f4498c;

        /* renamed from: d, reason: collision with root package name */
        boolean f4499d = false;

        public void a(Bundle bundle) {
            if (this.f4499d) {
                bundle.putCharSequence("android.summaryText", this.f4498c);
            }
            CharSequence charSequence = this.f4497b;
            if (charSequence != null) {
                bundle.putCharSequence("android.title.big", charSequence);
            }
            String c2 = c();
            if (c2 != null) {
                bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", c2);
            }
        }

        public abstract void b(o oVar);

        protected abstract String c();

        public RemoteViews d(o oVar) {
            return null;
        }

        public RemoteViews e(o oVar) {
            return null;
        }

        public RemoteViews f(o oVar) {
            return null;
        }

        public void g(e eVar) {
            if (this.a != eVar) {
                this.a = eVar;
                if (eVar != null) {
                    eVar.x(this);
                }
            }
        }
    }

    public static Bundle a(Notification notification) {
        return notification.extras;
    }

    public static Bitmap b(Context context, Bitmap bitmap) {
        if (bitmap == null || Build.VERSION.SDK_INT >= 27) {
            return bitmap;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(x.b.f14368b);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(x.b.a);
        if (bitmap.getWidth() <= dimensionPixelSize && bitmap.getHeight() <= dimensionPixelSize2) {
            return bitmap;
        }
        double min = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
        return Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * min), (int) Math.ceil(bitmap.getHeight() * min), true);
    }
}
