package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.utils.GdxRuntimeException;

/* loaded from: classes.dex */
public class MipMapGenerator {
    private static boolean useHWMipMap = true;

    private MipMapGenerator() {
    }

    public static void generateMipMap(int i4, Pixmap pixmap, int i5, int i6) {
        if (!useHWMipMap) {
            generateMipMapCPU(i4, pixmap, i5, i6);
        } else if (Gdx.app.getType() == Application.ApplicationType.Android || Gdx.app.getType() == Application.ApplicationType.WebGL || Gdx.app.getType() == Application.ApplicationType.iOS) {
            generateMipMapGLES20(i4, pixmap);
        } else {
            generateMipMapDesktop(i4, pixmap, i5, i6);
        }
    }

    public static void generateMipMap(Pixmap pixmap, int i4, int i5) {
        generateMipMap(GL20.GL_TEXTURE_2D, pixmap, i4, i5);
    }

    private static void generateMipMapCPU(int i4, Pixmap pixmap, int i5, int i6) {
        Gdx.gl.glTexImage2D(i4, 0, pixmap.getGLInternalFormat(), pixmap.getWidth(), pixmap.getHeight(), 0, pixmap.getGLFormat(), pixmap.getGLType(), pixmap.getPixels());
        if (Gdx.gl20 == null && i5 != i6) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("\u098e"));
        }
        int width = pixmap.getWidth() / 2;
        int height = pixmap.getHeight() / 2;
        int i7 = 1;
        Pixmap pixmap2 = pixmap;
        while (width > 0 && height > 0) {
            Pixmap pixmap3 = new Pixmap(width, height, pixmap2.getFormat());
            pixmap3.setBlending(Pixmap.Blending.None);
            pixmap3.drawPixmap(pixmap2, 0, 0, pixmap2.getWidth(), pixmap2.getHeight(), 0, 0, width, height);
            if (i7 > 1) {
                pixmap2.dispose();
            }
            pixmap2 = pixmap3;
            Gdx.gl.glTexImage2D(i4, i7, pixmap3.getGLInternalFormat(), pixmap3.getWidth(), pixmap3.getHeight(), 0, pixmap3.getGLFormat(), pixmap3.getGLType(), pixmap3.getPixels());
            width = pixmap2.getWidth() / 2;
            height = pixmap2.getHeight() / 2;
            i7++;
        }
    }

    private static void generateMipMapDesktop(int i4, Pixmap pixmap, int i5, int i6) {
        if (!Gdx.graphics.supportsExtension(com.google.android.play.core.common.Application.s("এ")) && !Gdx.graphics.supportsExtension(com.google.android.play.core.common.Application.s("ঐ")) && !Gdx.gl20.getClass().getName().equals(com.google.android.play.core.common.Application.s("\u0991")) && Gdx.gl30 == null) {
            generateMipMapCPU(i4, pixmap, i5, i6);
        } else {
            Gdx.gl.glTexImage2D(i4, 0, pixmap.getGLInternalFormat(), pixmap.getWidth(), pixmap.getHeight(), 0, pixmap.getGLFormat(), pixmap.getGLType(), pixmap.getPixels());
            Gdx.gl20.glGenerateMipmap(i4);
        }
    }

    private static void generateMipMapGLES20(int i4, Pixmap pixmap) {
        Gdx.gl.glTexImage2D(i4, 0, pixmap.getGLInternalFormat(), pixmap.getWidth(), pixmap.getHeight(), 0, pixmap.getGLFormat(), pixmap.getGLType(), pixmap.getPixels());
        Gdx.gl20.glGenerateMipmap(i4);
    }

    public static void setUseHardwareMipMap(boolean z4) {
        useHWMipMap = z4;
    }
}
