package e1;

import android.media.metrics.LogSessionId;
import java.util.Objects;
import y0.n0;

/* loaded from: classes.dex */
public final class s3 {

    /* renamed from: d, reason: collision with root package name */
    public static final s3 f9001d;
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    private final a f9002b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f9003c;

    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: b, reason: collision with root package name */
        public static final a f9004b;
        public final LogSessionId a;

        static {
            LogSessionId logSessionId;
            logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
            f9004b = new a(logSessionId);
        }

        public a(LogSessionId logSessionId) {
            this.a = logSessionId;
        }
    }

    static {
        f9001d = n0.a < 31 ? new s3("") : new s3(a.f9004b, "");
    }

    public s3(LogSessionId logSessionId, String str) {
        this(new a(logSessionId), str);
    }

    private s3(a aVar, String str) {
        this.f9002b = aVar;
        this.a = str;
        this.f9003c = new Object();
    }

    public s3(String str) {
        y0.a.g(n0.a < 31);
        this.a = str;
        this.f9002b = null;
        this.f9003c = new Object();
    }

    public LogSessionId a() {
        return ((a) y0.a.e(this.f9002b)).a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s3)) {
            return false;
        }
        s3 s3Var = (s3) obj;
        return Objects.equals(this.a, s3Var.a) && Objects.equals(this.f9002b, s3Var.f9002b) && Objects.equals(this.f9003c, s3Var.f9003c);
    }

    public int hashCode() {
        return Objects.hash(this.a, this.f9002b, this.f9003c);
    }
}
