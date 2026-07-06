package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.glutils.PixmapTextureData;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.OrderedMap;
import com.google.android.play.core.common.Application;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class PixmapPacker implements Disposable {
    static Pattern indexPattern = Pattern.compile(Application.s("۠"));
    int alphaThreshold;

    /* renamed from: c, reason: collision with root package name */
    private Color f8783c;
    boolean disposed;
    boolean duplicateBorder;
    PackStrategy packStrategy;
    boolean packToTexture;
    int padding;
    Pixmap.Format pageFormat;
    int pageHeight;
    int pageWidth;
    final Array<Page> pages;
    boolean stripWhitespaceX;
    boolean stripWhitespaceY;
    Color transparentColor;

    /* loaded from: classes.dex */
    public static class GuillotineStrategy implements PackStrategy {
        Comparator<Pixmap> comparator;

        /* loaded from: classes.dex */
        static class GuillotinePage extends Page {
            Node root;

            public GuillotinePage(PixmapPacker pixmapPacker) {
                super(pixmapPacker);
                Node node = new Node();
                this.root = node;
                Rectangle rectangle = node.rect;
                int i4 = pixmapPacker.padding;
                rectangle.f8836x = i4;
                rectangle.f8837y = i4;
                rectangle.width = pixmapPacker.pageWidth - (i4 * 2);
                rectangle.height = pixmapPacker.pageHeight - (i4 * 2);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static final class Node {
            public boolean full;
            public Node leftChild;
            public final Rectangle rect = new Rectangle();
            public Node rightChild;

            Node() {
            }
        }

        private Node insert(Node node, Rectangle rectangle) {
            Node node2;
            boolean z4 = node.full;
            if (!z4 && (node2 = node.leftChild) != null && node.rightChild != null) {
                Node insert = insert(node2, rectangle);
                return insert == null ? insert(node.rightChild, rectangle) : insert;
            }
            if (z4) {
                return null;
            }
            Rectangle rectangle2 = node.rect;
            float f4 = rectangle2.width;
            float f5 = rectangle.width;
            if (f4 == f5 && rectangle2.height == rectangle.height) {
                return node;
            }
            if (f4 < f5 || rectangle2.height < rectangle.height) {
                return null;
            }
            node.leftChild = new Node();
            Node node3 = new Node();
            node.rightChild = node3;
            Rectangle rectangle3 = node.rect;
            float f6 = rectangle3.width;
            float f7 = rectangle.width;
            int i4 = ((int) f6) - ((int) f7);
            float f8 = rectangle3.height;
            float f9 = rectangle.height;
            if (i4 > ((int) f8) - ((int) f9)) {
                Rectangle rectangle4 = node.leftChild.rect;
                rectangle4.f8836x = rectangle3.f8836x;
                rectangle4.f8837y = rectangle3.f8837y;
                rectangle4.width = f7;
                rectangle4.height = f8;
                Rectangle rectangle5 = node3.rect;
                float f10 = rectangle3.f8836x;
                float f11 = rectangle.width;
                rectangle5.f8836x = f10 + f11;
                rectangle5.f8837y = rectangle3.f8837y;
                rectangle5.width = rectangle3.width - f11;
                rectangle5.height = rectangle3.height;
            } else {
                Rectangle rectangle6 = node.leftChild.rect;
                rectangle6.f8836x = rectangle3.f8836x;
                rectangle6.f8837y = rectangle3.f8837y;
                rectangle6.width = f6;
                rectangle6.height = f9;
                Rectangle rectangle7 = node3.rect;
                rectangle7.f8836x = rectangle3.f8836x;
                float f12 = rectangle3.f8837y;
                float f13 = rectangle.height;
                rectangle7.f8837y = f12 + f13;
                rectangle7.width = rectangle3.width;
                rectangle7.height = rectangle3.height - f13;
            }
            return insert(node.leftChild, rectangle);
        }

        @Override // com.badlogic.gdx.graphics.g2d.PixmapPacker.PackStrategy
        public Page pack(PixmapPacker pixmapPacker, String str, Rectangle rectangle) {
            GuillotinePage guillotinePage;
            Array<Page> array = pixmapPacker.pages;
            if (array.size == 0) {
                guillotinePage = new GuillotinePage(pixmapPacker);
                pixmapPacker.pages.add(guillotinePage);
            } else {
                guillotinePage = (GuillotinePage) array.peek();
            }
            float f4 = pixmapPacker.padding;
            rectangle.width += f4;
            rectangle.height += f4;
            Node insert = insert(guillotinePage.root, rectangle);
            if (insert == null) {
                guillotinePage = new GuillotinePage(pixmapPacker);
                pixmapPacker.pages.add(guillotinePage);
                insert = insert(guillotinePage.root, rectangle);
            }
            insert.full = true;
            Rectangle rectangle2 = insert.rect;
            rectangle.set(rectangle2.f8836x, rectangle2.f8837y, rectangle2.width - f4, rectangle2.height - f4);
            return guillotinePage;
        }

        @Override // com.badlogic.gdx.graphics.g2d.PixmapPacker.PackStrategy
        public void sort(Array<Pixmap> array) {
            if (this.comparator == null) {
                this.comparator = new Comparator<Pixmap>() { // from class: com.badlogic.gdx.graphics.g2d.PixmapPacker.GuillotineStrategy.1
                    @Override // java.util.Comparator
                    public int compare(Pixmap pixmap, Pixmap pixmap2) {
                        return Math.max(pixmap.getWidth(), pixmap.getHeight()) - Math.max(pixmap2.getWidth(), pixmap2.getHeight());
                    }
                };
            }
            array.sort(this.comparator);
        }
    }

    /* loaded from: classes.dex */
    public interface PackStrategy {
        Page pack(PixmapPacker pixmapPacker, String str, Rectangle rectangle);

        void sort(Array<Pixmap> array);
    }

    /* loaded from: classes.dex */
    public static class Page {
        boolean dirty;
        Pixmap image;
        Texture texture;
        OrderedMap<String, PixmapPackerRectangle> rects = new OrderedMap<>();
        final Array<String> addedRects = new Array<>();

        public Page(PixmapPacker pixmapPacker) {
            Pixmap pixmap = new Pixmap(pixmapPacker.pageWidth, pixmapPacker.pageHeight, pixmapPacker.pageFormat);
            this.image = pixmap;
            pixmap.setBlending(Pixmap.Blending.None);
            this.image.setColor(pixmapPacker.getTransparentColor());
            this.image.fill();
        }

        public Pixmap getPixmap() {
            return this.image;
        }

        public OrderedMap<String, PixmapPackerRectangle> getRects() {
            return this.rects;
        }

        public Texture getTexture() {
            return this.texture;
        }

        public boolean updateTexture(Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, boolean z4) {
            Texture texture = this.texture;
            if (texture == null) {
                Pixmap pixmap = this.image;
                Texture texture2 = new Texture(new PixmapTextureData(pixmap, pixmap.getFormat(), z4, false, true)) { // from class: com.badlogic.gdx.graphics.g2d.PixmapPacker.Page.1
                    @Override // com.badlogic.gdx.graphics.Texture, com.badlogic.gdx.graphics.GLTexture, com.badlogic.gdx.utils.Disposable
                    public void dispose() {
                        super.dispose();
                        Page.this.image.dispose();
                    }
                };
                this.texture = texture2;
                texture2.setFilter(textureFilter, textureFilter2);
            } else {
                if (!this.dirty) {
                    return false;
                }
                texture.load(texture.getTextureData());
            }
            this.dirty = false;
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static class PixmapPackerRectangle extends Rectangle {
        public int offsetX;
        public int offsetY;
        public int originalHeight;
        public int originalWidth;
        public int[] pads;
        public Page page;
        public int[] splits;

        PixmapPackerRectangle(int i4, int i5, int i6, int i7) {
            super(i4, i5, i6, i7);
            this.offsetX = 0;
            this.offsetY = 0;
            this.originalWidth = i6;
            this.originalHeight = i7;
        }

        PixmapPackerRectangle(int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
            super(i4, i5, i6, i7);
            this.offsetX = i8;
            this.offsetY = i9;
            this.originalWidth = i10;
            this.originalHeight = i11;
        }
    }

    /* loaded from: classes.dex */
    public static class SkylineStrategy implements PackStrategy {
        Comparator<Pixmap> comparator;

        /* loaded from: classes.dex */
        static class SkylinePage extends Page {
            Array<Row> rows;

            /* loaded from: classes.dex */
            static class Row {
                int height;

                /* renamed from: x, reason: collision with root package name */
                int f8784x;

                /* renamed from: y, reason: collision with root package name */
                int f8785y;

                Row() {
                }
            }

            public SkylinePage(PixmapPacker pixmapPacker) {
                super(pixmapPacker);
                this.rows = new Array<>();
            }
        }

        @Override // com.badlogic.gdx.graphics.g2d.PixmapPacker.PackStrategy
        public Page pack(PixmapPacker pixmapPacker, String str, Rectangle rectangle) {
            int i4;
            int i5 = pixmapPacker.padding;
            int i6 = i5 * 2;
            int i7 = pixmapPacker.pageWidth - i6;
            int i8 = pixmapPacker.pageHeight - i6;
            int i9 = ((int) rectangle.width) + i5;
            int i10 = ((int) rectangle.height) + i5;
            int i11 = pixmapPacker.pages.size;
            for (int i12 = 0; i12 < i11; i12++) {
                SkylinePage skylinePage = (SkylinePage) pixmapPacker.pages.get(i12);
                int i13 = skylinePage.rows.size - 1;
                SkylinePage.Row row = null;
                for (int i14 = 0; i14 < i13; i14++) {
                    SkylinePage.Row row2 = skylinePage.rows.get(i14);
                    if (row2.f8784x + i9 < i7 && row2.f8785y + i10 < i8 && i10 <= (i4 = row2.height) && (row == null || i4 < row.height)) {
                        row = row2;
                    }
                }
                if (row == null) {
                    SkylinePage.Row peek = skylinePage.rows.peek();
                    int i15 = peek.f8785y;
                    if (i15 + i10 >= i8) {
                        continue;
                    } else if (peek.f8784x + i9 < i7) {
                        peek.height = Math.max(peek.height, i10);
                        row = peek;
                    } else if (i15 + peek.height + i10 < i8) {
                        row = new SkylinePage.Row();
                        row.f8785y = peek.f8785y + peek.height;
                        row.height = i10;
                        skylinePage.rows.add(row);
                    }
                }
                if (row != null) {
                    int i16 = row.f8784x;
                    rectangle.f8836x = i16;
                    rectangle.f8837y = row.f8785y;
                    row.f8784x = i16 + i9;
                    return skylinePage;
                }
            }
            SkylinePage skylinePage2 = new SkylinePage(pixmapPacker);
            pixmapPacker.pages.add(skylinePage2);
            SkylinePage.Row row3 = new SkylinePage.Row();
            row3.f8784x = i9 + i5;
            row3.f8785y = i5;
            row3.height = i10;
            skylinePage2.rows.add(row3);
            float f4 = i5;
            rectangle.f8836x = f4;
            rectangle.f8837y = f4;
            return skylinePage2;
        }

        @Override // com.badlogic.gdx.graphics.g2d.PixmapPacker.PackStrategy
        public void sort(Array<Pixmap> array) {
            if (this.comparator == null) {
                this.comparator = new Comparator<Pixmap>() { // from class: com.badlogic.gdx.graphics.g2d.PixmapPacker.SkylineStrategy.1
                    @Override // java.util.Comparator
                    public int compare(Pixmap pixmap, Pixmap pixmap2) {
                        return pixmap.getHeight() - pixmap2.getHeight();
                    }
                };
            }
            array.sort(this.comparator);
        }
    }

    public PixmapPacker(int i4, int i5, Pixmap.Format format, int i6, boolean z4) {
        this(i4, i5, format, i6, z4, false, false, new GuillotineStrategy());
    }

    public PixmapPacker(int i4, int i5, Pixmap.Format format, int i6, boolean z4, PackStrategy packStrategy) {
        this(i4, i5, format, i6, z4, false, false, packStrategy);
    }

    public PixmapPacker(int i4, int i5, Pixmap.Format format, int i6, boolean z4, boolean z5, boolean z6, PackStrategy packStrategy) {
        this.transparentColor = new Color(0.0f, 0.0f, 0.0f, 0.0f);
        this.pages = new Array<>();
        this.f8783c = new Color();
        this.pageWidth = i4;
        this.pageHeight = i5;
        this.pageFormat = format;
        this.padding = i6;
        this.duplicateBorder = z4;
        this.stripWhitespaceX = z5;
        this.stripWhitespaceY = z6;
        this.packStrategy = packStrategy;
    }

    private int[] getPads(Pixmap pixmap, int[] iArr) {
        int width;
        int height = pixmap.getHeight() - 1;
        int width2 = pixmap.getWidth() - 1;
        int splitPoint = getSplitPoint(pixmap, 1, height, true, true);
        int splitPoint2 = getSplitPoint(pixmap, width2, 1, true, false);
        int splitPoint3 = splitPoint != 0 ? getSplitPoint(pixmap, splitPoint + 1, height, false, true) : 0;
        int splitPoint4 = splitPoint2 != 0 ? getSplitPoint(pixmap, width2, splitPoint2 + 1, false, false) : 0;
        getSplitPoint(pixmap, splitPoint3 + 1, height, true, true);
        getSplitPoint(pixmap, width2, splitPoint4 + 1, true, false);
        if (splitPoint == 0 && splitPoint3 == 0 && splitPoint2 == 0 && splitPoint4 == 0) {
            return null;
        }
        int i4 = -1;
        if (splitPoint == 0 && splitPoint3 == 0) {
            width = -1;
            splitPoint = -1;
        } else if (splitPoint > 0) {
            splitPoint--;
            width = (pixmap.getWidth() - 2) - (splitPoint3 - 1);
        } else {
            width = pixmap.getWidth() - 2;
        }
        if (splitPoint2 == 0 && splitPoint4 == 0) {
            splitPoint2 = -1;
        } else if (splitPoint2 > 0) {
            splitPoint2--;
            i4 = (pixmap.getHeight() - 2) - (splitPoint4 - 1);
        } else {
            i4 = pixmap.getHeight() - 2;
        }
        int[] iArr2 = {splitPoint, width, splitPoint2, i4};
        if (iArr == null || !Arrays.equals(iArr2, iArr)) {
            return iArr2;
        }
        return null;
    }

    private int getSplitPoint(Pixmap pixmap, int i4, int i5, boolean z4, boolean z5) {
        int width = z5 ? pixmap.getWidth() : pixmap.getHeight();
        int i6 = z4 ? 255 : 0;
        for (int i7 = z5 ? i4 : i5; i7 != width; i7++) {
            if (z5) {
                i4 = i7;
            } else {
                i5 = i7;
            }
            this.f8783c.set(pixmap.getPixel(i4, i5));
            Color color = this.f8783c;
            int[] iArr = {(int) (color.f8773r * 255.0f), (int) (color.f8772g * 255.0f), (int) (color.f8771b * 255.0f), (int) (color.a * 255.0f)};
            int i8 = iArr[3];
            if (i8 == i6) {
                return i7;
            }
            if (!z4 && (iArr[0] != 0 || iArr[1] != 0 || iArr[2] != 0 || i8 != 255)) {
                PrintStream printStream = System.out;
                StringBuilder sb = new StringBuilder();
                sb.append(i4);
                sb.append(Application.s("ۡ"));
                sb.append(i5);
                String s4 = Application.s("ۢ");
                sb.append(s4);
                sb.append(iArr);
                sb.append(s4);
                printStream.println(sb.toString());
            }
        }
        return 0;
    }

    private int[] getSplits(Pixmap pixmap) {
        int width;
        int height;
        int splitPoint = getSplitPoint(pixmap, 1, 0, true, true);
        int splitPoint2 = getSplitPoint(pixmap, splitPoint, 0, false, true);
        int splitPoint3 = getSplitPoint(pixmap, 0, 1, true, false);
        int splitPoint4 = getSplitPoint(pixmap, 0, splitPoint3, false, false);
        getSplitPoint(pixmap, splitPoint2 + 1, 0, true, true);
        getSplitPoint(pixmap, 0, splitPoint4 + 1, true, false);
        if (splitPoint == 0 && splitPoint2 == 0 && splitPoint3 == 0 && splitPoint4 == 0) {
            return null;
        }
        if (splitPoint != 0) {
            splitPoint--;
            width = (pixmap.getWidth() - 2) - (splitPoint2 - 1);
        } else {
            width = pixmap.getWidth() - 2;
        }
        if (splitPoint3 != 0) {
            splitPoint3--;
            height = (pixmap.getHeight() - 2) - (splitPoint4 - 1);
        } else {
            height = pixmap.getHeight() - 2;
        }
        return new int[]{splitPoint, width, splitPoint3, height};
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public synchronized void dispose() {
        try {
            Array.ArrayIterator<Page> it = this.pages.iterator();
            while (it.hasNext()) {
                Page next = it.next();
                if (next.texture == null) {
                    next.image.dispose();
                }
            }
            this.disposed = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized TextureAtlas generateTextureAtlas(Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, boolean z4) {
        TextureAtlas textureAtlas;
        textureAtlas = new TextureAtlas();
        updateTextureAtlas(textureAtlas, textureFilter, textureFilter2, z4);
        return textureAtlas;
    }

    public boolean getDuplicateBorder() {
        return this.duplicateBorder;
    }

    public boolean getPackToTexture() {
        return this.packToTexture;
    }

    public int getPadding() {
        return this.padding;
    }

    public synchronized Page getPage(String str) {
        Array.ArrayIterator<Page> it = this.pages.iterator();
        while (it.hasNext()) {
            Page next = it.next();
            if (next.rects.get(str) != null) {
                return next;
            }
        }
        return null;
    }

    public Pixmap.Format getPageFormat() {
        return this.pageFormat;
    }

    public int getPageHeight() {
        return this.pageHeight;
    }

    public synchronized int getPageIndex(String str) {
        int i4 = 0;
        while (true) {
            Array<Page> array = this.pages;
            if (i4 >= array.size) {
                return -1;
            }
            if (array.get(i4).rects.get(str) != null) {
                return i4;
            }
            i4++;
        }
    }

    public int getPageWidth() {
        return this.pageWidth;
    }

    public Array<Page> getPages() {
        return this.pages;
    }

    public synchronized Rectangle getRect(String str) {
        Array.ArrayIterator<Page> it = this.pages.iterator();
        while (it.hasNext()) {
            PixmapPackerRectangle pixmapPackerRectangle = it.next().rects.get(str);
            if (pixmapPackerRectangle != null) {
                return pixmapPackerRectangle;
            }
        }
        return null;
    }

    public Color getTransparentColor() {
        return this.transparentColor;
    }

    public synchronized PixmapPackerRectangle pack(Pixmap pixmap) {
        return pack(null, pixmap);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x02cc, code lost:
    
        throw new com.badlogic.gdx.utils.GdxRuntimeException(com.google.android.play.core.common.Application.s("ۦ"));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized com.badlogic.gdx.graphics.g2d.PixmapPacker.PixmapPackerRectangle pack(java.lang.String r28, com.badlogic.gdx.graphics.Pixmap r29) {
        /*
            Method dump skipped, instructions count: 746
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.g2d.PixmapPacker.pack(java.lang.String, com.badlogic.gdx.graphics.Pixmap):com.badlogic.gdx.graphics.g2d.PixmapPacker$PixmapPackerRectangle");
    }

    public void setDuplicateBorder(boolean z4) {
        this.duplicateBorder = z4;
    }

    public void setPackToTexture(boolean z4) {
        this.packToTexture = z4;
    }

    public void setPadding(int i4) {
        this.padding = i4;
    }

    public void setPageFormat(Pixmap.Format format) {
        this.pageFormat = format;
    }

    public void setPageHeight(int i4) {
        this.pageHeight = i4;
    }

    public void setPageWidth(int i4) {
        this.pageWidth = i4;
    }

    public void setTransparentColor(Color color) {
        this.transparentColor.set(color);
    }

    public void sort(Array<Pixmap> array) {
        this.packStrategy.sort(array);
    }

    public synchronized void updatePageTextures(Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, boolean z4) {
        Array.ArrayIterator<Page> it = this.pages.iterator();
        while (it.hasNext()) {
            it.next().updateTexture(textureFilter, textureFilter2, z4);
        }
    }

    public synchronized void updateTextureAtlas(TextureAtlas textureAtlas, Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, boolean z4) {
        updateTextureAtlas(textureAtlas, textureFilter, textureFilter2, z4, true);
    }

    public synchronized void updateTextureAtlas(TextureAtlas textureAtlas, Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, boolean z4, boolean z5) {
        int i4;
        try {
            updatePageTextures(textureFilter, textureFilter2, z4);
            Array.ArrayIterator<Page> it = this.pages.iterator();
            while (it.hasNext()) {
                Page next = it.next();
                Array<String> array = next.addedRects;
                if (array.size > 0) {
                    Array.ArrayIterator<String> it2 = array.iterator();
                    while (it2.hasNext()) {
                        String next2 = it2.next();
                        PixmapPackerRectangle pixmapPackerRectangle = next.rects.get(next2);
                        TextureAtlas.AtlasRegion atlasRegion = new TextureAtlas.AtlasRegion(next.texture, (int) pixmapPackerRectangle.f8836x, (int) pixmapPackerRectangle.f8837y, (int) pixmapPackerRectangle.width, (int) pixmapPackerRectangle.height);
                        int[] iArr = pixmapPackerRectangle.splits;
                        if (iArr != null) {
                            atlasRegion.names = new String[]{Application.s("ۨ"), Application.s("۩")};
                            atlasRegion.values = new int[][]{iArr, pixmapPackerRectangle.pads};
                        }
                        if (z5) {
                            Matcher matcher = indexPattern.matcher(next2);
                            if (matcher.matches()) {
                                next2 = matcher.group(1);
                                i4 = Integer.parseInt(matcher.group(2));
                                atlasRegion.name = next2;
                                atlasRegion.index = i4;
                                atlasRegion.offsetX = pixmapPackerRectangle.offsetX;
                                int i5 = pixmapPackerRectangle.originalHeight;
                                atlasRegion.offsetY = (int) ((i5 - pixmapPackerRectangle.height) - pixmapPackerRectangle.offsetY);
                                atlasRegion.originalWidth = pixmapPackerRectangle.originalWidth;
                                atlasRegion.originalHeight = i5;
                                textureAtlas.getRegions().add(atlasRegion);
                            }
                        }
                        i4 = -1;
                        atlasRegion.name = next2;
                        atlasRegion.index = i4;
                        atlasRegion.offsetX = pixmapPackerRectangle.offsetX;
                        int i52 = pixmapPackerRectangle.originalHeight;
                        atlasRegion.offsetY = (int) ((i52 - pixmapPackerRectangle.height) - pixmapPackerRectangle.offsetY);
                        atlasRegion.originalWidth = pixmapPackerRectangle.originalWidth;
                        atlasRegion.originalHeight = i52;
                        textureAtlas.getRegions().add(atlasRegion);
                    }
                    next.addedRects.clear();
                    textureAtlas.getTextures().add(next.texture);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void updateTextureRegions(Array<TextureRegion> array, Texture.TextureFilter textureFilter, Texture.TextureFilter textureFilter2, boolean z4) {
        updatePageTextures(textureFilter, textureFilter2, z4);
        while (true) {
            int i4 = array.size;
            Array<Page> array2 = this.pages;
            if (i4 < array2.size) {
                array.add(new TextureRegion(array2.get(i4).texture));
            }
        }
    }
}
