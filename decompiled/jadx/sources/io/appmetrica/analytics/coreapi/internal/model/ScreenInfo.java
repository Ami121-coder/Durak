package io.appmetrica.analytics.coreapi.internal.model;

import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class ScreenInfo {
    private final int a;

    /* renamed from: b, reason: collision with root package name */
    private final int f9723b;

    /* renamed from: c, reason: collision with root package name */
    private final int f9724c;

    /* renamed from: d, reason: collision with root package name */
    private final float f9725d;

    public ScreenInfo(int i4, int i5, int i6, float f4) {
        this.a = i4;
        this.f9723b = i5;
        this.f9724c = i6;
        this.f9725d = f4;
    }

    public static /* synthetic */ ScreenInfo copy$default(ScreenInfo screenInfo, int i4, int i5, int i6, float f4, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i4 = screenInfo.a;
        }
        if ((i7 & 2) != 0) {
            i5 = screenInfo.f9723b;
        }
        if ((i7 & 4) != 0) {
            i6 = screenInfo.f9724c;
        }
        if ((i7 & 8) != 0) {
            f4 = screenInfo.f9725d;
        }
        return screenInfo.copy(i4, i5, i6, f4);
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.f9723b;
    }

    public final int component3() {
        return this.f9724c;
    }

    public final float component4() {
        return this.f9725d;
    }

    public final ScreenInfo copy(int i4, int i5, int i6, float f4) {
        return new ScreenInfo(i4, i5, i6, f4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScreenInfo)) {
            return false;
        }
        ScreenInfo screenInfo = (ScreenInfo) obj;
        return this.a == screenInfo.a && this.f9723b == screenInfo.f9723b && this.f9724c == screenInfo.f9724c && p.e(Float.valueOf(this.f9725d), Float.valueOf(screenInfo.f9725d));
    }

    public final int getDpi() {
        return this.f9724c;
    }

    public final int getHeight() {
        return this.f9723b;
    }

    public final float getScaleFactor() {
        return this.f9725d;
    }

    public final int getWidth() {
        return this.a;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f9725d) + ((this.f9724c + ((this.f9723b + (this.a * 31)) * 31)) * 31);
    }

    public String toString() {
        return Application.s("\uf588") + this.a + Application.s("\uf589") + this.f9723b + Application.s("\uf58a") + this.f9724c + Application.s("\uf58b") + this.f9725d + ')';
    }
}
