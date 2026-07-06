package com.badlogic.gdx.utils;

import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.Matrix4;
import com.google.android.play.core.common.Application;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;

/* loaded from: classes.dex */
public final class BufferUtils {
    static Array<ByteBuffer> unsafeBuffers = new Array<>();
    static int allocatedUnsafe = 0;

    private BufferUtils() {
    }

    private static int bytesToElements(Buffer buffer, int i4) {
        if (buffer instanceof ByteBuffer) {
            return i4;
        }
        if (!(buffer instanceof ShortBuffer) && !(buffer instanceof CharBuffer)) {
            if (buffer instanceof IntBuffer) {
                return i4 >>> 2;
            }
            if (buffer instanceof LongBuffer) {
                return i4 >>> 3;
            }
            if (buffer instanceof FloatBuffer) {
                return i4 >>> 2;
            }
            if (buffer instanceof DoubleBuffer) {
                return i4 >>> 3;
            }
            throw new GdxRuntimeException(Application.s("\u0cdb") + buffer.getClass().getName() + Application.s("\u0cdc"));
        }
        return i4 >>> 1;
    }

    public static native void clear(ByteBuffer byteBuffer, int i4);

    public static void copy(Buffer buffer, Buffer buffer2, int i4) {
        int elementsToBytes = elementsToBytes(buffer, i4);
        buffer2.limit(buffer2.position() + bytesToElements(buffer2, elementsToBytes));
        copyJni(buffer, positionInBytes(buffer), buffer2, positionInBytes(buffer2), elementsToBytes);
    }

    public static void copy(byte[] bArr, int i4, Buffer buffer, int i5) {
        buffer.limit(buffer.position() + bytesToElements(buffer, i5));
        copyJni(bArr, i4, buffer, positionInBytes(buffer), i5);
    }

    public static void copy(char[] cArr, int i4, int i5, Buffer buffer) {
        copyJni(cArr, i4, buffer, positionInBytes(buffer), i5 << 1);
    }

    public static void copy(char[] cArr, int i4, Buffer buffer, int i5) {
        int i6 = i5 << 1;
        buffer.limit(buffer.position() + bytesToElements(buffer, i6));
        copyJni(cArr, i4, buffer, positionInBytes(buffer), i6);
    }

    public static void copy(double[] dArr, int i4, int i5, Buffer buffer) {
        copyJni(dArr, i4, buffer, positionInBytes(buffer), i5 << 3);
    }

    public static void copy(double[] dArr, int i4, Buffer buffer, int i5) {
        int i6 = i5 << 3;
        buffer.limit(buffer.position() + bytesToElements(buffer, i6));
        copyJni(dArr, i4, buffer, positionInBytes(buffer), i6);
    }

    public static void copy(float[] fArr, int i4, int i5, Buffer buffer) {
        copyJni(fArr, i4, buffer, positionInBytes(buffer), i5 << 2);
    }

    public static void copy(float[] fArr, int i4, Buffer buffer, int i5) {
        int i6 = i5 << 2;
        buffer.limit(buffer.position() + bytesToElements(buffer, i6));
        copyJni(fArr, i4, buffer, positionInBytes(buffer), i6);
    }

    public static void copy(float[] fArr, Buffer buffer, int i4, int i5) {
        if (buffer instanceof ByteBuffer) {
            buffer.limit(i4 << 2);
        } else if (buffer instanceof FloatBuffer) {
            buffer.limit(i4);
        }
        copyJni(fArr, buffer, i4, i5);
        buffer.position(0);
    }

    public static void copy(int[] iArr, int i4, int i5, Buffer buffer) {
        copyJni(iArr, i4, buffer, positionInBytes(buffer), i5 << 2);
    }

    public static void copy(int[] iArr, int i4, Buffer buffer, int i5) {
        int i6 = i5 << 2;
        buffer.limit(buffer.position() + bytesToElements(buffer, i6));
        copyJni(iArr, i4, buffer, positionInBytes(buffer), i6);
    }

    public static void copy(long[] jArr, int i4, int i5, Buffer buffer) {
        copyJni(jArr, i4, buffer, positionInBytes(buffer), i5 << 3);
    }

    public static void copy(long[] jArr, int i4, Buffer buffer, int i5) {
        int i6 = i5 << 3;
        buffer.limit(buffer.position() + bytesToElements(buffer, i6));
        copyJni(jArr, i4, buffer, positionInBytes(buffer), i6);
    }

    public static void copy(short[] sArr, int i4, Buffer buffer, int i5) {
        int i6 = i5 << 1;
        buffer.limit(buffer.position() + bytesToElements(buffer, i6));
        copyJni(sArr, i4, buffer, positionInBytes(buffer), i6);
    }

    private static native void copyJni(Buffer buffer, int i4, Buffer buffer2, int i5, int i6);

    private static native void copyJni(byte[] bArr, int i4, Buffer buffer, int i5, int i6);

    private static native void copyJni(char[] cArr, int i4, Buffer buffer, int i5, int i6);

    private static native void copyJni(double[] dArr, int i4, Buffer buffer, int i5, int i6);

    private static native void copyJni(float[] fArr, int i4, Buffer buffer, int i5, int i6);

    private static native void copyJni(float[] fArr, Buffer buffer, int i4, int i5);

    private static native void copyJni(int[] iArr, int i4, Buffer buffer, int i5, int i6);

    private static native void copyJni(long[] jArr, int i4, Buffer buffer, int i5, int i6);

    private static native void copyJni(short[] sArr, int i4, Buffer buffer, int i5, int i6);

    public static void disposeUnsafeByteBuffer(ByteBuffer byteBuffer) {
        int capacity = byteBuffer.capacity();
        synchronized (unsafeBuffers) {
            if (!unsafeBuffers.removeValue(byteBuffer, true)) {
                throw new IllegalArgumentException(Application.s("ೝ"));
            }
        }
        allocatedUnsafe -= capacity;
        freeMemory(byteBuffer);
    }

    private static int elementsToBytes(Buffer buffer, int i4) {
        if (buffer instanceof ByteBuffer) {
            return i4;
        }
        if (!(buffer instanceof ShortBuffer) && !(buffer instanceof CharBuffer)) {
            if (buffer instanceof IntBuffer) {
                return i4 << 2;
            }
            if (buffer instanceof LongBuffer) {
                return i4 << 3;
            }
            if (buffer instanceof FloatBuffer) {
                return i4 << 2;
            }
            if (buffer instanceof DoubleBuffer) {
                return i4 << 3;
            }
            throw new GdxRuntimeException(Application.s("\u0cdb") + buffer.getClass().getName() + Application.s("\u0cdc"));
        }
        return i4 << 1;
    }

    private static native long find(Buffer buffer, int i4, int i5, Buffer buffer2, int i6, int i7);

    private static native long find(Buffer buffer, int i4, int i5, Buffer buffer2, int i6, int i7, float f4);

    private static native long find(Buffer buffer, int i4, int i5, float[] fArr, int i6, int i7);

    private static native long find(Buffer buffer, int i4, int i5, float[] fArr, int i6, int i7, float f4);

    private static native long find(float[] fArr, int i4, int i5, Buffer buffer, int i6, int i7);

    private static native long find(float[] fArr, int i4, int i5, Buffer buffer, int i6, int i7, float f4);

    private static native long find(float[] fArr, int i4, int i5, float[] fArr2, int i6, int i7);

    private static native long find(float[] fArr, int i4, int i5, float[] fArr2, int i6, int i7, float f4);

    public static long findFloats(Buffer buffer, int i4, Buffer buffer2, int i5) {
        return find(buffer, positionInBytes(buffer), i4, buffer2, positionInBytes(buffer2), i5);
    }

    public static long findFloats(Buffer buffer, int i4, Buffer buffer2, int i5, float f4) {
        return find(buffer, positionInBytes(buffer), i4, buffer2, positionInBytes(buffer2), i5, f4);
    }

    public static long findFloats(Buffer buffer, int i4, float[] fArr, int i5) {
        return find(buffer, positionInBytes(buffer), i4, fArr, 0, i5);
    }

    public static long findFloats(Buffer buffer, int i4, float[] fArr, int i5, float f4) {
        return find(buffer, positionInBytes(buffer), i4, fArr, 0, i5, f4);
    }

    public static long findFloats(float[] fArr, int i4, Buffer buffer, int i5) {
        return find(fArr, 0, i4, buffer, positionInBytes(buffer), i5);
    }

    public static long findFloats(float[] fArr, int i4, Buffer buffer, int i5, float f4) {
        return find(fArr, 0, i4, buffer, positionInBytes(buffer), i5, f4);
    }

    public static long findFloats(float[] fArr, int i4, float[] fArr2, int i5) {
        return find(fArr, 0, i4, fArr2, 0, i5);
    }

    public static long findFloats(float[] fArr, int i4, float[] fArr2, int i5, float f4) {
        return find(fArr, 0, i4, fArr2, 0, i5, f4);
    }

    private static native void freeMemory(ByteBuffer byteBuffer);

    public static int getAllocatedBytesUnsafe() {
        return allocatedUnsafe;
    }

    private static native long getBufferAddress(Buffer buffer);

    public static long getUnsafeBufferAddress(Buffer buffer) {
        return getBufferAddress(buffer) + buffer.position();
    }

    public static boolean isUnsafeByteBuffer(ByteBuffer byteBuffer) {
        boolean contains;
        synchronized (unsafeBuffers) {
            contains = unsafeBuffers.contains(byteBuffer, true);
        }
        return contains;
    }

    public static ByteBuffer newByteBuffer(int i4) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i4);
        allocateDirect.order(ByteOrder.nativeOrder());
        return allocateDirect;
    }

    public static CharBuffer newCharBuffer(int i4) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i4 * 2);
        allocateDirect.order(ByteOrder.nativeOrder());
        return allocateDirect.asCharBuffer();
    }

    private static native ByteBuffer newDisposableByteBuffer(int i4);

    public static DoubleBuffer newDoubleBuffer(int i4) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i4 * 8);
        allocateDirect.order(ByteOrder.nativeOrder());
        return allocateDirect.asDoubleBuffer();
    }

    public static FloatBuffer newFloatBuffer(int i4) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i4 * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        return allocateDirect.asFloatBuffer();
    }

    public static IntBuffer newIntBuffer(int i4) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i4 * 4);
        allocateDirect.order(ByteOrder.nativeOrder());
        return allocateDirect.asIntBuffer();
    }

    public static LongBuffer newLongBuffer(int i4) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i4 * 8);
        allocateDirect.order(ByteOrder.nativeOrder());
        return allocateDirect.asLongBuffer();
    }

    public static ShortBuffer newShortBuffer(int i4) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i4 * 2);
        allocateDirect.order(ByteOrder.nativeOrder());
        return allocateDirect.asShortBuffer();
    }

    public static ByteBuffer newUnsafeByteBuffer(int i4) {
        ByteBuffer newDisposableByteBuffer = newDisposableByteBuffer(i4);
        newDisposableByteBuffer.order(ByteOrder.nativeOrder());
        allocatedUnsafe += i4;
        synchronized (unsafeBuffers) {
            unsafeBuffers.add(newDisposableByteBuffer);
        }
        return newDisposableByteBuffer;
    }

    public static ByteBuffer newUnsafeByteBuffer(ByteBuffer byteBuffer) {
        allocatedUnsafe += byteBuffer.capacity();
        synchronized (unsafeBuffers) {
            unsafeBuffers.add(byteBuffer);
        }
        return byteBuffer;
    }

    private static int positionInBytes(Buffer buffer) {
        if (buffer instanceof ByteBuffer) {
            return buffer.position();
        }
        if (!(buffer instanceof ShortBuffer) && !(buffer instanceof CharBuffer)) {
            if (buffer instanceof IntBuffer) {
                return buffer.position() << 2;
            }
            if (buffer instanceof LongBuffer) {
                return buffer.position() << 3;
            }
            if (buffer instanceof FloatBuffer) {
                return buffer.position() << 2;
            }
            if (buffer instanceof DoubleBuffer) {
                return buffer.position() << 3;
            }
            throw new GdxRuntimeException(Application.s("\u0cdb") + buffer.getClass().getName() + Application.s("\u0cdc"));
        }
        return buffer.position() << 1;
    }

    public static void transform(Buffer buffer, int i4, int i5, int i6, Matrix3 matrix3) {
        transform(buffer, i4, i5, i6, matrix3, 0);
    }

    public static void transform(Buffer buffer, int i4, int i5, int i6, Matrix3 matrix3, int i7) {
        if (i4 == 2) {
            transformV2M3Jni(buffer, i5, i6, matrix3.val, positionInBytes(buffer) + i7);
        } else {
            if (i4 != 3) {
                throw new IllegalArgumentException();
            }
            transformV3M3Jni(buffer, i5, i6, matrix3.val, positionInBytes(buffer) + i7);
        }
    }

    public static void transform(Buffer buffer, int i4, int i5, int i6, Matrix4 matrix4) {
        transform(buffer, i4, i5, i6, matrix4, 0);
    }

    public static void transform(Buffer buffer, int i4, int i5, int i6, Matrix4 matrix4, int i7) {
        if (i4 == 2) {
            transformV2M4Jni(buffer, i5, i6, matrix4.val, positionInBytes(buffer) + i7);
        } else if (i4 == 3) {
            transformV3M4Jni(buffer, i5, i6, matrix4.val, positionInBytes(buffer) + i7);
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException();
            }
            transformV4M4Jni(buffer, i5, i6, matrix4.val, positionInBytes(buffer) + i7);
        }
    }

    public static void transform(float[] fArr, int i4, int i5, int i6, Matrix3 matrix3) {
        transform(fArr, i4, i5, i6, matrix3, 0);
    }

    public static void transform(float[] fArr, int i4, int i5, int i6, Matrix3 matrix3, int i7) {
        if (i4 == 2) {
            transformV2M3Jni(fArr, i5, i6, matrix3.val, i7);
        } else {
            if (i4 != 3) {
                throw new IllegalArgumentException();
            }
            transformV3M3Jni(fArr, i5, i6, matrix3.val, i7);
        }
    }

    public static void transform(float[] fArr, int i4, int i5, int i6, Matrix4 matrix4) {
        transform(fArr, i4, i5, i6, matrix4, 0);
    }

    public static void transform(float[] fArr, int i4, int i5, int i6, Matrix4 matrix4, int i7) {
        if (i4 == 2) {
            transformV2M4Jni(fArr, i5, i6, matrix4.val, i7);
        } else if (i4 == 3) {
            transformV3M4Jni(fArr, i5, i6, matrix4.val, i7);
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException();
            }
            transformV4M4Jni(fArr, i5, i6, matrix4.val, i7);
        }
    }

    private static native void transformV2M3Jni(Buffer buffer, int i4, int i5, float[] fArr, int i6);

    private static native void transformV2M3Jni(float[] fArr, int i4, int i5, float[] fArr2, int i6);

    private static native void transformV2M4Jni(Buffer buffer, int i4, int i5, float[] fArr, int i6);

    private static native void transformV2M4Jni(float[] fArr, int i4, int i5, float[] fArr2, int i6);

    private static native void transformV3M3Jni(Buffer buffer, int i4, int i5, float[] fArr, int i6);

    private static native void transformV3M3Jni(float[] fArr, int i4, int i5, float[] fArr2, int i6);

    private static native void transformV3M4Jni(Buffer buffer, int i4, int i5, float[] fArr, int i6);

    private static native void transformV3M4Jni(float[] fArr, int i4, int i5, float[] fArr2, int i6);

    private static native void transformV4M4Jni(Buffer buffer, int i4, int i5, float[] fArr, int i6);

    private static native void transformV4M4Jni(float[] fArr, int i4, int i5, float[] fArr2, int i6);
}
