package com.badlogic.gdx.utils;

import com.badlogic.gdx.net.HttpStatus;
import com.badlogic.gdx.utils.ObjectMap;
import com.google.android.play.core.common.Application;
import java.io.Writer;
import java.util.Date;

/* loaded from: classes.dex */
public final class PropertiesUtils {
    private static final int CONTINUE = 3;
    private static final int IGNORE = 5;
    private static final int KEY_DONE = 4;
    private static final String LINE_SEPARATOR = Application.s("ั");
    private static final int NONE = 0;
    private static final int SLASH = 1;
    private static final int UNICODE = 2;

    private PropertiesUtils() {
    }

    private static void dumpString(StringBuilder stringBuilder, String str, boolean z4, boolean z5) {
        int length = str.length();
        for (int i4 = 0; i4 < length; i4++) {
            char charAt = str.charAt(i4);
            if (charAt > '=' && charAt < 127) {
                stringBuilder.append(charAt == '\\' ? Application.s("ฤ") : Character.valueOf(charAt));
            } else if (charAt == '\t') {
                stringBuilder.append(Application.s("ส"));
            } else if (charAt == '\n') {
                stringBuilder.append(Application.s("ษ"));
            } else if (charAt == '\f') {
                stringBuilder.append(Application.s("ศ"));
            } else if (charAt == '\r') {
                stringBuilder.append(Application.s("ว"));
            } else if (charAt != ' ') {
                if (charAt == '!' || charAt == '#' || charAt == ':' || charAt == '=') {
                    stringBuilder.append('\\').append(charAt);
                } else if ((charAt < ' ' || charAt > '~') && z5) {
                    String hexString = Integer.toHexString(charAt);
                    stringBuilder.append(Application.s("ล"));
                    for (int i5 = 0; i5 < 4 - hexString.length(); i5++) {
                        stringBuilder.append('0');
                    }
                    stringBuilder.append(hexString);
                } else {
                    stringBuilder.append(charAt);
                }
            } else if (i4 == 0 || z4) {
                stringBuilder.append(Application.s("ฦ"));
            } else {
                stringBuilder.append(charAt);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x012a, code lost:
    
        if (r7 != 3) goto L106;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void load(com.badlogic.gdx.utils.ObjectMap<java.lang.String, java.lang.String> r16, java.io.Reader r17) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.PropertiesUtils.load(com.badlogic.gdx.utils.ObjectMap, java.io.Reader):void");
    }

    public static void store(ObjectMap<String, String> objectMap, Writer writer, String str) {
        storeImpl(objectMap, writer, str, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static void storeImpl(ObjectMap<String, String> objectMap, Writer writer, String str, boolean z4) {
        if (str != null) {
            writeComment(writer, str);
        }
        writer.write(Application.s("ะ"));
        writer.write(new Date().toString());
        String s4 = Application.s("ั");
        writer.write(s4);
        StringBuilder stringBuilder = new StringBuilder(HttpStatus.SC_OK);
        ObjectMap.Entries<String, String> it = objectMap.entries().iterator();
        while (it.hasNext()) {
            ObjectMap.Entry next = it.next();
            dumpString(stringBuilder, (String) next.key, true, z4);
            stringBuilder.append('=');
            dumpString(stringBuilder, (String) next.value, false, z4);
            writer.write(s4);
            writer.write(stringBuilder.toString());
            stringBuilder.setLength(0);
        }
        writer.flush();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x007b, code lost:
    
        if (r11.charAt(r4) != '!') goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void writeComment(java.io.Writer r10, java.lang.String r11) {
        /*
            java.lang.String r0 = "ะ"
            java.lang.String r0 = com.google.android.play.core.common.Application.s(r0)
            r10.write(r0)
            int r1 = r11.length()
            r2 = 0
            r3 = r2
            r4 = r3
        L10:
            java.lang.String r5 = "ั"
            java.lang.String r5 = com.google.android.play.core.common.Application.s(r5)
            if (r3 >= r1) goto L85
            char r6 = r11.charAt(r3)
            r7 = 13
            r8 = 10
            r9 = 255(0xff, float:3.57E-43)
            if (r6 > r9) goto L28
            if (r6 == r8) goto L28
            if (r6 != r7) goto L82
        L28:
            if (r4 == r3) goto L31
            java.lang.String r4 = r11.substring(r4, r3)
            r10.write(r4)
        L31:
            if (r6 <= r9) goto L55
            java.lang.String r4 = java.lang.Integer.toHexString(r6)
            java.lang.String r5 = "ล"
            java.lang.String r5 = com.google.android.play.core.common.Application.s(r5)
            r10.write(r5)
            r5 = r2
        L41:
            int r6 = r4.length()
            int r6 = 4 - r6
            if (r5 >= r6) goto L51
            r6 = 48
            r10.write(r6)
            int r5 = r5 + 1
            goto L41
        L51:
            r10.write(r4)
            goto L80
        L55:
            r10.write(r5)
            if (r6 != r7) goto L67
            int r4 = r1 + (-1)
            if (r3 == r4) goto L67
            int r4 = r3 + 1
            char r5 = r11.charAt(r4)
            if (r5 != r8) goto L67
            r3 = r4
        L67:
            int r4 = r1 + (-1)
            if (r3 == r4) goto L7d
            int r4 = r3 + 1
            char r5 = r11.charAt(r4)
            r6 = 35
            if (r5 == r6) goto L80
            char r4 = r11.charAt(r4)
            r5 = 33
            if (r4 == r5) goto L80
        L7d:
            r10.write(r0)
        L80:
            int r4 = r3 + 1
        L82:
            int r3 = r3 + 1
            goto L10
        L85:
            if (r4 == r3) goto L8e
            java.lang.String r11 = r11.substring(r4, r3)
            r10.write(r11)
        L8e:
            r10.write(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.PropertiesUtils.writeComment(java.io.Writer, java.lang.String):void");
    }
}
