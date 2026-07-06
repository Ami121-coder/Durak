package com.badlogic.gdx.graphics;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.glutils.ETC1TextureData;
import com.badlogic.gdx.graphics.glutils.FileTextureData;
import com.badlogic.gdx.graphics.glutils.KTXTextureData;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public interface TextureData {

    /* loaded from: classes.dex */
    public static class Factory {
        public static TextureData loadFromFile(FileHandle fileHandle, Pixmap.Format format, boolean z4) {
            if (fileHandle == null) {
                return null;
            }
            return fileHandle.name().endsWith(Application.s("؉")) ? new FileTextureData(fileHandle, PixmapIO.readCIM(fileHandle), format, z4) : fileHandle.name().endsWith(Application.s("؊")) ? new ETC1TextureData(fileHandle, z4) : (fileHandle.name().endsWith(Application.s("؋")) || fileHandle.name().endsWith(Application.s("،"))) ? new KTXTextureData(fileHandle, z4) : new FileTextureData(fileHandle, new Pixmap(fileHandle), format, z4);
        }

        public static TextureData loadFromFile(FileHandle fileHandle, boolean z4) {
            return loadFromFile(fileHandle, null, z4);
        }
    }

    /* loaded from: classes.dex */
    public enum TextureDataType {
        Pixmap,
        Custom
    }

    void consumeCustomData(int i4);

    Pixmap consumePixmap();

    boolean disposePixmap();

    Pixmap.Format getFormat();

    int getHeight();

    TextureDataType getType();

    int getWidth();

    boolean isManaged();

    boolean isPrepared();

    void prepare();

    boolean useMipMaps();
}
