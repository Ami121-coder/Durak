package c0;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.core.graphics.e;

/* loaded from: classes.dex */
public abstract class h {

    /* loaded from: classes.dex */
    public static class a {
        private final int a;

        /* renamed from: b, reason: collision with root package name */
        private final b[] f8738b;

        public a(int i4, b[] bVarArr) {
            this.a = i4;
            this.f8738b = bVarArr;
        }

        static a a(int i4, b[] bVarArr) {
            return new a(i4, bVarArr);
        }

        public b[] b() {
            return this.f8738b;
        }

        public int c() {
            return this.a;
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        private final Uri a;

        /* renamed from: b, reason: collision with root package name */
        private final int f8739b;

        /* renamed from: c, reason: collision with root package name */
        private final int f8740c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f8741d;

        /* renamed from: e, reason: collision with root package name */
        private final int f8742e;

        public b(Uri uri, int i4, int i5, boolean z4, int i6) {
            this.a = (Uri) d0.g.f(uri);
            this.f8739b = i4;
            this.f8740c = i5;
            this.f8741d = z4;
            this.f8742e = i6;
        }

        static b a(Uri uri, int i4, int i5, boolean z4, int i6) {
            return new b(uri, i4, i5, z4, i6);
        }

        public int b() {
            return this.f8742e;
        }

        public int c() {
            return this.f8739b;
        }

        public Uri d() {
            return this.a;
        }

        public int e() {
            return this.f8740c;
        }

        public boolean f() {
            return this.f8741d;
        }
    }

    /* loaded from: classes.dex */
    public static class c {
        public abstract void a(int i4);

        public abstract void b(Typeface typeface);
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return e.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, f fVar) {
        return e.e(context, fVar, cancellationSignal);
    }

    public static Typeface c(Context context, f fVar, int i4, boolean z4, int i5, Handler handler, c cVar) {
        c0.a aVar = new c0.a(cVar, handler);
        return z4 ? g.e(context, fVar, aVar, i4, i5) : g.d(context, fVar, i4, null, aVar);
    }
}
