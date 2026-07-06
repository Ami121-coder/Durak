package com.badlogic.gdx.graphics.g3d.particles;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.g3d.particles.ResourceData;
import com.badlogic.gdx.graphics.g3d.particles.batches.ParticleBatch;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.BoundingBox;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;

/* loaded from: classes.dex */
public class ParticleEffect implements Disposable, ResourceData.Configurable {
    private BoundingBox bounds;
    private Array<ParticleController> controllers;

    public ParticleEffect() {
        this.controllers = new Array<>(true, 3, ParticleController.class);
    }

    public ParticleEffect(ParticleEffect particleEffect) {
        this.controllers = new Array<>(true, particleEffect.controllers.size);
        int i4 = particleEffect.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.add(particleEffect.controllers.get(i5).copy());
        }
    }

    public ParticleEffect(ParticleController... particleControllerArr) {
        this.controllers = new Array<>(particleControllerArr);
    }

    public ParticleEffect copy() {
        return new ParticleEffect(this);
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).dispose();
        }
    }

    public void draw() {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).draw();
        }
    }

    public void end() {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).end();
        }
    }

    public ParticleController findController(String str) {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            ParticleController particleController = this.controllers.get(i5);
            if (particleController.name.equals(str)) {
                return particleController;
            }
        }
        return null;
    }

    public BoundingBox getBoundingBox() {
        if (this.bounds == null) {
            this.bounds = new BoundingBox();
        }
        BoundingBox boundingBox = this.bounds;
        boundingBox.inf();
        Array.ArrayIterator<ParticleController> it = this.controllers.iterator();
        while (it.hasNext()) {
            boundingBox.ext(it.next().getBoundingBox());
        }
        return boundingBox;
    }

    public Array<ParticleController> getControllers() {
        return this.controllers;
    }

    public void init() {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).init();
        }
    }

    public boolean isComplete() {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (!this.controllers.get(i5).isComplete()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ResourceData.Configurable
    public void load(AssetManager assetManager, ResourceData resourceData) {
        Array.ArrayIterator<ParticleController> it = this.controllers.iterator();
        while (it.hasNext()) {
            it.next().load(assetManager, resourceData);
        }
    }

    public void reset() {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).reset();
        }
    }

    public void rotate(Quaternion quaternion) {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).rotate(quaternion);
        }
    }

    public void rotate(Vector3 vector3, float f4) {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).rotate(vector3, f4);
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ResourceData.Configurable
    public void save(AssetManager assetManager, ResourceData resourceData) {
        Array.ArrayIterator<ParticleController> it = this.controllers.iterator();
        while (it.hasNext()) {
            it.next().save(assetManager, resourceData);
        }
    }

    public void scale(float f4, float f5, float f6) {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).scale(f4, f5, f6);
        }
    }

    public void scale(Vector3 vector3) {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).scale(vector3.f8840x, vector3.f8841y, vector3.f8842z);
        }
    }

    public void setBatch(Array<ParticleBatch<?>> array) {
        Array.ArrayIterator<ParticleController> it = this.controllers.iterator();
        while (it.hasNext()) {
            ParticleController next = it.next();
            Array.ArrayIterator<ParticleBatch<?>> it2 = array.iterator();
            while (it2.hasNext()) {
                if (next.renderer.setBatch(it2.next())) {
                    break;
                }
            }
        }
    }

    public void setTransform(Matrix4 matrix4) {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).setTransform(matrix4);
        }
    }

    public void start() {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).start();
        }
    }

    public void translate(Vector3 vector3) {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).translate(vector3);
        }
    }

    public void update() {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).update();
        }
    }

    public void update(float f4) {
        int i4 = this.controllers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.controllers.get(i5).update(f4);
        }
    }
}
