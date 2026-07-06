package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.ObjectSet;
import com.badlogic.gdx.utils.StreamUtils;
import com.google.android.play.core.common.Application;
import java.io.BufferedReader;
import java.util.Comparator;

/* loaded from: classes.dex */
public class TextureAtlas implements Disposable {
    private final Array<AtlasRegion> regions;
    private final ObjectSet<Texture> textures;

    /* loaded from: classes.dex */
    public static class AtlasRegion extends TextureRegion {
        public int degrees;
        public int index;
        public String name;

        @Null
        public String[] names;
        public float offsetX;
        public float offsetY;
        public int originalHeight;
        public int originalWidth;
        public int packedHeight;
        public int packedWidth;
        public boolean rotate;

        @Null
        public int[][] values;

        public AtlasRegion(Texture texture, int i4, int i5, int i6, int i7) {
            super(texture, i4, i5, i6, i7);
            this.index = -1;
            this.originalWidth = i6;
            this.originalHeight = i7;
            this.packedWidth = i6;
            this.packedHeight = i7;
        }

        public AtlasRegion(AtlasRegion atlasRegion) {
            this.index = -1;
            setRegion(atlasRegion);
            this.index = atlasRegion.index;
            this.name = atlasRegion.name;
            this.offsetX = atlasRegion.offsetX;
            this.offsetY = atlasRegion.offsetY;
            this.packedWidth = atlasRegion.packedWidth;
            this.packedHeight = atlasRegion.packedHeight;
            this.originalWidth = atlasRegion.originalWidth;
            this.originalHeight = atlasRegion.originalHeight;
            this.rotate = atlasRegion.rotate;
            this.degrees = atlasRegion.degrees;
            this.names = atlasRegion.names;
            this.values = atlasRegion.values;
        }

        public AtlasRegion(TextureRegion textureRegion) {
            this.index = -1;
            setRegion(textureRegion);
            this.packedWidth = textureRegion.getRegionWidth();
            int regionHeight = textureRegion.getRegionHeight();
            this.packedHeight = regionHeight;
            this.originalWidth = this.packedWidth;
            this.originalHeight = regionHeight;
        }

        @Null
        public int[] findValue(String str) {
            String[] strArr = this.names;
            if (strArr == null) {
                return null;
            }
            int length = strArr.length;
            for (int i4 = 0; i4 < length; i4++) {
                if (str.equals(this.names[i4])) {
                    return this.values[i4];
                }
            }
            return null;
        }

        @Override // com.badlogic.gdx.graphics.g2d.TextureRegion
        public void flip(boolean z4, boolean z5) {
            super.flip(z4, z5);
            if (z4) {
                this.offsetX = (this.originalWidth - this.offsetX) - getRotatedPackedWidth();
            }
            if (z5) {
                this.offsetY = (this.originalHeight - this.offsetY) - getRotatedPackedHeight();
            }
        }

        public float getRotatedPackedHeight() {
            return this.rotate ? this.packedWidth : this.packedHeight;
        }

        public float getRotatedPackedWidth() {
            return this.rotate ? this.packedHeight : this.packedWidth;
        }

        public String toString() {
            return this.name;
        }
    }

    /* loaded from: classes.dex */
    public static class AtlasSprite extends Sprite {
        float originalOffsetX;
        float originalOffsetY;
        final AtlasRegion region;

        public AtlasSprite(AtlasRegion atlasRegion) {
            this.region = new AtlasRegion(atlasRegion);
            this.originalOffsetX = atlasRegion.offsetX;
            this.originalOffsetY = atlasRegion.offsetY;
            setRegion(atlasRegion);
            setOrigin(atlasRegion.originalWidth / 2.0f, atlasRegion.originalHeight / 2.0f);
            int regionWidth = atlasRegion.getRegionWidth();
            int regionHeight = atlasRegion.getRegionHeight();
            if (atlasRegion.rotate) {
                super.rotate90(true);
                super.setBounds(atlasRegion.offsetX, atlasRegion.offsetY, regionHeight, regionWidth);
            } else {
                super.setBounds(atlasRegion.offsetX, atlasRegion.offsetY, regionWidth, regionHeight);
            }
            setColor(1.0f, 1.0f, 1.0f, 1.0f);
        }

        public AtlasSprite(AtlasSprite atlasSprite) {
            this.region = atlasSprite.region;
            this.originalOffsetX = atlasSprite.originalOffsetX;
            this.originalOffsetY = atlasSprite.originalOffsetY;
            set(atlasSprite);
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite, com.badlogic.gdx.graphics.g2d.TextureRegion
        public void flip(boolean z4, boolean z5) {
            if (this.region.rotate) {
                super.flip(z5, z4);
            } else {
                super.flip(z4, z5);
            }
            float originX = getOriginX();
            float originY = getOriginY();
            AtlasRegion atlasRegion = this.region;
            float f4 = atlasRegion.offsetX;
            float f5 = atlasRegion.offsetY;
            float widthRatio = getWidthRatio();
            float heightRatio = getHeightRatio();
            AtlasRegion atlasRegion2 = this.region;
            atlasRegion2.offsetX = this.originalOffsetX;
            atlasRegion2.offsetY = this.originalOffsetY;
            atlasRegion2.flip(z4, z5);
            AtlasRegion atlasRegion3 = this.region;
            float f6 = atlasRegion3.offsetX;
            this.originalOffsetX = f6;
            float f7 = atlasRegion3.offsetY;
            this.originalOffsetY = f7;
            float f8 = f6 * widthRatio;
            atlasRegion3.offsetX = f8;
            float f9 = f7 * heightRatio;
            atlasRegion3.offsetY = f9;
            translate(f8 - f4, f9 - f5);
            setOrigin(originX, originY);
        }

        public AtlasRegion getAtlasRegion() {
            return this.region;
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public float getHeight() {
            return (super.getHeight() / this.region.getRotatedPackedHeight()) * this.region.originalHeight;
        }

        public float getHeightRatio() {
            return super.getHeight() / this.region.getRotatedPackedHeight();
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public float getOriginX() {
            return super.getOriginX() + this.region.offsetX;
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public float getOriginY() {
            return super.getOriginY() + this.region.offsetY;
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public float getWidth() {
            return (super.getWidth() / this.region.getRotatedPackedWidth()) * this.region.originalWidth;
        }

        public float getWidthRatio() {
            return super.getWidth() / this.region.getRotatedPackedWidth();
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public float getX() {
            return super.getX() - this.region.offsetX;
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public float getY() {
            return super.getY() - this.region.offsetY;
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public void rotate90(boolean z4) {
            super.rotate90(z4);
            float originX = getOriginX();
            float originY = getOriginY();
            AtlasRegion atlasRegion = this.region;
            float f4 = atlasRegion.offsetX;
            float f5 = atlasRegion.offsetY;
            float widthRatio = getWidthRatio();
            float heightRatio = getHeightRatio();
            if (z4) {
                AtlasRegion atlasRegion2 = this.region;
                atlasRegion2.offsetX = f5;
                atlasRegion2.offsetY = ((atlasRegion2.originalHeight * heightRatio) - f4) - (atlasRegion2.packedWidth * widthRatio);
            } else {
                AtlasRegion atlasRegion3 = this.region;
                atlasRegion3.offsetX = ((atlasRegion3.originalWidth * widthRatio) - f5) - (atlasRegion3.packedHeight * heightRatio);
                atlasRegion3.offsetY = f4;
            }
            AtlasRegion atlasRegion4 = this.region;
            translate(atlasRegion4.offsetX - f4, atlasRegion4.offsetY - f5);
            setOrigin(originX, originY);
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public void setBounds(float f4, float f5, float f6, float f7) {
            AtlasRegion atlasRegion = this.region;
            float f8 = f6 / atlasRegion.originalWidth;
            float f9 = f7 / atlasRegion.originalHeight;
            float f10 = this.originalOffsetX * f8;
            atlasRegion.offsetX = f10;
            float f11 = this.originalOffsetY * f9;
            atlasRegion.offsetY = f11;
            boolean z4 = atlasRegion.rotate;
            super.setBounds(f4 + f10, f5 + f11, (z4 ? atlasRegion.packedHeight : atlasRegion.packedWidth) * f8, (z4 ? atlasRegion.packedWidth : atlasRegion.packedHeight) * f9);
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public void setOrigin(float f4, float f5) {
            AtlasRegion atlasRegion = this.region;
            super.setOrigin(f4 - atlasRegion.offsetX, f5 - atlasRegion.offsetY);
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public void setOriginCenter() {
            float f4 = this.width / 2.0f;
            AtlasRegion atlasRegion = this.region;
            super.setOrigin(f4 - atlasRegion.offsetX, (this.height / 2.0f) - atlasRegion.offsetY);
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public void setPosition(float f4, float f5) {
            AtlasRegion atlasRegion = this.region;
            super.setPosition(f4 + atlasRegion.offsetX, f5 + atlasRegion.offsetY);
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public void setSize(float f4, float f5) {
            setBounds(getX(), getY(), f4, f5);
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public void setX(float f4) {
            super.setX(f4 + this.region.offsetX);
        }

        @Override // com.badlogic.gdx.graphics.g2d.Sprite
        public void setY(float f4) {
            super.setY(f4 + this.region.offsetY);
        }

        public String toString() {
            return this.region.toString();
        }
    }

    /* loaded from: classes.dex */
    public static class TextureAtlasData {
        final Array<Page> pages = new Array<>();
        final Array<Region> regions = new Array<>();

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: classes.dex */
        public interface Field<T> {
            void parse(T t4);
        }

        /* loaded from: classes.dex */
        public static class Page {
            public Pixmap.Format format = Pixmap.Format.RGBA8888;
            public float height;
            public Texture.TextureFilter magFilter;
            public Texture.TextureFilter minFilter;
            public String name;
            public boolean pma;

            @Null
            public Texture texture;

            @Null
            public FileHandle textureFile;
            public Texture.TextureWrap uWrap;
            public boolean useMipMaps;
            public Texture.TextureWrap vWrap;
            public float width;

            public Page() {
                Texture.TextureFilter textureFilter = Texture.TextureFilter.Nearest;
                this.minFilter = textureFilter;
                this.magFilter = textureFilter;
                Texture.TextureWrap textureWrap = Texture.TextureWrap.ClampToEdge;
                this.uWrap = textureWrap;
                this.vWrap = textureWrap;
            }
        }

        /* loaded from: classes.dex */
        public static class Region {
            public int degrees;
            public boolean flip;
            public int height;
            public int index = -1;
            public int left;
            public String name;

            @Null
            public String[] names;
            public float offsetX;
            public float offsetY;
            public int originalHeight;
            public int originalWidth;
            public Page page;
            public boolean rotate;
            public int top;

            @Null
            public int[][] values;
            public int width;

            @Null
            public int[] findValue(String str) {
                String[] strArr = this.names;
                if (strArr == null) {
                    return null;
                }
                int length = strArr.length;
                for (int i4 = 0; i4 < length; i4++) {
                    if (str.equals(this.names[i4])) {
                        return this.values[i4];
                    }
                }
                return null;
            }
        }

        public TextureAtlasData() {
        }

        public TextureAtlasData(FileHandle fileHandle, FileHandle fileHandle2, boolean z4) {
            load(fileHandle, fileHandle2, z4);
        }

        private static int readEntry(String[] strArr, @Null String str) {
            int indexOf;
            if (str == null) {
                return 0;
            }
            String trim = str.trim();
            if (trim.length() == 0 || (indexOf = trim.indexOf(58)) == -1) {
                return 0;
            }
            strArr[0] = trim.substring(0, indexOf).trim();
            int i4 = 1;
            int i5 = indexOf + 1;
            while (true) {
                int indexOf2 = trim.indexOf(44, i5);
                if (indexOf2 == -1) {
                    strArr[i4] = trim.substring(i5).trim();
                    return i4;
                }
                strArr[i4] = trim.substring(i5, indexOf2).trim();
                i5 = indexOf2 + 1;
                if (i4 == 4) {
                    return 4;
                }
                i4++;
            }
        }

        public Array<Page> getPages() {
            return this.pages;
        }

        public Array<Region> getRegions() {
            return this.regions;
        }

        public void load(FileHandle fileHandle, FileHandle fileHandle2, boolean z4) {
            String str;
            String str2;
            boolean z5;
            final String[] strArr = new String[5];
            ObjectMap objectMap = new ObjectMap(15, 0.99f);
            Field<Page> field = new Field<Page>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.1
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Page page) {
                    page.width = Integer.parseInt(strArr[1]);
                    page.height = Integer.parseInt(strArr[2]);
                }
            };
            String s4 = Application.s("ܸ");
            objectMap.put(s4, field);
            objectMap.put(Application.s("ܹ"), new Field<Page>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.2
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Page page) {
                    page.format = Pixmap.Format.valueOf(strArr[1]);
                }
            });
            objectMap.put(Application.s("ܺ"), new Field<Page>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.3
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Page page) {
                    page.minFilter = Texture.TextureFilter.valueOf(strArr[1]);
                    page.magFilter = Texture.TextureFilter.valueOf(strArr[2]);
                    page.useMipMaps = page.minFilter.isMipMap();
                }
            });
            objectMap.put(Application.s("ܻ"), new Field<Page>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.4
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Page page) {
                    if (strArr[1].indexOf(120) != -1) {
                        page.uWrap = Texture.TextureWrap.Repeat;
                    }
                    if (strArr[1].indexOf(121) != -1) {
                        page.vWrap = Texture.TextureWrap.Repeat;
                    }
                }
            });
            objectMap.put(Application.s("ܼ"), new Field<Page>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.5
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Page page) {
                    page.pma = strArr[1].equals(Application.s("ܷ"));
                }
            });
            int i4 = 0;
            boolean z6 = true;
            final boolean[] zArr = {false};
            ObjectMap objectMap2 = new ObjectMap(127, 0.99f);
            objectMap2.put(Application.s("ܽ"), new Field<Region>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.6
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Region region) {
                    region.left = Integer.parseInt(strArr[1]);
                    region.top = Integer.parseInt(strArr[2]);
                }
            });
            objectMap2.put(s4, new Field<Region>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.7
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Region region) {
                    region.width = Integer.parseInt(strArr[1]);
                    region.height = Integer.parseInt(strArr[2]);
                }
            });
            objectMap2.put(Application.s("ܾ"), new Field<Region>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.8
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Region region) {
                    region.left = Integer.parseInt(strArr[1]);
                    region.top = Integer.parseInt(strArr[2]);
                    region.width = Integer.parseInt(strArr[3]);
                    region.height = Integer.parseInt(strArr[4]);
                }
            });
            objectMap2.put(Application.s("ܿ"), new Field<Region>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.9
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Region region) {
                    region.offsetX = Integer.parseInt(strArr[1]);
                    region.offsetY = Integer.parseInt(strArr[2]);
                }
            });
            objectMap2.put(Application.s("݀"), new Field<Region>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.10
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Region region) {
                    region.originalWidth = Integer.parseInt(strArr[1]);
                    region.originalHeight = Integer.parseInt(strArr[2]);
                }
            });
            objectMap2.put(Application.s("݁"), new Field<Region>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.11
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Region region) {
                    region.offsetX = Integer.parseInt(strArr[1]);
                    region.offsetY = Integer.parseInt(strArr[2]);
                    region.originalWidth = Integer.parseInt(strArr[3]);
                    region.originalHeight = Integer.parseInt(strArr[4]);
                }
            });
            objectMap2.put(Application.s("݂"), new Field<Region>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.12
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Region region) {
                    String str3 = strArr[1];
                    if (str3.equals(Application.s("ܵ"))) {
                        region.degrees = 90;
                    } else if (!str3.equals(Application.s("ܶ"))) {
                        region.degrees = Integer.parseInt(str3);
                    }
                    region.rotate = region.degrees == 90;
                }
            });
            objectMap2.put(Application.s("݃"), new Field<Region>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.13
                @Override // com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.Field
                public void parse(Region region) {
                    int parseInt = Integer.parseInt(strArr[1]);
                    region.index = parseInt;
                    if (parseInt != -1) {
                        zArr[0] = true;
                    }
                }
            });
            BufferedReader reader = fileHandle.reader(1024);
            try {
                try {
                    String readLine = reader.readLine();
                    while (readLine != null) {
                        try {
                            if (readLine.trim().length() != 0) {
                                break;
                            } else {
                                readLine = reader.readLine();
                            }
                        } catch (Exception e4) {
                            e = e4;
                            str = readLine;
                            StringBuilder sb = new StringBuilder();
                            sb.append(Application.s("݄"));
                            sb.append(fileHandle);
                            if (str == null) {
                                str2 = "";
                            } else {
                                str2 = Application.s("݅") + str;
                            }
                            sb.append(str2);
                            throw new GdxRuntimeException(sb.toString(), e);
                        }
                    }
                    while (readLine != null && readLine.trim().length() != 0 && readEntry(strArr, readLine) != 0) {
                        readLine = reader.readLine();
                    }
                    Page page = null;
                    Array array = null;
                    Array array2 = null;
                    while (readLine != null) {
                        if (readLine.trim().length() == 0) {
                            readLine = reader.readLine();
                            page = null;
                        } else if (page == null) {
                            page = new Page();
                            page.name = readLine;
                            page.textureFile = fileHandle2.child(readLine);
                            while (true) {
                                readLine = reader.readLine();
                                if (readEntry(strArr, readLine) == 0) {
                                    break;
                                }
                                Field field2 = (Field) objectMap.get(strArr[i4]);
                                if (field2 != null) {
                                    field2.parse(page);
                                }
                            }
                            this.pages.add(page);
                        } else {
                            Region region = new Region();
                            region.page = page;
                            region.name = readLine.trim();
                            if (z4) {
                                region.flip = z6;
                            }
                            while (true) {
                                readLine = reader.readLine();
                                int readEntry = readEntry(strArr, readLine);
                                if (readEntry == 0) {
                                    break;
                                }
                                Field field3 = (Field) objectMap2.get(strArr[i4]);
                                if (field3 != null) {
                                    field3.parse(region);
                                    z5 = true;
                                } else {
                                    if (array == null) {
                                        array = new Array(8);
                                        array2 = new Array(8);
                                    }
                                    array.add(strArr[i4]);
                                    int[] iArr = new int[readEntry];
                                    while (i4 < readEntry) {
                                        int i5 = i4 + 1;
                                        try {
                                            iArr[i4] = Integer.parseInt(strArr[i5]);
                                        } catch (NumberFormatException unused) {
                                        }
                                        i4 = i5;
                                    }
                                    z5 = true;
                                    array2.add(iArr);
                                }
                                z6 = z5;
                                i4 = 0;
                            }
                            if (region.originalWidth == 0 && region.originalHeight == 0) {
                                region.originalWidth = region.width;
                                region.originalHeight = region.height;
                            }
                            if (array != null && array.size > 0) {
                                region.names = (String[]) array.toArray(String.class);
                                region.values = (int[][]) array2.toArray(int[].class);
                                array.clear();
                                array2.clear();
                            }
                            this.regions.add(region);
                        }
                    }
                    StreamUtils.closeQuietly(reader);
                    if (zArr[i4]) {
                        this.regions.sort(new Comparator<Region>() { // from class: com.badlogic.gdx.graphics.g2d.TextureAtlas.TextureAtlasData.14
                            @Override // java.util.Comparator
                            public int compare(Region region2, Region region3) {
                                int i6 = region2.index;
                                if (i6 == -1) {
                                    i6 = Integer.MAX_VALUE;
                                }
                                int i7 = region3.index;
                                return i6 - (i7 != -1 ? i7 : Integer.MAX_VALUE);
                            }
                        });
                    }
                } catch (Throwable th) {
                    StreamUtils.closeQuietly(reader);
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                str = null;
            }
        }
    }

    public TextureAtlas() {
        this.textures = new ObjectSet<>(4);
        this.regions = new Array<>();
    }

    public TextureAtlas(FileHandle fileHandle) {
        this(fileHandle, fileHandle.parent());
    }

    public TextureAtlas(FileHandle fileHandle, FileHandle fileHandle2) {
        this(fileHandle, fileHandle2, false);
    }

    public TextureAtlas(FileHandle fileHandle, FileHandle fileHandle2, boolean z4) {
        this(new TextureAtlasData(fileHandle, fileHandle2, z4));
    }

    public TextureAtlas(FileHandle fileHandle, boolean z4) {
        this(fileHandle, fileHandle.parent(), z4);
    }

    public TextureAtlas(TextureAtlasData textureAtlasData) {
        this.textures = new ObjectSet<>(4);
        this.regions = new Array<>();
        load(textureAtlasData);
    }

    public TextureAtlas(String str) {
        this(Gdx.files.internal(str));
    }

    private Sprite newSprite(AtlasRegion atlasRegion) {
        if (atlasRegion.packedWidth != atlasRegion.originalWidth || atlasRegion.packedHeight != atlasRegion.originalHeight) {
            return new AtlasSprite(atlasRegion);
        }
        if (!atlasRegion.rotate) {
            return new Sprite(atlasRegion);
        }
        Sprite sprite = new Sprite(atlasRegion);
        sprite.setBounds(0.0f, 0.0f, atlasRegion.getRegionHeight(), atlasRegion.getRegionWidth());
        sprite.rotate90(true);
        return sprite;
    }

    public AtlasRegion addRegion(String str, Texture texture, int i4, int i5, int i6, int i7) {
        this.textures.add(texture);
        AtlasRegion atlasRegion = new AtlasRegion(texture, i4, i5, i6, i7);
        atlasRegion.name = str;
        this.regions.add(atlasRegion);
        return atlasRegion;
    }

    public AtlasRegion addRegion(String str, TextureRegion textureRegion) {
        this.textures.add(textureRegion.texture);
        AtlasRegion atlasRegion = new AtlasRegion(textureRegion);
        atlasRegion.name = str;
        this.regions.add(atlasRegion);
        return atlasRegion;
    }

    @Null
    public NinePatch createPatch(String str) {
        int i4 = this.regions.size;
        for (int i5 = 0; i5 < i4; i5++) {
            AtlasRegion atlasRegion = this.regions.get(i5);
            if (atlasRegion.name.equals(str)) {
                int[] findValue = atlasRegion.findValue(Application.s("݆"));
                if (findValue == null) {
                    throw new IllegalArgumentException(Application.s("݈") + str);
                }
                NinePatch ninePatch = new NinePatch(atlasRegion, findValue[0], findValue[1], findValue[2], findValue[3]);
                if (atlasRegion.findValue(Application.s("݇")) != null) {
                    ninePatch.setPadding(r0[0], r0[1], r0[2], r0[3]);
                }
                return ninePatch;
            }
        }
        return null;
    }

    @Null
    public Sprite createSprite(String str) {
        int i4 = this.regions.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (this.regions.get(i5).name.equals(str)) {
                return newSprite(this.regions.get(i5));
            }
        }
        return null;
    }

    @Null
    public Sprite createSprite(String str, int i4) {
        int i5 = this.regions.size;
        for (int i6 = 0; i6 < i5; i6++) {
            AtlasRegion atlasRegion = this.regions.get(i6);
            if (atlasRegion.index == i4 && atlasRegion.name.equals(str)) {
                return newSprite(this.regions.get(i6));
            }
        }
        return null;
    }

    public Array<Sprite> createSprites() {
        Array<Sprite> array = new Array<>(true, this.regions.size, Sprite.class);
        int i4 = this.regions.size;
        for (int i5 = 0; i5 < i4; i5++) {
            array.add(newSprite(this.regions.get(i5)));
        }
        return array;
    }

    public Array<Sprite> createSprites(String str) {
        Array<Sprite> array = new Array<>(Sprite.class);
        int i4 = this.regions.size;
        for (int i5 = 0; i5 < i4; i5++) {
            AtlasRegion atlasRegion = this.regions.get(i5);
            if (atlasRegion.name.equals(str)) {
                array.add(newSprite(atlasRegion));
            }
        }
        return array;
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        ObjectSet.ObjectSetIterator<Texture> it = this.textures.iterator();
        while (it.hasNext()) {
            it.next().dispose();
        }
        this.textures.clear(0);
    }

    @Null
    public AtlasRegion findRegion(String str) {
        int i4 = this.regions.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (this.regions.get(i5).name.equals(str)) {
                return this.regions.get(i5);
            }
        }
        return null;
    }

    @Null
    public AtlasRegion findRegion(String str, int i4) {
        int i5 = this.regions.size;
        for (int i6 = 0; i6 < i5; i6++) {
            AtlasRegion atlasRegion = this.regions.get(i6);
            if (atlasRegion.name.equals(str) && atlasRegion.index == i4) {
                return atlasRegion;
            }
        }
        return null;
    }

    public Array<AtlasRegion> findRegions(String str) {
        Array<AtlasRegion> array = new Array<>(AtlasRegion.class);
        int i4 = this.regions.size;
        for (int i5 = 0; i5 < i4; i5++) {
            AtlasRegion atlasRegion = this.regions.get(i5);
            if (atlasRegion.name.equals(str)) {
                array.add(new AtlasRegion(atlasRegion));
            }
        }
        return array;
    }

    public Array<AtlasRegion> getRegions() {
        return this.regions;
    }

    public ObjectSet<Texture> getTextures() {
        return this.textures;
    }

    public void load(TextureAtlasData textureAtlasData) {
        this.textures.ensureCapacity(textureAtlasData.pages.size);
        Array.ArrayIterator<TextureAtlasData.Page> it = textureAtlasData.pages.iterator();
        while (it.hasNext()) {
            TextureAtlasData.Page next = it.next();
            if (next.texture == null) {
                next.texture = new Texture(next.textureFile, next.format, next.useMipMaps);
            }
            next.texture.setFilter(next.minFilter, next.magFilter);
            next.texture.setWrap(next.uWrap, next.vWrap);
            this.textures.add(next.texture);
        }
        this.regions.ensureCapacity(textureAtlasData.regions.size);
        Array.ArrayIterator<TextureAtlasData.Region> it2 = textureAtlasData.regions.iterator();
        while (it2.hasNext()) {
            TextureAtlasData.Region next2 = it2.next();
            Texture texture = next2.page.texture;
            int i4 = next2.left;
            int i5 = next2.top;
            boolean z4 = next2.rotate;
            AtlasRegion atlasRegion = new AtlasRegion(texture, i4, i5, z4 ? next2.height : next2.width, z4 ? next2.width : next2.height);
            atlasRegion.index = next2.index;
            atlasRegion.name = next2.name;
            atlasRegion.offsetX = next2.offsetX;
            atlasRegion.offsetY = next2.offsetY;
            atlasRegion.originalHeight = next2.originalHeight;
            atlasRegion.originalWidth = next2.originalWidth;
            atlasRegion.rotate = next2.rotate;
            atlasRegion.degrees = next2.degrees;
            atlasRegion.names = next2.names;
            atlasRegion.values = next2.values;
            if (next2.flip) {
                atlasRegion.flip(false, true);
            }
            this.regions.add(atlasRegion);
        }
    }
}
