package com.badlogic.gdx.maps;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.reflect.ClassReflection;
import java.util.Iterator;

/* loaded from: classes.dex */
public class MapObjects implements Iterable<MapObject> {
    private Array<MapObject> objects = new Array<>();

    public void add(MapObject mapObject) {
        this.objects.add(mapObject);
    }

    public MapObject get(int i4) {
        return this.objects.get(i4);
    }

    public MapObject get(String str) {
        int i4 = this.objects.size;
        for (int i5 = 0; i5 < i4; i5++) {
            MapObject mapObject = this.objects.get(i5);
            if (str.equals(mapObject.getName())) {
                return mapObject;
            }
        }
        return null;
    }

    public <T extends MapObject> Array<T> getByType(Class<T> cls) {
        return getByType(cls, new Array<>());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T extends MapObject> Array<T> getByType(Class<T> cls, Array<T> array) {
        array.clear();
        int i4 = this.objects.size;
        for (int i5 = 0; i5 < i4; i5++) {
            MapObject mapObject = this.objects.get(i5);
            if (ClassReflection.isInstance(cls, mapObject)) {
                array.add(mapObject);
            }
        }
        return array;
    }

    public int getCount() {
        return this.objects.size;
    }

    public int getIndex(MapObject mapObject) {
        return this.objects.indexOf(mapObject, true);
    }

    public int getIndex(String str) {
        return getIndex(get(str));
    }

    @Override // java.lang.Iterable
    public Iterator<MapObject> iterator() {
        return this.objects.iterator();
    }

    public void remove(int i4) {
        this.objects.removeIndex(i4);
    }

    public void remove(MapObject mapObject) {
        this.objects.removeValue(mapObject, true);
    }
}
