package io.appmetrica.analytics.idsync.impl;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class A {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4};

    public static /* synthetic */ int a(int i4) {
        if (i4 != 0) {
            return i4 - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] b(int i4) {
        int[] iArr = new int[i4];
        System.arraycopy(a, 0, iArr, 0, i4);
        return iArr;
    }
}
