package androidx.browser.customtabs;

import android.os.Bundle;

/* loaded from: classes.dex */
public final class b {
    public final Integer a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f3050b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f3051c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f3052d;

    /* loaded from: classes.dex */
    public static final class a {
        private Integer a;

        /* renamed from: b, reason: collision with root package name */
        private Integer f3053b;

        /* renamed from: c, reason: collision with root package name */
        private Integer f3054c;

        /* renamed from: d, reason: collision with root package name */
        private Integer f3055d;

        public b a() {
            return new b(this.a, this.f3053b, this.f3054c, this.f3055d);
        }
    }

    b(Integer num, Integer num2, Integer num3, Integer num4) {
        this.a = num;
        this.f3050b = num2;
        this.f3051c = num3;
        this.f3052d = num4;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Bundle a() {
        Bundle bundle = new Bundle();
        Integer num = this.a;
        if (num != null) {
            bundle.putInt("android.support.customtabs.extra.TOOLBAR_COLOR", num.intValue());
        }
        Integer num2 = this.f3050b;
        if (num2 != null) {
            bundle.putInt("android.support.customtabs.extra.SECONDARY_TOOLBAR_COLOR", num2.intValue());
        }
        Integer num3 = this.f3051c;
        if (num3 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_COLOR", num3.intValue());
        }
        Integer num4 = this.f3052d;
        if (num4 != null) {
            bundle.putInt("androidx.browser.customtabs.extra.NAVIGATION_BAR_DIVIDER_COLOR", num4.intValue());
        }
        return bundle;
    }
}
