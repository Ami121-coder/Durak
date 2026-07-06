package b1;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class i {
    private final Map a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private Map f8704b;

    public synchronized Map a() {
        try {
            if (this.f8704b == null) {
                this.f8704b = Collections.unmodifiableMap(new HashMap(this.a));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f8704b;
    }
}
