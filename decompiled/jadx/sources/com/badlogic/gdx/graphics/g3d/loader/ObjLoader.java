package com.badlogic.gdx.graphics.g3d.loader;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.loaders.FileHandleResolver;
import com.badlogic.gdx.assets.loaders.ModelLoader;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.VertexAttribute;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.model.data.ModelData;
import com.badlogic.gdx.graphics.g3d.model.data.ModelMesh;
import com.badlogic.gdx.graphics.g3d.model.data.ModelMeshPart;
import com.badlogic.gdx.graphics.g3d.model.data.ModelNode;
import com.badlogic.gdx.graphics.g3d.model.data.ModelNodePart;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.net.HttpStatus;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.FloatArray;
import com.google.android.play.core.common.Application;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes.dex */
public class ObjLoader extends ModelLoader<ObjLoaderParameters> {
    public static boolean logWarning;
    final Array<Group> groups;
    final FloatArray norms;
    final FloatArray uvs;
    final FloatArray verts;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Group {
        boolean hasNorms;
        boolean hasUVs;
        final String name;
        Array<Integer> faces = new Array<>(HttpStatus.SC_OK);
        int numFaces = 0;
        Material mat = new Material("");
        String materialName = Application.s("߸");

        Group(String str) {
            this.name = str;
        }
    }

    /* loaded from: classes.dex */
    public static class ObjLoaderParameters extends ModelLoader.ModelParameters {
        public boolean flipV;

        public ObjLoaderParameters() {
        }

        public ObjLoaderParameters(boolean z4) {
            this.flipV = z4;
        }
    }

    public ObjLoader() {
        this(null);
    }

    public ObjLoader(FileHandleResolver fileHandleResolver) {
        super(fileHandleResolver);
        this.verts = new FloatArray(HttpStatus.SC_MULTIPLE_CHOICES);
        this.norms = new FloatArray(HttpStatus.SC_MULTIPLE_CHOICES);
        this.uvs = new FloatArray(HttpStatus.SC_OK);
        this.groups = new Array<>(10);
    }

    private int getIndex(String str, int i4) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        int parseInt = Integer.parseInt(str);
        return parseInt < 0 ? i4 + parseInt : parseInt - 1;
    }

    private Group setActiveGroup(String str) {
        Array.ArrayIterator<Group> it = this.groups.iterator();
        while (it.hasNext()) {
            Group next = it.next();
            if (next.name.equals(str)) {
                return next;
            }
        }
        Group group = new Group(str);
        this.groups.add(group);
        return group;
    }

    public Model loadModel(FileHandle fileHandle, boolean z4) {
        return loadModel(fileHandle, (FileHandle) new ObjLoaderParameters(z4));
    }

    @Override // com.badlogic.gdx.assets.loaders.ModelLoader
    public ModelData loadModelData(FileHandle fileHandle, ObjLoaderParameters objLoaderParameters) {
        return loadModelData(fileHandle, objLoaderParameters != null && objLoaderParameters.flipV);
    }

    protected ModelData loadModelData(FileHandle fileHandle, boolean z4) {
        int i4;
        char charAt;
        char c2 = 3;
        int i5 = 2;
        String s4 = Application.s("߹");
        if (logWarning) {
            Gdx.app.error(Application.s("ߺ"), Application.s("\u07fb"));
        }
        MtlLoader mtlLoader = new MtlLoader();
        String s5 = Application.s("\u07fc");
        Group group = new Group(s5);
        this.groups.add(group);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileHandle.read()), 4096);
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                String[] split = readLine.split(Application.s("߽"));
                if (split.length < 1) {
                    break;
                }
                if (split[0].length() != 0 && (charAt = split[0].toLowerCase().charAt(0)) != '#') {
                    if (charAt == 'v') {
                        if (split[0].length() == 1) {
                            this.verts.add(Float.parseFloat(split[1]));
                            this.verts.add(Float.parseFloat(split[2]));
                            this.verts.add(Float.parseFloat(split[c2]));
                        } else if (split[0].charAt(1) == 'n') {
                            this.norms.add(Float.parseFloat(split[1]));
                            this.norms.add(Float.parseFloat(split[2]));
                            this.norms.add(Float.parseFloat(split[c2]));
                        } else if (split[0].charAt(1) == 't') {
                            this.uvs.add(Float.parseFloat(split[1]));
                            this.uvs.add(z4 ? 1.0f - Float.parseFloat(split[2]) : Float.parseFloat(split[2]));
                        }
                    } else if (charAt == 'f') {
                        Array<Integer> array = group.faces;
                        for (int i6 = 1; i6 < split.length - 2; i6++) {
                            String[] split2 = split[1].split(s4);
                            array.add(Integer.valueOf(getIndex(split2[0], this.verts.size)));
                            if (split2.length > 2) {
                                if (i6 == 1) {
                                    group.hasNorms = true;
                                }
                                array.add(Integer.valueOf(getIndex(split2[2], this.norms.size)));
                            }
                            if (split2.length > 1 && split2[1].length() > 0) {
                                if (i6 == 1) {
                                    group.hasUVs = true;
                                }
                                array.add(Integer.valueOf(getIndex(split2[1], this.uvs.size)));
                            }
                            String[] split3 = split[i6 + 1].split(s4);
                            array.add(Integer.valueOf(getIndex(split3[0], this.verts.size)));
                            if (split3.length > 2) {
                                array.add(Integer.valueOf(getIndex(split3[2], this.norms.size)));
                            }
                            if (split3.length > 1 && split3[1].length() > 0) {
                                array.add(Integer.valueOf(getIndex(split3[1], this.uvs.size)));
                            }
                            String[] split4 = split[i6 + 2].split(s4);
                            array.add(Integer.valueOf(getIndex(split4[0], this.verts.size)));
                            if (split4.length > 2) {
                                array.add(Integer.valueOf(getIndex(split4[2], this.norms.size)));
                            }
                            if (split4.length > 1 && split4[1].length() > 0) {
                                array.add(Integer.valueOf(getIndex(split4[1], this.uvs.size)));
                            }
                            group.numFaces++;
                        }
                    } else {
                        if (charAt != 'o' && charAt != 'g') {
                            if (split[0].equals(Application.s("߾"))) {
                                mtlLoader.load(fileHandle.parent().child(split[1]));
                            } else if (split[0].equals(Application.s("߿"))) {
                                if (split.length == 1) {
                                    group.materialName = s5;
                                } else {
                                    group.materialName = split[1].replace('.', '_');
                                }
                            }
                        }
                        group = split.length > 1 ? setActiveGroup(split[1]) : setActiveGroup(s5);
                    }
                }
                c2 = 3;
            } catch (IOException unused) {
                return null;
            }
        }
        bufferedReader.close();
        int i7 = 0;
        while (true) {
            Array<Group> array2 = this.groups;
            i4 = array2.size;
            if (i7 >= i4) {
                break;
            }
            if (array2.get(i7).numFaces < 1) {
                this.groups.removeIndex(i7);
                i7--;
            }
            i7++;
        }
        if (i4 < 1) {
            return null;
        }
        ModelData modelData = new ModelData();
        int i8 = 0;
        int i9 = 0;
        while (i8 < i4) {
            Group group2 = this.groups.get(i8);
            Array<Integer> array3 = group2.faces;
            int i10 = array3.size;
            int i11 = group2.numFaces;
            boolean z5 = group2.hasNorms;
            boolean z6 = group2.hasUVs;
            int i12 = i11 * 3;
            float[] fArr = new float[i12 * ((z5 ? 3 : 0) + 3 + (z6 ? i5 : 0))];
            int i13 = 0;
            int i14 = 0;
            while (i13 < i10) {
                int i15 = i4;
                int i16 = i13 + 1;
                int i17 = i10;
                int intValue = array3.get(i13).intValue() * 3;
                int i18 = i8;
                MtlLoader mtlLoader2 = mtlLoader;
                fArr[i14] = this.verts.get(intValue);
                fArr[i14 + 1] = this.verts.get(intValue + 1);
                int i19 = i14 + 3;
                fArr[i14 + 2] = this.verts.get(intValue + 2);
                if (z5) {
                    int intValue2 = array3.get(i16).intValue() * 3;
                    fArr[i19] = this.norms.get(intValue2);
                    fArr[i14 + 4] = this.norms.get(intValue2 + 1);
                    fArr[i14 + 5] = this.norms.get(intValue2 + 2);
                    i19 = i14 + 6;
                    i16 = i13 + 2;
                }
                if (z6) {
                    int i20 = i16 + 1;
                    int intValue3 = array3.get(i16).intValue() * 2;
                    fArr[i19] = this.uvs.get(intValue3);
                    fArr[i19 + 1] = this.uvs.get(intValue3 + 1);
                    i13 = i20;
                    i14 = i19 + 2;
                } else {
                    i14 = i19;
                    i13 = i16;
                }
                i4 = i15;
                i10 = i17;
                i8 = i18;
                mtlLoader = mtlLoader2;
            }
            int i21 = i8;
            int i22 = i4;
            MtlLoader mtlLoader3 = mtlLoader;
            if (i12 >= 32767) {
                i12 = 0;
            }
            short[] sArr = new short[i12];
            if (i12 > 0) {
                for (int i23 = 0; i23 < i12; i23++) {
                    sArr[i23] = (short) i23;
                }
            }
            Array array4 = new Array();
            array4.add(new VertexAttribute(1, 3, Application.s("ࠀ")));
            if (z5) {
                array4.add(new VertexAttribute(8, 3, Application.s("ࠁ")));
            }
            if (z6) {
                array4.add(new VertexAttribute(16, 2, Application.s("ࠂ")));
            }
            i9++;
            String num = Integer.toString(i9);
            String str = s5.equals(group2.name) ? Application.s("ࠃ") + num : group2.name;
            String str2 = s5.equals(group2.name) ? Application.s("ࠄ") + num : group2.name;
            String str3 = s5.equals(group2.name) ? Application.s("ࠅ") + num : group2.name;
            ModelNode modelNode = new ModelNode();
            modelNode.id = str;
            modelNode.meshId = str2;
            modelNode.scale = new Vector3(1.0f, 1.0f, 1.0f);
            modelNode.translation = new Vector3();
            modelNode.rotation = new Quaternion();
            ModelNodePart modelNodePart = new ModelNodePart();
            modelNodePart.meshPartId = str3;
            modelNodePart.materialId = group2.materialName;
            modelNode.parts = new ModelNodePart[]{modelNodePart};
            ModelMeshPart modelMeshPart = new ModelMeshPart();
            modelMeshPart.id = str3;
            modelMeshPart.indices = sArr;
            modelMeshPart.primitiveType = 4;
            ModelMesh modelMesh = new ModelMesh();
            modelMesh.id = str2;
            modelMesh.attributes = (VertexAttribute[]) array4.toArray(VertexAttribute.class);
            modelMesh.vertices = fArr;
            modelMesh.parts = new ModelMeshPart[]{modelMeshPart};
            modelData.nodes.add(modelNode);
            modelData.meshes.add(modelMesh);
            modelData.materials.add(mtlLoader3.getMaterial(group2.materialName));
            i4 = i22;
            i8 = i21 + 1;
            mtlLoader = mtlLoader3;
            i5 = 2;
        }
        FloatArray floatArray = this.verts;
        if (floatArray.size > 0) {
            floatArray.clear();
        }
        FloatArray floatArray2 = this.norms;
        if (floatArray2.size > 0) {
            floatArray2.clear();
        }
        FloatArray floatArray3 = this.uvs;
        if (floatArray3.size > 0) {
            floatArray3.clear();
        }
        Array<Group> array5 = this.groups;
        if (array5.size > 0) {
            array5.clear();
        }
        return modelData;
    }
}
