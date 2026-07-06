package com.badlogic.gdx.graphics.profiling;

import com.badlogic.gdx.graphics.GL30;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;

/* loaded from: classes.dex */
public class GL30Interceptor extends GLInterceptor implements GL30 {
    protected final GL30 gl30;

    /* JADX INFO: Access modifiers changed from: protected */
    public GL30Interceptor(GLProfiler gLProfiler, GL30 gl30) {
        super(gLProfiler);
        this.gl30 = gl30;
    }

    private void check() {
        int glGetError = this.gl30.glGetError();
        while (glGetError != 0) {
            this.glProfiler.getListener().onError(glGetError);
            glGetError = this.gl30.glGetError();
        }
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glActiveTexture(int i4) {
        this.calls++;
        this.gl30.glActiveTexture(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glAttachShader(int i4, int i5) {
        this.calls++;
        this.gl30.glAttachShader(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBeginQuery(int i4, int i5) {
        this.calls++;
        this.gl30.glBeginQuery(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBeginTransformFeedback(int i4) {
        this.calls++;
        this.gl30.glBeginTransformFeedback(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBindAttribLocation(int i4, int i5, String str) {
        this.calls++;
        this.gl30.glBindAttribLocation(i4, i5, str);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBindBuffer(int i4, int i5) {
        this.calls++;
        this.gl30.glBindBuffer(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBindBufferBase(int i4, int i5, int i6) {
        this.calls++;
        this.gl30.glBindBufferBase(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBindBufferRange(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl30.glBindBufferRange(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBindFramebuffer(int i4, int i5) {
        this.calls++;
        this.gl30.glBindFramebuffer(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBindRenderbuffer(int i4, int i5) {
        this.calls++;
        this.gl30.glBindRenderbuffer(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBindSampler(int i4, int i5) {
        this.calls++;
        this.gl30.glBindSampler(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBindTexture(int i4, int i5) {
        this.textureBindings++;
        this.calls++;
        this.gl30.glBindTexture(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBindTransformFeedback(int i4, int i5) {
        this.calls++;
        this.gl30.glBindTransformFeedback(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBindVertexArray(int i4) {
        this.calls++;
        this.gl30.glBindVertexArray(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBlendColor(float f4, float f5, float f6, float f7) {
        this.calls++;
        this.gl30.glBlendColor(f4, f5, f6, f7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBlendEquation(int i4) {
        this.calls++;
        this.gl30.glBlendEquation(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBlendEquationSeparate(int i4, int i5) {
        this.calls++;
        this.gl30.glBlendEquationSeparate(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBlendFunc(int i4, int i5) {
        this.calls++;
        this.gl30.glBlendFunc(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBlendFuncSeparate(int i4, int i5, int i6, int i7) {
        this.calls++;
        this.gl30.glBlendFuncSeparate(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBlitFramebuffer(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.calls++;
        this.gl30.glBlitFramebuffer(i4, i5, i6, i7, i8, i9, i10, i11, i12, i13);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBufferData(int i4, int i5, Buffer buffer, int i6) {
        this.calls++;
        this.gl30.glBufferData(i4, i5, buffer, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glBufferSubData(int i4, int i5, int i6, Buffer buffer) {
        this.calls++;
        this.gl30.glBufferSubData(i4, i5, i6, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glCheckFramebufferStatus(int i4) {
        this.calls++;
        int glCheckFramebufferStatus = this.gl30.glCheckFramebufferStatus(i4);
        check();
        return glCheckFramebufferStatus;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glClear(int i4) {
        this.calls++;
        this.gl30.glClear(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glClearBufferfi(int i4, int i5, float f4, int i6) {
        this.calls++;
        this.gl30.glClearBufferfi(i4, i5, f4, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glClearBufferfv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glClearBufferfv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glClearBufferiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glClearBufferiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glClearBufferuiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glClearBufferuiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glClearColor(float f4, float f5, float f6, float f7) {
        this.calls++;
        this.gl30.glClearColor(f4, f5, f6, f7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glClearDepthf(float f4) {
        this.calls++;
        this.gl30.glClearDepthf(f4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glClearStencil(int i4) {
        this.calls++;
        this.gl30.glClearStencil(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glColorMask(boolean z4, boolean z5, boolean z6, boolean z7) {
        this.calls++;
        this.gl30.glColorMask(z4, z5, z6, z7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glCompileShader(int i4) {
        this.calls++;
        this.gl30.glCompileShader(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glCompressedTexImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, Buffer buffer) {
        this.calls++;
        this.gl30.glCompressedTexImage2D(i4, i5, i6, i7, i8, i9, i10, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glCompressedTexSubImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, Buffer buffer) {
        this.calls++;
        this.gl30.glCompressedTexSubImage2D(i4, i5, i6, i7, i8, i9, i10, i11, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glCopyBufferSubData(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl30.glCopyBufferSubData(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glCopyTexImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        this.calls++;
        this.gl30.glCopyTexImage2D(i4, i5, i6, i7, i8, i9, i10, i11);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glCopyTexSubImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        this.calls++;
        this.gl30.glCopyTexSubImage2D(i4, i5, i6, i7, i8, i9, i10, i11);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glCopyTexSubImage3D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.calls++;
        this.gl30.glCopyTexSubImage3D(i4, i5, i6, i7, i8, i9, i10, i11, i12);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glCreateProgram() {
        this.calls++;
        int glCreateProgram = this.gl30.glCreateProgram();
        check();
        return glCreateProgram;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glCreateShader(int i4) {
        this.calls++;
        int glCreateShader = this.gl30.glCreateShader(i4);
        check();
        return glCreateShader;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glCullFace(int i4) {
        this.calls++;
        this.gl30.glCullFace(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteBuffer(int i4) {
        this.calls++;
        this.gl30.glDeleteBuffer(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteBuffers(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glDeleteBuffers(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteFramebuffer(int i4) {
        this.calls++;
        this.gl30.glDeleteFramebuffer(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteFramebuffers(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glDeleteFramebuffers(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteProgram(int i4) {
        this.calls++;
        this.gl30.glDeleteProgram(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteQueries(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glDeleteQueries(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteQueries(int i4, int[] iArr, int i5) {
        this.calls++;
        this.gl30.glDeleteQueries(i4, iArr, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteRenderbuffer(int i4) {
        this.calls++;
        this.gl30.glDeleteRenderbuffer(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteRenderbuffers(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glDeleteRenderbuffers(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteSamplers(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glDeleteSamplers(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteSamplers(int i4, int[] iArr, int i5) {
        this.calls++;
        this.gl30.glDeleteSamplers(i4, iArr, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteShader(int i4) {
        this.calls++;
        this.gl30.glDeleteShader(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteTexture(int i4) {
        this.calls++;
        this.gl30.glDeleteTexture(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDeleteTextures(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glDeleteTextures(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteTransformFeedbacks(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glDeleteTransformFeedbacks(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteTransformFeedbacks(int i4, int[] iArr, int i5) {
        this.calls++;
        this.gl30.glDeleteTransformFeedbacks(i4, iArr, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteVertexArrays(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glDeleteVertexArrays(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteVertexArrays(int i4, int[] iArr, int i5) {
        this.calls++;
        this.gl30.glDeleteVertexArrays(i4, iArr, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDepthFunc(int i4) {
        this.calls++;
        this.gl30.glDepthFunc(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDepthMask(boolean z4) {
        this.calls++;
        this.gl30.glDepthMask(z4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDepthRangef(float f4, float f5) {
        this.calls++;
        this.gl30.glDepthRangef(f4, f5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDetachShader(int i4, int i5) {
        this.calls++;
        this.gl30.glDetachShader(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDisable(int i4) {
        this.calls++;
        this.gl30.glDisable(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDisableVertexAttribArray(int i4) {
        this.calls++;
        this.gl30.glDisableVertexAttribArray(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDrawArrays(int i4, int i5, int i6) {
        this.vertexCount.put(i6);
        this.drawCalls++;
        this.calls++;
        this.gl30.glDrawArrays(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDrawArraysInstanced(int i4, int i5, int i6, int i7) {
        this.vertexCount.put(i6);
        this.drawCalls++;
        this.calls++;
        this.gl30.glDrawArraysInstanced(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDrawBuffers(int i4, IntBuffer intBuffer) {
        this.drawCalls++;
        this.calls++;
        this.gl30.glDrawBuffers(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDrawElements(int i4, int i5, int i6, int i7) {
        this.vertexCount.put(i5);
        this.drawCalls++;
        this.calls++;
        this.gl30.glDrawElements(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glDrawElements(int i4, int i5, int i6, Buffer buffer) {
        this.vertexCount.put(i5);
        this.drawCalls++;
        this.calls++;
        this.gl30.glDrawElements(i4, i5, i6, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDrawElementsInstanced(int i4, int i5, int i6, int i7, int i8) {
        this.vertexCount.put(i5);
        this.drawCalls++;
        this.calls++;
        this.gl30.glDrawElementsInstanced(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDrawRangeElements(int i4, int i5, int i6, int i7, int i8, int i9) {
        this.vertexCount.put(i7);
        this.drawCalls++;
        this.calls++;
        this.gl30.glDrawRangeElements(i4, i5, i6, i7, i8, i9);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDrawRangeElements(int i4, int i5, int i6, int i7, int i8, Buffer buffer) {
        this.vertexCount.put(i7);
        this.drawCalls++;
        this.calls++;
        this.gl30.glDrawRangeElements(i4, i5, i6, i7, i8, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glEnable(int i4) {
        this.calls++;
        this.gl30.glEnable(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glEnableVertexAttribArray(int i4) {
        this.calls++;
        this.gl30.glEnableVertexAttribArray(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glEndQuery(int i4) {
        this.calls++;
        this.gl30.glEndQuery(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glEndTransformFeedback() {
        this.calls++;
        this.gl30.glEndTransformFeedback();
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glFinish() {
        this.calls++;
        this.gl30.glFinish();
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glFlush() {
        this.calls++;
        this.gl30.glFlush();
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glFlushMappedBufferRange(int i4, int i5, int i6) {
        this.calls++;
        this.gl30.glFlushMappedBufferRange(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glFramebufferRenderbuffer(int i4, int i5, int i6, int i7) {
        this.calls++;
        this.gl30.glFramebufferRenderbuffer(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glFramebufferTexture2D(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl30.glFramebufferTexture2D(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glFramebufferTextureLayer(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl30.glFramebufferTextureLayer(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glFrontFace(int i4) {
        this.calls++;
        this.gl30.glFrontFace(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGenBuffer() {
        this.calls++;
        int glGenBuffer = this.gl30.glGenBuffer();
        check();
        return glGenBuffer;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGenBuffers(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGenBuffers(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGenFramebuffer() {
        this.calls++;
        int glGenFramebuffer = this.gl30.glGenFramebuffer();
        check();
        return glGenFramebuffer;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGenFramebuffers(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGenFramebuffers(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenQueries(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGenQueries(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenQueries(int i4, int[] iArr, int i5) {
        this.calls++;
        this.gl30.glGenQueries(i4, iArr, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGenRenderbuffer() {
        this.calls++;
        int glGenRenderbuffer = this.gl30.glGenRenderbuffer();
        check();
        return glGenRenderbuffer;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGenRenderbuffers(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGenRenderbuffers(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenSamplers(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGenSamplers(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenSamplers(int i4, int[] iArr, int i5) {
        this.calls++;
        this.gl30.glGenSamplers(i4, iArr, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGenTexture() {
        this.calls++;
        int glGenTexture = this.gl30.glGenTexture();
        check();
        return glGenTexture;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGenTextures(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGenTextures(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenTransformFeedbacks(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGenTransformFeedbacks(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenTransformFeedbacks(int i4, int[] iArr, int i5) {
        this.calls++;
        this.gl30.glGenTransformFeedbacks(i4, iArr, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenVertexArrays(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGenVertexArrays(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenVertexArrays(int i4, int[] iArr, int i5) {
        this.calls++;
        this.gl30.glGenVertexArrays(i4, iArr, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGenerateMipmap(int i4) {
        this.calls++;
        this.gl30.glGenerateMipmap(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public String glGetActiveAttrib(int i4, int i5, IntBuffer intBuffer, IntBuffer intBuffer2) {
        this.calls++;
        String glGetActiveAttrib = this.gl30.glGetActiveAttrib(i4, i5, intBuffer, intBuffer2);
        check();
        return glGetActiveAttrib;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public String glGetActiveUniform(int i4, int i5, IntBuffer intBuffer, IntBuffer intBuffer2) {
        this.calls++;
        String glGetActiveUniform = this.gl30.glGetActiveUniform(i4, i5, intBuffer, intBuffer2);
        check();
        return glGetActiveUniform;
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public String glGetActiveUniformBlockName(int i4, int i5) {
        this.calls++;
        String glGetActiveUniformBlockName = this.gl30.glGetActiveUniformBlockName(i4, i5);
        check();
        return glGetActiveUniformBlockName;
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetActiveUniformBlockName(int i4, int i5, Buffer buffer, Buffer buffer2) {
        this.calls++;
        this.gl30.glGetActiveUniformBlockName(i4, i5, buffer, buffer2);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetActiveUniformBlockiv(int i4, int i5, int i6, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetActiveUniformBlockiv(i4, i5, i6, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetActiveUniformsiv(int i4, int i5, IntBuffer intBuffer, int i6, IntBuffer intBuffer2) {
        this.calls++;
        this.gl30.glGetActiveUniformsiv(i4, i5, intBuffer, i6, intBuffer2);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetAttachedShaders(int i4, int i5, Buffer buffer, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetAttachedShaders(i4, i5, buffer, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGetAttribLocation(int i4, String str) {
        this.calls++;
        int glGetAttribLocation = this.gl30.glGetAttribLocation(i4, str);
        check();
        return glGetAttribLocation;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetBooleanv(int i4, Buffer buffer) {
        this.calls++;
        this.gl30.glGetBooleanv(i4, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetBufferParameteri64v(int i4, int i5, LongBuffer longBuffer) {
        this.calls++;
        this.gl30.glGetBufferParameteri64v(i4, i5, longBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetBufferParameteriv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetBufferParameteriv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public Buffer glGetBufferPointerv(int i4, int i5) {
        this.calls++;
        Buffer glGetBufferPointerv = this.gl30.glGetBufferPointerv(i4, i5);
        check();
        return glGetBufferPointerv;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGetError() {
        this.calls++;
        return this.gl30.glGetError();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetFloatv(int i4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glGetFloatv(i4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public int glGetFragDataLocation(int i4, String str) {
        this.calls++;
        int glGetFragDataLocation = this.gl30.glGetFragDataLocation(i4, str);
        check();
        return glGetFragDataLocation;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetFramebufferAttachmentParameteriv(int i4, int i5, int i6, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetFramebufferAttachmentParameteriv(i4, i5, i6, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetInteger64v(int i4, LongBuffer longBuffer) {
        this.calls++;
        this.gl30.glGetInteger64v(i4, longBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetIntegerv(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetIntegerv(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public String glGetProgramInfoLog(int i4) {
        this.calls++;
        String glGetProgramInfoLog = this.gl30.glGetProgramInfoLog(i4);
        check();
        return glGetProgramInfoLog;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetProgramiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetProgramiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetQueryObjectuiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetQueryObjectuiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetQueryiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetQueryiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetRenderbufferParameteriv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetRenderbufferParameteriv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetSamplerParameterfv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glGetSamplerParameterfv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetSamplerParameteriv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetSamplerParameteriv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public String glGetShaderInfoLog(int i4) {
        this.calls++;
        String glGetShaderInfoLog = this.gl30.glGetShaderInfoLog(i4);
        check();
        return glGetShaderInfoLog;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetShaderPrecisionFormat(int i4, int i5, IntBuffer intBuffer, IntBuffer intBuffer2) {
        this.calls++;
        this.gl30.glGetShaderPrecisionFormat(i4, i5, intBuffer, intBuffer2);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetShaderiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetShaderiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public String glGetString(int i4) {
        this.calls++;
        String glGetString = this.gl30.glGetString(i4);
        check();
        return glGetString;
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public String glGetStringi(int i4, int i5) {
        this.calls++;
        String glGetStringi = this.gl30.glGetStringi(i4, i5);
        check();
        return glGetStringi;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetTexParameterfv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glGetTexParameterfv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetTexParameteriv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetTexParameteriv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public int glGetUniformBlockIndex(int i4, String str) {
        this.calls++;
        int glGetUniformBlockIndex = this.gl30.glGetUniformBlockIndex(i4, str);
        check();
        return glGetUniformBlockIndex;
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetUniformIndices(int i4, String[] strArr, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetUniformIndices(i4, strArr, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public int glGetUniformLocation(int i4, String str) {
        this.calls++;
        int glGetUniformLocation = this.gl30.glGetUniformLocation(i4, str);
        check();
        return glGetUniformLocation;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetUniformfv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glGetUniformfv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetUniformiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetUniformiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetUniformuiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetUniformuiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetVertexAttribIiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetVertexAttribIiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetVertexAttribIuiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetVertexAttribIuiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetVertexAttribPointerv(int i4, int i5, Buffer buffer) {
        this.calls++;
        this.gl30.glGetVertexAttribPointerv(i4, i5, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetVertexAttribfv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glGetVertexAttribfv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glGetVertexAttribiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glGetVertexAttribiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glHint(int i4, int i5) {
        this.calls++;
        this.gl30.glHint(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glInvalidateFramebuffer(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glInvalidateFramebuffer(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glInvalidateSubFramebuffer(int i4, int i5, IntBuffer intBuffer, int i6, int i7, int i8, int i9) {
        this.calls++;
        this.gl30.glInvalidateSubFramebuffer(i4, i5, intBuffer, i6, i7, i8, i9);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsBuffer(int i4) {
        this.calls++;
        boolean glIsBuffer = this.gl30.glIsBuffer(i4);
        check();
        return glIsBuffer;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsEnabled(int i4) {
        this.calls++;
        boolean glIsEnabled = this.gl30.glIsEnabled(i4);
        check();
        return glIsEnabled;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsFramebuffer(int i4) {
        this.calls++;
        boolean glIsFramebuffer = this.gl30.glIsFramebuffer(i4);
        check();
        return glIsFramebuffer;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsProgram(int i4) {
        this.calls++;
        boolean glIsProgram = this.gl30.glIsProgram(i4);
        check();
        return glIsProgram;
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public boolean glIsQuery(int i4) {
        this.calls++;
        boolean glIsQuery = this.gl30.glIsQuery(i4);
        check();
        return glIsQuery;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsRenderbuffer(int i4) {
        this.calls++;
        boolean glIsRenderbuffer = this.gl30.glIsRenderbuffer(i4);
        check();
        return glIsRenderbuffer;
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public boolean glIsSampler(int i4) {
        this.calls++;
        boolean glIsSampler = this.gl30.glIsSampler(i4);
        check();
        return glIsSampler;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsShader(int i4) {
        this.calls++;
        boolean glIsShader = this.gl30.glIsShader(i4);
        check();
        return glIsShader;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public boolean glIsTexture(int i4) {
        this.calls++;
        boolean glIsTexture = this.gl30.glIsTexture(i4);
        check();
        return glIsTexture;
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public boolean glIsTransformFeedback(int i4) {
        this.calls++;
        boolean glIsTransformFeedback = this.gl30.glIsTransformFeedback(i4);
        check();
        return glIsTransformFeedback;
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public boolean glIsVertexArray(int i4) {
        this.calls++;
        boolean glIsVertexArray = this.gl30.glIsVertexArray(i4);
        check();
        return glIsVertexArray;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glLineWidth(float f4) {
        this.calls++;
        this.gl30.glLineWidth(f4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glLinkProgram(int i4) {
        this.calls++;
        this.gl30.glLinkProgram(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public Buffer glMapBufferRange(int i4, int i5, int i6, int i7) {
        this.calls++;
        Buffer glMapBufferRange = this.gl30.glMapBufferRange(i4, i5, i6, i7);
        check();
        return glMapBufferRange;
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glPauseTransformFeedback() {
        this.calls++;
        this.gl30.glPauseTransformFeedback();
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glPixelStorei(int i4, int i5) {
        this.calls++;
        this.gl30.glPixelStorei(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glPolygonOffset(float f4, float f5) {
        this.calls++;
        this.gl30.glPolygonOffset(f4, f5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glProgramParameteri(int i4, int i5, int i6) {
        this.calls++;
        this.gl30.glProgramParameteri(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glReadBuffer(int i4) {
        this.calls++;
        this.gl30.glReadBuffer(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glReadPixels(int i4, int i5, int i6, int i7, int i8, int i9, Buffer buffer) {
        this.calls++;
        this.gl30.glReadPixels(i4, i5, i6, i7, i8, i9, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glReleaseShaderCompiler() {
        this.calls++;
        this.gl30.glReleaseShaderCompiler();
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glRenderbufferStorage(int i4, int i5, int i6, int i7) {
        this.calls++;
        this.gl30.glRenderbufferStorage(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glRenderbufferStorageMultisample(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl30.glRenderbufferStorageMultisample(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glResumeTransformFeedback() {
        this.calls++;
        this.gl30.glResumeTransformFeedback();
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glSampleCoverage(float f4, boolean z4) {
        this.calls++;
        this.gl30.glSampleCoverage(f4, z4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glSamplerParameterf(int i4, int i5, float f4) {
        this.calls++;
        this.gl30.glSamplerParameterf(i4, i5, f4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glSamplerParameterfv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glSamplerParameterfv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glSamplerParameteri(int i4, int i5, int i6) {
        this.calls++;
        this.gl30.glSamplerParameteri(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glSamplerParameteriv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glSamplerParameteriv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glScissor(int i4, int i5, int i6, int i7) {
        this.calls++;
        this.gl30.glScissor(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glShaderBinary(int i4, IntBuffer intBuffer, int i5, Buffer buffer, int i6) {
        this.calls++;
        this.gl30.glShaderBinary(i4, intBuffer, i5, buffer, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glShaderSource(int i4, String str) {
        this.calls++;
        this.gl30.glShaderSource(i4, str);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glStencilFunc(int i4, int i5, int i6) {
        this.calls++;
        this.gl30.glStencilFunc(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glStencilFuncSeparate(int i4, int i5, int i6, int i7) {
        this.calls++;
        this.gl30.glStencilFuncSeparate(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glStencilMask(int i4) {
        this.calls++;
        this.gl30.glStencilMask(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glStencilMaskSeparate(int i4, int i5) {
        this.calls++;
        this.gl30.glStencilMaskSeparate(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glStencilOp(int i4, int i5, int i6) {
        this.calls++;
        this.gl30.glStencilOp(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glStencilOpSeparate(int i4, int i5, int i6, int i7) {
        this.calls++;
        this.gl30.glStencilOpSeparate(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTexImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.calls++;
        this.gl30.glTexImage2D(i4, i5, i6, i7, i8, i9, i10, i11, i12);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glTexImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, Buffer buffer) {
        this.calls++;
        this.gl30.glTexImage2D(i4, i5, i6, i7, i8, i9, i10, i11, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTexImage3D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this.calls++;
        this.gl30.glTexImage3D(i4, i5, i6, i7, i8, i9, i10, i11, i12, i13);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTexImage3D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, Buffer buffer) {
        this.calls++;
        this.gl30.glTexImage3D(i4, i5, i6, i7, i8, i9, i10, i11, i12, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glTexParameterf(int i4, int i5, float f4) {
        this.calls++;
        this.gl30.glTexParameterf(i4, i5, f4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glTexParameterfv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glTexParameterfv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glTexParameteri(int i4, int i5, int i6) {
        this.calls++;
        this.gl30.glTexParameteri(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glTexParameteriv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glTexParameteriv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTexSubImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this.calls++;
        this.gl30.glTexSubImage2D(i4, i5, i6, i7, i8, i9, i10, i11, i12);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glTexSubImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, Buffer buffer) {
        this.calls++;
        this.gl30.glTexSubImage2D(i4, i5, i6, i7, i8, i9, i10, i11, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTexSubImage3D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this.calls++;
        this.gl30.glTexSubImage3D(i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTexSubImage3D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, Buffer buffer) {
        this.calls++;
        this.gl30.glTexSubImage3D(i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTransformFeedbackVaryings(int i4, String[] strArr, int i5) {
        this.calls++;
        this.gl30.glTransformFeedbackVaryings(i4, strArr, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform1f(int i4, float f4) {
        this.calls++;
        this.gl30.glUniform1f(i4, f4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform1fv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniform1fv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform1fv(int i4, int i5, float[] fArr, int i6) {
        this.calls++;
        this.gl30.glUniform1fv(i4, i5, fArr, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform1i(int i4, int i5) {
        this.calls++;
        this.gl30.glUniform1i(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform1iv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glUniform1iv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform1iv(int i4, int i5, int[] iArr, int i6) {
        this.calls++;
        this.gl30.glUniform1iv(i4, i5, iArr, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniform1uiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glUniform1uiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform2f(int i4, float f4, float f5) {
        this.calls++;
        this.gl30.glUniform2f(i4, f4, f5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform2fv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniform2fv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform2fv(int i4, int i5, float[] fArr, int i6) {
        this.calls++;
        this.gl30.glUniform2fv(i4, i5, fArr, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform2i(int i4, int i5, int i6) {
        this.calls++;
        this.gl30.glUniform2i(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform2iv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glUniform2iv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform2iv(int i4, int i5, int[] iArr, int i6) {
        this.calls++;
        this.gl30.glUniform2iv(i4, i5, iArr, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform3f(int i4, float f4, float f5, float f6) {
        this.calls++;
        this.gl30.glUniform3f(i4, f4, f5, f6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform3fv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniform3fv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform3fv(int i4, int i5, float[] fArr, int i6) {
        this.calls++;
        this.gl30.glUniform3fv(i4, i5, fArr, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform3i(int i4, int i5, int i6, int i7) {
        this.calls++;
        this.gl30.glUniform3i(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform3iv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glUniform3iv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform3iv(int i4, int i5, int[] iArr, int i6) {
        this.calls++;
        this.gl30.glUniform3iv(i4, i5, iArr, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniform3uiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glUniform3uiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform4f(int i4, float f4, float f5, float f6, float f7) {
        this.calls++;
        this.gl30.glUniform4f(i4, f4, f5, f6, f7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform4fv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniform4fv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform4fv(int i4, int i5, float[] fArr, int i6) {
        this.calls++;
        this.gl30.glUniform4fv(i4, i5, fArr, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform4i(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl30.glUniform4i(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform4iv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glUniform4iv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniform4iv(int i4, int i5, int[] iArr, int i6) {
        this.calls++;
        this.gl30.glUniform4iv(i4, i5, iArr, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniform4uiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl30.glUniform4uiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformBlockBinding(int i4, int i5, int i6) {
        this.calls++;
        this.gl30.glUniformBlockBinding(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniformMatrix2fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniformMatrix2fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniformMatrix2fv(int i4, int i5, boolean z4, float[] fArr, int i6) {
        this.calls++;
        this.gl30.glUniformMatrix2fv(i4, i5, z4, fArr, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformMatrix2x3fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniformMatrix2x3fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformMatrix2x4fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniformMatrix2x4fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniformMatrix3fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniformMatrix3fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniformMatrix3fv(int i4, int i5, boolean z4, float[] fArr, int i6) {
        this.calls++;
        this.gl30.glUniformMatrix3fv(i4, i5, z4, fArr, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformMatrix3x2fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniformMatrix3x2fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformMatrix3x4fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniformMatrix3x4fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniformMatrix4fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniformMatrix4fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUniformMatrix4fv(int i4, int i5, boolean z4, float[] fArr, int i6) {
        this.calls++;
        this.gl30.glUniformMatrix4fv(i4, i5, z4, fArr, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformMatrix4x2fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniformMatrix4x2fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformMatrix4x3fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glUniformMatrix4x3fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public boolean glUnmapBuffer(int i4) {
        this.calls++;
        boolean glUnmapBuffer = this.gl30.glUnmapBuffer(i4);
        check();
        return glUnmapBuffer;
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glUseProgram(int i4) {
        this.shaderSwitches++;
        this.calls++;
        this.gl30.glUseProgram(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glValidateProgram(int i4) {
        this.calls++;
        this.gl30.glValidateProgram(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib1f(int i4, float f4) {
        this.calls++;
        this.gl30.glVertexAttrib1f(i4, f4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib1fv(int i4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glVertexAttrib1fv(i4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib2f(int i4, float f4, float f5) {
        this.calls++;
        this.gl30.glVertexAttrib2f(i4, f4, f5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib2fv(int i4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glVertexAttrib2fv(i4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib3f(int i4, float f4, float f5, float f6) {
        this.calls++;
        this.gl30.glVertexAttrib3f(i4, f4, f5, f6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib3fv(int i4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glVertexAttrib3fv(i4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib4f(int i4, float f4, float f5, float f6, float f7) {
        this.calls++;
        this.gl30.glVertexAttrib4f(i4, f4, f5, f6, f7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttrib4fv(int i4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl30.glVertexAttrib4fv(i4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glVertexAttribDivisor(int i4, int i5) {
        this.calls++;
        this.gl30.glVertexAttribDivisor(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glVertexAttribI4i(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl30.glVertexAttribI4i(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glVertexAttribI4ui(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl30.glVertexAttribI4ui(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glVertexAttribIPointer(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl30.glVertexAttribIPointer(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttribPointer(int i4, int i5, int i6, boolean z4, int i7, int i8) {
        this.calls++;
        this.gl30.glVertexAttribPointer(i4, i5, i6, z4, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glVertexAttribPointer(int i4, int i5, int i6, boolean z4, int i7, Buffer buffer) {
        this.calls++;
        this.gl30.glVertexAttribPointer(i4, i5, i6, z4, i7, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL20
    public void glViewport(int i4, int i5, int i6, int i7) {
        this.calls++;
        this.gl30.glViewport(i4, i5, i6, i7);
        check();
    }
}
