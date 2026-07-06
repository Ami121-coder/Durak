package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Cubemap;
import com.badlogic.gdx.graphics.CubemapData;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class FacedCubemapData implements CubemapData {
    protected final TextureData[] data;

    public FacedCubemapData() {
        this((TextureData) null, (TextureData) null, (TextureData) null, (TextureData) null, (TextureData) null, (TextureData) null);
    }

    public FacedCubemapData(int i4, int i5, int i6, Pixmap.Format format) {
        this(new PixmapTextureData(new Pixmap(i6, i5, format), null, false, true), new PixmapTextureData(new Pixmap(i6, i5, format), null, false, true), new PixmapTextureData(new Pixmap(i4, i6, format), null, false, true), new PixmapTextureData(new Pixmap(i4, i6, format), null, false, true), new PixmapTextureData(new Pixmap(i4, i5, format), null, false, true), new PixmapTextureData(new Pixmap(i4, i5, format), null, false, true));
    }

    public FacedCubemapData(FileHandle fileHandle, FileHandle fileHandle2, FileHandle fileHandle3, FileHandle fileHandle4, FileHandle fileHandle5, FileHandle fileHandle6) {
        this(TextureData.Factory.loadFromFile(fileHandle, false), TextureData.Factory.loadFromFile(fileHandle2, false), TextureData.Factory.loadFromFile(fileHandle3, false), TextureData.Factory.loadFromFile(fileHandle4, false), TextureData.Factory.loadFromFile(fileHandle5, false), TextureData.Factory.loadFromFile(fileHandle6, false));
    }

    public FacedCubemapData(FileHandle fileHandle, FileHandle fileHandle2, FileHandle fileHandle3, FileHandle fileHandle4, FileHandle fileHandle5, FileHandle fileHandle6, boolean z4) {
        this(TextureData.Factory.loadFromFile(fileHandle, z4), TextureData.Factory.loadFromFile(fileHandle2, z4), TextureData.Factory.loadFromFile(fileHandle3, z4), TextureData.Factory.loadFromFile(fileHandle4, z4), TextureData.Factory.loadFromFile(fileHandle5, z4), TextureData.Factory.loadFromFile(fileHandle6, z4));
    }

    public FacedCubemapData(Pixmap pixmap, Pixmap pixmap2, Pixmap pixmap3, Pixmap pixmap4, Pixmap pixmap5, Pixmap pixmap6) {
        this(pixmap, pixmap2, pixmap3, pixmap4, pixmap5, pixmap6, false);
    }

    public FacedCubemapData(Pixmap pixmap, Pixmap pixmap2, Pixmap pixmap3, Pixmap pixmap4, Pixmap pixmap5, Pixmap pixmap6, boolean z4) {
        this(pixmap == null ? null : new PixmapTextureData(pixmap, null, z4, false), pixmap2 == null ? null : new PixmapTextureData(pixmap2, null, z4, false), pixmap3 == null ? null : new PixmapTextureData(pixmap3, null, z4, false), pixmap4 == null ? null : new PixmapTextureData(pixmap4, null, z4, false), pixmap5 == null ? null : new PixmapTextureData(pixmap5, null, z4, false), pixmap6 == null ? null : new PixmapTextureData(pixmap6, null, z4, false));
    }

    public FacedCubemapData(TextureData textureData, TextureData textureData2, TextureData textureData3, TextureData textureData4, TextureData textureData5, TextureData textureData6) {
        this.data = r0;
        TextureData[] textureDataArr = {textureData, textureData2, textureData3, textureData4, textureData5, textureData6};
    }

    @Override // com.badlogic.gdx.graphics.CubemapData
    public void consumeCubemapData() {
        int i4 = 0;
        while (true) {
            TextureData[] textureDataArr = this.data;
            if (i4 >= textureDataArr.length) {
                return;
            }
            if (textureDataArr[i4].getType() == TextureData.TextureDataType.Custom) {
                this.data[i4].consumeCustomData(GL20.GL_TEXTURE_CUBE_MAP_POSITIVE_X + i4);
            } else {
                Pixmap consumePixmap = this.data[i4].consumePixmap();
                boolean disposePixmap = this.data[i4].disposePixmap();
                if (this.data[i4].getFormat() != consumePixmap.getFormat()) {
                    Pixmap pixmap = new Pixmap(consumePixmap.getWidth(), consumePixmap.getHeight(), this.data[i4].getFormat());
                    pixmap.setBlending(Pixmap.Blending.None);
                    pixmap.drawPixmap(consumePixmap, 0, 0, 0, 0, consumePixmap.getWidth(), consumePixmap.getHeight());
                    if (this.data[i4].disposePixmap()) {
                        consumePixmap.dispose();
                    }
                    consumePixmap = pixmap;
                    disposePixmap = true;
                }
                Gdx.gl.glPixelStorei(GL20.GL_UNPACK_ALIGNMENT, 1);
                Gdx.gl.glTexImage2D(i4 + GL20.GL_TEXTURE_CUBE_MAP_POSITIVE_X, 0, consumePixmap.getGLInternalFormat(), consumePixmap.getWidth(), consumePixmap.getHeight(), 0, consumePixmap.getGLFormat(), consumePixmap.getGLType(), consumePixmap.getPixels());
                if (disposePixmap) {
                    consumePixmap.dispose();
                }
            }
            i4++;
        }
    }

    @Override // com.badlogic.gdx.graphics.CubemapData
    public int getHeight() {
        int i4;
        int height;
        int height2;
        int height3;
        TextureData textureData = this.data[Cubemap.CubemapSide.PositiveZ.index];
        if (textureData == null || (i4 = textureData.getHeight()) <= 0) {
            i4 = 0;
        }
        TextureData textureData2 = this.data[Cubemap.CubemapSide.NegativeZ.index];
        if (textureData2 != null && (height3 = textureData2.getHeight()) > i4) {
            i4 = height3;
        }
        TextureData textureData3 = this.data[Cubemap.CubemapSide.PositiveX.index];
        if (textureData3 != null && (height2 = textureData3.getHeight()) > i4) {
            i4 = height2;
        }
        TextureData textureData4 = this.data[Cubemap.CubemapSide.NegativeX.index];
        return (textureData4 == null || (height = textureData4.getHeight()) <= i4) ? i4 : height;
    }

    public TextureData getTextureData(Cubemap.CubemapSide cubemapSide) {
        return this.data[cubemapSide.index];
    }

    @Override // com.badlogic.gdx.graphics.CubemapData
    public int getWidth() {
        int i4;
        int width;
        int width2;
        int width3;
        TextureData textureData = this.data[Cubemap.CubemapSide.PositiveZ.index];
        if (textureData == null || (i4 = textureData.getWidth()) <= 0) {
            i4 = 0;
        }
        TextureData textureData2 = this.data[Cubemap.CubemapSide.NegativeZ.index];
        if (textureData2 != null && (width3 = textureData2.getWidth()) > i4) {
            i4 = width3;
        }
        TextureData textureData3 = this.data[Cubemap.CubemapSide.PositiveY.index];
        if (textureData3 != null && (width2 = textureData3.getWidth()) > i4) {
            i4 = width2;
        }
        TextureData textureData4 = this.data[Cubemap.CubemapSide.NegativeY.index];
        return (textureData4 == null || (width = textureData4.getWidth()) <= i4) ? i4 : width;
    }

    public boolean isComplete() {
        int i4 = 0;
        while (true) {
            TextureData[] textureDataArr = this.data;
            if (i4 >= textureDataArr.length) {
                return true;
            }
            if (textureDataArr[i4] == null) {
                return false;
            }
            i4++;
        }
    }

    @Override // com.badlogic.gdx.graphics.CubemapData
    public boolean isManaged() {
        for (TextureData textureData : this.data) {
            if (!textureData.isManaged()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.badlogic.gdx.graphics.CubemapData
    public boolean isPrepared() {
        return false;
    }

    public void load(Cubemap.CubemapSide cubemapSide, FileHandle fileHandle) {
        this.data[cubemapSide.index] = TextureData.Factory.loadFromFile(fileHandle, false);
    }

    public void load(Cubemap.CubemapSide cubemapSide, Pixmap pixmap) {
        this.data[cubemapSide.index] = pixmap != null ? new PixmapTextureData(pixmap, null, false, false) : null;
    }

    @Override // com.badlogic.gdx.graphics.CubemapData
    public void prepare() {
        if (!isComplete()) {
            throw new GdxRuntimeException(Application.s("ज"));
        }
        int i4 = 0;
        while (true) {
            TextureData[] textureDataArr = this.data;
            if (i4 >= textureDataArr.length) {
                return;
            }
            if (!textureDataArr[i4].isPrepared()) {
                this.data[i4].prepare();
            }
            i4++;
        }
    }
}
