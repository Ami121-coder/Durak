package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureArrayData;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.nio.Buffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class TextureArray extends GLTexture {
    static final Map<Application, Array<TextureArray>> managedTextureArrays = new HashMap();
    private TextureArrayData data;

    public TextureArray(TextureArrayData textureArrayData) {
        super(GL30.GL_TEXTURE_2D_ARRAY, Gdx.gl.glGenTexture());
        if (Gdx.gl30 == null) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("\u0603"));
        }
        load(textureArrayData);
        if (textureArrayData.isManaged()) {
            addManagedTexture(Gdx.app, this);
        }
    }

    public TextureArray(boolean z4, Pixmap.Format format, FileHandle... fileHandleArr) {
        this(TextureArrayData.Factory.loadFromFiles(format, z4, fileHandleArr));
    }

    public TextureArray(boolean z4, FileHandle... fileHandleArr) {
        this(z4, Pixmap.Format.RGBA8888, fileHandleArr);
    }

    public TextureArray(FileHandle... fileHandleArr) {
        this(false, fileHandleArr);
    }

    public TextureArray(String... strArr) {
        this(getInternalHandles(strArr));
    }

    private static void addManagedTexture(Application application, TextureArray textureArray) {
        Map<Application, Array<TextureArray>> map = managedTextureArrays;
        Array<TextureArray> array = map.get(application);
        if (array == null) {
            array = new Array<>();
        }
        array.add(textureArray);
        map.put(application, array);
    }

    public static void clearAllTextureArrays(Application application) {
        managedTextureArrays.remove(application);
    }

    private static FileHandle[] getInternalHandles(String... strArr) {
        FileHandle[] fileHandleArr = new FileHandle[strArr.length];
        for (int i4 = 0; i4 < strArr.length; i4++) {
            fileHandleArr[i4] = Gdx.files.internal(strArr[i4]);
        }
        return fileHandleArr;
    }

    public static String getManagedStatus() {
        StringBuilder sb = new StringBuilder();
        sb.append(com.google.android.play.core.common.Application.s("\u0604"));
        Iterator<Application> it = managedTextureArrays.keySet().iterator();
        while (it.hasNext()) {
            sb.append(managedTextureArrays.get(it.next()).size);
            sb.append(com.google.android.play.core.common.Application.s("\u0605"));
        }
        sb.append(com.google.android.play.core.common.Application.s("؆"));
        return sb.toString();
    }

    public static int getNumManagedTextureArrays() {
        return managedTextureArrays.get(Gdx.app).size;
    }

    public static void invalidateAllTextureArrays(Application application) {
        Array<TextureArray> array = managedTextureArrays.get(application);
        if (array == null) {
            return;
        }
        for (int i4 = 0; i4 < array.size; i4++) {
            array.get(i4).reload();
        }
    }

    private void load(TextureArrayData textureArrayData) {
        if (this.data != null && textureArrayData.isManaged() != this.data.isManaged()) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("؇"));
        }
        this.data = textureArrayData;
        bind();
        Gdx.gl30.glTexImage3D(GL30.GL_TEXTURE_2D_ARRAY, 0, textureArrayData.getInternalFormat(), textureArrayData.getWidth(), textureArrayData.getHeight(), textureArrayData.getDepth(), 0, textureArrayData.getInternalFormat(), textureArrayData.getGLType(), (Buffer) null);
        if (!textureArrayData.isPrepared()) {
            textureArrayData.prepare();
        }
        textureArrayData.consumeTextureArrayData();
        setFilter(this.minFilter, this.magFilter);
        setWrap(this.uWrap, this.vWrap);
        Gdx.gl.glBindTexture(this.glTarget, 0);
    }

    @Override // com.badlogic.gdx.graphics.GLTexture
    public int getDepth() {
        return this.data.getDepth();
    }

    @Override // com.badlogic.gdx.graphics.GLTexture
    public int getHeight() {
        return this.data.getHeight();
    }

    @Override // com.badlogic.gdx.graphics.GLTexture
    public int getWidth() {
        return this.data.getWidth();
    }

    @Override // com.badlogic.gdx.graphics.GLTexture
    public boolean isManaged() {
        return this.data.isManaged();
    }

    @Override // com.badlogic.gdx.graphics.GLTexture
    protected void reload() {
        if (!isManaged()) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("؈"));
        }
        this.glHandle = Gdx.gl.glGenTexture();
        load(this.data);
    }
}
