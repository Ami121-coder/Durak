package io.appmetrica.analytics.coreutils.internal.permission;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy;
import io.appmetrica.analytics.coreapi.internal.system.PermissionExtractor;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class MultiplePermissionBaseStrategy implements PermissionResolutionStrategy {
    private final PermissionExtractor a;

    /* renamed from: b, reason: collision with root package name */
    private final List f9773b;

    public MultiplePermissionBaseStrategy(PermissionExtractor permissionExtractor, List<String> list) {
        this.a = permissionExtractor;
        this.f9773b = list;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.permission.PermissionResolutionStrategy
    public boolean hasNecessaryPermissions(Context context) {
        return this.f9773b.isEmpty() || hasNecessaryPermissions(context, this.a, this.f9773b);
    }

    public abstract boolean hasNecessaryPermissions(Context context, PermissionExtractor permissionExtractor, List<String> list);
}
