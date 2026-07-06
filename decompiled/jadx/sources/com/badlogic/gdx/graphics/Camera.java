package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Frustum;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.Ray;

/* loaded from: classes.dex */
public abstract class Camera {
    public final Vector3 position = new Vector3();
    public final Vector3 direction = new Vector3(0.0f, 0.0f, -1.0f);
    public final Vector3 up = new Vector3(0.0f, 1.0f, 0.0f);
    public final Matrix4 projection = new Matrix4();
    public final Matrix4 view = new Matrix4();
    public final Matrix4 combined = new Matrix4();
    public final Matrix4 invProjectionView = new Matrix4();
    public float near = 1.0f;
    public float far = 100.0f;
    public float viewportWidth = 0.0f;
    public float viewportHeight = 0.0f;
    public final Frustum frustum = new Frustum();
    private final Vector3 tmpVec = new Vector3();
    private final Ray ray = new Ray(new Vector3(), new Vector3());

    public Ray getPickRay(float f4, float f5) {
        return getPickRay(f4, f5, 0.0f, 0.0f, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    public Ray getPickRay(float f4, float f5, float f6, float f7, float f8, float f9) {
        unproject(this.ray.origin.set(f4, f5, 0.0f), f6, f7, f8, f9);
        unproject(this.ray.direction.set(f4, f5, 1.0f), f6, f7, f8, f9);
        Ray ray = this.ray;
        ray.direction.sub(ray.origin).nor();
        return this.ray;
    }

    public void lookAt(float f4, float f5, float f6) {
        this.tmpVec.set(f4, f5, f6).sub(this.position).nor();
        if (this.tmpVec.isZero()) {
            return;
        }
        float dot = this.tmpVec.dot(this.up);
        if (Math.abs(dot - 1.0f) < 1.0E-9f) {
            this.up.set(this.direction).scl(-1.0f);
        } else if (Math.abs(dot + 1.0f) < 1.0E-9f) {
            this.up.set(this.direction);
        }
        this.direction.set(this.tmpVec);
        normalizeUp();
    }

    public void lookAt(Vector3 vector3) {
        lookAt(vector3.f8840x, vector3.f8841y, vector3.f8842z);
    }

    public void normalizeUp() {
        this.tmpVec.set(this.direction).crs(this.up);
        this.up.set(this.tmpVec).crs(this.direction).nor();
    }

    public Vector3 project(Vector3 vector3) {
        project(vector3, 0.0f, 0.0f, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        return vector3;
    }

    public Vector3 project(Vector3 vector3, float f4, float f5, float f6, float f7) {
        vector3.prj(this.combined);
        vector3.f8840x = ((f6 * (vector3.f8840x + 1.0f)) / 2.0f) + f4;
        vector3.f8841y = ((f7 * (vector3.f8841y + 1.0f)) / 2.0f) + f5;
        vector3.f8842z = (vector3.f8842z + 1.0f) / 2.0f;
        return vector3;
    }

    public void rotate(float f4, float f5, float f6, float f7) {
        this.direction.rotate(f4, f5, f6, f7);
        this.up.rotate(f4, f5, f6, f7);
    }

    public void rotate(Matrix4 matrix4) {
        this.direction.rot(matrix4);
        this.up.rot(matrix4);
    }

    public void rotate(Quaternion quaternion) {
        quaternion.transform(this.direction);
        quaternion.transform(this.up);
    }

    public void rotate(Vector3 vector3, float f4) {
        this.direction.rotate(vector3, f4);
        this.up.rotate(vector3, f4);
    }

    public void rotateAround(Vector3 vector3, Vector3 vector32, float f4) {
        this.tmpVec.set(vector3);
        this.tmpVec.sub(this.position);
        translate(this.tmpVec);
        rotate(vector32, f4);
        this.tmpVec.rotate(vector32, f4);
        Vector3 vector33 = this.tmpVec;
        translate(-vector33.f8840x, -vector33.f8841y, -vector33.f8842z);
    }

    public void transform(Matrix4 matrix4) {
        this.position.mul(matrix4);
        rotate(matrix4);
    }

    public void translate(float f4, float f5, float f6) {
        this.position.add(f4, f5, f6);
    }

    public void translate(Vector3 vector3) {
        this.position.add(vector3);
    }

    public Vector3 unproject(Vector3 vector3) {
        unproject(vector3, 0.0f, 0.0f, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        return vector3;
    }

    public Vector3 unproject(Vector3 vector3, float f4, float f5, float f6, float f7) {
        float f8 = vector3.f8840x - f4;
        float height = (Gdx.graphics.getHeight() - vector3.f8841y) - f5;
        vector3.f8840x = ((f8 * 2.0f) / f6) - 1.0f;
        vector3.f8841y = ((height * 2.0f) / f7) - 1.0f;
        vector3.f8842z = (vector3.f8842z * 2.0f) - 1.0f;
        vector3.prj(this.invProjectionView);
        return vector3;
    }

    public abstract void update();

    public abstract void update(boolean z4);
}
