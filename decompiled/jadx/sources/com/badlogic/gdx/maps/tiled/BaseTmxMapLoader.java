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
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.BaseTiledMapLoader;
import com.badlogic.gdx.maps.tiled.BaseTiledMapLoader.Parameters;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.tiles.AnimatedTiledMapTile;
import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Base64Coder;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.IntArray;
import com.badlogic.gdx.utils.IntMap;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.SerializationException;
import com.badlogic.gdx.utils.StreamUtils;
import com.badlogic.gdx.utils.XmlReader;
import com.google.android.play.core.common.Application;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;

/* loaded from: classes.dex */
public abstract class BaseTmxMapLoader<P extends BaseTiledMapLoader.Parameters> extends BaseTiledMapLoader<P> {
    protected XmlReader.Element root;
    protected XmlReader xml;

    public BaseTmxMapLoader(FileHandleResolver fileHandleResolver) {
        super(fileHandleResolver);
        this.xml = new XmlReader();
    }

    private static String getPropertyValue(XmlReader.Element element) {
        return element.getAttribute(Application.s("৯"), element.getText());
    }

    public static int[] getTileIds(XmlReader.Element element, int i4, int i5) {
        InputStream bufferedInputStream;
        XmlReader.Element childByName = element.getChildByName(Application.s("ৰ"));
        String attribute = childByName.getAttribute(Application.s("ৱ"), null);
        if (attribute == null) {
            throw new GdxRuntimeException(Application.s("৽"));
        }
        int[] iArr = new int[i4 * i5];
        if (attribute.equals(Application.s("৲"))) {
            String[] split = childByName.getText().split(Application.s("৳"));
            for (int i6 = 0; i6 < split.length; i6++) {
                iArr[i6] = (int) Long.parseLong(split[i6].trim());
            }
        } else {
            boolean equals = attribute.equals(Application.s("৴"));
            String s4 = Application.s("৵");
            try {
                if (!equals) {
                    throw new GdxRuntimeException(Application.s("ৼ") + attribute + s4);
                }
                try {
                    String attribute2 = childByName.getAttribute(Application.s("৶"), null);
                    byte[] decode = Base64Coder.decode(childByName.getText());
                    if (attribute2 == null) {
                        bufferedInputStream = new ByteArrayInputStream(decode);
                    } else if (attribute2.equals(Application.s("৷"))) {
                        bufferedInputStream = new BufferedInputStream(new GZIPInputStream(new ByteArrayInputStream(decode), decode.length));
                    } else {
                        if (!attribute2.equals(Application.s("৸"))) {
                            throw new GdxRuntimeException(Application.s("৺") + attribute2 + s4);
                        }
                        bufferedInputStream = new BufferedInputStream(new InflaterInputStream(new ByteArrayInputStream(decode)));
                    }
                    InputStream inputStream = bufferedInputStream;
                    byte[] bArr = new byte[4];
                    for (int i7 = 0; i7 < i5; i7++) {
                        for (int i8 = 0; i8 < i4; i8++) {
                            int read = inputStream.read(bArr);
                            while (read < 4) {
                                int read2 = inputStream.read(bArr, read, 4 - read);
                                if (read2 == -1) {
                                    break;
                                }
                                read += read2;
                            }
                            if (read != 4) {
                                throw new GdxRuntimeException(Application.s("৹"));
                            }
                            iArr[(i7 * i4) + i8] = BaseTiledMapLoader.unsignedByteToInt(bArr[0]) | (BaseTiledMapLoader.unsignedByteToInt(bArr[1]) << 8) | (BaseTiledMapLoader.unsignedByteToInt(bArr[2]) << 16) | (BaseTiledMapLoader.unsignedByteToInt(bArr[3]) << 24);
                        }
                    }
                    StreamUtils.closeQuietly(inputStream);
                } catch (IOException e4) {
                    throw new GdxRuntimeException(Application.s("৻") + e4.getMessage());
                }
            } catch (Throwable th) {
                StreamUtils.closeQuietly(null);
                throw th;
            }
        }
        return iArr;
    }

    protected abstract void addStaticTiles(FileHandle fileHandle, ImageResolver imageResolver, TiledMapTileSet tiledMapTileSet, XmlReader.Element element, Array<XmlReader.Element> array, String str, int i4, int i5, int i6, int i7, int i8, String str2, int i9, int i10, String str3, int i11, int i12, FileHandle fileHandle2);

    protected void addTileObjectGroup(TiledMapTile tiledMapTile, XmlReader.Element element) {
        XmlReader.Element childByName = element.getChildByName(Application.s("৾"));
        if (childByName != null) {
            Array.ArrayIterator<XmlReader.Element> it = childByName.getChildrenByName(Application.s("\u09ff")).iterator();
            while (it.hasNext()) {
                loadObject(this.map, tiledMapTile, it.next());
            }
        }
    }

    protected void addTileProperties(TiledMapTile tiledMapTile, XmlReader.Element element) {
        String s4 = Application.s("\u0a00");
        String attribute = element.getAttribute(s4, null);
        if (attribute != null) {
            tiledMapTile.getProperties().put(s4, attribute);
        }
        String s5 = Application.s("ਁ");
        String attribute2 = element.getAttribute(s5, null);
        if (attribute2 != null) {
            tiledMapTile.getProperties().put(s5, attribute2);
        }
        String s6 = Application.s("ਂ");
        String attribute3 = element.getAttribute(s6, null);
        if (attribute3 != null) {
            tiledMapTile.getProperties().put(s6, attribute3);
        }
        XmlReader.Element childByName = element.getChildByName(Application.s("ਃ"));
        if (childByName != null) {
            loadProperties(tiledMapTile.getProperties(), childByName);
        }
    }

    protected AnimatedTiledMapTile createAnimatedTile(TiledMapTileSet tiledMapTileSet, TiledMapTile tiledMapTile, XmlReader.Element element, int i4) {
        XmlReader.Element childByName = element.getChildByName(Application.s("\u0a04"));
        if (childByName == null) {
            return null;
        }
        Array array = new Array();
        IntArray intArray = new IntArray();
        Array.ArrayIterator<XmlReader.Element> it = childByName.getChildrenByName(Application.s("ਅ")).iterator();
        while (it.hasNext()) {
            XmlReader.Element next = it.next();
            array.add((StaticTiledMapTile) tiledMapTileSet.getTile(next.getIntAttribute(Application.s("ਆ")) + i4));
            intArray.add(next.getIntAttribute(Application.s("ਇ")));
        }
        AnimatedTiledMapTile animatedTiledMapTile = new AnimatedTiledMapTile(intArray, (Array<StaticTiledMapTile>) array);
        animatedTiledMapTile.setId(tiledMapTile.getId());
        return animatedTiledMapTile;
    }

    @Override // com.badlogic.gdx.assets.loaders.AssetLoader
    public Array<AssetDescriptor> getDependencies(String str, FileHandle fileHandle, P p4) {
        this.root = this.xml.parse(fileHandle);
        TextureLoader.TextureParameter textureParameter = new TextureLoader.TextureParameter();
        if (p4 != null) {
            textureParameter.genMipMaps = p4.generateMipMaps;
            textureParameter.minFilter = p4.textureMinFilter;
            textureParameter.magFilter = p4.textureMagFilter;
        }
        return getDependencyAssetDescriptors(fileHandle, textureParameter);
    }

    protected XmlReader.Element getPropertyByName(XmlReader.Element element, String str) {
        Array.ArrayIterator<XmlReader.Element> it = element.getChildrenByNameRecursively(Application.s("ਈ")).iterator();
        while (it.hasNext()) {
            XmlReader.Element next = it.next();
            if (str.equals(next.getAttribute(Application.s("ਉ")))) {
                return next;
            }
        }
        return null;
    }

    protected void loadBasicLayerInfo(MapLayer mapLayer, XmlReader.Element element) {
        String attribute = element.getAttribute(Application.s("ਉ"), null);
        float parseFloat = Float.parseFloat(element.getAttribute(Application.s("ਊ"), Application.s("\u0a0b")));
        String attribute2 = element.getAttribute(Application.s("\u0a0c"), Application.s("\u0a0d"));
        boolean z4 = element.getIntAttribute(Application.s("\u0a0e"), 1) == 1;
        float floatAttribute = element.getFloatAttribute(Application.s("ਏ"), 0.0f);
        float floatAttribute2 = element.getFloatAttribute(Application.s("ਐ"), 0.0f);
        float floatAttribute3 = element.getFloatAttribute(Application.s("\u0a11"), 1.0f);
        float floatAttribute4 = element.getFloatAttribute(Application.s("\u0a12"), 1.0f);
        mapLayer.setName(attribute);
        mapLayer.setOpacity(parseFloat);
        mapLayer.setVisible(z4);
        mapLayer.setOffsetX(floatAttribute);
        mapLayer.setOffsetY(floatAttribute2);
        mapLayer.setParallaxX(floatAttribute3);
        mapLayer.setParallaxY(floatAttribute4);
        mapLayer.setTintColor(Color.valueOf(BaseTiledMapLoader.tiledColorToLibGDXColor(attribute2)));
    }

    protected void loadClassProperties(String str, MapProperties mapProperties, XmlReader.Element element) {
        ObjectMap<String, Array<BaseTiledMapLoader.ProjectClassMember>> objectMap = this.projectClassInfo;
        if (objectMap == null) {
            throw new GdxRuntimeException(Application.s("ਗ"));
        }
        if (objectMap.isEmpty()) {
            throw new GdxRuntimeException(Application.s("ਖ"));
        }
        Array<BaseTiledMapLoader.ProjectClassMember> array = this.projectClassInfo.get(str);
        if (array == null) {
            throw new GdxRuntimeException(Application.s("ਔ") + str + Application.s("ਕ"));
        }
        Array.ArrayIterator<BaseTiledMapLoader.ProjectClassMember> it = array.iterator();
        while (it.hasNext()) {
            BaseTiledMapLoader.ProjectClassMember next = it.next();
            String str2 = next.name;
            XmlReader.Element propertyByName = element == null ? null : getPropertyByName(element, str2);
            String str3 = next.type;
            str3.hashCode();
            if (str3.equals(Application.s("\u09ff"))) {
                loadObjectProperty(mapProperties, str2, propertyByName == null ? next.defaultValue.asString() : getPropertyValue(propertyByName));
            } else if (str3.equals(Application.s("ਓ"))) {
                MapProperties mapProperties2 = new MapProperties();
                String str4 = next.propertyType;
                mapProperties2.put(Application.s("ਂ"), str4);
                mapProperties.put(str2, mapProperties2);
                if (propertyByName == null) {
                    loadJsonClassProperties(str4, mapProperties2, next.defaultValue);
                } else {
                    loadClassProperties(str4, mapProperties2, propertyByName);
                }
            } else {
                loadBasicProperty(mapProperties, str2, propertyByName == null ? next.defaultValue.asString() : getPropertyValue(propertyByName), next.type);
            }
        }
    }

    protected void loadImageLayer(TiledMap tiledMap, MapLayers mapLayers, XmlReader.Element element, FileHandle fileHandle, ImageResolver imageResolver) {
        TextureRegion textureRegion;
        if (element.getName().equals(Application.s("ਘ"))) {
            String s4 = Application.s("ਏ");
            boolean hasAttribute = element.hasAttribute(s4);
            String s5 = Application.s("ਙ");
            float parseFloat = hasAttribute ? Float.parseFloat(element.getAttribute(s4, s5)) : Float.parseFloat(element.getAttribute(Application.s("ਚ"), s5));
            String s6 = Application.s("ਐ");
            float parseFloat2 = element.hasAttribute(s6) ? Float.parseFloat(element.getAttribute(s6, s5)) : Float.parseFloat(element.getAttribute(Application.s("ਛ"), s5));
            if (this.flipY) {
                parseFloat2 = this.mapHeightInPixels - parseFloat2;
            }
            boolean z4 = element.getIntAttribute(Application.s("ਜ"), 0) == 1;
            boolean z5 = element.getIntAttribute(Application.s("ਝ"), 0) == 1;
            XmlReader.Element childByName = element.getChildByName(Application.s("ਞ"));
            if (childByName != null) {
                textureRegion = imageResolver.getImage(BaseTiledMapLoader.getRelativeFileHandle(fileHandle, childByName.getAttribute(Application.s("ਟ"))).path());
                parseFloat2 -= textureRegion.getRegionHeight();
            } else {
                textureRegion = null;
            }
            TiledMapImageLayer tiledMapImageLayer = new TiledMapImageLayer(textureRegion, parseFloat, parseFloat2, z4, z5);
            loadBasicLayerInfo(tiledMapImageLayer, element);
            XmlReader.Element childByName2 = element.getChildByName(Application.s("ਃ"));
            if (childByName2 != null) {
                loadProperties(tiledMapImageLayer.getProperties(), childByName2);
            }
            mapLayers.add(tiledMapImageLayer);
        }
    }

    protected void loadLayer(TiledMap tiledMap, MapLayers mapLayers, XmlReader.Element element, FileHandle fileHandle, ImageResolver imageResolver) {
        String name = element.getName();
        if (name.equals(Application.s("ਠ"))) {
            loadLayerGroup(tiledMap, mapLayers, element, fileHandle, imageResolver);
            return;
        }
        if (name.equals(Application.s("ਡ"))) {
            loadTileLayer(tiledMap, mapLayers, element);
        } else if (name.equals(Application.s("৾"))) {
            loadObjectGroup(tiledMap, mapLayers, element);
        } else if (name.equals(Application.s("ਘ"))) {
            loadImageLayer(tiledMap, mapLayers, element, fileHandle, imageResolver);
        }
    }

    protected void loadLayerGroup(TiledMap tiledMap, MapLayers mapLayers, XmlReader.Element element, FileHandle fileHandle, ImageResolver imageResolver) {
        if (element.getName().equals(Application.s("ਠ"))) {
            MapGroupLayer mapGroupLayer = new MapGroupLayer();
            loadBasicLayerInfo(mapGroupLayer, element);
            XmlReader.Element childByName = element.getChildByName(Application.s("ਃ"));
            if (childByName != null) {
                loadProperties(mapGroupLayer.getProperties(), childByName);
            }
            int childCount = element.getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                loadLayer(tiledMap, mapGroupLayer.getLayers(), element.getChild(i4), fileHandle, imageResolver);
            }
            Iterator<MapLayer> it = mapGroupLayer.getLayers().iterator();
            while (it.hasNext()) {
                it.next().setParent(mapGroupLayer);
            }
            mapLayers.add(mapGroupLayer);
        }
    }

    protected void loadObject(TiledMap tiledMap, MapLayer mapLayer, XmlReader.Element element) {
        loadObject(tiledMap, mapLayer.getObjects(), element, this.mapHeightInPixels);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void loadObject(com.badlogic.gdx.maps.tiled.TiledMap r23, com.badlogic.gdx.maps.MapObjects r24, com.badlogic.gdx.utils.XmlReader.Element r25, float r26) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.maps.tiled.BaseTmxMapLoader.loadObject(com.badlogic.gdx.maps.tiled.TiledMap, com.badlogic.gdx.maps.MapObjects, com.badlogic.gdx.utils.XmlReader$Element, float):void");
    }

    protected void loadObject(TiledMap tiledMap, TiledMapTile tiledMapTile, XmlReader.Element element) {
        loadObject(tiledMap, tiledMapTile.getObjects(), element, tiledMapTile.getTextureRegion().getRegionHeight());
    }

    protected void loadObjectGroup(TiledMap tiledMap, MapLayers mapLayers, XmlReader.Element element) {
        if (element.getName().equals(Application.s("৾"))) {
            MapLayer mapLayer = new MapLayer();
            loadBasicLayerInfo(mapLayer, element);
            XmlReader.Element childByName = element.getChildByName(Application.s("ਃ"));
            if (childByName != null) {
                loadProperties(mapLayer.getProperties(), childByName);
            }
            Array.ArrayIterator<XmlReader.Element> it = element.getChildrenByName(Application.s("\u09ff")).iterator();
            while (it.hasNext()) {
                loadObject(tiledMap, mapLayer, it.next());
            }
            mapLayers.add(mapLayer);
        }
    }

    protected void loadProperties(MapProperties mapProperties, XmlReader.Element element) {
        if (element == null) {
            return;
        }
        String name = element.getName();
        String s4 = Application.s("ਃ");
        if (name.equals(s4)) {
            Array.ArrayIterator<XmlReader.Element> it = element.getChildrenByName(Application.s("ਈ")).iterator();
            while (it.hasNext()) {
                XmlReader.Element next = it.next();
                String attribute = next.getAttribute(Application.s("ਉ"), null);
                String propertyValue = getPropertyValue(next);
                String s5 = Application.s("ਂ");
                String attribute2 = next.getAttribute(s5, null);
                if (Application.s("\u09ff").equals(attribute2)) {
                    loadObjectProperty(mapProperties, attribute, propertyValue);
                } else if (Application.s("ਓ").equals(attribute2)) {
                    MapProperties mapProperties2 = new MapProperties();
                    String attribute3 = next.getAttribute(Application.s("ਬ"));
                    mapProperties2.put(s5, attribute3);
                    mapProperties.put(attribute, mapProperties2);
                    loadClassProperties(attribute3, mapProperties2, next.getChildByName(s4));
                } else {
                    loadBasicProperty(mapProperties, attribute, propertyValue, attribute2);
                }
            }
        }
    }

    protected void loadTileLayer(TiledMap tiledMap, MapLayers mapLayers, XmlReader.Element element) {
        if (element.getName().equals(Application.s("ਡ"))) {
            int intAttribute = element.getIntAttribute(Application.s("ਢ"), 0);
            int intAttribute2 = element.getIntAttribute(Application.s("ਣ"), 0);
            TiledMapTileLayer tiledMapTileLayer = new TiledMapTileLayer(intAttribute, intAttribute2, ((Integer) tiledMap.getProperties().get(Application.s("ਭ"), Integer.class)).intValue(), ((Integer) tiledMap.getProperties().get(Application.s("ਮ"), Integer.class)).intValue());
            loadBasicLayerInfo(tiledMapTileLayer, element);
            int[] tileIds = getTileIds(element, intAttribute, intAttribute2);
            TiledMapTileSets tileSets = tiledMap.getTileSets();
            for (int i4 = 0; i4 < intAttribute2; i4++) {
                for (int i5 = 0; i5 < intAttribute; i5++) {
                    int i6 = tileIds[(i4 * intAttribute) + i5];
                    boolean z4 = (Integer.MIN_VALUE & i6) != 0;
                    boolean z5 = (1073741824 & i6) != 0;
                    boolean z6 = (536870912 & i6) != 0;
                    TiledMapTile tile = tileSets.getTile(i6 & 536870911);
                    if (tile != null) {
                        TiledMapTileLayer.Cell createTileLayerCell = createTileLayerCell(z4, z5, z6);
                        createTileLayerCell.setTile(tile);
                        tiledMapTileLayer.setCell(i5, this.flipY ? (intAttribute2 - 1) - i4 : i4, createTileLayerCell);
                    }
                }
            }
            XmlReader.Element childByName = element.getChildByName(Application.s("ਃ"));
            if (childByName != null) {
                loadProperties(tiledMapTileLayer.getProperties(), childByName);
            }
            mapLayers.add(tiledMapTileLayer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void loadTileSet(XmlReader.Element element, FileHandle fileHandle, ImageResolver imageResolver) {
        XmlReader.Element element2;
        FileHandle fileHandle2;
        String str;
        int i4;
        int i5;
        int i6;
        int i7;
        FileHandle fileHandle3;
        int i8;
        int i9;
        if (element.getName().equals(Application.s("ਯ"))) {
            String s4 = Application.s("ਰ");
            int intAttribute = element.getIntAttribute(s4, 1);
            String s5 = Application.s("ਟ");
            String attribute = element.getAttribute(s5, null);
            String s6 = Application.s("ਣ");
            String s7 = Application.s("ਢ");
            String s8 = Application.s("ਞ");
            String str2 = "";
            if (attribute != null) {
                FileHandle relativeFileHandle = BaseTiledMapLoader.getRelativeFileHandle(fileHandle, attribute);
                try {
                    element2 = this.xml.parse(relativeFileHandle);
                    XmlReader.Element childByName = element2.getChildByName(s8);
                    if (childByName != null) {
                        str2 = childByName.getAttribute(s5);
                        i8 = childByName.getIntAttribute(s7, 0);
                        i9 = childByName.getIntAttribute(s6, 0);
                        fileHandle3 = BaseTiledMapLoader.getRelativeFileHandle(relativeFileHandle, str2);
                    } else {
                        fileHandle3 = null;
                        i8 = 0;
                        i9 = 0;
                    }
                    fileHandle2 = fileHandle3;
                    i4 = i8;
                    i5 = i9;
                    str = str2;
                } catch (SerializationException unused) {
                    throw new GdxRuntimeException(Application.s("\u0a31"));
                }
            } else {
                XmlReader.Element childByName2 = element.getChildByName(s8);
                if (childByName2 != null) {
                    String attribute2 = childByName2.getAttribute(s5);
                    int intAttribute2 = childByName2.getIntAttribute(s7, 0);
                    element2 = element;
                    str = attribute2;
                    i5 = childByName2.getIntAttribute(s6, 0);
                    i4 = intAttribute2;
                    fileHandle2 = BaseTiledMapLoader.getRelativeFileHandle(fileHandle, attribute2);
                } else {
                    element2 = element;
                    fileHandle2 = null;
                    str = "";
                    i4 = 0;
                    i5 = 0;
                }
            }
            String str3 = element2.get(Application.s("ਉ"), null);
            int intAttribute3 = element2.getIntAttribute(Application.s("ਭ"), 0);
            int intAttribute4 = element2.getIntAttribute(Application.s("ਮ"), 0);
            int intAttribute5 = element2.getIntAttribute(Application.s("ਲ"), 0);
            int intAttribute6 = element2.getIntAttribute(Application.s("ਲ਼"), 0);
            XmlReader.Element childByName3 = element2.getChildByName(Application.s("\u0a34"));
            if (childByName3 != null) {
                int intAttribute7 = childByName3.getIntAttribute(Application.s("ਚ"), 0);
                i7 = childByName3.getIntAttribute(Application.s("ਛ"), 0);
                i6 = intAttribute7;
            } else {
                i6 = 0;
                i7 = 0;
            }
            TiledMapTileSet tiledMapTileSet = new TiledMapTileSet();
            tiledMapTileSet.setName(str3);
            MapProperties properties = tiledMapTileSet.getProperties();
            XmlReader.Element childByName4 = element2.getChildByName(Application.s("ਃ"));
            if (childByName4 != null) {
                loadProperties(properties, childByName4);
            }
            properties.put(s4, Integer.valueOf(intAttribute));
            Array<XmlReader.Element> childrenByName = element2.getChildrenByName(Application.s("ਵ"));
            TiledMapTileSet tiledMapTileSet2 = tiledMapTileSet;
            int i10 = intAttribute;
            addStaticTiles(fileHandle, imageResolver, tiledMapTileSet, element2, childrenByName, str3, intAttribute, intAttribute3, intAttribute4, intAttribute5, intAttribute6, attribute, i6, i7, str, i4, i5, fileHandle2);
            Array array = new Array();
            Array.ArrayIterator<XmlReader.Element> it = childrenByName.iterator();
            while (it.hasNext()) {
                XmlReader.Element next = it.next();
                int i11 = i10;
                TiledMapTileSet tiledMapTileSet3 = tiledMapTileSet2;
                TiledMapTile tile = tiledMapTileSet3.getTile(i11 + next.getIntAttribute(Application.s("ਫ"), 0));
                if (tile != null) {
                    AnimatedTiledMapTile createAnimatedTile = createAnimatedTile(tiledMapTileSet3, tile, next, i11);
                    if (createAnimatedTile != null) {
                        array.add(createAnimatedTile);
                        tile = createAnimatedTile;
                    }
                    addTileProperties(tile, next);
                    addTileObjectGroup(tile, next);
                }
                tiledMapTileSet2 = tiledMapTileSet3;
                i10 = i11;
            }
            TiledMapTileSet tiledMapTileSet4 = tiledMapTileSet2;
            Array.ArrayIterator it2 = array.iterator();
            while (it2.hasNext()) {
                AnimatedTiledMapTile animatedTiledMapTile = (AnimatedTiledMapTile) it2.next();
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
        XmlReader.Element element = this.root;
        String s4 = Application.s("ਸ਼");
        String attribute = element.getAttribute(s4, null);
        XmlReader.Element element2 = this.root;
        String s5 = Application.s("ਢ");
        int intAttribute = element2.getIntAttribute(s5, 0);
        XmlReader.Element element3 = this.root;
        String s6 = Application.s("ਣ");
        int intAttribute2 = element3.getIntAttribute(s6, 0);
        XmlReader.Element element4 = this.root;
        String s7 = Application.s("ਭ");
        int intAttribute3 = element4.getIntAttribute(s7, 0);
        XmlReader.Element element5 = this.root;
        String s8 = Application.s("ਮ");
        int intAttribute4 = element5.getIntAttribute(s8, 0);
        XmlReader.Element element6 = this.root;
        String s9 = Application.s("\u0a37");
        int intAttribute5 = element6.getIntAttribute(s9, 0);
        XmlReader.Element element7 = this.root;
        String s10 = Application.s("ਸ");
        String attribute2 = element7.getAttribute(s10, null);
        XmlReader.Element element8 = this.root;
        String s11 = Application.s("ਹ");
        String attribute3 = element8.getAttribute(s11, null);
        XmlReader.Element element9 = this.root;
        String s12 = Application.s("\u0a3a");
        String attribute4 = element9.getAttribute(s12, null);
        MapProperties properties = this.map.getProperties();
        if (attribute != null) {
            properties.put(s4, attribute);
        }
        properties.put(s5, Integer.valueOf(intAttribute));
        properties.put(s6, Integer.valueOf(intAttribute2));
        properties.put(s7, Integer.valueOf(intAttribute3));
        properties.put(s8, Integer.valueOf(intAttribute4));
        properties.put(s9, Integer.valueOf(intAttribute5));
        if (attribute2 != null) {
            properties.put(s10, attribute2);
        }
        if (attribute3 != null) {
            properties.put(s11, attribute3);
        }
        if (attribute4 != null) {
            properties.put(s12, attribute4);
        }
        this.mapTileWidth = intAttribute3;
        this.mapTileHeight = intAttribute4;
        this.mapWidthInPixels = intAttribute * intAttribute3;
        this.mapHeightInPixels = intAttribute2 * intAttribute4;
        if (attribute != null && Application.s("\u0a3b").equals(attribute) && intAttribute2 > 1) {
            this.mapWidthInPixels += intAttribute3 / 2;
            this.mapHeightInPixels = (this.mapHeightInPixels / 2) + (intAttribute4 / 2);
        }
        XmlReader.Element childByName = this.root.getChildByName(Application.s("ਃ"));
        if (childByName != null) {
            loadProperties(this.map.getProperties(), childByName);
        }
        Array.ArrayIterator<XmlReader.Element> it = this.root.getChildrenByName(Application.s("ਯ")).iterator();
        while (it.hasNext()) {
            XmlReader.Element next = it.next();
            loadTileSet(next, fileHandle, imageResolver);
            this.root.removeChild(next);
        }
        int childCount = this.root.getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            XmlReader.Element child = this.root.getChild(i4);
            TiledMap tiledMap = this.map;
            loadLayer(tiledMap, tiledMap.getLayers(), child, fileHandle, imageResolver);
        }
        Array byType = this.map.getLayers().getByType(MapGroupLayer.class);
        while (byType.notEmpty()) {
            MapGroupLayer mapGroupLayer = (MapGroupLayer) byType.first();
            byType.removeIndex(0);
            Iterator<MapLayer> it2 = mapGroupLayer.getLayers().iterator();
            while (it2.hasNext()) {
                MapLayer next2 = it2.next();
                next2.setParallaxX(next2.getParallaxX() * mapGroupLayer.getParallaxX());
                next2.setParallaxY(next2.getParallaxY() * mapGroupLayer.getParallaxY());
                if (next2 instanceof MapGroupLayer) {
                    byType.add((MapGroupLayer) next2);
                }
            }
        }
        Array.ArrayIterator<Runnable> it3 = this.runOnEndOfLoadTiled.iterator();
        while (it3.hasNext()) {
            it3.next().run();
        }
        this.runOnEndOfLoadTiled = null;
        return this.map;
    }
}
