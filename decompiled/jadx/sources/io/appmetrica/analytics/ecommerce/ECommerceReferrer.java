package io.appmetrica.analytics.ecommerce;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public class ECommerceReferrer {
    private String a;

    /* renamed from: b, reason: collision with root package name */
    private String f9815b;

    /* renamed from: c, reason: collision with root package name */
    private ECommerceScreen f9816c;

    public String getIdentifier() {
        return this.f9815b;
    }

    public ECommerceScreen getScreen() {
        return this.f9816c;
    }

    public String getType() {
        return this.a;
    }

    public ECommerceReferrer setIdentifier(String str) {
        this.f9815b = str;
        return this;
    }

    public ECommerceReferrer setScreen(ECommerceScreen eCommerceScreen) {
        this.f9816c = eCommerceScreen;
        return this;
    }

    public ECommerceReferrer setType(String str) {
        this.a = str;
        return this;
    }

    public String toString() {
        return Application.s("\uf630") + this.a + Application.s("\uf631") + this.f9815b + Application.s("\uf632") + this.f9816c + '}';
    }
}
