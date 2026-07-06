package com.badlogic.gdx.maps.tiled;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.loaders.FileHandleResolver;
import com.badlogic.gdx.assets.loaders.TextureLoader;
import com.badlogic.gdx.assets.loaders.resolvers.InternalFileHandleResolver;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.ImageResolver;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.BaseTiledMapLoader;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.ObjectMap;
import com.google.android.play.core.common.Application;
import java.util.Iterator;

/* loaded from: classes.dex */
public class TmjMapLoader extends BaseTmjMapLoader<BaseTiledMapLoader.Parameters> {

    /* loaded from: classes.dex */
    public static class Parameters extends BaseTiledMapLoader.Parameters {
    }

    public TmjMapLoader() {
        super(new InternalFileHandleResolver());
    }

    public TmjMapLoader(FileHandleResolver fileHandleResolver) {
        super(fileHandleResolver);
    }

    private void collectImageLayerFileHandles(JsonValue jsonValue, FileHandle fileHandle, Array<FileHandle> array) {
        if (jsonValue == null) {
            return;
        }
        Iterator<JsonValue> iterator2 = jsonValue.iterator2();
        while (iterator2.hasNext()) {
            JsonValue next = iterator2.next();
            String string = next.getString(Application.s("ૃ"), "");
            if (string.equals(Application.s("ૄ"))) {
                String string2 = next.getString(Application.s("ૅ"), null);
                if (string2 != null) {
                    array.add(BaseTiledMapLoader.getRelativeFileHandle(fileHandle, string2));
                }
            } else if (string.equals(Application.s("\u0ac6"))) {
                collectImageLayerFileHandles(next.get(Application.s("ે")), fileHandle, array);
            }
        }
    }

    @Override // com.badlogic.gdx.maps.tiled.BaseTmjMapLoader
    protected void addStaticTiles(FileHandle fileHandle, ImageResolver imageResolver, TiledMapTileSet tiledMapTileSet, JsonValue jsonValue, JsonValue jsonValue2, String str, int i4, int i5, int i6, int i7, int i8, String str2, int i9, int i10, String str3, int i11, int i12, FileHandle fileHandle2) {
        MapProperties properties = tiledMapTileSet.getProperties();
        if (fileHandle2 == null) {
            Iterator<JsonValue> iterator2 = jsonValue2.iterator2();
            FileHandle fileHandle3 = fileHandle2;
            while (iterator2.hasNext()) {
                JsonValue next = iterator2.next();
                String s4 = Application.s("ૅ");
                if (next.has(s4)) {
                    String string = next.getString(s4);
                    fileHandle3 = str2 != null ? BaseTiledMapLoader.getRelativeFileHandle(BaseTiledMapLoader.getRelativeFileHandle(fileHandle, str2), string) : BaseTiledMapLoader.getRelativeFileHandle(fileHandle, string);
                }
                addStaticTiledMapTile(tiledMapTileSet, imageResolver.getImage(fileHandle3.path()), i4 + next.getInt(Application.s("\u0acf")), i9, i10);
            }
            return;
        }
        TextureRegion image = imageResolver.getImage(fileHandle2.path());
        properties.put(Application.s("ૈ"), str3);
        properties.put(Application.s("ૉ"), Integer.valueOf(i11));
        properties.put(Application.s("\u0aca"), Integer.valueOf(i12));
        properties.put(Application.s("ો"), Integer.valueOf(i5));
        properties.put(Application.s("ૌ"), Integer.valueOf(i6));
        properties.put(Application.s("્"), Integer.valueOf(i8));
        properties.put(Application.s("\u0ace"), Integer.valueOf(i7));
        int regionWidth = image.getRegionWidth() - i5;
        int regionHeight = image.getRegionHeight() - i6;
        int i13 = i4;
        int i14 = i8;
        while (i14 <= regionHeight) {
            int i15 = i8;
            while (i15 <= regionWidth) {
                addStaticTiledMapTile(tiledMapTileSet, new TextureRegion(image, i15, i14, i5, i6), i13, i9, i10);
                i15 += i5 + i7;
                i13++;
            }
            i14 += i6 + i7;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.badlogic.gdx.maps.tiled.BaseTiledMapLoader
    public Array<AssetDescriptor> getDependencyAssetDescriptors(FileHandle fileHandle, TextureLoader.TextureParameter textureParameter) {
        Array<AssetDescriptor> array = new Array<>();
        Array.ArrayIterator<FileHandle> it = getDependencyFileHandles(fileHandle).iterator();
        while (it.hasNext()) {
            array.add(new AssetDescriptor(it.next(), Texture.class, textureParameter));
        }
        return array;
    }

    protected Array<FileHandle> getDependencyFileHandles(FileHandle fileHandle) {
        Array<FileHandle> array = new Array<>();
        Iterator<JsonValue> iterator2 = this.root.get(Application.s("ૐ")).iterator2();
        while (iterator2.hasNext()) {
            getTileSetDependencyFileHandle(array, fileHandle, iterator2.next());
        }
        collectImageLayerFileHandles(this.root.get(Application.s("ે")), fileHandle, array);
        return array;
    }

    protected Array<FileHandle> getTileSetDependencyFileHandle(FileHandle fileHandle, JsonValue jsonValue) {
        return getTileSetDependencyFileHandle(new Array<>(), fileHandle, jsonValue);
    }

    protected Array<FileHandle> getTileSetDependencyFileHandle(Array<FileHandle> array, FileHandle fileHandle, JsonValue jsonValue) {
        String string = jsonValue.getString(Application.s("\u0ad1"), null);
        String s4 = Application.s("ૅ");
        if (string != null) {
            FileHandle relativeFileHandle = BaseTiledMapLoader.getRelativeFileHandle(fileHandle, string);
            JsonValue parse = this.json.parse(relativeFileHandle);
            if (parse.has(s4)) {
                array.add(BaseTiledMapLoader.getRelativeFileHandle(relativeFileHandle, parse.getString(s4)));
            } else {
                Iterator<JsonValue> iterator2 = parse.get(Application.s("\u0ad2")).iterator2();
                while (iterator2.hasNext()) {
                    array.add(BaseTiledMapLoader.getRelativeFileHandle(relativeFileHandle, iterator2.next().getString(s4)));
                }
            }
        } else if (jsonValue.has(s4)) {
            array.add(BaseTiledMapLoader.getRelativeFileHandle(fileHandle, jsonValue.getString(s4)));
        } else {
            JsonValue jsonValue2 = jsonValue.get(Application.s("\u0ad3"));
            if (jsonValue2 != null) {
                Iterator<JsonValue> iterator22 = jsonValue2.iterator2();
                while (iterator22.hasNext()) {
                    array.add(BaseTiledMapLoader.getRelativeFileHandle(fileHandle, iterator22.next().getString(s4)));
                }
            }
        }
        return array;
    }

    public TiledMap load(String str) {
        return load(str, new Parameters());
    }

    public TiledMap load(String str, Parameters parameters) {
        FileHandle resolve = resolve(str);
        this.root = this.json.parse(resolve);
        ObjectMap objectMap = new ObjectMap();
        Array.ArrayIterator<FileHandle> it = getDependencyFileHandles(resolve).iterator();
        while (it.hasNext()) {
            FileHandle next = it.next();
            Texture texture = new Texture(next, parameters.generateMipMaps);
            texture.setFilter(parameters.textureMinFilter, parameters.textureMagFilter);
            objectMap.put(next.path(), texture);
        }
        TiledMap loadTiledMap = loadTiledMap(resolve, parameters, new ImageResolver.DirectImageResolver(objectMap));
        loadTiledMap.setOwnedResources(objectMap.values().toArray());
        return loadTiledMap;
    }

    @Override // com.badlogic.gdx.assets.loaders.AsynchronousAssetLoader
    public void loadAsync(AssetManager assetManager, String str, FileHandle fileHandle, BaseTiledMapLoader.Parameters parameters) {
        this.map = loadTiledMap(fileHandle, parameters, new ImageResolver.AssetManagerImageResolver(assetManager));
    }

    @Override // com.badlogic.gdx.assets.loaders.AsynchronousAssetLoader
    public TiledMap loadSync(AssetManager assetManager, String str, FileHandle fileHandle, BaseTiledMapLoader.Parameters parameters) {
        return this.map;
    }
}
