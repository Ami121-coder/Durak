package io.appmetrica.analytics.impl;

import kotlin.NoWhenBranchMatchedException;

/* renamed from: io.appmetrica.analytics.impl.me, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0480me {
    public final int a = -1;

    /* renamed from: b, reason: collision with root package name */
    public final int f11665b = 0;

    /* renamed from: c, reason: collision with root package name */
    public final int f11666c = 1;

    public final int a(Boolean bool) {
        if (bool == null) {
            return this.a;
        }
        if (kotlin.jvm.internal.p.e(bool, Boolean.FALSE)) {
            return this.f11665b;
        }
        if (kotlin.jvm.internal.p.e(bool, Boolean.TRUE)) {
            return this.f11666c;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final Boolean a(int i4) {
        if (i4 == this.f11665b) {
            return Boolean.FALSE;
        }
        if (i4 == this.f11666c) {
            return Boolean.TRUE;
        }
        return null;
    }
}
