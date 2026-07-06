package com.badlogic.gdx.scenes.scene2d.ui;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.ui.Value;
import com.badlogic.gdx.scenes.scene2d.utils.Cullable;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.utils.Null;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class Container<T extends Actor> extends WidgetGroup {

    @Null
    private T actor;
    private int align;

    @Null
    private Drawable background;
    private boolean clip;
    private float fillX;
    private float fillY;
    private Value maxHeight;
    private Value maxWidth;
    private Value minHeight;
    private Value minWidth;
    private Value padBottom;
    private Value padLeft;
    private Value padRight;
    private Value padTop;
    private Value prefHeight;
    private Value prefWidth;
    private boolean round;

    public Container() {
        this.minWidth = Value.minWidth;
        this.minHeight = Value.minHeight;
        this.prefWidth = Value.prefWidth;
        this.prefHeight = Value.prefHeight;
        Value.Fixed fixed = Value.zero;
        this.maxWidth = fixed;
        this.maxHeight = fixed;
        this.padTop = fixed;
        this.padLeft = fixed;
        this.padBottom = fixed;
        this.padRight = fixed;
        this.round = true;
        setTouchable(Touchable.childrenOnly);
        setTransform(false);
    }

    public Container(@Null T t4) {
        this();
        setActor(t4);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActor(Actor actor) {
        throw new UnsupportedOperationException(Application.s("௰"));
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActorAfter(Actor actor, Actor actor2) {
        throw new UnsupportedOperationException(Application.s("௰"));
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActorAt(int i4, Actor actor) {
        throw new UnsupportedOperationException(Application.s("௰"));
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    @Deprecated
    public void addActorBefore(Actor actor, Actor actor2) {
        throw new UnsupportedOperationException(Application.s("௰"));
    }

    public Container<T> align(int i4) {
        this.align = i4;
        return this;
    }

    public Container<T> background(@Null Drawable drawable) {
        setBackground(drawable);
        return this;
    }

    public Container<T> bottom() {
        this.align = (this.align | 4) & (-3);
        return this;
    }

    public Container<T> center() {
        this.align = 1;
        return this;
    }

    public Container<T> clip() {
        setClip(true);
        return this;
    }

    public Container<T> clip(boolean z4) {
        setClip(z4);
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void draw(Batch batch, float f4) {
        validate();
        if (!isTransform()) {
            drawBackground(batch, f4, getX(), getY());
            super.draw(batch, f4);
            return;
        }
        applyTransform(batch, computeTransform());
        drawBackground(batch, f4, 0.0f, 0.0f);
        if (this.clip) {
            batch.flush();
            float f5 = this.padLeft.get(this);
            float f6 = this.padBottom.get(this);
            if (clipBegin(f5, f6, (getWidth() - f5) - this.padRight.get(this), (getHeight() - f6) - this.padTop.get(this))) {
                drawChildren(batch, f4);
                batch.flush();
                clipEnd();
            }
        } else {
            drawChildren(batch, f4);
        }
        resetTransform(batch);
    }

    protected void drawBackground(Batch batch, float f4, float f5, float f6) {
        if (this.background == null) {
            return;
        }
        Color color = getColor();
        batch.setColor(color.f8773r, color.f8772g, color.f8771b, color.a * f4);
        this.background.draw(batch, f5, f6, getWidth(), getHeight());
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    public void drawDebug(ShapeRenderer shapeRenderer) {
        validate();
        if (!isTransform()) {
            super.drawDebug(shapeRenderer);
            return;
        }
        applyTransform(shapeRenderer, computeTransform());
        if (this.clip) {
            shapeRenderer.flush();
            float f4 = this.padLeft.get(this);
            float f5 = this.padBottom.get(this);
            if (this.background == null ? clipBegin(0.0f, 0.0f, getWidth(), getHeight()) : clipBegin(f4, f5, (getWidth() - f4) - this.padRight.get(this), (getHeight() - f5) - this.padTop.get(this))) {
                drawDebugChildren(shapeRenderer);
                clipEnd();
            }
        } else {
            drawDebugChildren(shapeRenderer);
        }
        resetTransform(shapeRenderer);
    }

    public Container<T> fill() {
        this.fillX = 1.0f;
        this.fillY = 1.0f;
        return this;
    }

    public Container<T> fill(float f4, float f5) {
        this.fillX = f4;
        this.fillY = f5;
        return this;
    }

    public Container<T> fill(boolean z4) {
        this.fillX = z4 ? 1.0f : 0.0f;
        this.fillY = z4 ? 1.0f : 0.0f;
        return this;
    }

    public Container<T> fill(boolean z4, boolean z5) {
        this.fillX = z4 ? 1.0f : 0.0f;
        this.fillY = z5 ? 1.0f : 0.0f;
        return this;
    }

    public Container<T> fillX() {
        this.fillX = 1.0f;
        return this;
    }

    public Container<T> fillY() {
        this.fillY = 1.0f;
        return this;
    }

    @Null
    public T getActor() {
        return this.actor;
    }

    public int getAlign() {
        return this.align;
    }

    @Null
    public Drawable getBackground() {
        return this.background;
    }

    public boolean getClip() {
        return this.clip;
    }

    public float getFillX() {
        return this.fillX;
    }

    public float getFillY() {
        return this.fillY;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMaxHeight() {
        float f4 = this.maxHeight.get(this.actor);
        return f4 > 0.0f ? f4 + this.padTop.get(this) + this.padBottom.get(this) : f4;
    }

    public Value getMaxHeightValue() {
        return this.maxHeight;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMaxWidth() {
        float f4 = this.maxWidth.get(this.actor);
        return f4 > 0.0f ? f4 + this.padLeft.get(this) + this.padRight.get(this) : f4;
    }

    public Value getMaxWidthValue() {
        return this.maxWidth;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinHeight() {
        return this.minHeight.get(this.actor) + this.padTop.get(this) + this.padBottom.get(this);
    }

    public Value getMinHeightValue() {
        return this.minHeight;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getMinWidth() {
        return this.minWidth.get(this.actor) + this.padLeft.get(this) + this.padRight.get(this);
    }

    public float getPadBottom() {
        return this.padBottom.get(this);
    }

    public Value getPadBottomValue() {
        return this.padBottom;
    }

    public float getPadLeft() {
        return this.padLeft.get(this);
    }

    public Value getPadLeftValue() {
        return this.padLeft;
    }

    public float getPadRight() {
        return this.padRight.get(this);
    }

    public Value getPadRightValue() {
        return this.padRight;
    }

    public float getPadTop() {
        return this.padTop.get(this);
    }

    public Value getPadTopValue() {
        return this.padTop;
    }

    public float getPadX() {
        return this.padLeft.get(this) + this.padRight.get(this);
    }

    public float getPadY() {
        return this.padTop.get(this) + this.padBottom.get(this);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefHeight() {
        float f4 = this.prefHeight.get(this.actor);
        Drawable drawable = this.background;
        if (drawable != null) {
            f4 = Math.max(f4, drawable.getMinHeight());
        }
        return Math.max(getMinHeight(), f4 + this.padTop.get(this) + this.padBottom.get(this));
    }

    public Value getPrefHeightValue() {
        return this.prefHeight;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    public float getPrefWidth() {
        float f4 = this.prefWidth.get(this.actor);
        Drawable drawable = this.background;
        if (drawable != null) {
            f4 = Math.max(f4, drawable.getMinWidth());
        }
        return Math.max(getMinWidth(), f4 + this.padLeft.get(this) + this.padRight.get(this));
    }

    public Value getPrefWidthValue() {
        return this.prefWidth;
    }

    public Container<T> height(float f4) {
        height(Value.Fixed.valueOf(f4));
        return this;
    }

    public Container<T> height(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௱"));
        }
        this.minHeight = value;
        this.prefHeight = value;
        this.maxHeight = value;
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.Actor
    @Null
    public Actor hit(float f4, float f5, boolean z4) {
        if (!this.clip || (!(z4 && getTouchable() == Touchable.disabled) && f4 >= 0.0f && f4 < getWidth() && f5 >= 0.0f && f5 < getHeight())) {
            return super.hit(f4, f5, z4);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ab  */
    @Override // com.badlogic.gdx.scenes.scene2d.ui.WidgetGroup, com.badlogic.gdx.scenes.scene2d.utils.Layout
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void layout() {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.scenes.scene2d.ui.Container.layout():void");
    }

    public Container<T> left() {
        this.align = (this.align | 8) & (-17);
        return this;
    }

    public Container<T> maxHeight(float f4) {
        this.maxHeight = Value.Fixed.valueOf(f4);
        return this;
    }

    public Container<T> maxHeight(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௲"));
        }
        this.maxHeight = value;
        return this;
    }

    public Container<T> maxSize(float f4) {
        maxSize(Value.Fixed.valueOf(f4));
        return this;
    }

    public Container<T> maxSize(float f4, float f5) {
        maxSize(Value.Fixed.valueOf(f4), Value.Fixed.valueOf(f5));
        return this;
    }

    public Container<T> maxSize(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௳"));
        }
        this.maxWidth = value;
        this.maxHeight = value;
        return this;
    }

    public Container<T> maxSize(Value value, Value value2) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௴"));
        }
        if (value2 == null) {
            throw new IllegalArgumentException(Application.s("௱"));
        }
        this.maxWidth = value;
        this.maxHeight = value2;
        return this;
    }

    public Container<T> maxWidth(float f4) {
        this.maxWidth = Value.Fixed.valueOf(f4);
        return this;
    }

    public Container<T> maxWidth(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௵"));
        }
        this.maxWidth = value;
        return this;
    }

    public Container<T> minHeight(float f4) {
        this.minHeight = Value.Fixed.valueOf(f4);
        return this;
    }

    public Container<T> minHeight(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௶"));
        }
        this.minHeight = value;
        return this;
    }

    public Container<T> minSize(float f4) {
        minSize(Value.Fixed.valueOf(f4));
        return this;
    }

    public Container<T> minSize(float f4, float f5) {
        minSize(Value.Fixed.valueOf(f4), Value.Fixed.valueOf(f5));
        return this;
    }

    public Container<T> minSize(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௳"));
        }
        this.minWidth = value;
        this.minHeight = value;
        return this;
    }

    public Container<T> minSize(Value value, Value value2) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௴"));
        }
        if (value2 == null) {
            throw new IllegalArgumentException(Application.s("௱"));
        }
        this.minWidth = value;
        this.minHeight = value2;
        return this;
    }

    public Container<T> minWidth(float f4) {
        this.minWidth = Value.Fixed.valueOf(f4);
        return this;
    }

    public Container<T> minWidth(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௷"));
        }
        this.minWidth = value;
        return this;
    }

    public Container<T> pad(float f4) {
        Value.Fixed valueOf = Value.Fixed.valueOf(f4);
        this.padTop = valueOf;
        this.padLeft = valueOf;
        this.padBottom = valueOf;
        this.padRight = valueOf;
        return this;
    }

    public Container<T> pad(float f4, float f5, float f6, float f7) {
        this.padTop = Value.Fixed.valueOf(f4);
        this.padLeft = Value.Fixed.valueOf(f5);
        this.padBottom = Value.Fixed.valueOf(f6);
        this.padRight = Value.Fixed.valueOf(f7);
        return this;
    }

    public Container<T> pad(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௸"));
        }
        this.padTop = value;
        this.padLeft = value;
        this.padBottom = value;
        this.padRight = value;
        return this;
    }

    public Container<T> pad(Value value, Value value2, Value value3, Value value4) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("\u0bfc"));
        }
        if (value2 == null) {
            throw new IllegalArgumentException(Application.s("\u0bfb"));
        }
        if (value3 == null) {
            throw new IllegalArgumentException(Application.s("௺"));
        }
        if (value4 == null) {
            throw new IllegalArgumentException(Application.s("௹"));
        }
        this.padTop = value;
        this.padLeft = value2;
        this.padBottom = value3;
        this.padRight = value4;
        return this;
    }

    public Container<T> padBottom(float f4) {
        this.padBottom = Value.Fixed.valueOf(f4);
        return this;
    }

    public Container<T> padBottom(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("\u0bfd"));
        }
        this.padBottom = value;
        return this;
    }

    public Container<T> padLeft(float f4) {
        this.padLeft = Value.Fixed.valueOf(f4);
        return this;
    }

    public Container<T> padLeft(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("\u0bfe"));
        }
        this.padLeft = value;
        return this;
    }

    public Container<T> padRight(float f4) {
        this.padRight = Value.Fixed.valueOf(f4);
        return this;
    }

    public Container<T> padRight(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("\u0bff"));
        }
        this.padRight = value;
        return this;
    }

    public Container<T> padTop(float f4) {
        this.padTop = Value.Fixed.valueOf(f4);
        return this;
    }

    public Container<T> padTop(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("ఀ"));
        }
        this.padTop = value;
        return this;
    }

    public Container<T> prefHeight(float f4) {
        this.prefHeight = Value.Fixed.valueOf(f4);
        return this;
    }

    public Container<T> prefHeight(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("ఁ"));
        }
        this.prefHeight = value;
        return this;
    }

    public Container<T> prefSize(float f4) {
        prefSize(Value.Fixed.valueOf(f4));
        return this;
    }

    public Container<T> prefSize(float f4, float f5) {
        prefSize(Value.Fixed.valueOf(f4), Value.Fixed.valueOf(f5));
        return this;
    }

    public Container<T> prefSize(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௳"));
        }
        this.prefWidth = value;
        this.prefHeight = value;
        return this;
    }

    public Container<T> prefSize(Value value, Value value2) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௴"));
        }
        if (value2 == null) {
            throw new IllegalArgumentException(Application.s("௱"));
        }
        this.prefWidth = value;
        this.prefHeight = value2;
        return this;
    }

    public Container<T> prefWidth(float f4) {
        this.prefWidth = Value.Fixed.valueOf(f4);
        return this;
    }

    public Container<T> prefWidth(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("ం"));
        }
        this.prefWidth = value;
        return this;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor) {
        if (actor == null) {
            throw new IllegalArgumentException(Application.s("ః"));
        }
        if (actor != this.actor) {
            return false;
        }
        setActor(null);
        return true;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public boolean removeActor(Actor actor, boolean z4) {
        if (actor == null) {
            throw new IllegalArgumentException(Application.s("ః"));
        }
        if (actor != this.actor) {
            return false;
        }
        this.actor = null;
        return super.removeActor(actor, z4);
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group
    public Actor removeActorAt(int i4, boolean z4) {
        Actor removeActorAt = super.removeActorAt(i4, z4);
        if (removeActorAt == this.actor) {
            this.actor = null;
        }
        return removeActorAt;
    }

    public Container<T> right() {
        this.align = (this.align | 16) & (-9);
        return this;
    }

    public void setActor(@Null T t4) {
        if (t4 == this) {
            throw new IllegalArgumentException(Application.s("ఄ"));
        }
        T t5 = this.actor;
        if (t4 == t5) {
            return;
        }
        if (t5 != null) {
            super.removeActor(t5);
        }
        this.actor = t4;
        if (t4 != null) {
            super.addActor(t4);
        }
    }

    public void setBackground(@Null Drawable drawable) {
        setBackground(drawable, true);
    }

    public void setBackground(@Null Drawable drawable, boolean z4) {
        if (this.background == drawable) {
            return;
        }
        this.background = drawable;
        if (z4) {
            if (drawable == null) {
                pad(Value.zero);
            } else {
                pad(drawable.getTopHeight(), drawable.getLeftWidth(), drawable.getBottomHeight(), drawable.getRightWidth());
            }
            invalidate();
        }
    }

    public void setClip(boolean z4) {
        this.clip = z4;
        setTransform(z4);
        invalidate();
    }

    @Override // com.badlogic.gdx.scenes.scene2d.Group, com.badlogic.gdx.scenes.scene2d.utils.Cullable
    public void setCullingArea(Rectangle rectangle) {
        super.setCullingArea(rectangle);
        if (this.fillX == 1.0f && this.fillY == 1.0f) {
            T t4 = this.actor;
            if (t4 instanceof Cullable) {
                ((Cullable) t4).setCullingArea(rectangle);
            }
        }
    }

    public void setRound(boolean z4) {
        this.round = z4;
    }

    public Container<T> size(float f4) {
        size(Value.Fixed.valueOf(f4));
        return this;
    }

    public Container<T> size(float f4, float f5) {
        size(Value.Fixed.valueOf(f4), Value.Fixed.valueOf(f5));
        return this;
    }

    public Container<T> size(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௳"));
        }
        this.minWidth = value;
        this.minHeight = value;
        this.prefWidth = value;
        this.prefHeight = value;
        this.maxWidth = value;
        this.maxHeight = value;
        return this;
    }

    public Container<T> size(Value value, Value value2) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௴"));
        }
        if (value2 == null) {
            throw new IllegalArgumentException(Application.s("௱"));
        }
        this.minWidth = value;
        this.minHeight = value2;
        this.prefWidth = value;
        this.prefHeight = value2;
        this.maxWidth = value;
        this.maxHeight = value2;
        return this;
    }

    public Container<T> top() {
        this.align = (this.align | 2) & (-5);
        return this;
    }

    public Container<T> width(float f4) {
        width(Value.Fixed.valueOf(f4));
        return this;
    }

    public Container<T> width(Value value) {
        if (value == null) {
            throw new IllegalArgumentException(Application.s("௴"));
        }
        this.minWidth = value;
        this.prefWidth = value;
        this.maxWidth = value;
        return this;
    }
}
