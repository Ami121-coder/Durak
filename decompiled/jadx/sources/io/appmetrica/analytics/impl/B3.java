package io.appmetrica.analytics.impl;

/* loaded from: classes4.dex */
public final class B3 extends S7 {
    @Override // io.appmetrica.analytics.impl.S7
    public final boolean a(C0618s3 c0618s3, C0618s3 c0618s32) {
        if (!ko.a(c0618s32.a)) {
            if (ko.a(c0618s3.a)) {
                return false;
            }
            T7 t7 = c0618s3.f11943b;
            if (t7 == T7.f10593c) {
                if (((Number) this.a.a(t7)).intValue() < ((Number) this.a.a(c0618s32.f11943b)).intValue()) {
                    return false;
                }
            } else if (((Number) this.a.a(t7)).intValue() <= ((Number) this.a.a(c0618s32.f11943b)).intValue()) {
                return false;
            }
        }
        return true;
    }
}
