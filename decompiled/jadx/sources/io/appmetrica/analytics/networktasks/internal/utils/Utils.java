package io.appmetrica.analytics.networktasks.internal.utils;

/* loaded from: classes4.dex */
public final class Utils {
    public static final Utils INSTANCE = new Utils();

    private Utils() {
    }

    public static final boolean isBadRequest(int i4) {
        return i4 == 400;
    }
}
