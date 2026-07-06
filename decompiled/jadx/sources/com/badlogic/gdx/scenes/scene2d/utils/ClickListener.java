package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.TimeUtils;

/* loaded from: classes.dex */
public class ClickListener extends InputListener {
    public static float visualPressedDuration = 0.1f;
    private int button;
    private boolean cancelled;
    private long lastTapTime;
    private boolean over;
    private boolean pressed;
    private int tapCount;
    private long visualPressedTime;
    private float tapSquareSize = 14.0f;
    private float touchDownX = -1.0f;
    private float touchDownY = -1.0f;
    private int pressedPointer = -1;
    private int pressedButton = -1;
    private long tapCountInterval = 400000000;

    public ClickListener() {
    }

    public ClickListener(int i4) {
        this.button = i4;
    }

    public void cancel() {
        if (this.pressedPointer == -1) {
            return;
        }
        this.cancelled = true;
        this.pressed = false;
    }

    public void clicked(InputEvent inputEvent, float f4, float f5) {
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void enter(InputEvent inputEvent, float f4, float f5, int i4, @Null Actor actor) {
        if (i4 != -1 || this.cancelled) {
            return;
        }
        this.over = true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void exit(InputEvent inputEvent, float f4, float f5, int i4, @Null Actor actor) {
        if (i4 != -1 || this.cancelled) {
            return;
        }
        this.over = false;
    }

    public int getButton() {
        return this.button;
    }

    public int getPressedButton() {
        return this.pressedButton;
    }

    public int getPressedPointer() {
        return this.pressedPointer;
    }

    public int getTapCount() {
        return this.tapCount;
    }

    public float getTapSquareSize() {
        return this.tapSquareSize;
    }

    public float getTouchDownX() {
        return this.touchDownX;
    }

    public float getTouchDownY() {
        return this.touchDownY;
    }

    public boolean inTapSquare() {
        return this.touchDownX != -1.0f;
    }

    public boolean inTapSquare(float f4, float f5) {
        float f6 = this.touchDownX;
        return !(f6 == -1.0f && this.touchDownY == -1.0f) && Math.abs(f4 - f6) < this.tapSquareSize && Math.abs(f5 - this.touchDownY) < this.tapSquareSize;
    }

    public void invalidateTapSquare() {
        this.touchDownX = -1.0f;
        this.touchDownY = -1.0f;
    }

    public boolean isOver() {
        return this.over || this.pressed;
    }

    public boolean isOver(Actor actor, float f4, float f5) {
        Actor hit = actor.hit(f4, f5, true);
        if (hit == null || !hit.isDescendantOf(actor)) {
            return inTapSquare(f4, f5);
        }
        return true;
    }

    public boolean isPressed() {
        return this.pressed;
    }

    public boolean isVisualPressed() {
        if (this.pressed) {
            return true;
        }
        long j2 = this.visualPressedTime;
        if (j2 <= 0) {
            return false;
        }
        if (j2 > TimeUtils.millis()) {
            return true;
        }
        this.visualPressedTime = 0L;
        return false;
    }

    public void setButton(int i4) {
        this.button = i4;
    }

    public void setTapCount(int i4) {
        this.tapCount = i4;
    }

    public void setTapCountInterval(float f4) {
        this.tapCountInterval = f4 * 1.0E9f;
    }

    public void setTapSquareSize(float f4) {
        this.tapSquareSize = f4;
    }

    public void setVisualPressed(boolean z4) {
        if (z4) {
            this.visualPressedTime = TimeUtils.millis() + (visualPressedDuration * 1000.0f);
        } else {
            this.visualPressedTime = 0L;
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public boolean touchDown(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
        int i6;
        if (this.pressed) {
            return false;
        }
        if (i4 == 0 && (i6 = this.button) != -1 && i5 != i6) {
            return false;
        }
        this.pressed = true;
        this.pressedPointer = i4;
        this.pressedButton = i5;
        this.touchDownX = f4;
        this.touchDownY = f5;
        setVisualPressed(true);
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void touchDragged(InputEvent inputEvent, float f4, float f5, int i4) {
        if (i4 != this.pressedPointer || this.cancelled) {
            return;
        }
        boolean isOver = isOver(inputEvent.getListenerActor(), f4, f5);
        this.pressed = isOver;
        if (isOver) {
            return;
        }
        invalidateTapSquare();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void touchUp(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
        int i6;
        if (i4 == this.pressedPointer) {
            if (!this.cancelled) {
                boolean isOver = isOver(inputEvent.getListenerActor(), f4, f5);
                if (isOver && i4 == 0 && (i6 = this.button) != -1 && i5 != i6) {
                    isOver = false;
                }
                if (isOver) {
                    long nanoTime = TimeUtils.nanoTime();
                    if (nanoTime - this.lastTapTime > this.tapCountInterval) {
                        this.tapCount = 0;
                    }
                    this.tapCount++;
                    this.lastTapTime = nanoTime;
                    clicked(inputEvent, f4, f5);
                }
            }
            this.pressed = false;
            this.pressedPointer = -1;
            this.pressedButton = -1;
            this.cancelled = false;
        }
    }
}
