package com.badlogic.gdx.graphics.g2d.freetype;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.Gdx2DPixmap;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.PixmapPacker;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.freetype.FreeType;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Null;
import com.google.android.play.core.common.Application;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class FreeTypeFontGenerator implements Disposable {
    public static final String DEFAULT_CHARS = Application.s("ݘ");
    public static final int NO_MAXIMUM = -1;
    private static int maxTextureSize = 1024;
    boolean bitmapped;
    final FreeType.Face face;
    final FreeType.Library library;
    final String name;
    private int pixelHeight;
    private int pixelWidth;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$graphics$g2d$freetype$FreeTypeFontGenerator$Hinting;

        static {
            int[] iArr = new int[Hinting.values().length];
            $SwitchMap$com$badlogic$gdx$graphics$g2d$freetype$FreeTypeFontGenerator$Hinting = iArr;
            try {
                iArr[Hinting.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$freetype$FreeTypeFontGenerator$Hinting[Hinting.Slight.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$freetype$FreeTypeFontGenerator$Hinting[Hinting.Medium.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$freetype$FreeTypeFontGenerator$Hinting[Hinting.Full.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$freetype$FreeTypeFontGenerator$Hinting[Hinting.AutoSlight.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$freetype$FreeTypeFontGenerator$Hinting[Hinting.AutoMedium.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$graphics$g2d$freetype$FreeTypeFontGenerator$Hinting[Hinting.AutoFull.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class FreeTypeBitmapFontData extends BitmapFont.BitmapFontData implements Disposable {
        private boolean dirty;
        FreeTypeFontGenerator generator;
        Array<BitmapFont.Glyph> glyphs;
        PixmapPacker packer;
        FreeTypeFontParameter parameter;
        public Array<TextureRegion> regions;
        FreeType.Stroker stroker;

        @Override // com.badlogic.gdx.utils.Disposable
        public void dispose() {
            FreeType.Stroker stroker = this.stroker;
            if (stroker != null) {
                stroker.dispose();
            }
            PixmapPacker pixmapPacker = this.packer;
            if (pixmapPacker != null) {
                pixmapPacker.dispose();
            }
        }

        @Override // com.badlogic.gdx.graphics.g2d.BitmapFont.BitmapFontData
        public BitmapFont.Glyph getGlyph(char c2) {
            FreeTypeFontGenerator freeTypeFontGenerator;
            BitmapFont.Glyph glyph = super.getGlyph(c2);
            if (glyph == null && (freeTypeFontGenerator = this.generator) != null) {
                freeTypeFontGenerator.setPixelSizes(0, this.parameter.size);
                glyph = this.generator.createGlyph(c2, this, this.parameter, this.stroker, ((this.flipped ? -this.ascent : this.ascent) + this.capHeight) / this.scaleY, this.packer);
                if (glyph == null) {
                    return this.missingGlyph;
                }
                setGlyphRegion(glyph, this.regions.get(glyph.page));
                setGlyph(c2, glyph);
                this.glyphs.add(glyph);
                this.dirty = true;
                FreeType.Face face = this.generator.face;
                if (this.parameter.kerning) {
                    int charIndex = face.getCharIndex(c2);
                    int i4 = this.glyphs.size;
                    for (int i5 = 0; i5 < i4; i5++) {
                        BitmapFont.Glyph glyph2 = this.glyphs.get(i5);
                        int charIndex2 = face.getCharIndex(glyph2.id);
                        int kerning = face.getKerning(charIndex, charIndex2, 0);
                        if (kerning != 0) {
                            glyph.setKerning(glyph2.id, FreeType.toInt(kerning));
                        }
                        int kerning2 = face.getKerning(charIndex2, charIndex, 0);
                        if (kerning2 != 0) {
                            glyph2.setKerning(c2, FreeType.toInt(kerning2));
                        }
                    }
                }
            }
            return glyph;
        }

        @Override // com.badlogic.gdx.graphics.g2d.BitmapFont.BitmapFontData
        public void getGlyphs(GlyphLayout.GlyphRun glyphRun, CharSequence charSequence, int i4, int i5, BitmapFont.Glyph glyph) {
            PixmapPacker pixmapPacker = this.packer;
            if (pixmapPacker != null) {
                pixmapPacker.setPackToTexture(true);
            }
            super.getGlyphs(glyphRun, charSequence, i4, i5, glyph);
            if (this.dirty) {
                this.dirty = false;
                PixmapPacker pixmapPacker2 = this.packer;
                Array<TextureRegion> array = this.regions;
                FreeTypeFontParameter freeTypeFontParameter = this.parameter;
                pixmapPacker2.updateTextureRegions(array, freeTypeFontParameter.minFilter, freeTypeFontParameter.magFilter, freeTypeFontParameter.genMipMaps);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class FreeTypeFontParameter {
        public boolean incremental;
        public Texture.TextureFilter magFilter;
        public Texture.TextureFilter minFilter;
        public boolean mono;
        public int padBottom;
        public int padLeft;
        public int padRight;
        public int padTop;
        public int spaceX;
        public int spaceY;
        public int size = 16;
        public Hinting hinting = Hinting.AutoMedium;
        public Color color = Color.WHITE;
        public float gamma = 1.8f;
        public int renderCount = 2;
        public float borderWidth = 0.0f;
        public Color borderColor = Color.BLACK;
        public boolean borderStraight = false;
        public float borderGamma = 1.8f;
        public int shadowOffsetX = 0;
        public int shadowOffsetY = 0;
        public Color shadowColor = new Color(0.0f, 0.0f, 0.0f, 0.75f);
        public String characters = Application.s("ݐ");
        public boolean kerning = true;
        public PixmapPacker packer = null;
        public boolean flip = false;
        public boolean genMipMaps = false;

        public FreeTypeFontParameter() {
            Texture.TextureFilter textureFilter = Texture.TextureFilter.Nearest;
            this.minFilter = textureFilter;
            this.magFilter = textureFilter;
        }
    }

    /* loaded from: classes.dex */
    public class GlyphAndBitmap {

        @Null
        public FreeType.Bitmap bitmap;
        public BitmapFont.Glyph glyph;

        public GlyphAndBitmap() {
        }
    }

    /* loaded from: classes.dex */
    public enum Hinting {
        None,
        Slight,
        Medium,
        Full,
        AutoSlight,
        AutoMedium,
        AutoFull
    }

    public FreeTypeFontGenerator(FileHandle fileHandle) {
        this(fileHandle, 0);
    }

    public FreeTypeFontGenerator(FileHandle fileHandle, int i4) {
        this.bitmapped = false;
        this.name = fileHandle.nameWithoutExtension();
        FreeType.Library initFreeType = FreeType.initFreeType();
        this.library = initFreeType;
        this.face = initFreeType.newFace(fileHandle, i4);
        if (checkForBitmapFont()) {
            return;
        }
        setPixelSizes(0, 15);
    }

    private boolean checkForBitmapFont() {
        int faceFlags = this.face.getFaceFlags();
        int i4 = FreeType.FT_FACE_FLAG_FIXED_SIZES;
        if ((faceFlags & i4) == i4) {
            int i5 = FreeType.FT_FACE_FLAG_HORIZONTAL;
            if ((faceFlags & i5) == i5 && loadChar(32) && this.face.getGlyph().getFormat() == 1651078259) {
                this.bitmapped = true;
            }
        }
        return this.bitmapped;
    }

    private int getLoadingFlags(FreeTypeFontParameter freeTypeFontParameter) {
        int i4;
        int i5;
        int i6;
        int i7 = FreeType.FT_LOAD_DEFAULT;
        switch (AnonymousClass1.$SwitchMap$com$badlogic$gdx$graphics$g2d$freetype$FreeTypeFontGenerator$Hinting[freeTypeFontParameter.hinting.ordinal()]) {
            case 1:
                i4 = FreeType.FT_LOAD_NO_HINTING;
                return i7 | i4;
            case 2:
                i4 = FreeType.FT_LOAD_TARGET_LIGHT;
                return i7 | i4;
            case 3:
                i4 = FreeType.FT_LOAD_TARGET_NORMAL;
                return i7 | i4;
            case 4:
                i4 = FreeType.FT_LOAD_TARGET_MONO;
                return i7 | i4;
            case 5:
                i5 = FreeType.FT_LOAD_FORCE_AUTOHINT;
                i6 = FreeType.FT_LOAD_TARGET_LIGHT;
                break;
            case 6:
                i5 = FreeType.FT_LOAD_FORCE_AUTOHINT;
                i6 = FreeType.FT_LOAD_TARGET_NORMAL;
                break;
            case 7:
                i5 = FreeType.FT_LOAD_FORCE_AUTOHINT;
                i6 = FreeType.FT_LOAD_TARGET_MONO;
                break;
            default:
                return i7;
        }
        i4 = i5 | i6;
        return i7 | i4;
    }

    public static int getMaxTextureSize() {
        return maxTextureSize;
    }

    private boolean loadChar(int i4) {
        return loadChar(i4, FreeType.FT_LOAD_DEFAULT | FreeType.FT_LOAD_FORCE_AUTOHINT);
    }

    private boolean loadChar(int i4, int i5) {
        return this.face.loadChar(i4, i5);
    }

    public static void setMaxTextureSize(int i4) {
        maxTextureSize = i4;
    }

    @Null
    protected BitmapFont.Glyph createGlyph(char c2, FreeTypeBitmapFontData freeTypeBitmapFontData, FreeTypeFontParameter freeTypeFontParameter, FreeType.Stroker stroker, float f4, PixmapPacker pixmapPacker) {
        FreeType.Bitmap bitmap;
        int i4;
        Array<TextureRegion> array;
        FreeType.Glyph glyph;
        ByteBuffer byteBuffer;
        int i5;
        if ((this.face.getCharIndex(c2) == 0 && c2 != 0) || !loadChar(c2, getLoadingFlags(freeTypeFontParameter))) {
            return null;
        }
        FreeType.GlyphSlot glyph2 = this.face.getGlyph();
        FreeType.Glyph glyph3 = glyph2.getGlyph();
        try {
            glyph3.toBitmap(freeTypeFontParameter.mono ? FreeType.FT_RENDER_MODE_MONO : FreeType.FT_RENDER_MODE_NORMAL);
            FreeType.Bitmap bitmap2 = glyph3.getBitmap();
            Pixmap.Format format = Pixmap.Format.RGBA8888;
            Pixmap pixmap = bitmap2.getPixmap(format, freeTypeFontParameter.color, freeTypeFontParameter.gamma);
            if (bitmap2.getWidth() == 0 || bitmap2.getRows() == 0) {
                bitmap = bitmap2;
                i4 = 0;
            } else {
                if (freeTypeFontParameter.borderWidth > 0.0f) {
                    int top = glyph3.getTop();
                    int left = glyph3.getLeft();
                    FreeType.Glyph glyph4 = glyph2.getGlyph();
                    glyph4.strokeBorder(stroker, false);
                    glyph4.toBitmap(freeTypeFontParameter.mono ? FreeType.FT_RENDER_MODE_MONO : FreeType.FT_RENDER_MODE_NORMAL);
                    int left2 = left - glyph4.getLeft();
                    int i6 = -(top - glyph4.getTop());
                    Pixmap pixmap2 = glyph4.getBitmap().getPixmap(format, freeTypeFontParameter.borderColor, freeTypeFontParameter.borderGamma);
                    int i7 = freeTypeFontParameter.renderCount;
                    for (int i8 = 0; i8 < i7; i8++) {
                        pixmap2.drawPixmap(pixmap, left2, i6);
                    }
                    pixmap.dispose();
                    glyph3.dispose();
                    pixmap = pixmap2;
                    glyph3 = glyph4;
                }
                if (freeTypeFontParameter.shadowOffsetX == 0 && freeTypeFontParameter.shadowOffsetY == 0) {
                    if (freeTypeFontParameter.borderWidth == 0.0f) {
                        int i9 = freeTypeFontParameter.renderCount - 1;
                        for (int i10 = 0; i10 < i9; i10++) {
                            pixmap.drawPixmap(pixmap, 0, 0);
                        }
                    }
                    bitmap = bitmap2;
                    glyph = glyph3;
                    i4 = 0;
                } else {
                    int width = pixmap.getWidth();
                    int height = pixmap.getHeight();
                    int max = Math.max(freeTypeFontParameter.shadowOffsetX, 0);
                    int max2 = Math.max(freeTypeFontParameter.shadowOffsetY, 0);
                    int abs = Math.abs(freeTypeFontParameter.shadowOffsetX) + width;
                    glyph = glyph3;
                    Pixmap pixmap3 = new Pixmap(new Gdx2DPixmap(abs, Math.abs(freeTypeFontParameter.shadowOffsetY) + height, Pixmap.Format.toGdx2DPixmapFormat(pixmap.getFormat())));
                    pixmap3.setColor(pixmapPacker.getTransparentColor());
                    pixmap3.fill();
                    if (freeTypeFontParameter.shadowColor.a != 0.0f) {
                        byte b2 = (byte) (r4.f8773r * 255.0f);
                        bitmap = bitmap2;
                        byte b5 = (byte) (r4.f8772g * 255.0f);
                        byte b6 = (byte) (r4.f8771b * 255.0f);
                        ByteBuffer pixels = pixmap.getPixels();
                        ByteBuffer pixels2 = pixmap3.getPixels();
                        int i11 = 0;
                        while (i11 < height) {
                            int i12 = ((i11 + max2) * abs) + max;
                            int i13 = height;
                            int i14 = 0;
                            while (i14 < width) {
                                int i15 = width;
                                if (pixels.get((((width * i11) + i14) * 4) + 3) == 0) {
                                    byteBuffer = pixels;
                                    i5 = abs;
                                } else {
                                    byteBuffer = pixels;
                                    int i16 = (i12 + i14) * 4;
                                    pixels2.put(i16, b2);
                                    i5 = abs;
                                    pixels2.put(i16 + 1, b5);
                                    pixels2.put(i16 + 2, b6);
                                    pixels2.put(i16 + 3, (byte) ((r8 & 255) * r7));
                                }
                                i14++;
                                abs = i5;
                                width = i15;
                                pixels = byteBuffer;
                            }
                            i11++;
                            height = i13;
                        }
                    } else {
                        bitmap = bitmap2;
                    }
                    int i17 = freeTypeFontParameter.renderCount;
                    for (int i18 = 0; i18 < i17; i18++) {
                        pixmap3.drawPixmap(pixmap, Math.max(-freeTypeFontParameter.shadowOffsetX, 0), Math.max(-freeTypeFontParameter.shadowOffsetY, 0));
                    }
                    i4 = 0;
                    pixmap.dispose();
                    pixmap = pixmap3;
                }
                if (freeTypeFontParameter.padTop > 0 || freeTypeFontParameter.padLeft > 0 || freeTypeFontParameter.padBottom > 0 || freeTypeFontParameter.padRight > 0) {
                    Pixmap pixmap4 = new Pixmap(pixmap.getWidth() + freeTypeFontParameter.padLeft + freeTypeFontParameter.padRight, pixmap.getHeight() + freeTypeFontParameter.padTop + freeTypeFontParameter.padBottom, pixmap.getFormat());
                    pixmap4.setBlending(Pixmap.Blending.None);
                    pixmap4.drawPixmap(pixmap, freeTypeFontParameter.padLeft, freeTypeFontParameter.padTop);
                    pixmap.dispose();
                    glyph3 = glyph;
                    pixmap = pixmap4;
                } else {
                    glyph3 = glyph;
                }
            }
            FreeType.GlyphMetrics metrics = glyph2.getMetrics();
            BitmapFont.Glyph glyph5 = new BitmapFont.Glyph();
            glyph5.id = c2;
            glyph5.width = pixmap.getWidth();
            glyph5.height = pixmap.getHeight();
            glyph5.xoffset = glyph3.getLeft();
            if (freeTypeFontParameter.flip) {
                glyph5.yoffset = (-glyph3.getTop()) + ((int) f4);
            } else {
                glyph5.yoffset = (-(glyph5.height - glyph3.getTop())) - ((int) f4);
            }
            glyph5.xadvance = FreeType.toInt(metrics.getHoriAdvance()) + ((int) freeTypeFontParameter.borderWidth) + freeTypeFontParameter.spaceX;
            if (this.bitmapped) {
                Color color = Color.CLEAR;
                pixmap.setColor(color);
                pixmap.fill();
                ByteBuffer buffer = bitmap.getBuffer();
                int intBits = Color.WHITE.toIntBits();
                int intBits2 = color.toIntBits();
                for (int i19 = i4; i19 < glyph5.height; i19++) {
                    int pitch = bitmap.getPitch() * i19;
                    for (int i20 = i4; i20 < glyph5.width + glyph5.xoffset; i20++) {
                        pixmap.drawPixel(i20, i19, ((buffer.get((i20 / 8) + pitch) >>> (7 - (i20 % 8))) & 1) == 1 ? intBits : intBits2);
                    }
                }
            }
            PixmapPacker.PixmapPackerRectangle pack = pixmapPacker.pack(pixmap);
            int indexOf = pixmapPacker.getPages().indexOf(pack.page, true);
            glyph5.page = indexOf;
            glyph5.srcX = (int) pack.f8836x;
            glyph5.srcY = (int) pack.f8837y;
            if (freeTypeFontParameter.incremental && (array = freeTypeBitmapFontData.regions) != null && array.size <= indexOf) {
                pixmapPacker.updateTextureRegions(array, freeTypeFontParameter.minFilter, freeTypeFontParameter.magFilter, freeTypeFontParameter.genMipMaps);
            }
            pixmap.dispose();
            glyph3.dispose();
            return glyph5;
        } catch (GdxRuntimeException unused) {
            glyph3.dispose();
            Gdx.app.log(Application.s("ݚ"), Application.s("ݙ") + c2);
            return null;
        }
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        this.face.dispose();
        this.library.dispose();
    }

    public FreeTypeBitmapFontData generateData(int i4) {
        FreeTypeFontParameter freeTypeFontParameter = new FreeTypeFontParameter();
        freeTypeFontParameter.size = i4;
        return generateData(freeTypeFontParameter);
    }

    public FreeTypeBitmapFontData generateData(FreeTypeFontParameter freeTypeFontParameter) {
        return generateData(freeTypeFontParameter, new FreeTypeBitmapFontData());
    }

    public FreeTypeBitmapFontData generateData(FreeTypeFontParameter freeTypeFontParameter, FreeTypeBitmapFontData freeTypeBitmapFontData) {
        PixmapPacker pixmapPacker;
        boolean z4;
        FreeType.Stroker stroker;
        PixmapPacker pixmapPacker2;
        BitmapFont.Glyph createGlyph;
        int i4;
        FreeType.Stroker stroker2;
        int[] iArr;
        PixmapPacker pixmapPacker3;
        int nextPowerOfTwo;
        PixmapPacker.PackStrategy skylineStrategy;
        freeTypeBitmapFontData.name = this.name + Application.s("ݛ") + freeTypeFontParameter.size;
        char[] charArray = freeTypeFontParameter.characters.toCharArray();
        int length = charArray.length;
        boolean z5 = freeTypeFontParameter.incremental;
        int loadingFlags = getLoadingFlags(freeTypeFontParameter);
        int i5 = 0;
        setPixelSizes(0, freeTypeFontParameter.size);
        FreeType.SizeMetrics metrics = this.face.getSize().getMetrics();
        freeTypeBitmapFontData.flipped = freeTypeFontParameter.flip;
        freeTypeBitmapFontData.ascent = FreeType.toInt(metrics.getAscender());
        freeTypeBitmapFontData.descent = FreeType.toInt(metrics.getDescender());
        float f4 = FreeType.toInt(metrics.getHeight());
        freeTypeBitmapFontData.lineHeight = f4;
        float f5 = freeTypeBitmapFontData.ascent;
        if (this.bitmapped && f4 == 0.0f) {
            for (int i6 = 32; i6 < this.face.getNumGlyphs() + 32; i6++) {
                if (loadChar(i6, loadingFlags)) {
                    float f6 = FreeType.toInt(this.face.getGlyph().getMetrics().getHeight());
                    float f7 = freeTypeBitmapFontData.lineHeight;
                    if (f6 <= f7) {
                        f6 = f7;
                    }
                    freeTypeBitmapFontData.lineHeight = f6;
                }
            }
        }
        freeTypeBitmapFontData.lineHeight += freeTypeFontParameter.spaceY;
        if (loadChar(32, loadingFlags) || loadChar(108, loadingFlags)) {
            freeTypeBitmapFontData.spaceXadvance = FreeType.toInt(this.face.getGlyph().getMetrics().getHoriAdvance());
        } else {
            freeTypeBitmapFontData.spaceXadvance = this.face.getMaxAdvanceWidth();
        }
        char[] cArr = freeTypeBitmapFontData.xChars;
        int length2 = cArr.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length2) {
                break;
            }
            if (loadChar(cArr[i7], loadingFlags)) {
                freeTypeBitmapFontData.xHeight = FreeType.toInt(this.face.getGlyph().getMetrics().getHeight());
                break;
            }
            i7++;
        }
        if (freeTypeBitmapFontData.xHeight == 0.0f) {
            throw new GdxRuntimeException(Application.s("ݝ"));
        }
        char[] cArr2 = freeTypeBitmapFontData.capChars;
        int length3 = cArr2.length;
        int i8 = 0;
        while (true) {
            if (i8 >= length3) {
                break;
            }
            if (loadChar(cArr2[i8], loadingFlags)) {
                freeTypeBitmapFontData.capHeight = FreeType.toInt(this.face.getGlyph().getMetrics().getHeight()) + Math.abs(freeTypeFontParameter.shadowOffsetY);
                break;
            }
            i8++;
        }
        if (!this.bitmapped && freeTypeBitmapFontData.capHeight == 1.0f) {
            throw new GdxRuntimeException(Application.s("ݜ"));
        }
        float f8 = freeTypeBitmapFontData.ascent - freeTypeBitmapFontData.capHeight;
        freeTypeBitmapFontData.ascent = f8;
        float f9 = freeTypeBitmapFontData.lineHeight;
        float f10 = -f9;
        freeTypeBitmapFontData.down = f10;
        if (freeTypeFontParameter.flip) {
            freeTypeBitmapFontData.ascent = -f8;
            freeTypeBitmapFontData.down = -f10;
        }
        PixmapPacker pixmapPacker4 = freeTypeFontParameter.packer;
        if (pixmapPacker4 == null) {
            if (z5) {
                nextPowerOfTwo = maxTextureSize;
                skylineStrategy = new PixmapPacker.GuillotineStrategy();
            } else {
                int ceil = (int) Math.ceil(f9);
                nextPowerOfTwo = MathUtils.nextPowerOfTwo((int) Math.sqrt(ceil * ceil * length));
                int i9 = maxTextureSize;
                if (i9 > 0) {
                    nextPowerOfTwo = Math.min(nextPowerOfTwo, i9);
                }
                skylineStrategy = new PixmapPacker.SkylineStrategy();
            }
            int i10 = nextPowerOfTwo;
            PixmapPacker pixmapPacker5 = new PixmapPacker(i10, i10, Pixmap.Format.RGBA8888, 1, false, skylineStrategy);
            pixmapPacker5.setTransparentColor(freeTypeFontParameter.color);
            pixmapPacker5.getTransparentColor().a = 0.0f;
            if (freeTypeFontParameter.borderWidth > 0.0f) {
                pixmapPacker5.setTransparentColor(freeTypeFontParameter.borderColor);
                pixmapPacker5.getTransparentColor().a = 0.0f;
            }
            pixmapPacker = pixmapPacker5;
            z4 = true;
        } else {
            pixmapPacker = pixmapPacker4;
            z4 = false;
        }
        if (z5) {
            freeTypeBitmapFontData.glyphs = new Array<>(length + 32);
        }
        if (freeTypeFontParameter.borderWidth > 0.0f) {
            stroker = this.library.createStroker();
            int i11 = (int) (freeTypeFontParameter.borderWidth * 64.0f);
            boolean z6 = freeTypeFontParameter.borderStraight;
            stroker.set(i11, z6 ? FreeType.FT_STROKER_LINECAP_BUTT : FreeType.FT_STROKER_LINECAP_ROUND, z6 ? FreeType.FT_STROKER_LINEJOIN_MITER_FIXED : FreeType.FT_STROKER_LINEJOIN_ROUND, 0);
        } else {
            stroker = null;
        }
        FreeType.Stroker stroker3 = stroker;
        int[] iArr2 = new int[length];
        int i12 = 0;
        while (i12 < length) {
            char c2 = charArray[i12];
            iArr2[i12] = loadChar(c2, loadingFlags) ? FreeType.toInt(this.face.getGlyph().getMetrics().getHeight()) : 0;
            if (c2 == 0) {
                i4 = i12;
                stroker2 = stroker3;
                iArr = iArr2;
                pixmapPacker3 = pixmapPacker;
                BitmapFont.Glyph createGlyph2 = createGlyph((char) 0, freeTypeBitmapFontData, freeTypeFontParameter, stroker2, f5, pixmapPacker3);
                if (createGlyph2 != null && createGlyph2.width != 0 && createGlyph2.height != 0) {
                    freeTypeBitmapFontData.setGlyph(0, createGlyph2);
                    freeTypeBitmapFontData.missingGlyph = createGlyph2;
                    if (z5) {
                        freeTypeBitmapFontData.glyphs.add(createGlyph2);
                    }
                }
            } else {
                i4 = i12;
                stroker2 = stroker3;
                iArr = iArr2;
                pixmapPacker3 = pixmapPacker;
            }
            i12 = i4 + 1;
            stroker3 = stroker2;
            iArr2 = iArr;
            pixmapPacker = pixmapPacker3;
        }
        FreeType.Stroker stroker4 = stroker3;
        int[] iArr3 = iArr2;
        PixmapPacker pixmapPacker6 = pixmapPacker;
        int i13 = length;
        while (i13 > 0) {
            int i14 = iArr3[i5];
            int i15 = i5;
            for (int i16 = 1; i16 < i13; i16++) {
                int i17 = iArr3[i16];
                if (i17 > i14) {
                    i15 = i16;
                    i14 = i17;
                }
            }
            char c4 = charArray[i15];
            if (freeTypeBitmapFontData.getGlyph(c4) == null && (createGlyph = createGlyph(c4, freeTypeBitmapFontData, freeTypeFontParameter, stroker4, f5, pixmapPacker6)) != null) {
                freeTypeBitmapFontData.setGlyph(c4, createGlyph);
                if (z5) {
                    freeTypeBitmapFontData.glyphs.add(createGlyph);
                }
            }
            i13--;
            iArr3[i15] = iArr3[i13];
            char c5 = charArray[i15];
            charArray[i15] = charArray[i13];
            charArray[i13] = c5;
            i5 = 0;
        }
        if (stroker4 != null && !z5) {
            stroker4.dispose();
        }
        if (z5) {
            freeTypeBitmapFontData.generator = this;
            freeTypeBitmapFontData.parameter = freeTypeFontParameter;
            freeTypeBitmapFontData.stroker = stroker4;
            pixmapPacker2 = pixmapPacker6;
            freeTypeBitmapFontData.packer = pixmapPacker2;
        } else {
            pixmapPacker2 = pixmapPacker6;
        }
        boolean hasKerning = freeTypeFontParameter.kerning & this.face.hasKerning();
        freeTypeFontParameter.kerning = hasKerning;
        if (hasKerning) {
            for (int i18 = 0; i18 < length; i18++) {
                char c6 = charArray[i18];
                BitmapFont.Glyph glyph = freeTypeBitmapFontData.getGlyph(c6);
                if (glyph != null) {
                    int charIndex = this.face.getCharIndex(c6);
                    for (int i19 = i18; i19 < length; i19++) {
                        char c7 = charArray[i19];
                        BitmapFont.Glyph glyph2 = freeTypeBitmapFontData.getGlyph(c7);
                        if (glyph2 != null) {
                            int charIndex2 = this.face.getCharIndex(c7);
                            int kerning = this.face.getKerning(charIndex, charIndex2, 0);
                            if (kerning != 0) {
                                glyph.setKerning(c7, FreeType.toInt(kerning));
                            }
                            int kerning2 = this.face.getKerning(charIndex2, charIndex, 0);
                            if (kerning2 != 0) {
                                glyph2.setKerning(c6, FreeType.toInt(kerning2));
                            }
                        }
                    }
                }
            }
        }
        if (z4) {
            Array<TextureRegion> array = new Array<>();
            freeTypeBitmapFontData.regions = array;
            pixmapPacker2.updateTextureRegions(array, freeTypeFontParameter.minFilter, freeTypeFontParameter.magFilter, freeTypeFontParameter.genMipMaps);
        }
        BitmapFont.Glyph glyph3 = freeTypeBitmapFontData.getGlyph(' ');
        if (glyph3 == null) {
            glyph3 = new BitmapFont.Glyph();
            glyph3.xadvance = ((int) freeTypeBitmapFontData.spaceXadvance) + freeTypeFontParameter.spaceX;
            glyph3.id = 32;
            freeTypeBitmapFontData.setGlyph(32, glyph3);
        }
        if (glyph3.width == 0) {
            glyph3.width = (int) (glyph3.xadvance + freeTypeBitmapFontData.padRight);
        }
        return freeTypeBitmapFontData;
    }

    public BitmapFont generateFont(FreeTypeFontParameter freeTypeFontParameter) {
        return generateFont(freeTypeFontParameter, new FreeTypeBitmapFontData());
    }

    public BitmapFont generateFont(FreeTypeFontParameter freeTypeFontParameter, FreeTypeBitmapFontData freeTypeBitmapFontData) {
        boolean z4 = freeTypeBitmapFontData.regions == null && freeTypeFontParameter.packer != null;
        if (z4) {
            freeTypeBitmapFontData.regions = new Array<>();
        }
        generateData(freeTypeFontParameter, freeTypeBitmapFontData);
        if (z4) {
            freeTypeFontParameter.packer.updateTextureRegions(freeTypeBitmapFontData.regions, freeTypeFontParameter.minFilter, freeTypeFontParameter.magFilter, freeTypeFontParameter.genMipMaps);
        }
        if (freeTypeBitmapFontData.regions.isEmpty()) {
            throw new GdxRuntimeException(Application.s("ݞ"));
        }
        BitmapFont newBitmapFont = newBitmapFont(freeTypeBitmapFontData, freeTypeBitmapFontData.regions, true);
        newBitmapFont.setOwnsTexture(freeTypeFontParameter.packer == null);
        return newBitmapFont;
    }

    @Null
    public GlyphAndBitmap generateGlyphAndBitmap(int i4, int i5, boolean z4) {
        setPixelSizes(0, i5);
        int i6 = FreeType.toInt(this.face.getSize().getMetrics().getAscender());
        FreeType.Bitmap bitmap = null;
        if (this.face.getCharIndex(i4) == 0) {
            return null;
        }
        if (!loadChar(i4)) {
            throw new GdxRuntimeException(Application.s("ݟ"));
        }
        FreeType.GlyphSlot glyph = this.face.getGlyph();
        if (this.bitmapped) {
            bitmap = glyph.getBitmap();
        } else if (glyph.renderGlyph(FreeType.FT_RENDER_MODE_NORMAL)) {
            bitmap = glyph.getBitmap();
        }
        FreeType.GlyphMetrics metrics = glyph.getMetrics();
        BitmapFont.Glyph glyph2 = new BitmapFont.Glyph();
        if (bitmap != null) {
            glyph2.width = bitmap.getWidth();
            glyph2.height = bitmap.getRows();
        } else {
            glyph2.width = 0;
            glyph2.height = 0;
        }
        glyph2.xoffset = glyph.getBitmapLeft();
        glyph2.yoffset = z4 ? (-glyph.getBitmapTop()) + i6 : (-(glyph2.height - glyph.getBitmapTop())) - i6;
        glyph2.xadvance = FreeType.toInt(metrics.getHoriAdvance());
        glyph2.srcX = 0;
        glyph2.srcY = 0;
        glyph2.id = i4;
        GlyphAndBitmap glyphAndBitmap = new GlyphAndBitmap();
        glyphAndBitmap.glyph = glyph2;
        glyphAndBitmap.bitmap = bitmap;
        return glyphAndBitmap;
    }

    public boolean hasGlyph(int i4) {
        return this.face.getCharIndex(i4) != 0;
    }

    protected BitmapFont newBitmapFont(BitmapFont.BitmapFontData bitmapFontData, Array<TextureRegion> array, boolean z4) {
        return new BitmapFont(bitmapFontData, array, z4);
    }

    public int scaleForPixelHeight(int i4) {
        setPixelSizes(0, i4);
        FreeType.SizeMetrics metrics = this.face.getSize().getMetrics();
        return (i4 * i4) / (FreeType.toInt(metrics.getAscender()) - FreeType.toInt(metrics.getDescender()));
    }

    public int scaleForPixelWidth(int i4, int i5) {
        FreeType.SizeMetrics metrics = this.face.getSize().getMetrics();
        int i6 = ((FreeType.toInt(metrics.getAscender()) - FreeType.toInt(metrics.getDescender())) * i4) / (FreeType.toInt(metrics.getMaxAdvance()) * i5);
        setPixelSizes(0, i6);
        return i6;
    }

    public int scaleToFitSquare(int i4, int i5, int i6) {
        return Math.min(scaleForPixelHeight(i5), scaleForPixelWidth(i4, i6));
    }

    void setPixelSizes(int i4, int i5) {
        this.pixelWidth = i4;
        this.pixelHeight = i5;
        if (!this.bitmapped && !this.face.setPixelSizes(i4, i5)) {
            throw new GdxRuntimeException(Application.s("ݠ"));
        }
    }

    public String toString() {
        return this.name;
    }
}
