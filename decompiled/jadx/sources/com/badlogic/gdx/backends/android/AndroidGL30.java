package com.badlogic.gdx.backends.android;

import android.opengl.GLES20;
import android.opengl.GLES30;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;

/* loaded from: classes.dex */
public class AndroidGL30 extends AndroidGL20 implements GL30 {
    @Override // com.badlogic.gdx.graphics.GL30
    public void glBeginQuery(int i4, int i5) {
        GLES30.glBeginQuery(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBeginTransformFeedback(int i4) {
        GLES30.glBeginTransformFeedback(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBindBufferBase(int i4, int i5, int i6) {
        GLES30.glBindBufferBase(i4, i5, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBindBufferRange(int i4, int i5, int i6, int i7, int i8) {
        GLES30.glBindBufferRange(i4, i5, i6, i7, i8);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBindSampler(int i4, int i5) {
        GLES30.glBindSampler(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBindTransformFeedback(int i4, int i5) {
        GLES30.glBindTransformFeedback(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBindVertexArray(int i4) {
        GLES30.glBindVertexArray(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glBlitFramebuffer(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        GLES30.glBlitFramebuffer(i4, i5, i6, i7, i8, i9, i10, i11, i12, i13);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glClearBufferfi(int i4, int i5, float f4, int i6) {
        GLES30.glClearBufferfi(i4, i5, f4, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glClearBufferfv(int i4, int i5, FloatBuffer floatBuffer) {
        GLES30.glClearBufferfv(i4, i5, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glClearBufferiv(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glClearBufferiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glClearBufferuiv(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glClearBufferuiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glCopyBufferSubData(int i4, int i5, int i6, int i7, int i8) {
        GLES30.glCopyBufferSubData(i4, i5, i6, i7, i8);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glCopyTexSubImage3D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        GLES30.glCopyTexSubImage3D(i4, i5, i6, i7, i8, i9, i10, i11, i12);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteQueries(int i4, IntBuffer intBuffer) {
        GLES30.glDeleteQueries(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteQueries(int i4, int[] iArr, int i5) {
        GLES30.glDeleteQueries(i4, iArr, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteSamplers(int i4, IntBuffer intBuffer) {
        GLES30.glDeleteSamplers(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteSamplers(int i4, int[] iArr, int i5) {
        GLES30.glDeleteSamplers(i4, iArr, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteTransformFeedbacks(int i4, IntBuffer intBuffer) {
        GLES30.glDeleteTransformFeedbacks(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteTransformFeedbacks(int i4, int[] iArr, int i5) {
        GLES30.glDeleteTransformFeedbacks(i4, iArr, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteVertexArrays(int i4, IntBuffer intBuffer) {
        GLES30.glDeleteVertexArrays(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDeleteVertexArrays(int i4, int[] iArr, int i5) {
        GLES30.glDeleteVertexArrays(i4, iArr, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDrawArraysInstanced(int i4, int i5, int i6, int i7) {
        GLES30.glDrawArraysInstanced(i4, i5, i6, i7);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDrawBuffers(int i4, IntBuffer intBuffer) {
        GLES30.glDrawBuffers(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDrawElementsInstanced(int i4, int i5, int i6, int i7, int i8) {
        GLES30.glDrawElementsInstanced(i4, i5, i6, i7, i8);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDrawRangeElements(int i4, int i5, int i6, int i7, int i8, int i9) {
        GLES30.glDrawRangeElements(i4, i5, i6, i7, i8, i9);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glDrawRangeElements(int i4, int i5, int i6, int i7, int i8, Buffer buffer) {
        GLES30.glDrawRangeElements(i4, i5, i6, i7, i8, buffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glEndQuery(int i4) {
        GLES30.glEndQuery(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glEndTransformFeedback() {
        GLES30.glEndTransformFeedback();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glFlushMappedBufferRange(int i4, int i5, int i6) {
        GLES30.glFlushMappedBufferRange(i4, i5, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glFramebufferTextureLayer(int i4, int i5, int i6, int i7, int i8) {
        GLES30.glFramebufferTextureLayer(i4, i5, i6, i7, i8);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenQueries(int i4, IntBuffer intBuffer) {
        GLES30.glGenQueries(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenQueries(int i4, int[] iArr, int i5) {
        GLES30.glGenQueries(i4, iArr, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenSamplers(int i4, IntBuffer intBuffer) {
        GLES30.glGenSamplers(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenSamplers(int i4, int[] iArr, int i5) {
        GLES30.glGenSamplers(i4, iArr, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenTransformFeedbacks(int i4, IntBuffer intBuffer) {
        GLES30.glGenTransformFeedbacks(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenTransformFeedbacks(int i4, int[] iArr, int i5) {
        GLES30.glGenTransformFeedbacks(i4, iArr, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenVertexArrays(int i4, IntBuffer intBuffer) {
        GLES30.glGenVertexArrays(i4, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGenVertexArrays(int i4, int[] iArr, int i5) {
        GLES30.glGenVertexArrays(i4, iArr, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public String glGetActiveUniformBlockName(int i4, int i5) {
        return GLES30.glGetActiveUniformBlockName(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetActiveUniformBlockName(int i4, int i5, Buffer buffer, Buffer buffer2) {
        GLES30.glGetActiveUniformBlockName(i4, i5, buffer, buffer2);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetActiveUniformBlockiv(int i4, int i5, int i6, IntBuffer intBuffer) {
        GLES30.glGetActiveUniformBlockiv(i4, i5, i6, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetActiveUniformsiv(int i4, int i5, IntBuffer intBuffer, int i6, IntBuffer intBuffer2) {
        GLES30.glGetActiveUniformsiv(i4, i5, intBuffer, i6, intBuffer2);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetBufferParameteri64v(int i4, int i5, LongBuffer longBuffer) {
        GLES30.glGetBufferParameteri64v(i4, i5, longBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public Buffer glGetBufferPointerv(int i4, int i5) {
        return GLES30.glGetBufferPointerv(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public int glGetFragDataLocation(int i4, String str) {
        return GLES30.glGetFragDataLocation(i4, str);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetInteger64v(int i4, LongBuffer longBuffer) {
        GLES30.glGetInteger64v(i4, longBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetQueryObjectuiv(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glGetQueryObjectuiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetQueryiv(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glGetQueryiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetSamplerParameterfv(int i4, int i5, FloatBuffer floatBuffer) {
        GLES30.glGetSamplerParameterfv(i4, i5, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetSamplerParameteriv(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glGetSamplerParameteriv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public String glGetStringi(int i4, int i5) {
        return GLES30.glGetStringi(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public int glGetUniformBlockIndex(int i4, String str) {
        return GLES30.glGetUniformBlockIndex(i4, str);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetUniformIndices(int i4, String[] strArr, IntBuffer intBuffer) {
        GLES30.glGetUniformIndices(i4, strArr, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetUniformuiv(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glGetUniformuiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetVertexAttribIiv(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glGetVertexAttribIiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glGetVertexAttribIuiv(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glGetVertexAttribIuiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glInvalidateFramebuffer(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glInvalidateFramebuffer(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glInvalidateSubFramebuffer(int i4, int i5, IntBuffer intBuffer, int i6, int i7, int i8, int i9) {
        GLES30.glInvalidateSubFramebuffer(i4, i5, intBuffer, i6, i7, i8, i9);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public boolean glIsQuery(int i4) {
        return GLES30.glIsQuery(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public boolean glIsSampler(int i4) {
        return GLES30.glIsSampler(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public boolean glIsTransformFeedback(int i4) {
        return GLES30.glIsTransformFeedback(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public boolean glIsVertexArray(int i4) {
        return GLES30.glIsVertexArray(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public Buffer glMapBufferRange(int i4, int i5, int i6, int i7) {
        return GLES30.glMapBufferRange(i4, i5, i6, i7);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glPauseTransformFeedback() {
        GLES30.glPauseTransformFeedback();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glProgramParameteri(int i4, int i5, int i6) {
        GLES30.glProgramParameteri(i4, i5, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glReadBuffer(int i4) {
        GLES30.glReadBuffer(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glRenderbufferStorageMultisample(int i4, int i5, int i6, int i7, int i8) {
        GLES30.glRenderbufferStorageMultisample(i4, i5, i6, i7, i8);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glResumeTransformFeedback() {
        GLES30.glResumeTransformFeedback();
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glSamplerParameterf(int i4, int i5, float f4) {
        GLES30.glSamplerParameterf(i4, i5, f4);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glSamplerParameterfv(int i4, int i5, FloatBuffer floatBuffer) {
        GLES30.glSamplerParameterfv(i4, i5, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glSamplerParameteri(int i4, int i5, int i6) {
        GLES30.glSamplerParameteri(i4, i5, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glSamplerParameteriv(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glSamplerParameteriv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTexImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        if (i12 != 0) {
            throw new GdxRuntimeException(Application.s("ҁ"));
        }
        GLES20.glTexImage2D(i4, i5, i6, i7, i8, i9, i10, i11, null);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTexImage3D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        GLES30.glTexImage3D(i4, i5, i6, i7, i8, i9, i10, i11, i12, i13);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTexImage3D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, Buffer buffer) {
        if (buffer == null) {
            GLES30.glTexImage3D(i4, i5, i6, i7, i8, i9, i10, i11, i12, 0);
        } else {
            GLES30.glTexImage3D(i4, i5, i6, i7, i8, i9, i10, i11, i12, buffer);
        }
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTexSubImage2D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        if (i12 != 0) {
            throw new GdxRuntimeException(Application.s("ҁ"));
        }
        GLES20.glTexSubImage2D(i4, i5, i6, i7, i8, i9, i10, i11, null);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTexSubImage3D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        GLES30.glTexSubImage3D(i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTexSubImage3D(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, Buffer buffer) {
        GLES30.glTexSubImage3D(i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, buffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glTransformFeedbackVaryings(int i4, String[] strArr, int i5) {
        GLES30.glTransformFeedbackVaryings(i4, strArr, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniform1uiv(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glUniform1uiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniform3uiv(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glUniform3uiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniform4uiv(int i4, int i5, IntBuffer intBuffer) {
        GLES30.glUniform4uiv(i4, i5, intBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformBlockBinding(int i4, int i5, int i6) {
        GLES30.glUniformBlockBinding(i4, i5, i6);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformMatrix2x3fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        GLES30.glUniformMatrix2x3fv(i4, i5, z4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformMatrix2x4fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        GLES30.glUniformMatrix2x4fv(i4, i5, z4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformMatrix3x2fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        GLES30.glUniformMatrix3x2fv(i4, i5, z4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformMatrix3x4fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        GLES30.glUniformMatrix3x4fv(i4, i5, z4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformMatrix4x2fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        GLES30.glUniformMatrix4x2fv(i4, i5, z4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glUniformMatrix4x3fv(int i4, int i5, boolean z4, FloatBuffer floatBuffer) {
        GLES30.glUniformMatrix4x3fv(i4, i5, z4, floatBuffer);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public boolean glUnmapBuffer(int i4) {
        return GLES30.glUnmapBuffer(i4);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glVertexAttribDivisor(int i4, int i5) {
        GLES30.glVertexAttribDivisor(i4, i5);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glVertexAttribI4i(int i4, int i5, int i6, int i7, int i8) {
        GLES30.glVertexAttribI4i(i4, i5, i6, i7, i8);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glVertexAttribI4ui(int i4, int i5, int i6, int i7, int i8) {
        GLES30.glVertexAttribI4ui(i4, i5, i6, i7, i8);
    }

    @Override // com.badlogic.gdx.graphics.GL30
    public void glVertexAttribIPointer(int i4, int i5, int i6, int i7, int i8) {
        GLES30.glVertexAttribIPointer(i4, i5, i6, i7, i8);
    }
}
