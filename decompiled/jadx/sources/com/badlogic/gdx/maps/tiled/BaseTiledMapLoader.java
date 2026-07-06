package com.badlogic.gdx.maps.tiled;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.assets.AssetLoaderParameters;
import com.badlogic.gdx.assets.loaders.AsynchronousAssetLoader;
import com.badlogic.gdx.assets.loaders.FileHandleResolver;
import com.badlogic.gdx.assets.loaders.TextureLoader;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.ImageResolver;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.BaseTiledMapLoader.Parameters;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.IntMap;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.ObjectMap;
import com.google.android.play.core.common.Application;
import java.util.Iterator;
import java.util.StringTokenizer;

/* loaded from: classes.dex */
public abstract class BaseTiledMapLoader<P extends Parameters> extends AsynchronousAssetLoader<TiledMap, P> {
    protected static final int FLAG_FLIP_DIAGONALLY = 536870912;
    protected static final int FLAG_FLIP_HORIZONTALLY = Integer.MIN_VALUE;
    protected static final int FLAG_FLIP_VERTICALLY = 1073741824;
    protected static final int MASK_CLEAR = -536870912;
    protected boolean convertObjectToTileSpace;
    protected boolean flipY;
    protected IntMap<MapObject> idToObject;
    protected TiledMap map;
    protected int mapHeightInPixels;
    protected int mapTileHeight;
    protected int mapTileWidth;
    protected int mapWidthInPixels;
    protected ObjectMap<String, Array<ProjectClassMember>> projectClassInfo;
    protected Array<Runnable> runOnEndOfLoadTiled;

    /* loaded from: classes.dex */
    public static class Parameters extends AssetLoaderParameters<TiledMap> {
        public boolean convertObjectToTileSpace;
        public boolean flipY;
        public boolean generateMipMaps = false;
        public String projectFilePath;
        public Texture.TextureFilter textureMagFilter;
        public Texture.TextureFilter textureMinFilter;

        public Parameters() {
            Texture.TextureFilter textureFilter = Texture.TextureFilter.Nearest;
            this.textureMinFilter = textureFilter;
            this.textureMagFilter = textureFilter;
            this.convertObjectToTileSpace = false;
            this.flipY = true;
            this.projectFilePath = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class ProjectClassMember {
        public JsonValue defaultValue;
        public String name;
        public String propertyType;
        public String type;

        protected ProjectClassMember() {
        }

        public String toString() {
            return Application.s("\u0a4f") + this.name + Application.s("\u0a50") + this.type + Application.s("ੑ") + this.propertyType + Application.s("\u0a52") + this.defaultValue + Application.s("\u0a53");
        }
    }

    public BaseTiledMapLoader(FileHandleResolver fileHandleResolver) {
        super(fileHandleResolver);
        this.flipY = true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static FileHandle getRelativeFileHandle(FileHandle fileHandle, String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, Application.s("\u09d5"));
        FileHandle parent = fileHandle.parent();
        while (stringTokenizer.hasMoreElements()) {
            String nextToken = stringTokenizer.nextToken();
            parent = nextToken.equals(Application.s("\u09d6")) ? parent.parent() : parent.child(nextToken);
        }
        return parent;
    }

    public static String tiledColorToLibGDXColor(String str) {
        String substring = str.length() == 9 ? str.substring(1, 3) : Application.s("ৗ");
        return (str.length() == 9 ? str.substring(3) : str.substring(1)) + substring;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static int unsignedByteToInt(byte b2) {
        return b2 & 255;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void addStaticTiledMapTile(TiledMapTileSet tiledMapTileSet, TextureRegion textureRegion, int i4, float f4, float f5) {
        StaticTiledMapTile staticTiledMapTile = new StaticTiledMapTile(textureRegion);
        staticTiledMapTile.setId(i4);
        staticTiledMapTile.setOffsetX(f4);
        if (this.flipY) {
            f5 = -f5;
        }
        staticTiledMapTile.setOffsetY(f5);
        tiledMapTileSet.putTile(i4, staticTiledMapTile);
    }

    protected Object castProperty(String str, String str2, String str3) {
        if (str3 == null || Application.s("\u09d8").equals(str3) || Application.s("\u09d9").equals(str3)) {
            return str2;
        }
        if (str3.equals(Application.s("\u09da"))) {
            return Integer.valueOf(str2);
        }
        if (str3.equals(Application.s("\u09db"))) {
            return Float.valueOf(str2);
        }
        if (str3.equals(Application.s("ড়"))) {
            return Boolean.valueOf(str2);
        }
        if (str3.equals(Application.s("ঢ়"))) {
            return Color.valueOf(tiledColorToLibGDXColor(str2));
        }
        throw new GdxRuntimeException(Application.s("\u09de") + str + Application.s("য়") + str3 + Application.s("ৠ"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TiledMapTileLayer.Cell createTileLayerCell(boolean z4, boolean z5, boolean z6) {
        TiledMapTileLayer.Cell cell = new TiledMapTileLayer.Cell();
        if (!z6) {
            cell.setFlipHorizontally(z4);
            cell.setFlipVertically(z5);
        } else if (z4 && z5) {
            cell.setFlipHorizontally(true);
            cell.setRotation(3);
        } else if (z4) {
            cell.setRotation(3);
        } else if (z5) {
            cell.setRotation(1);
        } else {
            cell.setFlipVertically(true);
            cell.setRotation(3);
        }
        return cell;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract Array<AssetDescriptor> getDependencyAssetDescriptors(FileHandle fileHandle, TextureLoader.TextureParameter textureParameter);

    @Null
    public IntMap<MapObject> getIdToObject() {
        return this.idToObject;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void loadBasicProperty(MapProperties mapProperties, String str, String str2, String str3) {
        mapProperties.put(str, castProperty(str, str2, str3));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void loadJsonClassProperties(String str, MapProperties mapProperties, JsonValue jsonValue) {
        ObjectMap<String, Array<ProjectClassMember>> objectMap = this.projectClassInfo;
        if (objectMap == null) {
            throw new GdxRuntimeException(Application.s("১"));
        }
        if (objectMap.isEmpty()) {
            throw new GdxRuntimeException(Application.s("০"));
        }
        Array<ProjectClassMember> array = this.projectClassInfo.get(str);
        if (array == null) {
            throw new GdxRuntimeException(Application.s("\u09e4") + str + Application.s("\u09e5"));
        }
        Array.ArrayIterator<ProjectClassMember> it = array.iterator();
        while (it.hasNext()) {
            ProjectClassMember next = it.next();
            String str2 = next.name;
            JsonValue jsonValue2 = jsonValue.get(str2);
            String str3 = next.type;
            str3.hashCode();
            if (str3.equals(Application.s("ৡ"))) {
                loadObjectProperty(mapProperties, str2, jsonValue2 == null ? next.defaultValue.asString() : jsonValue2.asString());
            } else if (str3.equals(Application.s("ৢ"))) {
                if (jsonValue2 == null) {
                    jsonValue2 = next.defaultValue;
                }
                MapProperties mapProperties2 = new MapProperties();
                String str4 = next.propertyType;
                mapProperties2.put(Application.s("ৣ"), str4);
                mapProperties.put(str2, mapProperties2);
                loadJsonClassProperties(str4, mapProperties2, jsonValue2);
            } else {
                if (jsonValue2 == null) {
                    jsonValue2 = next.defaultValue;
                }
                loadBasicProperty(mapProperties, str2, jsonValue2.asString(), next.type);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void loadObjectProperty(final MapProperties mapProperties, final String str, String str2) {
        try {
            final int parseInt = Integer.parseInt(str2);
            this.runOnEndOfLoadTiled.add(new Runnable() { // from class: com.badlogic.gdx.maps.tiled.BaseTiledMapLoader.1
                @Override // java.lang.Runnable
                public void run() {
                    mapProperties.put(str, BaseTiledMapLoader.this.idToObject.get(parseInt));
                }
            });
        } catch (Exception e4) {
            throw new GdxRuntimeException(Application.s("২") + str2 + Application.s("৩"), e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void loadProjectFile(String str) {
        this.projectClassInfo = new ObjectMap<>();
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        JsonValue jsonValue = new JsonReader().parse(resolve(str)).get(Application.s("৪"));
        if (jsonValue == null) {
            return;
        }
        Iterator<JsonValue> iterator2 = jsonValue.iterator2();
        while (iterator2.hasNext()) {
            JsonValue next = iterator2.next();
            String s4 = Application.s("ৣ");
            if (Application.s("ৢ").equals(next.getString(s4))) {
                String s5 = Application.s("৫");
                String string = next.getString(s5);
                JsonValue jsonValue2 = next.get(Application.s("৬"));
                if (!jsonValue2.isEmpty()) {
                    Array<ProjectClassMember> array = new Array<>();
                    this.projectClassInfo.put(string, array);
                    Iterator<JsonValue> iterator22 = jsonValue2.iterator2();
                    while (iterator22.hasNext()) {
                        JsonValue next2 = iterator22.next();
                        ProjectClassMember projectClassMember = new ProjectClassMember();
                        projectClassMember.name = next2.getString(s5);
                        projectClassMember.type = next2.getString(s4);
                        projectClassMember.propertyType = next2.getString(Application.s("৭"), null);
                        projectClassMember.defaultValue = next2.get(Application.s("৮"));
                        array.add(projectClassMember);
                    }
                }
            }
        }
    }

    protected abstract TiledMap loadTiledMap(FileHandle fileHandle, P p4, ImageResolver imageResolver);
}
