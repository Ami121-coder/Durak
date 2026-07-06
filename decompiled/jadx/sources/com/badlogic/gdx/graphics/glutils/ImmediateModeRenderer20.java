package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.VertexAttribute;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ImmediateModeRenderer20 implements ImmediateModeRenderer {
    private final int colorOffset;
    private final int maxVertices;
    private final Mesh mesh;
    private final int normalOffset;
    private int numSetTexCoords;
    private final int numTexCoords;
    private int numVertices;
    private boolean ownsShader;
    private int primitiveType;
    private final Matrix4 projModelView;
    private ShaderProgram shader;
    private final String[] shaderUniformNames;
    private final int texCoordOffset;
    private int vertexIdx;
    private final int vertexSize;
    private final float[] vertices;

    public ImmediateModeRenderer20(int i4, boolean z4, boolean z5, int i5) {
        this(i4, z4, z5, i5, createDefaultShader(z4, z5, i5));
        this.ownsShader = true;
    }

    public ImmediateModeRenderer20(int i4, boolean z4, boolean z5, int i5, ShaderProgram shaderProgram) {
        this.projModelView = new Matrix4();
        this.maxVertices = i4;
        this.numTexCoords = i5;
        this.shader = shaderProgram;
        Mesh mesh = new Mesh(false, i4, 0, buildVertexAttributes(z4, z5, i5));
        this.mesh = mesh;
        this.vertices = new float[i4 * (mesh.getVertexAttributes().vertexSize / 4)];
        this.vertexSize = mesh.getVertexAttributes().vertexSize / 4;
        this.normalOffset = mesh.getVertexAttribute(8) != null ? mesh.getVertexAttribute(8).offset / 4 : 0;
        this.colorOffset = mesh.getVertexAttribute(4) != null ? mesh.getVertexAttribute(4).offset / 4 : 0;
        this.texCoordOffset = mesh.getVertexAttribute(16) != null ? mesh.getVertexAttribute(16).offset / 4 : 0;
        this.shaderUniformNames = new String[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            this.shaderUniformNames[i6] = Application.s("ॖ") + i6;
        }
    }

    public ImmediateModeRenderer20(boolean z4, boolean z5, int i4) {
        this(5000, z4, z5, i4, createDefaultShader(z4, z5, i4));
        this.ownsShader = true;
    }

    private VertexAttribute[] buildVertexAttributes(boolean z4, boolean z5, int i4) {
        Array array = new Array();
        array.add(new VertexAttribute(1, 3, Application.s("ॗ")));
        if (z4) {
            array.add(new VertexAttribute(8, 3, Application.s("क़")));
        }
        if (z5) {
            array.add(new VertexAttribute(4, 4, Application.s("ख़")));
        }
        for (int i5 = 0; i5 < i4; i5++) {
            array.add(new VertexAttribute(16, 2, Application.s("ग़") + i5));
        }
        VertexAttribute[] vertexAttributeArr = new VertexAttribute[array.size];
        for (int i6 = 0; i6 < array.size; i6++) {
            vertexAttributeArr[i6] = (VertexAttribute) array.get(i6);
        }
        return vertexAttributeArr;
    }

    public static ShaderProgram createDefaultShader(boolean z4, boolean z5, int i4) {
        ShaderProgram shaderProgram = new ShaderProgram(createVertexShader(z4, z5, i4), createFragmentShader(z4, z5, i4));
        if (shaderProgram.isCompiled()) {
            return shaderProgram;
        }
        throw new GdxRuntimeException(Application.s("ज़") + shaderProgram.getLog());
    }

    private static String createFragmentShader(boolean z4, boolean z5, int i4) {
        String s4 = Application.s("ड़");
        if (z5) {
            s4 = s4 + Application.s("ढ़");
        }
        for (int i5 = 0; i5 < i4; i5++) {
            StringBuilder sb = new StringBuilder();
            sb.append(s4);
            sb.append(Application.s("फ़"));
            sb.append(i5);
            String s5 = Application.s("य़");
            sb.append(s5);
            s4 = sb.toString() + Application.s("ॠ") + i5 + s5;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(s4);
        sb2.append(Application.s("ॡ"));
        sb2.append(z5 ? Application.s("ॢ") : Application.s("ॣ"));
        String sb3 = sb2.toString();
        if (i4 > 0) {
            sb3 = sb3 + Application.s("।");
        }
        for (int i6 = 0; i6 < i4; i6++) {
            int i7 = i4 - 1;
            String s6 = Application.s("॥");
            String s7 = Application.s("०");
            sb3 = i6 == i7 ? sb3 + s7 + i6 + s6 + i6 + Application.s("१") : sb3 + s7 + i6 + s6 + i6 + Application.s("२");
        }
        return sb3 + Application.s("३");
    }

    private static String createVertexShader(boolean z4, boolean z5, int i4) {
        String s4;
        StringBuilder sb = new StringBuilder();
        sb.append(Application.s("४"));
        sb.append(z4 ? Application.s("५") : "");
        sb.append(z5 ? Application.s("६") : "");
        String sb2 = sb.toString();
        int i5 = 0;
        while (true) {
            s4 = Application.s("य़");
            if (i5 >= i4) {
                break;
            }
            sb2 = sb2 + Application.s("७") + i5 + s4;
            i5++;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(sb2);
        sb3.append(Application.s("८"));
        sb3.append(z5 ? Application.s("ढ़") : "");
        String sb4 = sb3.toString();
        for (int i6 = 0; i6 < i4; i6++) {
            sb4 = sb4 + Application.s("फ़") + i6 + s4;
        }
        String str = sb4 + Application.s("९");
        if (z5) {
            str = str + Application.s("॰");
        }
        for (int i7 = 0; i7 < i4; i7++) {
            str = str + Application.s("ॱ") + i7 + Application.s("ॲ") + Application.s("ग़") + i7 + s4;
        }
        return str + Application.s("ॳ");
    }

    @Override // com.badlogic.gdx.graphics.glutils.ImmediateModeRenderer
    public void begin(Matrix4 matrix4, int i4) {
        this.projModelView.set(matrix4);
        this.primitiveType = i4;
    }

    @Override // com.badlogic.gdx.graphics.glutils.ImmediateModeRenderer
    public void color(float f4) {
        this.vertices[this.vertexIdx + this.colorOffset] = f4;
    }

    @Override // com.badlogic.gdx.graphics.glutils.ImmediateModeRenderer
    public void color(float f4, float f5, float f6, float f7) {
        this.vertices[this.vertexIdx + this.colorOffset] = Color.toFloatBits(f4, f5, f6, f7);
    }

    @Override // com.badlogic.gdx.graphics.glutils.ImmediateModeRenderer
    public void color(Color color) {
        this.vertices[this.vertexIdx + this.colorOffset] = color.toFloatBits();
    }

    @Override // com.badlogic.gdx.graphics.glutils.ImmediateModeRenderer
    public void dispose() {
        ShaderProgram shaderProgram;
        if (this.ownsShader && (shaderProgram = this.shader) != null) {
            shaderProgram.dispose();
        }
        this.mesh.dispose();
    }

    @Override // com.badlogic.gdx.graphics.glutils.ImmediateModeRenderer
    public void end() {
        flush();
    }

    @Override // com.badlogic.gdx.graphics.glutils.ImmediateModeRenderer
    public void flush() {
        if (this.numVertices == 0) {
            return;
        }
        this.shader.bind();
        this.shader.setUniformMatrix(Application.s("ॴ"), this.projModelView);
        for (int i4 = 0; i4 < this.numTexCoords; i4++) {
            this.shader.setUniformi(this.shaderUniformNames[i4], i4);
        }
        this.mesh.setVertices(this.vertices, 0, this.vertexIdx);
        this.mesh.render(this.shader, this.primitiveType);
        this.numSetTexCoords = 0;
        this.vertexIdx = 0;
        this.numVertices = 0;
    }

    @Override // com.badlogic.gdx.graphics.glutils.ImmediateModeRenderer
    public int getMaxVertices() {
        return this.maxVertices;
    }

    @Override // com.badlogic.gdx.graphics.glutils.ImmediateModeRenderer
    public int getNumVertices() {
        return this.numVertices;
    }

    public ShaderProgram getShader() {
        return this.shader;
    }

    @Override // com.badlogic.gdx.graphics.glutils.ImmediateModeRenderer
    public void normal(float f4, float f5, float f6) {
        int i4 = this.vertexIdx + this.normalOffset;
        float[] fArr = this.vertices;
        fArr[i4] = f4;
        fArr[i4 + 1] = f5;
        fArr[i4 + 2] = f6;
    }

    public void setShader(ShaderProgram shaderProgram) {
        if (this.ownsShader) {
            this.shader.dispose();
        }
        this.shader = shaderProgram;
        this.ownsShader = false;
    }

    @Override // com.badlogic.gdx.graphics.glutils.ImmediateModeRenderer
    public void texCoord(float f4, float f5) {
        int i4 = this.vertexIdx + this.texCoordOffset;
        float[] fArr = this.vertices;
        int i5 = this.numSetTexCoords;
        fArr[i4 + i5] = f4;
        fArr[i4 + i5 + 1] = f5;
        this.numSetTexCoords = i5 + 2;
    }

    @Override // com.badlogic.gdx.graphics.glutils.ImmediateModeRenderer
    public void vertex(float f4, float f5, float f6) {
        int i4 = this.vertexIdx;
        float[] fArr = this.vertices;
        fArr[i4] = f4;
        fArr[i4 + 1] = f5;
        fArr[i4 + 2] = f6;
        this.numSetTexCoords = 0;
        this.vertexIdx = i4 + this.vertexSize;
        this.numVertices++;
    }
}
