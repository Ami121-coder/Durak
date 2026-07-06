package com.badlogic.gdx.maps.tiled.tiles;

import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.IntArray;
import com.badlogic.gdx.utils.TimeUtils;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class AnimatedTiledMapTile implements TiledMapTile {
    private static final long initialTimeOffset = TimeUtils.millis();
    private static long lastTiledMapRenderTime;
    private int[] animationIntervals;
    private TiledMapTile.BlendMode blendMode;
    private StaticTiledMapTile[] frameTiles;
    private int id;
    private int loopDuration;
    private MapObjects objects;
    private MapProperties properties;

    public AnimatedTiledMapTile(float f4, Array<StaticTiledMapTile> array) {
        this.blendMode = TiledMapTile.BlendMode.ALPHA;
        int i4 = array.size;
        this.frameTiles = new StaticTiledMapTile[i4];
        int i5 = (int) (f4 * 1000.0f);
        this.loopDuration = i4 * i5;
        this.animationIntervals = new int[i4];
        for (int i6 = 0; i6 < array.size; i6++) {
            this.frameTiles[i6] = array.get(i6);
            this.animationIntervals[i6] = i5;
        }
    }

    public AnimatedTiledMapTile(IntArray intArray, Array<StaticTiledMapTile> array) {
        this.blendMode = TiledMapTile.BlendMode.ALPHA;
        this.frameTiles = new StaticTiledMapTile[array.size];
        this.animationIntervals = intArray.toArray();
        this.loopDuration = 0;
        for (int i4 = 0; i4 < intArray.size; i4++) {
            this.frameTiles[i4] = array.get(i4);
            this.loopDuration += intArray.get(i4);
        }
    }

    public static void updateAnimationBaseTime() {
        lastTiledMapRenderTime = TimeUtils.millis() - initialTimeOffset;
    }

    public int[] getAnimationIntervals() {
        return this.animationIntervals;
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapTile
    public TiledMapTile.BlendMode getBlendMode() {
        return this.blendMode;
    }

    public TiledMapTile getCurrentFrame() {
        return this.frameTiles[getCurrentFrameIndex()];
    }

    public int getCurrentFrameIndex() {
        int i4 = (int) (lastTiledMapRenderTime % this.loopDuration);
        int i5 = 0;
        while (true) {
            int[] iArr = this.animationIntervals;
            if (i5 >= iArr.length) {
                throw new GdxRuntimeException(Application.s("૬"));
            }
            int i6 = iArr[i5];
            if (i4 <= i6) {
                return i5;
            }
            i4 -= i6;
            i5++;
        }
    }

    public StaticTiledMapTile[] getFrameTiles() {
        return this.frameTiles;
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapTile
    public int getId() {
        return this.id;
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapTile
    public MapObjects getObjects() {
        if (this.objects == null) {
            this.objects = new MapObjects();
        }
        return this.objects;
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapTile
    public float getOffsetX() {
        return getCurrentFrame().getOffsetX();
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapTile
    public float getOffsetY() {
        return getCurrentFrame().getOffsetY();
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapTile
    public MapProperties getProperties() {
        if (this.properties == null) {
            this.properties = new MapProperties();
        }
        return this.properties;
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapTile
    public TextureRegion getTextureRegion() {
        return getCurrentFrame().getTextureRegion();
    }

    public void setAnimationIntervals(int[] iArr) {
        if (iArr.length == this.animationIntervals.length) {
            this.animationIntervals = iArr;
            this.loopDuration = 0;
            for (int i4 : iArr) {
                this.loopDuration += i4;
            }
            return;
        }
        throw new GdxRuntimeException(Application.s("૭") + iArr.length + Application.s("૮") + this.animationIntervals.length + Application.s("૯"));
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapTile
    public void setBlendMode(TiledMapTile.BlendMode blendMode) {
        this.blendMode = blendMode;
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapTile
    public void setId(int i4) {
        this.id = i4;
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapTile
    public void setOffsetX(float f4) {
        throw new GdxRuntimeException(Application.s("૰"));
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapTile
    public void setOffsetY(float f4) {
        throw new GdxRuntimeException(Application.s("૰"));
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapTile
    public void setTextureRegion(TextureRegion textureRegion) {
        throw new GdxRuntimeException(Application.s("૱"));
    }
}
