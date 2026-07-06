package com.badlogic.gdx.maps.tiled;

import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.utils.IntMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public class TiledMapTileSet implements Iterable<TiledMapTile> {
    private String name;
    private IntMap<TiledMapTile> tiles = new IntMap<>();
    private MapProperties properties = new MapProperties();

    public String getName() {
        return this.name;
    }

    public MapProperties getProperties() {
        return this.properties;
    }

    public TiledMapTile getTile(int i4) {
        return this.tiles.get(i4);
    }

    @Override // java.lang.Iterable
    public Iterator<TiledMapTile> iterator() {
        return this.tiles.values().iterator();
    }

    public void putTile(int i4, TiledMapTile tiledMapTile) {
        this.tiles.put(i4, tiledMapTile);
    }

    public void removeTile(int i4) {
        this.tiles.remove(i4);
    }

    public void setName(String str) {
        this.name = str;
    }

    public int size() {
        return this.tiles.size;
    }
}
