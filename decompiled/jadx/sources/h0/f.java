package h0;

import android.content.ClipDescription;
import android.net.Uri;
import android.os.Build;
import android.view.inputmethod.InputContentInfo;

/* loaded from: classes.dex */
public final class f {
    private final c a;

    /* loaded from: classes.dex */
    private static final class a implements c {
        final InputContentInfo a;

        a(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = new InputContentInfo(uri, clipDescription, uri2);
        }

        a(Object obj) {
            this.a = (InputContentInfo) obj;
        }

        @Override // h0.f.c
        public Object a() {
            return this.a;
        }

        @Override // h0.f.c
        public Uri b() {
            return this.a.getContentUri();
        }

        @Override // h0.f.c
        public void c() {
            this.a.requestPermission();
        }

        @Override // h0.f.c
        public Uri d() {
            return this.a.getLinkUri();
        }

        @Override // h0.f.c
        public ClipDescription getDescription() {
            return this.a.getDescription();
        }
    }

    /* loaded from: classes.dex */
    private static final class b implements c {
        private final Uri a;

        /* renamed from: b, reason: collision with root package name */
        private final ClipDescription f9304b;

        /* renamed from: c, reason: collision with root package name */
        private final Uri f9305c;

        b(Uri uri, ClipDescription clipDescription, Uri uri2) {
            this.a = uri;
            this.f9304b = clipDescription;
            this.f9305c = uri2;
        }

        @Override // h0.f.c
        public Object a() {
            return null;
        }

        @Override // h0.f.c
        public Uri b() {
            return this.a;
        }

        @Override // h0.f.c
        public void c() {
        }

        @Override // h0.f.c
        public Uri d() {
            return this.f9305c;
        }

        @Override // h0.f.c
        public ClipDescription getDescription() {
            return this.f9304b;
        }
    }

    /* loaded from: classes.dex */
    private interface c {
        Object a();

        Uri b();

        void c();

        Uri d();

        ClipDescription getDescription();
    }

    public f(Uri uri, ClipDescription clipDescription, Uri uri2) {
        if (Build.VERSION.SDK_INT >= 25) {
            this.a = new a(uri, clipDescription, uri2);
        } else {
            this.a = new b(uri, clipDescription, uri2);
        }
    }

    private f(c cVar) {
        this.a = cVar;
    }

    public static f f(Object obj) {
        if (obj != null && Build.VERSION.SDK_INT >= 25) {
            return new f(new a(obj));
        }
        return null;
    }

    public Uri a() {
        return this.a.b();
    }

    public ClipDescription b() {
        return this.a.getDescription();
    }

    public Uri c() {
        return this.a.d();
    }

    public void d() {
        this.a.c();
    }

    public Object e() {
        return this.a.a();
    }
}
