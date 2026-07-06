package com.badlogic.gdx.maps.tiled.renderers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteCache;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapLayers;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapImageLayer;
import com.badlogic.gdx.maps.tiled.TiledMapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Disposable;
import java.util.Iterator;

/* loaded from: classes.dex */
public class OrthoCachedTiledMapRenderer implements TiledMapRenderer, Disposable {
    protected static final int NUM_VERTICES = 20;
    private static final float tolerance = 1.0E-5f;
    protected boolean blending;
    protected final Rectangle cacheBounds;
    protected boolean cached;
    protected boolean canCacheMoreE;
    protected boolean canCacheMoreN;
    protected boolean canCacheMoreS;
    protected boolean canCacheMoreW;
    protected int count;
    protected Rectangle imageBounds;
    protected final TiledMap map;
    protected float maxTileHeight;
    protected float maxTileWidth;
    protected float overCache;
    protected final SpriteCache spriteCache;
    protected float unitScale;
    protected final float[] vertices;
    protected final Rectangle viewBounds;

    public OrthoCachedTiledMapRenderer(TiledMap tiledMap) {
        this(tiledMap, 1.0f, 2000);
    }

    public OrthoCachedTiledMapRenderer(TiledMap tiledMap, float f4) {
        this(tiledMap, f4, 2000);
    }

    public OrthoCachedTiledMapRenderer(TiledMap tiledMap, float f4, int i4) {
        this.vertices = new float[20];
        this.viewBounds = new Rectangle();
        this.cacheBounds = new Rectangle();
        this.overCache = 0.5f;
        this.imageBounds = new Rectangle();
        this.map = tiledMap;
        this.unitScale = f4;
        this.spriteCache = new SpriteCache(i4, true);
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        this.spriteCache.dispose();
    }

    public SpriteCache getSpriteCache() {
        return this.spriteCache;
    }

    public void invalidateCache() {
        this.cached = false;
    }

    public boolean isCached() {
        return this.cached;
    }

    @Override // com.badlogic.gdx.maps.MapRenderer
    public void render() {
        if (!this.cached) {
            this.cached = true;
            this.count = 0;
            this.spriteCache.clear();
            Rectangle rectangle = this.viewBounds;
            float f4 = rectangle.width;
            float f5 = this.overCache;
            float f6 = f4 * f5;
            float f7 = rectangle.height;
            float f8 = f5 * f7;
            Rectangle rectangle2 = this.cacheBounds;
            rectangle2.f8836x = rectangle.f8836x - f6;
            rectangle2.f8837y = rectangle.f8837y - f8;
            rectangle2.width = f4 + (f6 * 2.0f);
            rectangle2.height = f7 + (f8 * 2.0f);
            Iterator<MapLayer> it = this.map.getLayers().iterator();
            while (it.hasNext()) {
                MapLayer next = it.next();
                this.spriteCache.beginCache();
                if (next instanceof TiledMapTileLayer) {
                    renderTileLayer((TiledMapTileLayer) next);
                } else if (next instanceof TiledMapImageLayer) {
                    renderImageLayer((TiledMapImageLayer) next);
                }
                this.spriteCache.endCache();
            }
        }
        if (this.blending) {
            Gdx.gl.glEnable(GL20.GL_BLEND);
            Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        }
        this.spriteCache.begin();
        MapLayers layers = this.map.getLayers();
        int count = layers.getCount();
        for (int i4 = 0; i4 < count; i4++) {
            MapLayer mapLayer = layers.get(i4);
            if (mapLayer.isVisible()) {
                this.spriteCache.draw(i4);
                renderObjects(mapLayer);
            }
        }
        this.spriteCache.end();
        if (this.blending) {
            Gdx.gl.glDisable(GL20.GL_BLEND);
        }
    }

    @Override // com.badlogic.gdx.maps.MapRenderer
    public void render(int[] iArr) {
        if (!this.cached) {
            this.cached = true;
            this.count = 0;
            this.spriteCache.clear();
            Rectangle rectangle = this.viewBounds;
            float f4 = rectangle.width;
            float f5 = this.overCache;
            float f6 = f4 * f5;
            float f7 = rectangle.height;
            float f8 = f5 * f7;
            Rectangle rectangle2 = this.cacheBounds;
            rectangle2.f8836x = rectangle.f8836x - f6;
            rectangle2.f8837y = rectangle.f8837y - f8;
            rectangle2.width = f4 + (f6 * 2.0f);
            rectangle2.height = f7 + (f8 * 2.0f);
            Iterator<MapLayer> it = this.map.getLayers().iterator();
            while (it.hasNext()) {
                MapLayer next = it.next();
                this.spriteCache.beginCache();
                if (next instanceof TiledMapTileLayer) {
                    renderTileLayer((TiledMapTileLayer) next);
                } else if (next instanceof TiledMapImageLayer) {
                    renderImageLayer((TiledMapImageLayer) next);
                }
                this.spriteCache.endCache();
            }
        }
        if (this.blending) {
            Gdx.gl.glEnable(GL20.GL_BLEND);
            Gdx.gl.glBlendFunc(GL20.GL_SRC_ALPHA, GL20.GL_ONE_MINUS_SRC_ALPHA);
        }
        this.spriteCache.begin();
        MapLayers layers = this.map.getLayers();
        for (int i4 : iArr) {
            MapLayer mapLayer = layers.get(i4);
            if (mapLayer.isVisible()) {
                this.spriteCache.draw(i4);
                renderObjects(mapLayer);
            }
        }
        this.spriteCache.end();
        if (this.blending) {
            Gdx.gl.glDisable(GL20.GL_BLEND);
        }
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapRenderer
    public void renderImageLayer(TiledMapImageLayer tiledMapImageLayer) {
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        Color combinedTintColor = tiledMapImageLayer.getCombinedTintColor();
        boolean supportsTransparency = tiledMapImageLayer.supportsTransparency();
        float f10 = supportsTransparency ? 1.0f : combinedTintColor.a;
        float floatBits = Color.toFloatBits(combinedTintColor.f8773r * f10, combinedTintColor.f8772g * f10, combinedTintColor.f8771b * f10, tiledMapImageLayer.getOpacity() * (supportsTransparency ? combinedTintColor.a : 1.0f));
        float[] fArr = this.vertices;
        TextureRegion textureRegion = tiledMapImageLayer.getTextureRegion();
        if (textureRegion == null) {
            return;
        }
        float x4 = tiledMapImageLayer.getX();
        float y4 = tiledMapImageLayer.getY();
        float parallaxX = (x4 * this.unitScale) - (this.viewBounds.f8836x * (tiledMapImageLayer.getParallaxX() - 1.0f));
        float parallaxY = (y4 * this.unitScale) - (this.viewBounds.f8837y * (tiledMapImageLayer.getParallaxY() - 1.0f));
        float regionWidth = (textureRegion.getRegionWidth() * this.unitScale) + parallaxX;
        float regionHeight = (textureRegion.getRegionHeight() * this.unitScale) + parallaxY;
        this.imageBounds.set(parallaxX, parallaxY, regionWidth - parallaxX, regionHeight - parallaxY);
        int i4 = 0;
        if (!tiledMapImageLayer.isRepeatX() && !tiledMapImageLayer.isRepeatY()) {
            float u2 = textureRegion.getU();
            float v22 = textureRegion.getV2();
            float u22 = textureRegion.getU2();
            float v4 = textureRegion.getV();
            fArr[0] = parallaxX;
            fArr[1] = parallaxY;
            fArr[2] = floatBits;
            fArr[3] = u2;
            fArr[4] = v22;
            fArr[5] = parallaxX;
            fArr[6] = regionHeight;
            fArr[7] = floatBits;
            fArr[8] = u2;
            fArr[9] = v4;
            fArr[10] = regionWidth;
            fArr[11] = regionHeight;
            fArr[12] = floatBits;
            fArr[13] = u22;
            fArr[14] = v4;
            fArr[15] = regionWidth;
            fArr[16] = parallaxY;
            fArr[17] = floatBits;
            fArr[18] = u22;
            fArr[19] = v22;
            this.spriteCache.add(textureRegion.getTexture(), fArr, 0, 20);
            return;
        }
        int ceil = tiledMapImageLayer.isRepeatX() ? (int) Math.ceil((this.cacheBounds.width / this.imageBounds.width) + 4.0f) : 0;
        int ceil2 = tiledMapImageLayer.isRepeatY() ? (int) Math.ceil((this.cacheBounds.height / this.imageBounds.height) + 4.0f) : 0;
        Rectangle rectangle = this.cacheBounds;
        float f11 = rectangle.f8836x;
        float f12 = rectangle.f8837y;
        Rectangle rectangle2 = this.imageBounds;
        float f13 = f11 - (f11 % rectangle2.width);
        float f14 = f12 - (f12 % rectangle2.height);
        int i5 = 0;
        while (i5 <= ceil) {
            int i6 = i4;
            while (i6 <= ceil2) {
                if (tiledMapImageLayer.isRepeatX()) {
                    float f15 = this.imageBounds.width;
                    f5 = ((i5 - 2) * f15) + f13 + (parallaxX % f15);
                    f4 = f15 + f5;
                } else {
                    f4 = regionWidth;
                    f5 = parallaxX;
                }
                if (tiledMapImageLayer.isRepeatY()) {
                    f6 = regionWidth;
                    f7 = parallaxX;
                    float f16 = this.imageBounds.height;
                    f8 = ((i6 - 2) * f16) + f14 + (parallaxY % f16);
                    f9 = f16 + f8;
                } else {
                    f6 = regionWidth;
                    f7 = parallaxX;
                    f8 = parallaxY;
                    f9 = regionHeight;
                }
                float u4 = textureRegion.getU();
                float v23 = textureRegion.getV2();
                float u23 = textureRegion.getU2();
                float v5 = textureRegion.getV();
                fArr[0] = f5;
                fArr[1] = f8;
                fArr[2] = floatBits;
                fArr[3] = u4;
                fArr[4] = v23;
                fArr[5] = f5;
                fArr[6] = f9;
                fArr[7] = floatBits;
                fArr[8] = u4;
                fArr[9] = v5;
                fArr[10] = f4;
                fArr[11] = f9;
                fArr[12] = floatBits;
                fArr[13] = u23;
                fArr[14] = v5;
                fArr[15] = f4;
                fArr[16] = f8;
                fArr[17] = floatBits;
                fArr[18] = u23;
                fArr[19] = v23;
                this.spriteCache.add(textureRegion.getTexture(), fArr, 0, 20);
                i6++;
                i4 = 0;
                regionWidth = f6;
                parallaxX = f7;
            }
            i5++;
            i4 = i4;
        }
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapRenderer
    public void renderObject(MapObject mapObject) {
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapRenderer
    public void renderObjects(MapLayer mapLayer) {
        Iterator<MapObject> it = mapLayer.getObjects().iterator();
        while (it.hasNext()) {
            renderObject(it.next());
        }
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapRenderer
    public void renderTileLayer(TiledMapTileLayer tiledMapTileLayer) {
        TiledMapTile tile;
        int i4;
        float f4;
        float f5;
        float f6;
        float f7;
        int i5;
        int i6;
        int i7;
        boolean z4;
        float floatBits = Color.toFloatBits(tiledMapTileLayer.getCombinedTintColor().f8773r, tiledMapTileLayer.getCombinedTintColor().f8772g, tiledMapTileLayer.getCombinedTintColor().f8771b, tiledMapTileLayer.getOpacity() * tiledMapTileLayer.getCombinedTintColor().a);
        int width = tiledMapTileLayer.getWidth();
        int height = tiledMapTileLayer.getHeight();
        float tileWidth = tiledMapTileLayer.getTileWidth() * this.unitScale;
        float tileHeight = tiledMapTileLayer.getTileHeight() * this.unitScale;
        float renderOffsetX = (tiledMapTileLayer.getRenderOffsetX() * this.unitScale) - (this.viewBounds.f8836x * (tiledMapTileLayer.getParallaxX() - 1.0f));
        float parallaxY = ((-tiledMapTileLayer.getRenderOffsetY()) * this.unitScale) - (this.viewBounds.f8837y * (tiledMapTileLayer.getParallaxY() - 1.0f));
        boolean z5 = false;
        int max = Math.max(0, (int) ((this.cacheBounds.f8836x - renderOffsetX) / tileWidth));
        Rectangle rectangle = this.cacheBounds;
        int min = Math.min(width, (int) ((((rectangle.f8836x + rectangle.width) + tileWidth) - renderOffsetX) / tileWidth));
        int max2 = Math.max(0, (int) ((this.cacheBounds.f8837y - parallaxY) / tileHeight));
        Rectangle rectangle2 = this.cacheBounds;
        int min2 = Math.min(height, (int) ((((rectangle2.f8837y + rectangle2.height) + tileHeight) - parallaxY) / tileHeight));
        int i8 = 1;
        this.canCacheMoreN = min2 < height;
        this.canCacheMoreE = min < width;
        this.canCacheMoreW = max > 0;
        this.canCacheMoreS = max2 > 0;
        float[] fArr = this.vertices;
        while (min2 >= max2) {
            int i9 = max;
            while (i9 < min) {
                TiledMapTileLayer.Cell cell = tiledMapTileLayer.getCell(i9, min2);
                if (cell == null || (tile = cell.getTile()) == null) {
                    f4 = tileWidth;
                    f5 = tileHeight;
                    f6 = renderOffsetX;
                    f7 = parallaxY;
                    i4 = max;
                    z4 = z5;
                    i5 = min;
                    i6 = max2;
                    i7 = i8;
                } else {
                    this.count += i8;
                    boolean flipHorizontally = cell.getFlipHorizontally();
                    boolean flipVertically = cell.getFlipVertically();
                    int rotation = cell.getRotation();
                    TextureRegion textureRegion = tile.getTextureRegion();
                    Texture texture = textureRegion.getTexture();
                    i4 = max;
                    f4 = tileWidth;
                    float offsetX = (i9 * tileWidth) + (tile.getOffsetX() * this.unitScale) + renderOffsetX;
                    f5 = tileHeight;
                    float offsetY = (min2 * tileHeight) + (tile.getOffsetY() * this.unitScale) + parallaxY;
                    f6 = renderOffsetX;
                    float regionWidth = (textureRegion.getRegionWidth() * this.unitScale) + offsetX;
                    f7 = parallaxY;
                    float regionHeight = (textureRegion.getRegionHeight() * this.unitScale) + offsetY;
                    float width2 = 0.5f / texture.getWidth();
                    i5 = min;
                    float height2 = 0.5f / texture.getHeight();
                    float u2 = textureRegion.getU() + width2;
                    float v22 = textureRegion.getV2() - height2;
                    float u22 = textureRegion.getU2() - width2;
                    float v4 = textureRegion.getV() + height2;
                    fArr[0] = offsetX;
                    fArr[1] = offsetY;
                    i6 = max2;
                    fArr[2] = floatBits;
                    fArr[3] = u2;
                    fArr[4] = v22;
                    fArr[5] = offsetX;
                    fArr[6] = regionHeight;
                    fArr[7] = floatBits;
                    fArr[8] = u2;
                    fArr[9] = v4;
                    fArr[10] = regionWidth;
                    fArr[11] = regionHeight;
                    fArr[12] = floatBits;
                    fArr[13] = u22;
                    fArr[14] = v4;
                    fArr[15] = regionWidth;
                    fArr[16] = offsetY;
                    fArr[17] = floatBits;
                    fArr[18] = u22;
                    fArr[19] = v22;
                    if (flipHorizontally) {
                        fArr[3] = u22;
                        fArr[13] = u2;
                        fArr[8] = u22;
                        fArr[18] = u2;
                    }
                    if (flipVertically) {
                        fArr[4] = v4;
                        fArr[14] = v22;
                        fArr[9] = v22;
                        fArr[19] = v4;
                    }
                    i7 = 1;
                    if (rotation != 0) {
                        if (rotation == 1) {
                            float f8 = fArr[4];
                            fArr[4] = fArr[9];
                            fArr[9] = fArr[14];
                            fArr[14] = fArr[19];
                            fArr[19] = f8;
                            float f9 = fArr[3];
                            fArr[3] = fArr[8];
                            fArr[8] = fArr[13];
                            fArr[13] = fArr[18];
                            fArr[18] = f9;
                        } else if (rotation == 2) {
                            float f10 = fArr[3];
                            fArr[3] = fArr[13];
                            fArr[13] = f10;
                            float f11 = fArr[8];
                            fArr[8] = fArr[18];
                            fArr[18] = f11;
                            float f12 = fArr[4];
                            fArr[4] = fArr[14];
                            fArr[14] = f12;
                            float f13 = fArr[9];
                            fArr[9] = fArr[19];
                            fArr[19] = f13;
                        } else if (rotation == 3) {
                            float f14 = fArr[4];
                            fArr[4] = fArr[19];
                            fArr[19] = fArr[14];
                            fArr[14] = fArr[9];
                            fArr[9] = f14;
                            float f15 = fArr[3];
                            fArr[3] = fArr[18];
                            fArr[18] = fArr[13];
                            fArr[13] = fArr[8];
                            fArr[8] = f15;
                        }
                    }
                    z4 = false;
                    this.spriteCache.add(texture, fArr, 0, 20);
                }
                i9++;
                z5 = z4;
                i8 = i7;
                renderOffsetX = f6;
                max2 = i6;
                max = i4;
                tileHeight = f5;
                tileWidth = f4;
                parallaxY = f7;
                min = i5;
            }
            min2--;
            renderOffsetX = renderOffsetX;
            parallaxY = parallaxY;
        }
    }

    public void setBlending(boolean z4) {
        this.blending = z4;
    }

    public void setMaxTileSize(float f4, float f5) {
        this.maxTileWidth = f4;
        this.maxTileHeight = f5;
    }

    public void setOverCache(float f4) {
        this.overCache = f4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
    
        if (r1 <= ((r7.f8836x + r7.width) + com.badlogic.gdx.maps.tiled.renderers.OrthoCachedTiledMapRenderer.tolerance)) goto L14;
     */
    @Override // com.badlogic.gdx.maps.MapRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setView(com.badlogic.gdx.graphics.OrthographicCamera r7) {
        /*
            r6 = this;
            com.badlogic.gdx.graphics.g2d.SpriteCache r0 = r6.spriteCache
            com.badlogic.gdx.math.Matrix4 r1 = r7.combined
            r0.setProjectionMatrix(r1)
            float r0 = r7.viewportWidth
            float r1 = r7.zoom
            float r0 = r0 * r1
            float r2 = r6.maxTileWidth
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 * r3
            float r4 = r6.unitScale
            float r2 = r2 * r4
            float r0 = r0 + r2
            float r2 = r7.viewportHeight
            float r2 = r2 * r1
            float r1 = r6.maxTileHeight
            float r1 = r1 * r3
            float r1 = r1 * r4
            float r2 = r2 + r1
            com.badlogic.gdx.math.Rectangle r1 = r6.viewBounds
            com.badlogic.gdx.math.Vector3 r7 = r7.position
            float r4 = r7.f8840x
            float r5 = r0 / r3
            float r4 = r4 - r5
            float r7 = r7.f8841y
            float r3 = r2 / r3
            float r7 = r7 - r3
            r1.set(r4, r7, r0, r2)
            boolean r7 = r6.canCacheMoreW
            r0 = 925353388(0x3727c5ac, float:1.0E-5)
            if (r7 == 0) goto L42
            com.badlogic.gdx.math.Rectangle r7 = r6.viewBounds
            float r7 = r7.f8836x
            com.badlogic.gdx.math.Rectangle r1 = r6.cacheBounds
            float r1 = r1.f8836x
            float r1 = r1 - r0
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 < 0) goto L81
        L42:
            boolean r7 = r6.canCacheMoreS
            if (r7 == 0) goto L53
            com.badlogic.gdx.math.Rectangle r7 = r6.viewBounds
            float r7 = r7.f8837y
            com.badlogic.gdx.math.Rectangle r1 = r6.cacheBounds
            float r1 = r1.f8837y
            float r1 = r1 - r0
            int r7 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r7 < 0) goto L81
        L53:
            boolean r7 = r6.canCacheMoreE
            if (r7 == 0) goto L6a
            com.badlogic.gdx.math.Rectangle r7 = r6.viewBounds
            float r1 = r7.f8836x
            float r7 = r7.width
            float r1 = r1 + r7
            com.badlogic.gdx.math.Rectangle r7 = r6.cacheBounds
            float r2 = r7.f8836x
            float r7 = r7.width
            float r2 = r2 + r7
            float r2 = r2 + r0
            int r7 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r7 > 0) goto L81
        L6a:
            boolean r7 = r6.canCacheMoreN
            if (r7 == 0) goto L84
            com.badlogic.gdx.math.Rectangle r7 = r6.viewBounds
            float r1 = r7.f8837y
            float r7 = r7.height
            float r1 = r1 + r7
            com.badlogic.gdx.math.Rectangle r7 = r6.cacheBounds
            float r2 = r7.f8837y
            float r7 = r7.height
            float r2 = r2 + r7
            float r2 = r2 + r0
            int r7 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r7 <= 0) goto L84
        L81:
            r7 = 0
            r6.cached = r7
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.maps.tiled.renderers.OrthoCachedTiledMapRenderer.setView(com.badlogic.gdx.graphics.OrthographicCamera):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        if (r6 <= ((r4.f8836x + r4.width) + com.badlogic.gdx.maps.tiled.renderers.OrthoCachedTiledMapRenderer.tolerance)) goto L14;
     */
    @Override // com.badlogic.gdx.maps.MapRenderer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setView(com.badlogic.gdx.math.Matrix4 r4, float r5, float r6, float r7, float r8) {
        /*
            r3 = this;
            com.badlogic.gdx.graphics.g2d.SpriteCache r0 = r3.spriteCache
            r0.setProjectionMatrix(r4)
            float r4 = r3.maxTileWidth
            float r0 = r3.unitScale
            float r1 = r4 * r0
            float r5 = r5 - r1
            float r1 = r3.maxTileHeight
            float r2 = r1 * r0
            float r6 = r6 - r2
            r2 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 * r2
            float r4 = r4 * r0
            float r7 = r7 + r4
            float r1 = r1 * r2
            float r1 = r1 * r0
            float r8 = r8 + r1
            com.badlogic.gdx.math.Rectangle r4 = r3.viewBounds
            r4.set(r5, r6, r7, r8)
            boolean r4 = r3.canCacheMoreW
            r5 = 925353388(0x3727c5ac, float:1.0E-5)
            if (r4 == 0) goto L32
            com.badlogic.gdx.math.Rectangle r4 = r3.viewBounds
            float r4 = r4.f8836x
            com.badlogic.gdx.math.Rectangle r6 = r3.cacheBounds
            float r6 = r6.f8836x
            float r6 = r6 - r5
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L71
        L32:
            boolean r4 = r3.canCacheMoreS
            if (r4 == 0) goto L43
            com.badlogic.gdx.math.Rectangle r4 = r3.viewBounds
            float r4 = r4.f8837y
            com.badlogic.gdx.math.Rectangle r6 = r3.cacheBounds
            float r6 = r6.f8837y
            float r6 = r6 - r5
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 < 0) goto L71
        L43:
            boolean r4 = r3.canCacheMoreE
            if (r4 == 0) goto L5a
            com.badlogic.gdx.math.Rectangle r4 = r3.viewBounds
            float r6 = r4.f8836x
            float r4 = r4.width
            float r6 = r6 + r4
            com.badlogic.gdx.math.Rectangle r4 = r3.cacheBounds
            float r7 = r4.f8836x
            float r4 = r4.width
            float r7 = r7 + r4
            float r7 = r7 + r5
            int r4 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r4 > 0) goto L71
        L5a:
            boolean r4 = r3.canCacheMoreN
            if (r4 == 0) goto L74
            com.badlogic.gdx.math.Rectangle r4 = r3.viewBounds
            float r6 = r4.f8837y
            float r4 = r4.height
            float r6 = r6 + r4
            com.badlogic.gdx.math.Rectangle r4 = r3.cacheBounds
            float r7 = r4.f8837y
            float r4 = r4.height
            float r7 = r7 + r4
            float r7 = r7 + r5
            int r4 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r4 <= 0) goto L74
        L71:
            r4 = 0
            r3.cached = r4
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.maps.tiled.renderers.OrthoCachedTiledMapRenderer.setView(com.badlogic.gdx.math.Matrix4, float, float, float, float):void");
    }
}
