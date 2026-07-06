package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.scenes.scene2d.InputEvent;
import com.badlogic.gdx.scenes.scene2d.InputListener;

/* loaded from: classes.dex */
public class DragListener extends InputListener {
    private int button;
    private float dragLastX;
    private float dragLastY;
    private float dragStartX;
    private float dragStartY;
    private float dragX;
    private float dragY;
    private boolean dragging;
    private float tapSquareSize = 14.0f;
    private float touchDownX = -1.0f;
    private float touchDownY = -1.0f;
    private float stageTouchDownX = -1.0f;
    private float stageTouchDownY = -1.0f;
    private int pressedPointer = -1;

    public void cancel() {
        this.dragging = false;
        this.pressedPointer = -1;
    }

    public void drag(InputEvent inputEvent, float f4, float f5, int i4) {
    }

    public void dragStart(InputEvent inputEvent, float f4, float f5, int i4) {
    }

    public void dragStop(InputEvent inputEvent, float f4, float f5, int i4) {
    }

    public int getButton() {
        return this.button;
    }

    public float getDeltaX() {
        return this.dragX - this.dragLastX;
    }

    public float getDeltaY() {
        return this.dragY - this.dragLastY;
    }

    public float getDragDistance() {
        return Vector2.len(this.dragX - this.dragStartX, this.dragY - this.dragStartY);
    }

    public float getDragStartX() {
        return this.dragStartX;
    }

    public float getDragStartY() {
        return this.dragStartY;
    }

    public float getDragX() {
        return this.dragX;
    }

    public float getDragY() {
        return this.dragY;
    }

    public float getStageTouchDownX() {
        return this.stageTouchDownX;
    }

    public float getStageTouchDownY() {
        return this.stageTouchDownY;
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

    public boolean isDragging() {
        return this.dragging;
    }

    public void setButton(int i4) {
        this.button = i4;
    }

    public void setDragStartX(float f4) {
        this.dragStartX = f4;
    }

    public void setDragStartY(float f4) {
        this.dragStartY = f4;
    }

    public void setTapSquareSize(float f4) {
        this.tapSquareSize = f4;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public boolean touchDown(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
        int i6;
        if (this.pressedPointer != -1) {
            return false;
        }
        if (i4 == 0 && (i6 = this.button) != -1 && i5 != i6) {
            return false;
        }
        this.pressedPointer = i4;
        this.touchDownX = f4;
        this.touchDownY = f5;
        this.stageTouchDownX = inputEvent.getStageX();
        this.stageTouchDownY = inputEvent.getStageY();
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void touchDragged(InputEvent inputEvent, float f4, float f5, int i4) {
        if (i4 != this.pressedPointer) {
            return;
        }
        if (!this.dragging && (Math.abs(this.touchDownX - f4) > this.tapSquareSize || Math.abs(this.touchDownY - f5) > this.tapSquareSize)) {
            this.dragging = true;
            this.dragStartX = f4;
            this.dragStartY = f5;
            dragStart(inputEvent, f4, f5, i4);
            this.dragX = f4;
            this.dragY = f5;
        }
        if (this.dragging) {
            this.dragLastX = this.dragX;
            this.dragLastY = this.dragY;
            this.dragX = f4;
            this.dragY = f5;
            drag(inputEvent, f4, f5, i4);
        }
    }

    @Override // com.badlogic.gdx.scenes.scene2d.InputListener
    public void touchUp(InputEvent inputEvent, float f4, float f5, int i4, int i5) {
        if (i4 == this.pressedPointer) {
            int i6 = this.button;
            if (i6 == -1 || i5 == i6) {
                if (this.dragging) {
                    dragStop(inputEvent, f4, f5, i4);
                }
                cancel();
            }
        }
    }
}
