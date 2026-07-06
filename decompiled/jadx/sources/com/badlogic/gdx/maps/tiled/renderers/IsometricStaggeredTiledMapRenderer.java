package com.badlogic.gdx.maps.tiled.renderers;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapImageLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Rectangle;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class IsometricStaggeredTiledMapRenderer extends BatchTiledMapRenderer {
    public IsometricStaggeredTiledMapRenderer(TiledMap tiledMap) {
        super(tiledMap);
    }

    public IsometricStaggeredTiledMapRenderer(TiledMap tiledMap, float f4) {
        super(tiledMap, f4);
    }

    public IsometricStaggeredTiledMapRenderer(TiledMap tiledMap, float f4, Batch batch) {
        super(tiledMap, f4, batch);
    }

    public IsometricStaggeredTiledMapRenderer(TiledMap tiledMap, Batch batch) {
        super(tiledMap, batch);
    }

    @Override // com.badlogic.gdx.maps.tiled.renderers.BatchTiledMapRenderer, com.badlogic.gdx.maps.tiled.TiledMapRenderer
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
        float intValue = ((Integer) getMap().getProperties().get(Application.s("૩"), Integer.class)).intValue() * 0.5f * this.unitScale;
        float x4 = tiledMapImageLayer.getX();
        float y4 = tiledMapImageLayer.getY();
        float parallaxX = ((x4 * this.unitScale) - (this.viewBounds.f8836x * (tiledMapImageLayer.getParallaxX() - 1.0f))) - intValue;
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
                    f5 = ((i6 - 2) * f15) + f13 + (parallaxX % f15);
                    f4 = f15 + f5;
                } else {
                    f4 = regionWidth;
                    f5 = parallaxX;
                }
                if (tiledMapImageLayer.isRepeatY()) {
                    f6 = regionWidth;
                    f7 = parallaxX;
                    float f16 = this.imageBounds.height;
                    f8 = ((i7 - 2) * f16) + f14 + (parallaxY % f16);
                    f10 = f16 + f8;
                    f9 = parallaxY;
                } else {
                    f6 = regionWidth;
                    f7 = parallaxX;
                    f8 = parallaxY;
                    f9 = f8;
                    f10 = regionHeight;
                }
                float f17 = regionHeight;
                int i8 = ceil;
                this.repeatedImageBounds.set(f5, f8, f4 - f5, f10 - f8);
                if (this.viewBounds.contains(this.repeatedImageBounds) || this.viewBounds.overlaps(this.repeatedImageBounds)) {
                    float u4 = textureRegion.getU();
                    float v23 = textureRegion.getV2();
                    float u23 = textureRegion.getU2();
                    float v5 = textureRegion.getV();
                    fArr[0] = f5;
                    fArr[1] = f8;
                    fArr[2] = imageLayerColor;
                    fArr[3] = u4;
                    fArr[4] = v23;
                    fArr[5] = f5;
                    fArr[6] = f10;
                    fArr[7] = imageLayerColor;
                    fArr[8] = u4;
                    fArr[9] = v5;
                    fArr[10] = f4;
                    fArr[11] = f10;
                    fArr[12] = imageLayerColor;
                    fArr[13] = u23;
                    fArr[14] = v5;
                    fArr[15] = f4;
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
                regionWidth = f6;
                parallaxX = f7;
                parallaxY = f9;
                regionHeight = f17;
                ceil = i8;
            }
            i6++;
            regionWidth = regionWidth;
            parallaxX = parallaxX;
            parallaxY = parallaxY;
            ceil = ceil;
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
        boolean z4;
        TiledMapTileLayer tiledMapTileLayer2 = tiledMapTileLayer;
        float tileLayerColor = getTileLayerColor(tiledMapTileLayer2, this.batch.getColor());
        int width = tiledMapTileLayer.getWidth();
        int height = tiledMapTileLayer.getHeight();
        float renderOffsetX = (tiledMapTileLayer.getRenderOffsetX() * this.unitScale) - (this.viewBounds.f8836x * (tiledMapTileLayer.getParallaxX() - 1.0f));
        float parallaxY = ((-tiledMapTileLayer.getRenderOffsetY()) * this.unitScale) - (this.viewBounds.f8837y * (tiledMapTileLayer.getParallaxY() - 1.0f));
        float tileWidth = tiledMapTileLayer.getTileWidth() * this.unitScale;
        float tileHeight = tiledMapTileLayer.getTileHeight() * this.unitScale;
        float f8 = tileWidth * 0.5f;
        float f9 = 0.5f * tileHeight;
        boolean z5 = false;
        int max = Math.max(0, (int) (((this.viewBounds.f8836x - f8) - renderOffsetX) / tileWidth));
        Rectangle rectangle = this.viewBounds;
        int min = Math.min(width, (int) (((((rectangle.f8836x + rectangle.width) + tileWidth) + f8) - renderOffsetX) / tileWidth));
        int max2 = Math.max(0, (int) (((this.viewBounds.f8837y - tileHeight) - parallaxY) / tileHeight));
        Rectangle rectangle2 = this.viewBounds;
        int min2 = Math.min(height, (int) ((((rectangle2.f8837y + rectangle2.height) + tileHeight) - parallaxY) / f9));
        int i5 = 1;
        int i6 = min2 - 1;
        while (i6 >= max2) {
            float f10 = i6 % 2 == i5 ? f8 : 0.0f;
            int i7 = min - 1;
            while (i7 >= max) {
                TiledMapTileLayer.Cell cell = tiledMapTileLayer2.getCell(i7, i6);
                if (cell == null || (tile = cell.getTile()) == null) {
                    i4 = min;
                    f4 = renderOffsetX;
                    f5 = parallaxY;
                    f6 = tileWidth;
                    f7 = f9;
                    z4 = z5;
                } else {
                    boolean flipHorizontally = cell.getFlipHorizontally();
                    boolean flipVertically = cell.getFlipVertically();
                    int rotation = cell.getRotation();
                    TextureRegion textureRegion = tile.getTextureRegion();
                    float offsetX = ((i7 * tileWidth) - f10) + (tile.getOffsetX() * this.unitScale) + renderOffsetX;
                    i4 = min;
                    float offsetY = (i6 * f9) + (tile.getOffsetY() * this.unitScale) + parallaxY;
                    f4 = renderOffsetX;
                    float regionWidth = (textureRegion.getRegionWidth() * this.unitScale) + offsetX;
                    f5 = parallaxY;
                    float regionHeight = (textureRegion.getRegionHeight() * this.unitScale) + offsetY;
                    float u2 = textureRegion.getU();
                    float v22 = textureRegion.getV2();
                    float u22 = textureRegion.getU2();
                    float v4 = textureRegion.getV();
                    f6 = tileWidth;
                    float[] fArr = this.vertices;
                    fArr[0] = offsetX;
                    fArr[1] = offsetY;
                    f7 = f9;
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
                    if (rotation != 0) {
                        if (rotation == 1) {
                            float f11 = fArr[4];
                            fArr[4] = fArr[9];
                            fArr[9] = fArr[14];
                            fArr[14] = fArr[19];
                            fArr[19] = f11;
                            float f12 = fArr[3];
                            fArr[3] = fArr[8];
                            fArr[8] = fArr[13];
                            fArr[13] = fArr[18];
                            fArr[18] = f12;
                        } else if (rotation == 2) {
                            float f13 = fArr[3];
                            fArr[3] = fArr[13];
                            fArr[13] = f13;
                            float f14 = fArr[8];
                            fArr[8] = fArr[18];
                            fArr[18] = f14;
                            float f15 = fArr[4];
                            fArr[4] = fArr[14];
                            fArr[14] = f15;
                            float f16 = fArr[9];
                            fArr[9] = fArr[19];
                            fArr[19] = f16;
                        } else if (rotation == 3) {
                            float f17 = fArr[4];
                            fArr[4] = fArr[19];
                            fArr[19] = fArr[14];
                            fArr[14] = fArr[9];
                            fArr[9] = f17;
                            float f18 = fArr[3];
                            fArr[3] = fArr[18];
                            fArr[18] = fArr[13];
                            fArr[13] = fArr[8];
                            fArr[8] = f18;
                        }
                    }
                    z4 = false;
                    this.batch.draw(textureRegion.getTexture(), this.vertices, 0, 20);
                }
                i7--;
                tiledMapTileLayer2 = tiledMapTileLayer;
                z5 = z4;
                renderOffsetX = f4;
                min = i4;
                parallaxY = f5;
                tileWidth = f6;
                f9 = f7;
            }
            i6--;
            tiledMapTileLayer2 = tiledMapTileLayer;
            tileWidth = tileWidth;
            i5 = 1;
        }
    }
}
