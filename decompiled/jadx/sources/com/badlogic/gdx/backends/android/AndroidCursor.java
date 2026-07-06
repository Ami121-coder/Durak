package com.badlogic.gdx.backends.android;

import android.os.Build;
import android.view.PointerIcon;
import android.view.View;
import com.badlogic.gdx.graphics.Cursor;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.AppMetricaDefaultValues;

/* loaded from: classes.dex */
public class AndroidCursor implements Cursor {

    /* renamed from: com.badlogic.gdx.backends.android.AndroidCursor$1, reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor;

        static {
            int[] iArr = new int[Cursor.SystemCursor.values().length];
            $SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor = iArr;
            try {
                iArr[Cursor.SystemCursor.Arrow.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor[Cursor.SystemCursor.Ibeam.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor[Cursor.SystemCursor.Crosshair.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor[Cursor.SystemCursor.Hand.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor[Cursor.SystemCursor.HorizontalResize.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor[Cursor.SystemCursor.VerticalResize.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor[Cursor.SystemCursor.NWSEResize.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor[Cursor.SystemCursor.NESWResize.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor[Cursor.SystemCursor.AllResize.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor[Cursor.SystemCursor.NotAllowed.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor[Cursor.SystemCursor.None.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void setSystemCursor(View view, Cursor.SystemCursor systemCursor) {
        int i4;
        PointerIcon systemIcon;
        if (Build.VERSION.SDK_INT >= 24) {
            switch (AnonymousClass1.$SwitchMap$com$badlogic$gdx$graphics$Cursor$SystemCursor[systemCursor.ordinal()]) {
                case 1:
                    i4 = AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT;
                    break;
                case 2:
                    i4 = 1008;
                    break;
                case 3:
                    i4 = 1007;
                    break;
                case 4:
                    i4 = 1002;
                    break;
                case 5:
                    i4 = 1014;
                    break;
                case 6:
                    i4 = 1015;
                    break;
                case 7:
                    i4 = 1017;
                    break;
                case 8:
                    i4 = 1016;
                    break;
                case 9:
                    i4 = 1013;
                    break;
                case 10:
                    i4 = 1012;
                    break;
                case 11:
                    i4 = 0;
                    break;
                default:
                    throw new GdxRuntimeException(Application.s("ј") + systemCursor);
            }
            systemIcon = PointerIcon.getSystemIcon(view.getContext(), i4);
            view.setPointerIcon(systemIcon);
        }
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
    }
}
