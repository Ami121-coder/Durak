package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.Texture3DData;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class CustomTexture3DData implements Texture3DData {
    private int depth;
    private int glFormat;
    private int glInternalFormat;
    private int glType;
    private int height;
    private int mipMapLevel;
    private ByteBuffer pixels;
    private int width;

    public CustomTexture3DData(int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.width = i4;
        this.height = i5;
        this.depth = i6;
        this.glFormat = i8;
        this.glInternalFormat = i9;
        this.glType = i10;
        this.mipMapLevel = i7;
    }

    @Override // com.badlogic.gdx.graphics.Texture3DData
    public void consume3DData() {
        Gdx.gl30.glTexImage3D(GL30.GL_TEXTURE_3D, this.mipMapLevel, this.glInternalFormat, this.width, this.height, this.depth, 0, this.glFormat, this.glType, this.pixels);
    }

    @Override // com.badlogic.gdx.graphics.Texture3DData
    public int getDepth() {
        return this.depth;
    }

    public int getGLFormat() {
        return this.glFormat;
    }

    @Override // com.badlogic.gdx.graphics.Texture3DData
    public int getGLType() {
        return this.glType;
    }

    @Override // com.badlogic.gdx.graphics.Texture3DData
    public int getHeight() {
        return this.height;
    }

    @Override // com.badlogic.gdx.graphics.Texture3DData
    public int getInternalFormat() {
        return this.glInternalFormat;
    }

    public int getMipMapLevel() {
        return this.mipMapLevel;
    }

    public ByteBuffer getPixels() {
        int i4;
        if (this.pixels == null) {
            int i5 = this.glFormat;
            int i6 = 1;
            if (i5 == 6403 || i5 == 36244 || i5 == 6409 || i5 == 6406) {
                i4 = 1;
            } else if (i5 == 33319 || i5 == 33320 || i5 == 6410) {
                i4 = 2;
            } else if (i5 == 6407 || i5 == 36248) {
                i4 = 3;
            } else {
                if (i5 != 6408 && i5 != 36249) {
                    throw new GdxRuntimeException(Application.s("ऊ") + this.glFormat);
                }
                i4 = 4;
            }
            int i7 = this.glType;
            if (i7 != 5121 && i7 != 5120) {
                if (i7 == 5123 || i7 == 5122 || i7 == 5131) {
                    i6 = 2;
                } else {
                    if (i7 != 5125 && i7 != 5124 && i7 != 5126) {
                        throw new GdxRuntimeException(Application.s("ऋ") + this.glType);
                    }
                    i6 = 4;
                }
            }
            this.pixels = BufferUtils.newByteBuffer(this.width * this.height * this.depth * i4 * i6);
        }
        return this.pixels;
    }

    @Override // com.badlogic.gdx.graphics.Texture3DData
    public int getWidth() {
        return this.width;
    }

    @Override // com.badlogic.gdx.graphics.Texture3DData
    public boolean isManaged() {
        return this.pixels != null;
    }

    @Override // com.badlogic.gdx.graphics.Texture3DData
    public boolean isPrepared() {
        return true;
    }

    @Override // com.badlogic.gdx.graphics.Texture3DData
    public void prepare() {
    }

    @Override // com.badlogic.gdx.graphics.Texture3DData
    public boolean useMipMaps() {
        return false;
    }
}
