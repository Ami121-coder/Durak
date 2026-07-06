package androidx.core.view;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.ContentInfo;
import java.util.Objects;

/* loaded from: classes.dex */
public final class d {
    private final f a;

    /* loaded from: classes.dex */
    public static final class a {
        private final c a;

        public a(ClipData clipData, int i4) {
            if (Build.VERSION.SDK_INT >= 31) {
                this.a = new b(clipData, i4);
            } else {
                this.a = new C0028d(clipData, i4);
            }
        }

        public d a() {
            return this.a.build();
        }

        public a b(Bundle bundle) {
            this.a.setExtras(bundle);
            return this;
        }

        public a c(int i4) {
            this.a.b(i4);
            return this;
        }

        public a d(Uri uri) {
            this.a.a(uri);
            return this;
        }
    }

    /* loaded from: classes.dex */
    private static final class b implements c {
        private final ContentInfo.Builder a;

        b(ClipData clipData, int i4) {
            this.a = androidx.core.view.g.a(clipData, i4);
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.a.setLinkUri(uri);
        }

        @Override // androidx.core.view.d.c
        public void b(int i4) {
            this.a.setFlags(i4);
        }

        @Override // androidx.core.view.d.c
        public d build() {
            ContentInfo build;
            build = this.a.build();
            return new d(new e(build));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.a.setExtras(bundle);
        }
    }

    /* loaded from: classes.dex */
    private interface c {
        void a(Uri uri);

        void b(int i4);

        d build();

        void setExtras(Bundle bundle);
    }

    /* renamed from: androidx.core.view.d$d, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0028d implements c {
        ClipData a;

        /* renamed from: b, reason: collision with root package name */
        int f4637b;

        /* renamed from: c, reason: collision with root package name */
        int f4638c;

        /* renamed from: d, reason: collision with root package name */
        Uri f4639d;

        /* renamed from: e, reason: collision with root package name */
        Bundle f4640e;

        C0028d(ClipData clipData, int i4) {
            this.a = clipData;
            this.f4637b = i4;
        }

        @Override // androidx.core.view.d.c
        public void a(Uri uri) {
            this.f4639d = uri;
        }

        @Override // androidx.core.view.d.c
        public void b(int i4) {
            this.f4638c = i4;
        }

        @Override // androidx.core.view.d.c
        public d build() {
            return new d(new g(this));
        }

        @Override // androidx.core.view.d.c
        public void setExtras(Bundle bundle) {
            this.f4640e = bundle;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class e implements f {
        private final ContentInfo a;

        e(ContentInfo contentInfo) {
            this.a = androidx.core.view.c.a(d0.g.f(contentInfo));
        }

        @Override // androidx.core.view.d.f
        public ContentInfo a() {
            return this.a;
        }

        @Override // androidx.core.view.d.f
        public int b() {
            int source;
            source = this.a.getSource();
            return source;
        }

        @Override // androidx.core.view.d.f
        public ClipData c() {
            ClipData clip;
            clip = this.a.getClip();
            return clip;
        }

        @Override // androidx.core.view.d.f
        public int d() {
            int flags;
            flags = this.a.getFlags();
            return flags;
        }

        public String toString() {
            return "ContentInfoCompat{" + this.a + "}";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface f {
        ContentInfo a();

        int b();

        ClipData c();

        int d();
    }

    /* loaded from: classes.dex */
    private static final class g implements f {
        private final ClipData a;

        /* renamed from: b, reason: collision with root package name */
        private final int f4641b;

        /* renamed from: c, reason: collision with root package name */
        private final int f4642c;

        /* renamed from: d, reason: collision with root package name */
        private final Uri f4643d;

        /* renamed from: e, reason: collision with root package name */
        private final Bundle f4644e;

        g(C0028d c0028d) {
            this.a = (ClipData) d0.g.f(c0028d.a);
            this.f4641b = d0.g.b(c0028d.f4637b, 0, 5, "source");
            this.f4642c = d0.g.e(c0028d.f4638c, 1);
            this.f4643d = c0028d.f4639d;
            this.f4644e = c0028d.f4640e;
        }

        @Override // androidx.core.view.d.f
        public ContentInfo a() {
            return null;
        }

        @Override // androidx.core.view.d.f
        public int b() {
            return this.f4641b;
        }

        @Override // androidx.core.view.d.f
        public ClipData c() {
            return this.a;
        }

        @Override // androidx.core.view.d.f
        public int d() {
            return this.f4642c;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("ContentInfoCompat{clip=");
            sb.append(this.a.getDescription());
            sb.append(", source=");
            sb.append(d.e(this.f4641b));
            sb.append(", flags=");
            sb.append(d.a(this.f4642c));
            if (this.f4643d == null) {
                str = "";
            } else {
                str = ", hasLinkUri(" + this.f4643d.toString().length() + ")";
            }
            sb.append(str);
            sb.append(this.f4644e != null ? ", hasExtras" : "");
            sb.append("}");
            return sb.toString();
        }
    }

    d(f fVar) {
        this.a = fVar;
    }

    static String a(int i4) {
        return (i4 & 1) != 0 ? "FLAG_CONVERT_TO_PLAIN_TEXT" : String.valueOf(i4);
    }

    static String e(int i4) {
        return i4 != 0 ? i4 != 1 ? i4 != 2 ? i4 != 3 ? i4 != 4 ? i4 != 5 ? String.valueOf(i4) : "SOURCE_PROCESS_TEXT" : "SOURCE_AUTOFILL" : "SOURCE_DRAG_AND_DROP" : "SOURCE_INPUT_METHOD" : "SOURCE_CLIPBOARD" : "SOURCE_APP";
    }

    public static d g(ContentInfo contentInfo) {
        return new d(new e(contentInfo));
    }

    public ClipData b() {
        return this.a.c();
    }

    public int c() {
        return this.a.d();
    }

    public int d() {
        return this.a.b();
    }

    public ContentInfo f() {
        ContentInfo a3 = this.a.a();
        Objects.requireNonNull(a3);
        return androidx.core.view.c.a(a3);
    }

    public String toString() {
        return this.a.toString();
    }
}
