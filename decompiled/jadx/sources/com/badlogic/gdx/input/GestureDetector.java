package com.badlogic.gdx.input;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.gdx.utils.Timer;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class GestureDetector extends InputAdapter {
    private boolean inTapRectangle;
    private final Vector2 initialPointer1;
    private final Vector2 initialPointer2;
    private int lastTapButton;
    private int lastTapPointer;
    private long lastTapTime;
    private float lastTapX;
    private float lastTapY;
    final GestureListener listener;
    boolean longPressFired;
    private float longPressSeconds;
    private final Timer.Task longPressTask;
    private long maxFlingDelay;
    private boolean panning;
    private boolean pinching;
    Vector2 pointer1;
    private final Vector2 pointer2;
    private int tapCount;
    private long tapCountInterval;
    private float tapRectangleCenterX;
    private float tapRectangleCenterY;
    private float tapRectangleHeight;
    private float tapRectangleWidth;
    private long touchDownTime;
    private final VelocityTracker tracker;

    /* loaded from: classes.dex */
    public static class GestureAdapter implements GestureListener {
        @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
        public boolean fling(float f4, float f5, int i4) {
            return false;
        }

        @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
        public boolean longPress(float f4, float f5) {
            return false;
        }

        @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
        public boolean pan(float f4, float f5, float f6, float f7) {
            return false;
        }

        @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
        public boolean panStop(float f4, float f5, int i4, int i5) {
            return false;
        }

        @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
        public boolean pinch(Vector2 vector2, Vector2 vector22, Vector2 vector23, Vector2 vector24) {
            return false;
        }

        @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
        public void pinchStop() {
        }

        @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
        public boolean tap(float f4, float f5, int i4, int i5) {
            return false;
        }

        @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
        public boolean touchDown(float f4, float f5, int i4, int i5) {
            return false;
        }

        @Override // com.badlogic.gdx.input.GestureDetector.GestureListener
        public boolean zoom(float f4, float f5) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public interface GestureListener {
        boolean fling(float f4, float f5, int i4);

        boolean longPress(float f4, float f5);

        boolean pan(float f4, float f5, float f6, float f7);

        boolean panStop(float f4, float f5, int i4, int i5);

        boolean pinch(Vector2 vector2, Vector2 vector22, Vector2 vector23, Vector2 vector24);

        void pinchStop();

        boolean tap(float f4, float f5, int i4, int i5);

        boolean touchDown(float f4, float f5, int i4, int i5);

        boolean zoom(float f4, float f5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class VelocityTracker {
        float deltaX;
        float deltaY;
        long lastTime;
        float lastX;
        float lastY;
        int numSamples;
        int sampleSize = 10;
        float[] meanX = new float[10];
        float[] meanY = new float[10];
        long[] meanTime = new long[10];

        VelocityTracker() {
        }

        private float getAverage(float[] fArr, int i4) {
            int min = Math.min(this.sampleSize, i4);
            float f4 = 0.0f;
            for (int i5 = 0; i5 < min; i5++) {
                f4 += fArr[i5];
            }
            return f4 / min;
        }

        private long getAverage(long[] jArr, int i4) {
            int min = Math.min(this.sampleSize, i4);
            long j2 = 0;
            for (int i5 = 0; i5 < min; i5++) {
                j2 += jArr[i5];
            }
            if (min == 0) {
                return 0L;
            }
            return j2 / min;
        }

        private float getSum(float[] fArr, int i4) {
            int min = Math.min(this.sampleSize, i4);
            float f4 = 0.0f;
            for (int i5 = 0; i5 < min; i5++) {
                f4 += fArr[i5];
            }
            if (min == 0) {
                return 0.0f;
            }
            return f4;
        }

        public float getVelocityX() {
            float average = getAverage(this.meanX, this.numSamples);
            float average2 = ((float) getAverage(this.meanTime, this.numSamples)) / 1.0E9f;
            if (average2 == 0.0f) {
                return 0.0f;
            }
            return average / average2;
        }

        public float getVelocityY() {
            float average = getAverage(this.meanY, this.numSamples);
            float average2 = ((float) getAverage(this.meanTime, this.numSamples)) / 1.0E9f;
            if (average2 == 0.0f) {
                return 0.0f;
            }
            return average / average2;
        }

        public void start(float f4, float f5, long j2) {
            this.lastX = f4;
            this.lastY = f5;
            this.deltaX = 0.0f;
            this.deltaY = 0.0f;
            this.numSamples = 0;
            for (int i4 = 0; i4 < this.sampleSize; i4++) {
                this.meanX[i4] = 0.0f;
                this.meanY[i4] = 0.0f;
                this.meanTime[i4] = 0;
            }
            this.lastTime = j2;
        }

        public void update(float f4, float f5, long j2) {
            float f6 = f4 - this.lastX;
            this.deltaX = f6;
            float f7 = f5 - this.lastY;
            this.deltaY = f7;
            this.lastX = f4;
            this.lastY = f5;
            long j4 = j2 - this.lastTime;
            this.lastTime = j2;
            int i4 = this.numSamples;
            int i5 = i4 % this.sampleSize;
            this.meanX[i5] = f6;
            this.meanY[i5] = f7;
            this.meanTime[i5] = j4;
            this.numSamples = i4 + 1;
        }
    }

    public GestureDetector(float f4, float f5, float f6, float f7, float f8, GestureListener gestureListener) {
        this.tracker = new VelocityTracker();
        this.pointer1 = new Vector2();
        this.pointer2 = new Vector2();
        this.initialPointer1 = new Vector2();
        this.initialPointer2 = new Vector2();
        this.longPressTask = new Timer.Task() { // from class: com.badlogic.gdx.input.GestureDetector.1
            @Override // com.badlogic.gdx.utils.Timer.Task, java.lang.Runnable
            public void run() {
                GestureDetector gestureDetector = GestureDetector.this;
                if (gestureDetector.longPressFired) {
                    return;
                }
                GestureListener gestureListener2 = gestureDetector.listener;
                Vector2 vector2 = gestureDetector.pointer1;
                gestureDetector.longPressFired = gestureListener2.longPress(vector2.f8838x, vector2.f8839y);
            }
        };
        if (gestureListener == null) {
            throw new IllegalArgumentException(Application.s("࣠"));
        }
        this.tapRectangleWidth = f4;
        this.tapRectangleHeight = f5;
        this.tapCountInterval = f6 * 1.0E9f;
        this.longPressSeconds = f7;
        this.maxFlingDelay = f8 * 1.0E9f;
        this.listener = gestureListener;
    }

    public GestureDetector(float f4, float f5, float f6, float f7, GestureListener gestureListener) {
        this(f4, f4, f5, f6, f7, gestureListener);
    }

    public GestureDetector(GestureListener gestureListener) {
        this(20.0f, 0.4f, 1.1f, 2.1474836E9f, gestureListener);
    }

    private boolean isWithinTapRectangle(float f4, float f5, float f6, float f7) {
        return Math.abs(f4 - f6) < this.tapRectangleWidth && Math.abs(f5 - f7) < this.tapRectangleHeight;
    }

    public void cancel() {
        this.longPressTask.cancel();
        this.longPressFired = true;
    }

    public void invalidateTapSquare() {
        this.inTapRectangle = false;
    }

    public boolean isLongPressed() {
        return isLongPressed(this.longPressSeconds);
    }

    public boolean isLongPressed(float f4) {
        return this.touchDownTime != 0 && TimeUtils.nanoTime() - this.touchDownTime > ((long) (f4 * 1.0E9f));
    }

    public boolean isPanning() {
        return this.panning;
    }

    public void reset() {
        this.longPressTask.cancel();
        this.touchDownTime = 0L;
        this.panning = false;
        this.inTapRectangle = false;
        this.tracker.lastTime = 0L;
    }

    public void setLongPressSeconds(float f4) {
        this.longPressSeconds = f4;
    }

    public void setMaxFlingDelay(long j2) {
        this.maxFlingDelay = j2;
    }

    public void setTapCountInterval(float f4) {
        this.tapCountInterval = f4 * 1.0E9f;
    }

    public void setTapRectangleSize(float f4, float f5) {
        this.tapRectangleWidth = f4;
        this.tapRectangleHeight = f5;
    }

    public void setTapSquareSize(float f4) {
        setTapRectangleSize(f4, f4);
    }

    @Override // com.badlogic.gdx.InputAdapter, com.badlogic.gdx.InputProcessor
    public boolean touchCancelled(int i4, int i5, int i6, int i7) {
        cancel();
        return super.touchCancelled(i4, i5, i6, i7);
    }

    public boolean touchDown(float f4, float f5, int i4, int i5) {
        if (i4 > 1) {
            return false;
        }
        if (i4 == 0) {
            this.pointer1.set(f4, f5);
            long currentEventTime = Gdx.input.getCurrentEventTime();
            this.touchDownTime = currentEventTime;
            this.tracker.start(f4, f5, currentEventTime);
            if (Gdx.input.isTouched(1)) {
                this.inTapRectangle = false;
                this.pinching = true;
                this.initialPointer1.set(this.pointer1);
                this.initialPointer2.set(this.pointer2);
                this.longPressTask.cancel();
            } else {
                this.inTapRectangle = true;
                this.pinching = false;
                this.longPressFired = false;
                this.tapRectangleCenterX = f4;
                this.tapRectangleCenterY = f5;
                if (!this.longPressTask.isScheduled()) {
                    Timer.schedule(this.longPressTask, this.longPressSeconds);
                }
            }
        } else {
            this.pointer2.set(f4, f5);
            this.inTapRectangle = false;
            this.pinching = true;
            this.initialPointer1.set(this.pointer1);
            this.initialPointer2.set(this.pointer2);
            this.longPressTask.cancel();
        }
        return this.listener.touchDown(f4, f5, i4, i5);
    }

    @Override // com.badlogic.gdx.InputAdapter, com.badlogic.gdx.InputProcessor
    public boolean touchDown(int i4, int i5, int i6, int i7) {
        return touchDown(i4, i5, i6, i7);
    }

    public boolean touchDragged(float f4, float f5, int i4) {
        if (i4 > 1 || this.longPressFired) {
            return false;
        }
        if (i4 == 0) {
            this.pointer1.set(f4, f5);
        } else {
            this.pointer2.set(f4, f5);
        }
        if (this.pinching) {
            return this.listener.zoom(this.initialPointer1.dst(this.initialPointer2), this.pointer1.dst(this.pointer2)) || this.listener.pinch(this.initialPointer1, this.initialPointer2, this.pointer1, this.pointer2);
        }
        this.tracker.update(f4, f5, Gdx.input.getCurrentEventTime());
        if (this.inTapRectangle && !isWithinTapRectangle(f4, f5, this.tapRectangleCenterX, this.tapRectangleCenterY)) {
            this.longPressTask.cancel();
            this.inTapRectangle = false;
        }
        if (this.inTapRectangle) {
            return false;
        }
        this.panning = true;
        GestureListener gestureListener = this.listener;
        VelocityTracker velocityTracker = this.tracker;
        return gestureListener.pan(f4, f5, velocityTracker.deltaX, velocityTracker.deltaY);
    }

    @Override // com.badlogic.gdx.InputAdapter, com.badlogic.gdx.InputProcessor
    public boolean touchDragged(int i4, int i5, int i6) {
        return touchDragged(i4, i5, i6);
    }

    public boolean touchUp(float f4, float f5, int i4, int i5) {
        if (i4 > 1) {
            return false;
        }
        if (this.inTapRectangle && !isWithinTapRectangle(f4, f5, this.tapRectangleCenterX, this.tapRectangleCenterY)) {
            this.inTapRectangle = false;
        }
        boolean z4 = this.panning;
        this.panning = false;
        this.longPressTask.cancel();
        if (this.longPressFired) {
            return false;
        }
        if (this.inTapRectangle) {
            if (this.lastTapButton != i5 || this.lastTapPointer != i4 || TimeUtils.nanoTime() - this.lastTapTime > this.tapCountInterval || !isWithinTapRectangle(f4, f5, this.lastTapX, this.lastTapY)) {
                this.tapCount = 0;
            }
            this.tapCount++;
            this.lastTapTime = TimeUtils.nanoTime();
            this.lastTapX = f4;
            this.lastTapY = f5;
            this.lastTapButton = i5;
            this.lastTapPointer = i4;
            this.touchDownTime = 0L;
            return this.listener.tap(f4, f5, this.tapCount, i5);
        }
        if (!this.pinching) {
            boolean panStop = (!z4 || this.panning) ? false : this.listener.panStop(f4, f5, i4, i5);
            long currentEventTime = Gdx.input.getCurrentEventTime();
            if (currentEventTime - this.touchDownTime <= this.maxFlingDelay) {
                this.tracker.update(f4, f5, currentEventTime);
                panStop = this.listener.fling(this.tracker.getVelocityX(), this.tracker.getVelocityY(), i5) || panStop;
            }
            this.touchDownTime = 0L;
            return panStop;
        }
        this.pinching = false;
        this.listener.pinchStop();
        this.panning = true;
        if (i4 == 0) {
            VelocityTracker velocityTracker = this.tracker;
            Vector2 vector2 = this.pointer2;
            velocityTracker.start(vector2.f8838x, vector2.f8839y, Gdx.input.getCurrentEventTime());
        } else {
            VelocityTracker velocityTracker2 = this.tracker;
            Vector2 vector22 = this.pointer1;
            velocityTracker2.start(vector22.f8838x, vector22.f8839y, Gdx.input.getCurrentEventTime());
        }
        return false;
    }

    @Override // com.badlogic.gdx.InputAdapter, com.badlogic.gdx.InputProcessor
    public boolean touchUp(int i4, int i5, int i6, int i7) {
        return touchUp(i4, i5, i6, i7);
    }
}
