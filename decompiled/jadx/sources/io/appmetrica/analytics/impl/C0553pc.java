package io.appmetrica.analytics.impl;

import com.badlogic.gdx.graphics.GL31;

/* renamed from: io.appmetrica.analytics.impl.pc, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0553pc implements InterfaceC0407jg {
    public final /* synthetic */ C0578qc a;

    public C0553pc(C0578qc c0578qc) {
        this.a = c0578qc;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0407jg
    public final void a(C0482mg c0482mg) {
        if (c0482mg == null) {
            return;
        }
        Q5 q5 = new Q5("", "", 0);
        q5.setValueBytes(c0482mg.a());
        EnumC0222cb enumC0222cb = EnumC0222cb.f11044c;
        q5.f10491d = GL31.GL_TEXTURE_HEIGHT;
        this.a.a(q5);
    }
}
