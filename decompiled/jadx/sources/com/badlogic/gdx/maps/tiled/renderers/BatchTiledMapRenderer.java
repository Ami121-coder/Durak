package com.badlogic.gdx.maps.tiled.renderers;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.MapGroupLayer;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapLayers;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapImageLayer;
import com.badlogic.gdx.maps.tiled.TiledMapRenderer;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.tiles.AnimatedTiledMapTile;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Disposable;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class BatchTiledMapRenderer implements TiledMapRenderer, Disposable {
    protected static final int NUM_VERTICES = 20;
    protected Batch batch;
    protected Rectangle imageBounds;
    protected TiledMap map;
    protected boolean ownsBatch;
    protected Rectangle repeatedImageBounds;
    protected float unitScale;
    protected float[] vertices;
    protected Rectangle viewBounds;

    public BatchTiledMapRenderer(TiledMap tiledMap) {
        this(tiledMap, 1.0f);
    }

    public BatchTiledMapRenderer(TiledMap tiledMap, float f4) {
        this.imageBounds = new Rectangle();
        this.repeatedImageBounds = new Rectangle();
        this.vertices = new float[20];
        this.map = tiledMap;
        this.unitScale = f4;
        this.viewBounds = new Rectangle();
        this.batch = new SpriteBatch();
        this.ownsBatch = true;
    }

    public BatchTiledMapRenderer(TiledMap tiledMap, float f4, Batch batch) {
        this.imageBounds = new Rectangle();
        this.repeatedImageBounds = new Rectangle();
        this.vertices = new float[20];
        this.map = tiledMap;
        this.unitScale = f4;
        this.viewBounds = new Rectangle();
        this.batch = batch;
        this.ownsBatch = false;
    }

    public BatchTiledMapRenderer(TiledMap tiledMap, Batch batch) {
        this(tiledMap, 1.0f, batch);
    }

    protected void beginRender() {
        AnimatedTiledMapTile.updateAnimationBaseTime();
        this.batch.begin();
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        if (this.ownsBatch) {
            this.batch.dispose();
        }
    }

    protected void endRender() {
        this.batch.end();
    }

    public Batch getBatch() {
        return this.batch;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float getImageLayerColor(TiledMapImageLayer tiledMapImageLayer, Color color) {
        Color combinedTintColor = tiledMapImageLayer.getCombinedTintColor();
        boolean supportsTransparency = tiledMapImageLayer.supportsTransparency();
        float f4 = supportsTransparency ? 1.0f : combinedTintColor.a;
        return Color.toFloatBits(color.f8773r * combinedTintColor.f8773r * f4, color.f8772g * combinedTintColor.f8772g * f4, color.f8771b * combinedTintColor.f8771b * f4, color.a * tiledMapImageLayer.getOpacity() * (supportsTransparency ? combinedTintColor.a : 1.0f));
    }

    public TiledMap getMap() {
        return this.map;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float getTileLayerColor(TiledMapTileLayer tiledMapTileLayer, Color color) {
        return Color.toFloatBits(color.f8773r * tiledMapTileLayer.getCombinedTintColor().f8773r, color.f8772g * tiledMapTileLayer.getCombinedTintColor().f8772g, color.f8771b * tiledMapTileLayer.getCombinedTintColor().f8771b, color.a * tiledMapTileLayer.getCombinedTintColor().a * tiledMapTileLayer.getOpacity());
    }

    public float getUnitScale() {
        return this.unitScale;
    }

    public Rectangle getViewBounds() {
        return this.viewBounds;
    }

    @Override // com.badlogic.gdx.maps.MapRenderer
    public void render() {
        beginRender();
        Iterator<MapLayer> it = this.map.getLayers().iterator();
        while (it.hasNext()) {
            renderMapLayer(it.next());
        }
        endRender();
    }

    @Override // com.badlogic.gdx.maps.MapRenderer
    public void render(int[] iArr) {
        beginRender();
        for (int i4 : iArr) {
            renderMapLayer(this.map.getLayers().get(i4));
        }
        endRender();
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapRenderer
    public void renderImageLayer(TiledMapImageLayer tiledMapImageLayer) {
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        int i4;
        float imageLayerColor = getImageLayerColor(tiledMapImageLayer, this.batch.getColor());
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
        int i5 = 0;
        if (!tiledMapImageLayer.isRepeatX() && !tiledMapImageLayer.isRepeatY()) {
            if (this.viewBounds.contains(this.imageBounds) || this.viewBounds.overlaps(this.imageBounds)) {
                float u2 = textureRegion.getU();
                float v22 = textureRegion.getV2();
                float u22 = textureRegion.getU2();
                float v4 = textureRegion.getV();
                fArr[0] = parallaxX;
                fArr[1] = parallaxY;
                fArr[2] = imageLayerColor;
                fArr[3] = u2;
                fArr[4] = v22;
                fArr[5] = parallaxX;
                fArr[6] = regionHeight;
                fArr[7] = imageLayerColor;
                fArr[8] = u2;
                fArr[9] = v4;
                fArr[10] = regionWidth;
                fArr[11] = regionHeight;
                fArr[12] = imageLayerColor;
                fArr[13] = u22;
                fArr[14] = v4;
                fArr[15] = regionWidth;
                fArr[16] = parallaxY;
                fArr[17] = imageLayerColor;
                fArr[18] = u22;
                fArr[19] = v22;
                this.batch.draw(textureRegion.getTexture(), fArr, 0, 20);
                return;
            }
            return;
        }
        int ceil = tiledMapImageLayer.isRepeatX() ? (int) Math.ceil((this.viewBounds.width / this.imageBounds.width) + 4.0f) : 0;
        int ceil2 = tiledMapImageLayer.isRepeatY() ? (int) Math.ceil((this.viewBounds.height / this.imageBounds.height) + 4.0f) : 0;
        Rectangle rectangle = this.viewBounds;
        float f11 = rectangle.f8836x;
        float f12 = rectangle.f8837y;
        Rectangle rectangle2 = this.imageBounds;
        float f13 = f11 - (f11 % rectangle2.width);
        float f14 = f12 - (f12 % rectangle2.height);
        int i6 = 0;
        while (i6 <= ceil) {
            int i7 = i5;
            while (i7 <= ceil2) {
                if (tiledMapImageLayer.isRepeatX()) {
                    float f15 = this.imageBounds.width;
                    f4 = ((i6 - 2) * f15) + f13 + (parallaxX % f15);
                    f5 = f15 + f4;
                } else {
                    f4 = parallaxX;
                    f5 = regionWidth;
                }
                if (tiledMapImageLayer.isRepeatY()) {
                    f6 = parallaxX;
                    f7 = regionWidth;
                    float f16 = this.imageBounds.height;
                    f8 = ((i7 - 2) * f16) + f14 + (parallaxY % f16);
                    f10 = f16 + f8;
                    f9 = parallaxY;
                } else {
                    f6 = parallaxX;
                    f7 = regionWidth;
                    f8 = parallaxY;
                    f9 = f8;
                    f10 = regionHeight;
                }
                float f17 = regionHeight;
                int i8 = ceil;
                this.repeatedImageBounds.set(f4, f8, f5 - f4, f10 - f8);
                if (this.viewBounds.contains(this.repeatedImageBounds) || this.viewBounds.overlaps(this.repeatedImageBounds)) {
                    float u4 = textureRegion.getU();
                    float v23 = textureRegion.getV2();
                    float u23 = textureRegion.getU2();
                    float v5 = textureRegion.getV();
                    fArr[0] = f4;
                    fArr[1] = f8;
                    fArr[2] = imageLayerColor;
                    fArr[3] = u4;
                    fArr[4] = v23;
                    fArr[5] = f4;
                    fArr[6] = f10;
                    fArr[7] = imageLayerColor;
                    fArr[8] = u4;
                    fArr[9] = v5;
                    fArr[10] = f5;
                    fArr[11] = f10;
                    fArr[12] = imageLayerColor;
                    fArr[13] = u23;
                    fArr[14] = v5;
                    fArr[15] = f5;
                    fArr[16] = f8;
                    fArr[17] = imageLayerColor;
                    fArr[18] = u23;
                    fArr[19] = v23;
                    i4 = 0;
                    this.batch.draw(textureRegion.getTexture(), fArr, 0, 20);
                } else {
                    i4 = 0;
                }
                i7++;
                i5 = i4;
                parallaxX = f6;
                regionWidth = f7;
                parallaxY = f9;
                regionHeight = f17;
                ceil = i8;
            }
            i6++;
            parallaxX = parallaxX;
            regionWidth = regionWidth;
            parallaxY = parallaxY;
            ceil = ceil;
        }
    }

    protected void renderMapLayer(MapLayer mapLayer) {
        if (mapLayer.isVisible()) {
            if (mapLayer instanceof MapGroupLayer) {
                MapLayers layers = ((MapGroupLayer) mapLayer).getLayers();
                for (int i4 = 0; i4 < layers.size(); i4++) {
                    MapLayer mapLayer2 = layers.get(i4);
                    if (mapLayer2.isVisible()) {
                        renderMapLayer(mapLayer2);
                    }
                }
                return;
            }
            if (mapLayer instanceof TiledMapTileLayer) {
                renderTileLayer((TiledMapTileLayer) mapLayer);
            } else if (mapLayer instanceof TiledMapImageLayer) {
                renderImageLayer((TiledMapImageLayer) mapLayer);
            } else {
                renderObjects(mapLayer);
            }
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

    public void setMap(TiledMap tiledMap) {
        this.map = tiledMap;
    }

    @Override // com.badlogic.gdx.maps.MapRenderer
    public void setView(OrthographicCamera orthographicCamera) {
        this.batch.setProjectionMatrix(orthographicCamera.combined);
        float f4 = orthographicCamera.viewportWidth;
        float f5 = orthographicCamera.zoom;
        float f6 = f4 * f5;
        float f7 = orthographicCamera.viewportHeight * f5;
        float abs = (Math.abs(orthographicCamera.up.f8841y) * f6) + (Math.abs(orthographicCamera.up.f8840x) * f7);
        float abs2 = (f7 * Math.abs(orthographicCamera.up.f8841y)) + (f6 * Math.abs(orthographicCamera.up.f8840x));
        Rectangle rectangle = this.viewBounds;
        Vector3 vector3 = orthographicCamera.position;
        rectangle.set(vector3.f8840x - (abs / 2.0f), vector3.f8841y - (abs2 / 2.0f), abs, abs2);
    }

    @Override // com.badlogic.gdx.maps.MapRenderer
    public void setView(Matrix4 matrix4, float f4, float f5, float f6, float f7) {
        this.batch.setProjectionMatrix(matrix4);
        this.viewBounds.set(f4, f5, f6, f7);
    }
}
