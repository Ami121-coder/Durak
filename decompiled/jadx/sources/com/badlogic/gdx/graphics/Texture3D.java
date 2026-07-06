package com.badlogic.gdx.graphics;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.glutils.CustomTexture3DData;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class Texture3D extends GLTexture {
    static final Map<Application, Array<Texture3D>> managedTexture3Ds = new HashMap();
    private Texture3DData data;
    protected Texture.TextureWrap rWrap;

    public Texture3D(int i4, int i5, int i6, int i7, int i8, int i9) {
        this(new CustomTexture3DData(i4, i5, i6, 0, i7, i8, i9));
    }

    public Texture3D(Texture3DData texture3DData) {
        super(GL30.GL_TEXTURE_3D, Gdx.gl.glGenTexture());
        this.rWrap = Texture.TextureWrap.ClampToEdge;
        if (Gdx.gl30 == null) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("\u05f7"));
        }
        load(texture3DData);
        if (texture3DData.isManaged()) {
            addManagedTexture(Gdx.app, this);
        }
    }

    private static void addManagedTexture(Application application, Texture3D texture3D) {
        Map<Application, Array<Texture3D>> map = managedTexture3Ds;
        Array<Texture3D> array = map.get(application);
        if (array == null) {
            array = new Array<>();
        }
        array.add(texture3D);
        map.put(application, array);
    }

    public static void clearAllTextureArrays(Application application) {
        managedTexture3Ds.remove(application);
    }

    public static String getManagedStatus() {
        StringBuilder sb = new StringBuilder();
        sb.append(com.google.android.play.core.common.Application.s("\u05f8"));
        Iterator<Application> it = managedTexture3Ds.keySet().iterator();
        while (it.hasNext()) {
            sb.append(managedTexture3Ds.get(it.next()).size);
            sb.append(com.google.android.play.core.common.Application.s("\u05f9"));
        }
        sb.append(com.google.android.play.core.common.Application.s("\u05fa"));
        return sb.toString();
    }

    public static int getNumManagedTextures3D() {
        return managedTexture3Ds.get(Gdx.app).size;
    }

    public static void invalidateAllTextureArrays(Application application) {
        Array<Texture3D> array = managedTexture3Ds.get(application);
        if (array == null) {
            return;
        }
        for (int i4 = 0; i4 < array.size; i4++) {
            array.get(i4).reload();
        }
    }

    private void load(Texture3DData texture3DData) {
        if (this.data != null && texture3DData.isManaged() != this.data.isManaged()) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("\u05fb"));
        }
        this.data = texture3DData;
        bind();
        if (!texture3DData.isPrepared()) {
            texture3DData.prepare();
        }
        texture3DData.consume3DData();
        setFilter(this.minFilter, this.magFilter);
        setWrap(this.uWrap, this.vWrap, this.rWrap);
        Gdx.gl.glBindTexture(this.glTarget, 0);
    }

    public Texture3DData getData() {
        return this.data;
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
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("\u05fc"));
        }
        this.glHandle = Gdx.gl.glGenTexture();
        load(this.data);
    }

    public void setWrap(Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2, Texture.TextureWrap textureWrap3) {
        this.rWrap = textureWrap3;
        super.setWrap(textureWrap, textureWrap2);
        Gdx.gl.glTexParameteri(this.glTarget, GL30.GL_TEXTURE_WRAP_R, textureWrap3.getGLEnum());
    }

    public void unsafeSetWrap(Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2, Texture.TextureWrap textureWrap3) {
        unsafeSetWrap(textureWrap, textureWrap2, textureWrap3, false);
    }

    public void unsafeSetWrap(Texture.TextureWrap textureWrap, Texture.TextureWrap textureWrap2, Texture.TextureWrap textureWrap3, boolean z4) {
        unsafeSetWrap(textureWrap, textureWrap2, z4);
        if (textureWrap3 != null) {
            if (z4 || this.rWrap != textureWrap3) {
                Gdx.gl.glTexParameteri(this.glTarget, GL30.GL_TEXTURE_WRAP_R, textureWrap.getGLEnum());
                this.rWrap = textureWrap3;
            }
        }
    }

    public void upload() {
        bind();
        this.data.consume3DData();
    }
}
