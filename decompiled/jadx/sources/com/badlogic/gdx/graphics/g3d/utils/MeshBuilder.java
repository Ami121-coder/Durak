package com.badlogic.gdx.graphics.g3d.utils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.VertexAttribute;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g3d.model.MeshPart;
import com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder;
import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.ArrowShapeBuilder;
import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.BoxShapeBuilder;
import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.CapsuleShapeBuilder;
import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.ConeShapeBuilder;
import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.CylinderShapeBuilder;
import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.EllipseShapeBuilder;
import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.PatchShapeBuilder;
import com.badlogic.gdx.graphics.g3d.utils.shapebuilders.SphereShapeBuilder;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.collision.BoundingBox;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.FloatArray;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.IntIntMap;
import com.badlogic.gdx.utils.ShortArray;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class MeshBuilder implements MeshPartBuilder {
    public static final int MAX_INDEX = 65535;
    public static final int MAX_VERTICES = 65536;
    private VertexAttributes attributes;
    private int biNorOffset;
    private int colOffset;
    private int colSize;
    private int cpOffset;
    private int istart;
    private int norOffset;
    private MeshPart part;
    private int posOffset;
    private int posSize;
    private int primitiveType;
    private int stride;
    private int tangentOffset;
    private int uvOffset;
    private float[] vertex;
    private int vindex;
    private static final ShortArray tmpIndices = new ShortArray();
    private static final FloatArray tmpVertices = new FloatArray();
    private static final Vector3 vTmp = new Vector3();
    private static IntIntMap indicesMap = null;
    private final MeshPartBuilder.VertexInfo vertTmp1 = new MeshPartBuilder.VertexInfo();
    private final MeshPartBuilder.VertexInfo vertTmp2 = new MeshPartBuilder.VertexInfo();
    private final MeshPartBuilder.VertexInfo vertTmp3 = new MeshPartBuilder.VertexInfo();
    private final MeshPartBuilder.VertexInfo vertTmp4 = new MeshPartBuilder.VertexInfo();
    private final Color tempC1 = new Color();
    private FloatArray vertices = new FloatArray();
    private ShortArray indices = new ShortArray();
    private Array<MeshPart> parts = new Array<>();
    private final Color color = new Color(Color.WHITE);
    private boolean hasColor = false;
    private float uOffset = 0.0f;
    private float uScale = 1.0f;
    private float vOffset = 0.0f;
    private float vScale = 1.0f;
    private boolean hasUVTransform = false;
    private boolean vertexTransformationEnabled = false;
    private final Matrix4 positionTransform = new Matrix4();
    private final Matrix3 normalTransform = new Matrix3();
    private final BoundingBox bounds = new BoundingBox();
    private int lastIndex = -1;
    private final Vector3 tmpNormal = new Vector3();

    private final void addVertex(float[] fArr, int i4) {
        int i5;
        FloatArray floatArray = this.vertices;
        int i6 = floatArray.size;
        floatArray.addAll(fArr, i4, this.stride);
        int i7 = this.vindex;
        this.vindex = i7 + 1;
        this.lastIndex = i7;
        if (this.vertexTransformationEnabled) {
            transformPosition(this.vertices.items, this.posOffset + i6, this.posSize, this.positionTransform);
            int i8 = this.norOffset;
            if (i8 >= 0) {
                transformNormal(this.vertices.items, i8 + i6, 3, this.normalTransform);
            }
            int i9 = this.biNorOffset;
            if (i9 >= 0) {
                transformNormal(this.vertices.items, i9 + i6, 3, this.normalTransform);
            }
            int i10 = this.tangentOffset;
            if (i10 >= 0) {
                transformNormal(this.vertices.items, i10 + i6, 3, this.normalTransform);
            }
        }
        float[] fArr2 = this.vertices.items;
        int i11 = this.posOffset;
        float f4 = fArr2[i6 + i11];
        int i12 = this.posSize;
        this.bounds.ext(f4, i12 > 1 ? fArr2[i6 + i11 + 1] : 0.0f, i12 > 2 ? fArr2[i11 + i6 + 2] : 0.0f);
        if (this.hasColor) {
            int i13 = this.colOffset;
            if (i13 >= 0) {
                float[] fArr3 = this.vertices.items;
                int i14 = i6 + i13;
                float f5 = fArr3[i14];
                Color color = this.color;
                fArr3[i14] = f5 * color.f8773r;
                int i15 = i6 + i13 + 1;
                fArr3[i15] = fArr3[i15] * color.f8772g;
                int i16 = i6 + i13 + 2;
                fArr3[i16] = fArr3[i16] * color.f8771b;
                if (this.colSize > 3) {
                    int i17 = i13 + i6 + 3;
                    fArr3[i17] = fArr3[i17] * color.a;
                }
            } else {
                int i18 = this.cpOffset;
                if (i18 >= 0) {
                    Color.abgr8888ToColor(this.tempC1, this.vertices.items[i18 + i6]);
                    this.vertices.items[this.cpOffset + i6] = this.tempC1.mul(this.color).toFloatBits();
                }
            }
        }
        if (!this.hasUVTransform || (i5 = this.uvOffset) < 0) {
            return;
        }
        float[] fArr4 = this.vertices.items;
        fArr4[i6 + i5] = this.uOffset + (this.uScale * fArr4[i6 + i5]);
        fArr4[i6 + i5 + 1] = this.vOffset + (this.vScale * fArr4[i6 + i5 + 1]);
    }

    public static VertexAttributes createAttributes(long j2) {
        Array array = new Array();
        if ((j2 & 1) == 1) {
            array.add(new VertexAttribute(1, 3, Application.s("\u08e2")));
        }
        long j4 = j2 & 2;
        String s4 = Application.s("ࣣ");
        if (j4 == 2) {
            array.add(new VertexAttribute(2, 4, s4));
        }
        if ((j2 & 4) == 4) {
            array.add(new VertexAttribute(4, 4, s4));
        }
        if ((j2 & 8) == 8) {
            array.add(new VertexAttribute(8, 3, Application.s("ࣤ")));
        }
        if ((j2 & 16) == 16) {
            array.add(new VertexAttribute(16, 2, Application.s("ࣥ")));
        }
        int i4 = array.size;
        VertexAttribute[] vertexAttributeArr = new VertexAttribute[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            vertexAttributeArr[i5] = (VertexAttribute) array.get(i5);
        }
        return new VertexAttributes(vertexAttributeArr);
    }

    private void endpart() {
        MeshPart meshPart = this.part;
        if (meshPart != null) {
            this.bounds.getCenter(meshPart.center);
            this.bounds.getDimensions(this.part.halfExtents).scl(0.5f);
            MeshPart meshPart2 = this.part;
            meshPart2.radius = meshPart2.halfExtents.len();
            this.bounds.inf();
            MeshPart meshPart3 = this.part;
            int i4 = this.istart;
            meshPart3.offset = i4;
            int i5 = this.indices.size;
            meshPart3.size = i5 - i4;
            this.istart = i5;
            this.part = null;
        }
    }

    private static final void transformNormal(float[] fArr, int i4, int i5, Matrix3 matrix3) {
        if (i5 > 2) {
            Vector3 vector3 = vTmp;
            int i6 = i4 + 1;
            int i7 = i4 + 2;
            vector3.set(fArr[i4], fArr[i6], fArr[i7]).mul(matrix3).nor();
            fArr[i4] = vector3.f8840x;
            fArr[i6] = vector3.f8841y;
            fArr[i7] = vector3.f8842z;
            return;
        }
        if (i5 <= 1) {
            fArr[i4] = vTmp.set(fArr[i4], 0.0f, 0.0f).mul(matrix3).nor().f8840x;
            return;
        }
        Vector3 vector32 = vTmp;
        int i8 = i4 + 1;
        vector32.set(fArr[i4], fArr[i8], 0.0f).mul(matrix3).nor();
        fArr[i4] = vector32.f8840x;
        fArr[i8] = vector32.f8841y;
    }

    private static final void transformPosition(float[] fArr, int i4, int i5, Matrix4 matrix4) {
        if (i5 > 2) {
            Vector3 vector3 = vTmp;
            int i6 = i4 + 1;
            int i7 = i4 + 2;
            vector3.set(fArr[i4], fArr[i6], fArr[i7]).mul(matrix4);
            fArr[i4] = vector3.f8840x;
            fArr[i6] = vector3.f8841y;
            fArr[i7] = vector3.f8842z;
            return;
        }
        if (i5 <= 1) {
            fArr[i4] = vTmp.set(fArr[i4], 0.0f, 0.0f).mul(matrix4).f8840x;
            return;
        }
        Vector3 vector32 = vTmp;
        int i8 = i4 + 1;
        vector32.set(fArr[i4], fArr[i8], 0.0f).mul(matrix4);
        fArr[i4] = vector32.f8840x;
        fArr[i8] = vector32.f8841y;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void addMesh(Mesh mesh) {
        addMesh(mesh, 0, mesh.getNumIndices());
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void addMesh(Mesh mesh, int i4, int i5) {
        if (!this.attributes.equals(mesh.getVertexAttributes())) {
            throw new GdxRuntimeException(Application.s("ࣦ"));
        }
        if (i5 <= 0) {
            return;
        }
        int numVertices = mesh.getNumVertices() * this.stride;
        FloatArray floatArray = tmpVertices;
        floatArray.clear();
        floatArray.ensureCapacity(numVertices);
        floatArray.size = numVertices;
        mesh.getVertices(floatArray.items);
        ShortArray shortArray = tmpIndices;
        shortArray.clear();
        shortArray.ensureCapacity(i5);
        shortArray.size = i5;
        mesh.getIndices(i4, i5, shortArray.items, 0);
        addMesh(floatArray.items, shortArray.items, 0, i5);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void addMesh(MeshPart meshPart) {
        if (meshPart.primitiveType != this.primitiveType) {
            throw new GdxRuntimeException(Application.s("ࣧ"));
        }
        addMesh(meshPart.mesh, meshPart.offset, meshPart.size);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void addMesh(float[] fArr, short[] sArr) {
        int i4 = this.lastIndex + 1;
        ensureVertices(fArr.length / this.stride);
        int i5 = 0;
        while (i5 < fArr.length) {
            addVertex(fArr, i5);
            i5 += this.stride;
        }
        ensureIndices(sArr.length);
        for (short s4 : sArr) {
            index((short) ((s4 & 65535) + i4));
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void addMesh(float[] fArr, short[] sArr, int i4, int i5) {
        IntIntMap intIntMap = indicesMap;
        if (intIntMap == null) {
            indicesMap = new IntIntMap(i5);
        } else {
            intIntMap.clear();
            indicesMap.ensureCapacity(i5);
        }
        ensureIndices(i5);
        int length = fArr.length / this.stride;
        if (length >= i5) {
            length = i5;
        }
        ensureVertices(length);
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = sArr[i4 + i6] & 65535;
            int i8 = indicesMap.get(i7, -1);
            if (i8 < 0) {
                addVertex(fArr, this.stride * i7);
                IntIntMap intIntMap2 = indicesMap;
                int i9 = this.lastIndex;
                intIntMap2.put(i7, i9);
                i8 = i9;
            }
            index((short) i8);
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void arrow(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, int i4) {
        ArrowShapeBuilder.build(this, f4, f5, f6, f7, f8, f9, f10, f11, i4);
    }

    public void begin(long j2) {
        begin(createAttributes(j2), -1);
    }

    public void begin(long j2, int i4) {
        begin(createAttributes(j2), i4);
    }

    public void begin(VertexAttributes vertexAttributes) {
        begin(vertexAttributes, -1);
    }

    public void begin(VertexAttributes vertexAttributes, int i4) {
        if (this.attributes != null) {
            throw new RuntimeException(Application.s("ࣩ"));
        }
        this.attributes = vertexAttributes;
        this.vertices.clear();
        this.indices.clear();
        this.parts.clear();
        this.vindex = 0;
        this.lastIndex = -1;
        this.istart = 0;
        this.part = null;
        int i5 = vertexAttributes.vertexSize / 4;
        this.stride = i5;
        float[] fArr = this.vertex;
        if (fArr == null || fArr.length < i5) {
            this.vertex = new float[i5];
        }
        VertexAttribute findByUsage = vertexAttributes.findByUsage(1);
        if (findByUsage == null) {
            throw new GdxRuntimeException(Application.s("ࣨ"));
        }
        this.posOffset = findByUsage.offset / 4;
        this.posSize = findByUsage.numComponents;
        VertexAttribute findByUsage2 = vertexAttributes.findByUsage(8);
        this.norOffset = findByUsage2 == null ? -1 : findByUsage2.offset / 4;
        VertexAttribute findByUsage3 = vertexAttributes.findByUsage(256);
        this.biNorOffset = findByUsage3 == null ? -1 : findByUsage3.offset / 4;
        VertexAttribute findByUsage4 = vertexAttributes.findByUsage(128);
        this.tangentOffset = findByUsage4 == null ? -1 : findByUsage4.offset / 4;
        VertexAttribute findByUsage5 = vertexAttributes.findByUsage(2);
        this.colOffset = findByUsage5 == null ? -1 : findByUsage5.offset / 4;
        this.colSize = findByUsage5 != null ? findByUsage5.numComponents : 0;
        VertexAttribute findByUsage6 = vertexAttributes.findByUsage(4);
        this.cpOffset = findByUsage6 == null ? -1 : findByUsage6.offset / 4;
        VertexAttribute findByUsage7 = vertexAttributes.findByUsage(16);
        this.uvOffset = findByUsage7 != null ? findByUsage7.offset / 4 : -1;
        setColor(null);
        setVertexTransform(null);
        setUVRange(null);
        this.primitiveType = i4;
        this.bounds.inf();
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void box(float f4, float f5, float f6) {
        BoxShapeBuilder.build(this, f4, f5, f6);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void box(float f4, float f5, float f6, float f7, float f8, float f9) {
        BoxShapeBuilder.build(this, f4, f5, f6, f7, f8, f9);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void box(MeshPartBuilder.VertexInfo vertexInfo, MeshPartBuilder.VertexInfo vertexInfo2, MeshPartBuilder.VertexInfo vertexInfo3, MeshPartBuilder.VertexInfo vertexInfo4, MeshPartBuilder.VertexInfo vertexInfo5, MeshPartBuilder.VertexInfo vertexInfo6, MeshPartBuilder.VertexInfo vertexInfo7, MeshPartBuilder.VertexInfo vertexInfo8) {
        BoxShapeBuilder.build(this, vertexInfo, vertexInfo2, vertexInfo3, vertexInfo4, vertexInfo5, vertexInfo6, vertexInfo7, vertexInfo8);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void box(Matrix4 matrix4) {
        BoxShapeBuilder.build(this, matrix4);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void box(Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34, Vector3 vector35, Vector3 vector36, Vector3 vector37, Vector3 vector38) {
        BoxShapeBuilder.build(this, vector3, vector32, vector33, vector34, vector35, vector36, vector37, vector38);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void capsule(float f4, float f5, int i4) {
        CapsuleShapeBuilder.build(this, f4, f5, i4);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void circle(float f4, int i4, float f5, float f6, float f7, float f8, float f9, float f10) {
        EllipseShapeBuilder.build(this, f4, i4, f5, f6, f7, f8, f9, f10);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void circle(float f4, int i4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12) {
        EllipseShapeBuilder.build(this, f4, i4, f5, f6, f7, f8, f9, f10, f11, f12);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void circle(float f4, int i4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        EllipseShapeBuilder.build(this, f4, i4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void circle(float f4, int i4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        EllipseShapeBuilder.build(this, f4, i4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void circle(float f4, int i4, Vector3 vector3, Vector3 vector32) {
        EllipseShapeBuilder.build(this, f4, i4, vector3, vector32);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void circle(float f4, int i4, Vector3 vector3, Vector3 vector32, float f5, float f6) {
        EllipseShapeBuilder.build(this, f4, i4, vector3, vector32, f5, f6);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void circle(float f4, int i4, Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34) {
        EllipseShapeBuilder.build(this, f4, i4, vector3, vector32, vector33, vector34);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void circle(float f4, int i4, Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34, float f5, float f6) {
        circle(f4, i4, vector3.f8840x, vector3.f8841y, vector3.f8842z, vector32.f8840x, vector32.f8841y, vector32.f8842z, vector33.f8840x, vector33.f8841y, vector33.f8842z, vector34.f8840x, vector34.f8841y, vector34.f8842z, f5, f6);
    }

    public void clear() {
        this.vertices.clear();
        this.indices.clear();
        this.parts.clear();
        this.vindex = 0;
        this.lastIndex = -1;
        this.istart = 0;
        this.part = null;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void cone(float f4, float f5, float f6, int i4) {
        cone(f4, f5, f6, i4, 0.0f, 360.0f);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void cone(float f4, float f5, float f6, int i4, float f7, float f8) {
        ConeShapeBuilder.build(this, f4, f5, f6, i4, f7, f8);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void cylinder(float f4, float f5, float f6, int i4) {
        CylinderShapeBuilder.build(this, f4, f5, f6, i4);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void cylinder(float f4, float f5, float f6, int i4, float f7, float f8) {
        CylinderShapeBuilder.build(this, f4, f5, f6, i4, f7, f8);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void cylinder(float f4, float f5, float f6, int i4, float f7, float f8, boolean z4) {
        CylinderShapeBuilder.build(this, f4, f5, f6, i4, f7, f8, z4);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void ellipse(float f4, float f5, float f6, float f7, int i4, float f8, float f9, float f10, float f11, float f12, float f13) {
        EllipseShapeBuilder.build(this, f4, f5, f6, f7, i4, f8, f9, f10, f11, f12, f13);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void ellipse(float f4, float f5, float f6, float f7, int i4, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15) {
        EllipseShapeBuilder.build(this, f4, f5, f6, f7, i4, f8, f9, f10, f11, f12, f13, f14, f15);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void ellipse(float f4, float f5, float f6, float f7, int i4, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, float f20, float f21) {
        EllipseShapeBuilder.build(this, f4, f5, f6, f7, i4, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, f20, f21);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void ellipse(float f4, float f5, float f6, float f7, int i4, Vector3 vector3, Vector3 vector32) {
        EllipseShapeBuilder.build(this, f4, f5, f6, f7, i4, vector3, vector32);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void ellipse(float f4, float f5, int i4, float f6, float f7, float f8, float f9, float f10, float f11) {
        EllipseShapeBuilder.build(this, f4, f5, i4, f6, f7, f8, f9, f10, f11);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void ellipse(float f4, float f5, int i4, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        EllipseShapeBuilder.build(this, f4, f5, i4, f6, f7, f8, f9, f10, f11, f12, f13);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void ellipse(float f4, float f5, int i4, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17) {
        EllipseShapeBuilder.build(this, f4, f5, i4, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void ellipse(float f4, float f5, int i4, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19) {
        EllipseShapeBuilder.build(this, f4, f5, i4, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, f19);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void ellipse(float f4, float f5, int i4, Vector3 vector3, Vector3 vector32) {
        EllipseShapeBuilder.build(this, f4, f5, i4, vector3, vector32);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void ellipse(float f4, float f5, int i4, Vector3 vector3, Vector3 vector32, float f6, float f7) {
        EllipseShapeBuilder.build(this, f4, f5, i4, vector3, vector32, f6, f7);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void ellipse(float f4, float f5, int i4, Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34) {
        EllipseShapeBuilder.build(this, f4, f5, i4, vector3, vector32, vector33, vector34);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void ellipse(float f4, float f5, int i4, Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34, float f6, float f7) {
        EllipseShapeBuilder.build(this, f4, f5, i4, vector3, vector32, vector33, vector34, f6, f7);
    }

    public Mesh end() {
        return end(new Mesh(true, Math.min(this.vertices.size / this.stride, MAX_VERTICES), this.indices.size, this.attributes));
    }

    public Mesh end(Mesh mesh) {
        endpart();
        VertexAttributes vertexAttributes = this.attributes;
        if (vertexAttributes == null) {
            throw new GdxRuntimeException(Application.s("࣯"));
        }
        if (!vertexAttributes.equals(mesh.getVertexAttributes())) {
            throw new GdxRuntimeException(Application.s("࣮"));
        }
        int maxVertices = mesh.getMaxVertices() * this.stride;
        int i4 = this.vertices.size;
        String s4 = Application.s("࣪");
        if (maxVertices < i4) {
            throw new GdxRuntimeException(Application.s("࣬") + mesh.getMaxVertices() + Application.s("࣭") + this.stride + s4 + this.vertices.size);
        }
        if (mesh.getMaxIndices() < this.indices.size) {
            throw new GdxRuntimeException(Application.s("࣫") + mesh.getMaxIndices() + s4 + this.indices.size);
        }
        FloatArray floatArray = this.vertices;
        mesh.setVertices(floatArray.items, 0, floatArray.size);
        ShortArray shortArray = this.indices;
        mesh.setIndices(shortArray.items, 0, shortArray.size);
        Array.ArrayIterator<MeshPart> it = this.parts.iterator();
        while (it.hasNext()) {
            it.next().mesh = mesh;
        }
        this.parts.clear();
        this.attributes = null;
        this.vertices.clear();
        this.indices.clear();
        return mesh;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void ensureCapacity(int i4, int i5) {
        ensureVertices(i4);
        ensureIndices(i5);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void ensureIndices(int i4) {
        this.indices.ensureCapacity(i4);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void ensureRectangleIndices(int i4) {
        int i5 = this.primitiveType;
        if (i5 == 0) {
            ensureIndices(i4 * 4);
        } else if (i5 == 1) {
            ensureIndices(i4 * 8);
        } else {
            ensureIndices(i4 * 6);
        }
    }

    @Deprecated
    public void ensureRectangles(int i4) {
        ensureVertices(i4 * 4);
        ensureRectangleIndices(i4);
    }

    @Deprecated
    public void ensureRectangles(int i4, int i5) {
        ensureVertices(i4);
        ensureRectangleIndices(i5);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void ensureTriangleIndices(int i4) {
        int i5 = this.primitiveType;
        if (i5 == 1) {
            ensureIndices(i4 * 6);
        } else {
            if (i5 != 4 && i5 != 0) {
                throw new GdxRuntimeException(Application.s("ࣰ"));
            }
            ensureIndices(i4 * 3);
        }
    }

    @Deprecated
    public void ensureTriangles(int i4) {
        ensureVertices(i4 * 3);
        ensureTriangleIndices(i4);
    }

    @Deprecated
    public void ensureTriangles(int i4, int i5) {
        ensureVertices(i4);
        ensureTriangleIndices(i5);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void ensureVertices(int i4) {
        this.vertices.ensureCapacity(this.stride * i4);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public VertexAttributes getAttributes() {
        return this.attributes;
    }

    public int getFloatsPerVertex() {
        return this.stride;
    }

    public void getIndices(short[] sArr, int i4) {
        if (this.attributes == null) {
            throw new GdxRuntimeException(Application.s("ࣲ"));
        }
        if (i4 >= 0) {
            int length = sArr.length;
            ShortArray shortArray = this.indices;
            int i5 = shortArray.size;
            if (i4 <= length - i5) {
                System.arraycopy(shortArray.items, 0, sArr, i4, i5);
                return;
            }
        }
        throw new GdxRuntimeException(Application.s("ࣱ"));
    }

    protected short[] getIndices() {
        return this.indices.items;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public MeshPart getMeshPart() {
        return this.part;
    }

    public int getNumIndices() {
        return this.indices.size;
    }

    public int getNumVertices() {
        return this.vertices.size / this.stride;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public int getPrimitiveType() {
        return this.primitiveType;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public Matrix4 getVertexTransform(Matrix4 matrix4) {
        return matrix4.set(this.positionTransform);
    }

    public void getVertices(float[] fArr, int i4) {
        if (this.attributes == null) {
            throw new GdxRuntimeException(Application.s("ࣲ"));
        }
        if (i4 >= 0) {
            int length = fArr.length;
            FloatArray floatArray = this.vertices;
            int i5 = floatArray.size;
            if (i4 <= length - i5) {
                System.arraycopy(floatArray.items, 0, fArr, i4, i5);
                return;
            }
        }
        throw new GdxRuntimeException(Application.s("ࣱ"));
    }

    protected float[] getVertices() {
        return this.vertices.items;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void index(short s4) {
        this.indices.add(s4);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void index(short s4, short s5) {
        ensureIndices(2);
        this.indices.add(s4);
        this.indices.add(s5);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void index(short s4, short s5, short s6) {
        ensureIndices(3);
        this.indices.add(s4);
        this.indices.add(s5);
        this.indices.add(s6);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void index(short s4, short s5, short s6, short s7) {
        ensureIndices(4);
        this.indices.add(s4);
        this.indices.add(s5);
        this.indices.add(s6);
        this.indices.add(s7);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void index(short s4, short s5, short s6, short s7, short s8, short s9) {
        ensureIndices(6);
        this.indices.add(s4);
        this.indices.add(s5);
        this.indices.add(s6);
        this.indices.add(s7);
        this.indices.add(s8);
        this.indices.add(s9);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void index(short s4, short s5, short s6, short s7, short s8, short s9, short s10, short s11) {
        ensureIndices(8);
        this.indices.add(s4);
        this.indices.add(s5);
        this.indices.add(s6);
        this.indices.add(s7);
        this.indices.add(s8);
        this.indices.add(s9);
        this.indices.add(s10);
        this.indices.add(s11);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public boolean isVertexTransformationEnabled() {
        return this.vertexTransformationEnabled;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public int lastIndex() {
        return this.lastIndex;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void line(float f4, float f5, float f6, float f7, float f8, float f9) {
        line(this.vertTmp1.set(null, null, null, null).setPos(f4, f5, f6), this.vertTmp2.set(null, null, null, null).setPos(f7, f8, f9));
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void line(MeshPartBuilder.VertexInfo vertexInfo, MeshPartBuilder.VertexInfo vertexInfo2) {
        ensureVertices(2);
        line(vertex(vertexInfo), vertex(vertexInfo2));
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void line(Vector3 vector3, Color color, Vector3 vector32, Color color2) {
        line(this.vertTmp1.set(vector3, null, color, null), this.vertTmp2.set(vector32, null, color2, null));
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void line(Vector3 vector3, Vector3 vector32) {
        line(this.vertTmp1.set(vector3, null, null, null), this.vertTmp2.set(vector32, null, null, null));
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void line(short s4, short s5) {
        if (this.primitiveType != 1) {
            throw new GdxRuntimeException(Application.s("ࣳ"));
        }
        index(s4, s5);
    }

    public MeshPart part(String str, int i4) {
        return part(str, i4, new MeshPart());
    }

    public MeshPart part(String str, int i4, MeshPart meshPart) {
        if (this.attributes == null) {
            throw new RuntimeException(Application.s("࣯"));
        }
        endpart();
        this.part = meshPart;
        meshPart.id = str;
        meshPart.primitiveType = i4;
        this.primitiveType = i4;
        this.parts.add(meshPart);
        setColor(null);
        setVertexTransform(null);
        setUVRange(null);
        return this.part;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void patch(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, int i4, int i5) {
        PatchShapeBuilder.build(this, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16, f17, f18, i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void patch(MeshPartBuilder.VertexInfo vertexInfo, MeshPartBuilder.VertexInfo vertexInfo2, MeshPartBuilder.VertexInfo vertexInfo3, MeshPartBuilder.VertexInfo vertexInfo4, int i4, int i5) {
        PatchShapeBuilder.build(this, vertexInfo, vertexInfo2, vertexInfo3, vertexInfo4, i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void patch(Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34, Vector3 vector35, int i4, int i5) {
        PatchShapeBuilder.build(this, vector3, vector32, vector33, vector34, vector35, i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void rect(float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18) {
        rect(this.vertTmp1.set(null, null, null, null).setPos(f4, f5, f6).setNor(f16, f17, f18).setUV(0.0f, 1.0f), this.vertTmp2.set(null, null, null, null).setPos(f7, f8, f9).setNor(f16, f17, f18).setUV(1.0f, 1.0f), this.vertTmp3.set(null, null, null, null).setPos(f10, f11, f12).setNor(f16, f17, f18).setUV(1.0f, 0.0f), this.vertTmp4.set(null, null, null, null).setPos(f13, f14, f15).setNor(f16, f17, f18).setUV(0.0f, 0.0f));
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void rect(MeshPartBuilder.VertexInfo vertexInfo, MeshPartBuilder.VertexInfo vertexInfo2, MeshPartBuilder.VertexInfo vertexInfo3, MeshPartBuilder.VertexInfo vertexInfo4) {
        ensureVertices(4);
        rect(vertex(vertexInfo), vertex(vertexInfo2), vertex(vertexInfo3), vertex(vertexInfo4));
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void rect(Vector3 vector3, Vector3 vector32, Vector3 vector33, Vector3 vector34, Vector3 vector35) {
        rect(this.vertTmp1.set(vector3, vector35, null, null).setUV(0.0f, 1.0f), this.vertTmp2.set(vector32, vector35, null, null).setUV(1.0f, 1.0f), this.vertTmp3.set(vector33, vector35, null, null).setUV(1.0f, 0.0f), this.vertTmp4.set(vector34, vector35, null, null).setUV(0.0f, 0.0f));
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void rect(short s4, short s5, short s6, short s7) {
        int i4 = this.primitiveType;
        if (i4 == 4) {
            index(s4, s5, s6, s6, s7, s4);
        } else if (i4 == 1) {
            index(s4, s5, s5, s6, s6, s7, s7, s4);
        } else {
            if (i4 != 0) {
                throw new GdxRuntimeException(Application.s("ࣳ"));
            }
            index(s4, s5, s6, s7);
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void setColor(float f4, float f5, float f6, float f7) {
        this.color.set(f4, f5, f6, f7);
        this.hasColor = !this.color.equals(Color.WHITE);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void setColor(Color color) {
        Color color2 = this.color;
        boolean z4 = color != null;
        this.hasColor = z4;
        if (!z4) {
            color = Color.WHITE;
        }
        color2.set(color);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void setUVRange(float f4, float f5, float f6, float f7) {
        this.uOffset = f4;
        this.vOffset = f5;
        this.uScale = f6 - f4;
        this.vScale = f7 - f5;
        this.hasUVTransform = (MathUtils.isZero(f4) && MathUtils.isZero(f5) && MathUtils.isEqual(f6, 1.0f) && MathUtils.isEqual(f7, 1.0f)) ? false : true;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void setUVRange(TextureRegion textureRegion) {
        if (textureRegion != null) {
            this.hasUVTransform = true;
            setUVRange(textureRegion.getU(), textureRegion.getV(), textureRegion.getU2(), textureRegion.getV2());
            return;
        }
        this.hasUVTransform = false;
        this.vOffset = 0.0f;
        this.uOffset = 0.0f;
        this.vScale = 1.0f;
        this.uScale = 1.0f;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void setVertexTransform(Matrix4 matrix4) {
        boolean z4 = matrix4 != null;
        this.vertexTransformationEnabled = z4;
        if (z4) {
            this.positionTransform.set(matrix4);
            this.normalTransform.set(matrix4).inv().transpose();
        } else {
            this.positionTransform.idt();
            this.normalTransform.idt();
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void setVertexTransformationEnabled(boolean z4) {
        this.vertexTransformationEnabled = z4;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void sphere(float f4, float f5, float f6, int i4, int i5) {
        SphereShapeBuilder.build(this, f4, f5, f6, i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void sphere(float f4, float f5, float f6, int i4, int i5, float f7, float f8, float f9, float f10) {
        SphereShapeBuilder.build(this, f4, f5, f6, i4, i5, f7, f8, f9, f10);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void sphere(Matrix4 matrix4, float f4, float f5, float f6, int i4, int i5) {
        SphereShapeBuilder.build(this, matrix4, f4, f5, f6, i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    @Deprecated
    public void sphere(Matrix4 matrix4, float f4, float f5, float f6, int i4, int i5, float f7, float f8, float f9, float f10) {
        SphereShapeBuilder.build(this, matrix4, f4, f5, f6, i4, i5, f7, f8, f9, f10);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void triangle(MeshPartBuilder.VertexInfo vertexInfo, MeshPartBuilder.VertexInfo vertexInfo2, MeshPartBuilder.VertexInfo vertexInfo3) {
        ensureVertices(3);
        triangle(vertex(vertexInfo), vertex(vertexInfo2), vertex(vertexInfo3));
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void triangle(Vector3 vector3, Color color, Vector3 vector32, Color color2, Vector3 vector33, Color color3) {
        triangle(this.vertTmp1.set(vector3, null, color, null), this.vertTmp2.set(vector32, null, color2, null), this.vertTmp3.set(vector33, null, color3, null));
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void triangle(Vector3 vector3, Vector3 vector32, Vector3 vector33) {
        triangle(this.vertTmp1.set(vector3, null, null, null), this.vertTmp2.set(vector32, null, null, null), this.vertTmp3.set(vector33, null, null, null));
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public void triangle(short s4, short s5, short s6) {
        int i4 = this.primitiveType;
        if (i4 == 4 || i4 == 0) {
            index(s4, s5, s6);
        } else {
            if (i4 != 1) {
                throw new GdxRuntimeException(Application.s("ࣳ"));
            }
            index(s4, s5, s5, s6, s6, s4);
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public short vertex(MeshPartBuilder.VertexInfo vertexInfo) {
        return vertex(vertexInfo.hasPosition ? vertexInfo.position : null, vertexInfo.hasNormal ? vertexInfo.normal : null, vertexInfo.hasColor ? vertexInfo.color : null, vertexInfo.hasUV ? vertexInfo.uv : null);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public short vertex(Vector3 vector3, Vector3 vector32, Color color, Vector2 vector2) {
        int i4;
        if (this.vindex > 65535) {
            throw new GdxRuntimeException(Application.s("ࣴ"));
        }
        float[] fArr = this.vertex;
        int i5 = this.posOffset;
        fArr[i5] = vector3.f8840x;
        int i6 = this.posSize;
        if (i6 > 1) {
            fArr[i5 + 1] = vector3.f8841y;
        }
        if (i6 > 2) {
            fArr[i5 + 2] = vector3.f8842z;
        }
        if (this.norOffset >= 0) {
            if (vector32 == null) {
                vector32 = this.tmpNormal.set(vector3).nor();
            }
            float[] fArr2 = this.vertex;
            int i7 = this.norOffset;
            fArr2[i7] = vector32.f8840x;
            fArr2[i7 + 1] = vector32.f8841y;
            fArr2[i7 + 2] = vector32.f8842z;
        }
        int i8 = this.colOffset;
        if (i8 >= 0) {
            if (color == null) {
                color = Color.WHITE;
            }
            float[] fArr3 = this.vertex;
            fArr3[i8] = color.f8773r;
            fArr3[i8 + 1] = color.f8772g;
            fArr3[i8 + 2] = color.f8771b;
            if (this.colSize > 3) {
                fArr3[i8 + 3] = color.a;
            }
        } else {
            int i9 = this.cpOffset;
            if (i9 > 0) {
                if (color == null) {
                    color = Color.WHITE;
                }
                this.vertex[i9] = color.toFloatBits();
            }
        }
        if (vector2 != null && (i4 = this.uvOffset) >= 0) {
            float[] fArr4 = this.vertex;
            fArr4[i4] = vector2.f8838x;
            fArr4[i4 + 1] = vector2.f8839y;
        }
        addVertex(this.vertex, 0);
        return (short) this.lastIndex;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.MeshPartBuilder
    public short vertex(float... fArr) {
        int length = fArr.length - this.stride;
        int i4 = 0;
        while (i4 <= length) {
            addVertex(fArr, i4);
            i4 += this.stride;
        }
        return (short) this.lastIndex;
    }
}
