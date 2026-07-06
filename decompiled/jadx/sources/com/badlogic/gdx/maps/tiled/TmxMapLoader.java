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
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.XmlReader;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class TmxMapLoader extends BaseTmxMapLoader<Parameters> {

    /* loaded from: classes.dex */
    public static class Parameters extends BaseTiledMapLoader.Parameters {
    }

    public TmxMapLoader() {
        super(new InternalFileHandleResolver());
    }

    public TmxMapLoader(FileHandleResolver fileHandleResolver) {
        super(fileHandleResolver);
    }

    @Override // com.badlogic.gdx.maps.tiled.BaseTmxMapLoader
    protected void addStaticTiles(FileHandle fileHandle, ImageResolver imageResolver, TiledMapTileSet tiledMapTileSet, XmlReader.Element element, Array<XmlReader.Element> array, String str, int i4, int i5, int i6, int i7, int i8, String str2, int i9, int i10, String str3, int i11, int i12, FileHandle fileHandle2) {
        MapProperties properties = tiledMapTileSet.getProperties();
        if (fileHandle2 == null) {
            Array.ArrayIterator<XmlReader.Element> it = array.iterator();
            FileHandle fileHandle3 = fileHandle2;
            while (it.hasNext()) {
                XmlReader.Element next = it.next();
                XmlReader.Element childByName = next.getChildByName(Application.s("\u0adb"));
                if (childByName != null) {
                    String attribute = childByName.getAttribute(Application.s("\u0adc"));
                    fileHandle3 = str2 != null ? BaseTiledMapLoader.getRelativeFileHandle(BaseTiledMapLoader.getRelativeFileHandle(fileHandle, str2), attribute) : BaseTiledMapLoader.getRelativeFileHandle(fileHandle, attribute);
                }
                addStaticTiledMapTile(tiledMapTileSet, imageResolver.getImage(fileHandle3.path()), i4 + next.getIntAttribute(Application.s("\u0add")), i9, i10);
            }
            return;
        }
        TextureRegion image = imageResolver.getImage(fileHandle2.path());
        properties.put(Application.s("\u0ad4"), str3);
        properties.put(Application.s("\u0ad5"), Integer.valueOf(i11));
        properties.put(Application.s("\u0ad6"), Integer.valueOf(i12));
        properties.put(Application.s("\u0ad7"), Integer.valueOf(i5));
        properties.put(Application.s("\u0ad8"), Integer.valueOf(i6));
        properties.put(Application.s("\u0ad9"), Integer.valueOf(i8));
        properties.put(Application.s("\u0ada"), Integer.valueOf(i7));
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
        Array.ArrayIterator<XmlReader.Element> it = this.root.getChildrenByNameRecursively(Application.s("\u0ade")).iterator();
        while (it.hasNext()) {
            getTileSetDependencyFileHandle(array, fileHandle, it.next());
        }
        Array.ArrayIterator<XmlReader.Element> it2 = this.root.getChildrenByNameRecursively(Application.s("\u0adf")).iterator();
        while (it2.hasNext()) {
            String attribute = it2.next().getChildByName(Application.s("\u0adb")).getAttribute(Application.s("\u0adc"), null);
            if (attribute != null) {
                array.add(BaseTiledMapLoader.getRelativeFileHandle(fileHandle, attribute));
            }
        }
        return array;
    }

    protected Array<FileHandle> getTileSetDependencyFileHandle(FileHandle fileHandle, XmlReader.Element element) {
        return getTileSetDependencyFileHandle(new Array<>(), fileHandle, element);
    }

    protected Array<FileHandle> getTileSetDependencyFileHandle(Array<FileHandle> array, FileHandle fileHandle, XmlReader.Element element) {
        String s4 = Application.s("\u0adc");
        String attribute = element.getAttribute(s4, null);
        String s5 = Application.s("ૠ");
        String s6 = Application.s("\u0adb");
        if (attribute != null) {
            FileHandle relativeFileHandle = BaseTiledMapLoader.getRelativeFileHandle(fileHandle, attribute);
            XmlReader.Element parse = this.xml.parse(relativeFileHandle);
            if (parse.getChildByName(s6) != null) {
                array.add(BaseTiledMapLoader.getRelativeFileHandle(relativeFileHandle, parse.getChildByName(s6).getAttribute(s4)));
            } else {
                Array.ArrayIterator<XmlReader.Element> it = parse.getChildrenByName(s5).iterator();
                while (it.hasNext()) {
                    array.add(BaseTiledMapLoader.getRelativeFileHandle(relativeFileHandle, it.next().getChildByName(s6).getAttribute(s4)));
                }
            }
        } else if (element.getChildByName(s6) != null) {
            array.add(BaseTiledMapLoader.getRelativeFileHandle(fileHandle, element.getChildByName(s6).getAttribute(s4)));
        } else {
            Array.ArrayIterator<XmlReader.Element> it2 = element.getChildrenByName(s5).iterator();
            while (it2.hasNext()) {
                array.add(BaseTiledMapLoader.getRelativeFileHandle(fileHandle, it2.next().getChildByName(s6).getAttribute(s4)));
            }
        }
        return array;
    }

    public TiledMap load(String str) {
        return load(str, new Parameters());
    }

    public TiledMap load(String str, Parameters parameters) {
        FileHandle resolve = resolve(str);
        this.root = this.xml.parse(resolve);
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
    public void loadAsync(AssetManager assetManager, String str, FileHandle fileHandle, Parameters parameters) {
        this.map = loadTiledMap(fileHandle, parameters, new ImageResolver.AssetManagerImageResolver(assetManager));
    }

    @Override // com.badlogic.gdx.assets.loaders.AsynchronousAssetLoader
    public TiledMap loadSync(AssetManager assetManager, String str, FileHandle fileHandle, Parameters parameters) {
        return this.map;
    }
}
