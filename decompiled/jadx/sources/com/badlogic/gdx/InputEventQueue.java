package com.badlogic.gdx;

import com.badlogic.gdx.utils.IntArray;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.NumberUtils;

/* loaded from: classes.dex */
public class InputEventQueue {
    private static final int KEY_DOWN = 0;
    private static final int KEY_TYPED = 2;
    private static final int KEY_UP = 1;
    private static final int MOUSE_MOVED = 6;
    private static final int SCROLLED = 7;
    private static final int SKIP = -1;
    private static final int TOUCH_DOWN = 3;
    private static final int TOUCH_DRAGGED = 5;
    private static final int TOUCH_UP = 4;
    private long currentEventTime;
    private final IntArray queue = new IntArray();
    private final IntArray processingQueue = new IntArray();

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0011. Please report as an issue. */
    private synchronized int next(int i4, int i5) {
        try {
            IntArray intArray = this.queue;
            int[] iArr = intArray.items;
            int i6 = intArray.size;
            while (i5 < i6) {
                int i7 = iArr[i5];
                if (i7 == i4) {
                    return i5;
                }
                int i8 = i5 + 3;
                switch (i7) {
                    case -1:
                        i5 = i8 + iArr[i8];
                    case 0:
                    case 1:
                    case 2:
                        i5 += 4;
                    case 3:
                    case 4:
                        i5 += 7;
                    case 5:
                        i5 += 6;
                    case 6:
                    case 7:
                        i5 += 5;
                    default:
                        throw new RuntimeException();
                }
            }
            return -1;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void queueTime(long j2) {
        this.queue.add((int) (j2 >> 32));
        this.queue.add((int) j2);
    }

    public void drain(@Null InputProcessor inputProcessor) {
        synchronized (this) {
            try {
                if (inputProcessor == null) {
                    this.queue.clear();
                    return;
                }
                this.processingQueue.addAll(this.queue);
                this.queue.clear();
                IntArray intArray = this.processingQueue;
                int[] iArr = intArray.items;
                int i4 = intArray.size;
                int i5 = 0;
                while (i5 < i4) {
                    int i6 = iArr[i5];
                    int i7 = i5 + 3;
                    this.currentEventTime = (iArr[i5 + 1] << 32) | (iArr[i5 + 2] & 4294967295L);
                    switch (i6) {
                        case -1:
                            i5 = i7 + iArr[i7];
                            break;
                        case 0:
                            i5 += 4;
                            inputProcessor.keyDown(iArr[i7]);
                            break;
                        case 1:
                            i5 += 4;
                            inputProcessor.keyUp(iArr[i7]);
                            break;
                        case 2:
                            i5 += 4;
                            inputProcessor.keyTyped((char) iArr[i7]);
                            break;
                        case 3:
                            int i8 = iArr[i7];
                            int i9 = iArr[i5 + 4];
                            int i10 = i5 + 6;
                            int i11 = iArr[i5 + 5];
                            i5 += 7;
                            inputProcessor.touchDown(i8, i9, i11, iArr[i10]);
                            break;
                        case 4:
                            int i12 = iArr[i7];
                            int i13 = iArr[i5 + 4];
                            int i14 = i5 + 6;
                            int i15 = iArr[i5 + 5];
                            i5 += 7;
                            inputProcessor.touchUp(i12, i13, i15, iArr[i14]);
                            break;
                        case 5:
                            int i16 = iArr[i7];
                            int i17 = i5 + 5;
                            int i18 = iArr[i5 + 4];
                            i5 += 6;
                            inputProcessor.touchDragged(i16, i18, iArr[i17]);
                            break;
                        case 6:
                            int i19 = i5 + 4;
                            i5 += 5;
                            inputProcessor.mouseMoved(iArr[i7], iArr[i19]);
                            break;
                        case 7:
                            int i20 = i5 + 4;
                            i5 += 5;
                            inputProcessor.scrolled(NumberUtils.intBitsToFloat(iArr[i7]), NumberUtils.intBitsToFloat(iArr[i20]));
                            break;
                        default:
                            throw new RuntimeException();
                    }
                }
                this.processingQueue.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long getCurrentEventTime() {
        return this.currentEventTime;
    }

    public synchronized boolean keyDown(int i4, long j2) {
        this.queue.add(0);
        queueTime(j2);
        this.queue.add(i4);
        return false;
    }

    public synchronized boolean keyTyped(char c2, long j2) {
        this.queue.add(2);
        queueTime(j2);
        this.queue.add(c2);
        return false;
    }

    public synchronized boolean keyUp(int i4, long j2) {
        this.queue.add(1);
        queueTime(j2);
        this.queue.add(i4);
        return false;
    }

    public synchronized boolean mouseMoved(int i4, int i5, long j2) {
        try {
            int next = next(6, 0);
            while (next >= 0) {
                this.queue.set(next, -1);
                this.queue.set(next + 3, 2);
                next = next(6, next + 5);
            }
            this.queue.add(6);
            queueTime(j2);
            this.queue.add(i4);
            this.queue.add(i5);
        } catch (Throwable th) {
            throw th;
        }
        return false;
    }

    public synchronized boolean scrolled(float f4, float f5, long j2) {
        this.queue.add(7);
        queueTime(j2);
        this.queue.add(NumberUtils.floatToIntBits(f4));
        this.queue.add(NumberUtils.floatToIntBits(f5));
        return false;
    }

    public synchronized boolean touchDown(int i4, int i5, int i6, int i7, long j2) {
        this.queue.add(3);
        queueTime(j2);
        this.queue.add(i4);
        this.queue.add(i5);
        this.queue.add(i6);
        this.queue.add(i7);
        return false;
    }

    public synchronized boolean touchDragged(int i4, int i5, int i6, long j2) {
        try {
            int next = next(5, 0);
            while (next >= 0) {
                if (this.queue.get(next + 5) == i6) {
                    this.queue.set(next, -1);
                    this.queue.set(next + 3, 3);
                }
                next = next(5, next + 6);
            }
            this.queue.add(5);
            queueTime(j2);
            this.queue.add(i4);
            this.queue.add(i5);
            this.queue.add(i6);
        } catch (Throwable th) {
            throw th;
        }
        return false;
    }

    public synchronized boolean touchUp(int i4, int i5, int i6, int i7, long j2) {
        this.queue.add(4);
        queueTime(j2);
        this.queue.add(i4);
        this.queue.add(i5);
        this.queue.add(i6);
        this.queue.add(i7);
        return false;
    }
}
