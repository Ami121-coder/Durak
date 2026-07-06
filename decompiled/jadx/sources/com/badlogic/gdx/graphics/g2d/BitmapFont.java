package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.FloatArray;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class BitmapFont implements Disposable {
    private static final int LOG2_PAGE_SIZE = 9;
    private static final int PAGES = 128;
    private static final int PAGE_SIZE = 512;
    private final BitmapFontCache cache;
    final BitmapFontData data;
    private boolean flipped;
    boolean integer;
    private boolean ownsTexture;
    Array<TextureRegion> regions;

    /* loaded from: classes.dex */
    public static class BitmapFontData {
        public float ascent;
        public float blankLineScale;
        public char[] breakChars;
        public char[] capChars;
        public float capHeight;
        public float cursorX;
        public float descent;
        public float down;
        public boolean flipped;
        public FileHandle fontFile;
        public final Glyph[][] glyphs;
        public String[] imagePaths;
        public float lineHeight;
        public boolean markupEnabled;
        public Glyph missingGlyph;
        public String name;
        public float padBottom;
        public float padLeft;
        public float padRight;
        public float padTop;
        public float scaleX;
        public float scaleY;
        public float spaceXadvance;
        public char[] xChars;
        public float xHeight;

        public BitmapFontData() {
            this.capHeight = 1.0f;
            this.blankLineScale = 1.0f;
            this.scaleX = 1.0f;
            this.scaleY = 1.0f;
            this.glyphs = new Glyph[128];
            this.xHeight = 1.0f;
            this.xChars = new char[]{'x', 'e', 'a', 'o', 'n', 's', 'r', 'c', 'u', 'm', 'v', 'w', 'z'};
            this.capChars = new char[]{'M', 'N', 'B', 'D', 'C', 'E', 'F', 'K', 'A', 'G', 'H', 'I', 'J', 'L', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
        }

        public BitmapFontData(FileHandle fileHandle, boolean z4) {
            this.capHeight = 1.0f;
            this.blankLineScale = 1.0f;
            this.scaleX = 1.0f;
            this.scaleY = 1.0f;
            this.glyphs = new Glyph[128];
            this.xHeight = 1.0f;
            this.xChars = new char[]{'x', 'e', 'a', 'o', 'n', 's', 'r', 'c', 'u', 'm', 'v', 'w', 'z'};
            this.capChars = new char[]{'M', 'N', 'B', 'D', 'C', 'E', 'F', 'K', 'A', 'G', 'H', 'I', 'J', 'L', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
            this.fontFile = fileHandle;
            this.flipped = z4;
            load(fileHandle, z4);
        }

        public Glyph getFirstGlyph() {
            for (Glyph[] glyphArr : this.glyphs) {
                if (glyphArr != null) {
                    for (Glyph glyph : glyphArr) {
                        if (glyph != null && glyph.height != 0 && glyph.width != 0) {
                            return glyph;
                        }
                    }
                }
            }
            throw new GdxRuntimeException(Application.s("إ"));
        }

        public FileHandle getFontFile() {
            return this.fontFile;
        }

        public Glyph getGlyph(char c2) {
            Glyph[] glyphArr = this.glyphs[c2 / 512];
            if (glyphArr != null) {
                return glyphArr[c2 & 511];
            }
            return null;
        }

        public void getGlyphs(GlyphLayout.GlyphRun glyphRun, CharSequence charSequence, int i4, int i5, Glyph glyph) {
            Glyph glyph2;
            int i6 = i5 - i4;
            if (i6 == 0) {
                return;
            }
            boolean z4 = this.markupEnabled;
            float f4 = this.scaleX;
            Array<Glyph> array = glyphRun.glyphs;
            FloatArray floatArray = glyphRun.xAdvances;
            array.ensureCapacity(i6);
            glyphRun.xAdvances.ensureCapacity(i6 + 1);
            do {
                int i7 = i4 + 1;
                char charAt = charSequence.charAt(i4);
                if (charAt == '\r' || ((glyph2 = getGlyph(charAt)) == null && (glyph2 = this.missingGlyph) == null)) {
                    i4 = i7;
                } else {
                    array.add(glyph2);
                    floatArray.add(glyph == null ? glyph2.fixedWidth ? 0.0f : ((-glyph2.xoffset) * f4) - this.padLeft : (glyph.xadvance + glyph.getKerning(charAt)) * f4);
                    i4 = (z4 && charAt == '[' && i7 < i5 && charSequence.charAt(i7) == '[') ? i4 + 2 : i7;
                    glyph = glyph2;
                }
            } while (i4 < i5);
            if (glyph != null) {
                floatArray.add(glyph.fixedWidth ? glyph.xadvance * f4 : ((glyph.width + glyph.xoffset) * f4) - this.padRight);
            }
        }

        public String getImagePath(int i4) {
            return this.imagePaths[i4];
        }

        public String[] getImagePaths() {
            return this.imagePaths;
        }

        public int getWrapIndex(Array<Glyph> array, int i4) {
            int i5 = i4 - 1;
            Glyph[] glyphArr = array.items;
            char c2 = (char) glyphArr[i5].id;
            if (isWhitespace(c2)) {
                return i5;
            }
            if (isBreakChar(c2)) {
                i5 = i4 - 2;
            }
            while (i5 > 0) {
                char c4 = (char) glyphArr[i5].id;
                if (isWhitespace(c4) || isBreakChar(c4)) {
                    return i5 + 1;
                }
                i5--;
            }
            return 0;
        }

        public boolean hasGlyph(char c2) {
            return (this.missingGlyph == null && getGlyph(c2) == null) ? false : true;
        }

        public boolean isBreakChar(char c2) {
            char[] cArr = this.breakChars;
            if (cArr == null) {
                return false;
            }
            for (char c4 : cArr) {
                if (c2 == c4) {
                    return true;
                }
            }
            return false;
        }

        public boolean isWhitespace(char c2) {
            return c2 == '\t' || c2 == '\n' || c2 == '\r' || c2 == ' ';
        }

        /* JADX WARN: Removed duplicated region for block: B:109:0x0385 A[Catch: all -> 0x0292, Exception -> 0x0295, TryCatch #1 {all -> 0x0292, blocks: (B:64:0x0389, B:66:0x039c, B:68:0x03b6, B:69:0x03be, B:71:0x0406, B:72:0x041f, B:74:0x0432, B:75:0x0435, B:87:0x043b, B:77:0x0445, B:79:0x0449, B:81:0x044d, B:90:0x0411, B:92:0x03bb, B:132:0x0287, B:133:0x029a, B:135:0x02a7, B:137:0x02b0, B:141:0x02b5, B:142:0x02b9, B:144:0x02c8, B:146:0x02d1, B:150:0x02d6, B:152:0x02dc, B:156:0x0311, B:157:0x02e5, B:159:0x02ed, B:161:0x02f3, B:163:0x02f9, B:168:0x02fe, B:167:0x030a, B:175:0x031d, B:177:0x032c, B:179:0x0334, B:182:0x0318, B:210:0x04af, B:211:0x04cb, B:102:0x0348, B:107:0x0373, B:109:0x0385, B:195:0x045b, B:196:0x0468, B:197:0x0469, B:198:0x0476, B:199:0x0477, B:200:0x0484, B:201:0x0485, B:202:0x0492, B:203:0x0493, B:204:0x04a0, B:205:0x04a1, B:206:0x04ae), top: B:4:0x001c }] */
        /* JADX WARN: Removed duplicated region for block: B:112:0x036e A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:124:0x0261 A[Catch: all -> 0x00e6, Exception -> 0x00ec, TryCatch #7 {Exception -> 0x00ec, all -> 0x00e6, blocks: (B:5:0x001c, B:8:0x0022, B:10:0x004b, B:12:0x007d, B:14:0x008c, B:16:0x009a, B:18:0x00b7, B:20:0x00c7, B:22:0x00cb, B:25:0x00d7, B:26:0x00f3, B:28:0x00fa, B:30:0x0100, B:32:0x0114, B:34:0x0118, B:38:0x011f, B:39:0x0139, B:44:0x013c, B:45:0x0156, B:46:0x0157, B:48:0x016b, B:50:0x0193, B:51:0x019e, B:53:0x019f, B:54:0x01aa, B:56:0x01ab, B:57:0x01ae, B:60:0x01c4, B:62:0x01d1, B:96:0x01d7, B:97:0x01de, B:119:0x01f3, B:121:0x01f9, B:122:0x025b, B:124:0x0261, B:126:0x0270, B:127:0x0274, B:128:0x027b, B:130:0x027f, B:99:0x01e5), top: B:4:0x001c }] */
        /* JADX WARN: Removed duplicated region for block: B:130:0x027f A[Catch: all -> 0x00e6, Exception -> 0x00ec, TRY_LEAVE, TryCatch #7 {Exception -> 0x00ec, all -> 0x00e6, blocks: (B:5:0x001c, B:8:0x0022, B:10:0x004b, B:12:0x007d, B:14:0x008c, B:16:0x009a, B:18:0x00b7, B:20:0x00c7, B:22:0x00cb, B:25:0x00d7, B:26:0x00f3, B:28:0x00fa, B:30:0x0100, B:32:0x0114, B:34:0x0118, B:38:0x011f, B:39:0x0139, B:44:0x013c, B:45:0x0156, B:46:0x0157, B:48:0x016b, B:50:0x0193, B:51:0x019e, B:53:0x019f, B:54:0x01aa, B:56:0x01ab, B:57:0x01ae, B:60:0x01c4, B:62:0x01d1, B:96:0x01d7, B:97:0x01de, B:119:0x01f3, B:121:0x01f9, B:122:0x025b, B:124:0x0261, B:126:0x0270, B:127:0x0274, B:128:0x027b, B:130:0x027f, B:99:0x01e5), top: B:4:0x001c }] */
        /* JADX WARN: Removed duplicated region for block: B:135:0x02a7 A[Catch: all -> 0x0292, Exception -> 0x0295, TryCatch #1 {all -> 0x0292, blocks: (B:64:0x0389, B:66:0x039c, B:68:0x03b6, B:69:0x03be, B:71:0x0406, B:72:0x041f, B:74:0x0432, B:75:0x0435, B:87:0x043b, B:77:0x0445, B:79:0x0449, B:81:0x044d, B:90:0x0411, B:92:0x03bb, B:132:0x0287, B:133:0x029a, B:135:0x02a7, B:137:0x02b0, B:141:0x02b5, B:142:0x02b9, B:144:0x02c8, B:146:0x02d1, B:150:0x02d6, B:152:0x02dc, B:156:0x0311, B:157:0x02e5, B:159:0x02ed, B:161:0x02f3, B:163:0x02f9, B:168:0x02fe, B:167:0x030a, B:175:0x031d, B:177:0x032c, B:179:0x0334, B:182:0x0318, B:210:0x04af, B:211:0x04cb, B:102:0x0348, B:107:0x0373, B:109:0x0385, B:195:0x045b, B:196:0x0468, B:197:0x0469, B:198:0x0476, B:199:0x0477, B:200:0x0484, B:201:0x0485, B:202:0x0492, B:203:0x0493, B:204:0x04a0, B:205:0x04a1, B:206:0x04ae), top: B:4:0x001c }] */
        /* JADX WARN: Removed duplicated region for block: B:141:0x02b5 A[Catch: all -> 0x0292, Exception -> 0x0295, TryCatch #1 {all -> 0x0292, blocks: (B:64:0x0389, B:66:0x039c, B:68:0x03b6, B:69:0x03be, B:71:0x0406, B:72:0x041f, B:74:0x0432, B:75:0x0435, B:87:0x043b, B:77:0x0445, B:79:0x0449, B:81:0x044d, B:90:0x0411, B:92:0x03bb, B:132:0x0287, B:133:0x029a, B:135:0x02a7, B:137:0x02b0, B:141:0x02b5, B:142:0x02b9, B:144:0x02c8, B:146:0x02d1, B:150:0x02d6, B:152:0x02dc, B:156:0x0311, B:157:0x02e5, B:159:0x02ed, B:161:0x02f3, B:163:0x02f9, B:168:0x02fe, B:167:0x030a, B:175:0x031d, B:177:0x032c, B:179:0x0334, B:182:0x0318, B:210:0x04af, B:211:0x04cb, B:102:0x0348, B:107:0x0373, B:109:0x0385, B:195:0x045b, B:196:0x0468, B:197:0x0469, B:198:0x0476, B:199:0x0477, B:200:0x0484, B:201:0x0485, B:202:0x0492, B:203:0x0493, B:204:0x04a0, B:205:0x04a1, B:206:0x04ae), top: B:4:0x001c }] */
        /* JADX WARN: Removed duplicated region for block: B:144:0x02c8 A[Catch: all -> 0x0292, Exception -> 0x0295, TryCatch #1 {all -> 0x0292, blocks: (B:64:0x0389, B:66:0x039c, B:68:0x03b6, B:69:0x03be, B:71:0x0406, B:72:0x041f, B:74:0x0432, B:75:0x0435, B:87:0x043b, B:77:0x0445, B:79:0x0449, B:81:0x044d, B:90:0x0411, B:92:0x03bb, B:132:0x0287, B:133:0x029a, B:135:0x02a7, B:137:0x02b0, B:141:0x02b5, B:142:0x02b9, B:144:0x02c8, B:146:0x02d1, B:150:0x02d6, B:152:0x02dc, B:156:0x0311, B:157:0x02e5, B:159:0x02ed, B:161:0x02f3, B:163:0x02f9, B:168:0x02fe, B:167:0x030a, B:175:0x031d, B:177:0x032c, B:179:0x0334, B:182:0x0318, B:210:0x04af, B:211:0x04cb, B:102:0x0348, B:107:0x0373, B:109:0x0385, B:195:0x045b, B:196:0x0468, B:197:0x0469, B:198:0x0476, B:199:0x0477, B:200:0x0484, B:201:0x0485, B:202:0x0492, B:203:0x0493, B:204:0x04a0, B:205:0x04a1, B:206:0x04ae), top: B:4:0x001c }] */
        /* JADX WARN: Removed duplicated region for block: B:150:0x02d6 A[Catch: all -> 0x0292, Exception -> 0x0295, TryCatch #1 {all -> 0x0292, blocks: (B:64:0x0389, B:66:0x039c, B:68:0x03b6, B:69:0x03be, B:71:0x0406, B:72:0x041f, B:74:0x0432, B:75:0x0435, B:87:0x043b, B:77:0x0445, B:79:0x0449, B:81:0x044d, B:90:0x0411, B:92:0x03bb, B:132:0x0287, B:133:0x029a, B:135:0x02a7, B:137:0x02b0, B:141:0x02b5, B:142:0x02b9, B:144:0x02c8, B:146:0x02d1, B:150:0x02d6, B:152:0x02dc, B:156:0x0311, B:157:0x02e5, B:159:0x02ed, B:161:0x02f3, B:163:0x02f9, B:168:0x02fe, B:167:0x030a, B:175:0x031d, B:177:0x032c, B:179:0x0334, B:182:0x0318, B:210:0x04af, B:211:0x04cb, B:102:0x0348, B:107:0x0373, B:109:0x0385, B:195:0x045b, B:196:0x0468, B:197:0x0469, B:198:0x0476, B:199:0x0477, B:200:0x0484, B:201:0x0485, B:202:0x0492, B:203:0x0493, B:204:0x04a0, B:205:0x04a1, B:206:0x04ae), top: B:4:0x001c }] */
        /* JADX WARN: Removed duplicated region for block: B:177:0x032c A[Catch: all -> 0x0292, Exception -> 0x0295, TryCatch #1 {all -> 0x0292, blocks: (B:64:0x0389, B:66:0x039c, B:68:0x03b6, B:69:0x03be, B:71:0x0406, B:72:0x041f, B:74:0x0432, B:75:0x0435, B:87:0x043b, B:77:0x0445, B:79:0x0449, B:81:0x044d, B:90:0x0411, B:92:0x03bb, B:132:0x0287, B:133:0x029a, B:135:0x02a7, B:137:0x02b0, B:141:0x02b5, B:142:0x02b9, B:144:0x02c8, B:146:0x02d1, B:150:0x02d6, B:152:0x02dc, B:156:0x0311, B:157:0x02e5, B:159:0x02ed, B:161:0x02f3, B:163:0x02f9, B:168:0x02fe, B:167:0x030a, B:175:0x031d, B:177:0x032c, B:179:0x0334, B:182:0x0318, B:210:0x04af, B:211:0x04cb, B:102:0x0348, B:107:0x0373, B:109:0x0385, B:195:0x045b, B:196:0x0468, B:197:0x0469, B:198:0x0476, B:199:0x0477, B:200:0x0484, B:201:0x0485, B:202:0x0492, B:203:0x0493, B:204:0x04a0, B:205:0x04a1, B:206:0x04ae), top: B:4:0x001c }] */
        /* JADX WARN: Removed duplicated region for block: B:179:0x0334 A[Catch: all -> 0x0292, Exception -> 0x0295, TRY_LEAVE, TryCatch #1 {all -> 0x0292, blocks: (B:64:0x0389, B:66:0x039c, B:68:0x03b6, B:69:0x03be, B:71:0x0406, B:72:0x041f, B:74:0x0432, B:75:0x0435, B:87:0x043b, B:77:0x0445, B:79:0x0449, B:81:0x044d, B:90:0x0411, B:92:0x03bb, B:132:0x0287, B:133:0x029a, B:135:0x02a7, B:137:0x02b0, B:141:0x02b5, B:142:0x02b9, B:144:0x02c8, B:146:0x02d1, B:150:0x02d6, B:152:0x02dc, B:156:0x0311, B:157:0x02e5, B:159:0x02ed, B:161:0x02f3, B:163:0x02f9, B:168:0x02fe, B:167:0x030a, B:175:0x031d, B:177:0x032c, B:179:0x0334, B:182:0x0318, B:210:0x04af, B:211:0x04cb, B:102:0x0348, B:107:0x0373, B:109:0x0385, B:195:0x045b, B:196:0x0468, B:197:0x0469, B:198:0x0476, B:199:0x0477, B:200:0x0484, B:201:0x0485, B:202:0x0492, B:203:0x0493, B:204:0x04a0, B:205:0x04a1, B:206:0x04ae), top: B:4:0x001c }] */
        /* JADX WARN: Removed duplicated region for block: B:182:0x0318 A[Catch: all -> 0x0292, Exception -> 0x0295, TryCatch #1 {all -> 0x0292, blocks: (B:64:0x0389, B:66:0x039c, B:68:0x03b6, B:69:0x03be, B:71:0x0406, B:72:0x041f, B:74:0x0432, B:75:0x0435, B:87:0x043b, B:77:0x0445, B:79:0x0449, B:81:0x044d, B:90:0x0411, B:92:0x03bb, B:132:0x0287, B:133:0x029a, B:135:0x02a7, B:137:0x02b0, B:141:0x02b5, B:142:0x02b9, B:144:0x02c8, B:146:0x02d1, B:150:0x02d6, B:152:0x02dc, B:156:0x0311, B:157:0x02e5, B:159:0x02ed, B:161:0x02f3, B:163:0x02f9, B:168:0x02fe, B:167:0x030a, B:175:0x031d, B:177:0x032c, B:179:0x0334, B:182:0x0318, B:210:0x04af, B:211:0x04cb, B:102:0x0348, B:107:0x0373, B:109:0x0385, B:195:0x045b, B:196:0x0468, B:197:0x0469, B:198:0x0476, B:199:0x0477, B:200:0x0484, B:201:0x0485, B:202:0x0492, B:203:0x0493, B:204:0x04a0, B:205:0x04a1, B:206:0x04ae), top: B:4:0x001c }] */
        /* JADX WARN: Removed duplicated region for block: B:185:0x0298  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x00fa A[Catch: all -> 0x00e6, Exception -> 0x00ec, TryCatch #7 {Exception -> 0x00ec, all -> 0x00e6, blocks: (B:5:0x001c, B:8:0x0022, B:10:0x004b, B:12:0x007d, B:14:0x008c, B:16:0x009a, B:18:0x00b7, B:20:0x00c7, B:22:0x00cb, B:25:0x00d7, B:26:0x00f3, B:28:0x00fa, B:30:0x0100, B:32:0x0114, B:34:0x0118, B:38:0x011f, B:39:0x0139, B:44:0x013c, B:45:0x0156, B:46:0x0157, B:48:0x016b, B:50:0x0193, B:51:0x019e, B:53:0x019f, B:54:0x01aa, B:56:0x01ab, B:57:0x01ae, B:60:0x01c4, B:62:0x01d1, B:96:0x01d7, B:97:0x01de, B:119:0x01f3, B:121:0x01f9, B:122:0x025b, B:124:0x0261, B:126:0x0270, B:127:0x0274, B:128:0x027b, B:130:0x027f, B:99:0x01e5), top: B:4:0x001c }] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x039c A[Catch: all -> 0x0292, Exception -> 0x0295, TryCatch #1 {all -> 0x0292, blocks: (B:64:0x0389, B:66:0x039c, B:68:0x03b6, B:69:0x03be, B:71:0x0406, B:72:0x041f, B:74:0x0432, B:75:0x0435, B:87:0x043b, B:77:0x0445, B:79:0x0449, B:81:0x044d, B:90:0x0411, B:92:0x03bb, B:132:0x0287, B:133:0x029a, B:135:0x02a7, B:137:0x02b0, B:141:0x02b5, B:142:0x02b9, B:144:0x02c8, B:146:0x02d1, B:150:0x02d6, B:152:0x02dc, B:156:0x0311, B:157:0x02e5, B:159:0x02ed, B:161:0x02f3, B:163:0x02f9, B:168:0x02fe, B:167:0x030a, B:175:0x031d, B:177:0x032c, B:179:0x0334, B:182:0x0318, B:210:0x04af, B:211:0x04cb, B:102:0x0348, B:107:0x0373, B:109:0x0385, B:195:0x045b, B:196:0x0468, B:197:0x0469, B:198:0x0476, B:199:0x0477, B:200:0x0484, B:201:0x0485, B:202:0x0492, B:203:0x0493, B:204:0x04a0, B:205:0x04a1, B:206:0x04ae), top: B:4:0x001c }] */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0397 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void load(com.badlogic.gdx.files.FileHandle r23, boolean r24) {
            /*
                Method dump skipped, instructions count: 1244
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.g2d.BitmapFont.BitmapFontData.load(com.badlogic.gdx.files.FileHandle, boolean):void");
        }

        public void scale(float f4) {
            setScale(this.scaleX + f4, this.scaleY + f4);
        }

        public void setGlyph(int i4, Glyph glyph) {
            Glyph[][] glyphArr = this.glyphs;
            int i5 = i4 / 512;
            Glyph[] glyphArr2 = glyphArr[i5];
            if (glyphArr2 == null) {
                glyphArr2 = new Glyph[512];
                glyphArr[i5] = glyphArr2;
            }
            glyphArr2[i4 & 511] = glyph;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00a8  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x00b1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void setGlyphRegion(com.badlogic.gdx.graphics.g2d.BitmapFont.Glyph r18, com.badlogic.gdx.graphics.g2d.TextureRegion r19) {
            /*
                Method dump skipped, instructions count: 186
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.g2d.BitmapFont.BitmapFontData.setGlyphRegion(com.badlogic.gdx.graphics.g2d.BitmapFont$Glyph, com.badlogic.gdx.graphics.g2d.TextureRegion):void");
        }

        public void setLineHeight(float f4) {
            float f5 = f4 * this.scaleY;
            this.lineHeight = f5;
            if (!this.flipped) {
                f5 = -f5;
            }
            this.down = f5;
        }

        public void setScale(float f4) {
            setScale(f4, f4);
        }

        public void setScale(float f4, float f5) {
            if (f4 == 0.0f) {
                throw new IllegalArgumentException(Application.s("ق"));
            }
            if (f5 == 0.0f) {
                throw new IllegalArgumentException(Application.s("ف"));
            }
            float f6 = f4 / this.scaleX;
            float f7 = f5 / this.scaleY;
            this.lineHeight *= f7;
            this.spaceXadvance *= f6;
            this.xHeight *= f7;
            this.capHeight *= f7;
            this.ascent *= f7;
            this.descent *= f7;
            this.down *= f7;
            this.padLeft *= f6;
            this.padRight *= f6;
            this.padTop *= f7;
            this.padBottom *= f7;
            this.scaleX = f4;
            this.scaleY = f5;
        }

        public String toString() {
            String str = this.name;
            return str != null ? str : super.toString();
        }
    }

    /* loaded from: classes.dex */
    public static class Glyph {
        public boolean fixedWidth;
        public int height;
        public int id;
        public byte[][] kerning;
        public int page = 0;
        public int srcX;
        public int srcY;

        /* renamed from: u, reason: collision with root package name */
        public float f8774u;
        public float u2;

        /* renamed from: v, reason: collision with root package name */
        public float f8775v;

        /* renamed from: v2, reason: collision with root package name */
        public float f8776v2;
        public int width;
        public int xadvance;
        public int xoffset;
        public int yoffset;

        public int getKerning(char c2) {
            byte[] bArr;
            byte[][] bArr2 = this.kerning;
            if (bArr2 == null || (bArr = bArr2[c2 >>> '\t']) == null) {
                return 0;
            }
            return bArr[c2 & 511];
        }

        public void setKerning(int i4, int i5) {
            if (this.kerning == null) {
                this.kerning = new byte[128];
            }
            byte[][] bArr = this.kerning;
            int i6 = i4 >>> 9;
            byte[] bArr2 = bArr[i6];
            if (bArr2 == null) {
                bArr2 = new byte[512];
                bArr[i6] = bArr2;
            }
            bArr2[i4 & 511] = (byte) i5;
        }

        public String toString() {
            return Character.toString((char) this.id);
        }
    }

    public BitmapFont() {
        this(Gdx.files.classpath(Application.s("ك")), Gdx.files.classpath(Application.s("ل")), false, true);
    }

    public BitmapFont(FileHandle fileHandle) {
        this(fileHandle, false);
    }

    public BitmapFont(FileHandle fileHandle, FileHandle fileHandle2, boolean z4) {
        this(fileHandle, fileHandle2, z4, true);
    }

    public BitmapFont(FileHandle fileHandle, FileHandle fileHandle2, boolean z4, boolean z5) {
        this(new BitmapFontData(fileHandle, z4), new TextureRegion(new Texture(fileHandle2, false)), z5);
        this.ownsTexture = true;
    }

    public BitmapFont(FileHandle fileHandle, TextureRegion textureRegion) {
        this(fileHandle, textureRegion, false);
    }

    public BitmapFont(FileHandle fileHandle, TextureRegion textureRegion, boolean z4) {
        this(new BitmapFontData(fileHandle, z4), textureRegion, true);
    }

    public BitmapFont(FileHandle fileHandle, boolean z4) {
        this(new BitmapFontData(fileHandle, z4), (TextureRegion) null, true);
    }

    public BitmapFont(BitmapFontData bitmapFontData, TextureRegion textureRegion, boolean z4) {
        this(bitmapFontData, (Array<TextureRegion>) (textureRegion != null ? Array.with(textureRegion) : null), z4);
    }

    public BitmapFont(BitmapFontData bitmapFontData, Array<TextureRegion> array, boolean z4) {
        this.flipped = bitmapFontData.flipped;
        this.data = bitmapFontData;
        this.integer = z4;
        if (array == null || array.size == 0) {
            String[] strArr = bitmapFontData.imagePaths;
            if (strArr == null) {
                throw new IllegalArgumentException(Application.s("م"));
            }
            int length = strArr.length;
            this.regions = new Array<>(length);
            for (int i4 = 0; i4 < length; i4++) {
                FileHandle fileHandle = bitmapFontData.fontFile;
                this.regions.add(new TextureRegion(new Texture(fileHandle == null ? Gdx.files.internal(bitmapFontData.imagePaths[i4]) : Gdx.files.getFileHandle(bitmapFontData.imagePaths[i4], fileHandle.type()), false)));
            }
            this.ownsTexture = true;
        } else {
            this.regions = array;
            this.ownsTexture = false;
        }
        this.cache = newFontCache();
        load(bitmapFontData);
    }

    public BitmapFont(boolean z4) {
        this(Gdx.files.classpath(Application.s("ك")), Gdx.files.classpath(Application.s("ل")), z4, true);
    }

    static int indexOf(CharSequence charSequence, char c2, int i4) {
        int length = charSequence.length();
        while (i4 < length) {
            if (charSequence.charAt(i4) == c2) {
                return i4;
            }
            i4++;
        }
        return length;
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        if (!this.ownsTexture) {
            return;
        }
        int i4 = 0;
        while (true) {
            Array<TextureRegion> array = this.regions;
            if (i4 >= array.size) {
                return;
            }
            array.get(i4).getTexture().dispose();
            i4++;
        }
    }

    public GlyphLayout draw(Batch batch, CharSequence charSequence, float f4, float f5) {
        this.cache.clear();
        GlyphLayout addText = this.cache.addText(charSequence, f4, f5);
        this.cache.draw(batch);
        return addText;
    }

    public GlyphLayout draw(Batch batch, CharSequence charSequence, float f4, float f5, float f6, int i4, boolean z4) {
        this.cache.clear();
        GlyphLayout addText = this.cache.addText(charSequence, f4, f5, f6, i4, z4);
        this.cache.draw(batch);
        return addText;
    }

    public GlyphLayout draw(Batch batch, CharSequence charSequence, float f4, float f5, int i4, int i5, float f6, int i6, boolean z4) {
        this.cache.clear();
        GlyphLayout addText = this.cache.addText(charSequence, f4, f5, i4, i5, f6, i6, z4);
        this.cache.draw(batch);
        return addText;
    }

    public GlyphLayout draw(Batch batch, CharSequence charSequence, float f4, float f5, int i4, int i5, float f6, int i6, boolean z4, String str) {
        this.cache.clear();
        GlyphLayout addText = this.cache.addText(charSequence, f4, f5, i4, i5, f6, i6, z4, str);
        this.cache.draw(batch);
        return addText;
    }

    public void draw(Batch batch, GlyphLayout glyphLayout, float f4, float f5) {
        this.cache.clear();
        this.cache.addText(glyphLayout, f4, f5);
        this.cache.draw(batch);
    }

    public float getAscent() {
        return this.data.ascent;
    }

    public BitmapFontCache getCache() {
        return this.cache;
    }

    public float getCapHeight() {
        return this.data.capHeight;
    }

    public Color getColor() {
        return this.cache.getColor();
    }

    public BitmapFontData getData() {
        return this.data;
    }

    public float getDescent() {
        return this.data.descent;
    }

    public float getLineHeight() {
        return this.data.lineHeight;
    }

    public TextureRegion getRegion() {
        return this.regions.first();
    }

    public TextureRegion getRegion(int i4) {
        return this.regions.get(i4);
    }

    public Array<TextureRegion> getRegions() {
        return this.regions;
    }

    public float getScaleX() {
        return this.data.scaleX;
    }

    public float getScaleY() {
        return this.data.scaleY;
    }

    public float getSpaceXadvance() {
        return this.data.spaceXadvance;
    }

    public float getXHeight() {
        return this.data.xHeight;
    }

    public boolean isFlipped() {
        return this.flipped;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void load(BitmapFontData bitmapFontData) {
        for (Glyph[] glyphArr : bitmapFontData.glyphs) {
            if (glyphArr != null) {
                for (Glyph glyph : glyphArr) {
                    if (glyph != null) {
                        bitmapFontData.setGlyphRegion(glyph, this.regions.get(glyph.page));
                    }
                }
            }
        }
        Glyph glyph2 = bitmapFontData.missingGlyph;
        if (glyph2 != null) {
            bitmapFontData.setGlyphRegion(glyph2, this.regions.get(glyph2.page));
        }
    }

    public BitmapFontCache newFontCache() {
        return new BitmapFontCache(this, this.integer);
    }

    public boolean ownsTexture() {
        return this.ownsTexture;
    }

    public void setColor(float f4, float f5, float f6, float f7) {
        this.cache.getColor().set(f4, f5, f6, f7);
    }

    public void setColor(Color color) {
        this.cache.getColor().set(color);
    }

    public void setFixedWidthGlyphs(CharSequence charSequence) {
        int i4;
        BitmapFontData bitmapFontData = this.data;
        int length = charSequence.length();
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            Glyph glyph = bitmapFontData.getGlyph(charSequence.charAt(i6));
            if (glyph != null && (i4 = glyph.xadvance) > i5) {
                i5 = i4;
            }
        }
        int length2 = charSequence.length();
        for (int i7 = 0; i7 < length2; i7++) {
            Glyph glyph2 = bitmapFontData.getGlyph(charSequence.charAt(i7));
            if (glyph2 != null) {
                glyph2.xoffset += (i5 - glyph2.xadvance) / 2;
                glyph2.xadvance = i5;
                glyph2.kerning = null;
                glyph2.fixedWidth = true;
            }
        }
    }

    public void setOwnsTexture(boolean z4) {
        this.ownsTexture = z4;
    }

    public void setUseIntegerPositions(boolean z4) {
        this.integer = z4;
        this.cache.setUseIntegerPositions(z4);
    }

    public String toString() {
        String str = this.data.name;
        return str != null ? str : super.toString();
    }

    public boolean usesIntegerPositions() {
        return this.integer;
    }
}
