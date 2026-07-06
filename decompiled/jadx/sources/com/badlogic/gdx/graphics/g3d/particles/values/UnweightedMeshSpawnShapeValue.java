package com.badlogic.gdx.graphics.g3d.particles.values;

import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.particles.values.MeshSpawnShapeValue;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Vector3;

/* loaded from: classes.dex */
public final class UnweightedMeshSpawnShapeValue extends MeshSpawnShapeValue {
    private short[] indices;
    private int positionOffset;
    private int triangleCount;
    private int vertexCount;
    private int vertexSize;
    private float[] vertices;

    public UnweightedMeshSpawnShapeValue() {
    }

    public UnweightedMeshSpawnShapeValue(UnweightedMeshSpawnShapeValue unweightedMeshSpawnShapeValue) {
        super(unweightedMeshSpawnShapeValue);
        load(unweightedMeshSpawnShapeValue);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.SpawnShapeValue
    public SpawnShapeValue copy() {
        return new UnweightedMeshSpawnShapeValue(this);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.MeshSpawnShapeValue
    public void setMesh(Mesh mesh, Model model) {
        super.setMesh(mesh, model);
        this.vertexSize = mesh.getVertexSize() / 4;
        this.positionOffset = mesh.getVertexAttribute(1).offset / 4;
        int numIndices = mesh.getNumIndices();
        if (numIndices > 0) {
            short[] sArr = new short[numIndices];
            this.indices = sArr;
            mesh.getIndices(sArr);
            this.triangleCount = this.indices.length / 3;
        } else {
            this.indices = null;
        }
        int numVertices = mesh.getNumVertices();
        this.vertexCount = numVertices;
        float[] fArr = new float[numVertices * this.vertexSize];
        this.vertices = fArr;
        mesh.getVertices(fArr);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.values.SpawnShapeValue
    public void spawnAux(Vector3 vector3, float f4) {
        if (this.indices == null) {
            int random = MathUtils.random(this.vertexCount - 3);
            int i4 = this.vertexSize;
            int i5 = (random * i4) + this.positionOffset;
            int i6 = i5 + i4;
            int i7 = i4 + i6;
            float[] fArr = this.vertices;
            MeshSpawnShapeValue.Triangle.pick(fArr[i5], fArr[i5 + 1], fArr[i5 + 2], fArr[i6], fArr[i6 + 1], fArr[i6 + 2], fArr[i7], fArr[i7 + 1], fArr[i7 + 2], vector3);
            return;
        }
        int random2 = MathUtils.random(this.triangleCount - 1) * 3;
        short[] sArr = this.indices;
        short s4 = sArr[random2];
        int i8 = this.vertexSize;
        int i9 = this.positionOffset;
        int i10 = (s4 * i8) + i9;
        int i11 = (sArr[random2 + 1] * i8) + i9;
        int i12 = (sArr[random2 + 2] * i8) + i9;
        float[] fArr2 = this.vertices;
        MeshSpawnShapeValue.Triangle.pick(fArr2[i10], fArr2[i10 + 1], fArr2[i10 + 2], fArr2[i11], fArr2[i11 + 1], fArr2[i11 + 2], fArr2[i12], fArr2[i12 + 1], fArr2[i12 + 2], vector3);
    }
}
