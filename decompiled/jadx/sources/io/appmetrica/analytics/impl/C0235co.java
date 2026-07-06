package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.co, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0235co {

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f11097c = {0, 1, 2, 3};
    public final SparseArray a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public int f11098b = 0;

    public C0235co(int[] iArr) {
        for (int i4 : iArr) {
            this.a.put(i4, new HashMap());
        }
    }
}
