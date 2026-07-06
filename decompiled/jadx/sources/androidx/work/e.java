package androidx.work;

import android.app.Notification;

/* loaded from: classes.dex */
public final class e {
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final int f8542b;

    /* renamed from: c, reason: collision with root package name */
    private final Notification f8543c;

    public e(int i4, Notification notification, int i5) {
        this.a = i4;
        this.f8543c = notification;
        this.f8542b = i5;
    }

    public int a() {
        return this.f8542b;
    }

    public Notification b() {
        return this.f8543c;
    }

    public int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.a == eVar.a && this.f8542b == eVar.f8542b) {
            return this.f8543c.equals(eVar.f8543c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.a * 31) + this.f8542b) * 31) + this.f8543c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.a + ", mForegroundServiceType=" + this.f8542b + ", mNotification=" + this.f8543c + '}';
    }
}
