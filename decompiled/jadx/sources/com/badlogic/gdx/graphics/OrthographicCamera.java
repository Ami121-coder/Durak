package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;

/* loaded from: classes.dex */
public class OrthographicCamera extends Camera {
    public float zoom = 1.0f;
    private final Vector3 tmp = new Vector3();

    public OrthographicCamera() {
        this.near = 0.0f;
    }

    public OrthographicCamera(float f4, float f5) {
        this.viewportWidth = f4;
        this.viewportHeight = f5;
        this.near = 0.0f;
        update();
    }

    public void rotate(float f4) {
        rotate(this.direction, f4);
    }

    public void setToOrtho(boolean z4) {
        setToOrtho(z4, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    public void setToOrtho(boolean z4, float f4, float f5) {
        if (z4) {
            this.up.set(0.0f, -1.0f, 0.0f);
            this.direction.set(0.0f, 0.0f, 1.0f);
        } else {
            this.up.set(0.0f, 1.0f, 0.0f);
            this.direction.set(0.0f, 0.0f, -1.0f);
        }
        Vector3 vector3 = this.position;
        float f6 = this.zoom;
        vector3.set((f6 * f4) / 2.0f, (f6 * f5) / 2.0f, 0.0f);
        this.viewportWidth = f4;
        this.viewportHeight = f5;
        update();
    }

    public void translate(float f4, float f5) {
        translate(f4, f5, 0.0f);
    }

    public void translate(Vector2 vector2) {
        translate(vector2.f8838x, vector2.f8839y, 0.0f);
    }

    @Override // com.badlogic.gdx.graphics.Camera
    public void update() {
        update(true);
    }

    @Override // com.badlogic.gdx.graphics.Camera
    public void update(boolean z4) {
        Matrix4 matrix4 = this.projection;
        float f4 = this.zoom;
        float f5 = this.viewportWidth;
        float f6 = this.viewportHeight;
        matrix4.setToOrtho(((-f5) * f4) / 2.0f, (f5 / 2.0f) * f4, (-(f6 / 2.0f)) * f4, (f4 * f6) / 2.0f, this.near, this.far);
        this.view.setToLookAt(this.direction, this.up);
        Matrix4 matrix42 = this.view;
        Vector3 vector3 = this.position;
        matrix42.translate(-vector3.f8840x, -vector3.f8841y, -vector3.f8842z);
        this.combined.set(this.projection);
        Matrix4.mul(this.combined.val, this.view.val);
        if (z4) {
            this.invProjectionView.set(this.combined);
            Matrix4.inv(this.invProjectionView.val);
            this.frustum.update(this.invProjectionView);
        }
    }
}
