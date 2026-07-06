package com.badlogic.gdx.maps.tiled;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.assets.loaders.FileHandleResolver;
import com.badlogic.gdx.assets.loaders.TextureLoader;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.ImageResolver;
import com.badlogic.gdx.maps.MapGroupLayer;
import com.badlogic.gdx.maps.MapLayer;
import com.badlogic.gdx.maps.MapLayers;
import com.badlogic.gdx.maps.MapObject;
import com.badlogic.gdx.maps.MapObjects;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.objects.EllipseMapObject;
import com.badlogic.gdx.maps.objects.PolygonMapObject;
import com.badlogic.gdx.maps.objects.PolylineMapObject;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.maps.tiled.BaseTiledMapLoader;
import com.badlogic.gdx.maps.tiled.BaseTiledMapLoader.Parameters;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.objects.TiledMapTileMapObject;
import com.badlogic.gdx.maps.tiled.tiles.AnimatedTiledMapTile;
import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile;
import com.badlogic.gdx.math.Polygon;
import com.badlogic.gdx.math.Polyline;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.IntArray;
import com.badlogic.gdx.utils.IntMap;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.JsonValue;
import com.badlogic.gdx.utils.SerializationException;
import com.google.android.play.core.common.Application;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class BaseTmjMapLoader<P extends BaseTiledMapLoader.Parameters> extends BaseTiledMapLoader<P> {
    protected JsonReader json;
    protected JsonValue root;

    public BaseTmjMapLoader(FileHandleResolver fileHandleResolver) {
        super(fileHandleResolver);
        this.json = new JsonReader();
    }

    private void addTileObjectGroup(TiledMapTile tiledMapTile, JsonValue jsonValue) {
        JsonValue jsonValue2 = jsonValue.get(Application.s("\u0a54"));
        if (jsonValue2 != null) {
            Iterator<JsonValue> iterator2 = jsonValue2.get(Application.s("\u0a55")).iterator2();
            while (iterator2.hasNext()) {
                loadObject(this.map, tiledMapTile, iterator2.next());
            }
        }
    }

    private void addTileProperties(TiledMapTile tiledMapTile, JsonValue jsonValue) {
        String s4 = Application.s("\u0a56");
        String string = jsonValue.getString(s4, null);
        if (string != null) {
            tiledMapTile.getProperties().put(s4, string);
        }
        String s5 = Application.s("\u0a57");
        String string2 = jsonValue.getString(s5, null);
        if (string2 != null) {
            tiledMapTile.getProperties().put(s5, string2);
        }
        String s6 = Application.s("\u0a58");
        String string3 = jsonValue.getString(s6, null);
        if (string3 != null) {
            tiledMapTile.getProperties().put(s6, string3);
        }
        JsonValue jsonValue2 = jsonValue.get(Application.s("ਖ਼"));
        if (jsonValue2 != null) {
            loadProperties(tiledMapTile.getProperties(), jsonValue2);
        }
    }

    private AnimatedTiledMapTile createAnimatedTile(TiledMapTileSet tiledMapTileSet, TiledMapTile tiledMapTile, JsonValue jsonValue, int i4) {
        JsonValue jsonValue2 = jsonValue.get(Application.s("ਗ਼"));
        if (jsonValue2 == null) {
            return null;
        }
        Array array = new Array();
        IntArray intArray = new IntArray();
        Iterator<JsonValue> iterator2 = jsonValue2.iterator2();
        while (iterator2.hasNext()) {
            JsonValue next = iterator2.next();
            array.add((StaticTiledMapTile) tiledMapTileSet.getTile(next.getInt(Application.s("ਜ਼")) + i4));
            intArray.add(next.getInt(Application.s("ੜ")));
        }
        AnimatedTiledMapTile animatedTiledMapTile = new AnimatedTiledMapTile(intArray, (Array<StaticTiledMapTile>) array);
        animatedTiledMapTile.setId(tiledMapTile.getId());
        return animatedTiledMapTile;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int[] getTileIds(com.badlogic.gdx.utils.JsonValue r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.maps.tiled.BaseTmjMapLoader.getTileIds(com.badlogic.gdx.utils.JsonValue, int, int):int[]");
    }

    private void loadProperties(MapProperties mapProperties, JsonValue jsonValue) {
        String s4 = Application.s("੩");
        if (jsonValue == null || !Application.s("ਖ਼").equals(jsonValue.name())) {
            return;
        }
        Iterator<JsonValue> iterator2 = jsonValue.iterator2();
        while (iterator2.hasNext()) {
            JsonValue next = iterator2.next();
            String string = next.getString(Application.s("੪"), null);
            String s5 = Application.s("੫");
            String string2 = next.getString(s5, null);
            String s6 = Application.s("\u0a58");
            String string3 = next.getString(s6, null);
            if (string2 == null && !s4.equals(string3)) {
                string2 = next.asString();
            }
            string3.hashCode();
            if (string3.equals(Application.s("੬"))) {
                loadObjectProperty(mapProperties, string, string2);
            } else if (string3.equals(s4)) {
                MapProperties mapProperties2 = new MapProperties();
                String string4 = next.getString(Application.s("੭"));
                mapProperties2.put(s6, string4);
                mapProperties.put(string, mapProperties2);
                loadJsonClassProperties(string4, mapProperties2, next.get(s5));
            } else {
                loadBasicProperty(mapProperties, string, string2, string3);
            }
        }
    }

    protected abstract void addStaticTiles(FileHandle fileHandle, ImageResolver imageResolver, TiledMapTileSet tiledMapTileSet, JsonValue jsonValue, JsonValue jsonValue2, String str, int i4, int i5, int i6, int i7, int i8, String str2, int i9, int i10, String str3, int i11, int i12, FileHandle fileHandle2);

    @Override // com.badlogic.gdx.assets.loaders.AssetLoader
    public Array<AssetDescriptor> getDependencies(String str, FileHandle fileHandle, P p4) {
        this.root = this.json.parse(fileHandle);
        TextureLoader.TextureParameter textureParameter = new TextureLoader.TextureParameter();
        if (p4 != null) {
            textureParameter.genMipMaps = p4.generateMipMaps;
            textureParameter.minFilter = p4.textureMinFilter;
            textureParameter.magFilter = p4.textureMagFilter;
        }
        return getDependencyAssetDescriptors(fileHandle, textureParameter);
    }

    protected void loadBasicLayerInfo(MapLayer mapLayer, JsonValue jsonValue) {
        String string = jsonValue.getString(Application.s("੪"));
        float f4 = jsonValue.getFloat(Application.s("੮"), 1.0f);
        String string2 = jsonValue.getString(Application.s("੯"), Application.s("ੰ"));
        boolean z4 = jsonValue.getBoolean(Application.s("ੱ"), true);
        float f5 = jsonValue.getFloat(Application.s("ੲ"), 0.0f);
        float f6 = jsonValue.getFloat(Application.s("ੳ"), 0.0f);
        float f7 = jsonValue.getFloat(Application.s("ੴ"), 1.0f);
        float f8 = jsonValue.getFloat(Application.s("ੵ"), 1.0f);
        mapLayer.setName(string);
        mapLayer.setOpacity(f4);
        mapLayer.setVisible(z4);
        mapLayer.setOffsetX(f5);
        mapLayer.setOffsetY(f6);
        mapLayer.setParallaxX(f7);
        mapLayer.setParallaxY(f8);
        mapLayer.setTintColor(Color.valueOf(BaseTiledMapLoader.tiledColorToLibGDXColor(string2)));
    }

    protected void loadImageLayer(TiledMap tiledMap, MapLayers mapLayers, JsonValue jsonValue, FileHandle fileHandle, ImageResolver imageResolver) {
        TextureRegion textureRegion;
        if (jsonValue.getString(Application.s("\u0a58"), "").equals(Application.s("੶"))) {
            float f4 = jsonValue.getFloat(Application.s("ੲ"), 0.0f);
            float f5 = jsonValue.getFloat(Application.s("ੳ"), 0.0f);
            if (this.flipY) {
                f5 = this.mapHeightInPixels - f5;
            }
            String string = jsonValue.getString(Application.s("\u0a77"), "");
            boolean z4 = jsonValue.getInt(Application.s("\u0a78"), 0) == 1;
            boolean z5 = jsonValue.getInt(Application.s("\u0a79"), 0) == 1;
            if (string.isEmpty()) {
                textureRegion = null;
            } else {
                textureRegion = imageResolver.getImage(BaseTiledMapLoader.getRelativeFileHandle(fileHandle, string).path());
                f5 -= textureRegion.getRegionHeight();
            }
            TiledMapImageLayer tiledMapImageLayer = new TiledMapImageLayer(textureRegion, f4, f5, z4, z5);
            loadBasicLayerInfo(tiledMapImageLayer, jsonValue);
            JsonValue jsonValue2 = jsonValue.get(Application.s("ਖ਼"));
            if (jsonValue2 != null) {
                loadProperties(tiledMapImageLayer.getProperties(), jsonValue2);
            }
            mapLayers.add(tiledMapImageLayer);
        }
    }

    protected void loadLayer(TiledMap tiledMap, MapLayers mapLayers, JsonValue jsonValue, FileHandle fileHandle, ImageResolver imageResolver) {
        String string = jsonValue.getString(Application.s("\u0a58"), "");
        string.hashCode();
        char c2 = 65535;
        switch (string.hashCode()) {
            case -1431319338:
                if (string.equals(Application.s("੶"))) {
                    c2 = 0;
                    break;
                }
                break;
            case -1269857632:
                if (string.equals(Application.s("\u0a54"))) {
                    c2 = 1;
                    break;
                }
                break;
            case -839385245:
                if (string.equals(Application.s("\u0a7b"))) {
                    c2 = 2;
                    break;
                }
                break;
            case 98629247:
                if (string.equals(Application.s("\u0a7a"))) {
                    c2 = 3;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                loadImageLayer(tiledMap, mapLayers, jsonValue, fileHandle, imageResolver);
                return;
            case 1:
                loadObjectGroup(tiledMap, mapLayers, jsonValue);
                return;
            case 2:
                loadTileLayer(tiledMap, mapLayers, jsonValue);
                return;
            case 3:
                loadLayerGroup(tiledMap, mapLayers, jsonValue, fileHandle, imageResolver);
                return;
            default:
                return;
        }
    }

    protected void loadLayerGroup(TiledMap tiledMap, MapLayers mapLayers, JsonValue jsonValue, FileHandle fileHandle, ImageResolver imageResolver) {
        if (jsonValue.getString(Application.s("\u0a58"), "").equals(Application.s("\u0a7a"))) {
            MapGroupLayer mapGroupLayer = new MapGroupLayer();
            loadBasicLayerInfo(mapGroupLayer, jsonValue);
            JsonValue jsonValue2 = jsonValue.get(Application.s("ਖ਼"));
            if (jsonValue2 != null) {
                loadProperties(mapGroupLayer.getProperties(), jsonValue2);
            }
            JsonValue jsonValue3 = jsonValue.get(Application.s("\u0a7c"));
            if (jsonValue3 != null) {
                Iterator<JsonValue> iterator2 = jsonValue3.iterator2();
                while (iterator2.hasNext()) {
                    loadLayer(tiledMap, mapGroupLayer.getLayers(), iterator2.next(), fileHandle, imageResolver);
                }
            }
            Iterator<MapLayer> it = mapGroupLayer.getLayers().iterator();
            while (it.hasNext()) {
                it.next().setParent(mapGroupLayer);
            }
            mapLayers.add(mapGroupLayer);
        }
    }

    protected void loadObject(TiledMap tiledMap, MapLayer mapLayer, JsonValue jsonValue) {
        loadObject(tiledMap, mapLayer.getObjects(), jsonValue, this.mapHeightInPixels);
    }

    protected void loadObject(TiledMap tiledMap, MapObjects mapObjects, JsonValue jsonValue, float f4) {
        MapObject mapObject;
        String str;
        String str2;
        float f5;
        boolean z4;
        boolean z5 = this.convertObjectToTileSpace;
        float f6 = z5 ? 1.0f / this.mapTileWidth : 1.0f;
        float f7 = z5 ? 1.0f / this.mapTileHeight : 1.0f;
        String s4 = Application.s("\u0a7d");
        float f8 = 0.0f;
        float f9 = jsonValue.getFloat(s4, 0.0f) * f6;
        boolean z6 = this.flipY;
        String s5 = Application.s("\u0a7e");
        float f10 = (z6 ? f4 - jsonValue.getFloat(s5, 0.0f) : jsonValue.getFloat(s5, 0.0f)) * f7;
        String s6 = Application.s("\u0a7f");
        float f11 = jsonValue.getFloat(s6, 0.0f) * f6;
        String s7 = Application.s("\u0a80");
        float f12 = jsonValue.getFloat(s7, 0.0f) * f7;
        JsonValue jsonValue2 = jsonValue.get(Application.s("ઁ"));
        if (jsonValue2 != null) {
            float[] fArr = new float[jsonValue2.size * 2];
            Iterator<JsonValue> iterator2 = jsonValue2.iterator2();
            int i4 = 0;
            while (iterator2.hasNext()) {
                JsonValue next = iterator2.next();
                int i5 = i4 + 1;
                fArr[i4] = next.getFloat(s4, f8) * f6;
                i4 += 2;
                fArr[i5] = next.getFloat(s5, f8) * f7 * (this.flipY ? -1 : 1);
                f8 = 0.0f;
            }
            Polygon polygon = new Polygon(fArr);
            polygon.setPosition(f9, f10);
            mapObject = new PolygonMapObject(polygon);
        } else {
            JsonValue jsonValue3 = jsonValue.get(Application.s("ં"));
            if (jsonValue3 != null) {
                float[] fArr2 = new float[jsonValue3.size * 2];
                Iterator<JsonValue> iterator22 = jsonValue3.iterator2();
                int i6 = 0;
                while (iterator22.hasNext()) {
                    JsonValue next2 = iterator22.next();
                    int i7 = i6 + 1;
                    Iterator<JsonValue> it = iterator22;
                    fArr2[i6] = next2.getFloat(s4, 0.0f) * f6;
                    i6 += 2;
                    fArr2[i7] = next2.getFloat(s5, 0.0f) * f7 * (this.flipY ? -1 : 1);
                    iterator22 = it;
                }
                Polyline polyline = new Polyline(fArr2);
                polyline.setPosition(f9, f10);
                mapObject = new PolylineMapObject(polyline);
            } else if (jsonValue.get(Application.s("ઃ")) != null) {
                mapObject = new EllipseMapObject(f9, this.flipY ? f10 - f12 : f10, f11, f12);
            } else {
                mapObject = null;
            }
        }
        String s8 = Application.s("\u0a84");
        if (mapObject == null) {
            String s9 = Application.s("અ");
            String string = jsonValue.getString(s9, null);
            if (string != null) {
                int parseLong = (int) Long.parseLong(string);
                boolean z7 = (Integer.MIN_VALUE & parseLong) != 0;
                str = s4;
                if ((parseLong & 1073741824) != 0) {
                    str2 = s5;
                    z4 = true;
                } else {
                    str2 = s5;
                    z4 = false;
                }
                TiledMapTileMapObject tiledMapTileMapObject = new TiledMapTileMapObject(tiledMap.getTileSets().getTile(parseLong & 536870911), z7, z4);
                TextureRegion textureRegion = tiledMapTileMapObject.getTextureRegion();
                tiledMapTileMapObject.getProperties().put(s9, Integer.valueOf(parseLong));
                tiledMapTileMapObject.setX(f9);
                tiledMapTileMapObject.setY(this.flipY ? f10 : f10 - f12);
                float f13 = jsonValue.getFloat(s6, textureRegion.getRegionWidth());
                float f14 = jsonValue.getFloat(s7, textureRegion.getRegionHeight());
                tiledMapTileMapObject.setScaleX(f6 * (f13 / textureRegion.getRegionWidth()));
                tiledMapTileMapObject.setScaleY(f7 * (f14 / textureRegion.getRegionHeight()));
                tiledMapTileMapObject.setRotation(jsonValue.getFloat(s8, 0.0f));
                mapObject = tiledMapTileMapObject;
                f11 = f11;
            } else {
                str = s4;
                str2 = s5;
                if (this.flipY) {
                    f5 = f10 - f12;
                    f11 = f11;
                } else {
                    f11 = f11;
                    f5 = f10;
                }
                mapObject = new RectangleMapObject(f9, f5, f11, f12);
            }
        } else {
            str = s4;
            str2 = s5;
        }
        mapObject.setName(jsonValue.getString(Application.s("੪"), null));
        String string2 = jsonValue.getString(s8, null);
        if (string2 != null) {
            mapObject.getProperties().put(s8, Float.valueOf(Float.parseFloat(string2)));
        }
        String s10 = Application.s("\u0a58");
        String string3 = jsonValue.getString(s10, null);
        if (string3 != null) {
            mapObject.getProperties().put(s10, string3);
        }
        String s11 = Application.s("આ");
        int i8 = jsonValue.getInt(s11, 0);
        if (i8 != 0) {
            mapObject.getProperties().put(s11, Integer.valueOf(i8));
        }
        mapObject.getProperties().put(str, Float.valueOf(f9));
        if (mapObject instanceof TiledMapTileMapObject) {
            mapObject.getProperties().put(str2, Float.valueOf(f10));
        } else {
            String str3 = str2;
            MapProperties properties = mapObject.getProperties();
            if (this.flipY) {
                f10 -= f12;
            }
            properties.put(str3, Float.valueOf(f10));
        }
        mapObject.getProperties().put(s6, Float.valueOf(f11));
        mapObject.getProperties().put(s7, Float.valueOf(f12));
        mapObject.setVisible(jsonValue.getBoolean(Application.s("ੱ"), true));
        JsonValue jsonValue4 = jsonValue.get(Application.s("ਖ਼"));
        if (jsonValue4 != null) {
            loadProperties(mapObject.getProperties(), jsonValue4);
        }
        this.idToObject.put(i8, mapObject);
        mapObjects.add(mapObject);
    }

    protected void loadObject(TiledMap tiledMap, TiledMapTile tiledMapTile, JsonValue jsonValue) {
        loadObject(tiledMap, tiledMapTile.getObjects(), jsonValue, tiledMapTile.getTextureRegion().getRegionHeight());
    }

    protected void loadObjectGroup(TiledMap tiledMap, MapLayers mapLayers, JsonValue jsonValue) {
        if (jsonValue.getString(Application.s("\u0a58"), "").equals(Application.s("\u0a54"))) {
            MapLayer mapLayer = new MapLayer();
            loadBasicLayerInfo(mapLayer, jsonValue);
            JsonValue jsonValue2 = jsonValue.get(Application.s("ਖ਼"));
            if (jsonValue2 != null) {
                loadProperties(mapLayer.getProperties(), jsonValue2);
            }
            Iterator<JsonValue> iterator2 = jsonValue.get(Application.s("\u0a55")).iterator2();
            while (iterator2.hasNext()) {
                loadObject(tiledMap, mapLayer, iterator2.next());
            }
            mapLayers.add(mapLayer);
        }
    }

    protected void loadTileLayer(TiledMap tiledMap, MapLayers mapLayers, JsonValue jsonValue) {
        if (jsonValue.getString(Application.s("\u0a58"), "").equals(Application.s("\u0a7b"))) {
            int i4 = jsonValue.getInt(Application.s("\u0a7f"), 0);
            int i5 = jsonValue.getInt(Application.s("\u0a80"), 0);
            TiledMapTileLayer tiledMapTileLayer = new TiledMapTileLayer(i4, i5, ((Integer) tiledMap.getProperties().get(Application.s("ઇ"), Integer.class)).intValue(), ((Integer) tiledMap.getProperties().get(Application.s("ઈ"), Integer.class)).intValue());
            loadBasicLayerInfo(tiledMapTileLayer, jsonValue);
            int[] tileIds = getTileIds(jsonValue, i4, i5);
            TiledMapTileSets tileSets = tiledMap.getTileSets();
            for (int i6 = 0; i6 < i5; i6++) {
                for (int i7 = 0; i7 < i4; i7++) {
                    int i8 = tileIds[(i6 * i4) + i7];
                    boolean z4 = (Integer.MIN_VALUE & i8) != 0;
                    boolean z5 = (1073741824 & i8) != 0;
                    boolean z6 = (536870912 & i8) != 0;
                    TiledMapTile tile = tileSets.getTile(i8 & 536870911);
                    if (tile != null) {
                        TiledMapTileLayer.Cell createTileLayerCell = createTileLayerCell(z4, z5, z6);
                        createTileLayerCell.setTile(tile);
                        tiledMapTileLayer.setCell(i7, this.flipY ? (i5 - 1) - i6 : i6, createTileLayerCell);
                    }
                }
            }
            JsonValue jsonValue2 = jsonValue.get(Application.s("ਖ਼"));
            if (jsonValue2 != null) {
                loadProperties(tiledMapTileLayer.getProperties(), jsonValue2);
            }
            mapLayers.add(tiledMapTileLayer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void loadTileSet(JsonValue jsonValue, FileHandle fileHandle, ImageResolver imageResolver) {
        JsonValue jsonValue2;
        FileHandle fileHandle2;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        FileHandle fileHandle3;
        int i8;
        int i9;
        String s4 = Application.s("ઉ");
        if (jsonValue.getString(s4) != null) {
            int i10 = jsonValue.getInt(s4, 1);
            String string = jsonValue.getString(Application.s("ઊ"), null);
            String s5 = Application.s("ઋ");
            String s6 = Application.s("ઌ");
            String s7 = Application.s("\u0a77");
            String str2 = "";
            if (string != null) {
                FileHandle relativeFileHandle = BaseTiledMapLoader.getRelativeFileHandle(fileHandle, string);
                try {
                    jsonValue2 = this.json.parse(relativeFileHandle);
                    if (jsonValue2.has(s7)) {
                        str2 = jsonValue2.getString(s7);
                        i9 = jsonValue2.getInt(s6, 0);
                        i8 = jsonValue2.getInt(s5, 0);
                        fileHandle3 = BaseTiledMapLoader.getRelativeFileHandle(relativeFileHandle, str2);
                    } else {
                        fileHandle3 = null;
                        i8 = 0;
                        i9 = 0;
                    }
                    fileHandle2 = fileHandle3;
                    i5 = i8;
                    i4 = i9;
                    str = str2;
                } catch (SerializationException unused) {
                    throw new GdxRuntimeException(Application.s("ઍ"));
                }
            } else if (jsonValue.has(s7)) {
                String string2 = jsonValue.getString(s7);
                int i11 = jsonValue.getInt(s6, 0);
                jsonValue2 = jsonValue;
                i5 = jsonValue.getInt(s5, 0);
                i4 = i11;
                str = string2;
                fileHandle2 = BaseTiledMapLoader.getRelativeFileHandle(fileHandle, string2);
            } else {
                jsonValue2 = jsonValue;
                fileHandle2 = null;
                str = "";
                i4 = 0;
                i5 = 0;
            }
            String string3 = jsonValue2.getString(Application.s("੪"), null);
            int i12 = jsonValue2.getInt(Application.s("ઇ"), 0);
            int i13 = jsonValue2.getInt(Application.s("ઈ"), 0);
            int i14 = jsonValue2.getInt(Application.s("\u0a8e"), 0);
            int i15 = jsonValue2.getInt(Application.s("એ"), 0);
            JsonValue jsonValue3 = jsonValue2.get(Application.s("ઐ"));
            if (jsonValue3 != null) {
                int i16 = jsonValue3.getInt(Application.s("\u0a7d"), 0);
                i7 = jsonValue3.getInt(Application.s("\u0a7e"), 0);
                i6 = i16;
            } else {
                i6 = 0;
                i7 = 0;
            }
            TiledMapTileSet tiledMapTileSet = new TiledMapTileSet();
            tiledMapTileSet.setName(string3);
            MapProperties properties = tiledMapTileSet.getProperties();
            JsonValue jsonValue4 = jsonValue2.get(Application.s("ਖ਼"));
            if (jsonValue4 != null) {
                loadProperties(properties, jsonValue4);
            }
            properties.put(s4, Integer.valueOf(i10));
            JsonValue jsonValue5 = jsonValue2.get(Application.s("ઑ"));
            if (jsonValue5 == null) {
                jsonValue5 = new JsonValue(JsonValue.ValueType.array);
            }
            JsonValue jsonValue6 = jsonValue5;
            TiledMapTileSet tiledMapTileSet2 = tiledMapTileSet;
            int i17 = i10;
            addStaticTiles(fileHandle, imageResolver, tiledMapTileSet, jsonValue2, jsonValue6, string3, i10, i12, i13, i14, i15, string, i6, i7, str, i4, i5, fileHandle2);
            Array array = new Array();
            Iterator<JsonValue> iterator2 = jsonValue6.iterator2();
            while (iterator2.hasNext()) {
                JsonValue next = iterator2.next();
                int i18 = i17;
                TiledMapTileSet tiledMapTileSet3 = tiledMapTileSet2;
                TiledMapTile tile = tiledMapTileSet3.getTile(i18 + next.getInt(Application.s("આ"), 0));
                if (tile != null) {
                    AnimatedTiledMapTile createAnimatedTile = createAnimatedTile(tiledMapTileSet3, tile, next, i18);
                    if (createAnimatedTile != null) {
                        array.add(createAnimatedTile);
                        tile = createAnimatedTile;
                    }
                    addTileProperties(tile, next);
                    addTileObjectGroup(tile, next);
                }
                tiledMapTileSet2 = tiledMapTileSet3;
                i17 = i18;
            }
            TiledMapTileSet tiledMapTileSet4 = tiledMapTileSet2;
            Array.ArrayIterator it = array.iterator();
            while (it.hasNext()) {
                AnimatedTiledMapTile animatedTiledMapTile = (AnimatedTiledMapTile) it.next();
                tiledMapTileSet4.putTile(animatedTiledMapTile.getId(), animatedTiledMapTile);
            }
            this.map.getTileSets().addTileSet(tiledMapTileSet4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.badlogic.gdx.maps.tiled.BaseTiledMapLoader
    public TiledMap loadTiledMap(FileHandle fileHandle, P p4, ImageResolver imageResolver) {
        this.map = new TiledMap();
        this.idToObject = new IntMap<>();
        this.runOnEndOfLoadTiled = new Array<>();
        if (p4 != null) {
            this.convertObjectToTileSpace = p4.convertObjectToTileSpace;
            this.flipY = p4.flipY;
            loadProjectFile(p4.projectFilePath);
        } else {
            this.convertObjectToTileSpace = false;
            this.flipY = true;
        }
        JsonValue jsonValue = this.root;
        String s4 = Application.s("\u0a92");
        String string = jsonValue.getString(s4, null);
        JsonValue jsonValue2 = this.root;
        String s5 = Application.s("\u0a7f");
        int i4 = jsonValue2.getInt(s5, 0);
        JsonValue jsonValue3 = this.root;
        String s6 = Application.s("\u0a80");
        int i5 = jsonValue3.getInt(s6, 0);
        JsonValue jsonValue4 = this.root;
        String s7 = Application.s("ઇ");
        int i6 = jsonValue4.getInt(s7, 0);
        JsonValue jsonValue5 = this.root;
        String s8 = Application.s("ઈ");
        int i7 = jsonValue5.getInt(s8, 0);
        JsonValue jsonValue6 = this.root;
        String s9 = Application.s("ઓ");
        int i8 = jsonValue6.getInt(s9, 0);
        JsonValue jsonValue7 = this.root;
        String s10 = Application.s("ઔ");
        String string2 = jsonValue7.getString(s10, null);
        JsonValue jsonValue8 = this.root;
        String s11 = Application.s("ક");
        String string3 = jsonValue8.getString(s11, null);
        JsonValue jsonValue9 = this.root;
        String s12 = Application.s("ખ");
        String string4 = jsonValue9.getString(s12, null);
        MapProperties properties = this.map.getProperties();
        if (string != null) {
            properties.put(s4, string);
        }
        properties.put(s5, Integer.valueOf(i4));
        properties.put(s6, Integer.valueOf(i5));
        properties.put(s7, Integer.valueOf(i6));
        properties.put(s8, Integer.valueOf(i7));
        properties.put(s9, Integer.valueOf(i8));
        if (string2 != null) {
            properties.put(s10, string2);
        }
        if (string3 != null) {
            properties.put(s11, string3);
        }
        if (string4 != null) {
            properties.put(s12, string4);
        }
        this.mapTileWidth = i6;
        this.mapTileHeight = i7;
        this.mapWidthInPixels = i4 * i6;
        this.mapHeightInPixels = i5 * i7;
        if (string != null && Application.s("ગ").equals(string) && i5 > 1) {
            this.mapWidthInPixels += i6 / 2;
            this.mapHeightInPixels = (this.mapHeightInPixels / 2) + (i7 / 2);
        }
        JsonValue jsonValue10 = this.root.get(Application.s("ਖ਼"));
        if (jsonValue10 != null) {
            loadProperties(this.map.getProperties(), jsonValue10);
        }
        Iterator<JsonValue> iterator2 = this.root.get(Application.s("ઘ")).iterator2();
        while (iterator2.hasNext()) {
            loadTileSet(iterator2.next(), fileHandle, imageResolver);
        }
        Iterator<JsonValue> iterator22 = this.root.get(Application.s("\u0a7c")).iterator2();
        while (iterator22.hasNext()) {
            JsonValue next = iterator22.next();
            TiledMap tiledMap = this.map;
            loadLayer(tiledMap, tiledMap.getLayers(), next, fileHandle, imageResolver);
        }
        Array byType = this.map.getLayers().getByType(MapGroupLayer.class);
        while (byType.notEmpty()) {
            MapGroupLayer mapGroupLayer = (MapGroupLayer) byType.first();
            byType.removeIndex(0);
            Iterator<MapLayer> it = mapGroupLayer.getLayers().iterator();
            while (it.hasNext()) {
                MapLayer next2 = it.next();
                next2.setParallaxX(next2.getParallaxX() * mapGroupLayer.getParallaxX());
                next2.setParallaxY(next2.getParallaxY() * mapGroupLayer.getParallaxY());
                if (next2 instanceof MapGroupLayer) {
                    byType.add((MapGroupLayer) next2);
                }
            }
        }
        Array.ArrayIterator<Runnable> it2 = this.runOnEndOfLoadTiled.iterator();
        while (it2.hasNext()) {
            it2.next().run();
        }
        this.runOnEndOfLoadTiled = null;
        return this.map;
    }
}
