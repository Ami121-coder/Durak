package com.badlogic.gdx.maps.tiled.renderers;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.math.Rectangle;

/* loaded from: classes.dex */
public class OrthogonalTiledMapRenderer extends BatchTiledMapRenderer {
    public OrthogonalTiledMapRenderer(TiledMap tiledMap) {
        super(tiledMap);
    }

    public OrthogonalTiledMapRenderer(TiledMap tiledMap, float f4) {
        super(tiledMap, f4);
    }

    public OrthogonalTiledMapRenderer(TiledMap tiledMap, float f4, Batch batch) {
        super(tiledMap, f4, batch);
    }

    public OrthogonalTiledMapRenderer(TiledMap tiledMap, Batch batch) {
        super(tiledMap, batch);
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapRenderer
    public void renderTileLayer(TiledMapTileLayer tiledMapTileLayer) {
        int i4;
        float f4;
        int i5;
        boolean z4;
        TiledMapTileLayer tiledMapTileLayer2 = tiledMapTileLayer;
        float tileLayerColor = getTileLayerColor(tiledMapTileLayer2, this.batch.getColor());
        int width = tiledMapTileLayer.getWidth();
        int height = tiledMapTileLayer.getHeight();
        float tileWidth = tiledMapTileLayer.getTileWidth() * this.unitScale;
        float tileHeight = tiledMapTileLayer.getTileHeight() * this.unitScale;
        float renderOffsetX = (tiledMapTileLayer.getRenderOffsetX() * this.unitScale) - (this.viewBounds.f8836x * (tiledMapTileLayer.getParallaxX() - 1.0f));
        float parallaxY = ((-tiledMapTileLayer.getRenderOffsetY()) * this.unitScale) - (this.viewBounds.f8837y * (tiledMapTileLayer.getParallaxY() - 1.0f));
        boolean z5 = false;
        int max = Math.max(0, (int) ((this.viewBounds.f8836x - renderOffsetX) / tileWidth));
        Rectangle rectangle = this.viewBounds;
        int min = Math.min(width, (int) ((((rectangle.f8836x + rectangle.width) + tileWidth) - renderOffsetX) / tileWidth));
        int max2 = Math.max(0, (int) ((this.viewBounds.f8837y - parallaxY) / tileHeight));
        Rectangle rectangle2 = this.viewBounds;
        int min2 = Math.min(height, (int) ((((rectangle2.f8837y + rectangle2.height) + tileHeight) - parallaxY) / tileHeight));
        float f5 = (min2 * tileHeight) + parallaxY;
        float f6 = (max * tileWidth) + renderOffsetX;
        float[] fArr = this.vertices;
        while (min2 >= max2) {
            float f7 = f6;
            int i6 = max;
            while (i6 < min) {
                TiledMapTileLayer.Cell cell = tiledMapTileLayer2.getCell(i6, min2);
                if (cell == null) {
                    f7 += tileWidth;
                    i4 = min;
                    f4 = f6;
                    i5 = max;
                    z4 = z5;
                } else {
                    TiledMapTile tile = cell.getTile();
                    if (tile != null) {
                        boolean flipHorizontally = cell.getFlipHorizontally();
                        boolean flipVertically = cell.getFlipVertically();
                        int rotation = cell.getRotation();
                        TextureRegion textureRegion = tile.getTextureRegion();
                        float offsetX = f7 + (tile.getOffsetX() * this.unitScale);
                        float offsetY = (tile.getOffsetY() * this.unitScale) + f5;
                        i4 = min;
                        float regionWidth = offsetX + (textureRegion.getRegionWidth() * this.unitScale);
                        f4 = f6;
                        float regionHeight = (textureRegion.getRegionHeight() * this.unitScale) + offsetY;
                        float u2 = textureRegion.getU();
                        float v22 = textureRegion.getV2();
                        float u22 = textureRegion.getU2();
                        float v4 = textureRegion.getV();
                        fArr[0] = offsetX;
                        i5 = max;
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
                        this.batch.draw(textureRegion.getTexture(), fArr, 0, 20);
                    } else {
                        i4 = min;
                        f4 = f6;
                        i5 = max;
                        z4 = z5;
                    }
                    f7 += tileWidth;
                }
                i6++;
                tiledMapTileLayer2 = tiledMapTileLayer;
                z5 = z4;
                min = i4;
                f6 = f4;
                max = i5;
            }
            f5 -= tileHeight;
            min2--;
            tiledMapTileLayer2 = tiledMapTileLayer;
            max = max;
        }
    }
}
