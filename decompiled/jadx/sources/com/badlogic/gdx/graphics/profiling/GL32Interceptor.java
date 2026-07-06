package com.badlogic.gdx.graphics.profiling;

import com.badlogic.gdx.graphics.GL32;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* loaded from: classes.dex */
public class GL32Interceptor extends GL31Interceptor implements GL32 {
    final GL32 gl32;

    public GL32Interceptor(GLProfiler gLProfiler, GL32 gl32) {
        super(gLProfiler, gl32);
        this.gl32 = gl32;
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glBlendBarrier() {
        this.calls++;
        this.gl32.glBlendBarrier();
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glBlendEquationSeparatei(int i4, int i5, int i6) {
        this.calls++;
        this.gl32.glBlendEquationSeparatei(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glBlendEquationi(int i4, int i5) {
        this.calls++;
        this.gl32.glBlendEquationi(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glBlendFuncSeparatei(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl32.glBlendFuncSeparatei(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glBlendFunci(int i4, int i5, int i6) {
        this.calls++;
        this.gl32.glBlendFunci(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glColorMaski(int i4, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.calls++;
        this.gl32.glColorMaski(i4, z4, z5, z6, z7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glCopyImageSubData(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.calls++;
        this.gl32.glCopyImageSubData(i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glDebugMessageCallback(GL32.DebugProc debugProc) {
        this.calls++;
        this.gl32.glDebugMessageCallback(debugProc);
        check();
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glDebugMessageControl(int i4, int i5, int i6, IntBuffer intBuffer, boolean z4) {
        this.calls++;
        this.gl32.glDebugMessageControl(i4, i5, i6, intBuffer, z4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glDebugMessageInsert(int i4, int i5, int i6, int i7, String str) {
        this.calls++;
        this.gl32.glDebugMessageInsert(i4, i5, i6, i7, str);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glDisablei(int i4, int i5) {
        this.calls++;
        this.gl32.glDisablei(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glDrawElementsBaseVertex(int i4, int i5, int i6, Buffer buffer, int i7) {
        this.vertexCount.put(i5);
        this.drawCalls++;
        this.calls++;
        this.gl32.glDrawElementsBaseVertex(i4, i5, i6, buffer, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glDrawElementsInstancedBaseVertex(int i4, int i5, int i6, int i7, int i8, int i9) {
        this.vertexCount.put(i5);
        this.drawCalls++;
        this.calls++;
        this.gl32.glDrawElementsInstancedBaseVertex(i4, i5, i6, i7, i8, i9);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glDrawElementsInstancedBaseVertex(int i4, int i5, int i6, Buffer buffer, int i7, int i8) {
        this.vertexCount.put(i5);
        this.drawCalls++;
        this.calls++;
        this.gl32.glDrawElementsInstancedBaseVertex(i4, i5, i6, buffer, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glDrawRangeElementsBaseVertex(int i4, int i5, int i6, int i7, int i8, Buffer buffer, int i9) {
        this.vertexCount.put(i7);
        this.drawCalls++;
        this.calls++;
        this.gl32.glDrawRangeElementsBaseVertex(i4, i5, i6, i7, i8, buffer, i9);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glEnablei(int i4, int i5) {
        this.calls++;
        this.gl32.glEnablei(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glFramebufferTexture(int i4, int i5, int i6, int i7) {
        this.calls++;
        this.gl32.glFramebufferTexture(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public int glGetDebugMessageLog(int i4, IntBuffer intBuffer, IntBuffer intBuffer2, IntBuffer intBuffer3, IntBuffer intBuffer4, IntBuffer intBuffer5, ByteBuffer byteBuffer) {
        this.calls++;
        int glGetDebugMessageLog = this.gl32.glGetDebugMessageLog(i4, intBuffer, intBuffer2, intBuffer3, intBuffer4, intBuffer5, byteBuffer);
        check();
        return glGetDebugMessageLog;
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public int glGetGraphicsResetStatus() {
        this.calls++;
        int glGetGraphicsResetStatus = this.gl32.glGetGraphicsResetStatus();
        check();
        return glGetGraphicsResetStatus;
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public String glGetObjectLabel(int i4, int i5) {
        this.calls++;
        String glGetObjectLabel = this.gl32.glGetObjectLabel(i4, i5);
        check();
        return glGetObjectLabel;
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public long glGetPointerv(int i4) {
        this.calls++;
        long glGetPointerv = this.gl32.glGetPointerv(i4);
        check();
        return glGetPointerv;
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glGetSamplerParameterIiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl32.glGetSamplerParameterIiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glGetSamplerParameterIuiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl32.glGetSamplerParameterIuiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glGetTexParameterIiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl32.glGetTexParameterIiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glGetTexParameterIuiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl32.glGetTexParameterIuiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glGetnUniformfv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl32.glGetnUniformfv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glGetnUniformiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl32.glGetnUniformiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glGetnUniformuiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl32.glGetnUniformuiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public boolean glIsEnabledi(int i4, int i5) {
        this.calls++;
        boolean glIsEnabledi = this.gl32.glIsEnabledi(i4, i5);
        check();
        return glIsEnabledi;
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glMinSampleShading(float f4) {
        this.calls++;
        this.gl32.glMinSampleShading(f4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glObjectLabel(int i4, int i5, String str) {
        this.calls++;
        this.gl32.glObjectLabel(i4, i5, str);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glPatchParameteri(int i4, int i5) {
        this.calls++;
        this.gl32.glPatchParameteri(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glPopDebugGroup() {
        this.calls++;
        this.gl32.glPopDebugGroup();
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glPushDebugGroup(int i4, int i5, String str) {
        this.calls++;
        this.gl32.glPushDebugGroup(i4, i5, str);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glReadnPixels(int i4, int i5, int i6, int i7, int i8, int i9, int i10, Buffer buffer) {
        this.calls++;
        this.gl32.glReadnPixels(i4, i5, i6, i7, i8, i9, i10, buffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glSamplerParameterIiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl32.glSamplerParameterIiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glSamplerParameterIuiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl32.glSamplerParameterIuiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glTexBuffer(int i4, int i5, int i6) {
        this.calls++;
        this.gl32.glTexBuffer(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glTexBufferRange(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl32.glTexBufferRange(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glTexParameterIiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl32.glTexParameterIiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glTexParameterIuiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl32.glTexParameterIuiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL32
    public void glTexStorage3DMultisample(int i4, int i5, int i6, int i7, int i8, int i9, boolean z4) {
        this.calls++;
        this.gl32.glTexStorage3DMultisample(i4, i5, i6, i7, i8, i9, z4);
        check();
    }
}
