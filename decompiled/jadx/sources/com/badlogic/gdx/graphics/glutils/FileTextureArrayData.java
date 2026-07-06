package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureArrayData;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class FileTextureArrayData implements TextureArrayData {
    private int depth;
    private Pixmap.Format format;
    private boolean prepared;
    private TextureData[] textureDatas;
    boolean useMipMaps;

    public FileTextureArrayData(Pixmap.Format format, boolean z4, FileHandle[] fileHandleArr) {
        this.format = format;
        this.useMipMaps = z4;
        this.depth = fileHandleArr.length;
        this.textureDatas = new TextureData[fileHandleArr.length];
        for (int i4 = 0; i4 < fileHandleArr.length; i4++) {
            this.textureDatas[i4] = TextureData.Factory.loadFromFile(fileHandleArr[i4], format, z4);
        }
    }

    @Override // com.badlogic.gdx.graphics.TextureArrayData
    public void consumeTextureArrayData() {
        Pixmap pixmap;
        boolean z4;
        int i4 = 0;
        boolean z5 = false;
        while (true) {
            TextureData[] textureDataArr = this.textureDatas;
            if (i4 >= textureDataArr.length) {
                break;
            }
            if (textureDataArr[i4].getType() == TextureData.TextureDataType.Custom) {
                this.textureDatas[i4].consumeCustomData(GL30.GL_TEXTURE_2D_ARRAY);
                z5 = true;
            } else {
                TextureData textureData = this.textureDatas[i4];
                Pixmap consumePixmap = textureData.consumePixmap();
                boolean disposePixmap = textureData.disposePixmap();
                if (textureData.getFormat() != consumePixmap.getFormat()) {
                    Pixmap pixmap2 = new Pixmap(consumePixmap.getWidth(), consumePixmap.getHeight(), textureData.getFormat());
                    pixmap2.setBlending(Pixmap.Blending.None);
                    pixmap2.drawPixmap(consumePixmap, 0, 0, 0, 0, consumePixmap.getWidth(), consumePixmap.getHeight());
                    if (textureData.disposePixmap()) {
                        consumePixmap.dispose();
                    }
                    pixmap = pixmap2;
                    z4 = true;
                } else {
                    pixmap = consumePixmap;
                    z4 = disposePixmap;
                }
                Gdx.gl30.glTexSubImage3D(GL30.GL_TEXTURE_2D_ARRAY, 0, 0, 0, i4, pixmap.getWidth(), pixmap.getHeight(), 1, pixmap.getGLInternalFormat(), pixmap.getGLType(), pixmap.getPixels());
                if (z4) {
                    pixmap.dispose();
                }
            }
            i4++;
        }
        if (!this.useMipMaps || z5) {
            return;
        }
        Gdx.gl20.glGenerateMipmap(GL30.GL_TEXTURE_2D_ARRAY);
    }

    @Override // com.badlogic.gdx.graphics.TextureArrayData
    public int getDepth() {
        return this.depth;
    }

    @Override // com.badlogic.gdx.graphics.TextureArrayData
    public int getGLType() {
        return Pixmap.Format.toGlType(this.format);
    }

    @Override // com.badlogic.gdx.graphics.TextureArrayData
    public int getHeight() {
        return this.textureDatas[0].getHeight();
    }

    @Override // com.badlogic.gdx.graphics.TextureArrayData
    public int getInternalFormat() {
        return Pixmap.Format.toGlFormat(this.format);
    }

    @Override // com.badlogic.gdx.graphics.TextureArrayData
    public int getWidth() {
        return this.textureDatas[0].getWidth();
    }

    @Override // com.badlogic.gdx.graphics.TextureArrayData
    public boolean isManaged() {
        for (TextureData textureData : this.textureDatas) {
            if (!textureData.isManaged()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.badlogic.gdx.graphics.TextureArrayData
    public boolean isPrepared() {
        return this.prepared;
    }

    @Override // com.badlogic.gdx.graphics.TextureArrayData
    public void prepare() {
        int i4 = -1;
        int i5 = -1;
        for (TextureData textureData : this.textureDatas) {
            textureData.prepare();
            if (i4 == -1) {
                i4 = textureData.getWidth();
                i5 = textureData.getHeight();
            } else if (i4 != textureData.getWidth() || i5 != textureData.getHeight()) {
                throw new GdxRuntimeException(Application.s("झ"));
            }
        }
        this.prepared = true;
    }
}
