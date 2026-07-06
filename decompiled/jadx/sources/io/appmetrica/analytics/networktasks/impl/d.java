package io.appmetrica.analytics.networktasks.impl;

import io.appmetrica.analytics.networktasks.internal.NetworkTask;

/* loaded from: classes4.dex */
public final class d {
    public final NetworkTask a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12359b;

    public d(NetworkTask networkTask) {
        this.a = networkTask;
        this.f12359b = networkTask.description();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        return this.f12359b.equals(((d) obj).f12359b);
    }

    public final int hashCode() {
        return this.f12359b.hashCode();
    }
}
