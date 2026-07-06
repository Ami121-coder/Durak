package com.badlogic.gdx.graphics.g3d.shaders;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GLTexture;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.VertexAttribute;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.Attributes;
import com.badlogic.gdx.graphics.g3d.Environment;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Renderable;
import com.badlogic.gdx.graphics.g3d.Shader;
import com.badlogic.gdx.graphics.g3d.utils.RenderContext;
import com.badlogic.gdx.graphics.g3d.utils.TextureDescriptor;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.IntArray;
import com.badlogic.gdx.utils.IntIntMap;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public abstract class BaseShader implements Shader {
    public Camera camera;
    public RenderContext context;
    private Mesh currentMesh;
    private int[] locations;
    public ShaderProgram program;
    private final Array<String> uniforms = new Array<>();
    private final Array<Validator> validators = new Array<>();
    private final Array<Setter> setters = new Array<>();
    private final IntArray globalUniforms = new IntArray();
    private final IntArray localUniforms = new IntArray();
    private final IntIntMap attributes = new IntIntMap();
    private final IntIntMap instancedAttributes = new IntIntMap();
    private final IntArray tempArray = new IntArray();
    private final IntArray tempArray2 = new IntArray();
    private Attributes combinedAttributes = new Attributes();

    /* loaded from: classes.dex */
    public static abstract class GlobalSetter implements Setter {
        @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
        public boolean isGlobal(BaseShader baseShader, int i4) {
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class LocalSetter implements Setter {
        @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
        public boolean isGlobal(BaseShader baseShader, int i4) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public interface Setter {
        boolean isGlobal(BaseShader baseShader, int i4);

        void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes);
    }

    /* loaded from: classes.dex */
    public static class Uniform implements Validator {
        public final String alias;
        public final long environmentMask;
        public final long materialMask;
        public final long overallMask;

        public Uniform(String str) {
            this(str, 0L, 0L);
        }

        public Uniform(String str, long j2) {
            this(str, 0L, 0L, j2);
        }

        public Uniform(String str, long j2, long j4) {
            this(str, j2, j4, 0L);
        }

        public Uniform(String str, long j2, long j4, long j5) {
            this.alias = str;
            this.materialMask = j2;
            this.environmentMask = j4;
            this.overallMask = j5;
        }

        @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Validator
        public boolean validate(BaseShader baseShader, int i4, Renderable renderable) {
            Environment environment;
            Material material;
            long j2 = 0;
            long mask = (renderable == null || (material = renderable.material) == null) ? 0L : material.getMask();
            if (renderable != null && (environment = renderable.environment) != null) {
                j2 = environment.getMask();
            }
            long j4 = this.materialMask;
            if ((mask & j4) == j4) {
                long j5 = this.environmentMask;
                if ((j2 & j5) == j5) {
                    long j6 = j2 | mask;
                    long j7 = this.overallMask;
                    if ((j6 & j7) == j7) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public interface Validator {
        boolean validate(BaseShader baseShader, int i4, Renderable renderable);
    }

    private final int[] getAttributeLocations(VertexAttributes vertexAttributes) {
        this.tempArray.clear();
        int size = vertexAttributes.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.tempArray.add(this.attributes.get(vertexAttributes.get(i4).getKey(), -1));
        }
        this.tempArray.shrink();
        return this.tempArray.items;
    }

    private final int[] getInstancedAttributeLocations(VertexAttributes vertexAttributes) {
        if (vertexAttributes == null) {
            return null;
        }
        this.tempArray2.clear();
        int size = vertexAttributes.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.tempArray2.add(this.instancedAttributes.get(vertexAttributes.get(i4).getKey(), -1));
        }
        this.tempArray2.shrink();
        return this.tempArray2.items;
    }

    @Override // com.badlogic.gdx.graphics.g3d.Shader
    public void begin(Camera camera, RenderContext renderContext) {
        this.camera = camera;
        this.context = renderContext;
        this.program.bind();
        this.currentMesh = null;
        int i4 = 0;
        while (true) {
            IntArray intArray = this.globalUniforms;
            if (i4 >= intArray.size) {
                return;
            }
            Array<Setter> array = this.setters;
            int i5 = intArray.get(i4);
            if (array.get(i5) != null) {
                this.setters.get(i5).set(this, i5, null, null);
            }
            i4++;
        }
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        this.program = null;
        this.uniforms.clear();
        this.validators.clear();
        this.setters.clear();
        this.localUniforms.clear();
        this.globalUniforms.clear();
        this.locations = null;
    }

    @Override // com.badlogic.gdx.graphics.g3d.Shader
    public void end() {
        Mesh mesh = this.currentMesh;
        if (mesh != null) {
            mesh.unbind(this.program, this.tempArray.items, this.tempArray2.items);
            this.currentMesh = null;
        }
    }

    public String getUniformAlias(int i4) {
        return this.uniforms.get(i4);
    }

    public int getUniformID(String str) {
        int i4 = this.uniforms.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (this.uniforms.get(i5).equals(str)) {
                return i5;
            }
        }
        return -1;
    }

    public final boolean has(int i4) {
        if (i4 >= 0) {
            int[] iArr = this.locations;
            if (i4 < iArr.length && iArr[i4] >= 0) {
                return true;
            }
        }
        return false;
    }

    public void init(ShaderProgram shaderProgram, Renderable renderable) {
        if (this.locations != null) {
            throw new GdxRuntimeException(Application.s("࠙"));
        }
        if (!shaderProgram.isCompiled()) {
            throw new GdxRuntimeException(shaderProgram.getLog());
        }
        this.program = shaderProgram;
        int i4 = this.uniforms.size;
        this.locations = new int[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            String str = this.uniforms.get(i5);
            Validator validator = this.validators.get(i5);
            Setter setter = this.setters.get(i5);
            if (validator == null || validator.validate(this, i5, renderable)) {
                this.locations[i5] = shaderProgram.fetchUniformLocation(str, false);
                if (this.locations[i5] >= 0 && setter != null) {
                    if (setter.isGlobal(this, i5)) {
                        this.globalUniforms.add(i5);
                    } else {
                        this.localUniforms.add(i5);
                    }
                }
            } else {
                this.locations[i5] = -1;
            }
            if (this.locations[i5] < 0) {
                this.validators.set(i5, null);
                this.setters.set(i5, null);
            }
        }
        if (renderable != null) {
            VertexAttributes vertexAttributes = renderable.meshPart.mesh.getVertexAttributes();
            int size = vertexAttributes.size();
            for (int i6 = 0; i6 < size; i6++) {
                VertexAttribute vertexAttribute = vertexAttributes.get(i6);
                int attributeLocation = shaderProgram.getAttributeLocation(vertexAttribute.alias);
                if (attributeLocation >= 0) {
                    this.attributes.put(vertexAttribute.getKey(), attributeLocation);
                }
            }
            VertexAttributes instancedAttributes = renderable.meshPart.mesh.getInstancedAttributes();
            if (instancedAttributes != null) {
                int size2 = instancedAttributes.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    VertexAttribute vertexAttribute2 = instancedAttributes.get(i7);
                    int attributeLocation2 = shaderProgram.getAttributeLocation(vertexAttribute2.alias);
                    if (attributeLocation2 >= 0) {
                        this.instancedAttributes.put(vertexAttribute2.getKey(), attributeLocation2);
                    }
                }
            }
        }
    }

    public final int loc(int i4) {
        if (i4 >= 0) {
            int[] iArr = this.locations;
            if (i4 < iArr.length) {
                return iArr[i4];
            }
        }
        return -1;
    }

    public int register(Uniform uniform) {
        return register(uniform, (Setter) null);
    }

    public int register(Uniform uniform, Setter setter) {
        return register(uniform.alias, uniform, setter);
    }

    public int register(String str) {
        return register(str, null, null);
    }

    public int register(String str, Setter setter) {
        return register(str, null, setter);
    }

    public int register(String str, Validator validator) {
        return register(str, validator, null);
    }

    public int register(String str, Validator validator, Setter setter) {
        if (this.locations != null) {
            throw new GdxRuntimeException(Application.s("ࠚ"));
        }
        int uniformID = getUniformID(str);
        if (uniformID >= 0) {
            this.validators.set(uniformID, validator);
            this.setters.set(uniformID, setter);
            return uniformID;
        }
        this.uniforms.add(str);
        this.validators.add(validator);
        this.setters.add(setter);
        return this.uniforms.size - 1;
    }

    @Override // com.badlogic.gdx.graphics.g3d.Shader
    public void render(Renderable renderable) {
        if (renderable.worldTransform.det3x3() == 0.0f) {
            return;
        }
        this.combinedAttributes.clear();
        Environment environment = renderable.environment;
        if (environment != null) {
            this.combinedAttributes.set(environment);
        }
        Material material = renderable.material;
        if (material != null) {
            this.combinedAttributes.set(material);
        }
        render(renderable, this.combinedAttributes);
    }

    public void render(Renderable renderable, Attributes attributes) {
        int i4 = 0;
        while (true) {
            IntArray intArray = this.localUniforms;
            if (i4 >= intArray.size) {
                break;
            }
            Array<Setter> array = this.setters;
            int i5 = intArray.get(i4);
            if (array.get(i5) != null) {
                this.setters.get(i5).set(this, i5, renderable, attributes);
            }
            i4++;
        }
        Mesh mesh = this.currentMesh;
        if (mesh != renderable.meshPart.mesh) {
            if (mesh != null) {
                mesh.unbind(this.program, this.tempArray.items, this.tempArray2.items);
            }
            Mesh mesh2 = renderable.meshPart.mesh;
            this.currentMesh = mesh2;
            mesh2.bind(this.program, getAttributeLocations(mesh2.getVertexAttributes()), getInstancedAttributeLocations(renderable.meshPart.mesh.getInstancedAttributes()));
        }
        renderable.meshPart.render(this.program, false);
    }

    public final boolean set(int i4, float f4) {
        int i5 = this.locations[i4];
        if (i5 < 0) {
            return false;
        }
        this.program.setUniformf(i5, f4);
        return true;
    }

    public final boolean set(int i4, float f4, float f5) {
        int i5 = this.locations[i4];
        if (i5 < 0) {
            return false;
        }
        this.program.setUniformf(i5, f4, f5);
        return true;
    }

    public final boolean set(int i4, float f4, float f5, float f6) {
        int i5 = this.locations[i4];
        if (i5 < 0) {
            return false;
        }
        this.program.setUniformf(i5, f4, f5, f6);
        return true;
    }

    public final boolean set(int i4, float f4, float f5, float f6, float f7) {
        int i5 = this.locations[i4];
        if (i5 < 0) {
            return false;
        }
        this.program.setUniformf(i5, f4, f5, f6, f7);
        return true;
    }

    public final boolean set(int i4, int i5) {
        int i6 = this.locations[i4];
        if (i6 < 0) {
            return false;
        }
        this.program.setUniformi(i6, i5);
        return true;
    }

    public final boolean set(int i4, int i5, int i6) {
        int i7 = this.locations[i4];
        if (i7 < 0) {
            return false;
        }
        this.program.setUniformi(i7, i5, i6);
        return true;
    }

    public final boolean set(int i4, int i5, int i6, int i7) {
        int i8 = this.locations[i4];
        if (i8 < 0) {
            return false;
        }
        this.program.setUniformi(i8, i5, i6, i7);
        return true;
    }

    public final boolean set(int i4, int i5, int i6, int i7, int i8) {
        int i9 = this.locations[i4];
        if (i9 < 0) {
            return false;
        }
        this.program.setUniformi(i9, i5, i6, i7, i8);
        return true;
    }

    public final boolean set(int i4, Color color) {
        int i5 = this.locations[i4];
        if (i5 < 0) {
            return false;
        }
        this.program.setUniformf(i5, color);
        return true;
    }

    public final boolean set(int i4, GLTexture gLTexture) {
        int i5 = this.locations[i4];
        if (i5 < 0) {
            return false;
        }
        this.program.setUniformi(i5, this.context.textureBinder.bind(gLTexture));
        return true;
    }

    public final boolean set(int i4, TextureDescriptor textureDescriptor) {
        int i5 = this.locations[i4];
        if (i5 < 0) {
            return false;
        }
        this.program.setUniformi(i5, this.context.textureBinder.bind(textureDescriptor));
        return true;
    }

    public final boolean set(int i4, Matrix3 matrix3) {
        int i5 = this.locations[i4];
        if (i5 < 0) {
            return false;
        }
        this.program.setUniformMatrix(i5, matrix3);
        return true;
    }

    public final boolean set(int i4, Matrix4 matrix4) {
        int i5 = this.locations[i4];
        if (i5 < 0) {
            return false;
        }
        this.program.setUniformMatrix(i5, matrix4);
        return true;
    }

    public final boolean set(int i4, Vector2 vector2) {
        int i5 = this.locations[i4];
        if (i5 < 0) {
            return false;
        }
        this.program.setUniformf(i5, vector2);
        return true;
    }

    public final boolean set(int i4, Vector3 vector3) {
        int i5 = this.locations[i4];
        if (i5 < 0) {
            return false;
        }
        this.program.setUniformf(i5, vector3);
        return true;
    }
}
