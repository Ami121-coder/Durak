package io.appmetrica.analytics;

import com.google.android.play.core.common.Application;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class StartupParamsItem {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final StartupParamsItemStatus f9554b;

    /* renamed from: c, reason: collision with root package name */
    private final String f9555c;

    public StartupParamsItem(String str, StartupParamsItemStatus startupParamsItemStatus, String str2) {
        this.a = str;
        this.f9554b = startupParamsItemStatus;
        this.f9555c = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StartupParamsItem.class != obj.getClass()) {
            return false;
        }
        StartupParamsItem startupParamsItem = (StartupParamsItem) obj;
        return Objects.equals(this.a, startupParamsItem.a) && this.f9554b == startupParamsItem.f9554b && Objects.equals(this.f9555c, startupParamsItem.f9555c);
    }

    public String getErrorDetails() {
        return this.f9555c;
    }

    public String getId() {
        return this.a;
    }

    public StartupParamsItemStatus getStatus() {
        return this.f9554b;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.f9554b, this.f9555c);
    }

    public String toString() {
        return Application.s("\uf49e") + this.a + Application.s("\uf49f") + this.f9554b + Application.s("\uf4a0") + this.f9555c + Application.s("\uf4a1");
    }
}
