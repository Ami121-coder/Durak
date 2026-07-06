package f3;

import androidx.room.RoomDatabase;
import j3.f;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public abstract class d {
    private final AtomicBoolean a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    private final RoomDatabase f9047b;

    /* renamed from: c, reason: collision with root package name */
    private volatile f f9048c;

    public d(RoomDatabase roomDatabase) {
        this.f9047b = roomDatabase;
    }

    private f c() {
        return this.f9047b.d(d());
    }

    private f e(boolean z4) {
        if (!z4) {
            return c();
        }
        if (this.f9048c == null) {
            this.f9048c = c();
        }
        return this.f9048c;
    }

    public f a() {
        b();
        return e(this.a.compareAndSet(false, true));
    }

    protected void b() {
        this.f9047b.a();
    }

    protected abstract String d();

    public void f(f fVar) {
        if (fVar == this.f9048c) {
            this.a.set(false);
        }
    }
}
