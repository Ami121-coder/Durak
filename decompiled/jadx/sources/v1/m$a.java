package v1;

import java.lang.reflect.Constructor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
final class m$a {
    private final a a;

    /* renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f14239b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    private Constructor f14240c;

    /* loaded from: classes.dex */
    public interface a {
        Constructor a();
    }

    public m$a(a aVar) {
        this.a = aVar;
    }

    private Constructor b() {
        synchronized (this.f14239b) {
            if (this.f14239b.get()) {
                return this.f14240c;
            }
            try {
                return this.a.a();
            } catch (ClassNotFoundException unused) {
                this.f14239b.set(true);
                return this.f14240c;
            } catch (Exception e4) {
                throw new RuntimeException("Error instantiating extension", e4);
            }
        }
    }

    public r a(Object... objArr) {
        Constructor b2 = b();
        if (b2 == null) {
            return null;
        }
        try {
            return (r) b2.newInstance(objArr);
        } catch (Exception e4) {
            throw new IllegalStateException("Unexpected error creating extractor", e4);
        }
    }
}
