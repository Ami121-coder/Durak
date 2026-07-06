package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public abstract class Nn {
    public static final SparseArray a;

    static {
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        sparseArray.put(0, Application.s("\uf8df"));
        sparseArray.put(1, Application.s("\uf8e0"));
        sparseArray.put(2, Application.s("\uf8e1"));
    }
}
