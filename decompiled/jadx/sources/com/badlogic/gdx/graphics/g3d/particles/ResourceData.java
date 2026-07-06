package com.badlogic.gdx.graphics.g3d.particles;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.IntArray;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.reflect.ClassReflection;
import com.badlogic.gdx.utils.reflect.ReflectionException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ResourceData<T> implements Json.Serializable {
    private int currentLoadIndex;
    private Array<SaveData> data;
    public T resource;
    Array<AssetData> sharedAssets;
    private ObjectMap<String, SaveData> uniqueData;

    /* loaded from: classes.dex */
    public static class AssetData<T> implements Json.Serializable {
        public String filename;
        public Class<T> type;

        public AssetData() {
        }

        public AssetData(String str, Class<T> cls) {
            this.filename = str;
            this.type = cls;
        }

        @Override // com.badlogic.gdx.utils.Json.Serializable
        public void read(Json json, JsonValue jsonValue) {
            this.filename = (String) json.readValue(Application.s("ࠥ"), String.class, jsonValue);
            String str = (String) json.readValue(Application.s("ࠦ"), String.class, jsonValue);
            try {
                this.type = ClassReflection.forName(str);
            } catch (ReflectionException e4) {
                throw new GdxRuntimeException(Application.s("ࠧ") + str, e4);
            }
        }

        @Override // com.badlogic.gdx.utils.Json.Serializable
        public void write(Json json) {
            json.writeValue(Application.s("ࠥ"), this.filename);
            json.writeValue(Application.s("ࠦ"), this.type.getName());
        }
    }

    /* loaded from: classes.dex */
    public interface Configurable<T> {
        void load(AssetManager assetManager, ResourceData<T> resourceData);

        void save(AssetManager assetManager, ResourceData<T> resourceData);
    }

    /* loaded from: classes.dex */
    public static class SaveData implements Json.Serializable {
        protected ResourceData resources;
        ObjectMap<String, Object> data = new ObjectMap<>();
        IntArray assets = new IntArray();
        private int loadIndex = 0;

        public SaveData() {
        }

        public SaveData(ResourceData resourceData) {
            this.resources = resourceData;
        }

        public <K> K load(String str) {
            return (K) this.data.get(str);
        }

        public AssetDescriptor loadAsset() {
            int i4 = this.loadIndex;
            IntArray intArray = this.assets;
            if (i4 == intArray.size) {
                return null;
            }
            Array<AssetData> array = this.resources.sharedAssets;
            this.loadIndex = i4 + 1;
            AssetData assetData = array.get(intArray.get(i4));
            return new AssetDescriptor(assetData.filename, assetData.type);
        }

        @Override // com.badlogic.gdx.utils.Json.Serializable
        public void read(Json json, JsonValue jsonValue) {
            this.data = (ObjectMap) json.readValue(Application.s("ࠨ"), ObjectMap.class, jsonValue);
            this.assets.addAll((int[]) json.readValue(Application.s("ࠩ"), int[].class, jsonValue));
        }

        public void save(String str, Object obj) {
            this.data.put(str, obj);
        }

        public <K> void saveAsset(String str, Class<K> cls) {
            int assetData = this.resources.getAssetData(str, cls);
            if (assetData == -1) {
                this.resources.sharedAssets.add(new AssetData(str, cls));
                assetData = this.resources.sharedAssets.size - 1;
            }
            this.assets.add(assetData);
        }

        @Override // com.badlogic.gdx.utils.Json.Serializable
        public void write(Json json) {
            json.writeValue(Application.s("ࠨ"), this.data, ObjectMap.class);
            json.writeValue(Application.s("ࠩ"), this.assets.toArray(), int[].class);
        }
    }

    public ResourceData() {
        this.uniqueData = new ObjectMap<>();
        this.data = new Array<>(true, 3, SaveData.class);
        this.sharedAssets = new Array<>();
        this.currentLoadIndex = 0;
    }

    public ResourceData(T t4) {
        this();
        this.resource = t4;
    }

    public SaveData createSaveData() {
        SaveData saveData = new SaveData(this);
        this.data.add(saveData);
        return saveData;
    }

    public SaveData createSaveData(String str) {
        SaveData saveData = new SaveData(this);
        if (this.uniqueData.containsKey(str)) {
            throw new RuntimeException(Application.s("ࠪ"));
        }
        this.uniqueData.put(str, saveData);
        return saveData;
    }

    <K> int getAssetData(String str, Class<K> cls) {
        Array.ArrayIterator<AssetData> it = this.sharedAssets.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            AssetData next = it.next();
            if (next.filename.equals(str) && next.type.equals(cls)) {
                return i4;
            }
            i4++;
        }
        return -1;
    }

    public Array<AssetDescriptor> getAssetDescriptors() {
        Array<AssetDescriptor> array = new Array<>();
        Array.ArrayIterator<AssetData> it = this.sharedAssets.iterator();
        while (it.hasNext()) {
            AssetData next = it.next();
            array.add(new AssetDescriptor(next.filename, next.type));
        }
        return array;
    }

    public Array<AssetData> getAssets() {
        return this.sharedAssets;
    }

    public SaveData getSaveData() {
        Array<SaveData> array = this.data;
        int i4 = this.currentLoadIndex;
        this.currentLoadIndex = i4 + 1;
        return array.get(i4);
    }

    public SaveData getSaveData(String str) {
        return this.uniqueData.get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.badlogic.gdx.utils.Json.Serializable
    public void read(Json json, JsonValue jsonValue) {
        ObjectMap<String, SaveData> objectMap = (ObjectMap) json.readValue(Application.s("ࠫ"), ObjectMap.class, jsonValue);
        this.uniqueData = objectMap;
        ObjectMap.Entries<String, SaveData> it = objectMap.entries().iterator();
        while (it.hasNext()) {
            ((SaveData) it.next().value).resources = this;
        }
        Array<SaveData> array = (Array) json.readValue(Application.s("ࠬ"), (Class) Array.class, SaveData.class, jsonValue);
        this.data = array;
        Array.ArrayIterator<SaveData> it2 = array.iterator();
        while (it2.hasNext()) {
            it2.next().resources = this;
        }
        this.sharedAssets.addAll((Array<? extends AssetData>) json.readValue(Application.s("࠭"), (Class) Array.class, AssetData.class, jsonValue));
        this.resource = (T) json.readValue(Application.s("\u082e"), (Class) null, jsonValue);
    }

    @Override // com.badlogic.gdx.utils.Json.Serializable
    public void write(Json json) {
        json.writeValue(Application.s("ࠫ"), this.uniqueData, ObjectMap.class);
        json.writeValue(Application.s("ࠬ"), this.data, Array.class, SaveData.class);
        json.writeValue(Application.s("࠭"), this.sharedAssets.toArray(AssetData.class), AssetData[].class);
        json.writeValue(Application.s("\u082e"), this.resource, (Class) null);
    }
}
