package com.badlogic.gdx.maps.tiled.renderers;

import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.TiledMap;
import com.badlogic.gdx.maps.tiled.TiledMapImageLayer;
import com.badlogic.gdx.maps.tiled.TiledMapTile;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.tiles.AnimatedTiledMapTile;
import com.badlogic.gdx.math.Rectangle;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class HexagonalTiledMapRenderer extends BatchTiledMapRenderer {
    private float hexSideLength;
    private boolean staggerAxisX;
    private boolean staggerIndexEven;

    public HexagonalTiledMapRenderer(TiledMap tiledMap) {
        super(tiledMap);
        this.staggerAxisX = true;
        this.staggerIndexEven = false;
        this.hexSideLength = 0.0f;
        init(tiledMap);
    }

    public HexagonalTiledMapRenderer(TiledMap tiledMap, float f4) {
        super(tiledMap, f4);
        this.staggerAxisX = true;
        this.staggerIndexEven = false;
        this.hexSideLength = 0.0f;
        init(tiledMap);
    }

    public HexagonalTiledMapRenderer(TiledMap tiledMap, float f4, Batch batch) {
        super(tiledMap, f4, batch);
        this.staggerAxisX = true;
        this.staggerIndexEven = false;
        this.hexSideLength = 0.0f;
        init(tiledMap);
    }

    public HexagonalTiledMapRenderer(TiledMap tiledMap, Batch batch) {
        super(tiledMap, batch);
        this.staggerAxisX = true;
        this.staggerIndexEven = false;
        this.hexSideLength = 0.0f;
        init(tiledMap);
    }

    private void init(TiledMap tiledMap) {
        String str = (String) tiledMap.getProperties().get(Application.s("ૡ"), String.class);
        if (str != null) {
            if (str.equals(Application.s("ૢ"))) {
                this.staggerAxisX = true;
            } else {
                this.staggerAxisX = false;
            }
        }
        String str2 = (String) tiledMap.getProperties().get(Application.s("ૣ"), String.class);
        if (str2 != null) {
            if (str2.equals(Application.s("\u0ae4"))) {
                this.staggerIndexEven = true;
            } else {
                this.staggerIndexEven = false;
            }
        }
        if (!this.staggerAxisX && ((Integer) tiledMap.getProperties().get(Application.s("\u0ae5"), Integer.class)).intValue() % 2 == 0) {
            this.staggerIndexEven = !this.staggerIndexEven;
        }
        if (((Integer) tiledMap.getProperties().get(Application.s("૦"), Integer.class)) != null) {
            this.hexSideLength = r0.intValue();
            return;
        }
        if (this.staggerAxisX) {
            if (((Integer) tiledMap.getProperties().get(Application.s("૧"), Integer.class)) != null) {
                this.hexSideLength = r0.intValue() * 0.5f;
                return;
            } else {
                this.hexSideLength = ((TiledMapTileLayer) tiledMap.getLayers().get(0)).getTileWidth() * 0.5f;
                return;
            }
        }
        if (((Integer) tiledMap.getProperties().get(Application.s("૨"), Integer.class)) != null) {
            this.hexSideLength = r0.intValue() * 0.5f;
        } else {
            this.hexSideLength = ((TiledMapTileLayer) tiledMap.getLayers().get(0)).getTileHeight() * 0.5f;
        }
    }

    private void renderCell(TiledMapTileLayer.Cell cell, float f4, float f5, float f6) {
        TiledMapTile tile;
        if (cell == null || (tile = cell.getTile()) == null || (tile instanceof AnimatedTiledMapTile)) {
            return;
        }
        boolean flipHorizontally = cell.getFlipHorizontally();
        boolean flipVertically = cell.getFlipVertically();
        int rotation = cell.getRotation();
        TextureRegion textureRegion = tile.getTextureRegion();
        float offsetX = f4 + (tile.getOffsetX() * this.unitScale);
        float offsetY = f5 + (tile.getOffsetY() * this.unitScale);
        float regionWidth = (textureRegion.getRegionWidth() * this.unitScale) + offsetX;
        float regionHeight = (textureRegion.getRegionHeight() * this.unitScale) + offsetY;
        float u2 = textureRegion.getU();
        float v22 = textureRegion.getV2();
        float u22 = textureRegion.getU2();
        float v4 = textureRegion.getV();
        float[] fArr = this.vertices;
        fArr[0] = offsetX;
        fArr[1] = offsetY;
        fArr[2] = f6;
        fArr[3] = u2;
        fArr[4] = v22;
        fArr[5] = offsetX;
        fArr[6] = regionHeight;
        fArr[7] = f6;
        fArr[8] = u2;
        fArr[9] = v4;
        fArr[10] = regionWidth;
        fArr[11] = regionHeight;
        fArr[12] = f6;
        fArr[13] = u22;
        fArr[14] = v4;
        fArr[15] = regionWidth;
        fArr[16] = offsetY;
        fArr[17] = f6;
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
        if (rotation == 2) {
            float f7 = fArr[3];
            fArr[3] = fArr[13];
            fArr[13] = f7;
            float f8 = fArr[8];
            fArr[8] = fArr[18];
            fArr[18] = f8;
            float f9 = fArr[4];
            fArr[4] = fArr[14];
            fArr[14] = f9;
            float f10 = fArr[9];
            fArr[9] = fArr[19];
            fArr[19] = f10;
        }
        this.batch.draw(textureRegion.getTexture(), this.vertices, 0, 20);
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
        int intValue = ((Integer) getMap().getProperties().get(Application.s("૨"), Integer.class)).intValue();
        int intValue2 = ((Integer) getMap().getProperties().get(Application.s("\u0ae5"), Integer.class)).intValue();
        float f11 = this.hexSideLength;
        float f12 = intValue2 * intValue;
        float f13 = this.unitScale;
        float f14 = f12 * f13;
        float f15 = ((f12 * 0.75f) + (f11 * 0.5f)) * f13;
        float f16 = intValue * f13 * 0.5f;
        if (!this.staggerAxisX) {
            f16 = -(f14 - f15);
        }
        float x4 = tiledMapImageLayer.getX();
        float y4 = tiledMapImageLayer.getY();
        float parallaxX = (x4 * this.unitScale) - (this.viewBounds.f8836x * (tiledMapImageLayer.getParallaxX() - 1.0f));
        float parallaxY = ((y4 * this.unitScale) - (this.viewBounds.f8837y * (tiledMapImageLayer.getParallaxY() - 1.0f))) + f16;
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
        float f17 = rectangle.f8836x;
        float f18 = rectangle.f8837y;
        Rectangle rectangle2 = this.imageBounds;
        float f19 = f17 - (f17 % rectangle2.width);
        float f20 = f18 - (f18 % rectangle2.height);
        int i6 = 0;
        while (i6 <= ceil) {
            int i7 = i5;
            while (i7 <= ceil2) {
                if (tiledMapImageLayer.isRepeatX()) {
                    float f21 = this.imageBounds.width;
                    f5 = ((i6 - 2) * f21) + f19 + (parallaxX % f21);
                    f4 = f21 + f5;
                } else {
                    f4 = regionWidth;
                    f5 = parallaxX;
                }
                if (tiledMapImageLayer.isRepeatY()) {
                    f6 = regionWidth;
                    f7 = parallaxX;
                    float f22 = this.imageBounds.height;
                    f8 = ((i7 - 2) * f22) + f20 + (parallaxY % f22);
                    f10 = f22 + f8;
                    f9 = parallaxY;
                } else {
                    f6 = regionWidth;
                    f7 = parallaxX;
                    f8 = parallaxY;
                    f9 = f8;
                    f10 = regionHeight;
                }
                float f23 = regionHeight;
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
                regionHeight = f23;
                ceil = i8;
            }
            i6++;
            i5 = i5;
            regionWidth = regionWidth;
            parallaxX = parallaxX;
            parallaxY = parallaxY;
        }
    }

    @Override // com.badlogic.gdx.maps.tiled.TiledMapRenderer
    public void renderTileLayer(TiledMapTileLayer tiledMapTileLayer) {
        TiledMapTileLayer tiledMapTileLayer2 = tiledMapTileLayer;
        float tileLayerColor = getTileLayerColor(tiledMapTileLayer2, this.batch.getColor());
        int width = tiledMapTileLayer.getWidth();
        int height = tiledMapTileLayer.getHeight();
        float tileWidth = tiledMapTileLayer.getTileWidth() * this.unitScale;
        float tileHeight = tiledMapTileLayer.getTileHeight() * this.unitScale;
        float renderOffsetX = (tiledMapTileLayer.getRenderOffsetX() * this.unitScale) - (this.viewBounds.f8836x * (tiledMapTileLayer.getParallaxX() - 1.0f));
        float parallaxY = ((-tiledMapTileLayer.getRenderOffsetY()) * this.unitScale) - (this.viewBounds.f8837y * (tiledMapTileLayer.getParallaxY() - 1.0f));
        float f4 = this.hexSideLength * this.unitScale;
        boolean z4 = true;
        if (!this.staggerAxisX) {
            float f5 = (tileHeight - f4) / 2.0f;
            float f6 = (tileHeight + f4) / 2.0f;
            float f7 = 0.5f * tileWidth;
            int max = Math.max(0, (int) (((this.viewBounds.f8837y - f5) - renderOffsetX) / f6));
            Rectangle rectangle = this.viewBounds;
            int min = Math.min(height, (int) ((((rectangle.f8837y + rectangle.height) + f6) - renderOffsetX) / f6));
            boolean z5 = false;
            int max2 = Math.max(0, (int) (((this.viewBounds.f8836x - f7) - parallaxY) / tileWidth));
            Rectangle rectangle2 = this.viewBounds;
            int min2 = Math.min(width, (int) ((((rectangle2.f8836x + rectangle2.width) + tileWidth) - parallaxY) / tileWidth));
            int i4 = min - 1;
            while (i4 >= max) {
                float f8 = (i4 % 2 == 0 ? z4 : z5) == this.staggerIndexEven ? f7 : 0.0f;
                int i5 = max2;
                while (i5 < min2) {
                    renderCell(tiledMapTileLayer2.getCell(i5, i4), (i5 * tileWidth) + f8 + renderOffsetX, (i4 * f6) + parallaxY, tileLayerColor);
                    i5++;
                    tiledMapTileLayer2 = tiledMapTileLayer;
                }
                i4--;
                tiledMapTileLayer2 = tiledMapTileLayer;
                z5 = false;
                z4 = true;
            }
            return;
        }
        float f9 = (tileWidth - f4) / 2.0f;
        float f10 = (tileWidth + f4) / 2.0f;
        float f11 = 0.5f * tileHeight;
        int max3 = Math.max(0, (int) (((this.viewBounds.f8837y - f11) - renderOffsetX) / tileHeight));
        Rectangle rectangle3 = this.viewBounds;
        int min3 = Math.min(height, (int) ((((rectangle3.f8837y + rectangle3.height) + tileHeight) - renderOffsetX) / tileHeight));
        int max4 = Math.max(0, (int) (((this.viewBounds.f8836x - f9) - parallaxY) / f10));
        Rectangle rectangle4 = this.viewBounds;
        int min4 = Math.min(width, (int) ((((rectangle4.f8836x + rectangle4.width) + f10) - parallaxY) / f10));
        boolean z6 = this.staggerIndexEven;
        int i6 = max4 % 2;
        int i7 = z6 == (i6 == 0) ? max4 + 1 : max4;
        if (z6 != (i6 == 0)) {
            max4++;
        }
        int i8 = min3 - 1;
        while (i8 >= max3) {
            int i9 = i7;
            while (i9 < min4) {
                renderCell(tiledMapTileLayer2.getCell(i9, i8), (i9 * f10) + renderOffsetX, (i8 * tileHeight) + f11 + parallaxY, tileLayerColor);
                i9 += 2;
                max3 = max3;
            }
            int i10 = max3;
            for (int i11 = max4; i11 < min4; i11 += 2) {
                renderCell(tiledMapTileLayer2.getCell(i11, i8), (i11 * f10) + renderOffsetX, (i8 * tileHeight) + parallaxY, tileLayerColor);
            }
            i8--;
            max3 = i10;
        }
    }
}
