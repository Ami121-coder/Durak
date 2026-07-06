package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import g.j;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class JsonWriter extends Writer {
    private JsonObject current;
    private boolean named;
    final Writer writer;
    private final Array<JsonObject> stack = new Array<>();
    private OutputType outputType = OutputType.json;
    private boolean quoteLongValues = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.badlogic.gdx.utils.JsonWriter$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$badlogic$gdx$utils$JsonWriter$OutputType;

        static {
            int[] iArr = new int[OutputType.values().length];
            $SwitchMap$com$badlogic$gdx$utils$JsonWriter$OutputType = iArr;
            try {
                iArr[OutputType.minimal.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$badlogic$gdx$utils$JsonWriter$OutputType[OutputType.javascript.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class JsonObject {
        final boolean array;
        boolean needsComma;

        JsonObject(boolean z4) {
            this.array = z4;
            JsonWriter.this.writer.write(z4 ? 91 : 123);
        }

        void close() {
            JsonWriter.this.writer.write(this.array ? 93 : j.N0);
        }
    }

    /* loaded from: classes.dex */
    public enum OutputType {
        json,
        javascript,
        minimal;

        private static Pattern javascriptPattern = Pattern.compile(Application.s("ඣ"));
        private static Pattern minimalNamePattern = Pattern.compile(Application.s("ඤ"));
        private static Pattern minimalValuePattern = Pattern.compile(Application.s("ඥ"));

        /* JADX WARN: Code restructure failed: missing block: B:4:0x0040, code lost:
        
            if (r1 != 2) goto L19;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.String quoteName(java.lang.String r5) {
            /*
                r4 = this;
                com.badlogic.gdx.utils.StringBuilder r0 = new com.badlogic.gdx.utils.StringBuilder
                r0.<init>(r5)
                r1 = 92
                java.lang.String r2 = "ඦ"
                java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
                com.badlogic.gdx.utils.StringBuilder r1 = r0.replace(r1, r2)
                r2 = 13
                java.lang.String r3 = "ට"
                java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)
                com.badlogic.gdx.utils.StringBuilder r1 = r1.replace(r2, r3)
                r2 = 10
                java.lang.String r3 = "ඨ"
                java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)
                com.badlogic.gdx.utils.StringBuilder r1 = r1.replace(r2, r3)
                r2 = 9
                java.lang.String r3 = "ඩ"
                java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)
                r1.replace(r2, r3)
                int[] r1 = com.badlogic.gdx.utils.JsonWriter.AnonymousClass1.$SwitchMap$com$badlogic$gdx$utils$JsonWriter$OutputType
                int r2 = r4.ordinal()
                r1 = r1[r2]
                r2 = 1
                if (r1 == r2) goto L43
                r5 = 2
                if (r1 == r5) goto L6c
                goto L7d
            L43:
                java.lang.String r1 = "ඪ"
                java.lang.String r1 = com.google.android.play.core.common.Application.s(r1)
                boolean r1 = r5.contains(r1)
                if (r1 != 0) goto L6c
                java.lang.String r1 = "ණ"
                java.lang.String r1 = com.google.android.play.core.common.Application.s(r1)
                boolean r5 = r5.contains(r1)
                if (r5 != 0) goto L6c
                java.util.regex.Pattern r5 = com.badlogic.gdx.utils.JsonWriter.OutputType.minimalNamePattern
                java.util.regex.Matcher r5 = r5.matcher(r0)
                boolean r5 = r5.matches()
                if (r5 == 0) goto L6c
                java.lang.String r5 = r0.toString()
                return r5
            L6c:
                java.util.regex.Pattern r5 = com.badlogic.gdx.utils.JsonWriter.OutputType.javascriptPattern
                java.util.regex.Matcher r5 = r5.matcher(r0)
                boolean r5 = r5.matches()
                if (r5 == 0) goto L7d
                java.lang.String r5 = r0.toString()
                return r5
            L7d:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                r5.<init>()
                r1 = 34
                r5.append(r1)
                java.lang.String r2 = "ඬ"
                java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
                com.badlogic.gdx.utils.StringBuilder r0 = r0.replace(r1, r2)
                java.lang.String r0 = r0.toString()
                r5.append(r0)
                r5.append(r1)
                java.lang.String r5 = r5.toString()
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.utils.JsonWriter.OutputType.quoteName(java.lang.String):java.lang.String");
        }

        public String quoteValue(@Null Object obj) {
            int length;
            String s4 = Application.s("ත");
            if (obj == null) {
                return s4;
            }
            String obj2 = obj.toString();
            if ((obj instanceof Number) || (obj instanceof Boolean)) {
                return obj2;
            }
            StringBuilder stringBuilder = new StringBuilder(obj2);
            stringBuilder.replace('\\', Application.s("ඦ")).replace('\r', Application.s("ට")).replace('\n', Application.s("ඨ")).replace('\t', Application.s("ඩ"));
            if (this == minimal && !obj2.equals(Application.s("ථ")) && !obj2.equals(Application.s("ද")) && !obj2.equals(s4) && !obj2.contains(Application.s("ඪ")) && !obj2.contains(Application.s("ණ")) && (length = stringBuilder.length()) > 0 && stringBuilder.charAt(length - 1) != ' ' && minimalValuePattern.matcher(stringBuilder).matches()) {
                return stringBuilder.toString();
            }
            return '\"' + stringBuilder.replace('\"', Application.s("ඬ")).toString() + '\"';
        }
    }

    public JsonWriter(Writer writer) {
        this.writer = writer;
    }

    private void requireCommaOrName() {
        JsonObject jsonObject = this.current;
        if (jsonObject == null) {
            return;
        }
        if (!jsonObject.array) {
            if (!this.named) {
                throw new IllegalStateException(Application.s("ධ"));
            }
            this.named = false;
        } else if (jsonObject.needsComma) {
            this.writer.write(44);
        } else {
            jsonObject.needsComma = true;
        }
    }

    public JsonWriter array() {
        requireCommaOrName();
        Array<JsonObject> array = this.stack;
        JsonObject jsonObject = new JsonObject(true);
        this.current = jsonObject;
        array.add(jsonObject);
        return this;
    }

    public JsonWriter array(String str) {
        return name(str).array();
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        while (this.stack.size > 0) {
            pop();
        }
        this.writer.close();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        this.writer.flush();
    }

    public Writer getWriter() {
        return this.writer;
    }

    public JsonWriter json(String str) {
        requireCommaOrName();
        this.writer.write(str);
        return this;
    }

    public JsonWriter json(String str, String str2) {
        return name(str).json(str2);
    }

    public JsonWriter name(String str) {
        JsonObject jsonObject = this.current;
        if (jsonObject == null || jsonObject.array) {
            throw new IllegalStateException(Application.s("න"));
        }
        if (jsonObject.needsComma) {
            this.writer.write(44);
        } else {
            jsonObject.needsComma = true;
        }
        this.writer.write(this.outputType.quoteName(str));
        this.writer.write(58);
        this.named = true;
        return this;
    }

    public JsonWriter object() {
        requireCommaOrName();
        Array<JsonObject> array = this.stack;
        JsonObject jsonObject = new JsonObject(false);
        this.current = jsonObject;
        array.add(jsonObject);
        return this;
    }

    public JsonWriter object(String str) {
        return name(str).object();
    }

    public JsonWriter pop() {
        if (this.named) {
            throw new IllegalStateException(Application.s("\u0db2"));
        }
        this.stack.pop().close();
        Array<JsonObject> array = this.stack;
        this.current = array.size == 0 ? null : array.peek();
        return this;
    }

    public JsonWriter set(String str, Object obj) {
        return name(str).value(obj);
    }

    public void setOutputType(OutputType outputType) {
        this.outputType = outputType;
    }

    public void setQuoteLongValues(boolean z4) {
        this.quoteLongValues = z4;
    }

    public JsonWriter value(@Null Object obj) {
        if (this.quoteLongValues && ((obj instanceof Long) || (obj instanceof Double) || (obj instanceof BigDecimal) || (obj instanceof BigInteger))) {
            obj = obj.toString();
        } else if (obj instanceof Number) {
            Number number = (Number) obj;
            long longValue = number.longValue();
            if (number.doubleValue() == longValue) {
                obj = Long.valueOf(longValue);
            }
        }
        requireCommaOrName();
        this.writer.write(this.outputType.quoteValue(obj));
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i4, int i5) {
        this.writer.write(cArr, i4, i5);
    }
}
