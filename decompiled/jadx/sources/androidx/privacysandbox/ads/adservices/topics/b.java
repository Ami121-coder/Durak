package androidx.privacysandbox.ads.adservices.topics;

/* loaded from: classes.dex */
public final class b {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f7611b;

    /* loaded from: classes.dex */
    public static final class a {
        private String a = "";

        /* renamed from: b, reason: collision with root package name */
        private boolean f7612b = true;

        public final b a() {
            if (this.a.length() > 0) {
                return new b(this.a, this.f7612b);
            }
            throw new IllegalStateException("adsSdkName must be set");
        }

        public final a b(String str) {
            kotlin.jvm.internal.p.i(str, "adsSdkName");
            this.a = str;
            return this;
        }

        public final a c(boolean z4) {
            this.f7612b = z4;
            return this;
        }
    }

    public b(String str, boolean z4) {
        kotlin.jvm.internal.p.i(str, "adsSdkName");
        this.a = str;
        this.f7611b = z4;
    }

    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.f7611b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.p.e(this.a, bVar.a) && this.f7611b == bVar.f7611b;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + androidx.privacysandbox.ads.adservices.topics.a.a(this.f7611b);
    }

    public String toString() {
        return "GetTopicsRequest: adsSdkName=" + this.a + ", shouldRecordObservation=" + this.f7611b;
    }
}
