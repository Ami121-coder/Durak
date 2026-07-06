package com.badlogic.gdx.maps.tiled.renderers;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapImageLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.math.Vector3;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class IsometricTiledMapRenderer extends BatchTiledMapRenderer {
    private Vector2 bottomLeft;
    private Vector2 bottomRight;
    private Matrix4 invIsotransform;
    private Matrix4 isoTransform;
    private Vector3 screenPos;
    private Vector2 topLeft;
    private Vector2 topRight;

    public IsometricTiledMapRenderer(TiledMap tiledMap) {
        super(tiledMap);
        this.screenPos = new Vector3();
        this.topRight = new Vector2();
        this.bottomLeft = new Vector2();
        this.topLeft = new Vector2();
        this.bottomRight = new Vector2();
        init();
    }

    public IsometricTiledMapRenderer(TiledMap tiledMap, float f4) {
        super(tiledMap, f4);
        this.screenPos = new Vector3();
        this.topRight = new Vector2();
        this.bottomLeft = new Vector2();
        this.topLeft = new Vector2();
        this.bottomRight = new Vector2();
        init();
    }

    public IsometricTiledMapRenderer(TiledMap tiledMap, float f4, Batch batch) {
        super(tiledMap, f4, batch);
        this.screenPos = new Vector3();
        this.topRight = new Vector2();
        this.bottomLeft = new Vector2();
        this.topLeft = new Vector2();
        this.bottomRight = new Vector2();
        init();
    }

    public IsometricTiledMapRenderer(TiledMap tiledMap, Batch batch) {
        super(tiledMap, batch);
        this.screenPos = new Vector3();
        this.topRight = new Vector2();
        this.bottomLeft = new Vector2();
        this.topLeft = new Vector2();
        this.bottomRight = new Vector2();
        init();
    }

    private void init() {
        Matrix4 matrix4 = new Matrix4();
        this.isoTransform = matrix4;
        matrix4.idt();
        this.isoTransform.scale((float) (Math.sqrt(2.0d) / 2.0d), (float) (Math.sqrt(2.0d) / 4.0d), 1.0f);
        this.isoTransform.rotate(0.0f, 0.0f, 1.0f, -45.0f);
        Matrix4 matrix42 = new Matrix4(this.isoTransform);
        this.invIsotransform = matrix42;
        matrix42.inv();
    }

    private Vector3 translateScreenToIso(Vector2 vector2) {
        this.screenPos.set(vector2.f8838x, vector2.f8839y, 0.0f);
        this.screenPos.mul(this.invIsotransform);
        return this.screenPos;
    }

    @Override // com.badlogic.gdx.maps.tiled.renderers.BatchTiledMapRenderer, com.badlogic.gdx.maps.tiled.TiledMapRenderer
    public void renderImageLayer(TiledMapImageLayer tiledMapImageLayer) {
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        int i4;
        float imageLayerColor = getImageLayerColor(tiledMapImageLayer, this.batch.getColor());
        float[] fArr = this.vertices;
        TextureRegion textureRegion = tiledMapImageLayer.getTextureRegion();
        if (textureRegion == null) {
            return;
        }
        int intValue = ((Integer) getMap().getProperties().get(Application.s("૪"), Integer.class)).intValue();
        float intValue2 = ((Integer) getMap().getProperties().get(Application.s("૫"), Integer.class)).intValue() * intValue;
        float f10 = this.unitScale;
        float f11 = intValue2 * f10;
        float f12 = intValue * 0.5f * f10;
        float x4 = tiledMapImageLayer.getX();
        float y4 = tiledMapImageLayer.getY();
        float parallaxX = (x4 * this.unitScale) - (this.viewBounds.f8836x * (tiledMapImageLayer.getParallaxX() - 1.0f));
        float parallaxY = (((y4 * this.unitScale) - (this.viewBounds.f8837y * (tiledMapImageLayer.getParallaxY() - 1.0f))) - (f11 * 0.5f)) + f12;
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
        float f13 = rectangle.f8836x;
        float f14 = rectangle.f8837y;
        Rectangle rectangle2 = this.imageBounds;
        float f15 = f13 - (f13 % rectangle2.width);
        float f16 = f14 - (f14 % rectangle2.height);
        int i6 = 0;
        while (i6 <= ceil) {
            int i7 = i5;
            while (i7 <= ceil2) {
                if (tiledMapImageLayer.isRepeatX()) {
                    float f17 = this.imageBounds.width;
                    f5 = ((i6 - 2) * f17) + f15 + (parallaxX % f17);
                    f4 = f17 + f5;
                } else {
                    f4 = regionWidth;
                    f5 = parallaxX;
                }
                if (tiledMapImageLayer.isRepeatY()) {
                    f6 = regionWidth;
                    f7 = regionHeight;
                    float f18 = this.imageBounds.height;
                    f9 = ((i7 - 2) * f18) + f16 + (parallaxY % f18);
                    regionHeight = f18 + f9;
                    f8 = parallaxX;
                } else {
                    f6 = regionWidth;
                    f7 = regionHeight;
                    f8 = parallaxX;
                    f9 = parallaxY;
                }
                int i8 = ceil;
                float f19 = parallaxY;
                this.repeatedImageBounds.set(f5, f9, f4 - f5, regionHeight - f9);
                if (this.viewBounds.contains(this.repeatedImageBounds) || this.viewBounds.overlaps(this.repeatedImageBounds)) {
                    float u4 = textureRegion.getU();
                    float v23 = textureRegion.getV2();
                    float u23 = textureRegion.getU2();
                    float v5 = textureRegion.getV();
                    fArr[0] = f5;
                    fArr[1] = f9;
                    fArr[2] = imageLayerColor;
                    fArr[3] = u4;
                    fArr[4] = v23;
                    fArr[5] = f5;
                    fArr[6] = regionHeight;
                    fArr[7] = imageLayerColor;
                    fArr[8] = u4;
                    fArr[9] = v5;
                    fArr[10] = f4;
                    fArr[11] = regionHeight;
                    fArr[12] = imageLayerColor;
                    fArr[13] = u23;
                    fArr[14] = v5;
                    fArr[15] = f4;
                    fArr[16] = f9;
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
                regionWidth = f6;
                regionHeight = f7;
                parallaxX = f8;
                ceil = i8;
                parallaxY = f19;
            }
            i6++;
            i5 = i5;
            regionWidth = regionWidth;
            regionHeight = regionHeight;
            parallaxX = parallaxX;
        }
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapRenderer
    public void renderTileLayer(TiledMapTileLayer tiledMapTileLayer) {
        TiledMapTile tile;
        int i4;
        float f4;
        float f5;
        char c2;
        TiledMapTileLayer tiledMapTileLayer2 = tiledMapTileLayer;
        float tileLayerColor = getTileLayerColor(tiledMapTileLayer2, this.batch.getColor());
        float tileWidth = tiledMapTileLayer.getTileWidth() * this.unitScale;
        float tileHeight = tiledMapTileLayer.getTileHeight() * this.unitScale;
        float renderOffsetX = (tiledMapTileLayer.getRenderOffsetX() * this.unitScale) - (this.viewBounds.f8836x * (tiledMapTileLayer.getParallaxX() - 1.0f));
        float parallaxY = ((-tiledMapTileLayer.getRenderOffsetY()) * this.unitScale) - (this.viewBounds.f8837y * (tiledMapTileLayer.getParallaxY() - 1.0f));
        float f6 = tileWidth * 0.5f;
        float f7 = tileHeight * 0.5f;
        Vector2 vector2 = this.topRight;
        Rectangle rectangle = this.viewBounds;
        vector2.set((rectangle.f8836x + rectangle.width) - renderOffsetX, rectangle.f8837y - parallaxY);
        Vector2 vector22 = this.bottomLeft;
        Rectangle rectangle2 = this.viewBounds;
        vector22.set(rectangle2.f8836x - renderOffsetX, (rectangle2.f8837y + rectangle2.height) - parallaxY);
        Vector2 vector23 = this.topLeft;
        Rectangle rectangle3 = this.viewBounds;
        vector23.set(rectangle3.f8836x - renderOffsetX, rectangle3.f8837y - parallaxY);
        Vector2 vector24 = this.bottomRight;
        Rectangle rectangle4 = this.viewBounds;
        vector24.set((rectangle4.f8836x + rectangle4.width) - renderOffsetX, (rectangle4.f8837y + rectangle4.height) - parallaxY);
        char c4 = 2;
        int i5 = ((int) (translateScreenToIso(this.topLeft).f8841y / tileWidth)) - 2;
        int i6 = ((int) (translateScreenToIso(this.bottomRight).f8841y / tileWidth)) + 2;
        int i7 = ((int) (translateScreenToIso(this.bottomLeft).f8840x / tileWidth)) - 2;
        int i8 = ((int) (translateScreenToIso(this.topRight).f8840x / tileWidth)) + 2;
        while (i6 >= i5) {
            int i9 = i7;
            while (i9 <= i8) {
                float f8 = i9;
                float f9 = i6;
                float f10 = (f8 * f6) + (f9 * f6);
                float f11 = (f9 * f7) - (f8 * f7);
                TiledMapTileLayer.Cell cell = tiledMapTileLayer2.getCell(i9, i6);
                if (cell == null || (tile = cell.getTile()) == null) {
                    i4 = i8;
                    f4 = f7;
                    f5 = renderOffsetX;
                    c2 = c4;
                } else {
                    boolean flipHorizontally = cell.getFlipHorizontally();
                    boolean flipVertically = cell.getFlipVertically();
                    int rotation = cell.getRotation();
                    TextureRegion textureRegion = tile.getTextureRegion();
                    float offsetX = f10 + (tile.getOffsetX() * this.unitScale) + renderOffsetX;
                    float offsetY = f11 + (tile.getOffsetY() * this.unitScale) + parallaxY;
                    float regionWidth = (textureRegion.getRegionWidth() * this.unitScale) + offsetX;
                    i4 = i8;
                    float regionHeight = (textureRegion.getRegionHeight() * this.unitScale) + offsetY;
                    float u2 = textureRegion.getU();
                    float v22 = textureRegion.getV2();
                    float u22 = textureRegion.getU2();
                    float v4 = textureRegion.getV();
                    f4 = f7;
                    float[] fArr = this.vertices;
                    f5 = renderOffsetX;
                    fArr[0] = offsetX;
                    fArr[1] = offsetY;
                    fArr[2] = tileLayerColor;
                    fArr[3] = u2;
                    fArr[4] = v22;
                    fArr[5] = offsetX;
                    fArr[6] = regionHeight;
                    fArr[7] = tileLayerColor;
                    fArr[8] = u2;
                    fArr[9] = v4;
                    fArr[10] = regionWidth;
                    fArr[11] = regionHeight;
                    fArr[12] = tileLayerColor;
                    fArr[13] = u22;
                    fArr[14] = v4;
                    fArr[15] = regionWidth;
                    fArr[16] = offsetY;
                    fArr[17] = tileLayerColor;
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
                    if (rotation == 0) {
                        c2 = 2;
                    } else if (rotation != 1) {
                        c2 = 2;
                        if (rotation == 2) {
                            float f12 = fArr[3];
                            fArr[3] = fArr[13];
                            fArr[13] = f12;
                            float f13 = fArr[8];
                            fArr[8] = fArr[18];
                            fArr[18] = f13;
                            float f14 = fArr[4];
                            fArr[4] = fArr[14];
                            fArr[14] = f14;
                            float f15 = fArr[9];
                            fArr[9] = fArr[19];
                            fArr[19] = f15;
                        } else if (rotation == 3) {
                            float f16 = fArr[4];
                            fArr[4] = fArr[19];
                            fArr[19] = fArr[14];
                            fArr[14] = fArr[9];
                            fArr[9] = f16;
                            float f17 = fArr[3];
                            fArr[3] = fArr[18];
                            fArr[18] = fArr[13];
                            fArr[13] = fArr[8];
                            fArr[8] = f17;
                        }
                    } else {
                        c2 = 2;
                        float f18 = fArr[4];
                        fArr[4] = fArr[9];
                        fArr[9] = fArr[14];
                        fArr[14] = fArr[19];
                        fArr[19] = f18;
                        float f19 = fArr[3];
                        fArr[3] = fArr[8];
                        fArr[8] = fArr[13];
                        fArr[13] = fArr[18];
                        fArr[18] = f19;
                    }
                    this.batch.draw(textureRegion.getTexture(), this.vertices, 0, 20);
                }
                i9++;
                tiledMapTileLayer2 = tiledMapTileLayer;
                c4 = c2;
                i8 = i4;
                f7 = f4;
                renderOffsetX = f5;
            }
            i6--;
            tiledMapTileLayer2 = tiledMapTileLayer;
            i8 = i8;
        }
    }
}
