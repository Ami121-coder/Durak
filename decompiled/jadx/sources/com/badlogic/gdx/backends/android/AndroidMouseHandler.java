package com.badlogic.gdx.backends.android;

import android.view.MotionEvent;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.android.DefaultAndroidInput;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class AndroidMouseHandler {
    private int deltaX = 0;
    private int deltaY = 0;

    private void logAction(int i4) {
        String str;
        if (i4 == 9) {
            str = Application.s("Ӛ");
        } else if (i4 == 7) {
            str = Application.s("ӛ");
        } else if (i4 == 10) {
            str = Application.s("Ӝ");
        } else if (i4 == 8) {
            str = Application.s("ӝ");
        } else {
            str = Application.s("Ӟ") + i4 + Application.s("ӟ");
        }
        Gdx.app.log(Application.s("ӡ"), Application.s("Ӡ") + str);
    }

    private void postTouchEvent(DefaultAndroidInput defaultAndroidInput, int i4, int i5, int i6, int i7, int i8, long j2) {
        DefaultAndroidInput.TouchEvent obtain = defaultAndroidInput.usedTouchEvents.obtain();
        obtain.timeStamp = j2;
        obtain.f8769x = i5;
        obtain.f8770y = i6;
        obtain.type = i4;
        obtain.scrollAmountX = i7;
        obtain.scrollAmountY = i8;
        defaultAndroidInput.touchEvents.add(obtain);
    }

    public boolean onGenericMotion(MotionEvent motionEvent, DefaultAndroidInput defaultAndroidInput) {
        if ((motionEvent.getSource() & 2) == 0) {
            return false;
        }
        int action = motionEvent.getAction() & 255;
        long nanoTime = System.nanoTime();
        synchronized (defaultAndroidInput) {
            try {
                if (action == 7) {
                    int x4 = (int) motionEvent.getX();
                    int y4 = (int) motionEvent.getY();
                    if (x4 != this.deltaX || y4 != this.deltaY) {
                        postTouchEvent(defaultAndroidInput, 4, x4, y4, 0, 0, nanoTime);
                        this.deltaX = x4;
                        this.deltaY = y4;
                    }
                } else if (action == 8) {
                    postTouchEvent(defaultAndroidInput, 3, 0, 0, (int) (-Math.signum(motionEvent.getAxisValue(10))), (int) (-Math.signum(motionEvent.getAxisValue(9))), nanoTime);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Gdx.app.getGraphics().requestRendering();
        return true;
    }
}
