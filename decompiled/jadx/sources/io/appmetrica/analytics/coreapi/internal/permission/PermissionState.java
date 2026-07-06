package io.appmetrica.analytics.coreapi.internal.permission;

import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public class PermissionState {
    public final boolean granted;
    public final String name;

    public PermissionState(String str, boolean z4) {
        this.name = str;
        this.granted = z4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PermissionState permissionState = (PermissionState) obj;
        if (this.granted != permissionState.granted) {
            return false;
        }
        return this.name.equals(permissionState.name);
    }

    public int hashCode() {
        return (this.name.hashCode() * 31) + (this.granted ? 1 : 0);
    }

    public String toString() {
        return Application.s("\uf595") + this.name + Application.s("\uf596") + this.granted + '}';
    }
}
