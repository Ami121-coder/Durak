package o1;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class b implements m {

    /* renamed from: b, reason: collision with root package name */
    private final long f12938b;

    /* renamed from: c, reason: collision with root package name */
    private final long f12939c;

    /* renamed from: d, reason: collision with root package name */
    private long f12940d;

    public b(long j2, long j4) {
        this.f12938b = j2;
        this.f12939c = j4;
        f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void c() {
        long j2 = this.f12940d;
        if (j2 < this.f12938b || j2 > this.f12939c) {
            throw new NoSuchElementException();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final long d() {
        return this.f12940d;
    }

    public boolean e() {
        return this.f12940d > this.f12939c;
    }

    public void f() {
        this.f12940d = this.f12938b - 1;
    }

    @Override // o1.m
    public boolean next() {
        this.f12940d++;
        return !e();
    }
}
