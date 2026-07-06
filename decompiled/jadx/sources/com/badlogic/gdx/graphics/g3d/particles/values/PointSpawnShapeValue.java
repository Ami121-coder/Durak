package com.badlogic.gdx.graphics.g3d.particles.values;

import com.badlogic.gdx.math.Vector3;

/* loaded from: classes.dex */
public final class PointSpawnShapeValue extends PrimitiveSpawnShapeValue {
    public PointSpawnShapeValue() {
    }

    public PointSpawnShapeValue(PointSpawnShapeValue pointSpawnShapeValue) {
        super(pointSpawnShapeValue);
        load(pointSpawnShapeValue);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.SpawnShapeValue
    public SpawnShapeValue copy() {
        return new PointSpawnShapeValue(this);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.SpawnShapeValue
    public void spawnAux(Vector3 vector3, float f4) {
        vector3.f8840x = this.spawnWidth + (this.spawnWidthDiff * this.spawnWidthValue.getScale(f4));
        vector3.f8841y = this.spawnHeight + (this.spawnHeightDiff * this.spawnHeightValue.getScale(f4));
        vector3.f8842z = this.spawnDepth + (this.spawnDepthDiff * this.spawnDepthValue.getScale(f4));
    }
}
