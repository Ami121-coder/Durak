package com.badlogic.gdx.backends.android;

import android.content.Context;
import android.view.MotionEvent;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.android.DefaultAndroidInput;
import com.google.android.play.core.common.Application;
import java.util.Arrays;

/* loaded from: classes.dex */
public class AndroidTouchHandler {
    private void logAction(int i4, int i5) {
        String str;
        if (i4 == 0) {
            str = Application.s("ӥ");
        } else if (i4 == 5) {
            str = Application.s("Ӧ");
        } else if (i4 == 1) {
            str = Application.s("ӧ");
        } else if (i4 == 6) {
            str = Application.s("Ө");
        } else if (i4 == 4) {
            str = Application.s("ө");
        } else if (i4 == 3) {
            str = Application.s("Ӫ");
        } else if (i4 == 2) {
            str = Application.s("ӫ");
        } else {
            str = Application.s("Ӭ") + i4 + Application.s("ӭ");
        }
        Gdx.app.log(Application.s("Ӱ"), Application.s("Ӯ") + str + Application.s("ӯ") + i5);
    }

    private void postTouchEvent(DefaultAndroidInput defaultAndroidInput, int i4, int i5, int i6, int i7, int i8, long j2) {
        DefaultAndroidInput.TouchEvent obtain = defaultAndroidInput.usedTouchEvents.obtain();
        obtain.timeStamp = j2;
        obtain.pointer = i7;
        obtain.f8769x = i5;
        obtain.f8770y = i6;
        obtain.type = i4;
        obtain.button = i8;
        defaultAndroidInput.touchEvents.add(obtain);
    }

    private int toGdxButton(int i4) {
        if (i4 == 0 || i4 == 1) {
            return 0;
        }
        if (i4 == 2) {
            return 1;
        }
        if (i4 == 4) {
            return 2;
        }
        if (i4 == 8) {
            return 3;
        }
        return i4 == 16 ? 4 : -1;
    }

    public void onTouch(MotionEvent motionEvent, DefaultAndroidInput defaultAndroidInput) {
        int i4;
        int i5;
        int i6;
        boolean z4;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int action = motionEvent.getAction() & 255;
        int action2 = (motionEvent.getAction() & 65280) >> 8;
        int pointerId = motionEvent.getPointerId(action2);
        long nanoTime = System.nanoTime();
        synchronized (defaultAndroidInput) {
            int i12 = 20;
            try {
                switch (action) {
                    case 0:
                    case 5:
                        int freePointerIndex = defaultAndroidInput.getFreePointerIndex();
                        if (freePointerIndex < 20) {
                            defaultAndroidInput.realId[freePointerIndex] = pointerId;
                            int x4 = (int) motionEvent.getX(action2);
                            int y4 = (int) motionEvent.getY(action2);
                            int gdxButton = toGdxButton(motionEvent.getButtonState());
                            if (gdxButton != -1) {
                                i4 = gdxButton;
                                i5 = x4;
                                i6 = y4;
                                postTouchEvent(defaultAndroidInput, 0, x4, y4, freePointerIndex, i4, nanoTime);
                            } else {
                                i4 = gdxButton;
                                i5 = x4;
                                i6 = y4;
                            }
                            defaultAndroidInput.touchX[freePointerIndex] = i5;
                            defaultAndroidInput.touchY[freePointerIndex] = i6;
                            defaultAndroidInput.deltaX[freePointerIndex] = 0;
                            defaultAndroidInput.deltaY[freePointerIndex] = 0;
                            int i13 = i4;
                            defaultAndroidInput.touched[freePointerIndex] = i13 != -1;
                            defaultAndroidInput.button[freePointerIndex] = i13;
                            defaultAndroidInput.pressure[freePointerIndex] = motionEvent.getPressure(action2);
                            break;
                        } else {
                            break;
                        }
                    case 1:
                    case 3:
                    case 4:
                    case 6:
                        int lookUpPointerIndex = defaultAndroidInput.lookUpPointerIndex(pointerId);
                        if (lookUpPointerIndex != -1 && lookUpPointerIndex < 20) {
                            defaultAndroidInput.realId[lookUpPointerIndex] = -1;
                            int x5 = (int) motionEvent.getX(action2);
                            int y5 = (int) motionEvent.getY(action2);
                            int i14 = defaultAndroidInput.button[lookUpPointerIndex];
                            if (i14 == -1) {
                                z4 = false;
                                i7 = x5;
                            } else if (action == 3) {
                                z4 = false;
                                i7 = x5;
                                postTouchEvent(defaultAndroidInput, 5, x5, y5, lookUpPointerIndex, i14, nanoTime);
                            } else {
                                z4 = false;
                                i7 = x5;
                                postTouchEvent(defaultAndroidInput, 1, i7, y5, lookUpPointerIndex, i14, nanoTime);
                            }
                            defaultAndroidInput.touchX[lookUpPointerIndex] = i7;
                            defaultAndroidInput.touchY[lookUpPointerIndex] = y5;
                            defaultAndroidInput.deltaX[lookUpPointerIndex] = z4 ? 1 : 0;
                            defaultAndroidInput.deltaY[lookUpPointerIndex] = z4 ? 1 : 0;
                            defaultAndroidInput.touched[lookUpPointerIndex] = z4;
                            defaultAndroidInput.button[lookUpPointerIndex] = z4 ? 1 : 0;
                            defaultAndroidInput.pressure[lookUpPointerIndex] = 0.0f;
                            if (action == 3) {
                                Arrays.fill(defaultAndroidInput.realId, -1);
                                Arrays.fill(defaultAndroidInput.touched, z4);
                                break;
                            }
                        }
                        break;
                    case 2:
                        int pointerCount = motionEvent.getPointerCount();
                        int i15 = 0;
                        while (i15 < pointerCount) {
                            int pointerId2 = motionEvent.getPointerId(i15);
                            int x6 = (int) motionEvent.getX(i15);
                            int y7 = (int) motionEvent.getY(i15);
                            int lookUpPointerIndex2 = defaultAndroidInput.lookUpPointerIndex(pointerId2);
                            if (lookUpPointerIndex2 == -1) {
                                i10 = i15;
                            } else if (lookUpPointerIndex2 >= i12) {
                                break;
                            } else {
                                int i16 = defaultAndroidInput.button[lookUpPointerIndex2];
                                if (i16 != -1) {
                                    i8 = lookUpPointerIndex2;
                                    i9 = y7;
                                    i10 = i15;
                                    i11 = x6;
                                    postTouchEvent(defaultAndroidInput, 2, x6, y7, lookUpPointerIndex2, i16, nanoTime);
                                } else {
                                    i8 = lookUpPointerIndex2;
                                    i9 = y7;
                                    i10 = i15;
                                    i11 = x6;
                                    postTouchEvent(defaultAndroidInput, 4, i11, i9, lookUpPointerIndex2, 0, nanoTime);
                                }
                                int[] iArr = defaultAndroidInput.deltaX;
                                int[] iArr2 = defaultAndroidInput.touchX;
                                iArr[i8] = i11 - iArr2[i8];
                                int[] iArr3 = defaultAndroidInput.deltaY;
                                int[] iArr4 = defaultAndroidInput.touchY;
                                iArr3[i8] = i9 - iArr4[i8];
                                iArr2[i8] = i11;
                                iArr4[i8] = i9;
                                defaultAndroidInput.pressure[i8] = motionEvent.getPressure(i10);
                            }
                            i15 = i10 + 1;
                            i12 = 20;
                        }
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Gdx.app.getGraphics().requestRendering();
    }

    public boolean supportsMultitouch(Context context) {
        return context.getPackageManager().hasSystemFeature(Application.s("ӱ"));
    }
}
