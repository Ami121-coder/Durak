package com.badlogic.gdx.maps.tiled;

import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.MapLayer;

/* loaded from: classes.dex */
public class TiledMapImageLayer extends MapLayer {
    private TextureRegion region;
    private boolean repeatX;
    private boolean repeatY;
    private boolean supportsTransparency;

    /* renamed from: x, reason: collision with root package name */
    private float f8809x;

    /* renamed from: y, reason: collision with root package name */
    private float f8810y;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.badlogic.gdx.maps.tiled.TiledMapImageLayer$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$graphics$Pixmap$Format;

        static {
            int[] iArr = new int[Pixmap.Format.values().length];
            $SwitchMap$com$badlogic$gdx$graphics$Pixmap$Format = iArr;
            try {
                iArr[Pixmap.Format.Alpha.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Pixmap$Format[Pixmap.Format.LuminanceAlpha.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Pixmap$Format[Pixmap.Format.RGBA4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$Pixmap$Format[Pixmap.Format.RGBA8888.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public TiledMapImageLayer(TextureRegion textureRegion, float f4, float f5, boolean z4, boolean z5) {
        this.region = textureRegion;
        this.f8809x = f4;
        this.f8810y = f5;
        this.repeatX = z4;
        this.repeatY = z5;
        this.supportsTransparency = checkTransparencySupport(textureRegion);
    }

    private boolean checkTransparencySupport(TextureRegion textureRegion) {
        Pixmap.Format format = textureRegion.getTexture().getTextureData().getFormat();
        return format != null && formatHasAlpha(format);
    }

    private boolean formatHasAlpha(Pixmap.Format format) {
        int i4 = AnonymousClass1.$SwitchMap$com$badlogic$gdx$graphics$Pixmap$Format[format.ordinal()];
        return i4 == 1 || i4 == 2 || i4 == 3 || i4 == 4;
    }

    public TextureRegion getTextureRegion() {
        return this.region;
    }

    public float getX() {
        return this.f8809x;
    }

    public float getY() {
        return this.f8810y;
    }

    public boolean isRepeatX() {
        return this.repeatX;
    }

    public boolean isRepeatY() {
        return this.repeatY;
    }

    public void setRepeatX(boolean z4) {
        this.repeatX = z4;
    }

    public void setRepeatY(boolean z4) {
        this.repeatY = z4;
    }

    public void setTextureRegion(TextureRegion textureRegion) {
        this.region = textureRegion;
    }

    public void setX(float f4) {
        this.f8809x = f4;
    }

    public void setY(float f4) {
        this.f8810y = f4;
    }

    public boolean supportsTransparency() {
        return this.supportsTransparency;
    }
}
