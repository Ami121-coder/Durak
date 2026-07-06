package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.HashSet;

/* loaded from: classes4.dex */
public final class F6 implements DataSendingRestrictionController {
    public final D6 a;

    /* renamed from: b, reason: collision with root package name */
    public Boolean f10114b;

    /* renamed from: c, reason: collision with root package name */
    public final HashSet f10115c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f10116d = new HashSet();

    public F6(D6 d6) {
        this.a = d6;
        this.f10114b = ((E6) d6).a();
    }

    public final synchronized void a(Boolean bool) {
        try {
            if (!ko.a(bool)) {
                if (this.f10114b == null) {
                }
            }
            boolean equals = Boolean.FALSE.equals(bool);
            this.f10114b = Boolean.valueOf(equals);
            ((E6) this.a).a.c(equals).b();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(String str, Boolean bool) {
        try {
            if (!ko.a(bool)) {
                if (!this.f10116d.contains(str) && !this.f10115c.contains(str)) {
                }
            }
            if (((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue()) {
                this.f10116d.add(str);
                this.f10115c.remove(str);
            } else {
                this.f10115c.add(str);
                this.f10116d.remove(str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b(Boolean bool) {
        if (this.f10114b == null) {
            a(bool);
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController
    public final synchronized boolean isRestrictedForMainReporter() {
        return Boolean.TRUE.equals(this.f10114b);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController
    public final synchronized boolean isRestrictedForReporter(String str) {
        boolean z4;
        if (!this.f10115c.contains(str)) {
            z4 = Boolean.TRUE.equals(this.f10114b);
        }
        return z4;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.control.DataSendingRestrictionController
    public final synchronized boolean isRestrictedForSdk() {
        Boolean bool;
        try {
            bool = this.f10114b;
        } catch (Throwable th) {
            throw th;
        }
        return bool == null ? this.f10116d.isEmpty() : bool.booleanValue();
    }
}
