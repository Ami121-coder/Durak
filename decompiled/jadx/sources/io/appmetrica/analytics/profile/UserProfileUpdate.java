package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.Cdo;

/* loaded from: classes4.dex */
public class UserProfileUpdate<T extends Cdo> {
    private final Cdo a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public UserProfileUpdate(Cdo cdo) {
        this.a = cdo;
    }

    public T getUserProfileUpdatePatcher() {
        return (T) this.a;
    }
}
