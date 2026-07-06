package com.badlogic.gdx.maps;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.reflect.ClassReflection;
import java.util.Iterator;

/* loaded from: classes.dex */
public class MapLayers implements Iterable<MapLayer> {
    private Array<MapLayer> layers = new Array<>();

    public void add(MapLayer mapLayer) {
        this.layers.add(mapLayer);
    }

    public MapLayer get(int i4) {
        return this.layers.get(i4);
    }

    public MapLayer get(String str) {
        int i4 = this.layers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            MapLayer mapLayer = this.layers.get(i5);
            if (str.equals(mapLayer.getName())) {
                return mapLayer;
            }
        }
        return null;
    }

    public <T extends MapLayer> Array<T> getByType(Class<T> cls) {
        return getByType(cls, new Array<>());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends MapLayer> Array<T> getByType(Class<T> cls, Array<T> array) {
        array.clear();
        int i4 = this.layers.size;
        for (int i5 = 0; i5 < i4; i5++) {
            MapLayer mapLayer = this.layers.get(i5);
            if (ClassReflection.isInstance(cls, mapLayer)) {
                array.add(mapLayer);
            }
        }
        return array;
    }

    public int getCount() {
        return this.layers.size;
    }

    public int getIndex(MapLayer mapLayer) {
        return this.layers.indexOf(mapLayer, true);
    }

    public int getIndex(String str) {
        return getIndex(get(str));
    }

    @Override // java.lang.Iterable
    public Iterator<MapLayer> iterator() {
        return this.layers.iterator();
    }

    public void remove(int i4) {
        this.layers.removeIndex(i4);
    }

    public void remove(MapLayer mapLayer) {
        this.layers.removeValue(mapLayer, true);
    }

    public int size() {
        return this.layers.size;
    }
}
