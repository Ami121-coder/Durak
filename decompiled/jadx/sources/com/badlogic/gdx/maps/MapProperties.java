package com.badlogic.gdx.maps;

import com.badlogic.gdx.utils.ObjectMap;
import com.google.android.play.core.common.Application;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public class MapProperties {
    private ObjectMap<String, Object> properties = new ObjectMap<>();

    public void clear() {
        this.properties.clear();
    }

    public boolean containsKey(String str) {
        return this.properties.containsKey(str);
    }

    public boolean equals(Object obj) {
        if (obj instanceof MapProperties) {
            return Objects.equals(this.properties, ((MapProperties) obj).properties);
        }
        return false;
    }

    public Object get(String str) {
        return this.properties.get(str);
    }

    public <T> T get(String str, Class<T> cls) {
        return (T) get(str);
    }

    public <T> T get(String str, T t4, Class<T> cls) {
        T t5 = (T) get(str);
        return t5 == null ? t4 : t5;
    }

    public Iterator<String> getKeys() {
        return this.properties.keys();
    }

    public Iterator<Object> getValues() {
        return this.properties.values();
    }

    public int hashCode() {
        return this.properties.hashCode();
    }

    public void put(String str, Object obj) {
        this.properties.put(str, obj);
    }

    public void putAll(MapProperties mapProperties) {
        this.properties.putAll(mapProperties.properties);
    }

    public void remove(String str) {
        this.properties.remove(str);
    }

    public String toString() {
        return Application.s("\u09d4") + this.properties + '}';
    }
}
