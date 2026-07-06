package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.toggle.ConjunctiveCompositeThreadSafeToggle;
import io.appmetrica.analytics.coreutils.internal.toggle.OuterStateToggle;
import io.appmetrica.analytics.coreutils.internal.toggle.SavableToggle;
import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;

/* loaded from: classes4.dex */
public final class J {
    public final Ye a = C0526oa.k().y();

    /* renamed from: b, reason: collision with root package name */
    public final SavableToggle f10205b;

    /* renamed from: c, reason: collision with root package name */
    public final OuterStateToggle f10206c;

    /* renamed from: d, reason: collision with root package name */
    public final OuterStateToggle f10207d;

    /* renamed from: e, reason: collision with root package name */
    public final ConjunctiveCompositeThreadSafeToggle f10208e;

    /* renamed from: f, reason: collision with root package name */
    public final ConjunctiveCompositeThreadSafeToggle f10209f;

    /* renamed from: g, reason: collision with root package name */
    public final SavableToggle f10210g;

    public J(C0284em c0284em) {
        SavableToggle savableToggle = new SavableToggle(Application.s("\uf819"), new I(this));
        this.f10205b = savableToggle;
        OuterStateToggle outerStateToggle = new OuterStateToggle(false, Application.s("\uf81a"));
        this.f10206c = outerStateToggle;
        OuterStateToggle outerStateToggle2 = new OuterStateToggle(false, Application.s("\uf81b"));
        this.f10207d = outerStateToggle2;
        this.f10208e = new ConjunctiveCompositeThreadSafeToggle(a7.r.m(new SimpleThreadSafeToggle[]{savableToggle, outerStateToggle}), Application.s("\uf81c"));
        this.f10209f = new ConjunctiveCompositeThreadSafeToggle(a7.r.m(new SimpleThreadSafeToggle[]{savableToggle, outerStateToggle2}), Application.s("\uf81d"));
        this.f10210g = savableToggle;
        a(c0284em);
    }

    public final G a() {
        int i4 = 3;
        int i5 = 4;
        int i6 = this.f10208e.getActualState() ? 1 : !this.f10205b.getActualState() ? 2 : !this.f10206c.getActualState() ? 3 : 4;
        if (this.f10209f.getActualState()) {
            i4 = 1;
        } else if (!this.f10205b.getActualState()) {
            i4 = 2;
        } else if (this.f10207d.getActualState()) {
            i4 = 4;
        }
        if (this.f10210g.getActualState()) {
            i5 = 1;
        } else if (!this.f10205b.getActualState()) {
            i5 = 2;
        }
        return new G(i6, i4, i5);
    }

    public final void a(C0284em c0284em) {
        boolean z4 = c0284em.f11225p;
        boolean z5 = true;
        this.f10206c.update(!z4 || c0284em.f11223n.f11642c);
        OuterStateToggle outerStateToggle = this.f10207d;
        if (z4 && !c0284em.f11223n.f11644e) {
            z5 = false;
        }
        outerStateToggle.update(z5);
    }
}
