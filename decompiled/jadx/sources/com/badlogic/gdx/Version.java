package com.badlogic.gdx;

import com.badlogic.gdx.utils.GdxRuntimeException;

/* loaded from: classes.dex */
public class Version {
    public static final int MAJOR;
    public static final int MINOR;
    public static final int REVISION;
    public static final String VERSION = com.google.android.play.core.common.Application.s("Ж");

    static {
        try {
            String[] split = com.google.android.play.core.common.Application.s("Ж").split(com.google.android.play.core.common.Application.s("З"));
            int i4 = 0;
            MAJOR = split.length < 1 ? 0 : Integer.valueOf(split[0]).intValue();
            MINOR = split.length < 2 ? 0 : Integer.valueOf(split[1]).intValue();
            if (split.length >= 3) {
                i4 = Integer.valueOf(split[2]).intValue();
            }
            REVISION = i4;
        } catch (Throwable th) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("И") + VERSION, th);
        }
    }

    public static boolean isHigher(int i4, int i5, int i6) {
        return isHigherEqual(i4, i5, i6 + 1);
    }

    public static boolean isHigherEqual(int i4, int i5, int i6) {
        int i7 = MAJOR;
        if (i7 != i4) {
            return i7 > i4;
        }
        int i8 = MINOR;
        return i8 != i5 ? i8 > i5 : REVISION >= i6;
    }

    public static boolean isLower(int i4, int i5, int i6) {
        return isLowerEqual(i4, i5, i6 - 1);
    }

    public static boolean isLowerEqual(int i4, int i5, int i6) {
        int i7 = MAJOR;
        if (i7 != i4) {
            return i7 < i4;
        }
        int i8 = MINOR;
        return i8 != i5 ? i8 < i5 : REVISION <= i6;
    }
}
