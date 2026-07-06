package com.badlogic.gdx.utils;

import com.badlogic.gdx.files.FileHandle;
import com.google.android.play.core.common.Application;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* loaded from: classes.dex */
public class JsonSkimmer {
    static final int json_en_array = 23;
    static final int json_en_main = 1;
    static final int json_en_object = 5;
    static final int json_error = 0;
    static final int json_first_final = 35;
    static final int json_start = 1;
    private boolean stop;
    private static final byte[] _json_actions = init__json_actions_0();
    private static final short[] _json_key_offsets = init__json_key_offsets_0();
    private static final char[] _json_trans_keys = init__json_trans_keys_0();
    private static final byte[] _json_single_lengths = init__json_single_lengths_0();
    private static final byte[] _json_range_lengths = init__json_range_lengths_0();
    private static final short[] _json_index_offsets = init__json_index_offsets_0();
    private static final byte[] _json_indicies = init__json_indicies_0();
    private static final byte[] _json_trans_targs = init__json_trans_targs_0();
    private static final byte[] _json_trans_actions = init__json_trans_actions_0();
    private static final byte[] _json_eof_actions = init__json_eof_actions_0();

    private static byte[] init__json_actions_0() {
        return new byte[]{0, 1, 1, 1, 2, 1, 3, 1, 4, 1, 5, 1, 6, 1, 7, 1, 8, 2, 0, 7, 2, 0, 8, 2, 1, 3, 2, 1, 5};
    }

    private static byte[] init__json_eof_actions_0() {
        return new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0};
    }

    private static short[] init__json_index_offsets_0() {
        return new short[]{0, 0, 11, 14, 16, 19, 28, 34, 40, 43, 54, 62, 70, 79, 81, 90, 93, 96, 105, 108, 111, 113, 116, 119, 130, 138, 146, 157, 159, 170, 173, 176, 187, 190, 193, 196, 201, 206, 207};
    }

    private static byte[] init__json_indicies_0() {
        return new byte[]{1, 1, 2, 3, 4, 3, 5, 3, 6, 1, 0, 7, 7, 3, 8, 3, 9, 9, 3, 11, 11, 12, 13, 14, 3, 15, 11, 10, 16, 16, 17, 18, 16, 3, 19, 19, 20, 21, 19, 3, 22, 22, 3, 21, 21, 24, 3, 25, 3, 26, 3, 27, 21, 23, 28, 29, 29, 28, 30, 31, 32, 3, 33, 34, 34, 33, 13, 35, 15, 3, 34, 34, 12, 36, 37, 3, 15, 34, 10, 16, 3, 36, 36, 12, 3, 38, 3, 3, 36, 10, 39, 39, 3, 40, 40, 3, 13, 13, 12, 3, 41, 3, 15, 13, 10, 42, 42, 3, 43, 43, 3, 28, 3, 44, 44, 3, 45, 45, 3, 47, 47, 48, 49, 50, 3, 51, 52, 53, 47, 46, 54, 55, 55, 54, 56, 57, 58, 3, 59, 60, 60, 59, 49, 61, 52, 3, 60, 60, 48, 62, 63, 3, 51, 52, 53, 60, 46, 54, 3, 62, 62, 48, 3, 64, 3, 51, 3, 53, 62, 46, 65, 65, 3, 66, 66, 3, 49, 49, 48, 3, 67, 3, 51, 52, 53, 49, 46, 68, 68, 3, 69, 69, 3, 70, 70, 3, 8, 8, 71, 8, 3, 72, 72, 73, 72, 3, 3, 3, 0};
    }

    private static short[] init__json_key_offsets_0() {
        return new short[]{0, 0, 11, 13, 14, 16, 25, 31, 37, 39, 50, 57, 64, 73, 74, 83, 85, 87, 96, 98, 100, 101, 103, 105, 116, 123, 130, 141, 142, 153, 155, 157, 168, 170, 172, 174, 179, 184, 184};
    }

    private static byte[] init__json_range_lengths_0() {
        return new byte[]{0, 1, 0, 0, 0, 1, 1, 1, 0, 1, 0, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 1, 0, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0, 1, 1, 0, 0};
    }

    private static byte[] init__json_single_lengths_0() {
        return new byte[]{0, 9, 2, 1, 2, 7, 4, 4, 2, 9, 7, 7, 7, 1, 7, 2, 2, 7, 2, 2, 1, 2, 2, 9, 7, 7, 9, 1, 9, 2, 2, 9, 2, 2, 2, 3, 3, 0, 0};
    }

    private static byte[] init__json_trans_actions_0() {
        return new byte[]{13, 0, 15, 0, 0, 7, 3, 11, 1, 11, 17, 0, 20, 0, 0, 5, 1, 1, 1, 0, 0, 0, 11, 13, 15, 0, 7, 3, 1, 1, 1, 1, 23, 0, 0, 0, 0, 0, 0, 11, 11, 0, 11, 11, 11, 11, 13, 0, 15, 0, 0, 7, 9, 3, 1, 1, 1, 1, 26, 0, 0, 0, 0, 0, 0, 11, 11, 0, 11, 11, 11, 1, 0, 0};
    }

    private static char[] init__json_trans_keys_0() {
        return new char[]{'\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '\"', '*', '/', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '\r', ' ', '/', ':', '\t', '\n', '\r', ' ', '/', ':', '\t', '\n', '*', '/', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\t', '\n', '\r', ' ', ',', '/', '}', '\t', '\n', '\r', ' ', ',', '/', '}', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '\"', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '}', '\t', '\n', '*', '/', '*', '/', '\"', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\t', '\n', '\r', ' ', ',', '/', ']', '\t', '\n', '\r', ' ', ',', '/', ']', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '\"', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '*', '/', '\r', ' ', '\"', ',', '/', ':', '[', ']', '{', '\t', '\n', '*', '/', '*', '/', '*', '/', '\r', ' ', '/', '\t', '\n', '\r', ' ', '/', '\t', '\n', 0};
    }

    private static byte[] init__json_trans_targs_0() {
        return new byte[]{35, 1, 3, 0, 4, 36, 36, 36, 36, 1, 6, 5, 13, 17, 22, 37, 7, 8, 9, 7, 8, 9, 7, 10, 20, 21, 11, 11, 11, 12, 17, 19, 37, 11, 12, 19, 14, 16, 15, 14, 12, 18, 17, 11, 9, 5, 24, 23, 27, 31, 34, 25, 38, 25, 25, 26, 31, 33, 38, 25, 26, 33, 28, 30, 29, 28, 26, 32, 31, 25, 23, 2, 36, 2};
    }

    public boolean isStopped() {
        return this.stop;
    }

    public void parse(FileHandle fileHandle) {
        try {
            try {
                parse(fileHandle.reader(Application.s("൫")));
            } catch (Exception e4) {
                throw new SerializationException(Application.s("൬") + fileHandle, e4);
            }
        } catch (Exception e5) {
            throw new SerializationException(Application.s("൭") + fileHandle, e5);
        }
    }

    public void parse(InputStream inputStream) {
        try {
            parse(new InputStreamReader(inputStream, Application.s("൫")));
        } catch (Exception e4) {
            throw new SerializationException(Application.s("൮"), e4);
        }
    }

    public void parse(Reader reader) {
        char[] cArr = new char[1024];
        int i4 = 0;
        while (true) {
            try {
                try {
                    int read = reader.read(cArr, i4, cArr.length - i4);
                    if (read == -1) {
                        StreamUtils.closeQuietly(reader);
                        parse(cArr, 0, i4);
                        return;
                    } else if (read == 0) {
                        char[] cArr2 = new char[cArr.length * 2];
                        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
                        cArr = cArr2;
                    } else {
                        i4 += read;
                    }
                } catch (IOException e4) {
                    throw new SerializationException(Application.s("൯"), e4);
                }
            } catch (Throwable th) {
                StreamUtils.closeQuietly(reader);
                throw th;
            }
        }
    }

    public void parse(String str) {
        char[] charArray = str.toCharArray();
        parse(charArray, 0, charArray.length);
    }

    /* JADX WARN: Code restructure failed: missing block: B:205:0x01c6, code lost:
    
        r0 = 4;
        r6 = 1;
        r9 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x0259, code lost:
    
        if (r5 != r28) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x025b, code lost:
    
        r0 = com.badlogic.gdx.utils.JsonSkimmer._json_eof_actions[r10];
        r6 = r0 + 1;
        r0 = com.badlogic.gdx.utils.JsonSkimmer._json_actions[r0];
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0265, code lost:
    
        r4 = r0 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0267, code lost:
    
        if (r0 <= 0) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0269, code lost:
    
        r7 = r6 + 1;
        r0 = com.badlogic.gdx.utils.JsonSkimmer._json_actions[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x026f, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x0270, code lost:
    
        if (r0 == 1) goto L205;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0273, code lost:
    
        r0 = new java.lang.String(r26, r11, r5 - r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x027a, code lost:
    
        if (r12 == false) goto L210;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x027c, code lost:
    
        r0 = unescape(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x0284, code lost:
    
        if (r13 == false) goto L212;
     */
    /* JADX WARN: Code restructure failed: missing block: B:258:0x0286, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x028e, code lost:
    
        if (r25.stop == false) goto L216;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x0291, code lost:
    
        r14 = r0;
        r11 = r5;
        r15 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0294, code lost:
    
        r0 = r4;
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x0290, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0288, code lost:
    
        value(r14, r0, r15);
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:271:0x029a, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x029b, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0021, code lost:
    
        if (r9 != r0) goto L221;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x00cb. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0164 A[LOOP:7: B:114:0x012c->B:130:0x0164, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x024f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bb A[Catch: RuntimeException -> 0x006b, TRY_ENTER, TryCatch #6 {RuntimeException -> 0x006b, blocks: (B:13:0x0051, B:26:0x00bb, B:27:0x00c1, B:29:0x00c5, B:155:0x0185, B:202:0x01ba, B:204:0x01c2, B:211:0x01cc, B:213:0x01d5, B:215:0x01d8, B:216:0x01e0, B:222:0x01ee, B:224:0x01f6, B:228:0x01fb, B:230:0x0204, B:232:0x0207, B:233:0x0211, B:187:0x021c, B:189:0x0226, B:192:0x0236, B:198:0x0230, B:289:0x008c, B:301:0x0096, B:292:0x009b), top: B:12:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0245 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x02fa  */
    /* JADX WARN: Type inference failed for: r0v55, types: [int[]] */
    /* JADX WARN: Type inference failed for: r0v64, types: [int[]] */
    /* JADX WARN: Type inference failed for: r17v3, types: [int] */
    /* JADX WARN: Type inference failed for: r17v5, types: [int] */
    /* JADX WARN: Type inference failed for: r17v6, types: [int] */
    /* JADX WARN: Type inference failed for: r19v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int[]] */
    /* JADX WARN: Type inference failed for: r6v28, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void parse(char[] r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 820
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.JsonSkimmer.parse(char[], int, int):void");
    }

    protected void pop() {
    }

    protected void push(@Null String str, boolean z4) {
    }

    public void stop() {
        this.stop = true;
    }

    protected String unescape(String str) {
        int length = str.length();
        StringBuilder stringBuilder = new StringBuilder(length + 16);
        int i4 = 0;
        while (i4 < length) {
            int i5 = i4 + 1;
            char charAt = str.charAt(i4);
            if (charAt != '\\') {
                stringBuilder.append(charAt);
                i4 = i5;
            } else {
                if (i5 == length) {
                    break;
                }
                int i6 = i4 + 2;
                char charAt2 = str.charAt(i5);
                if (charAt2 == 'u') {
                    i4 += 6;
                    stringBuilder.append(Character.toChars(Integer.parseInt(str.substring(i6, i4), 16)));
                } else {
                    if (charAt2 != '\"' && charAt2 != '/' && charAt2 != '\\') {
                        if (charAt2 == 'b') {
                            charAt2 = '\b';
                        } else if (charAt2 == 'f') {
                            charAt2 = '\f';
                        } else if (charAt2 == 'n') {
                            charAt2 = '\n';
                        } else if (charAt2 == 'r') {
                            charAt2 = '\r';
                        } else {
                            if (charAt2 != 't') {
                                throw new SerializationException(Application.s("൴") + charAt2);
                            }
                            charAt2 = '\t';
                        }
                    }
                    stringBuilder.append(charAt2);
                    i4 = i6;
                }
            }
        }
        return stringBuilder.toString();
    }

    protected void value(@Null String str, String str2, boolean z4) {
    }
}
