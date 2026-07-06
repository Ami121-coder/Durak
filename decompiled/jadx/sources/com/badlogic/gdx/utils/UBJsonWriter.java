package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;
import g.j;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class UBJsonWriter implements Closeable {
    private JsonObject current;
    private boolean named;
    final DataOutputStream out;
    private final Array<JsonObject> stack = new Array<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class JsonObject {
        final boolean array;

        JsonObject(boolean z4) {
            this.array = z4;
            UBJsonWriter.this.out.writeByte(z4 ? 91 : 123);
        }

        void close() {
            UBJsonWriter.this.out.writeByte(this.array ? 93 : j.N0);
        }
    }

    public UBJsonWriter(OutputStream outputStream) {
        this.out = (DataOutputStream) (outputStream instanceof DataOutputStream ? outputStream : new DataOutputStream(outputStream));
    }

    private void checkName() {
        JsonObject jsonObject = this.current;
        if (jsonObject == null || jsonObject.array) {
            return;
        }
        if (!this.named) {
            throw new IllegalStateException(Application.s("ຕ"));
        }
        this.named = false;
    }

    public UBJsonWriter array() {
        JsonObject jsonObject = this.current;
        if (jsonObject != null && !jsonObject.array) {
            if (!this.named) {
                throw new IllegalStateException(Application.s("ຕ"));
            }
            this.named = false;
        }
        Array<JsonObject> array = this.stack;
        JsonObject jsonObject2 = new JsonObject(true);
        this.current = jsonObject2;
        array.add(jsonObject2);
        return this;
    }

    public UBJsonWriter array(String str) {
        name(str).array();
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        while (this.stack.size > 0) {
            pop();
        }
        this.out.close();
    }

    public void flush() {
        this.out.flush();
    }

    public UBJsonWriter name(String str) {
        JsonObject jsonObject = this.current;
        if (jsonObject == null || jsonObject.array) {
            throw new IllegalStateException(Application.s("ທ"));
        }
        byte[] bytes = str.getBytes(Application.s("ຖ"));
        if (bytes.length <= 127) {
            this.out.writeByte(105);
            this.out.writeByte(bytes.length);
        } else if (bytes.length <= 32767) {
            this.out.writeByte(73);
            this.out.writeShort(bytes.length);
        } else {
            this.out.writeByte(108);
            this.out.writeInt(bytes.length);
        }
        this.out.write(bytes);
        this.named = true;
        return this;
    }

    public UBJsonWriter object() {
        JsonObject jsonObject = this.current;
        if (jsonObject != null && !jsonObject.array) {
            if (!this.named) {
                throw new IllegalStateException(Application.s("ຕ"));
            }
            this.named = false;
        }
        Array<JsonObject> array = this.stack;
        JsonObject jsonObject2 = new JsonObject(false);
        this.current = jsonObject2;
        array.add(jsonObject2);
        return this;
    }

    public UBJsonWriter object(String str) {
        name(str).object();
        return this;
    }

    public UBJsonWriter pop() {
        return pop(false);
    }

    protected UBJsonWriter pop(boolean z4) {
        if (this.named) {
            throw new IllegalStateException(Application.s("ຘ"));
        }
        if (z4) {
            this.stack.pop();
        } else {
            this.stack.pop().close();
        }
        Array<JsonObject> array = this.stack;
        this.current = array.size == 0 ? null : array.peek();
        return this;
    }

    public UBJsonWriter set(String str) {
        return name(str).value();
    }

    public UBJsonWriter set(String str, byte b2) {
        return name(str).value(b2);
    }

    public UBJsonWriter set(String str, char c2) {
        return name(str).value(c2);
    }

    public UBJsonWriter set(String str, double d3) {
        return name(str).value(d3);
    }

    public UBJsonWriter set(String str, float f4) {
        return name(str).value(f4);
    }

    public UBJsonWriter set(String str, int i4) {
        return name(str).value(i4);
    }

    public UBJsonWriter set(String str, long j2) {
        return name(str).value(j2);
    }

    public UBJsonWriter set(String str, String str2) {
        return name(str).value(str2);
    }

    public UBJsonWriter set(String str, short s4) {
        return name(str).value(s4);
    }

    public UBJsonWriter set(String str, boolean z4) {
        return name(str).value(z4);
    }

    public UBJsonWriter set(String str, byte[] bArr) {
        return name(str).value(bArr);
    }

    public UBJsonWriter set(String str, char[] cArr) {
        return name(str).value(cArr);
    }

    public UBJsonWriter set(String str, double[] dArr) {
        return name(str).value(dArr);
    }

    public UBJsonWriter set(String str, float[] fArr) {
        return name(str).value(fArr);
    }

    public UBJsonWriter set(String str, int[] iArr) {
        return name(str).value(iArr);
    }

    public UBJsonWriter set(String str, long[] jArr) {
        return name(str).value(jArr);
    }

    public UBJsonWriter set(String str, String[] strArr) {
        return name(str).value(strArr);
    }

    public UBJsonWriter set(String str, short[] sArr) {
        return name(str).value(sArr);
    }

    public UBJsonWriter set(String str, boolean[] zArr) {
        return name(str).value(zArr);
    }

    public UBJsonWriter value() {
        checkName();
        this.out.writeByte(90);
        return this;
    }

    public UBJsonWriter value(byte b2) {
        checkName();
        this.out.writeByte(105);
        this.out.writeByte(b2);
        return this;
    }

    public UBJsonWriter value(char c2) {
        checkName();
        this.out.writeByte(73);
        this.out.writeChar(c2);
        return this;
    }

    public UBJsonWriter value(double d3) {
        checkName();
        this.out.writeByte(68);
        this.out.writeDouble(d3);
        return this;
    }

    public UBJsonWriter value(float f4) {
        checkName();
        this.out.writeByte(100);
        this.out.writeFloat(f4);
        return this;
    }

    public UBJsonWriter value(int i4) {
        checkName();
        this.out.writeByte(108);
        this.out.writeInt(i4);
        return this;
    }

    public UBJsonWriter value(long j2) {
        checkName();
        this.out.writeByte(76);
        this.out.writeLong(j2);
        return this;
    }

    public UBJsonWriter value(JsonValue jsonValue) {
        if (jsonValue.isObject()) {
            String str = jsonValue.name;
            if (str != null) {
                object(str);
            } else {
                object();
            }
            for (JsonValue jsonValue2 = jsonValue.child; jsonValue2 != null; jsonValue2 = jsonValue2.next) {
                value(jsonValue2);
            }
            pop();
        } else if (jsonValue.isArray()) {
            String str2 = jsonValue.name;
            if (str2 != null) {
                array(str2);
            } else {
                array();
            }
            for (JsonValue jsonValue3 = jsonValue.child; jsonValue3 != null; jsonValue3 = jsonValue3.next) {
                value(jsonValue3);
            }
            pop();
        } else if (jsonValue.isBoolean()) {
            String str3 = jsonValue.name;
            if (str3 != null) {
                name(str3);
            }
            value(jsonValue.asBoolean());
        } else if (jsonValue.isDouble()) {
            String str4 = jsonValue.name;
            if (str4 != null) {
                name(str4);
            }
            value(jsonValue.asDouble());
        } else if (jsonValue.isLong()) {
            String str5 = jsonValue.name;
            if (str5 != null) {
                name(str5);
            }
            value(jsonValue.asLong());
        } else if (jsonValue.isString()) {
            String str6 = jsonValue.name;
            if (str6 != null) {
                name(str6);
            }
            value(jsonValue.asString());
        } else {
            if (!jsonValue.isNull()) {
                throw new IOException(Application.s("ນ"));
            }
            String str7 = jsonValue.name;
            if (str7 != null) {
                name(str7);
            }
            value();
        }
        return this;
    }

    public UBJsonWriter value(Object obj) {
        if (obj == null) {
            return value();
        }
        if (obj instanceof Number) {
            Number number = (Number) obj;
            return obj instanceof Byte ? value(number.byteValue()) : obj instanceof Short ? value(number.shortValue()) : obj instanceof Integer ? value(number.intValue()) : obj instanceof Long ? value(number.longValue()) : obj instanceof Float ? value(number.floatValue()) : obj instanceof Double ? value(number.doubleValue()) : this;
        }
        if (obj instanceof Character) {
            return value(((Character) obj).charValue());
        }
        if (obj instanceof CharSequence) {
            return value(obj.toString());
        }
        throw new IOException(Application.s("ບ"));
    }

    public UBJsonWriter value(String str) {
        checkName();
        byte[] bytes = str.getBytes(Application.s("ຖ"));
        this.out.writeByte(83);
        if (bytes.length <= 127) {
            this.out.writeByte(105);
            this.out.writeByte(bytes.length);
        } else if (bytes.length <= 32767) {
            this.out.writeByte(73);
            this.out.writeShort(bytes.length);
        } else {
            this.out.writeByte(108);
            this.out.writeInt(bytes.length);
        }
        this.out.write(bytes);
        return this;
    }

    public UBJsonWriter value(short s4) {
        checkName();
        this.out.writeByte(73);
        this.out.writeShort(s4);
        return this;
    }

    public UBJsonWriter value(boolean z4) {
        checkName();
        this.out.writeByte(z4 ? 84 : 70);
        return this;
    }

    public UBJsonWriter value(byte[] bArr) {
        array();
        this.out.writeByte(36);
        this.out.writeByte(105);
        this.out.writeByte(35);
        value(bArr.length);
        for (byte b2 : bArr) {
            this.out.writeByte(b2);
        }
        pop(true);
        return this;
    }

    public UBJsonWriter value(char[] cArr) {
        array();
        this.out.writeByte(36);
        this.out.writeByte(67);
        this.out.writeByte(35);
        value(cArr.length);
        for (char c2 : cArr) {
            this.out.writeChar(c2);
        }
        pop(true);
        return this;
    }

    public UBJsonWriter value(double[] dArr) {
        array();
        this.out.writeByte(36);
        this.out.writeByte(68);
        this.out.writeByte(35);
        value(dArr.length);
        for (double d3 : dArr) {
            this.out.writeDouble(d3);
        }
        pop(true);
        return this;
    }

    public UBJsonWriter value(float[] fArr) {
        array();
        this.out.writeByte(36);
        this.out.writeByte(100);
        this.out.writeByte(35);
        value(fArr.length);
        for (float f4 : fArr) {
            this.out.writeFloat(f4);
        }
        pop(true);
        return this;
    }

    public UBJsonWriter value(int[] iArr) {
        array();
        this.out.writeByte(36);
        this.out.writeByte(108);
        this.out.writeByte(35);
        value(iArr.length);
        for (int i4 : iArr) {
            this.out.writeInt(i4);
        }
        pop(true);
        return this;
    }

    public UBJsonWriter value(long[] jArr) {
        array();
        this.out.writeByte(36);
        this.out.writeByte(76);
        this.out.writeByte(35);
        value(jArr.length);
        for (long j2 : jArr) {
            this.out.writeLong(j2);
        }
        pop(true);
        return this;
    }

    public UBJsonWriter value(String[] strArr) {
        array();
        this.out.writeByte(36);
        this.out.writeByte(83);
        this.out.writeByte(35);
        value(strArr.length);
        for (String str : strArr) {
            byte[] bytes = str.getBytes(Application.s("ຖ"));
            if (bytes.length <= 127) {
                this.out.writeByte(105);
                this.out.writeByte(bytes.length);
            } else if (bytes.length <= 32767) {
                this.out.writeByte(73);
                this.out.writeShort(bytes.length);
            } else {
                this.out.writeByte(108);
                this.out.writeInt(bytes.length);
            }
            this.out.write(bytes);
        }
        pop(true);
        return this;
    }

    public UBJsonWriter value(short[] sArr) {
        array();
        this.out.writeByte(36);
        this.out.writeByte(73);
        this.out.writeByte(35);
        value(sArr.length);
        for (short s4 : sArr) {
            this.out.writeShort(s4);
        }
        pop(true);
        return this;
    }

    public UBJsonWriter value(boolean[] zArr) {
        array();
        for (boolean z4 : zArr) {
            this.out.writeByte(z4 ? 84 : 70);
        }
        pop();
        return this;
    }
}
