package com.badlogic.gdx.utils;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.GL31;
import com.badlogic.gdx.utils.JsonValue;
import com.google.android.play.core.common.Application;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public class UBJsonReader implements BaseJsonReader {
    public boolean oldFormat = true;

    @Override // com.badlogic.gdx.utils.BaseJsonReader
    public JsonValue parse(FileHandle fileHandle) {
        try {
            return parse(fileHandle.read(GL31.GL_SHADER_STORAGE_BARRIER_BIT));
        } catch (Exception e4) {
            throw new SerializationException(Application.s("ຑ") + fileHandle, e4);
        }
    }

    public JsonValue parse(DataInputStream dataInputStream) {
        try {
            return parse(dataInputStream, dataInputStream.readByte());
        } finally {
            StreamUtils.closeQuietly(dataInputStream);
        }
    }

    protected JsonValue parse(DataInputStream dataInputStream, byte b2) {
        if (b2 == 91) {
            return parseArray(dataInputStream);
        }
        if (b2 == 123) {
            return parseObject(dataInputStream);
        }
        if (b2 == 90) {
            return new JsonValue(JsonValue.ValueType.nullValue);
        }
        if (b2 == 84) {
            return new JsonValue(true);
        }
        if (b2 == 70) {
            return new JsonValue(false);
        }
        if (b2 != 66 && b2 != 85) {
            if (b2 == 105) {
                return new JsonValue(this.oldFormat ? dataInputStream.readShort() : dataInputStream.readByte());
            }
            if (b2 == 73) {
                return new JsonValue(this.oldFormat ? dataInputStream.readInt() : dataInputStream.readShort());
            }
            if (b2 == 108) {
                return new JsonValue(dataInputStream.readInt());
            }
            if (b2 == 76) {
                return new JsonValue(dataInputStream.readLong());
            }
            if (b2 == 100) {
                return new JsonValue(dataInputStream.readFloat());
            }
            if (b2 == 68) {
                return new JsonValue(dataInputStream.readDouble());
            }
            if (b2 == 115 || b2 == 83) {
                return new JsonValue(parseString(dataInputStream, b2));
            }
            if (b2 == 97 || b2 == 65) {
                return parseData(dataInputStream, b2);
            }
            if (b2 == 67) {
                return new JsonValue(dataInputStream.readChar());
            }
            throw new GdxRuntimeException(Application.s("ຒ"));
        }
        return new JsonValue(readUChar(dataInputStream));
    }

    @Override // com.badlogic.gdx.utils.BaseJsonReader
    public JsonValue parse(InputStream inputStream) {
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2 = null;
        try {
            try {
                dataInputStream = new DataInputStream(inputStream);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e4) {
            e = e4;
        }
        try {
            JsonValue parse = parse(dataInputStream);
            StreamUtils.closeQuietly(dataInputStream);
            return parse;
        } catch (IOException e5) {
            e = e5;
            throw new SerializationException(e);
        } catch (Throwable th2) {
            th = th2;
            dataInputStream2 = dataInputStream;
            StreamUtils.closeQuietly(dataInputStream2);
            throw th;
        }
    }

    protected JsonValue parseArray(DataInputStream dataInputStream) {
        byte b2;
        JsonValue jsonValue = new JsonValue(JsonValue.ValueType.array);
        byte readByte = dataInputStream.readByte();
        if (readByte == 36) {
            b2 = dataInputStream.readByte();
            readByte = dataInputStream.readByte();
        } else {
            b2 = 0;
        }
        long j2 = -1;
        if (readByte == 35) {
            j2 = parseSize(dataInputStream, false, -1L);
            if (j2 < 0) {
                throw new GdxRuntimeException(Application.s("ຒ"));
            }
            if (j2 == 0) {
                return jsonValue;
            }
            readByte = b2 == 0 ? dataInputStream.readByte() : b2;
        }
        JsonValue jsonValue2 = null;
        long j4 = 0;
        while (dataInputStream.available() > 0 && readByte != 93) {
            JsonValue parse = parse(dataInputStream, readByte);
            parse.parent = jsonValue;
            if (jsonValue2 != null) {
                parse.prev = jsonValue2;
                jsonValue2.next = parse;
                jsonValue.size++;
            } else {
                jsonValue.child = parse;
                jsonValue.size = 1;
            }
            if (j2 > 0) {
                j4++;
                if (j4 >= j2) {
                    break;
                }
            }
            jsonValue2 = parse;
            readByte = b2 == 0 ? dataInputStream.readByte() : b2;
        }
        return jsonValue;
    }

    protected JsonValue parseData(DataInputStream dataInputStream, byte b2) {
        byte readByte = dataInputStream.readByte();
        long readUInt = b2 == 65 ? readUInt(dataInputStream) : readUChar(dataInputStream);
        JsonValue jsonValue = new JsonValue(JsonValue.ValueType.array);
        JsonValue jsonValue2 = null;
        long j2 = 0;
        while (j2 < readUInt) {
            JsonValue parse = parse(dataInputStream, readByte);
            parse.parent = jsonValue;
            if (jsonValue2 != null) {
                jsonValue2.next = parse;
                jsonValue.size++;
            } else {
                jsonValue.child = parse;
                jsonValue.size = 1;
            }
            j2++;
            jsonValue2 = parse;
        }
        return jsonValue;
    }

    protected JsonValue parseObject(DataInputStream dataInputStream) {
        byte b2;
        JsonValue jsonValue = new JsonValue(JsonValue.ValueType.object);
        byte readByte = dataInputStream.readByte();
        if (readByte == 36) {
            b2 = dataInputStream.readByte();
            readByte = dataInputStream.readByte();
        } else {
            b2 = 0;
        }
        long j2 = -1;
        if (readByte == 35) {
            j2 = parseSize(dataInputStream, false, -1L);
            if (j2 < 0) {
                throw new GdxRuntimeException(Application.s("ຒ"));
            }
            if (j2 == 0) {
                return jsonValue;
            }
            readByte = dataInputStream.readByte();
        }
        JsonValue jsonValue2 = null;
        long j4 = 0;
        while (dataInputStream.available() > 0 && readByte != 125) {
            String parseString = parseString(dataInputStream, true, readByte);
            JsonValue parse = parse(dataInputStream, b2 == 0 ? dataInputStream.readByte() : b2);
            parse.setName(parseString);
            parse.parent = jsonValue;
            if (jsonValue2 != null) {
                parse.prev = jsonValue2;
                jsonValue2.next = parse;
                jsonValue.size++;
            } else {
                jsonValue.child = parse;
                jsonValue.size = 1;
            }
            if (j2 > 0) {
                j4++;
                if (j4 >= j2) {
                    break;
                }
            }
            readByte = dataInputStream.readByte();
            jsonValue2 = parse;
        }
        return jsonValue;
    }

    protected long parseSize(DataInputStream dataInputStream, byte b2, boolean z4, long j2) {
        return b2 == 105 ? readUChar(dataInputStream) : b2 == 73 ? readUShort(dataInputStream) : b2 == 108 ? readUInt(dataInputStream) : b2 == 76 ? dataInputStream.readLong() : z4 ? ((b2 & 255) << 24) | ((dataInputStream.readByte() & 255) << 16) | ((dataInputStream.readByte() & 255) << 8) | (dataInputStream.readByte() & 255) : j2;
    }

    protected long parseSize(DataInputStream dataInputStream, boolean z4, long j2) {
        return parseSize(dataInputStream, dataInputStream.readByte(), z4, j2);
    }

    protected String parseString(DataInputStream dataInputStream, byte b2) {
        return parseString(dataInputStream, false, b2);
    }

    protected String parseString(DataInputStream dataInputStream, boolean z4, byte b2) {
        long j2 = -1;
        if (b2 == 83) {
            j2 = parseSize(dataInputStream, true, -1L);
        } else if (b2 == 115) {
            j2 = readUChar(dataInputStream);
        } else if (z4) {
            j2 = parseSize(dataInputStream, b2, false, -1L);
        }
        if (j2 >= 0) {
            return j2 > 0 ? readString(dataInputStream, j2) : "";
        }
        throw new GdxRuntimeException(Application.s("ຓ"));
    }

    protected String readString(DataInputStream dataInputStream, long j2) {
        byte[] bArr = new byte[(int) j2];
        dataInputStream.readFully(bArr);
        return new String(bArr, Application.s("ດ"));
    }

    protected short readUChar(DataInputStream dataInputStream) {
        return (short) (dataInputStream.readByte() & 255);
    }

    protected long readUInt(DataInputStream dataInputStream) {
        return dataInputStream.readInt();
    }

    protected int readUShort(DataInputStream dataInputStream) {
        return dataInputStream.readShort() & 65535;
    }
}
