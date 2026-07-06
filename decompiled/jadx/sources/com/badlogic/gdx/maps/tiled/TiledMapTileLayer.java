package com.badlogic.gdx.maps.tiled;

import com.badlogic.gdx.maps.MapLayer;
import java.lang.reflect.Array;

/* loaded from: classes.dex */
public class TiledMapTileLayer extends MapLayer {
    private Cell[][] cells;
    private int height;
    private int tileHeight;
    private int tileWidth;
    private int width;

    /* loaded from: classes.dex */
    public static class Cell {
        public static final int ROTATE_0 = 0;
        public static final int ROTATE_180 = 2;
        public static final int ROTATE_270 = 3;
        public static final int ROTATE_90 = 1;
        private boolean flipHorizontally;
        private boolean flipVertically;
        private int rotation;
        private TiledMapTile tile;

        public boolean getFlipHorizontally() {
            return this.flipHorizontally;
        }

        public boolean getFlipVertically() {
            return this.flipVertically;
        }

        public int getRotation() {
            return this.rotation;
        }

        public TiledMapTile getTile() {
            return this.tile;
        }

        public Cell setFlipHorizontally(boolean z4) {
            this.flipHorizontally = z4;
            return this;
        }

        public Cell setFlipVertically(boolean z4) {
            this.flipVertically = z4;
            return this;
        }

        public Cell setRotation(int i4) {
            this.rotation = i4;
            return this;
        }

        public Cell setTile(TiledMapTile tiledMapTile) {
            this.tile = tiledMapTile;
            return this;
        }
    }

    public TiledMapTileLayer(int i4, int i5, int i6, int i7) {
        this.width = i4;
        this.height = i5;
        this.tileWidth = i6;
        this.tileHeight = i7;
        this.cells = (Cell[][]) Array.newInstance((Class<?>) Cell.class, i4, i5);
    }

    public Cell getCell(int i4, int i5) {
        if (i4 < 0 || i4 >= this.width || i5 < 0 || i5 >= this.height) {
            return null;
        }
        return this.cells[i4][i5];
    }

    public int getHeight() {
        return this.height;
    }

    public int getTileHeight() {
        return this.tileHeight;
    }

    public int getTileWidth() {
        return this.tileWidth;
    }

    public int getWidth() {
        return this.width;
    }

    public void setCell(int i4, int i5, Cell cell) {
        if (i4 < 0 || i4 >= this.width || i5 < 0 || i5 >= this.height) {
            return;
        }
        this.cells[i4][i5] = cell;
    }
}
