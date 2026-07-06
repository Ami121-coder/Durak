package com.badlogic.gdx.graphics.profiling;

import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL32;
import com.badlogic.gdx.math.FloatCounter;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public abstract class GLInterceptor implements GL20 {
    protected int calls;
    protected int drawCalls;
    protected GLProfiler glProfiler;
    protected int shaderSwitches;
    protected int textureBindings;
    protected final FloatCounter vertexCount = new FloatCounter(0);

    /* JADX INFO: Access modifiers changed from: protected */
    public GLInterceptor(GLProfiler gLProfiler) {
        this.glProfiler = gLProfiler;
    }

    public static String resolveErrorNumber(int i4) {
        switch (i4) {
            case GL20.GL_INVALID_ENUM /* 1280 */:
                return Application.s("া");
            case GL20.GL_INVALID_VALUE /* 1281 */:
                return Application.s("ঽ");
            case GL20.GL_INVALID_OPERATION /* 1282 */:
                return Application.s("়");
            case GL32.GL_STACK_OVERFLOW /* 1283 */:
            case GL32.GL_STACK_UNDERFLOW /* 1284 */:
            default:
                return Application.s("হ") + i4;
            case GL20.GL_OUT_OF_MEMORY /* 1285 */:
                return Application.s("\u09bb");
            case GL20.GL_INVALID_FRAMEBUFFER_OPERATION /* 1286 */:
                return Application.s("\u09ba");
        }
    }

    public int getCalls() {
        return this.calls;
    }

    public int getDrawCalls() {
        return this.drawCalls;
    }

    public int getShaderSwitches() {
        return this.shaderSwitches;
    }

    public int getTextureBindings() {
        return this.textureBindings;
    }

    public FloatCounter getVertexCount() {
        return this.vertexCount;
    }

    public void reset() {
        this.calls = 0;
        this.textureBindings = 0;
        this.drawCalls = 0;
        this.shaderSwitches = 0;
        this.vertexCount.reset();
    }
}
