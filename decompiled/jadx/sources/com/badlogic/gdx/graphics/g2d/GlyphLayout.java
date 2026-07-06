package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Colors;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.FloatArray;
import com.badlogic.gdx.utils.IntArray;
import com.badlogic.gdx.utils.Pool;
import com.badlogic.gdx.utils.Pools;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class GlyphLayout implements Pool.Poolable {
    private static final float epsilon = 1.0E-4f;
    public int glyphCount;
    public float height;
    public float width;
    private static final Pool<GlyphRun> glyphRunPool = Pools.get(GlyphRun.class);
    private static final IntArray colorStack = new IntArray(4);
    public final Array<GlyphRun> runs = new Array<>(1);
    public final IntArray colors = new IntArray(2);

    /* loaded from: classes.dex */
    public static class GlyphRun implements Pool.Poolable {
        public float width;

        /* renamed from: x, reason: collision with root package name */
        public float f8779x;

        /* renamed from: y, reason: collision with root package name */
        public float f8780y;
        public Array<BitmapFont.Glyph> glyphs = new Array<>();
        public FloatArray xAdvances = new FloatArray();

        void appendRun(GlyphRun glyphRun) {
            this.glyphs.addAll(glyphRun.glyphs);
            if (this.xAdvances.notEmpty()) {
                FloatArray floatArray = this.xAdvances;
                floatArray.size--;
            }
            this.xAdvances.addAll(glyphRun.xAdvances);
        }

        @Override // com.badlogic.gdx.utils.Pool.Poolable
        public void reset() {
            this.glyphs.clear();
            this.xAdvances.clear();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(this.glyphs.size + 32);
            Array<BitmapFont.Glyph> array = this.glyphs;
            int i4 = array.size;
            for (int i5 = 0; i5 < i4; i5++) {
                sb.append((char) array.get(i5).id);
            }
            String s4 = Application.s("٧");
            sb.append(s4);
            sb.append(this.f8779x);
            sb.append(s4);
            sb.append(this.f8780y);
            sb.append(s4);
            sb.append(this.width);
            return sb.toString();
        }
    }

    public GlyphLayout() {
    }

    public GlyphLayout(BitmapFont bitmapFont, CharSequence charSequence) {
        setText(bitmapFont, charSequence);
    }

    public GlyphLayout(BitmapFont bitmapFont, CharSequence charSequence, int i4, int i5, Color color, float f4, int i6, boolean z4, String str) {
        setText(bitmapFont, charSequence, i4, i5, color, f4, i6, z4, str);
    }

    public GlyphLayout(BitmapFont bitmapFont, CharSequence charSequence, Color color, float f4, int i4, boolean z4) {
        setText(bitmapFont, charSequence, color, f4, i4, z4);
    }

    private void alignRuns(float f4, int i4) {
        if ((i4 & 8) == 0) {
            boolean z4 = (i4 & 1) != 0;
            Array<GlyphRun> array = this.runs;
            GlyphRun[] glyphRunArr = array.items;
            int i5 = array.size;
            for (int i6 = 0; i6 < i5; i6++) {
                GlyphRun glyphRun = glyphRunArr[i6];
                float f5 = glyphRun.f8779x;
                float f6 = f4 - glyphRun.width;
                if (z4) {
                    f6 *= 0.5f;
                }
                glyphRun.f8779x = f5 + f6;
            }
        }
    }

    private void calculateWidths(BitmapFont.BitmapFontData bitmapFontData) {
        Array<GlyphRun> array = this.runs;
        GlyphRun[] glyphRunArr = array.items;
        int i4 = array.size;
        float f4 = 0.0f;
        for (int i5 = 0; i5 < i4; i5++) {
            GlyphRun glyphRun = glyphRunArr[i5];
            float[] fArr = glyphRun.xAdvances.items;
            float f5 = glyphRun.f8779x + fArr[0];
            Array<BitmapFont.Glyph> array2 = glyphRun.glyphs;
            BitmapFont.Glyph[] glyphArr = array2.items;
            int i6 = array2.size;
            float f6 = 0.0f;
            int i7 = 0;
            while (i7 < i6) {
                f6 = Math.max(f6, getGlyphWidth(glyphArr[i7], bitmapFontData) + f5);
                i7++;
                f5 += fArr[i7];
            }
            float max = Math.max(f5, f6);
            float f7 = glyphRun.f8779x;
            float f8 = max - f7;
            glyphRun.width = f8;
            f4 = Math.max(f4, f7 + f8);
        }
        this.width = f4;
    }

    private float getGlyphWidth(BitmapFont.Glyph glyph, BitmapFont.BitmapFontData bitmapFontData) {
        int i4;
        if (glyph.fixedWidth) {
            i4 = glyph.xadvance;
        } else {
            i4 = glyph.xoffset + glyph.width;
        }
        return (i4 * bitmapFontData.scaleX) - bitmapFontData.padRight;
    }

    private float getLineOffset(Array<BitmapFont.Glyph> array, BitmapFont.BitmapFontData bitmapFontData) {
        return (array.first().fixedWidth ? 0.0f : (-r2.xoffset) * bitmapFontData.scaleX) - bitmapFontData.padLeft;
    }

    private int parseColorMarkup(CharSequence charSequence, int i4, int i5) {
        if (i4 == i5) {
            return -1;
        }
        char charAt = charSequence.charAt(i4);
        int i6 = 0;
        if (charAt != '#') {
            if (charAt == '[') {
                return -2;
            }
            if (charAt == ']') {
                IntArray intArray = colorStack;
                if (intArray.size > 1) {
                    intArray.pop();
                }
                return 0;
            }
            for (int i7 = i4 + 1; i7 < i5; i7++) {
                if (charSequence.charAt(i7) == ']') {
                    Color color = Colors.get(charSequence.subSequence(i4, i7).toString());
                    if (color == null) {
                        return -1;
                    }
                    colorStack.add(color.toIntBits());
                    return i7 - i4;
                }
            }
            return -1;
        }
        int i8 = i4 + 1;
        while (true) {
            if (i8 >= i5) {
                break;
            }
            char charAt2 = charSequence.charAt(i8);
            if (charAt2 != ']') {
                int i9 = (i6 << 4) + charAt2;
                if (charAt2 >= '0' && charAt2 <= '9') {
                    i6 = i9 - 48;
                } else if (charAt2 >= 'A' && charAt2 <= 'F') {
                    i6 = i9 - 55;
                } else {
                    if (charAt2 < 'a' || charAt2 > 'f') {
                        break;
                    }
                    i6 = i9 - 87;
                }
                i8++;
            } else if (i8 >= i4 + 2 && i8 <= i4 + 9) {
                int i10 = i8 - i4;
                if (i10 < 8) {
                    i6 = (i6 << ((9 - i10) << 2)) | 255;
                }
                colorStack.add(Integer.reverseBytes(i6));
                return i10;
            }
        }
        return -1;
    }

    private void setLastGlyphXAdvance(BitmapFont.BitmapFontData bitmapFontData, GlyphRun glyphRun) {
        BitmapFont.Glyph peek = glyphRun.glyphs.peek();
        if (peek.fixedWidth) {
            return;
        }
        glyphRun.xAdvances.items[r4.size - 1] = getGlyphWidth(peek, bitmapFontData);
    }

    private void truncate(BitmapFont.BitmapFontData bitmapFontData, GlyphRun glyphRun, float f4, String str) {
        int i4 = glyphRun.glyphs.size;
        GlyphRun obtain = glyphRunPool.obtain();
        bitmapFontData.getGlyphs(obtain, str, 0, str.length(), null);
        float f5 = 0.0f;
        if (obtain.xAdvances.size > 0) {
            setLastGlyphXAdvance(bitmapFontData, obtain);
            FloatArray floatArray = obtain.xAdvances;
            float[] fArr = floatArray.items;
            int i5 = floatArray.size;
            for (int i6 = 1; i6 < i5; i6++) {
                f5 += fArr[i6];
            }
        }
        float f6 = f4 - f5;
        float f7 = glyphRun.f8779x;
        float[] fArr2 = glyphRun.xAdvances.items;
        int i7 = 0;
        while (i7 < glyphRun.xAdvances.size) {
            f7 += fArr2[i7];
            if (f7 > f6) {
                break;
            } else {
                i7++;
            }
        }
        if (i7 > 1) {
            glyphRun.glyphs.truncate(i7 - 1);
            glyphRun.xAdvances.truncate(i7);
            setLastGlyphXAdvance(bitmapFontData, glyphRun);
            FloatArray floatArray2 = obtain.xAdvances;
            int i8 = floatArray2.size;
            if (i8 > 0) {
                glyphRun.xAdvances.addAll(floatArray2, 1, i8 - 1);
            }
        } else {
            glyphRun.glyphs.clear();
            glyphRun.xAdvances.clear();
            glyphRun.xAdvances.addAll(obtain.xAdvances);
        }
        int i9 = i4 - glyphRun.glyphs.size;
        if (i9 > 0) {
            this.glyphCount -= i9;
            if (bitmapFontData.markupEnabled) {
                while (true) {
                    IntArray intArray = this.colors;
                    int i10 = intArray.size;
                    if (i10 <= 2 || intArray.get(i10 - 2) < this.glyphCount) {
                        break;
                    }
                    this.colors.size -= 2;
                }
            }
        }
        glyphRun.glyphs.addAll(obtain.glyphs);
        this.glyphCount += str.length();
        glyphRunPool.free(obtain);
    }

    private GlyphRun wrap(BitmapFont.BitmapFontData bitmapFontData, GlyphRun glyphRun, int i4) {
        GlyphRun glyphRun2;
        int i5;
        Array<BitmapFont.Glyph> array = glyphRun.glyphs;
        int i6 = array.size;
        FloatArray floatArray = glyphRun.xAdvances;
        int i7 = i4;
        while (i7 > 0 && bitmapFontData.isWhitespace((char) array.get(i7 - 1).id)) {
            i7--;
        }
        while (i4 < i6 && bitmapFontData.isWhitespace((char) array.get(i4).id)) {
            i4++;
        }
        if (i4 < i6) {
            glyphRun2 = glyphRunPool.obtain();
            Array<BitmapFont.Glyph> array2 = glyphRun2.glyphs;
            array2.addAll(array, 0, i7);
            array.removeRange(0, i4 - 1);
            glyphRun.glyphs = array2;
            glyphRun2.glyphs = array;
            FloatArray floatArray2 = glyphRun2.xAdvances;
            floatArray2.addAll(floatArray, 0, i7 + 1);
            floatArray.removeRange(1, i4);
            floatArray.items[0] = getLineOffset(array, bitmapFontData);
            glyphRun.xAdvances = floatArray2;
            glyphRun2.xAdvances = floatArray;
            int i8 = glyphRun.glyphs.size;
            int i9 = glyphRun2.glyphs.size;
            int i10 = (i6 - i8) - i9;
            int i11 = this.glyphCount - i10;
            this.glyphCount = i11;
            if (bitmapFontData.markupEnabled && i10 > 0) {
                int i12 = i11 - i9;
                for (int i13 = this.colors.size - 2; i13 >= 2; i13 -= 2) {
                    int i14 = this.colors.get(i13);
                    if (i14 <= i12) {
                        break;
                    }
                    this.colors.set(i13, i14 - i10);
                }
            }
        } else {
            array.truncate(i7);
            floatArray.truncate(i7 + 1);
            int i15 = i4 - i7;
            if (i15 > 0) {
                this.glyphCount -= i15;
                if (bitmapFontData.markupEnabled) {
                    IntArray intArray = this.colors;
                    if (intArray.get(intArray.size - 2) > this.glyphCount) {
                        int peek = this.colors.peek();
                        while (true) {
                            IntArray intArray2 = this.colors;
                            int i16 = intArray2.get(intArray2.size - 2);
                            i5 = this.glyphCount;
                            if (i16 <= i5) {
                                break;
                            }
                            this.colors.size -= 2;
                        }
                        IntArray intArray3 = this.colors;
                        intArray3.set(intArray3.size - 2, i5);
                        IntArray intArray4 = this.colors;
                        intArray4.set(intArray4.size - 1, peek);
                    }
                }
            }
            glyphRun2 = null;
        }
        if (i7 == 0) {
            glyphRunPool.free(glyphRun);
            this.runs.pop();
        } else {
            setLastGlyphXAdvance(bitmapFontData, glyphRun);
        }
        return glyphRun2;
    }

    @Override // com.badlogic.gdx.utils.Pool.Poolable
    public void reset() {
        glyphRunPool.freeAll(this.runs);
        this.runs.clear();
        this.colors.clear();
        this.glyphCount = 0;
        this.width = 0.0f;
        this.height = 0.0f;
    }

    public void setText(BitmapFont bitmapFont, CharSequence charSequence) {
        setText(bitmapFont, charSequence, 0, charSequence.length(), bitmapFont.getColor(), 0.0f, 8, false, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setText(com.badlogic.gdx.graphics.g2d.BitmapFont r25, java.lang.CharSequence r26, int r27, int r28, com.badlogic.gdx.graphics.Color r29, float r30, int r31, boolean r32, @com.badlogic.gdx.utils.Null java.lang.String r33) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.g2d.GlyphLayout.setText(com.badlogic.gdx.graphics.g2d.BitmapFont, java.lang.CharSequence, int, int, com.badlogic.gdx.graphics.Color, float, int, boolean, java.lang.String):void");
    }

    public void setText(BitmapFont bitmapFont, CharSequence charSequence, Color color, float f4, int i4, boolean z4) {
        setText(bitmapFont, charSequence, 0, charSequence.length(), color, f4, i4, z4, null);
    }

    public String toString() {
        if (this.runs.size == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append(this.width);
        sb.append('x');
        sb.append(this.height);
        sb.append('\n');
        int i4 = this.runs.size;
        for (int i5 = 0; i5 < i4; i5++) {
            sb.append(this.runs.get(i5).toString());
            sb.append('\n');
        }
        sb.setLength(sb.length() - 1);
        return sb.toString();
    }
}
