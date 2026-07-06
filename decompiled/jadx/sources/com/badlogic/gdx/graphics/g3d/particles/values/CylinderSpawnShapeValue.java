package com.badlogic.gdx.graphics.g3d.particles.values;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;

/* loaded from: classes.dex */
public final class CylinderSpawnShapeValue extends PrimitiveSpawnShapeValue {
    public CylinderSpawnShapeValue() {
    }

    public CylinderSpawnShapeValue(CylinderSpawnShapeValue cylinderSpawnShapeValue) {
        super(cylinderSpawnShapeValue);
        load(cylinderSpawnShapeValue);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.SpawnShapeValue
    public SpawnShapeValue copy() {
        return new CylinderSpawnShapeValue(this);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.SpawnShapeValue
    public void spawnAux(Vector3 vector3, float f4) {
        float random;
        float scale = this.spawnWidth + (this.spawnWidthDiff * this.spawnWidthValue.getScale(f4));
        float scale2 = this.spawnHeight + (this.spawnHeightDiff * this.spawnHeightValue.getScale(f4));
        float scale3 = this.spawnDepth + (this.spawnDepthDiff * this.spawnDepthValue.getScale(f4));
        float random2 = MathUtils.random(scale2) - (scale2 / 2.0f);
        if (this.edges) {
            random = scale / 2.0f;
        } else {
            random = MathUtils.random(scale) / 2.0f;
            scale3 = MathUtils.random(scale3);
        }
        float f5 = scale3 / 2.0f;
        float f6 = 0.0f;
        boolean z4 = random == 0.0f;
        boolean z5 = f5 == 0.0f;
        if (!z4 && !z5) {
            f6 = MathUtils.random(360.0f);
        } else if (z4) {
            f6 = MathUtils.random(1) == 0 ? -90.0f : 90.0f;
        } else if (z5 && MathUtils.random(1) != 0) {
            f6 = 180.0f;
        }
        vector3.set(random * MathUtils.cosDeg(f6), random2, f5 * MathUtils.sinDeg(f6));
    }
}
