package com.badlogic.gdx.graphics.g3d.loader;

import com.badlogic.gdx.assets.loaders.FileHandleResolver;
import com.badlogic.gdx.assets.loaders.ModelLoader;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.VertexAttribute;
import com.badlogic.gdx.graphics.g3d.model.data.ModelAnimation;
import com.badlogic.gdx.graphics.g3d.model.data.ModelData;
import com.badlogic.gdx.graphics.g3d.model.data.ModelMesh;
import com.badlogic.gdx.graphics.g3d.model.data.ModelMeshPart;
import com.badlogic.gdx.graphics.g3d.model.data.ModelNode;
import com.badlogic.gdx.graphics.g3d.model.data.ModelNodeAnimation;
import com.badlogic.gdx.graphics.g3d.model.data.ModelNodeKeyframe;
import com.badlogic.gdx.graphics.g3d.model.data.ModelNodePart;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ArrayMap;
import com.badlogic.gdx.utils.BaseJsonReader;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.JsonValue;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class G3dModelLoader extends ModelLoader<ModelLoader.ModelParameters> {
    public static final short VERSION_HI = 0;
    public static final short VERSION_LO = 1;
    protected final BaseJsonReader reader;
    protected final Quaternion tempQ;

    public G3dModelLoader(BaseJsonReader baseJsonReader) {
        this(baseJsonReader, null);
    }

    public G3dModelLoader(BaseJsonReader baseJsonReader, FileHandleResolver fileHandleResolver) {
        super(fileHandleResolver);
        this.tempQ = new Quaternion();
        this.reader = baseJsonReader;
    }

    @Override // com.badlogic.gdx.assets.loaders.ModelLoader
    public ModelData loadModelData(FileHandle fileHandle, ModelLoader.ModelParameters modelParameters) {
        return parseModel(fileHandle);
    }

    /* JADX WARN: Type inference failed for: r10v2, types: [com.badlogic.gdx.math.Vector3, T] */
    /* JADX WARN: Type inference failed for: r15v6, types: [com.badlogic.gdx.math.Vector3, T] */
    /* JADX WARN: Type inference failed for: r8v9, types: [T, com.badlogic.gdx.math.Quaternion] */
    /* JADX WARN: Type inference failed for: r9v10, types: [com.badlogic.gdx.math.Vector3, T] */
    /* JADX WARN: Type inference failed for: r9v15, types: [com.badlogic.gdx.math.Vector3, T] */
    /* JADX WARN: Type inference failed for: r9v17, types: [T, com.badlogic.gdx.math.Quaternion] */
    protected void parseAnimations(ModelData modelData, JsonValue jsonValue) {
        ModelData modelData2 = modelData;
        JsonValue jsonValue2 = jsonValue.get(Application.s("ޗ"));
        if (jsonValue2 == null) {
            return;
        }
        modelData2.animations.ensureCapacity(jsonValue2.size);
        JsonValue jsonValue3 = jsonValue2.child;
        while (jsonValue3 != null) {
            JsonValue jsonValue4 = jsonValue3.get(Application.s("ޘ"));
            if (jsonValue4 != null) {
                ModelAnimation modelAnimation = new ModelAnimation();
                modelData2.animations.add(modelAnimation);
                modelAnimation.nodeAnimations.ensureCapacity(jsonValue4.size);
                modelAnimation.id = jsonValue3.getString(Application.s("ޙ"));
                for (JsonValue jsonValue5 = jsonValue4.child; jsonValue5 != null; jsonValue5 = jsonValue5.next) {
                    ModelNodeAnimation modelNodeAnimation = new ModelNodeAnimation();
                    modelAnimation.nodeAnimations.add(modelNodeAnimation);
                    modelNodeAnimation.nodeId = jsonValue5.getString(Application.s("ޚ"));
                    JsonValue jsonValue6 = jsonValue5.get(Application.s("ޛ"));
                    String s4 = Application.s("ޜ");
                    String s5 = Application.s("ޝ");
                    float f4 = 1000.0f;
                    float f5 = 0.0f;
                    String s6 = Application.s("ޞ");
                    int i4 = 2;
                    int i5 = 1;
                    int i6 = 0;
                    int i7 = 3;
                    if (jsonValue6 == null || !jsonValue6.isArray()) {
                        JsonValue jsonValue7 = jsonValue5.get(s5);
                        String s7 = Application.s("ޠ");
                        if (jsonValue7 != null && jsonValue7.isArray()) {
                            Array<ModelNodeKeyframe<Vector3>> array = new Array<>();
                            modelNodeAnimation.translation = array;
                            array.ensureCapacity(jsonValue7.size);
                            for (JsonValue jsonValue8 = jsonValue7.child; jsonValue8 != null; jsonValue8 = jsonValue8.next) {
                                ModelNodeKeyframe<Vector3> modelNodeKeyframe = new ModelNodeKeyframe<>();
                                modelNodeAnimation.translation.add(modelNodeKeyframe);
                                modelNodeKeyframe.keytime = jsonValue8.getFloat(s6, 0.0f) / 1000.0f;
                                JsonValue jsonValue9 = jsonValue8.get(s7);
                                if (jsonValue9 != null && jsonValue9.size >= 3) {
                                    modelNodeKeyframe.value = new Vector3(jsonValue9.getFloat(0), jsonValue9.getFloat(1), jsonValue9.getFloat(2));
                                }
                            }
                        }
                        JsonValue jsonValue10 = jsonValue5.get(s4);
                        if (jsonValue10 != null && jsonValue10.isArray()) {
                            Array<ModelNodeKeyframe<Quaternion>> array2 = new Array<>();
                            modelNodeAnimation.rotation = array2;
                            array2.ensureCapacity(jsonValue10.size);
                            for (JsonValue jsonValue11 = jsonValue10.child; jsonValue11 != null; jsonValue11 = jsonValue11.next) {
                                ModelNodeKeyframe<Quaternion> modelNodeKeyframe2 = new ModelNodeKeyframe<>();
                                modelNodeAnimation.rotation.add(modelNodeKeyframe2);
                                modelNodeKeyframe2.keytime = jsonValue11.getFloat(s6, 0.0f) / 1000.0f;
                                JsonValue jsonValue12 = jsonValue11.get(s7);
                                if (jsonValue12 != null && jsonValue12.size >= 4) {
                                    modelNodeKeyframe2.value = new Quaternion(jsonValue12.getFloat(0), jsonValue12.getFloat(1), jsonValue12.getFloat(2), jsonValue12.getFloat(3));
                                }
                            }
                        }
                        JsonValue jsonValue13 = jsonValue5.get(Application.s("ޡ"));
                        if (jsonValue13 != null && jsonValue13.isArray()) {
                            Array<ModelNodeKeyframe<Vector3>> array3 = new Array<>();
                            modelNodeAnimation.scaling = array3;
                            array3.ensureCapacity(jsonValue13.size);
                            for (JsonValue jsonValue14 = jsonValue13.child; jsonValue14 != null; jsonValue14 = jsonValue14.next) {
                                ModelNodeKeyframe<Vector3> modelNodeKeyframe3 = new ModelNodeKeyframe<>();
                                modelNodeAnimation.scaling.add(modelNodeKeyframe3);
                                modelNodeKeyframe3.keytime = jsonValue14.getFloat(s6, 0.0f) / 1000.0f;
                                JsonValue jsonValue15 = jsonValue14.get(s7);
                                if (jsonValue15 != null && jsonValue15.size >= 3) {
                                    modelNodeKeyframe3.value = new Vector3(jsonValue15.getFloat(0), jsonValue15.getFloat(1), jsonValue15.getFloat(2));
                                }
                            }
                        }
                    } else {
                        JsonValue jsonValue16 = jsonValue6.child;
                        while (jsonValue16 != null) {
                            float f6 = jsonValue16.getFloat(s6, f5) / f4;
                            JsonValue jsonValue17 = jsonValue16.get(s5);
                            if (jsonValue17 != null && jsonValue17.size == i7) {
                                if (modelNodeAnimation.translation == null) {
                                    modelNodeAnimation.translation = new Array<>();
                                }
                                ModelNodeKeyframe<Vector3> modelNodeKeyframe4 = new ModelNodeKeyframe<>();
                                modelNodeKeyframe4.keytime = f6;
                                modelNodeKeyframe4.value = new Vector3(jsonValue17.getFloat(i6), jsonValue17.getFloat(i5), jsonValue17.getFloat(i4));
                                modelNodeAnimation.translation.add(modelNodeKeyframe4);
                            }
                            JsonValue jsonValue18 = jsonValue16.get(s4);
                            if (jsonValue18 != null && jsonValue18.size == 4) {
                                if (modelNodeAnimation.rotation == null) {
                                    modelNodeAnimation.rotation = new Array<>();
                                }
                                ModelNodeKeyframe<Quaternion> modelNodeKeyframe5 = new ModelNodeKeyframe<>();
                                modelNodeKeyframe5.keytime = f6;
                                modelNodeKeyframe5.value = new Quaternion(jsonValue18.getFloat(0), jsonValue18.getFloat(i5), jsonValue18.getFloat(i4), jsonValue18.getFloat(3));
                                modelNodeAnimation.rotation.add(modelNodeKeyframe5);
                            }
                            JsonValue jsonValue19 = jsonValue16.get(Application.s("ޟ"));
                            if (jsonValue19 != null && jsonValue19.size == 3) {
                                if (modelNodeAnimation.scaling == null) {
                                    modelNodeAnimation.scaling = new Array<>();
                                }
                                ModelNodeKeyframe<Vector3> modelNodeKeyframe6 = new ModelNodeKeyframe<>();
                                modelNodeKeyframe6.keytime = f6;
                                modelNodeKeyframe6.value = new Vector3(jsonValue19.getFloat(0), jsonValue19.getFloat(1), jsonValue19.getFloat(2));
                                modelNodeAnimation.scaling.add(modelNodeKeyframe6);
                            }
                            jsonValue16 = jsonValue16.next;
                            f4 = 1000.0f;
                            f5 = 0.0f;
                            i4 = 2;
                            i5 = 1;
                            i6 = 0;
                            i7 = 3;
                        }
                    }
                }
            }
            jsonValue3 = jsonValue3.next;
            modelData2 = modelData;
        }
    }

    protected VertexAttribute[] parseAttributes(JsonValue jsonValue) {
        Array array = new Array();
        int i4 = 0;
        int i5 = 0;
        for (JsonValue jsonValue2 = jsonValue.child; jsonValue2 != null; jsonValue2 = jsonValue2.next) {
            String asString = jsonValue2.asString();
            if (asString.equals(Application.s("ޢ"))) {
                array.add(VertexAttribute.Position());
            } else if (asString.equals(Application.s("ޣ"))) {
                array.add(VertexAttribute.Normal());
            } else if (asString.equals(Application.s("ޤ"))) {
                array.add(VertexAttribute.ColorUnpacked());
            } else if (asString.equals(Application.s("ޥ"))) {
                array.add(VertexAttribute.ColorPacked());
            } else if (asString.equals(Application.s("ަ"))) {
                array.add(VertexAttribute.Tangent());
            } else if (asString.equals(Application.s("ާ"))) {
                array.add(VertexAttribute.Binormal());
            } else if (asString.startsWith(Application.s("ި"))) {
                array.add(VertexAttribute.TexCoords(i4));
                i4++;
            } else {
                if (!asString.startsWith(Application.s("ީ"))) {
                    throw new GdxRuntimeException(Application.s("ު") + asString + Application.s("ޫ"));
                }
                array.add(VertexAttribute.BoneWeight(i5));
                i5++;
            }
        }
        return (VertexAttribute[]) array.toArray(VertexAttribute.class);
    }

    protected Color parseColor(JsonValue jsonValue) {
        if (jsonValue.size >= 3) {
            return new Color(jsonValue.getFloat(0), jsonValue.getFloat(1), jsonValue.getFloat(2), 1.0f);
        }
        throw new GdxRuntimeException(Application.s("ެ"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e3, code lost:
    
        if (r14.endsWith(r9) != false) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void parseMaterials(com.badlogic.gdx.graphics.g3d.model.data.ModelData r12, com.badlogic.gdx.utils.JsonValue r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.g3d.loader.G3dModelLoader.parseMaterials(com.badlogic.gdx.graphics.g3d.model.data.ModelData, com.badlogic.gdx.utils.JsonValue, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void parseMeshes(ModelData modelData, JsonValue jsonValue) {
        JsonValue jsonValue2 = jsonValue.get(Application.s("\u07bf"));
        if (jsonValue2 != null) {
            modelData.meshes.ensureCapacity(jsonValue2.size);
            for (JsonValue jsonValue3 = jsonValue2.child; jsonValue3 != null; jsonValue3 = jsonValue3.next) {
                ModelMesh modelMesh = new ModelMesh();
                String s4 = Application.s("ޙ");
                modelMesh.id = jsonValue3.getString(s4, "");
                modelMesh.attributes = parseAttributes(jsonValue3.require(Application.s("߀")));
                modelMesh.vertices = jsonValue3.require(Application.s("߁")).asFloatArray();
                JsonValue require = jsonValue3.require(Application.s("߂"));
                Array array = new Array();
                for (JsonValue jsonValue4 = require.child; jsonValue4 != null; jsonValue4 = jsonValue4.next) {
                    ModelMeshPart modelMeshPart = new ModelMeshPart();
                    String string = jsonValue4.getString(s4, null);
                    if (string == null) {
                        throw new GdxRuntimeException(Application.s("߈"));
                    }
                    Array.ArrayIterator it = array.iterator();
                    while (it.hasNext()) {
                        if (((ModelMeshPart) it.next()).id.equals(string)) {
                            throw new GdxRuntimeException(Application.s("߃") + string + Application.s("߄"));
                        }
                    }
                    modelMeshPart.id = string;
                    String string2 = jsonValue4.getString(Application.s("\u07ba"), null);
                    if (string2 == null) {
                        throw new GdxRuntimeException(Application.s("߆") + string + Application.s("߇"));
                    }
                    modelMeshPart.primitiveType = parseType(string2);
                    modelMeshPart.indices = jsonValue4.require(Application.s("߅")).asShortArray();
                    array.add(modelMeshPart);
                }
                modelMesh.parts = (ModelMeshPart[]) array.toArray(ModelMeshPart.class);
                modelData.meshes.add(modelMesh);
            }
        }
    }

    public ModelData parseModel(FileHandle fileHandle) {
        JsonValue parse = this.reader.parse(fileHandle);
        ModelData modelData = new ModelData();
        JsonValue require = parse.require(Application.s("߉"));
        modelData.version[0] = require.getShort(0);
        modelData.version[1] = require.getShort(1);
        short[] sArr = modelData.version;
        if (sArr[0] != 0 || sArr[1] != 1) {
            throw new GdxRuntimeException(Application.s("ߊ"));
        }
        modelData.id = parse.getString(Application.s("ޙ"), "");
        parseMeshes(modelData, parse);
        parseMaterials(modelData, parse, fileHandle.parent().path());
        parseNodes(modelData, parse);
        parseAnimations(modelData, parse);
        return modelData;
    }

    protected Array<ModelNode> parseNodes(ModelData modelData, JsonValue jsonValue) {
        JsonValue jsonValue2 = jsonValue.get(Application.s("ߋ"));
        if (jsonValue2 != null) {
            modelData.nodes.ensureCapacity(jsonValue2.size);
            for (JsonValue jsonValue3 = jsonValue2.child; jsonValue3 != null; jsonValue3 = jsonValue3.next) {
                modelData.nodes.add(parseNodesRecursively(jsonValue3));
            }
        }
        return modelData.nodes;
    }

    protected ModelNode parseNodesRecursively(JsonValue jsonValue) {
        String str;
        String str2;
        char c2;
        int i4;
        String str3;
        String str4;
        int i5;
        G3dModelLoader g3dModelLoader = this;
        ModelNode modelNode = new ModelNode();
        String str5 = null;
        String string = jsonValue.getString(Application.s("ޙ"), null);
        if (string == null) {
            throw new GdxRuntimeException(Application.s("ߗ"));
        }
        modelNode.id = string;
        String s4 = Application.s("ޝ");
        JsonValue jsonValue2 = jsonValue.get(s4);
        char c4 = 3;
        if (jsonValue2 != null && jsonValue2.size != 3) {
            throw new GdxRuntimeException(Application.s("ߌ"));
        }
        int i6 = 0;
        boolean z4 = true;
        modelNode.translation = jsonValue2 == null ? null : new Vector3(jsonValue2.getFloat(0), jsonValue2.getFloat(1), jsonValue2.getFloat(2));
        String s5 = Application.s("ޜ");
        JsonValue jsonValue3 = jsonValue.get(s5);
        if (jsonValue3 != null && jsonValue3.size != 4) {
            throw new GdxRuntimeException(Application.s("ߍ"));
        }
        modelNode.rotation = jsonValue3 == null ? null : new Quaternion(jsonValue3.getFloat(0), jsonValue3.getFloat(1), jsonValue3.getFloat(2), jsonValue3.getFloat(3));
        String s6 = Application.s("ޟ");
        JsonValue jsonValue4 = jsonValue.get(s6);
        if (jsonValue4 != null && jsonValue4.size != 3) {
            throw new GdxRuntimeException(Application.s("ߎ"));
        }
        modelNode.scale = jsonValue4 == null ? null : new Vector3(jsonValue4.getFloat(0), jsonValue4.getFloat(1), jsonValue4.getFloat(2));
        String string2 = jsonValue.getString(Application.s("ߏ"), null);
        if (string2 != null) {
            modelNode.meshId = string2;
        }
        JsonValue jsonValue5 = jsonValue.get(Application.s("߂"));
        if (jsonValue5 != null) {
            modelNode.parts = new ModelNodePart[jsonValue5.size];
            JsonValue jsonValue6 = jsonValue5.child;
            int i7 = 0;
            while (jsonValue6 != null) {
                ModelNodePart modelNodePart = new ModelNodePart();
                String string3 = jsonValue6.getString(Application.s("ߐ"), str5);
                String string4 = jsonValue6.getString(Application.s("ߑ"), str5);
                if (string3 == null || string4 == null) {
                    throw new GdxRuntimeException(Application.s("ߔ") + string + Application.s("ߕ"));
                }
                modelNodePart.materialId = string4;
                modelNodePart.meshPartId = string3;
                JsonValue jsonValue7 = jsonValue6.get(Application.s("ޘ"));
                if (jsonValue7 != null) {
                    modelNodePart.bones = new ArrayMap<>(z4, jsonValue7.size, String.class, Matrix4.class);
                    JsonValue jsonValue8 = jsonValue7.child;
                    while (jsonValue8 != null) {
                        String string5 = jsonValue8.getString(Application.s("ߒ"), null);
                        if (string5 == null) {
                            throw new GdxRuntimeException(Application.s("ߓ"));
                        }
                        Matrix4 matrix4 = new Matrix4();
                        JsonValue jsonValue9 = jsonValue8.get(s4);
                        if (jsonValue9 == null || jsonValue9.size < 3) {
                            str3 = s4;
                        } else {
                            str3 = s4;
                            matrix4.translate(jsonValue9.getFloat(0), jsonValue9.getFloat(1), jsonValue9.getFloat(2));
                        }
                        JsonValue jsonValue10 = jsonValue8.get(s5);
                        if (jsonValue10 == null || jsonValue10.size < 4) {
                            str4 = s5;
                            i5 = 3;
                        } else {
                            str4 = s5;
                            i5 = 3;
                            matrix4.rotate(g3dModelLoader.tempQ.set(jsonValue10.getFloat(0), jsonValue10.getFloat(1), jsonValue10.getFloat(2), jsonValue10.getFloat(3)));
                        }
                        JsonValue jsonValue11 = jsonValue8.get(s6);
                        if (jsonValue11 != null && jsonValue11.size >= i5) {
                            matrix4.scale(jsonValue11.getFloat(0), jsonValue11.getFloat(1), jsonValue11.getFloat(2));
                        }
                        modelNodePart.bones.put(string5, matrix4);
                        jsonValue8 = jsonValue8.next;
                        g3dModelLoader = this;
                        s4 = str3;
                        s5 = str4;
                    }
                    str = s4;
                    str2 = s5;
                    i4 = 0;
                    c2 = 3;
                } else {
                    str = s4;
                    str2 = s5;
                    c2 = c4;
                    i4 = i6;
                }
                modelNode.parts[i7] = modelNodePart;
                jsonValue6 = jsonValue6.next;
                i7++;
                z4 = true;
                i6 = i4;
                c4 = c2;
                s4 = str;
                s5 = str2;
                str5 = null;
                g3dModelLoader = this;
            }
        }
        int i8 = i6;
        JsonValue jsonValue12 = jsonValue.get(Application.s("ߖ"));
        if (jsonValue12 != null) {
            modelNode.children = new ModelNode[jsonValue12.size];
            JsonValue jsonValue13 = jsonValue12.child;
            int i9 = i8;
            while (jsonValue13 != null) {
                modelNode.children[i9] = parseNodesRecursively(jsonValue13);
                jsonValue13 = jsonValue13.next;
                i9++;
            }
        }
        return modelNode;
    }

    protected int parseTextureUsage(String str) {
        if (str.equalsIgnoreCase(Application.s("ߘ"))) {
            return 4;
        }
        if (str.equalsIgnoreCase(Application.s("ߙ"))) {
            return 8;
        }
        if (str.equalsIgnoreCase(Application.s("ߚ"))) {
            return 2;
        }
        if (str.equalsIgnoreCase(Application.s("ߛ"))) {
            return 3;
        }
        if (str.equalsIgnoreCase(Application.s("ߜ"))) {
            return 1;
        }
        if (str.equalsIgnoreCase(Application.s("ޣ"))) {
            return 7;
        }
        if (str.equalsIgnoreCase(Application.s("ߝ"))) {
            return 10;
        }
        if (str.equalsIgnoreCase(Application.s("ߞ"))) {
            return 6;
        }
        if (str.equalsIgnoreCase(Application.s("ߟ"))) {
            return 5;
        }
        return str.equalsIgnoreCase(Application.s("ߠ")) ? 9 : 0;
    }

    protected int parseType(String str) {
        if (str.equals(Application.s("ߡ"))) {
            return 4;
        }
        if (str.equals(Application.s("ߢ"))) {
            return 1;
        }
        if (str.equals(Application.s("ߣ"))) {
            return 0;
        }
        if (str.equals(Application.s("ߤ"))) {
            return 5;
        }
        if (str.equals(Application.s("ߥ"))) {
            return 3;
        }
        throw new GdxRuntimeException(Application.s("ߦ") + str + Application.s("ߧ"));
    }

    protected Vector2 readVector2(JsonValue jsonValue, float f4, float f5) {
        if (jsonValue == null) {
            return new Vector2(f4, f5);
        }
        if (jsonValue.size == 2) {
            return new Vector2(jsonValue.getFloat(0), jsonValue.getFloat(1));
        }
        throw new GdxRuntimeException(Application.s("ߨ"));
    }
}
