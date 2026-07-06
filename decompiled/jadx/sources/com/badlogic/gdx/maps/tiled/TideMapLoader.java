package com.badlogic.gdx.maps.tiled;

import com.badlogic.gdx.assets.AssetDescriptor;
import com.badlogic.gdx.assets.AssetLoaderParameters;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.assets.loaders.FileHandleResolver;
import com.badlogic.gdx.assets.loaders.SynchronousAssetLoader;
import com.badlogic.gdx.assets.loaders.resolvers.InternalFileHandleResolver;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.ImageResolver;
import com.badlogic.gdx.maps.MapProperties;
import com.badlogic.gdx.maps.tiled.TiledMapTileLayer;
import com.badlogic.gdx.maps.tiled.tiles.AnimatedTiledMapTile;
import com.badlogic.gdx.maps.tiled.tiles.StaticTiledMapTile;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.XmlReader;
import com.google.android.play.core.common.Application;
import java.io.IOException;
import java.util.Iterator;
import java.util.StringTokenizer;

/* loaded from: classes.dex */
public class TideMapLoader extends SynchronousAssetLoader<TiledMap, Parameters> {
    private XmlReader.Element root;
    private XmlReader xml;

    /* loaded from: classes.dex */
    public static class Parameters extends AssetLoaderParameters<TiledMap> {
    }

    public TideMapLoader() {
        super(new InternalFileHandleResolver());
        this.xml = new XmlReader();
    }

    public TideMapLoader(FileHandleResolver fileHandleResolver) {
        super(fileHandleResolver);
        this.xml = new XmlReader();
    }

    private static FileHandle getRelativeFileHandle(FileHandle fileHandle, String str) {
        StringTokenizer stringTokenizer = new StringTokenizer(str, Application.s("ઙ"));
        FileHandle parent = fileHandle.parent();
        while (stringTokenizer.hasMoreElements()) {
            String nextToken = stringTokenizer.nextToken();
            parent = nextToken.equals(Application.s("ચ")) ? parent.parent() : parent.child(nextToken);
        }
        return parent;
    }

    private void loadLayer(TiledMap tiledMap, XmlReader.Element element) {
        int i4;
        int i5;
        int i6;
        if (element.getName().equals(Application.s("છ"))) {
            String attribute = element.getAttribute(Application.s("જ"));
            String attribute2 = element.getAttribute(Application.s("ઝ"));
            XmlReader.Element childByName = element.getChildByName(Application.s("ઞ"));
            String attribute3 = childByName.getAttribute(Application.s("ટ"));
            String attribute4 = childByName.getAttribute(Application.s("ઠ"));
            String s4 = Application.s("ડ");
            String[] split = attribute3.split(s4);
            int i7 = 0;
            int parseInt = Integer.parseInt(split[0]);
            int parseInt2 = Integer.parseInt(split[1]);
            String[] split2 = attribute4.split(s4);
            TiledMapTileLayer tiledMapTileLayer = new TiledMapTileLayer(parseInt, parseInt2, Integer.parseInt(split2[0]), Integer.parseInt(split2[1]));
            tiledMapTileLayer.setName(attribute);
            tiledMapTileLayer.setVisible(attribute2.equalsIgnoreCase(Application.s("ઢ")));
            Array<XmlReader.Element> childrenByName = element.getChildByName(Application.s("ણ")).getChildrenByName(Application.s("ત"));
            TiledMapTileSets tileSets = tiledMap.getTileSets();
            int i8 = childrenByName.size;
            TiledMapTileSet tiledMapTileSet = null;
            int i9 = 0;
            int i10 = 0;
            while (i9 < i8) {
                XmlReader.Element element2 = childrenByName.get(i9);
                int i11 = (i8 - 1) - i9;
                int childCount = element2.getChildCount();
                int i12 = i7;
                int i13 = i12;
                while (i12 < childCount) {
                    XmlReader.Element child = element2.getChild(i12);
                    String name = child.getName();
                    String s5 = Application.s("થ");
                    boolean equals = name.equals(s5);
                    Array<XmlReader.Element> array = childrenByName;
                    int i14 = i8;
                    String s6 = Application.s("દ");
                    XmlReader.Element element3 = element2;
                    String s7 = Application.s("ધ");
                    if (equals) {
                        tiledMapTileSet = tileSets.getTileSet(child.getAttribute(s7));
                        i10 = ((Integer) tiledMapTileSet.getProperties().get(s6, Integer.class)).intValue();
                        i5 = i9;
                        i4 = childCount;
                    } else {
                        i4 = childCount;
                        if (name.equals(Application.s("ન"))) {
                            i13 += child.getIntAttribute(Application.s("\u0aa9"));
                        } else {
                            String s8 = Application.s("પ");
                            boolean equals2 = name.equals(s8);
                            String s9 = Application.s("ફ");
                            if (equals2) {
                                TiledMapTileLayer.Cell cell = new TiledMapTileLayer.Cell();
                                cell.setTile(tiledMapTileSet.getTile(child.getIntAttribute(s9) + i10));
                                tiledMapTileLayer.setCell(i13, i11, cell);
                                i13++;
                            } else {
                                TiledMapTileSet tiledMapTileSet2 = tiledMapTileSet;
                                if (name.equals(Application.s("બ"))) {
                                    int i15 = child.getInt(Application.s("ભ"));
                                    XmlReader.Element childByName2 = child.getChildByName(Application.s("મ"));
                                    Array array2 = new Array();
                                    int i16 = i10;
                                    int childCount2 = childByName2.getChildCount();
                                    i5 = i9;
                                    i6 = i12;
                                    TiledMapTileSet tiledMapTileSet3 = tiledMapTileSet2;
                                    int i17 = 0;
                                    while (i17 < childCount2) {
                                        int i18 = childCount2;
                                        XmlReader.Element child2 = childByName2.getChild(i17);
                                        XmlReader.Element element4 = childByName2;
                                        String name2 = child2.getName();
                                        if (name2.equals(s5)) {
                                            tiledMapTileSet3 = tileSets.getTileSet(child2.getAttribute(s7));
                                            i16 = ((Integer) tiledMapTileSet3.getProperties().get(s6, Integer.class)).intValue();
                                        } else if (name2.equals(s8)) {
                                            array2.add((StaticTiledMapTile) tiledMapTileSet3.getTile(i16 + child2.getIntAttribute(s9)));
                                        }
                                        i17++;
                                        childCount2 = i18;
                                        childByName2 = element4;
                                    }
                                    TiledMapTileLayer.Cell cell2 = new TiledMapTileLayer.Cell();
                                    cell2.setTile(new AnimatedTiledMapTile(i15 / 1000.0f, (Array<StaticTiledMapTile>) array2));
                                    tiledMapTileLayer.setCell(i13, i11, cell2);
                                    i13++;
                                    tiledMapTileSet = tiledMapTileSet3;
                                    i10 = i16;
                                } else {
                                    i5 = i9;
                                    i6 = i12;
                                    tiledMapTileSet = tiledMapTileSet2;
                                }
                                i12 = i6 + 1;
                                childCount = i4;
                                childrenByName = array;
                                i8 = i14;
                                element2 = element3;
                                i9 = i5;
                            }
                        }
                        i5 = i9;
                    }
                    i6 = i12;
                    i12 = i6 + 1;
                    childCount = i4;
                    childrenByName = array;
                    i8 = i14;
                    element2 = element3;
                    i9 = i5;
                }
                i9++;
                i7 = 0;
            }
            XmlReader.Element childByName3 = element.getChildByName(Application.s("ય"));
            if (childByName3 != null) {
                loadProperties(tiledMapTileLayer.getProperties(), childByName3);
            }
            tiledMap.getLayers().add(tiledMapTileLayer);
        }
    }

    private TiledMap loadMap(XmlReader.Element element, FileHandle fileHandle, ImageResolver imageResolver) {
        TiledMap tiledMap = new TiledMap();
        XmlReader.Element childByName = element.getChildByName(Application.s("ય"));
        if (childByName != null) {
            loadProperties(tiledMap.getProperties(), childByName);
        }
        Array.ArrayIterator<XmlReader.Element> it = element.getChildByName(Application.s("ર")).getChildrenByName(Application.s("થ")).iterator();
        while (it.hasNext()) {
            loadTileSheet(tiledMap, it.next(), fileHandle, imageResolver);
        }
        Array.ArrayIterator<XmlReader.Element> it2 = element.getChildByName(Application.s("\u0ab1")).getChildrenByName(Application.s("છ")).iterator();
        while (it2.hasNext()) {
            loadLayer(tiledMap, it2.next());
        }
        return tiledMap;
    }

    private void loadProperties(MapProperties mapProperties, XmlReader.Element element) {
        if (element.getName().equals(Application.s("ય"))) {
            Array.ArrayIterator<XmlReader.Element> it = element.getChildrenByName(Application.s("લ")).iterator();
            while (it.hasNext()) {
                XmlReader.Element next = it.next();
                String attribute = next.getAttribute(Application.s("ળ"), null);
                String attribute2 = next.getAttribute(Application.s("\u0ab4"), null);
                String text = next.getText();
                if (attribute2.equals(Application.s("વ"))) {
                    mapProperties.put(attribute, Integer.valueOf(Integer.parseInt(text)));
                } else if (attribute2.equals(Application.s("શ"))) {
                    mapProperties.put(attribute, text);
                } else if (attribute2.equals(Application.s("ષ"))) {
                    mapProperties.put(attribute, Boolean.valueOf(text.equalsIgnoreCase(Application.s("સ"))));
                } else {
                    mapProperties.put(attribute, text);
                }
            }
        }
    }

    private void loadTileSheet(TiledMap tiledMap, XmlReader.Element element, FileHandle fileHandle, ImageResolver imageResolver) {
        if (element.getName().equals(Application.s("થ"))) {
            String attribute = element.getAttribute(Application.s("જ"));
            element.getChildByName(Application.s("હ")).getText();
            String text = element.getChildByName(Application.s("\u0aba")).getText();
            XmlReader.Element childByName = element.getChildByName(Application.s("\u0abb"));
            String attribute2 = childByName.getAttribute(Application.s("઼"));
            String attribute3 = childByName.getAttribute(Application.s("ઠ"));
            String attribute4 = childByName.getAttribute(Application.s("ઽ"));
            childByName.getAttribute(Application.s("ા"));
            String s4 = Application.s("ડ");
            String[] split = attribute2.split(s4);
            Integer.parseInt(split[0]);
            int i4 = 1;
            Integer.parseInt(split[1]);
            String[] split2 = attribute3.split(s4);
            int parseInt = Integer.parseInt(split2[0]);
            int parseInt2 = Integer.parseInt(split2[1]);
            String[] split3 = attribute4.split(s4);
            int parseInt3 = Integer.parseInt(split3[0]);
            int parseInt4 = Integer.parseInt(split3[1]);
            String[] split4 = attribute4.split(s4);
            int parseInt5 = Integer.parseInt(split4[0]);
            int parseInt6 = Integer.parseInt(split4[1]);
            TextureRegion image = imageResolver.getImage(getRelativeFileHandle(fileHandle, text).path());
            TiledMapTileSets tileSets = tiledMap.getTileSets();
            Iterator<TiledMapTileSet> it = tileSets.iterator();
            while (it.hasNext()) {
                i4 += it.next().size();
            }
            TiledMapTileSet tiledMapTileSet = new TiledMapTileSet();
            tiledMapTileSet.setName(attribute);
            tiledMapTileSet.getProperties().put(Application.s("દ"), Integer.valueOf(i4));
            int regionWidth = image.getRegionWidth() - parseInt;
            int regionHeight = image.getRegionHeight() - parseInt2;
            int i5 = parseInt4;
            while (i5 <= regionHeight) {
                int i6 = parseInt3;
                while (i6 <= regionWidth) {
                    TextureRegion textureRegion = image;
                    TextureRegion textureRegion2 = image;
                    TiledMapTileSet tiledMapTileSet2 = tiledMapTileSet;
                    StaticTiledMapTile staticTiledMapTile = new StaticTiledMapTile(new TextureRegion(textureRegion, i6, i5, parseInt, parseInt2));
                    staticTiledMapTile.setId(i4);
                    tiledMapTileSet2.putTile(i4, staticTiledMapTile);
                    i6 += parseInt + parseInt5;
                    regionWidth = regionWidth;
                    tiledMapTileSet = tiledMapTileSet2;
                    i4++;
                    regionHeight = regionHeight;
                    image = textureRegion2;
                }
                i5 += parseInt2 + parseInt6;
                regionWidth = regionWidth;
                image = image;
            }
            TiledMapTileSet tiledMapTileSet3 = tiledMapTileSet;
            XmlReader.Element childByName2 = element.getChildByName(Application.s("ય"));
            if (childByName2 != null) {
                loadProperties(tiledMapTileSet3.getProperties(), childByName2);
            }
            tileSets.addTileSet(tiledMapTileSet3);
        }
    }

    private Array<FileHandle> loadTileSheets(XmlReader.Element element, FileHandle fileHandle) {
        Array<FileHandle> array = new Array<>();
        Array.ArrayIterator<XmlReader.Element> it = element.getChildByName(Application.s("ર")).getChildrenByName(Application.s("થ")).iterator();
        while (it.hasNext()) {
            array.add(getRelativeFileHandle(fileHandle, it.next().getChildByName(Application.s("\u0aba")).getText()));
        }
        return array;
    }

    @Override // com.badlogic.gdx.assets.loaders.AssetLoader
    public Array<AssetDescriptor> getDependencies(String str, FileHandle fileHandle, Parameters parameters) {
        Array<AssetDescriptor> array = new Array<>();
        try {
            XmlReader.Element parse = this.xml.parse(fileHandle);
            this.root = parse;
            Array.ArrayIterator<FileHandle> it = loadTileSheets(parse, fileHandle).iterator();
            while (it.hasNext()) {
                array.add(new AssetDescriptor(it.next().path(), Texture.class));
            }
            return array;
        } catch (IOException e4) {
            throw new GdxRuntimeException(Application.s("િ") + str + Application.s("ી"), e4);
        }
    }

    @Override // com.badlogic.gdx.assets.loaders.SynchronousAssetLoader
    public TiledMap load(AssetManager assetManager, String str, FileHandle fileHandle, Parameters parameters) {
        try {
            return loadMap(this.root, fileHandle, new ImageResolver.AssetManagerImageResolver(assetManager));
        } catch (Exception e4) {
            throw new GdxRuntimeException(Application.s("િ") + str + Application.s("ી"), e4);
        }
    }

    public TiledMap load(String str) {
        try {
            FileHandle resolve = resolve(str);
            this.root = this.xml.parse(resolve);
            ObjectMap objectMap = new ObjectMap();
            Array.ArrayIterator<FileHandle> it = loadTileSheets(this.root, resolve).iterator();
            while (it.hasNext()) {
                FileHandle next = it.next();
                objectMap.put(next.path(), new Texture(next));
            }
            TiledMap loadMap = loadMap(this.root, resolve, new ImageResolver.DirectImageResolver(objectMap));
            loadMap.setOwnedResources(objectMap.values().toArray());
            return loadMap;
        } catch (IOException e4) {
            throw new GdxRuntimeException(Application.s("િ") + str + Application.s("ી"), e4);
        }
    }
}
