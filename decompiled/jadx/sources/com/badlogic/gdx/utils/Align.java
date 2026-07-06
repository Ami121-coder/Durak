package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class Align {
    public static final int bottom = 4;
    public static final int bottomLeft = 12;
    public static final int bottomRight = 20;
    public static final int center = 1;
    public static final int left = 8;
    public static final int right = 16;
    public static final int top = 2;
    public static final int topLeft = 10;
    public static final int topRight = 18;

    public static final boolean isBottom(int i4) {
        return (i4 & 4) != 0;
    }

    public static final boolean isCenterHorizontal(int i4) {
        return (i4 & 8) == 0 && (i4 & 16) == 0;
    }

    public static final boolean isCenterVertical(int i4) {
        return (i4 & 2) == 0 && (i4 & 4) == 0;
    }

    public static final boolean isLeft(int i4) {
        return (i4 & 8) != 0;
    }

    public static final boolean isRight(int i4) {
        return (i4 & 16) != 0;
    }

    public static final boolean isTop(int i4) {
        return (i4 & 2) != 0;
    }

    public static String toString(int i4) {
        StringBuilder stringBuilder = new StringBuilder(13);
        if ((i4 & 2) != 0) {
            stringBuilder.append(Application.s("ಙ"));
        } else if ((i4 & 4) != 0) {
            stringBuilder.append(Application.s("ಚ"));
        } else {
            stringBuilder.append(Application.s("ಛ"));
        }
        if ((i4 & 8) != 0) {
            stringBuilder.append(Application.s("ಜ"));
        } else if ((i4 & 16) != 0) {
            stringBuilder.append(Application.s("ಝ"));
        } else {
            stringBuilder.append(Application.s("ಞ"));
        }
        return stringBuilder.toString();
    }
}
