package io.appmetrica.analytics.impl;

import android.location.Location;

/* loaded from: classes4.dex */
public interface Ic {
    void a(Location location);

    void a(String str);

    void a(String str, String str2);

    void a(boolean z4);

    void a(boolean z4, boolean z5);

    void clearAppEnvironment();

    void putAppEnvironmentValue(String str, String str2);

    void setDataSendingEnabled(boolean z4);

    void setUserProfileID(String str);
}
