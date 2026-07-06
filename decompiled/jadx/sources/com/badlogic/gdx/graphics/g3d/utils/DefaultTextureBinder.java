package com.badlogic.gdx.graphics.g3d.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GLTexture;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import java.nio.IntBuffer;

/* loaded from: classes.dex */
public final class DefaultTextureBinder implements TextureBinder {
    public static final int LRU = 1;
    public static final int MAX_GLES_UNITS = 32;
    public static final int ROUNDROBIN = 0;
    private int bindCount;
    private final int count;
    private int currentTexture;
    private final int method;
    private final int offset;
    private int reuseCount;
    private boolean reused;
    private final TextureDescriptor tempDesc;
    private final GLTexture[] textures;
    private int[] unitsLRU;

    public DefaultTextureBinder(int i4) {
        this(i4, 0);
    }

    public DefaultTextureBinder(int i4, int i5) {
        this(i4, i5, -1);
    }

    public DefaultTextureBinder(int i4, int i5, int i6) {
        this.reuseCount = 0;
        this.bindCount = 0;
        this.tempDesc = new TextureDescriptor();
        this.currentTexture = 0;
        int min = Math.min(getMaxTextureUnits(), 32);
        i6 = i6 < 0 ? min - i5 : i6;
        if (i5 < 0 || i6 < 0 || i5 + i6 > min) {
            throw new GdxRuntimeException(Application.s("࣡"));
        }
        this.method = i4;
        this.offset = i5;
        this.count = i6;
        this.textures = new GLTexture[i6];
        this.unitsLRU = i4 == 1 ? new int[i6] : null;
    }

    private final int bindTexture(TextureDescriptor textureDescriptor, boolean z4) {
        int i4;
        int bindTextureRoundRobin;
        GLTexture gLTexture = textureDescriptor.texture;
        this.reused = false;
        int i5 = this.method;
        if (i5 == 0) {
            i4 = this.offset;
            bindTextureRoundRobin = bindTextureRoundRobin(gLTexture);
        } else {
            if (i5 != 1) {
                return -1;
            }
            i4 = this.offset;
            bindTextureRoundRobin = bindTextureLRU(gLTexture);
        }
        int i6 = i4 + bindTextureRoundRobin;
        if (this.reused) {
            this.reuseCount++;
            if (z4) {
                gLTexture.bind(i6);
            } else {
                Gdx.gl.glActiveTexture(GL20.GL_TEXTURE0 + i6);
            }
        } else {
            this.bindCount++;
        }
        gLTexture.unsafeSetWrap(textureDescriptor.uWrap, textureDescriptor.vWrap);
        gLTexture.unsafeSetFilter(textureDescriptor.minFilter, textureDescriptor.magFilter);
        return i6;
    }

    private final int bindTextureLRU(GLTexture gLTexture) {
        int i4;
        int i5 = 0;
        while (true) {
            i4 = this.count;
            if (i5 >= i4) {
                break;
            }
            GLTexture gLTexture2 = this.textures[this.unitsLRU[i5]];
            if (gLTexture2 == gLTexture) {
                this.reused = true;
                break;
            }
            if (gLTexture2 == null) {
                break;
            }
            i5++;
        }
        if (i5 >= i4) {
            i5 = i4 - 1;
        }
        int i6 = this.unitsLRU[i5];
        while (i5 > 0) {
            int[] iArr = this.unitsLRU;
            iArr[i5] = iArr[i5 - 1];
            i5--;
        }
        this.unitsLRU[0] = i6;
        if (!this.reused) {
            this.textures[i6] = gLTexture;
            gLTexture.bind(this.offset + i6);
        }
        return i6;
    }

    private final int bindTextureRoundRobin(GLTexture gLTexture) {
        int i4 = 0;
        while (true) {
            int i5 = this.count;
            if (i4 >= i5) {
                int i6 = (this.currentTexture + 1) % i5;
                this.currentTexture = i6;
                this.textures[i6] = gLTexture;
                gLTexture.bind(this.offset + i6);
                return this.currentTexture;
            }
            int i7 = (this.currentTexture + i4) % i5;
            if (this.textures[i7] == gLTexture) {
                this.reused = true;
                return i7;
            }
            i4++;
        }
    }

    private static int getMaxTextureUnits() {
        IntBuffer newIntBuffer = BufferUtils.newIntBuffer(16);
        Gdx.gl.glGetIntegerv(GL20.GL_MAX_TEXTURE_IMAGE_UNITS, newIntBuffer);
        return newIntBuffer.get(0);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.TextureBinder
    public void begin() {
        for (int i4 = 0; i4 < this.count; i4++) {
            this.textures[i4] = null;
            int[] iArr = this.unitsLRU;
            if (iArr != null) {
                iArr[i4] = i4;
            }
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.TextureBinder
    public final int bind(GLTexture gLTexture) {
        this.tempDesc.set(gLTexture, null, null, null, null);
        return bindTexture(this.tempDesc, false);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.TextureBinder
    public final int bind(TextureDescriptor textureDescriptor) {
        return bindTexture(textureDescriptor, false);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.TextureBinder
    public void end() {
        Gdx.gl.glActiveTexture(GL20.GL_TEXTURE0);
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.TextureBinder
    public final int getBindCount() {
        return this.bindCount;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.TextureBinder
    public final int getReuseCount() {
        return this.reuseCount;
    }

    @Override // com.badlogic.gdx.graphics.g3d.utils.TextureBinder
    public final void resetCounts() {
        this.reuseCount = 0;
        this.bindCount = 0;
    }
}
