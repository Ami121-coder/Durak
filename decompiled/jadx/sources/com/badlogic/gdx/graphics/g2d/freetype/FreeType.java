package com.badlogic.gdx.graphics.g2d.freetype;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL31;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.LongMap;
import com.badlogic.gdx.utils.SharedLibraryLoader;
import com.badlogic.gdx.utils.StreamUtils;
import com.google.android.play.core.common.Application;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.Iterator;

/* loaded from: classes.dex */
public class FreeType {
    public static int FT_ENCODING_NONE = 0;
    public static int FT_PIXEL_MODE_GRAY = 2;
    public static int FT_PIXEL_MODE_GRAY2 = 3;
    public static int FT_PIXEL_MODE_GRAY4 = 4;
    public static int FT_PIXEL_MODE_LCD = 5;
    public static int FT_PIXEL_MODE_LCD_V = 6;
    public static int FT_PIXEL_MODE_MONO = 1;
    public static int FT_PIXEL_MODE_NONE;
    public static int FT_ENCODING_MS_SYMBOL = encode('s', 'y', 'm', 'b');
    public static int FT_ENCODING_UNICODE = encode('u', 'n', 'i', 'c');
    public static int FT_ENCODING_SJIS = encode('s', 'j', 'i', 's');
    public static int FT_ENCODING_GB2312 = encode('g', 'b', ' ', ' ');
    public static int FT_ENCODING_BIG5 = encode('b', 'i', 'g', '5');
    public static int FT_ENCODING_WANSUNG = encode('w', 'a', 'n', 's');
    public static int FT_ENCODING_JOHAB = encode('j', 'o', 'h', 'a');
    public static int FT_ENCODING_ADOBE_STANDARD = encode('A', 'D', 'O', 'B');
    public static int FT_ENCODING_ADOBE_EXPERT = encode('A', 'D', 'B', 'E');
    public static int FT_ENCODING_ADOBE_CUSTOM = encode('A', 'D', 'B', 'C');
    public static int FT_ENCODING_ADOBE_LATIN_1 = encode('l', 'a', 't', '1');
    public static int FT_ENCODING_OLD_LATIN_2 = encode('l', 'a', 't', '2');
    public static int FT_ENCODING_APPLE_ROMAN = encode('a', 'r', 'm', 'n');
    public static int FT_FACE_FLAG_SCALABLE = 1;
    public static int FT_FACE_FLAG_FIXED_SIZES = 2;
    public static int FT_FACE_FLAG_FIXED_WIDTH = 4;
    public static int FT_FACE_FLAG_SFNT = 8;
    public static int FT_FACE_FLAG_HORIZONTAL = 16;
    public static int FT_FACE_FLAG_VERTICAL = 32;
    public static int FT_FACE_FLAG_KERNING = 64;
    public static int FT_FACE_FLAG_FAST_GLYPHS = 128;
    public static int FT_FACE_FLAG_MULTIPLE_MASTERS = 256;
    public static int FT_FACE_FLAG_GLYPH_NAMES = 512;
    public static int FT_FACE_FLAG_EXTERNAL_STREAM = 1024;
    public static int FT_FACE_FLAG_HINTER = GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT;
    public static int FT_FACE_FLAG_CID_KEYED = 4096;
    public static int FT_FACE_FLAG_TRICKY = GL31.GL_SHADER_STORAGE_BARRIER_BIT;
    public static int FT_STYLE_FLAG_ITALIC = 1;
    public static int FT_STYLE_FLAG_BOLD = 2;
    public static int FT_LOAD_DEFAULT = 0;
    public static int FT_LOAD_NO_SCALE = 1;
    public static int FT_LOAD_NO_HINTING = 2;
    public static int FT_LOAD_RENDER = 4;
    public static int FT_LOAD_NO_BITMAP = 8;
    public static int FT_LOAD_VERTICAL_LAYOUT = 16;
    public static int FT_LOAD_FORCE_AUTOHINT = 32;
    public static int FT_LOAD_CROP_BITMAP = 64;
    public static int FT_LOAD_PEDANTIC = 128;
    public static int FT_LOAD_IGNORE_GLOBAL_ADVANCE_WIDTH = 512;
    public static int FT_LOAD_NO_RECURSE = 1024;
    public static int FT_LOAD_IGNORE_TRANSFORM = GL31.GL_TRANSFORM_FEEDBACK_BARRIER_BIT;
    public static int FT_LOAD_MONOCHROME = 4096;
    public static int FT_LOAD_LINEAR_DESIGN = GL31.GL_SHADER_STORAGE_BARRIER_BIT;
    public static int FT_LOAD_NO_AUTOHINT = GL20.GL_COVERAGE_BUFFER_BIT_NV;
    public static int FT_LOAD_TARGET_NORMAL = 0;
    public static int FT_LOAD_TARGET_LIGHT = MeshBuilder.MAX_VERTICES;
    public static int FT_LOAD_TARGET_MONO = 131072;
    public static int FT_LOAD_TARGET_LCD = 196608;
    public static int FT_LOAD_TARGET_LCD_V = 262144;
    public static int FT_RENDER_MODE_NORMAL = 0;
    public static int FT_RENDER_MODE_LIGHT = 1;
    public static int FT_RENDER_MODE_MONO = 2;
    public static int FT_RENDER_MODE_LCD = 3;
    public static int FT_RENDER_MODE_LCD_V = 4;
    public static int FT_RENDER_MODE_MAX = 5;
    public static int FT_KERNING_DEFAULT = 0;
    public static int FT_KERNING_UNFITTED = 1;
    public static int FT_KERNING_UNSCALED = 2;
    public static int FT_STROKER_LINECAP_BUTT = 0;
    public static int FT_STROKER_LINECAP_ROUND = 1;
    public static int FT_STROKER_LINECAP_SQUARE = 2;
    public static int FT_STROKER_LINEJOIN_ROUND = 0;
    public static int FT_STROKER_LINEJOIN_BEVEL = 1;
    public static int FT_STROKER_LINEJOIN_MITER_VARIABLE = 2;
    public static int FT_STROKER_LINEJOIN_MITER = 2;
    public static int FT_STROKER_LINEJOIN_MITER_FIXED = 3;

    /* loaded from: classes.dex */
    public static class Bitmap extends Pointer {
        Bitmap(long j2) {
            super(j2);
        }

        private static native ByteBuffer getBuffer(long j2);

        private static native int getNumGray(long j2);

        private static native int getPitch(long j2);

        private static native int getPixelMode(long j2);

        private static native int getRows(long j2);

        private static native int getWidth(long j2);

        public ByteBuffer getBuffer() {
            return getRows() == 0 ? BufferUtils.newByteBuffer(1) : getBuffer(this.address);
        }

        public int getNumGray() {
            return getNumGray(this.address);
        }

        public int getPitch() {
            return getPitch(this.address);
        }

        public int getPixelMode() {
            return getPixelMode(this.address);
        }

        public Pixmap getPixmap(Pixmap.Format format, Color color, float f4) {
            int i4;
            int i5;
            byte[] bArr;
            Pixmap pixmap;
            Pixmap pixmap2;
            int width = getWidth();
            int rows = getRows();
            ByteBuffer buffer = getBuffer();
            int pixelMode = getPixelMode();
            int abs = Math.abs(getPitch());
            int i6 = 0;
            if (color == Color.WHITE && pixelMode == FreeType.FT_PIXEL_MODE_GRAY && abs == width && f4 == 1.0f) {
                pixmap2 = new Pixmap(width, rows, Pixmap.Format.Alpha);
                BufferUtils.copy(buffer, pixmap2.getPixels(), pixmap2.getPixels().capacity());
            } else {
                Pixmap pixmap3 = new Pixmap(width, rows, Pixmap.Format.RGBA8888);
                int rgba8888 = Color.rgba8888(color);
                byte[] bArr2 = new byte[abs];
                int[] iArr = new int[width];
                IntBuffer asIntBuffer = pixmap3.getPixels().asIntBuffer();
                if (pixelMode == FreeType.FT_PIXEL_MODE_MONO) {
                    for (int i7 = 0; i7 < rows; i7++) {
                        buffer.get(bArr2);
                        int i8 = 0;
                        for (int i9 = 0; i9 < width; i9 += 8) {
                            byte b2 = bArr2[i8];
                            int min = Math.min(8, width - i9);
                            for (int i10 = 0; i10 < min; i10++) {
                                if ((b2 & (1 << (7 - i10))) != 0) {
                                    iArr[i9 + i10] = rgba8888;
                                } else {
                                    iArr[i9 + i10] = 0;
                                }
                            }
                            i8++;
                        }
                        asIntBuffer.put(iArr);
                    }
                } else {
                    int i11 = rgba8888 & (-256);
                    int i12 = rgba8888 & 255;
                    int i13 = 0;
                    while (i13 < rows) {
                        buffer.get(bArr2);
                        int i14 = i6;
                        while (i14 < width) {
                            int i15 = bArr2[i14] & 255;
                            if (i15 == 0) {
                                iArr[i14] = i11;
                            } else if (i15 == 255) {
                                iArr[i14] = rgba8888;
                            } else {
                                i4 = width;
                                i5 = rows;
                                double d3 = i15 / 255.0f;
                                bArr = bArr2;
                                pixmap = pixmap3;
                                iArr[i14] = ((int) (i12 * ((float) Math.pow(d3, f4)))) | i11;
                                i14++;
                                bArr2 = bArr;
                                pixmap3 = pixmap;
                                width = i4;
                                rows = i5;
                            }
                            i4 = width;
                            i5 = rows;
                            bArr = bArr2;
                            pixmap = pixmap3;
                            i14++;
                            bArr2 = bArr;
                            pixmap3 = pixmap;
                            width = i4;
                            rows = i5;
                        }
                        asIntBuffer.put(iArr);
                        i13++;
                        i6 = 0;
                    }
                }
                pixmap2 = pixmap3;
            }
            if (format == pixmap2.getFormat()) {
                return pixmap2;
            }
            Pixmap pixmap4 = new Pixmap(pixmap2.getWidth(), pixmap2.getHeight(), format);
            pixmap4.setBlending(Pixmap.Blending.None);
            pixmap4.drawPixmap(pixmap2, 0, 0);
            pixmap4.setBlending(Pixmap.Blending.SourceOver);
            pixmap2.dispose();
            return pixmap4;
        }

        public int getRows() {
            return getRows(this.address);
        }

        public int getWidth() {
            return getWidth(this.address);
        }
    }

    /* loaded from: classes.dex */
    public static class Face extends Pointer implements Disposable {
        Library library;

        public Face(long j2, Library library) {
            super(j2);
            this.library = library;
        }

        private static native void doneFace(long j2);

        private static native int getAscender(long j2);

        private static native int getCharIndex(long j2, int i4);

        private static native int getDescender(long j2);

        private static native int getFaceFlags(long j2);

        private static native long getGlyph(long j2);

        private static native int getHeight(long j2);

        private static native int getKerning(long j2, int i4, int i5, int i6);

        private static native int getMaxAdvanceHeight(long j2);

        private static native int getMaxAdvanceWidth(long j2);

        private static native int getNumGlyphs(long j2);

        private static native long getSize(long j2);

        private static native int getStyleFlags(long j2);

        private static native int getUnderlinePosition(long j2);

        private static native int getUnderlineThickness(long j2);

        private static native boolean hasKerning(long j2);

        private static native boolean loadChar(long j2, int i4, int i5);

        private static native boolean loadGlyph(long j2, int i4, int i5);

        private static native boolean selectSize(long j2, int i4);

        private static native boolean setCharSize(long j2, int i4, int i5, int i6, int i7);

        private static native boolean setPixelSizes(long j2, int i4, int i5);

        @Override // com.badlogic.gdx.utils.Disposable
        public void dispose() {
            doneFace(this.address);
            ByteBuffer byteBuffer = this.library.fontData.get(this.address);
            if (byteBuffer != null) {
                this.library.fontData.remove(this.address);
                if (BufferUtils.isUnsafeByteBuffer(byteBuffer)) {
                    BufferUtils.disposeUnsafeByteBuffer(byteBuffer);
                }
            }
        }

        public int getAscender() {
            return getAscender(this.address);
        }

        public int getCharIndex(int i4) {
            return getCharIndex(this.address, i4);
        }

        public int getDescender() {
            return getDescender(this.address);
        }

        public int getFaceFlags() {
            return getFaceFlags(this.address);
        }

        public GlyphSlot getGlyph() {
            return new GlyphSlot(getGlyph(this.address));
        }

        public int getHeight() {
            return getHeight(this.address);
        }

        public int getKerning(int i4, int i5, int i6) {
            return getKerning(this.address, i4, i5, i6);
        }

        public int getMaxAdvanceHeight() {
            return getMaxAdvanceHeight(this.address);
        }

        public int getMaxAdvanceWidth() {
            return getMaxAdvanceWidth(this.address);
        }

        public int getNumGlyphs() {
            return getNumGlyphs(this.address);
        }

        public Size getSize() {
            return new Size(getSize(this.address));
        }

        public int getStyleFlags() {
            return getStyleFlags(this.address);
        }

        public int getUnderlinePosition() {
            return getUnderlinePosition(this.address);
        }

        public int getUnderlineThickness() {
            return getUnderlineThickness(this.address);
        }

        public boolean hasKerning() {
            return hasKerning(this.address);
        }

        public boolean loadChar(int i4, int i5) {
            return loadChar(this.address, i4, i5);
        }

        public boolean loadGlyph(int i4, int i5) {
            return loadGlyph(this.address, i4, i5);
        }

        public boolean selectSize(int i4) {
            return selectSize(this.address, i4);
        }

        public boolean setCharSize(int i4, int i5, int i6, int i7) {
            return setCharSize(this.address, i4, i5, i6, i7);
        }

        public boolean setPixelSizes(int i4, int i5) {
            return setPixelSizes(this.address, i4, i5);
        }
    }

    /* loaded from: classes.dex */
    public static class Glyph extends Pointer implements Disposable {
        private boolean rendered;

        Glyph(long j2) {
            super(j2);
        }

        private static native void done(long j2);

        private static native long getBitmap(long j2);

        private static native int getLeft(long j2);

        private static native int getTop(long j2);

        private static native long strokeBorder(long j2, long j4, boolean z4);

        private static native long toBitmap(long j2, int i4);

        @Override // com.badlogic.gdx.utils.Disposable
        public void dispose() {
            done(this.address);
        }

        public Bitmap getBitmap() {
            if (this.rendered) {
                return new Bitmap(getBitmap(this.address));
            }
            throw new GdxRuntimeException(Application.s("݉"));
        }

        public int getLeft() {
            if (this.rendered) {
                return getLeft(this.address);
            }
            throw new GdxRuntimeException(Application.s("݉"));
        }

        public int getTop() {
            if (this.rendered) {
                return getTop(this.address);
            }
            throw new GdxRuntimeException(Application.s("݉"));
        }

        public void strokeBorder(Stroker stroker, boolean z4) {
            this.address = strokeBorder(this.address, stroker.address, z4);
        }

        public void toBitmap(int i4) {
            long bitmap = toBitmap(this.address, i4);
            if (bitmap != 0) {
                this.address = bitmap;
                this.rendered = true;
            } else {
                throw new GdxRuntimeException(Application.s("݊") + FreeType.getLastErrorCode());
            }
        }
    }

    /* loaded from: classes.dex */
    public static class GlyphMetrics extends Pointer {
        GlyphMetrics(long j2) {
            super(j2);
        }

        private static native int getHeight(long j2);

        private static native int getHoriAdvance(long j2);

        private static native int getHoriBearingX(long j2);

        private static native int getHoriBearingY(long j2);

        private static native int getVertAdvance(long j2);

        private static native int getVertBearingX(long j2);

        private static native int getVertBearingY(long j2);

        private static native int getWidth(long j2);

        public int getHeight() {
            return getHeight(this.address);
        }

        public int getHoriAdvance() {
            return getHoriAdvance(this.address);
        }

        public int getHoriBearingX() {
            return getHoriBearingX(this.address);
        }

        public int getHoriBearingY() {
            return getHoriBearingY(this.address);
        }

        public int getVertAdvance() {
            return getVertAdvance(this.address);
        }

        public int getVertBearingX() {
            return getVertBearingX(this.address);
        }

        public int getVertBearingY() {
            return getVertBearingY(this.address);
        }

        public int getWidth() {
            return getWidth(this.address);
        }
    }

    /* loaded from: classes.dex */
    public static class GlyphSlot extends Pointer {
        GlyphSlot(long j2) {
            super(j2);
        }

        private static native int getAdvanceX(long j2);

        private static native int getAdvanceY(long j2);

        private static native long getBitmap(long j2);

        private static native int getBitmapLeft(long j2);

        private static native int getBitmapTop(long j2);

        private static native int getFormat(long j2);

        private static native long getGlyph(long j2);

        private static native int getLinearHoriAdvance(long j2);

        private static native int getLinearVertAdvance(long j2);

        private static native long getMetrics(long j2);

        private static native boolean renderGlyph(long j2, int i4);

        public int getAdvanceX() {
            return getAdvanceX(this.address);
        }

        public int getAdvanceY() {
            return getAdvanceY(this.address);
        }

        public Bitmap getBitmap() {
            return new Bitmap(getBitmap(this.address));
        }

        public int getBitmapLeft() {
            return getBitmapLeft(this.address);
        }

        public int getBitmapTop() {
            return getBitmapTop(this.address);
        }

        public int getFormat() {
            return getFormat(this.address);
        }

        public Glyph getGlyph() {
            long glyph = getGlyph(this.address);
            if (glyph != 0) {
                return new Glyph(glyph);
            }
            throw new GdxRuntimeException(Application.s("\u074b") + FreeType.getLastErrorCode());
        }

        public int getLinearHoriAdvance() {
            return getLinearHoriAdvance(this.address);
        }

        public int getLinearVertAdvance() {
            return getLinearVertAdvance(this.address);
        }

        public GlyphMetrics getMetrics() {
            return new GlyphMetrics(getMetrics(this.address));
        }

        public boolean renderGlyph(int i4) {
            return renderGlyph(this.address, i4);
        }
    }

    /* loaded from: classes.dex */
    public static class Library extends Pointer implements Disposable {
        LongMap<ByteBuffer> fontData;

        Library(long j2) {
            super(j2);
            this.fontData = new LongMap<>();
        }

        private static native void doneFreeType(long j2);

        private static native long newMemoryFace(long j2, ByteBuffer byteBuffer, int i4, int i5);

        private static native long strokerNew(long j2);

        public Stroker createStroker() {
            long strokerNew = strokerNew(this.address);
            if (strokerNew != 0) {
                return new Stroker(strokerNew);
            }
            throw new GdxRuntimeException(Application.s("\u074c") + FreeType.getLastErrorCode());
        }

        @Override // com.badlogic.gdx.utils.Disposable
        public void dispose() {
            doneFreeType(this.address);
            Iterator<ByteBuffer> it = this.fontData.values().iterator();
            while (it.hasNext()) {
                ByteBuffer next = it.next();
                if (BufferUtils.isUnsafeByteBuffer(next)) {
                    BufferUtils.disposeUnsafeByteBuffer(next);
                }
            }
        }

        public Face newFace(FileHandle fileHandle, int i4) {
            ByteBuffer byteBuffer;
            ByteBuffer newUnsafeByteBuffer;
            try {
                byteBuffer = fileHandle.map();
            } catch (GdxRuntimeException unused) {
                byteBuffer = null;
            }
            if (byteBuffer == null) {
                InputStream read = fileHandle.read();
                try {
                    try {
                        int length = (int) fileHandle.length();
                        if (length == 0) {
                            byte[] copyStreamToByteArray = StreamUtils.copyStreamToByteArray(read, GL20.GL_COLOR_BUFFER_BIT);
                            ByteBuffer newUnsafeByteBuffer2 = BufferUtils.newUnsafeByteBuffer(copyStreamToByteArray.length);
                            BufferUtils.copy(copyStreamToByteArray, 0, (Buffer) newUnsafeByteBuffer2, copyStreamToByteArray.length);
                            newUnsafeByteBuffer = newUnsafeByteBuffer2;
                        } else {
                            newUnsafeByteBuffer = BufferUtils.newUnsafeByteBuffer(length);
                            StreamUtils.copyStream(read, newUnsafeByteBuffer);
                        }
                        StreamUtils.closeQuietly(read);
                        byteBuffer = newUnsafeByteBuffer;
                    } catch (IOException e4) {
                        throw new GdxRuntimeException(e4);
                    }
                } catch (Throwable th) {
                    StreamUtils.closeQuietly(read);
                    throw th;
                }
            }
            return newMemoryFace(byteBuffer, i4);
        }

        public Face newMemoryFace(ByteBuffer byteBuffer, int i4) {
            long newMemoryFace = newMemoryFace(this.address, byteBuffer, byteBuffer.remaining(), i4);
            if (newMemoryFace != 0) {
                this.fontData.put(newMemoryFace, byteBuffer);
                return new Face(newMemoryFace, this);
            }
            if (BufferUtils.isUnsafeByteBuffer(byteBuffer)) {
                BufferUtils.disposeUnsafeByteBuffer(byteBuffer);
            }
            throw new GdxRuntimeException(Application.s("ݍ") + FreeType.getLastErrorCode());
        }

        public Face newMemoryFace(byte[] bArr, int i4, int i5) {
            ByteBuffer newUnsafeByteBuffer = BufferUtils.newUnsafeByteBuffer(bArr.length);
            BufferUtils.copy(bArr, 0, (Buffer) newUnsafeByteBuffer, bArr.length);
            return newMemoryFace(newUnsafeByteBuffer, i5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Pointer {
        long address;

        Pointer(long j2) {
            this.address = j2;
        }
    }

    /* loaded from: classes.dex */
    public static class Size extends Pointer {
        Size(long j2) {
            super(j2);
        }

        private static native long getMetrics(long j2);

        public SizeMetrics getMetrics() {
            return new SizeMetrics(getMetrics(this.address));
        }
    }

    /* loaded from: classes.dex */
    public static class SizeMetrics extends Pointer {
        SizeMetrics(long j2) {
            super(j2);
        }

        private static native int getAscender(long j2);

        private static native int getDescender(long j2);

        private static native int getHeight(long j2);

        private static native int getMaxAdvance(long j2);

        private static native int getXppem(long j2);

        private static native int getXscale(long j2);

        private static native int getYppem(long j2);

        private static native int getYscale(long j2);

        public int getAscender() {
            return getAscender(this.address);
        }

        public int getDescender() {
            return getDescender(this.address);
        }

        public int getHeight() {
            return getHeight(this.address);
        }

        public int getMaxAdvance() {
            return getMaxAdvance(this.address);
        }

        public int getXScale() {
            return getXscale(this.address);
        }

        public int getXppem() {
            return getXppem(this.address);
        }

        public int getYppem() {
            return getYppem(this.address);
        }

        public int getYscale() {
            return getYscale(this.address);
        }
    }

    /* loaded from: classes.dex */
    public static class Stroker extends Pointer implements Disposable {
        Stroker(long j2) {
            super(j2);
        }

        private static native void done(long j2);

        private static native void set(long j2, int i4, int i5, int i6, int i7);

        @Override // com.badlogic.gdx.utils.Disposable
        public void dispose() {
            done(this.address);
        }

        public void set(int i4, int i5, int i6, int i7) {
            set(this.address, i4, i5, i6, i7);
        }
    }

    private static int encode(char c2, char c4, char c5, char c6) {
        return (c2 << 24) | (c4 << 16) | (c5 << '\b') | c6;
    }

    static native int getLastErrorCode();

    public static Library initFreeType() {
        new SharedLibraryLoader().load(Application.s("ݎ"));
        long initFreeTypeJni = initFreeTypeJni();
        if (initFreeTypeJni != 0) {
            return new Library(initFreeTypeJni);
        }
        throw new GdxRuntimeException(Application.s("ݏ") + getLastErrorCode());
    }

    private static native long initFreeTypeJni();

    public static int toInt(int i4) {
        return ((i4 + 63) & (-64)) >> 6;
    }
}
