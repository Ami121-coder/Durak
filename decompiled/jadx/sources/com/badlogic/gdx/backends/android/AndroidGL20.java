package com.badlogic.gdx.backends.android;

import android.opengl.GLES20;
import com.badlogic.gdx.graphics.GL20;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* loaded from: classes.dex */
public class AndroidGL20 implements GL20 {
    private int[] ints = new int[1];
    private int[] ints2 = new int[1];
    private int[] ints3 = new int[1];
    private byte[] buffer = new byte[512];

    @Override // com.badlogic.gdx.graphics.GL20
    public void glActiveTexture(int i4) {
        GLES20.glActiveTexture(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glAttachShader(int i4, int i5) {
        GLES20.glAttachShader(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBindAttribLocation(int i4, int i5, String str) {
        GLES20.glBindAttribLocation(i4, i5, str);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBindBuffer(int i4, int i5) {
        GLES20.glBindBuffer(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBindFramebuffer(int i4, int i5) {
        GLES20.glBindFramebuffer(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBindRenderbuffer(int i4, int i5) {
        GLES20.glBindRenderbuffer(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBindTexture(int i4, int i5) {
        GLES20.glBindTexture(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBlendColor(float f4, float f5, float f6, float f7) {
        GLES20.glBlendColor(f4, f5, f6, f7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBlendEquation(int i4) {
        GLES20.glBlendEquation(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBlendEquationSeparate(int i4, int i5) {
        GLES20.glBlendEquationSeparate(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBlendFunc(int i4, int i5) {
        GLES20.glBlendFunc(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBlendFuncSeparate(int i4, int i5, int i6, int i7) {
        GLES20.glBlendFuncSeparate(i4, i5, i6, i7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBufferData(int i4, int i5, Buffer buffer, int i6) {
        GLES20.glBufferData(i4, i5, buffer, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBufferSubData(int i4, int i5, int i6, Buffer buffer) {
        GLES20.glBufferSubData(i4, i5, i6, buffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glCheckFramebufferStatus(int i4) {
        return GLES20.glCheckFramebufferStatus(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glClear(int i4) {
        GLES20.glClear(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glClearColor(float f4, float f5, float f6, float f7) {
        GLES20.glClearColor(f4, f5, f6, f7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glClearDepthf(float f4) {
        GLES20.glClearDepthf(f4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glClearStencil(int i4) {
        GLES20.glClearStencil(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glColorMask(boolean z4, boolean z5, boolean z6, boolean z7) {
        GLES20.glColorMask(z4, z5, z6, z7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glCompileShader(int i4) {
        GLES20.glCompileShader(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glCompressedTexImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, Buffer buffer) {
        GLES20.glCompressedTexImage2D(i4, i5, i6, i7, i8, i9, i10, buffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glCompressedTexSubImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, Buffer buffer) {
        GLES20.glCompressedTexSubImage2D(i4, i5, i6, i7, i8, i9, i10, i11, buffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glCopyTexImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        GLES20.glCopyTexImage2D(i4, i5, i6, i7, i8, i9, i10, i11);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glCopyTexSubImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        GLES20.glCopyTexSubImage2D(i4, i5, i6, i7, i8, i9, i10, i11);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glCreateProgram() {
        return GLES20.glCreateProgram();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glCreateShader(int i4) {
        return GLES20.glCreateShader(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glCullFace(int i4) {
        GLES20.glCullFace(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteBuffer(int i4) {
        int[] iArr = this.ints;
        iArr[0] = i4;
        GLES20.glDeleteBuffers(1, iArr, 0);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteBuffers(int i4, IntBuffer intBuffer) {
        GLES20.glDeleteBuffers(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteFramebuffer(int i4) {
        int[] iArr = this.ints;
        iArr[0] = i4;
        GLES20.glDeleteFramebuffers(1, iArr, 0);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteFramebuffers(int i4, IntBuffer intBuffer) {
        GLES20.glDeleteFramebuffers(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteProgram(int i4) {
        GLES20.glDeleteProgram(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteRenderbuffer(int i4) {
        int[] iArr = this.ints;
        iArr[0] = i4;
        GLES20.glDeleteRenderbuffers(1, iArr, 0);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteRenderbuffers(int i4, IntBuffer intBuffer) {
        GLES20.glDeleteRenderbuffers(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteShader(int i4) {
        GLES20.glDeleteShader(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteTexture(int i4) {
        int[] iArr = this.ints;
        iArr[0] = i4;
        GLES20.glDeleteTextures(1, iArr, 0);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteTextures(int i4, IntBuffer intBuffer) {
        GLES20.glDeleteTextures(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDepthFunc(int i4) {
        GLES20.glDepthFunc(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDepthMask(boolean z4) {
        GLES20.glDepthMask(z4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDepthRangef(float f4, float f5) {
        GLES20.glDepthRangef(f4, f5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDetachShader(int i4, int i5) {
        GLES20.glDetachShader(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDisable(int i4) {
        GLES20.glDisable(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDisableVertexAttribArray(int i4) {
        GLES20.glDisableVertexAttribArray(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDrawArrays(int i4, int i5, int i6) {
        GLES20.glDrawArrays(i4, i5, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDrawElements(int i4, int i5, int i6, int i7) {
        GLES20.glDrawElements(i4, i5, i6, i7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDrawElements(int i4, int i5, int i6, Buffer buffer) {
        GLES20.glDrawElements(i4, i5, i6, buffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glEnable(int i4) {
        GLES20.glEnable(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glEnableVertexAttribArray(int i4) {
        GLES20.glEnableVertexAttribArray(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glFinish() {
        GLES20.glFinish();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glFlush() {
        GLES20.glFlush();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glFramebufferRenderbuffer(int i4, int i5, int i6, int i7) {
        GLES20.glFramebufferRenderbuffer(i4, i5, i6, i7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glFramebufferTexture2D(int i4, int i5, int i6, int i7, int i8) {
        GLES20.glFramebufferTexture2D(i4, i5, i6, i7, i8);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glFrontFace(int i4) {
        GLES20.glFrontFace(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGenBuffer() {
        GLES20.glGenBuffers(1, this.ints, 0);
        return this.ints[0];
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGenBuffers(int i4, IntBuffer intBuffer) {
        GLES20.glGenBuffers(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGenFramebuffer() {
        GLES20.glGenFramebuffers(1, this.ints, 0);
        return this.ints[0];
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGenFramebuffers(int i4, IntBuffer intBuffer) {
        GLES20.glGenFramebuffers(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGenRenderbuffer() {
        GLES20.glGenRenderbuffers(1, this.ints, 0);
        return this.ints[0];
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGenRenderbuffers(int i4, IntBuffer intBuffer) {
        GLES20.glGenRenderbuffers(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGenTexture() {
        GLES20.glGenTextures(1, this.ints, 0);
        return this.ints[0];
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGenTextures(int i4, IntBuffer intBuffer) {
        GLES20.glGenTextures(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGenerateMipmap(int i4) {
        GLES20.glGenerateMipmap(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public String glGetActiveAttrib(int i4, int i5, IntBuffer intBuffer, IntBuffer intBuffer2) {
        byte[] bArr = this.buffer;
        GLES20.glGetActiveAttrib(i4, i5, bArr.length, this.ints, 0, this.ints2, 0, this.ints3, 0, bArr, 0);
        intBuffer.put(this.ints2[0]);
        intBuffer2.put(this.ints3[0]);
        return new String(this.buffer, 0, this.ints[0]);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public String glGetActiveUniform(int i4, int i5, IntBuffer intBuffer, IntBuffer intBuffer2) {
        byte[] bArr = this.buffer;
        GLES20.glGetActiveUniform(i4, i5, bArr.length, this.ints, 0, this.ints2, 0, this.ints3, 0, bArr, 0);
        intBuffer.put(this.ints2[0]);
        intBuffer2.put(this.ints3[0]);
        return new String(this.buffer, 0, this.ints[0]);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetAttachedShaders(int i4, int i5, Buffer buffer, IntBuffer intBuffer) {
        GLES20.glGetAttachedShaders(i4, i5, (IntBuffer) buffer, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGetAttribLocation(int i4, String str) {
        return GLES20.glGetAttribLocation(i4, str);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetBooleanv(int i4, Buffer buffer) {
        GLES20.glGetBooleanv(i4, (IntBuffer) buffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetBufferParameteriv(int i4, int i5, IntBuffer intBuffer) {
        GLES20.glGetBufferParameteriv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGetError() {
        return GLES20.glGetError();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetFloatv(int i4, FloatBuffer floatBuffer) {
        GLES20.glGetFloatv(i4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetFramebufferAttachmentParameteriv(int i4, int i5, int i6, IntBuffer intBuffer) {
        GLES20.glGetFramebufferAttachmentParameteriv(i4, i5, i6, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetIntegerv(int i4, IntBuffer intBuffer) {
        GLES20.glGetIntegerv(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public String glGetProgramInfoLog(int i4) {
        return GLES20.glGetProgramInfoLog(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetProgramiv(int i4, int i5, IntBuffer intBuffer) {
        GLES20.glGetProgramiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetRenderbufferParameteriv(int i4, int i5, IntBuffer intBuffer) {
        GLES20.glGetRenderbufferParameteriv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public String glGetShaderInfoLog(int i4) {
        return GLES20.glGetShaderInfoLog(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetShaderPrecisionFormat(int i4, int i5, IntBuffer intBuffer, IntBuffer intBuffer2) {
        GLES20.glGetShaderPrecisionFormat(i4, i5, intBuffer, intBuffer2);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetShaderiv(int i4, int i5, IntBuffer intBuffer) {
        GLES20.glGetShaderiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public String glGetString(int i4) {
        return GLES20.glGetString(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetTexParameterfv(int i4, int i5, FloatBuffer floatBuffer) {
        GLES20.glGetTexParameterfv(i4, i5, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetTexParameteriv(int i4, int i5, IntBuffer intBuffer) {
        GLES20.glGetTexParameteriv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGetUniformLocation(int i4, String str) {
        return GLES20.glGetUniformLocation(i4, str);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetUniformfv(int i4, int i5, FloatBuffer floatBuffer) {
        GLES20.glGetUniformfv(i4, i5, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetUniformiv(int i4, int i5, IntBuffer intBuffer) {
        GLES20.glGetUniformiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetVertexAttribPointerv(int i4, int i5, Buffer buffer) {
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetVertexAttribfv(int i4, int i5, FloatBuffer floatBuffer) {
        GLES20.glGetVertexAttribfv(i4, i5, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetVertexAttribiv(int i4, int i5, IntBuffer intBuffer) {
        GLES20.glGetVertexAttribiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glHint(int i4, int i5) {
        GLES20.glHint(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsBuffer(int i4) {
        return GLES20.glIsBuffer(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsEnabled(int i4) {
        return GLES20.glIsEnabled(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsFramebuffer(int i4) {
        return GLES20.glIsFramebuffer(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsProgram(int i4) {
        return GLES20.glIsProgram(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsRenderbuffer(int i4) {
        return GLES20.glIsRenderbuffer(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsShader(int i4) {
        return GLES20.glIsShader(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsTexture(int i4) {
        return GLES20.glIsTexture(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glLineWidth(float f4) {
        GLES20.glLineWidth(f4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glLinkProgram(int i4) {
        GLES20.glLinkProgram(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glPixelStorei(int i4, int i5) {
        GLES20.glPixelStorei(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glPolygonOffset(float f4, float f5) {
        GLES20.glPolygonOffset(f4, f5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glReadPixels(int i4, int i5, int i6, int i7, int i8, int i9, Buffer buffer) {
        GLES20.glReadPixels(i4, i5, i6, i7, i8, i9, buffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glReleaseShaderCompiler() {
        GLES20.glReleaseShaderCompiler();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glRenderbufferStorage(int i4, int i5, int i6, int i7) {
        GLES20.glRenderbufferStorage(i4, i5, i6, i7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glSampleCoverage(float f4, boolean z4) {
        GLES20.glSampleCoverage(f4, z4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glScissor(int i4, int i5, int i6, int i7) {
        GLES20.glScissor(i4, i5, i6, i7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glShaderBinary(int i4, IntBuffer intBuffer, int i5, Buffer buffer, int i6) {
        GLES20.glShaderBinary(i4, intBuffer, i5, buffer, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glShaderSource(int i4, String str) {
        GLES20.glShaderSource(i4, str);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glStencilFunc(int i4, int i5, int i6) {
        GLES20.glStencilFunc(i4, i5, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glStencilFuncSeparate(int i4, int i5, int i6, int i7) {
        GLES20.glStencilFuncSeparate(i4, i5, i6, i7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glStencilMask(int i4) {
        GLES20.glStencilMask(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glStencilMaskSeparate(int i4, int i5) {
        GLES20.glStencilMaskSeparate(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glStencilOp(int i4, int i5, int i6) {
        GLES20.glStencilOp(i4, i5, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glStencilOpSeparate(int i4, int i5, int i6, int i7) {
        GLES20.glStencilOpSeparate(i4, i5, i6, i7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glTexImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, Buffer buffer) {
        GLES20.glTexImage2D(i4, i5, i6, i7, i8, i9, i10, i11, buffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glTexParameterf(int i4, int i5, float f4) {
        GLES20.glTexParameterf(i4, i5, f4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glTexParameterfv(int i4, int i5, FloatBuffer floatBuffer) {
        GLES20.glTexParameterfv(i4, i5, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glTexParameteri(int i4, int i5, int i6) {
        GLES20.glTexParameteri(i4, i5, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glTexParameteriv(int i4, int i5, IntBuffer intBuffer) {
        GLES20.glTexParameteriv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glTexSubImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, Buffer buffer) {
        GLES20.glTexSubImage2D(i4, i5, i6, i7, i8, i9, i10, i11, buffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform1f(int i4, float f4) {
        GLES20.glUniform1f(i4, f4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform1fv(int i4, int i5, FloatBuffer floatBuffer) {
        GLES20.glUniform1fv(i4, i5, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform1fv(int i4, int i5, float[] fArr, int i6) {
        GLES20.glUniform1fv(i4, i5, fArr, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform1i(int i4, int i5) {
        GLES20.glUniform1i(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform1iv(int i4, int i5, IntBuffer intBuffer) {
        GLES20.glUniform1iv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform1iv(int i4, int i5, int[] iArr, int i6) {
        GLES20.glUniform1iv(i4, i5, iArr, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform2f(int i4, float f4, float f5) {
        GLES20.glUniform2f(i4, f4, f5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform2fv(int i4, int i5, FloatBuffer floatBuffer) {
        GLES20.glUniform2fv(i4, i5, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform2fv(int i4, int i5, float[] fArr, int i6) {
        GLES20.glUniform2fv(i4, i5, fArr, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform2i(int i4, int i5, int i6) {
        GLES20.glUniform2i(i4, i5, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform2iv(int i4, int i5, IntBuffer intBuffer) {
        GLES20.glUniform2iv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform2iv(int i4, int i5, int[] iArr, int i6) {
        GLES20.glUniform2iv(i4, i5, iArr, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform3f(int i4, float f4, float f5, float f6) {
        GLES20.glUniform3f(i4, f4, f5, f6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform3fv(int i4, int i5, FloatBuffer floatBuffer) {
        GLES20.glUniform3fv(i4, i5, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform3fv(int i4, int i5, float[] fArr, int i6) {
        GLES20.glUniform3fv(i4, i5, fArr, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform3i(int i4, int i5, int i6, int i7) {
        GLES20.glUniform3i(i4, i5, i6, i7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform3iv(int i4, int i5, IntBuffer intBuffer) {
        GLES20.glUniform3iv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform3iv(int i4, int i5, int[] iArr, int i6) {
        GLES20.glUniform3iv(i4, i5, iArr, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform4f(int i4, float f4, float f5, float f6, float f7) {
        GLES20.glUniform4f(i4, f4, f5, f6, f7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform4fv(int i4, int i5, FloatBuffer floatBuffer) {
        GLES20.glUniform4fv(i4, i5, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform4fv(int i4, int i5, float[] fArr, int i6) {
        GLES20.glUniform4fv(i4, i5, fArr, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform4i(int i4, int i5, int i6, int i7, int i8) {
        GLES20.glUniform4i(i4, i5, i6, i7, i8);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform4iv(int i4, int i5, IntBuffer intBuffer) {
        GLES20.glUniform4iv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform4iv(int i4, int i5, int[] iArr, int i6) {
        GLES20.glUniform4iv(i4, i5, iArr, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniformMatrix2fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        GLES20.glUniformMatrix2fv(i4, i5, z4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniformMatrix2fv(int i4, int i5, boolean z4, float[] fArr, int i6) {
        GLES20.glUniformMatrix2fv(i4, i5, z4, fArr, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniformMatrix3fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        GLES20.glUniformMatrix3fv(i4, i5, z4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniformMatrix3fv(int i4, int i5, boolean z4, float[] fArr, int i6) {
        GLES20.glUniformMatrix3fv(i4, i5, z4, fArr, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniformMatrix4fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        GLES20.glUniformMatrix4fv(i4, i5, z4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniformMatrix4fv(int i4, int i5, boolean z4, float[] fArr, int i6) {
        GLES20.glUniformMatrix4fv(i4, i5, z4, fArr, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUseProgram(int i4) {
        GLES20.glUseProgram(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glValidateProgram(int i4) {
        GLES20.glValidateProgram(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib1f(int i4, float f4) {
        GLES20.glVertexAttrib1f(i4, f4);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib1fv(int i4, FloatBuffer floatBuffer) {
        GLES20.glVertexAttrib1fv(i4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib2f(int i4, float f4, float f5) {
        GLES20.glVertexAttrib2f(i4, f4, f5);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib2fv(int i4, FloatBuffer floatBuffer) {
        GLES20.glVertexAttrib2fv(i4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib3f(int i4, float f4, float f5, float f6) {
        GLES20.glVertexAttrib3f(i4, f4, f5, f6);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib3fv(int i4, FloatBuffer floatBuffer) {
        GLES20.glVertexAttrib3fv(i4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib4f(int i4, float f4, float f5, float f6, float f7) {
        GLES20.glVertexAttrib4f(i4, f4, f5, f6, f7);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib4fv(int i4, FloatBuffer floatBuffer) {
        GLES20.glVertexAttrib4fv(i4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttribPointer(int i4, int i5, int i6, boolean z4, int i7, int i8) {
        GLES20.glVertexAttribPointer(i4, i5, i6, z4, i7, i8);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttribPointer(int i4, int i5, int i6, boolean z4, int i7, Buffer buffer) {
        GLES20.glVertexAttribPointer(i4, i5, i6, z4, i7, buffer);
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glViewport(int i4, int i5, int i6, int i7) {
        GLES20.glViewport(i4, i5, i6, i7);
    }
}
