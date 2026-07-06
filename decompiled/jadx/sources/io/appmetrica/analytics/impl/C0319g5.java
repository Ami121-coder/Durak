package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy;

/* renamed from: io.appmetrica.analytics.impl.g5, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0319g5 implements IExecutionPolicy {
    public final IExecutionPolicy[] a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11326b;

    public C0319g5(IExecutionPolicy... iExecutionPolicyArr) {
        this.a = iExecutionPolicyArr;
        this.f11326b = Application.s("ﮑ") + a7.j.Z(iExecutionPolicyArr, Application.s("ﮒ"), (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, C0293f5.a, 30, (Object) null) + '}';
    }

    @Override // io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy
    public final boolean canBeExecuted() {
        IExecutionPolicy iExecutionPolicy;
        IExecutionPolicy[] iExecutionPolicyArr = this.a;
        if (iExecutionPolicyArr.length == 0) {
            return false;
        }
        int length = iExecutionPolicyArr.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length) {
                iExecutionPolicy = null;
                break;
            }
            iExecutionPolicy = iExecutionPolicyArr[i4];
            if (!iExecutionPolicy.canBeExecuted()) {
                break;
            }
            i4++;
        }
        return iExecutionPolicy == null;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy
    public final String description() {
        return this.f11326b;
    }
}
