package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.graphics.glutils.GLVersion;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.nio.FloatBuffer;

/* loaded from: classes.dex */
public class FloatTextureData implements TextureData {
    FloatBuffer buffer;
    int format;
    int height;
    int internalFormat;
    boolean isGpuOnly;
    boolean isPrepared = false;
    int type;
    int width;

    public FloatTextureData(int i4, int i5, int i6, int i7, int i8, boolean z4) {
        this.width = i4;
        this.height = i5;
        this.internalFormat = i6;
        this.format = i7;
        this.type = i8;
        this.isGpuOnly = z4;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void consumeCustomData(int i4) {
        if (Gdx.app.getType() == Application.ApplicationType.Android || Gdx.app.getType() == Application.ApplicationType.iOS || (Gdx.app.getType() == Application.ApplicationType.WebGL && !Gdx.graphics.isGL30Available())) {
            if (!Gdx.graphics.supportsExtension(com.google.android.play.core.common.Application.s("ऻ"))) {
                throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("़"));
            }
            Gdx.gl.glTexImage2D(i4, 0, GL20.GL_RGBA, this.width, this.height, 0, GL20.GL_RGBA, GL20.GL_FLOAT, this.buffer);
        } else {
            if (!Gdx.graphics.isGL30Available() && !Gdx.graphics.supportsExtension(com.google.android.play.core.common.Application.s("ह"))) {
                throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ऺ"));
            }
            Gdx.gl.glTexImage2D(i4, 0, this.internalFormat, this.width, this.height, 0, this.format, GL20.GL_FLOAT, this.buffer);
        }
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap consumePixmap() {
        throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ऽ"));
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean disposePixmap() {
        throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ऽ"));
    }

    public FloatBuffer getBuffer() {
        return this.buffer;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap.Format getFormat() {
        return Pixmap.Format.RGBA8888;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getHeight() {
        return this.height;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.Custom;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getWidth() {
        return this.width;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean isManaged() {
        return true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean isPrepared() {
        return this.isPrepared;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void prepare() {
        if (this.isPrepared) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ा"));
        }
        if (!this.isGpuOnly) {
            if (Gdx.graphics.getGLVersion().getType().equals(GLVersion.Type.OpenGL)) {
                int i4 = this.internalFormat;
                if (i4 != 34842) {
                }
                r2 = (i4 == 34843 || i4 == 34837) ? 3 : 4;
                if (i4 == 33327 || i4 == 33328) {
                    r2 = 2;
                }
                if (i4 == 33325 || i4 == 33326) {
                    r2 = 1;
                }
            }
            this.buffer = BufferUtils.newFloatBuffer(this.width * this.height * r2);
        }
        this.isPrepared = true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean useMipMaps() {
        return false;
    }
}
