package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.math.Vector4;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.ObjectIntMap;
import com.badlogic.gdx.utils.ObjectMap;
import com.google.android.play.core.common.Application;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* loaded from: classes.dex */
public class ShaderProgram implements Disposable {
    public static boolean pedantic = true;
    private String[] attributeNames;
    private final ObjectIntMap<String> attributeSizes;
    private final ObjectIntMap<String> attributeTypes;
    private final ObjectIntMap<String> attributes;
    private int fragmentShaderHandle;
    private final String fragmentShaderSource;
    private boolean invalidated;
    private boolean isCompiled;
    private String log;
    private final FloatBuffer matrix;
    IntBuffer params;
    private int program;
    private int refCount;
    IntBuffer type;
    private String[] uniformNames;
    private final ObjectIntMap<String> uniformSizes;
    private final ObjectIntMap<String> uniformTypes;
    private final ObjectIntMap<String> uniforms;
    private int vertexShaderHandle;
    private final String vertexShaderSource;
    public static final String BINORMAL_ATTRIBUTE = Application.s("ক");
    public static final String POSITION_ATTRIBUTE = Application.s("খ");
    public static final String TEXCOORD_ATTRIBUTE = Application.s("গ");
    public static final String COLOR_ATTRIBUTE = Application.s("ঘ");
    public static String prependVertexCode = "";
    public static String prependFragmentCode = "";
    public static final String TANGENT_ATTRIBUTE = Application.s("ঙ");
    public static final String BONEWEIGHT_ATTRIBUTE = Application.s("চ");
    public static final String NORMAL_ATTRIBUTE = Application.s("ছ");
    private static final ObjectMap<com.badlogic.gdx.Application, Array<ShaderProgram>> shaders = new ObjectMap<>();
    static final IntBuffer intbuf = BufferUtils.newIntBuffer(1);

    public ShaderProgram(FileHandle fileHandle, FileHandle fileHandle2) {
        this(fileHandle.readString(), fileHandle2.readString());
    }

    public ShaderProgram(String str, String str2) {
        this.log = "";
        this.uniforms = new ObjectIntMap<>();
        this.uniformTypes = new ObjectIntMap<>();
        this.uniformSizes = new ObjectIntMap<>();
        this.attributes = new ObjectIntMap<>();
        this.attributeTypes = new ObjectIntMap<>();
        this.attributeSizes = new ObjectIntMap<>();
        this.refCount = 0;
        this.params = BufferUtils.newIntBuffer(1);
        this.type = BufferUtils.newIntBuffer(1);
        if (str == null) {
            throw new IllegalArgumentException(Application.s("ঝ"));
        }
        if (str2 == null) {
            throw new IllegalArgumentException(Application.s("জ"));
        }
        String str3 = prependVertexCode;
        if (str3 != null && str3.length() > 0) {
            str = prependVertexCode + str;
        }
        String str4 = prependFragmentCode;
        if (str4 != null && str4.length() > 0) {
            str2 = prependFragmentCode + str2;
        }
        this.vertexShaderSource = str;
        this.fragmentShaderSource = str2;
        this.matrix = BufferUtils.newFloatBuffer(16);
        compileShaders(str, str2);
        if (isCompiled()) {
            fetchAttributes();
            fetchUniforms();
            addManagedShader(Gdx.app, this);
        }
    }

    private void addManagedShader(com.badlogic.gdx.Application application, ShaderProgram shaderProgram) {
        ObjectMap<com.badlogic.gdx.Application, Array<ShaderProgram>> objectMap = shaders;
        Array<ShaderProgram> array = objectMap.get(application);
        if (array == null) {
            array = new Array<>();
        }
        array.add(shaderProgram);
        objectMap.put(application, array);
    }

    private void checkManaged() {
        if (this.invalidated) {
            compileShaders(this.vertexShaderSource, this.fragmentShaderSource);
            this.invalidated = false;
        }
    }

    public static void clearAllShaderPrograms(com.badlogic.gdx.Application application) {
        shaders.remove(application);
    }

    private void compileShaders(String str, String str2) {
        this.vertexShaderHandle = loadShader(GL20.GL_VERTEX_SHADER, str);
        int loadShader = loadShader(GL20.GL_FRAGMENT_SHADER, str2);
        this.fragmentShaderHandle = loadShader;
        if (this.vertexShaderHandle == -1 || loadShader == -1) {
            this.isCompiled = false;
            return;
        }
        int linkProgram = linkProgram(createProgram());
        this.program = linkProgram;
        if (linkProgram == -1) {
            this.isCompiled = false;
        } else {
            this.isCompiled = true;
        }
    }

    private int fetchAttributeLocation(String str) {
        GL20 gl20 = Gdx.gl20;
        int i4 = this.attributes.get(str, -2);
        if (i4 != -2) {
            return i4;
        }
        int glGetAttribLocation = gl20.glGetAttribLocation(this.program, str);
        this.attributes.put(str, glGetAttribLocation);
        return glGetAttribLocation;
    }

    private void fetchAttributes() {
        this.params.clear();
        Gdx.gl20.glGetProgramiv(this.program, GL20.GL_ACTIVE_ATTRIBUTES, this.params);
        int i4 = this.params.get(0);
        this.attributeNames = new String[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            this.params.clear();
            this.params.put(0, 1);
            this.type.clear();
            String glGetActiveAttrib = Gdx.gl20.glGetActiveAttrib(this.program, i5, this.params, this.type);
            this.attributes.put(glGetActiveAttrib, Gdx.gl20.glGetAttribLocation(this.program, glGetActiveAttrib));
            this.attributeTypes.put(glGetActiveAttrib, this.type.get(0));
            this.attributeSizes.put(glGetActiveAttrib, this.params.get(0));
            this.attributeNames[i5] = glGetActiveAttrib;
        }
    }

    private int fetchUniformLocation(String str) {
        return fetchUniformLocation(str, pedantic);
    }

    private void fetchUniforms() {
        this.params.clear();
        Gdx.gl20.glGetProgramiv(this.program, GL20.GL_ACTIVE_UNIFORMS, this.params);
        int i4 = this.params.get(0);
        this.uniformNames = new String[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            this.params.clear();
            this.params.put(0, 1);
            this.type.clear();
            String glGetActiveUniform = Gdx.gl20.glGetActiveUniform(this.program, i5, this.params, this.type);
            this.uniforms.put(glGetActiveUniform, Gdx.gl20.glGetUniformLocation(this.program, glGetActiveUniform));
            this.uniformTypes.put(glGetActiveUniform, this.type.get(0));
            this.uniformSizes.put(glGetActiveUniform, this.params.get(0));
            this.uniformNames[i5] = glGetActiveUniform;
        }
    }

    public static String getManagedStatus() {
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("ঞ"));
        ObjectMap.Keys<com.badlogic.gdx.Application> it = shaders.keys().iterator();
        while (it.hasNext()) {
            sb.append(shaders.get(it.next()).size);
            sb.append(Application.s("ট"));
        }
        sb.append(Application.s("ঠ"));
        return sb.toString();
    }

    public static int getNumManagedShaderPrograms() {
        return shaders.get(Gdx.app).size;
    }

    public static void invalidateAllShaderPrograms(com.badlogic.gdx.Application application) {
        Array<ShaderProgram> array;
        if (Gdx.gl20 == null || (array = shaders.get(application)) == null) {
            return;
        }
        for (int i4 = 0; i4 < array.size; i4++) {
            array.get(i4).invalidated = true;
            array.get(i4).checkManaged();
        }
    }

    private int linkProgram(int i4) {
        GL20 gl20 = Gdx.gl20;
        if (i4 == -1) {
            return -1;
        }
        gl20.glAttachShader(i4, this.vertexShaderHandle);
        gl20.glAttachShader(i4, this.fragmentShaderHandle);
        gl20.glLinkProgram(i4);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(4);
        allocateDirect.order(ByteOrder.nativeOrder());
        IntBuffer asIntBuffer = allocateDirect.asIntBuffer();
        gl20.glGetProgramiv(i4, GL20.GL_LINK_STATUS, asIntBuffer);
        if (asIntBuffer.get(0) != 0) {
            return i4;
        }
        this.log = Gdx.gl20.glGetProgramInfoLog(i4);
        return -1;
    }

    private int loadShader(int i4, String str) {
        GL20 gl20 = Gdx.gl20;
        IntBuffer newIntBuffer = BufferUtils.newIntBuffer(1);
        int glCreateShader = gl20.glCreateShader(i4);
        if (glCreateShader == 0) {
            return -1;
        }
        gl20.glShaderSource(glCreateShader, str);
        gl20.glCompileShader(glCreateShader);
        gl20.glGetShaderiv(glCreateShader, GL20.GL_COMPILE_STATUS, newIntBuffer);
        if (newIntBuffer.get(0) != 0) {
            return glCreateShader;
        }
        String glGetShaderInfoLog = gl20.glGetShaderInfoLog(glCreateShader);
        StringBuilder sb = new StringBuilder();
        sb.append(this.log);
        sb.append(i4 == 35633 ? Application.s("ড") : Application.s("ঢ"));
        this.log = sb.toString();
        this.log += glGetShaderInfoLog;
        return -1;
    }

    @Deprecated
    public void begin() {
        bind();
    }

    public void bind() {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUseProgram(this.program);
    }

    protected int createProgram() {
        int glCreateProgram = Gdx.gl20.glCreateProgram();
        if (glCreateProgram != 0) {
            return glCreateProgram;
        }
        return -1;
    }

    public void disableVertexAttribute(int i4) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glDisableVertexAttribArray(i4);
    }

    public void disableVertexAttribute(String str) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        int fetchAttributeLocation = fetchAttributeLocation(str);
        if (fetchAttributeLocation == -1) {
            return;
        }
        gl20.glDisableVertexAttribArray(fetchAttributeLocation);
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        GL20 gl20 = Gdx.gl20;
        gl20.glUseProgram(0);
        gl20.glDeleteShader(this.vertexShaderHandle);
        gl20.glDeleteShader(this.fragmentShaderHandle);
        gl20.glDeleteProgram(this.program);
        ObjectMap<com.badlogic.gdx.Application, Array<ShaderProgram>> objectMap = shaders;
        if (objectMap.get(Gdx.app) != null) {
            objectMap.get(Gdx.app).removeValue(this, true);
        }
    }

    public void enableVertexAttribute(int i4) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glEnableVertexAttribArray(i4);
    }

    public void enableVertexAttribute(String str) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        int fetchAttributeLocation = fetchAttributeLocation(str);
        if (fetchAttributeLocation == -1) {
            return;
        }
        gl20.glEnableVertexAttribArray(fetchAttributeLocation);
    }

    @Deprecated
    public void end() {
    }

    public int fetchUniformLocation(String str, boolean z4) {
        int i4 = this.uniforms.get(str, -2);
        if (i4 == -2) {
            i4 = Gdx.gl20.glGetUniformLocation(this.program, str);
            if (i4 == -1 && z4) {
                if (!this.isCompiled) {
                    throw new IllegalStateException(Application.s("থ") + getLog());
                }
                throw new IllegalArgumentException(Application.s("ণ") + str + Application.s("ত"));
            }
            this.uniforms.put(str, i4);
        }
        return i4;
    }

    public int getAttributeLocation(String str) {
        return this.attributes.get(str, -1);
    }

    public int getAttributeSize(String str) {
        return this.attributeSizes.get(str, 0);
    }

    public int getAttributeType(String str) {
        return this.attributeTypes.get(str, 0);
    }

    public String[] getAttributes() {
        return this.attributeNames;
    }

    public String getFragmentShaderSource() {
        return this.fragmentShaderSource;
    }

    public int getHandle() {
        return this.program;
    }

    public String getLog() {
        if (!this.isCompiled) {
            return this.log;
        }
        String glGetProgramInfoLog = Gdx.gl20.glGetProgramInfoLog(this.program);
        this.log = glGetProgramInfoLog;
        return glGetProgramInfoLog;
    }

    public int getUniformLocation(String str) {
        return this.uniforms.get(str, -1);
    }

    public int getUniformSize(String str) {
        return this.uniformSizes.get(str, 0);
    }

    public int getUniformType(String str) {
        return this.uniformTypes.get(str, 0);
    }

    public String[] getUniforms() {
        return this.uniformNames;
    }

    public String getVertexShaderSource() {
        return this.vertexShaderSource;
    }

    public boolean hasAttribute(String str) {
        return this.attributes.containsKey(str);
    }

    public boolean hasUniform(String str) {
        return this.uniforms.containsKey(str);
    }

    public boolean isCompiled() {
        return this.isCompiled;
    }

    public void setAttributef(String str, float f4, float f5, float f6, float f7) {
        Gdx.gl20.glVertexAttrib4f(fetchAttributeLocation(str), f4, f5, f6, f7);
    }

    public void setUniform1fv(int i4, float[] fArr, int i5, int i6) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform1fv(i4, i6, fArr, i5);
    }

    public void setUniform1fv(String str, float[] fArr, int i4, int i5) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform1fv(fetchUniformLocation(str), i5, fArr, i4);
    }

    public void setUniform2fv(int i4, float[] fArr, int i5, int i6) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform2fv(i4, i6 / 2, fArr, i5);
    }

    public void setUniform2fv(String str, float[] fArr, int i4, int i5) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform2fv(fetchUniformLocation(str), i5 / 2, fArr, i4);
    }

    public void setUniform3fv(int i4, float[] fArr, int i5, int i6) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform3fv(i4, i6 / 3, fArr, i5);
    }

    public void setUniform3fv(String str, float[] fArr, int i4, int i5) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform3fv(fetchUniformLocation(str), i5 / 3, fArr, i4);
    }

    public void setUniform4fv(int i4, float[] fArr, int i5, int i6) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform4fv(i4, i6 / 4, fArr, i5);
    }

    public void setUniform4fv(String str, float[] fArr, int i4, int i5) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform4fv(fetchUniformLocation(str), i5 / 4, fArr, i4);
    }

    public void setUniformMatrix(int i4, Matrix3 matrix3) {
        setUniformMatrix(i4, matrix3, false);
    }

    public void setUniformMatrix(int i4, Matrix3 matrix3, boolean z4) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniformMatrix3fv(i4, 1, z4, matrix3.val, 0);
    }

    public void setUniformMatrix(int i4, Matrix4 matrix4) {
        setUniformMatrix(i4, matrix4, false);
    }

    public void setUniformMatrix(int i4, Matrix4 matrix4, boolean z4) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniformMatrix4fv(i4, 1, z4, matrix4.val, 0);
    }

    public void setUniformMatrix(String str, Matrix3 matrix3) {
        setUniformMatrix(str, matrix3, false);
    }

    public void setUniformMatrix(String str, Matrix3 matrix3, boolean z4) {
        setUniformMatrix(fetchUniformLocation(str), matrix3, z4);
    }

    public void setUniformMatrix(String str, Matrix4 matrix4) {
        setUniformMatrix(str, matrix4, false);
    }

    public void setUniformMatrix(String str, Matrix4 matrix4, boolean z4) {
        setUniformMatrix(fetchUniformLocation(str), matrix4, z4);
    }

    public void setUniformMatrix3fv(String str, FloatBuffer floatBuffer, int i4, boolean z4) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        floatBuffer.position(0);
        gl20.glUniformMatrix3fv(fetchUniformLocation(str), i4, z4, floatBuffer);
    }

    public void setUniformMatrix4fv(int i4, float[] fArr, int i5, int i6) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniformMatrix4fv(i4, i6 / 16, false, fArr, i5);
    }

    public void setUniformMatrix4fv(String str, FloatBuffer floatBuffer, int i4, boolean z4) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        floatBuffer.position(0);
        gl20.glUniformMatrix4fv(fetchUniformLocation(str), i4, z4, floatBuffer);
    }

    public void setUniformMatrix4fv(String str, float[] fArr, int i4, int i5) {
        setUniformMatrix4fv(fetchUniformLocation(str), fArr, i4, i5);
    }

    public void setUniformf(int i4, float f4) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform1f(i4, f4);
    }

    public void setUniformf(int i4, float f4, float f5) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform2f(i4, f4, f5);
    }

    public void setUniformf(int i4, float f4, float f5, float f6) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform3f(i4, f4, f5, f6);
    }

    public void setUniformf(int i4, float f4, float f5, float f6, float f7) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform4f(i4, f4, f5, f6, f7);
    }

    public void setUniformf(int i4, Color color) {
        setUniformf(i4, color.f8773r, color.f8772g, color.f8771b, color.a);
    }

    public void setUniformf(int i4, Vector2 vector2) {
        setUniformf(i4, vector2.f8838x, vector2.f8839y);
    }

    public void setUniformf(int i4, Vector3 vector3) {
        setUniformf(i4, vector3.f8840x, vector3.f8841y, vector3.f8842z);
    }

    public void setUniformf(int i4, Vector4 vector4) {
        setUniformf(i4, vector4.f8844x, vector4.f8845y, vector4.f8846z, vector4.f8843w);
    }

    public void setUniformf(String str, float f4) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform1f(fetchUniformLocation(str), f4);
    }

    public void setUniformf(String str, float f4, float f5) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform2f(fetchUniformLocation(str), f4, f5);
    }

    public void setUniformf(String str, float f4, float f5, float f6) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform3f(fetchUniformLocation(str), f4, f5, f6);
    }

    public void setUniformf(String str, float f4, float f5, float f6, float f7) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform4f(fetchUniformLocation(str), f4, f5, f6, f7);
    }

    public void setUniformf(String str, Color color) {
        setUniformf(str, color.f8773r, color.f8772g, color.f8771b, color.a);
    }

    public void setUniformf(String str, Vector2 vector2) {
        setUniformf(str, vector2.f8838x, vector2.f8839y);
    }

    public void setUniformf(String str, Vector3 vector3) {
        setUniformf(str, vector3.f8840x, vector3.f8841y, vector3.f8842z);
    }

    public void setUniformf(String str, Vector4 vector4) {
        setUniformf(str, vector4.f8844x, vector4.f8845y, vector4.f8846z, vector4.f8843w);
    }

    public void setUniformi(int i4, int i5) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform1i(i4, i5);
    }

    public void setUniformi(int i4, int i5, int i6) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform2i(i4, i5, i6);
    }

    public void setUniformi(int i4, int i5, int i6, int i7) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform3i(i4, i5, i6, i7);
    }

    public void setUniformi(int i4, int i5, int i6, int i7, int i8) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform4i(i4, i5, i6, i7, i8);
    }

    public void setUniformi(String str, int i4) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform1i(fetchUniformLocation(str), i4);
    }

    public void setUniformi(String str, int i4, int i5) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform2i(fetchUniformLocation(str), i4, i5);
    }

    public void setUniformi(String str, int i4, int i5, int i6) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform3i(fetchUniformLocation(str), i4, i5, i6);
    }

    public void setUniformi(String str, int i4, int i5, int i6, int i7) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glUniform4i(fetchUniformLocation(str), i4, i5, i6, i7);
    }

    public void setVertexAttribute(int i4, int i5, int i6, boolean z4, int i7, int i8) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glVertexAttribPointer(i4, i5, i6, z4, i7, i8);
    }

    public void setVertexAttribute(int i4, int i5, int i6, boolean z4, int i7, Buffer buffer) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        gl20.glVertexAttribPointer(i4, i5, i6, z4, i7, buffer);
    }

    public void setVertexAttribute(String str, int i4, int i5, boolean z4, int i6, int i7) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        int fetchAttributeLocation = fetchAttributeLocation(str);
        if (fetchAttributeLocation == -1) {
            return;
        }
        gl20.glVertexAttribPointer(fetchAttributeLocation, i4, i5, z4, i6, i7);
    }

    public void setVertexAttribute(String str, int i4, int i5, boolean z4, int i6, Buffer buffer) {
        GL20 gl20 = Gdx.gl20;
        checkManaged();
        int fetchAttributeLocation = fetchAttributeLocation(str);
        if (fetchAttributeLocation == -1) {
            return;
        }
        gl20.glVertexAttribPointer(fetchAttributeLocation, i4, i5, z4, i6, buffer);
    }
}
