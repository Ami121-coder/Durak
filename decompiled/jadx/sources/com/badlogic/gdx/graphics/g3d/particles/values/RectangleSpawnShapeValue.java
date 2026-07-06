package com.badlogic.gdx.graphics.g3d.particles.values;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;

/* loaded from: classes.dex */
public final class RectangleSpawnShapeValue extends PrimitiveSpawnShapeValue {
    public RectangleSpawnShapeValue() {
    }

    public RectangleSpawnShapeValue(RectangleSpawnShapeValue rectangleSpawnShapeValue) {
        super(rectangleSpawnShapeValue);
        load(rectangleSpawnShapeValue);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.SpawnShapeValue
    public SpawnShapeValue copy() {
        return new RectangleSpawnShapeValue(this);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.SpawnShapeValue
    public void spawnAux(Vector3 vector3, float f4) {
        float random;
        float random2;
        float f5;
        float f6;
        float random3;
        float random4;
        float scale = this.spawnWidth + (this.spawnWidthDiff * this.spawnWidthValue.getScale(f4));
        float scale2 = this.spawnHeight + (this.spawnHeightDiff * this.spawnHeightValue.getScale(f4));
        float scale3 = this.spawnDepth + (this.spawnDepthDiff * this.spawnDepthValue.getScale(f4));
        if (!this.edges) {
            vector3.f8840x = MathUtils.random(scale) - (scale / 2.0f);
            vector3.f8841y = MathUtils.random(scale2) - (scale2 / 2.0f);
            vector3.f8842z = MathUtils.random(scale3) - (scale3 / 2.0f);
            return;
        }
        int random5 = MathUtils.random(-1, 1);
        if (random5 == -1) {
            f6 = MathUtils.random(1) == 0 ? (-scale) / 2.0f : scale / 2.0f;
            if (f6 == 0.0f) {
                f5 = MathUtils.random(1) == 0 ? (-scale2) / 2.0f : scale2 / 2.0f;
                random2 = MathUtils.random(1) == 0 ? (-scale3) / 2.0f : scale3 / 2.0f;
            } else {
                f5 = MathUtils.random(scale2) - (scale2 / 2.0f);
                random2 = MathUtils.random(scale3) - (scale3 / 2.0f);
            }
        } else if (random5 == 0) {
            float f7 = MathUtils.random(1) == 0 ? (-scale3) / 2.0f : scale3 / 2.0f;
            if (f7 == 0.0f) {
                if (MathUtils.random(1) == 0) {
                    scale2 = -scale2;
                }
                random3 = scale2 / 2.0f;
                if (MathUtils.random(1) == 0) {
                    scale = -scale;
                }
                random4 = scale / 2.0f;
            } else {
                random3 = MathUtils.random(scale2) - (scale2 / 2.0f);
                random4 = MathUtils.random(scale) - (scale / 2.0f);
            }
            float f8 = random3;
            random2 = f7;
            f6 = random4;
            f5 = f8;
        } else {
            float f9 = MathUtils.random(1) == 0 ? (-scale2) / 2.0f : scale2 / 2.0f;
            if (f9 == 0.0f) {
                if (MathUtils.random(1) == 0) {
                    scale = -scale;
                }
                random = scale / 2.0f;
                random2 = MathUtils.random(1) == 0 ? (-scale3) / 2.0f : scale3 / 2.0f;
            } else {
                random = MathUtils.random(scale) - (scale / 2.0f);
                random2 = MathUtils.random(scale3) - (scale3 / 2.0f);
            }
            float f10 = random;
            f5 = f9;
            f6 = f10;
        }
        vector3.f8840x = f6;
        vector3.f8841y = f5;
        vector3.f8842z = random2;
    }
}
