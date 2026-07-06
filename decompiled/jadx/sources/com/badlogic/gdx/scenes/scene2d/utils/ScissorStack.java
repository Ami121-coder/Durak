package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.glutils.HdpiUtils;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Null;

/* loaded from: classes.dex */
public class ScissorStack {
    private static Array<Rectangle> scissors = new Array<>();
    static Vector3 tmp = new Vector3();
    static final Rectangle viewport = new Rectangle();

    public static void calculateScissors(Camera camera, float f4, float f5, float f6, float f7, Matrix4 matrix4, Rectangle rectangle, Rectangle rectangle2) {
        tmp.set(rectangle.f8836x, rectangle.f8837y, 0.0f);
        tmp.mul(matrix4);
        camera.project(tmp, f4, f5, f6, f7);
        Vector3 vector3 = tmp;
        rectangle2.f8836x = vector3.f8840x;
        rectangle2.f8837y = vector3.f8841y;
        vector3.set(rectangle.f8836x + rectangle.width, rectangle.f8837y + rectangle.height, 0.0f);
        tmp.mul(matrix4);
        camera.project(tmp, f4, f5, f6, f7);
        Vector3 vector32 = tmp;
        rectangle2.width = vector32.f8840x - rectangle2.f8836x;
        rectangle2.height = vector32.f8841y - rectangle2.f8837y;
    }

    public static void calculateScissors(Camera camera, Matrix4 matrix4, Rectangle rectangle, Rectangle rectangle2) {
        calculateScissors(camera, 0.0f, 0.0f, Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), matrix4, rectangle, rectangle2);
    }

    private static void fix(Rectangle rectangle) {
        rectangle.f8836x = Math.round(rectangle.f8836x);
        rectangle.f8837y = Math.round(rectangle.f8837y);
        rectangle.width = Math.round(rectangle.width);
        float round = Math.round(rectangle.height);
        rectangle.height = round;
        float f4 = rectangle.width;
        if (f4 < 0.0f) {
            float f5 = -f4;
            rectangle.width = f5;
            rectangle.f8836x -= f5;
        }
        if (round < 0.0f) {
            float f6 = -round;
            rectangle.height = f6;
            rectangle.f8837y -= f6;
        }
    }

    public static Rectangle getViewport() {
        Array<Rectangle> array = scissors;
        if (array.size == 0) {
            Rectangle rectangle = viewport;
            rectangle.set(0.0f, 0.0f, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
            return rectangle;
        }
        Rectangle peek = array.peek();
        Rectangle rectangle2 = viewport;
        rectangle2.set(peek);
        return rectangle2;
    }

    @Null
    public static Rectangle peekScissors() {
        Array<Rectangle> array = scissors;
        if (array.size == 0) {
            return null;
        }
        return array.peek();
    }

    public static Rectangle popScissors() {
        Rectangle pop = scissors.pop();
        Array<Rectangle> array = scissors;
        if (array.size == 0) {
            Gdx.gl.glDisable(GL20.GL_SCISSOR_TEST);
        } else {
            Rectangle peek = array.peek();
            HdpiUtils.glScissor((int) peek.f8836x, (int) peek.f8837y, (int) peek.width, (int) peek.height);
        }
        return pop;
    }

    public static boolean pushScissors(Rectangle rectangle) {
        fix(rectangle);
        Array<Rectangle> array = scissors;
        int i4 = array.size;
        if (i4 != 0) {
            Rectangle rectangle2 = array.get(i4 - 1);
            float max = Math.max(rectangle2.f8836x, rectangle.f8836x);
            float min = Math.min(rectangle2.f8836x + rectangle2.width, rectangle.f8836x + rectangle.width) - max;
            if (min < 1.0f) {
                return false;
            }
            float max2 = Math.max(rectangle2.f8837y, rectangle.f8837y);
            float min2 = Math.min(rectangle2.f8837y + rectangle2.height, rectangle.f8837y + rectangle.height) - max2;
            if (min2 < 1.0f) {
                return false;
            }
            rectangle.f8836x = max;
            rectangle.f8837y = max2;
            rectangle.width = min;
            rectangle.height = Math.max(1.0f, min2);
        } else {
            if (rectangle.width < 1.0f || rectangle.height < 1.0f) {
                return false;
            }
            Gdx.gl.glEnable(GL20.GL_SCISSOR_TEST);
        }
        scissors.add(rectangle);
        HdpiUtils.glScissor((int) rectangle.f8836x, (int) rectangle.f8837y, (int) rectangle.width, (int) rectangle.height);
        return true;
    }
}
