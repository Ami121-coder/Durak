package com.badlogic.gdx.graphics.g3d.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;

/* loaded from: classes.dex */
public class RenderContext {
    private int blendDFactor;
    private int blendSFactor;
    private boolean blending;
    private int cullFace;
    private int depthFunc;
    private boolean depthMask;
    private float depthRangeFar;
    private float depthRangeNear;
    public final TextureBinder textureBinder;

    public RenderContext(TextureBinder textureBinder) {
        this.textureBinder = textureBinder;
    }

    public void begin() {
        Gdx.gl.glDisable(GL20.GL_DEPTH_TEST);
        this.depthFunc = 0;
        Gdx.gl.glDepthMask(true);
        this.depthMask = true;
        Gdx.gl.glDisable(GL20.GL_BLEND);
        this.blending = false;
        Gdx.gl.glDisable(GL20.GL_CULL_FACE);
        this.blendDFactor = 0;
        this.blendSFactor = 0;
        this.cullFace = 0;
        this.textureBinder.begin();
    }

    public void end() {
        if (this.depthFunc != 0) {
            Gdx.gl.glDisable(GL20.GL_DEPTH_TEST);
        }
        if (!this.depthMask) {
            Gdx.gl.glDepthMask(true);
        }
        if (this.blending) {
            Gdx.gl.glDisable(GL20.GL_BLEND);
        }
        if (this.cullFace > 0) {
            Gdx.gl.glDisable(GL20.GL_CULL_FACE);
        }
        this.textureBinder.end();
    }

    public void setBlending(boolean z4, int i4, int i5) {
        if (z4 != this.blending) {
            this.blending = z4;
            if (z4) {
                Gdx.gl.glEnable(GL20.GL_BLEND);
            } else {
                Gdx.gl.glDisable(GL20.GL_BLEND);
            }
        }
        if (z4) {
            if (this.blendSFactor == i4 && this.blendDFactor == i5) {
                return;
            }
            Gdx.gl.glBlendFunc(i4, i5);
            this.blendSFactor = i4;
            this.blendDFactor = i5;
        }
    }

    public void setCullFace(int i4) {
        if (i4 != this.cullFace) {
            this.cullFace = i4;
            if (i4 != 1028 && i4 != 1029 && i4 != 1032) {
                Gdx.gl.glDisable(GL20.GL_CULL_FACE);
            } else {
                Gdx.gl.glEnable(GL20.GL_CULL_FACE);
                Gdx.gl.glCullFace(i4);
            }
        }
    }

    public void setDepthMask(boolean z4) {
        if (this.depthMask != z4) {
            GL20 gl20 = Gdx.gl;
            this.depthMask = z4;
            gl20.glDepthMask(z4);
        }
    }

    public void setDepthTest(int i4) {
        setDepthTest(i4, 0.0f, 1.0f);
    }

    public void setDepthTest(int i4, float f4, float f5) {
        int i5 = this.depthFunc;
        boolean z4 = i5 != 0;
        boolean z5 = i4 != 0;
        if (i5 != i4) {
            this.depthFunc = i4;
            if (z5) {
                Gdx.gl.glEnable(GL20.GL_DEPTH_TEST);
                Gdx.gl.glDepthFunc(i4);
            } else {
                Gdx.gl.glDisable(GL20.GL_DEPTH_TEST);
            }
        }
        if (z5) {
            if (!z4 || this.depthFunc != i4) {
                GL20 gl20 = Gdx.gl;
                this.depthFunc = i4;
                gl20.glDepthFunc(i4);
            }
            if (z4 && this.depthRangeNear == f4 && this.depthRangeFar == f5) {
                return;
            }
            GL20 gl202 = Gdx.gl;
            this.depthRangeNear = f4;
            this.depthRangeFar = f5;
            gl202.glDepthRangef(f4, f5);
        }
    }
}
