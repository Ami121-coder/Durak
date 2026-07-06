package com.badlogic.gdx.graphics.g3d.shaders;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.VertexAttribute;
import com.badlogic.gdx.graphics.g3d.Attribute;
import com.badlogic.gdx.graphics.g3d.Attributes;
import com.badlogic.gdx.graphics.g3d.Environment;
import com.badlogic.gdx.graphics.g3d.Material;
import com.badlogic.gdx.graphics.g3d.Renderable;
import com.badlogic.gdx.graphics.g3d.Shader;
import com.badlogic.gdx.graphics.g3d.attributes.BlendingAttribute;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.attributes.CubemapAttribute;
import com.badlogic.gdx.graphics.g3d.attributes.DepthTestAttribute;
import com.badlogic.gdx.graphics.g3d.attributes.DirectionalLightsAttribute;
import com.badlogic.gdx.graphics.g3d.attributes.FloatAttribute;
import com.badlogic.gdx.graphics.g3d.attributes.IntAttribute;
import com.badlogic.gdx.graphics.g3d.attributes.PointLightsAttribute;
import com.badlogic.gdx.graphics.g3d.attributes.TextureAttribute;
import com.badlogic.gdx.graphics.g3d.environment.AmbientCubemap;
import com.badlogic.gdx.graphics.g3d.environment.DirectionalLight;
import com.badlogic.gdx.graphics.g3d.environment.PointLight;
import com.badlogic.gdx.graphics.g3d.environment.SpotLight;
import com.badlogic.gdx.graphics.g3d.shaders.BaseShader;
import com.badlogic.gdx.graphics.g3d.utils.RenderContext;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import java.util.Iterator;

/* loaded from: classes.dex */
public class DefaultShader extends BaseShader {
    private static String defaultFragmentShader;
    private static String defaultVertexShader;
    protected final AmbientCubemap ambientCubemap;
    protected final long attributesMask;
    private int[] boneWeightsLocations;
    protected final Config config;
    protected int dirLightsColorOffset;
    protected int dirLightsDirectionOffset;
    protected int dirLightsLoc;
    protected int dirLightsSize;
    protected final DirectionalLight[] directionalLights;
    protected final boolean environmentCubemap;
    protected final boolean lighting;
    private boolean lightsSet;
    private final Matrix3 normalMatrix;
    protected final PointLight[] pointLights;
    protected int pointLightsColorOffset;
    protected int pointLightsIntensityOffset;
    protected int pointLightsLoc;
    protected int pointLightsPositionOffset;
    protected int pointLightsSize;
    private Renderable renderable;
    protected final boolean shadowMap;
    protected final SpotLight[] spotLights;
    protected int spotLightsColorOffset;
    protected int spotLightsCutoffAngleOffset;
    protected int spotLightsDirectionOffset;
    protected int spotLightsExponentOffset;
    protected int spotLightsIntensityOffset;
    protected int spotLightsLoc;
    protected int spotLightsPositionOffset;
    protected int spotLightsSize;
    private final int textureCoordinates;
    private float time;
    private final Vector3 tmpV1;
    public final int u_alphaTest;
    protected final int u_ambientCubemap;
    public final int u_ambientTexture;
    public final int u_ambientUVTransform;
    public final int u_bones;
    public final int u_cameraDirection;
    public final int u_cameraNearFar;
    public final int u_cameraPosition;
    public final int u_cameraUp;
    public final int u_diffuseColor;
    public final int u_diffuseTexture;
    public final int u_diffuseUVTransform;
    protected final int u_dirLights0color;
    protected final int u_dirLights0direction;
    protected final int u_dirLights1color;
    public final int u_emissiveColor;
    public final int u_emissiveTexture;
    public final int u_emissiveUVTransform;
    protected final int u_environmentCubemap;
    protected final int u_fogColor;
    public final int u_normalMatrix;
    public final int u_normalTexture;
    public final int u_normalUVTransform;
    public final int u_opacity;
    protected final int u_pointLights0color;
    protected final int u_pointLights0intensity;
    protected final int u_pointLights0position;
    protected final int u_pointLights1color;
    public final int u_projTrans;
    public final int u_projViewTrans;
    public final int u_projViewWorldTrans;
    public final int u_reflectionColor;
    public final int u_reflectionTexture;
    public final int u_reflectionUVTransform;
    protected final int u_shadowMapProjViewTrans;
    protected final int u_shadowPCFOffset;
    protected final int u_shadowTexture;
    public final int u_shininess;
    public final int u_specularColor;
    public final int u_specularTexture;
    public final int u_specularUVTransform;
    protected final int u_spotLights0color;
    protected final int u_spotLights0cutoffAngle;
    protected final int u_spotLights0direction;
    protected final int u_spotLights0exponent;
    protected final int u_spotLights0intensity;
    protected final int u_spotLights0position;
    protected final int u_spotLights1color;
    public final int u_time;
    public final int u_viewTrans;
    public final int u_viewWorldTrans;
    public final int u_worldTrans;
    private final long vertexMask;
    protected static long implementedFlags = (((BlendingAttribute.Type | TextureAttribute.Diffuse) | ColorAttribute.Diffuse) | ColorAttribute.Specular) | FloatAttribute.Shininess;

    @Deprecated
    public static int defaultCullFace = GL20.GL_BACK;

    @Deprecated
    public static int defaultDepthFunc = GL20.GL_LEQUAL;
    private static final long optionalAttributes = IntAttribute.CullFace | DepthTestAttribute.Type;
    private static final Attributes tmpAttributes = new Attributes();

    /* loaded from: classes.dex */
    public static class Config {
        public int defaultCullFace;
        public int defaultDepthFunc;
        public String fragmentShader;
        public boolean ignoreUnimplemented;
        public int numBoneWeights;
        public int numBones;
        public int numDirectionalLights;
        public int numPointLights;
        public int numSpotLights;
        public String vertexShader;

        public Config() {
            this.vertexShader = null;
            this.fragmentShader = null;
            this.numDirectionalLights = 2;
            this.numPointLights = 5;
            this.numSpotLights = 0;
            this.numBones = 12;
            this.numBoneWeights = 4;
            this.ignoreUnimplemented = true;
            this.defaultCullFace = -1;
            this.defaultDepthFunc = -1;
        }

        public Config(String str, String str2) {
            this.numDirectionalLights = 2;
            this.numPointLights = 5;
            this.numSpotLights = 0;
            this.numBones = 12;
            this.numBoneWeights = 4;
            this.ignoreUnimplemented = true;
            this.defaultCullFace = -1;
            this.defaultDepthFunc = -1;
            this.vertexShader = str;
            this.fragmentShader = str2;
        }
    }

    /* loaded from: classes.dex */
    public static class Inputs {
        public static final BaseShader.Uniform alphaTest;
        public static final BaseShader.Uniform ambientCube;
        public static final BaseShader.Uniform ambientTexture;
        public static final BaseShader.Uniform ambientUVTransform;
        public static final BaseShader.Uniform diffuseTexture;
        public static final BaseShader.Uniform diffuseUVTransform;
        public static final BaseShader.Uniform dirLights;
        public static final BaseShader.Uniform emissiveColor;
        public static final BaseShader.Uniform emissiveTexture;
        public static final BaseShader.Uniform emissiveUVTransform;
        public static final BaseShader.Uniform environmentCubemap;
        public static final BaseShader.Uniform normalTexture;
        public static final BaseShader.Uniform normalUVTransform;
        public static final BaseShader.Uniform pointLights;
        public static final BaseShader.Uniform reflectionColor;
        public static final BaseShader.Uniform reflectionTexture;
        public static final BaseShader.Uniform reflectionUVTransform;
        public static final BaseShader.Uniform specularColor;
        public static final BaseShader.Uniform specularTexture;
        public static final BaseShader.Uniform specularUVTransform;
        public static final BaseShader.Uniform spotLights;
        public static final BaseShader.Uniform projTrans = new BaseShader.Uniform(Application.s("\u086d"));
        public static final BaseShader.Uniform viewTrans = new BaseShader.Uniform(Application.s("\u086e"));
        public static final BaseShader.Uniform projViewTrans = new BaseShader.Uniform(Application.s("\u086f"));
        public static final BaseShader.Uniform cameraPosition = new BaseShader.Uniform(Application.s("ࡰ"));
        public static final BaseShader.Uniform cameraDirection = new BaseShader.Uniform(Application.s("ࡱ"));
        public static final BaseShader.Uniform cameraUp = new BaseShader.Uniform(Application.s("ࡲ"));
        public static final BaseShader.Uniform cameraNearFar = new BaseShader.Uniform(Application.s("ࡳ"));
        public static final BaseShader.Uniform worldTrans = new BaseShader.Uniform(Application.s("ࡴ"));
        public static final BaseShader.Uniform viewWorldTrans = new BaseShader.Uniform(Application.s("ࡵ"));
        public static final BaseShader.Uniform projViewWorldTrans = new BaseShader.Uniform(Application.s("ࡶ"));
        public static final BaseShader.Uniform normalMatrix = new BaseShader.Uniform(Application.s("ࡷ"));
        public static final BaseShader.Uniform bones = new BaseShader.Uniform(Application.s("ࡸ"));
        public static final BaseShader.Uniform shininess = new BaseShader.Uniform(Application.s("ࡹ"), FloatAttribute.Shininess);
        public static final BaseShader.Uniform opacity = new BaseShader.Uniform(Application.s("ࡺ"), BlendingAttribute.Type);
        public static final BaseShader.Uniform diffuseColor = new BaseShader.Uniform(Application.s("ࡻ"), ColorAttribute.Diffuse);

        static {
            long j2 = TextureAttribute.Diffuse;
            diffuseTexture = new BaseShader.Uniform(Application.s("ࡼ"), j2);
            diffuseUVTransform = new BaseShader.Uniform(Application.s("ࡽ"), j2);
            specularColor = new BaseShader.Uniform(Application.s("ࡾ"), ColorAttribute.Specular);
            long j4 = TextureAttribute.Specular;
            specularTexture = new BaseShader.Uniform(Application.s("ࡿ"), j4);
            specularUVTransform = new BaseShader.Uniform(Application.s("ࢀ"), j4);
            emissiveColor = new BaseShader.Uniform(Application.s("ࢁ"), ColorAttribute.Emissive);
            long j5 = TextureAttribute.Emissive;
            emissiveTexture = new BaseShader.Uniform(Application.s("ࢂ"), j5);
            emissiveUVTransform = new BaseShader.Uniform(Application.s("ࢃ"), j5);
            reflectionColor = new BaseShader.Uniform(Application.s("ࢄ"), ColorAttribute.Reflection);
            long j6 = TextureAttribute.Reflection;
            reflectionTexture = new BaseShader.Uniform(Application.s("ࢅ"), j6);
            reflectionUVTransform = new BaseShader.Uniform(Application.s("ࢆ"), j6);
            long j7 = TextureAttribute.Normal;
            normalTexture = new BaseShader.Uniform(Application.s("ࢇ"), j7);
            normalUVTransform = new BaseShader.Uniform(Application.s("࢈"), j7);
            long j8 = TextureAttribute.Ambient;
            ambientTexture = new BaseShader.Uniform(Application.s("ࢉ"), j8);
            ambientUVTransform = new BaseShader.Uniform(Application.s("ࢊ"), j8);
            alphaTest = new BaseShader.Uniform(Application.s("ࢋ"));
            ambientCube = new BaseShader.Uniform(Application.s("ࢌ"));
            dirLights = new BaseShader.Uniform(Application.s("ࢍ"));
            pointLights = new BaseShader.Uniform(Application.s("ࢎ"));
            spotLights = new BaseShader.Uniform(Application.s("\u088f"));
            environmentCubemap = new BaseShader.Uniform(Application.s("\u0890"));
        }
    }

    /* loaded from: classes.dex */
    public static class Setters {
        public static final BaseShader.Setter projTrans = new BaseShader.GlobalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.1
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, baseShader.camera.projection);
            }
        };
        public static final BaseShader.Setter viewTrans = new BaseShader.GlobalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.2
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, baseShader.camera.view);
            }
        };
        public static final BaseShader.Setter projViewTrans = new BaseShader.GlobalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.3
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, baseShader.camera.combined);
            }
        };
        public static final BaseShader.Setter cameraPosition = new BaseShader.GlobalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.4
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                Camera camera = baseShader.camera;
                Vector3 vector3 = camera.position;
                float f4 = vector3.f8840x;
                float f5 = vector3.f8841y;
                float f6 = vector3.f8842z;
                float f7 = camera.far;
                baseShader.set(i4, f4, f5, f6, 1.1881f / (f7 * f7));
            }
        };
        public static final BaseShader.Setter cameraDirection = new BaseShader.GlobalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.5
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, baseShader.camera.direction);
            }
        };
        public static final BaseShader.Setter cameraUp = new BaseShader.GlobalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.6
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, baseShader.camera.up);
            }
        };
        public static final BaseShader.Setter cameraNearFar = new BaseShader.GlobalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.7
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                Camera camera = baseShader.camera;
                baseShader.set(i4, camera.near, camera.far);
            }
        };
        public static final BaseShader.Setter worldTrans = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.8
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, renderable.worldTransform);
            }
        };
        public static final BaseShader.Setter viewWorldTrans = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.9
            final Matrix4 temp = new Matrix4();

            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, this.temp.set(baseShader.camera.view).mul(renderable.worldTransform));
            }
        };
        public static final BaseShader.Setter projViewWorldTrans = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.10
            final Matrix4 temp = new Matrix4();

            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, this.temp.set(baseShader.camera.combined).mul(renderable.worldTransform));
            }
        };
        public static final BaseShader.Setter normalMatrix = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.11
            private final Matrix3 tmpM = new Matrix3();

            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, this.tmpM.set(renderable.worldTransform).inv().transpose());
            }
        };
        public static final BaseShader.Setter shininess = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.12
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, ((FloatAttribute) attributes.get(FloatAttribute.Shininess)).value);
            }
        };
        public static final BaseShader.Setter diffuseColor = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.13
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, ((ColorAttribute) attributes.get(ColorAttribute.Diffuse)).color);
            }
        };
        public static final BaseShader.Setter diffuseTexture = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.14
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, baseShader.context.textureBinder.bind(((TextureAttribute) attributes.get(TextureAttribute.Diffuse)).textureDescription));
            }
        };
        public static final BaseShader.Setter diffuseUVTransform = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.15
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                TextureAttribute textureAttribute = (TextureAttribute) attributes.get(TextureAttribute.Diffuse);
                baseShader.set(i4, textureAttribute.offsetU, textureAttribute.offsetV, textureAttribute.scaleU, textureAttribute.scaleV);
            }
        };
        public static final BaseShader.Setter specularColor = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.16
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, ((ColorAttribute) attributes.get(ColorAttribute.Specular)).color);
            }
        };
        public static final BaseShader.Setter specularTexture = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.17
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, baseShader.context.textureBinder.bind(((TextureAttribute) attributes.get(TextureAttribute.Specular)).textureDescription));
            }
        };
        public static final BaseShader.Setter specularUVTransform = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.18
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                TextureAttribute textureAttribute = (TextureAttribute) attributes.get(TextureAttribute.Specular);
                baseShader.set(i4, textureAttribute.offsetU, textureAttribute.offsetV, textureAttribute.scaleU, textureAttribute.scaleV);
            }
        };
        public static final BaseShader.Setter emissiveColor = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.19
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, ((ColorAttribute) attributes.get(ColorAttribute.Emissive)).color);
            }
        };
        public static final BaseShader.Setter emissiveTexture = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.20
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, baseShader.context.textureBinder.bind(((TextureAttribute) attributes.get(TextureAttribute.Emissive)).textureDescription));
            }
        };
        public static final BaseShader.Setter emissiveUVTransform = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.21
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                TextureAttribute textureAttribute = (TextureAttribute) attributes.get(TextureAttribute.Emissive);
                baseShader.set(i4, textureAttribute.offsetU, textureAttribute.offsetV, textureAttribute.scaleU, textureAttribute.scaleV);
            }
        };
        public static final BaseShader.Setter reflectionColor = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.22
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, ((ColorAttribute) attributes.get(ColorAttribute.Reflection)).color);
            }
        };
        public static final BaseShader.Setter reflectionTexture = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.23
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, baseShader.context.textureBinder.bind(((TextureAttribute) attributes.get(TextureAttribute.Reflection)).textureDescription));
            }
        };
        public static final BaseShader.Setter reflectionUVTransform = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.24
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                TextureAttribute textureAttribute = (TextureAttribute) attributes.get(TextureAttribute.Reflection);
                baseShader.set(i4, textureAttribute.offsetU, textureAttribute.offsetV, textureAttribute.scaleU, textureAttribute.scaleV);
            }
        };
        public static final BaseShader.Setter normalTexture = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.25
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, baseShader.context.textureBinder.bind(((TextureAttribute) attributes.get(TextureAttribute.Normal)).textureDescription));
            }
        };
        public static final BaseShader.Setter normalUVTransform = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.26
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                TextureAttribute textureAttribute = (TextureAttribute) attributes.get(TextureAttribute.Normal);
                baseShader.set(i4, textureAttribute.offsetU, textureAttribute.offsetV, textureAttribute.scaleU, textureAttribute.scaleV);
            }
        };
        public static final BaseShader.Setter ambientTexture = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.27
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                baseShader.set(i4, baseShader.context.textureBinder.bind(((TextureAttribute) attributes.get(TextureAttribute.Ambient)).textureDescription));
            }
        };
        public static final BaseShader.Setter ambientUVTransform = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.28
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                TextureAttribute textureAttribute = (TextureAttribute) attributes.get(TextureAttribute.Ambient);
                baseShader.set(i4, textureAttribute.offsetU, textureAttribute.offsetV, textureAttribute.scaleU, textureAttribute.scaleV);
            }
        };
        public static final BaseShader.Setter environmentCubemap = new BaseShader.LocalSetter() { // from class: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Setters.29
            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                long j2 = CubemapAttribute.EnvironmentMap;
                if (attributes.has(j2)) {
                    baseShader.set(i4, baseShader.context.textureBinder.bind(((CubemapAttribute) attributes.get(j2)).textureDescription));
                }
            }
        };

        /* loaded from: classes.dex */
        public static class ACubemap extends BaseShader.LocalSetter {
            private static final float[] ones = {1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f};
            private static final Vector3 tmpV1 = new Vector3();
            private final AmbientCubemap cacheAmbientCubemap = new AmbientCubemap();
            public final int dirLightsOffset;
            public final int pointLightsOffset;

            public ACubemap(int i4, int i5) {
                this.dirLightsOffset = i4;
                this.pointLightsOffset = i5;
            }

            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                if (renderable.environment == null) {
                    ShaderProgram shaderProgram = baseShader.program;
                    int loc = baseShader.loc(i4);
                    float[] fArr = ones;
                    shaderProgram.setUniform3fv(loc, fArr, 0, fArr.length);
                    return;
                }
                renderable.worldTransform.getTranslation(tmpV1);
                long j2 = ColorAttribute.AmbientLight;
                if (attributes.has(j2)) {
                    this.cacheAmbientCubemap.set(((ColorAttribute) attributes.get(j2)).color);
                }
                long j4 = DirectionalLightsAttribute.Type;
                if (attributes.has(j4)) {
                    Array<DirectionalLight> array = ((DirectionalLightsAttribute) attributes.get(j4)).lights;
                    for (int i5 = this.dirLightsOffset; i5 < array.size; i5++) {
                        this.cacheAmbientCubemap.add(array.get(i5).color, array.get(i5).direction);
                    }
                }
                long j5 = PointLightsAttribute.Type;
                if (attributes.has(j5)) {
                    Array<PointLight> array2 = ((PointLightsAttribute) attributes.get(j5)).lights;
                    for (int i6 = this.pointLightsOffset; i6 < array2.size; i6++) {
                        this.cacheAmbientCubemap.add(array2.get(i6).color, array2.get(i6).position, tmpV1, array2.get(i6).intensity);
                    }
                }
                this.cacheAmbientCubemap.clamp();
                ShaderProgram shaderProgram2 = baseShader.program;
                int loc2 = baseShader.loc(i4);
                float[] fArr2 = this.cacheAmbientCubemap.data;
                shaderProgram2.setUniform3fv(loc2, fArr2, 0, fArr2.length);
            }
        }

        /* loaded from: classes.dex */
        public static class Bones extends BaseShader.LocalSetter {
            private static final Matrix4 idtMatrix = new Matrix4();
            public final float[] bones;

            public Bones(int i4) {
                this.bones = new float[i4 * 16];
            }

            @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader.Setter
            public void set(BaseShader baseShader, int i4, Renderable renderable, Attributes attributes) {
                Matrix4 matrix4;
                int i5 = 0;
                while (true) {
                    float[] fArr = this.bones;
                    if (i5 >= fArr.length) {
                        ShaderProgram shaderProgram = baseShader.program;
                        int loc = baseShader.loc(i4);
                        float[] fArr2 = this.bones;
                        shaderProgram.setUniformMatrix4fv(loc, fArr2, 0, fArr2.length);
                        return;
                    }
                    int i6 = i5 / 16;
                    Matrix4[] matrix4Arr = renderable.bones;
                    if (matrix4Arr == null || i6 >= matrix4Arr.length || (matrix4 = matrix4Arr[i6]) == null) {
                        System.arraycopy(idtMatrix.val, 0, fArr, i5, 16);
                    } else {
                        System.arraycopy(matrix4.val, 0, fArr, i5, 16);
                    }
                    i5 += 16;
                }
            }
        }
    }

    public DefaultShader(Renderable renderable) {
        this(renderable, new Config());
    }

    public DefaultShader(Renderable renderable, Config config) {
        this(renderable, config, createPrefix(renderable, config));
    }

    public DefaultShader(Renderable renderable, Config config, ShaderProgram shaderProgram) {
        int i4;
        int i5;
        int i6;
        this.u_dirLights0color = register(new BaseShader.Uniform(Application.s("\u0891")));
        this.u_dirLights0direction = register(new BaseShader.Uniform(Application.s("\u0892")));
        this.u_dirLights1color = register(new BaseShader.Uniform(Application.s("\u0893")));
        this.u_pointLights0color = register(new BaseShader.Uniform(Application.s("\u0894")));
        this.u_pointLights0position = register(new BaseShader.Uniform(Application.s("\u0895")));
        this.u_pointLights0intensity = register(new BaseShader.Uniform(Application.s("\u0896")));
        this.u_pointLights1color = register(new BaseShader.Uniform(Application.s("\u0897")));
        this.u_spotLights0color = register(new BaseShader.Uniform(Application.s("࢘")));
        this.u_spotLights0position = register(new BaseShader.Uniform(Application.s("࢙")));
        this.u_spotLights0intensity = register(new BaseShader.Uniform(Application.s("࢚")));
        this.u_spotLights0direction = register(new BaseShader.Uniform(Application.s("࢛")));
        this.u_spotLights0cutoffAngle = register(new BaseShader.Uniform(Application.s("࢜")));
        this.u_spotLights0exponent = register(new BaseShader.Uniform(Application.s("࢝")));
        this.u_spotLights1color = register(new BaseShader.Uniform(Application.s("࢞")));
        this.u_fogColor = register(new BaseShader.Uniform(Application.s("࢟")));
        this.u_shadowMapProjViewTrans = register(new BaseShader.Uniform(Application.s("ࢠ")));
        this.u_shadowTexture = register(new BaseShader.Uniform(Application.s("ࢡ")));
        this.u_shadowPCFOffset = register(new BaseShader.Uniform(Application.s("ࢢ")));
        this.ambientCubemap = new AmbientCubemap();
        this.normalMatrix = new Matrix3();
        this.tmpV1 = new Vector3();
        Attributes combineAttributes = combineAttributes(renderable);
        this.config = config;
        this.program = shaderProgram;
        int i7 = 0;
        boolean z4 = renderable.environment != null;
        this.lighting = z4;
        long j2 = CubemapAttribute.EnvironmentMap;
        this.environmentCubemap = combineAttributes.has(j2) || (z4 && combineAttributes.has(j2));
        this.shadowMap = z4 && renderable.environment.shadowMap != null;
        this.renderable = renderable;
        this.attributesMask = combineAttributes.getMask() | optionalAttributes;
        this.vertexMask = renderable.meshPart.mesh.getVertexAttributes().getMaskWithSizePacked();
        this.textureCoordinates = renderable.meshPart.mesh.getVertexAttributes().getTextureCoordinates();
        this.directionalLights = new DirectionalLight[(!z4 || (i6 = config.numDirectionalLights) <= 0) ? 0 : i6];
        int i8 = 0;
        while (true) {
            DirectionalLight[] directionalLightArr = this.directionalLights;
            if (i8 >= directionalLightArr.length) {
                break;
            }
            directionalLightArr[i8] = new DirectionalLight();
            i8++;
        }
        this.pointLights = new PointLight[(!this.lighting || (i5 = config.numPointLights) <= 0) ? 0 : i5];
        int i9 = 0;
        while (true) {
            PointLight[] pointLightArr = this.pointLights;
            if (i9 >= pointLightArr.length) {
                break;
            }
            pointLightArr[i9] = new PointLight();
            i9++;
        }
        this.spotLights = new SpotLight[(!this.lighting || (i4 = config.numSpotLights) <= 0) ? 0 : i4];
        while (true) {
            SpotLight[] spotLightArr = this.spotLights;
            if (i7 >= spotLightArr.length) {
                break;
            }
            spotLightArr[i7] = new SpotLight();
            i7++;
        }
        if (!config.ignoreUnimplemented) {
            long j4 = implementedFlags;
            long j5 = this.attributesMask;
            if ((j4 & j5) != j5) {
                throw new GdxRuntimeException(Application.s("ࢣ") + this.attributesMask + Application.s("ࢤ"));
            }
        }
        Matrix4[] matrix4Arr = renderable.bones;
        String s4 = Application.s("ࢥ");
        if (matrix4Arr != null && matrix4Arr.length > config.numBones) {
            throw new GdxRuntimeException(Application.s("ࢦ") + renderable.bones.length + s4 + config.numBones);
        }
        int boneWeights = renderable.meshPart.mesh.getVertexAttributes().getBoneWeights();
        int i10 = config.numBoneWeights;
        if (boneWeights > i10) {
            throw new GdxRuntimeException(Application.s("ࢨ") + boneWeights + s4 + config.numBoneWeights);
        }
        if (renderable.bones != null) {
            this.boneWeightsLocations = new int[i10];
        }
        this.u_projTrans = register(Inputs.projTrans, Setters.projTrans);
        this.u_viewTrans = register(Inputs.viewTrans, Setters.viewTrans);
        this.u_projViewTrans = register(Inputs.projViewTrans, Setters.projViewTrans);
        this.u_cameraPosition = register(Inputs.cameraPosition, Setters.cameraPosition);
        this.u_cameraDirection = register(Inputs.cameraDirection, Setters.cameraDirection);
        this.u_cameraUp = register(Inputs.cameraUp, Setters.cameraUp);
        this.u_cameraNearFar = register(Inputs.cameraNearFar, Setters.cameraNearFar);
        this.u_time = register(new BaseShader.Uniform(Application.s("ࢧ")));
        this.u_worldTrans = register(Inputs.worldTrans, Setters.worldTrans);
        this.u_viewWorldTrans = register(Inputs.viewWorldTrans, Setters.viewWorldTrans);
        this.u_projViewWorldTrans = register(Inputs.projViewWorldTrans, Setters.projViewWorldTrans);
        this.u_normalMatrix = register(Inputs.normalMatrix, Setters.normalMatrix);
        this.u_bones = (renderable.bones == null || config.numBones <= 0) ? -1 : register(Inputs.bones, new Setters.Bones(config.numBones));
        this.u_shininess = register(Inputs.shininess, Setters.shininess);
        this.u_opacity = register(Inputs.opacity);
        this.u_diffuseColor = register(Inputs.diffuseColor, Setters.diffuseColor);
        this.u_diffuseTexture = register(Inputs.diffuseTexture, Setters.diffuseTexture);
        this.u_diffuseUVTransform = register(Inputs.diffuseUVTransform, Setters.diffuseUVTransform);
        this.u_specularColor = register(Inputs.specularColor, Setters.specularColor);
        this.u_specularTexture = register(Inputs.specularTexture, Setters.specularTexture);
        this.u_specularUVTransform = register(Inputs.specularUVTransform, Setters.specularUVTransform);
        this.u_emissiveColor = register(Inputs.emissiveColor, Setters.emissiveColor);
        this.u_emissiveTexture = register(Inputs.emissiveTexture, Setters.emissiveTexture);
        this.u_emissiveUVTransform = register(Inputs.emissiveUVTransform, Setters.emissiveUVTransform);
        this.u_reflectionColor = register(Inputs.reflectionColor, Setters.reflectionColor);
        this.u_reflectionTexture = register(Inputs.reflectionTexture, Setters.reflectionTexture);
        this.u_reflectionUVTransform = register(Inputs.reflectionUVTransform, Setters.reflectionUVTransform);
        this.u_normalTexture = register(Inputs.normalTexture, Setters.normalTexture);
        this.u_normalUVTransform = register(Inputs.normalUVTransform, Setters.normalUVTransform);
        this.u_ambientTexture = register(Inputs.ambientTexture, Setters.ambientTexture);
        this.u_ambientUVTransform = register(Inputs.ambientUVTransform, Setters.ambientUVTransform);
        this.u_alphaTest = register(Inputs.alphaTest);
        this.u_ambientCubemap = this.lighting ? register(Inputs.ambientCube, new Setters.ACubemap(config.numDirectionalLights, config.numPointLights)) : -1;
        this.u_environmentCubemap = this.environmentCubemap ? register(Inputs.environmentCubemap, Setters.environmentCubemap) : -1;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public DefaultShader(com.badlogic.gdx.graphics.g3d.Renderable r8, com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.Config r9, java.lang.String r10) {
        /*
            r7 = this;
            java.lang.String r0 = r9.vertexShader
            if (r0 == 0) goto L6
        L4:
            r5 = r0
            goto Lb
        L6:
            java.lang.String r0 = getDefaultVertexShader()
            goto L4
        Lb:
            java.lang.String r0 = r9.fragmentShader
            if (r0 == 0) goto L11
        Lf:
            r6 = r0
            goto L16
        L11:
            java.lang.String r0 = getDefaultFragmentShader()
            goto Lf
        L16:
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r1.<init>(r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.<init>(com.badlogic.gdx.graphics.g3d.Renderable, com.badlogic.gdx.graphics.g3d.shaders.DefaultShader$Config, java.lang.String):void");
    }

    public DefaultShader(Renderable renderable, Config config, String str, String str2, String str3) {
        this(renderable, config, new ShaderProgram(str + str2, str + str3));
    }

    private static final boolean and(long j2, long j4) {
        return (j2 & j4) == j4;
    }

    private static final long combineAttributeMasks(Renderable renderable) {
        Environment environment = renderable.environment;
        long mask = environment != null ? environment.getMask() : 0L;
        Material material = renderable.material;
        return material != null ? mask | material.getMask() : mask;
    }

    private static final Attributes combineAttributes(Renderable renderable) {
        Attributes attributes = tmpAttributes;
        attributes.clear();
        Environment environment = renderable.environment;
        if (environment != null) {
            attributes.set(environment);
        }
        Material material = renderable.material;
        if (material != null) {
            attributes.set(material);
        }
        return attributes;
    }

    public static String createPrefix(Renderable renderable, Config config) {
        String s4;
        Attributes combineAttributes = combineAttributes(renderable);
        long mask = combineAttributes.getMask();
        long mask2 = renderable.meshPart.mesh.getVertexAttributes().getMask();
        String str = and(mask2, 1L) ? "" + Application.s("ࢩ") : "";
        if (or(mask2, 6L)) {
            str = str + Application.s("ࢪ");
        }
        if (and(mask2, 256L)) {
            str = str + Application.s("ࢫ");
        }
        if (and(mask2, 128L)) {
            str = str + Application.s("ࢬ");
        }
        if (and(mask2, 8L)) {
            str = str + Application.s("ࢭ");
        }
        boolean and = and(mask2, 8L);
        String s5 = Application.s("ࢮ");
        if ((and || and(mask2, 384L)) && renderable.environment != null) {
            String str2 = ((((str + Application.s("ࢯ")) + Application.s("ࢰ")) + Application.s("ࢱ") + config.numDirectionalLights + s5) + Application.s("ࢲ") + config.numPointLights + s5) + Application.s("ࢳ") + config.numSpotLights + s5;
            if (combineAttributes.has(ColorAttribute.Fog)) {
                str2 = str2 + Application.s("ࢴ");
            }
            if (renderable.environment.shadowMap != null) {
                str2 = str2 + Application.s("ࢵ");
            }
            str = str2;
            if (combineAttributes.has(CubemapAttribute.EnvironmentMap)) {
                str = str + Application.s("ࢶ");
            }
        }
        int size = renderable.meshPart.mesh.getVertexAttributes().size();
        int i4 = 0;
        while (true) {
            s4 = Application.s("ࢷ");
            if (i4 >= size) {
                break;
            }
            VertexAttribute vertexAttribute = renderable.meshPart.mesh.getVertexAttributes().get(i4);
            if (vertexAttribute.usage == 16) {
                str = str + Application.s("ࢸ") + vertexAttribute.unit + s4;
            }
            i4++;
        }
        if (renderable.bones != null) {
            for (int i5 = 0; i5 < config.numBoneWeights; i5++) {
                str = str + Application.s("ࢹ") + i5 + s4;
            }
        }
        long j2 = BlendingAttribute.Type;
        if ((mask & j2) == j2) {
            str = str + Application.s("ࢺ");
        }
        long j4 = TextureAttribute.Diffuse;
        if ((mask & j4) == j4) {
            str = (str + Application.s("ࢻ")) + Application.s("ࢼ");
        }
        long j5 = TextureAttribute.Specular;
        if ((mask & j5) == j5) {
            str = (str + Application.s("ࢽ")) + Application.s("ࢾ");
        }
        long j6 = TextureAttribute.Normal;
        if ((mask & j6) == j6) {
            str = (str + Application.s("ࢿ")) + Application.s("ࣀ");
        }
        long j7 = TextureAttribute.Emissive;
        if ((mask & j7) == j7) {
            str = (str + Application.s("ࣁ")) + Application.s("ࣂ");
        }
        long j8 = TextureAttribute.Reflection;
        if ((mask & j8) == j8) {
            str = (str + Application.s("ࣃ")) + Application.s("ࣄ");
        }
        long j9 = TextureAttribute.Ambient;
        if ((mask & j9) == j9) {
            str = (str + Application.s("ࣅ")) + Application.s("ࣆ");
        }
        long j10 = ColorAttribute.Diffuse;
        if ((mask & j10) == j10) {
            str = str + Application.s("ࣇ");
        }
        long j11 = ColorAttribute.Specular;
        if ((mask & j11) == j11) {
            str = str + Application.s("ࣈ");
        }
        long j12 = ColorAttribute.Emissive;
        if ((mask & j12) == j12) {
            str = str + Application.s("ࣉ");
        }
        long j13 = ColorAttribute.Reflection;
        if ((mask & j13) == j13) {
            str = str + Application.s("࣊");
        }
        long j14 = FloatAttribute.Shininess;
        if ((mask & j14) == j14) {
            str = str + Application.s("࣋");
        }
        long j15 = FloatAttribute.AlphaTest;
        if ((mask & j15) == j15) {
            str = str + Application.s("࣌");
        }
        if (renderable.bones == null || config.numBones <= 0) {
            return str;
        }
        return str + Application.s("࣍") + config.numBones + s5;
    }

    public static String getDefaultFragmentShader() {
        if (defaultFragmentShader == null) {
            defaultFragmentShader = Gdx.files.classpath(Application.s("࣎")).readString();
        }
        return defaultFragmentShader;
    }

    public static String getDefaultVertexShader() {
        if (defaultVertexShader == null) {
            defaultVertexShader = Gdx.files.classpath(Application.s("࣏")).readString();
        }
        return defaultVertexShader;
    }

    private static final boolean or(long j2, long j4) {
        return (j2 & j4) != 0;
    }

    @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader, com.badlogic.gdx.graphics.g3d.Shader
    public void begin(Camera camera, RenderContext renderContext) {
        super.begin(camera, renderContext);
        for (DirectionalLight directionalLight : this.directionalLights) {
            directionalLight.set(0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f);
        }
        for (PointLight pointLight : this.pointLights) {
            pointLight.set(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
        }
        for (SpotLight spotLight : this.spotLights) {
            spotLight.set(0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 0.0f, 1.0f, 0.0f);
        }
        this.lightsSet = false;
        if (has(this.u_time)) {
            int i4 = this.u_time;
            float deltaTime = this.time + Gdx.graphics.getDeltaTime();
            this.time = deltaTime;
            set(i4, deltaTime);
        }
        int[] iArr = this.boneWeightsLocations;
        if (iArr != null) {
            for (int i5 : iArr) {
                if (i5 >= 0) {
                    Gdx.gl.glVertexAttrib2f(i5, 0.0f, 0.0f);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c1 A[EDGE_INSN: B:27:0x00c1->B:40:0x00c1 BREAK  A[LOOP:0: B:13:0x003b->B:23:0x00bd], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0150 A[EDGE_INSN: B:60:0x0150->B:69:0x0150 BREAK  A[LOOP:1: B:43:0x00c6->B:53:0x014c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0203 A[EDGE_INSN: B:88:0x0203->B:97:0x0203 BREAK  A[LOOP:2: B:71:0x0154->B:81:0x01ff], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ff A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void bindLights(com.badlogic.gdx.graphics.g3d.Renderable r14, com.badlogic.gdx.graphics.g3d.Attributes r15) {
        /*
            Method dump skipped, instructions count: 588
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.g3d.shaders.DefaultShader.bindLights(com.badlogic.gdx.graphics.g3d.Renderable, com.badlogic.gdx.graphics.g3d.Attributes):void");
    }

    protected void bindMaterial(Attributes attributes) {
        Config config = this.config;
        int i4 = config.defaultCullFace;
        if (i4 == -1) {
            i4 = defaultCullFace;
        }
        int i5 = config.defaultDepthFunc;
        if (i5 == -1) {
            i5 = defaultDepthFunc;
        }
        Iterator<Attribute> it = attributes.iterator();
        float f4 = 0.0f;
        float f5 = 1.0f;
        boolean z4 = true;
        while (it.hasNext()) {
            Attribute next = it.next();
            long j2 = next.type;
            if (BlendingAttribute.is(j2)) {
                BlendingAttribute blendingAttribute = (BlendingAttribute) next;
                this.context.setBlending(true, blendingAttribute.sourceFunction, blendingAttribute.destFunction);
                set(this.u_opacity, blendingAttribute.opacity);
            } else {
                long j4 = IntAttribute.CullFace;
                if ((j2 & j4) == j4) {
                    i4 = ((IntAttribute) next).value;
                } else {
                    long j5 = FloatAttribute.AlphaTest;
                    if ((j2 & j5) == j5) {
                        set(this.u_alphaTest, ((FloatAttribute) next).value);
                    } else {
                        long j6 = DepthTestAttribute.Type;
                        if ((j2 & j6) == j6) {
                            DepthTestAttribute depthTestAttribute = (DepthTestAttribute) next;
                            i5 = depthTestAttribute.depthFunc;
                            f4 = depthTestAttribute.depthRangeNear;
                            f5 = depthTestAttribute.depthRangeFar;
                            z4 = depthTestAttribute.depthMask;
                        } else if (!this.config.ignoreUnimplemented) {
                            throw new GdxRuntimeException(Application.s("࣐") + next.toString());
                        }
                    }
                }
            }
        }
        this.context.setCullFace(i4);
        this.context.setDepthTest(i5, f4, f5);
        this.context.setDepthMask(z4);
    }

    @Override // com.badlogic.gdx.graphics.g3d.Shader
    public boolean canRender(Renderable renderable) {
        Matrix4[] matrix4Arr = renderable.bones;
        if ((matrix4Arr != null && (matrix4Arr.length > this.config.numBones || renderable.meshPart.mesh.getVertexAttributes().getBoneWeights() > this.config.numBoneWeights)) || renderable.meshPart.mesh.getVertexAttributes().getTextureCoordinates() != this.textureCoordinates) {
            return false;
        }
        if (this.attributesMask == (combineAttributeMasks(renderable) | optionalAttributes) && this.vertexMask == renderable.meshPart.mesh.getVertexAttributes().getMaskWithSizePacked()) {
            return (renderable.environment != null) == this.lighting;
        }
        return false;
    }

    @Override // com.badlogic.gdx.graphics.g3d.Shader
    public int compareTo(Shader shader) {
        return shader == null ? -1 : 0;
    }

    @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader, com.badlogic.gdx.utils.Disposable
    public void dispose() {
        this.program.dispose();
        super.dispose();
    }

    @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader, com.badlogic.gdx.graphics.g3d.Shader
    public void end() {
        super.end();
    }

    public boolean equals(DefaultShader defaultShader) {
        return defaultShader == this;
    }

    public boolean equals(Object obj) {
        return (obj instanceof DefaultShader) && equals((DefaultShader) obj);
    }

    public int getDefaultCullFace() {
        int i4 = this.config.defaultCullFace;
        return i4 == -1 ? defaultCullFace : i4;
    }

    public int getDefaultDepthFunc() {
        int i4 = this.config.defaultDepthFunc;
        return i4 == -1 ? defaultDepthFunc : i4;
    }

    @Override // com.badlogic.gdx.graphics.g3d.Shader
    public void init() {
        ShaderProgram shaderProgram = this.program;
        this.program = null;
        init(shaderProgram, this.renderable);
        this.renderable = null;
        this.dirLightsLoc = loc(this.u_dirLights0color);
        this.dirLightsColorOffset = loc(this.u_dirLights0color) - this.dirLightsLoc;
        this.dirLightsDirectionOffset = loc(this.u_dirLights0direction) - this.dirLightsLoc;
        int loc = loc(this.u_dirLights1color) - this.dirLightsLoc;
        this.dirLightsSize = loc;
        int i4 = 0;
        if (loc < 0) {
            this.dirLightsSize = 0;
        }
        this.pointLightsLoc = loc(this.u_pointLights0color);
        this.pointLightsColorOffset = loc(this.u_pointLights0color) - this.pointLightsLoc;
        this.pointLightsPositionOffset = loc(this.u_pointLights0position) - this.pointLightsLoc;
        this.pointLightsIntensityOffset = has(this.u_pointLights0intensity) ? loc(this.u_pointLights0intensity) - this.pointLightsLoc : -1;
        int loc2 = loc(this.u_pointLights1color) - this.pointLightsLoc;
        this.pointLightsSize = loc2;
        if (loc2 < 0) {
            this.pointLightsSize = 0;
        }
        this.spotLightsLoc = loc(this.u_spotLights0color);
        this.spotLightsColorOffset = loc(this.u_spotLights0color) - this.spotLightsLoc;
        this.spotLightsPositionOffset = loc(this.u_spotLights0position) - this.spotLightsLoc;
        this.spotLightsDirectionOffset = loc(this.u_spotLights0direction) - this.spotLightsLoc;
        this.spotLightsIntensityOffset = has(this.u_spotLights0intensity) ? loc(this.u_spotLights0intensity) - this.spotLightsLoc : -1;
        this.spotLightsCutoffAngleOffset = loc(this.u_spotLights0cutoffAngle) - this.spotLightsLoc;
        this.spotLightsExponentOffset = loc(this.u_spotLights0exponent) - this.spotLightsLoc;
        int loc3 = loc(this.u_spotLights1color) - this.spotLightsLoc;
        this.spotLightsSize = loc3;
        if (loc3 < 0) {
            this.spotLightsSize = 0;
        }
        if (this.boneWeightsLocations == null) {
            return;
        }
        while (true) {
            int[] iArr = this.boneWeightsLocations;
            if (i4 >= iArr.length) {
                return;
            }
            iArr[i4] = shaderProgram.getAttributeLocation(Application.s("࣑") + i4);
            i4++;
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.shaders.BaseShader
    public void render(Renderable renderable, Attributes attributes) {
        if (!attributes.has(BlendingAttribute.Type)) {
            this.context.setBlending(false, GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        }
        bindMaterial(attributes);
        if (this.lighting) {
            bindLights(renderable, attributes);
        }
        super.render(renderable, attributes);
    }

    public void setDefaultCullFace(int i4) {
        this.config.defaultCullFace = i4;
    }

    public void setDefaultDepthFunc(int i4) {
        this.config.defaultDepthFunc = i4;
    }
}
