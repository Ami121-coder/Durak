package com.badlogic.gdx.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.MathUtils;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class ScreenUtils {
    public static void clear(float f4, float f5, float f6, float f7) {
        clear(f4, f5, f6, f7, false);
    }

    public static void clear(float f4, float f5, float f6, float f7, boolean z4) {
        clear(f4, f5, f6, f7, z4, false);
    }

    public static void clear(float f4, float f5, float f6, float f7, boolean z4, boolean z5) {
        Gdx.gl.glClearColor(f4, f5, f6, f7);
        int i4 = z4 ? 16640 : GL20.GL_COLOR_BUFFER_BIT;
        if (z5 && Gdx.graphics.getBufferFormat().coverageSampling) {
            i4 |= GL20.GL_COVERAGE_BUFFER_BIT_NV;
        }
        Gdx.gl.glClear(i4);
    }

    public static void clear(Color color) {
        clear(color.f8773r, color.f8772g, color.f8771b, color.a, false);
    }

    public static void clear(Color color, boolean z4) {
        clear(color.f8773r, color.f8772g, color.f8771b, color.a, z4);
    }

    public static byte[] getFrameBufferPixels(int i4, int i5, int i6, int i7, boolean z4) {
        Gdx.gl.glPixelStorei(GL20.GL_PACK_ALIGNMENT, 1);
        int i8 = i6 * i7 * 4;
        ByteBuffer newByteBuffer = BufferUtils.newByteBuffer(i8);
        Gdx.gl.glReadPixels(i4, i5, i6, i7, GL20.GL_RGBA, GL20.GL_UNSIGNED_BYTE, newByteBuffer);
        byte[] bArr = new byte[i8];
        if (z4) {
            int i9 = i6 * 4;
            for (int i10 = 0; i10 < i7; i10++) {
                newByteBuffer.position(((i7 - i10) - 1) * i9);
                newByteBuffer.get(bArr, i10 * i9, i9);
            }
        } else {
            newByteBuffer.clear();
            newByteBuffer.get(bArr);
        }
        return bArr;
    }

    public static byte[] getFrameBufferPixels(boolean z4) {
        return getFrameBufferPixels(0, 0, Gdx.graphics.getBackBufferWidth(), Gdx.graphics.getBackBufferHeight(), z4);
    }

    @Deprecated
    public static Pixmap getFrameBufferPixmap(int i4, int i5, int i6, int i7) {
        return Pixmap.createFromFrameBuffer(i4, i5, i6, i7);
    }

    public static TextureRegion getFrameBufferTexture() {
        return getFrameBufferTexture(0, 0, Gdx.graphics.getBackBufferWidth(), Gdx.graphics.getBackBufferHeight());
    }

    public static TextureRegion getFrameBufferTexture(int i4, int i5, int i6, int i7) {
        int nextPowerOfTwo = MathUtils.nextPowerOfTwo(i6);
        int nextPowerOfTwo2 = MathUtils.nextPowerOfTwo(i7);
        Pixmap createFromFrameBuffer = Pixmap.createFromFrameBuffer(i4, i5, i6, i7);
        Pixmap pixmap = new Pixmap(nextPowerOfTwo, nextPowerOfTwo2, Pixmap.Format.RGBA8888);
        pixmap.setBlending(Pixmap.Blending.None);
        pixmap.drawPixmap(createFromFrameBuffer, 0, 0);
        TextureRegion textureRegion = new TextureRegion(new Texture(pixmap), 0, i7, i6, -i7);
        pixmap.dispose();
        createFromFrameBuffer.dispose();
        return textureRegion;
    }
}
