package com.badlogic.gdx.utils.viewport;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.glutils.HdpiUtils;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.Ray;
import com.badlogic.gdx.scenes.scene2d.utils.ScissorStack;

/* loaded from: classes.dex */
public abstract class Viewport {
    private Camera camera;
    private int screenHeight;
    private int screenWidth;
    private int screenX;
    private int screenY;
    private final Vector3 tmp = new Vector3();
    private float worldHeight;
    private float worldWidth;

    public void apply() {
        apply(false);
    }

    public void apply(boolean z4) {
        HdpiUtils.glViewport(this.screenX, this.screenY, this.screenWidth, this.screenHeight);
        Camera camera = this.camera;
        float f4 = this.worldWidth;
        camera.viewportWidth = f4;
        float f5 = this.worldHeight;
        camera.viewportHeight = f5;
        if (z4) {
            camera.position.set(f4 / 2.0f, f5 / 2.0f, 0.0f);
        }
        this.camera.update();
    }

    public void calculateScissors(Matrix4 matrix4, Rectangle rectangle, Rectangle rectangle2) {
        ScissorStack.calculateScissors(this.camera, this.screenX, this.screenY, this.screenWidth, this.screenHeight, matrix4, rectangle, rectangle2);
    }

    public int getBottomGutterHeight() {
        return this.screenY;
    }

    public Camera getCamera() {
        return this.camera;
    }

    public int getLeftGutterWidth() {
        return this.screenX;
    }

    public Ray getPickRay(float f4, float f5) {
        return this.camera.getPickRay(f4, f5, this.screenX, this.screenY, this.screenWidth, this.screenHeight);
    }

    public int getRightGutterWidth() {
        return Gdx.graphics.getWidth() - (this.screenX + this.screenWidth);
    }

    public int getRightGutterX() {
        return this.screenX + this.screenWidth;
    }

    public int getScreenHeight() {
        return this.screenHeight;
    }

    public int getScreenWidth() {
        return this.screenWidth;
    }

    public int getScreenX() {
        return this.screenX;
    }

    public int getScreenY() {
        return this.screenY;
    }

    public int getTopGutterHeight() {
        return Gdx.graphics.getHeight() - (this.screenY + this.screenHeight);
    }

    public int getTopGutterY() {
        return this.screenY + this.screenHeight;
    }

    public float getWorldHeight() {
        return this.worldHeight;
    }

    public float getWorldWidth() {
        return this.worldWidth;
    }

    public Vector2 project(Vector2 vector2) {
        this.tmp.set(vector2.f8838x, vector2.f8839y, 1.0f);
        this.camera.project(this.tmp, this.screenX, this.screenY, this.screenWidth, this.screenHeight);
        Vector3 vector3 = this.tmp;
        vector2.set(vector3.f8840x, vector3.f8841y);
        return vector2;
    }

    public Vector3 project(Vector3 vector3) {
        this.camera.project(vector3, this.screenX, this.screenY, this.screenWidth, this.screenHeight);
        return vector3;
    }

    public void setCamera(Camera camera) {
        this.camera = camera;
    }

    public void setScreenBounds(int i4, int i5, int i6, int i7) {
        this.screenX = i4;
        this.screenY = i5;
        this.screenWidth = i6;
        this.screenHeight = i7;
    }

    public void setScreenHeight(int i4) {
        this.screenHeight = i4;
    }

    public void setScreenPosition(int i4, int i5) {
        this.screenX = i4;
        this.screenY = i5;
    }

    public void setScreenSize(int i4, int i5) {
        this.screenWidth = i4;
        this.screenHeight = i5;
    }

    public void setScreenWidth(int i4) {
        this.screenWidth = i4;
    }

    public void setScreenX(int i4) {
        this.screenX = i4;
    }

    public void setScreenY(int i4) {
        this.screenY = i4;
    }

    public void setWorldHeight(float f4) {
        this.worldHeight = f4;
    }

    public void setWorldSize(float f4, float f5) {
        this.worldWidth = f4;
        this.worldHeight = f5;
    }

    public void setWorldWidth(float f4) {
        this.worldWidth = f4;
    }

    public Vector2 toScreenCoordinates(Vector2 vector2, Matrix4 matrix4) {
        this.tmp.set(vector2.f8838x, vector2.f8839y, 0.0f);
        this.tmp.mul(matrix4);
        this.camera.project(this.tmp, this.screenX, this.screenY, this.screenWidth, this.screenHeight);
        Vector3 vector3 = this.tmp;
        float height = Gdx.graphics.getHeight();
        Vector3 vector32 = this.tmp;
        vector3.f8841y = height - vector32.f8841y;
        vector2.f8838x = vector32.f8840x;
        vector2.f8839y = vector32.f8841y;
        return vector2;
    }

    public Vector2 unproject(Vector2 vector2) {
        this.tmp.set(vector2.f8838x, vector2.f8839y, 1.0f);
        this.camera.unproject(this.tmp, this.screenX, this.screenY, this.screenWidth, this.screenHeight);
        Vector3 vector3 = this.tmp;
        vector2.set(vector3.f8840x, vector3.f8841y);
        return vector2;
    }

    public Vector3 unproject(Vector3 vector3) {
        this.camera.unproject(vector3, this.screenX, this.screenY, this.screenWidth, this.screenHeight);
        return vector3;
    }

    public final void update(int i4, int i5) {
        update(i4, i5, false);
    }

    public void update(int i4, int i5, boolean z4) {
        apply(z4);
    }
}
