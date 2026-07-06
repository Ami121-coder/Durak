package com.badlogic.gdx.graphics.profiling;

import com.badlogic.gdx.graphics.GL31;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;

/* loaded from: classes.dex */
public class GL31Interceptor extends GL30Interceptor implements GL31 {
    final GL31 gl31;

    public GL31Interceptor(GLProfiler gLProfiler, GL31 gl31) {
        super(gLProfiler, gl31);
        this.gl31 = gl31;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void check() {
        int glGetError = this.gl30.glGetError();
        while (glGetError != 0) {
            this.glProfiler.getListener().onError(glGetError);
            glGetError = this.gl30.glGetError();
        }
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glActiveShaderProgram(int i4, int i5) {
        this.calls++;
        this.gl31.glActiveShaderProgram(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glBindImageTexture(int i4, int i5, int i6, boolean z4, int i7, int i8, int i9) {
        this.calls++;
        this.gl31.glBindImageTexture(i4, i5, i6, z4, i7, i8, i9);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glBindProgramPipeline(int i4) {
        this.calls++;
        this.gl31.glBindProgramPipeline(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glBindVertexBuffer(int i4, int i5, long j2, int i6) {
        this.calls++;
        this.gl31.glBindVertexBuffer(i4, i5, j2, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public int glCreateShaderProgramv(int i4, String[] strArr) {
        this.calls++;
        int glCreateShaderProgramv = this.gl31.glCreateShaderProgramv(i4, strArr);
        check();
        return glCreateShaderProgramv;
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glDeleteProgramPipelines(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glDeleteProgramPipelines(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glDispatchCompute(int i4, int i5, int i6) {
        this.calls++;
        this.gl31.glDispatchCompute(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glDispatchComputeIndirect(long j2) {
        this.calls++;
        this.gl31.glDispatchComputeIndirect(j2);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glDrawArraysIndirect(int i4, long j2) {
        this.drawCalls++;
        this.calls++;
        this.gl31.glDrawArraysIndirect(i4, j2);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glDrawElementsIndirect(int i4, int i5, long j2) {
        this.drawCalls++;
        this.calls++;
        this.gl31.glDrawElementsIndirect(i4, i5, j2);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glFramebufferParameteri(int i4, int i5, int i6) {
        this.calls++;
        this.gl31.glFramebufferParameteri(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glGenProgramPipelines(int i4, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glGenProgramPipelines(i4, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glGetBooleani_v(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glGetBooleani_v(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glGetFramebufferParameteriv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glGetFramebufferParameteriv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glGetMultisamplefv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glGetMultisamplefv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glGetProgramInterfaceiv(int i4, int i5, int i6, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glGetProgramInterfaceiv(i4, i5, i6, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public String glGetProgramPipelineInfoLog(int i4) {
        this.calls++;
        String glGetProgramPipelineInfoLog = this.gl31.glGetProgramPipelineInfoLog(i4);
        check();
        return glGetProgramPipelineInfoLog;
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glGetProgramPipelineiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glGetProgramPipelineiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public int glGetProgramResourceIndex(int i4, int i5, String str) {
        this.calls++;
        int glGetProgramResourceIndex = this.gl31.glGetProgramResourceIndex(i4, i5, str);
        check();
        return glGetProgramResourceIndex;
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public int glGetProgramResourceLocation(int i4, int i5, String str) {
        this.calls++;
        int glGetProgramResourceLocation = this.gl31.glGetProgramResourceLocation(i4, i5, str);
        check();
        return glGetProgramResourceLocation;
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public String glGetProgramResourceName(int i4, int i5, int i6) {
        this.calls++;
        String glGetProgramResourceName = this.gl31.glGetProgramResourceName(i4, i5, i6);
        check();
        return glGetProgramResourceName;
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glGetProgramResourceiv(int i4, int i5, int i6, IntBuffer intBuffer, IntBuffer intBuffer2, IntBuffer intBuffer3) {
        this.calls++;
        this.gl31.glGetProgramResourceiv(i4, i5, i6, intBuffer, intBuffer2, intBuffer3);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glGetTexLevelParameterfv(int i4, int i5, int i6, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glGetTexLevelParameterfv(i4, i5, i6, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glGetTexLevelParameteriv(int i4, int i5, int i6, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glGetTexLevelParameteriv(i4, i5, i6, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public boolean glIsProgramPipeline(int i4) {
        this.calls++;
        boolean glIsProgramPipeline = this.gl31.glIsProgramPipeline(i4);
        check();
        return glIsProgramPipeline;
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glMemoryBarrier(int i4) {
        this.calls++;
        this.gl31.glMemoryBarrier(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glMemoryBarrierByRegion(int i4) {
        this.calls++;
        this.gl31.glMemoryBarrierByRegion(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform1f(int i4, int i5, float f4) {
        this.calls++;
        this.gl31.glProgramUniform1f(i4, i5, f4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform1fv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniform1fv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform1i(int i4, int i5, int i6) {
        this.calls++;
        this.gl31.glProgramUniform1i(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform1iv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glProgramUniform1iv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform1ui(int i4, int i5, int i6) {
        this.calls++;
        this.gl31.glProgramUniform1ui(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform1uiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glProgramUniform1uiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform2f(int i4, int i5, float f4, float f5) {
        this.calls++;
        this.gl31.glProgramUniform2f(i4, i5, f4, f5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform2fv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniform2fv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform2i(int i4, int i5, int i6, int i7) {
        this.calls++;
        this.gl31.glProgramUniform2i(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform2iv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glProgramUniform2iv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform2ui(int i4, int i5, int i6, int i7) {
        this.calls++;
        this.gl31.glProgramUniform2ui(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform2uiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glProgramUniform2uiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform3f(int i4, int i5, float f4, float f5, float f6) {
        this.calls++;
        this.gl31.glProgramUniform3f(i4, i5, f4, f5, f6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform3fv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniform3fv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform3i(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl31.glProgramUniform3i(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform3iv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glProgramUniform3iv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform3ui(int i4, int i5, int i6, int i7, int i8) {
        this.calls++;
        this.gl31.glProgramUniform3ui(i4, i5, i6, i7, i8);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform3uiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glProgramUniform3uiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform4f(int i4, int i5, float f4, float f5, float f6, float f7) {
        this.calls++;
        this.gl31.glProgramUniform4f(i4, i5, f4, f5, f6, f7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform4fv(int i4, int i5, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniform4fv(i4, i5, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform4i(int i4, int i5, int i6, int i7, int i8, int i9) {
        this.calls++;
        this.gl31.glProgramUniform4i(i4, i5, i6, i7, i8, i9);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform4iv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glProgramUniform4iv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform4ui(int i4, int i5, int i6, int i7, int i8, int i9) {
        this.calls++;
        this.gl31.glProgramUniform4ui(i4, i5, i6, i7, i8, i9);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniform4uiv(int i4, int i5, IntBuffer intBuffer) {
        this.calls++;
        this.gl31.glProgramUniform4uiv(i4, i5, intBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniformMatrix2fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniformMatrix2fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniformMatrix2x3fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniformMatrix2x3fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniformMatrix2x4fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniformMatrix2x4fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniformMatrix3fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniformMatrix3fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniformMatrix3x2fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniformMatrix3x2fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniformMatrix3x4fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniformMatrix3x4fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniformMatrix4fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniformMatrix4fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniformMatrix4x2fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniformMatrix4x2fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glProgramUniformMatrix4x3fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        this.calls++;
        this.gl31.glProgramUniformMatrix4x3fv(i4, i5, z4, floatBuffer);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glSampleMaski(int i4, int i5) {
        this.calls++;
        this.gl31.glSampleMaski(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glTexStorage2DMultisample(int i4, int i5, int i6, int i7, int i8, boolean z4) {
        this.calls++;
        this.gl31.glTexStorage2DMultisample(i4, i5, i6, i7, i8, z4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glUseProgramStages(int i4, int i5, int i6) {
        this.calls++;
        this.gl31.glUseProgramStages(i4, i5, i6);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glValidateProgramPipeline(int i4) {
        this.calls++;
        this.gl31.glValidateProgramPipeline(i4);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glVertexAttribBinding(int i4, int i5) {
        this.calls++;
        this.gl31.glVertexAttribBinding(i4, i5);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glVertexAttribFormat(int i4, int i5, int i6, boolean z4, int i7) {
        this.calls++;
        this.gl31.glVertexAttribFormat(i4, i5, i6, z4, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glVertexAttribIFormat(int i4, int i5, int i6, int i7) {
        this.calls++;
        this.gl31.glVertexAttribIFormat(i4, i5, i6, i7);
        check();
    }

    @Override // com.badlogic.gdx.graphics.GL31
    public void glVertexBindingDivisor(int i4, int i5) {
        this.calls++;
        this.gl31.glVertexBindingDivisor(i4, i5);
        check();
    }
}
