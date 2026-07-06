package io.appmetrica.analytics.coreutils.internal.permission;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;

/* loaded from: classes4.dex */
public final class SinglePermissionStrategy implements PermissionResolutionStrategy {
    private final PermissionExtractor a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9774b;

    public SinglePermissionStrategy(PermissionExtractor permissionExtractor, String str) {
        this.a = permissionExtractor;
        this.f9774b = str;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy
    public boolean hasNecessaryPermissions(Context context) {
        return this.a.hasPermission(context, this.f9774b);
    }
}
