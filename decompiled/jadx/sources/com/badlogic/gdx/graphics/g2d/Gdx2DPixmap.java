package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class Gdx2DPixmap implements Disposable {
    public static final int GDX2D_BLEND_NONE = 0;
    public static final int GDX2D_BLEND_SRC_OVER = 1;
    public static final int GDX2D_FORMAT_ALPHA = 1;
    public static final int GDX2D_FORMAT_LUMINANCE_ALPHA = 2;
    public static final int GDX2D_FORMAT_RGB565 = 5;
    public static final int GDX2D_FORMAT_RGB888 = 3;
    public static final int GDX2D_FORMAT_RGBA4444 = 6;
    public static final int GDX2D_FORMAT_RGBA8888 = 4;
    public static final int GDX2D_SCALE_LINEAR = 1;
    public static final int GDX2D_SCALE_NEAREST = 0;
    long basePtr;
    int format;
    int height;
    long[] nativeData;
    ByteBuffer pixelPtr;
    int width;

    public Gdx2DPixmap(int i4, int i5, int i6) {
        long[] jArr = new long[4];
        this.nativeData = jArr;
        ByteBuffer newPixmap = newPixmap(jArr, i4, i5, i6);
        this.pixelPtr = newPixmap;
        if (newPixmap != null) {
            long[] jArr2 = this.nativeData;
            this.basePtr = jArr2[0];
            this.width = (int) jArr2[1];
            this.height = (int) jArr2[2];
            this.format = (int) jArr2[3];
            return;
        }
        throw new GdxRuntimeException(Application.s("ٚ") + i4 + Application.s("ٛ") + i5 + Application.s("ٜ") + getFormatString(i6));
    }

    public Gdx2DPixmap(InputStream inputStream, int i4) {
        this.nativeData = new long[4];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                break;
            } else {
                byteArrayOutputStream.write(bArr, 0, read);
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ByteBuffer load = load(this.nativeData, byteArray, 0, byteArray.length);
        this.pixelPtr = load;
        if (load == null) {
            throw new IOException(Application.s("ٝ") + getFailureReason());
        }
        long[] jArr = this.nativeData;
        this.basePtr = jArr[0];
        this.width = (int) jArr[1];
        this.height = (int) jArr[2];
        int i5 = (int) jArr[3];
        this.format = i5;
        if (i4 == 0 || i4 == i5) {
            return;
        }
        convert(i4);
    }

    public Gdx2DPixmap(ByteBuffer byteBuffer, int i4, int i5, int i6) {
        this.nativeData = new long[4];
        if (!byteBuffer.isDirect()) {
            throw new IOException(Application.s("ٞ"));
        }
        ByteBuffer loadByteBuffer = loadByteBuffer(this.nativeData, byteBuffer, i4, i5);
        this.pixelPtr = loadByteBuffer;
        if (loadByteBuffer == null) {
            throw new IOException(Application.s("ٝ") + getFailureReason());
        }
        long[] jArr = this.nativeData;
        this.basePtr = jArr[0];
        this.width = (int) jArr[1];
        this.height = (int) jArr[2];
        int i7 = (int) jArr[3];
        this.format = i7;
        if (i6 == 0 || i6 == i7) {
            return;
        }
        convert(i6);
    }

    public Gdx2DPixmap(ByteBuffer byteBuffer, long[] jArr) {
        this.nativeData = new long[4];
        this.pixelPtr = byteBuffer;
        this.basePtr = jArr[0];
        this.width = (int) jArr[1];
        this.height = (int) jArr[2];
        this.format = (int) jArr[3];
    }

    public Gdx2DPixmap(byte[] bArr, int i4, int i5, int i6) {
        long[] jArr = new long[4];
        this.nativeData = jArr;
        ByteBuffer load = load(jArr, bArr, i4, i5);
        this.pixelPtr = load;
        if (load == null) {
            throw new IOException(Application.s("ٝ") + getFailureReason());
        }
        long[] jArr2 = this.nativeData;
        this.basePtr = jArr2[0];
        this.width = (int) jArr2[1];
        this.height = (int) jArr2[2];
        int i7 = (int) jArr2[3];
        this.format = i7;
        if (i6 == 0 || i6 == i7) {
            return;
        }
        convert(i6);
    }

    private static native void clear(long j2, int i4);

    private void convert(int i4) {
        Gdx2DPixmap gdx2DPixmap = new Gdx2DPixmap(this.width, this.height, i4);
        gdx2DPixmap.setBlend(0);
        gdx2DPixmap.drawPixmap(this, 0, 0, 0, 0, this.width, this.height);
        dispose();
        this.basePtr = gdx2DPixmap.basePtr;
        this.format = gdx2DPixmap.format;
        this.height = gdx2DPixmap.height;
        this.nativeData = gdx2DPixmap.nativeData;
        this.pixelPtr = gdx2DPixmap.pixelPtr;
        this.width = gdx2DPixmap.width;
    }

    private static native void drawCircle(long j2, int i4, int i5, int i6, int i7);

    private static native void drawLine(long j2, int i4, int i5, int i6, int i7, int i8);

    private static native void drawPixmap(long j2, long j4, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11);

    private static native void drawRect(long j2, int i4, int i5, int i6, int i7, int i8);

    private static native void fillCircle(long j2, int i4, int i5, int i6, int i7);

    private static native void fillRect(long j2, int i4, int i5, int i6, int i7, int i8);

    private static native void fillTriangle(long j2, int i4, int i5, int i6, int i7, int i8, int i9, int i10);

    private static native void free(long j2);

    public static native String getFailureReason();

    private static String getFormatString(int i4) {
        switch (i4) {
            case 1:
                return Application.s("٥");
            case 2:
                return Application.s("٤");
            case 3:
                return Application.s("٣");
            case 4:
                return Application.s("٢");
            case 5:
                return Application.s("١");
            case 6:
                return Application.s("٠");
            default:
                return Application.s("ٟ");
        }
    }

    private static native int getPixel(long j2, int i4, int i5);

    private static native ByteBuffer load(long[] jArr, byte[] bArr, int i4, int i5);

    private static native ByteBuffer loadByteBuffer(long[] jArr, ByteBuffer byteBuffer, int i4, int i5);

    public static Gdx2DPixmap newPixmap(int i4, int i5, int i6) {
        try {
            return new Gdx2DPixmap(i4, i5, i6);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static Gdx2DPixmap newPixmap(InputStream inputStream, int i4) {
        try {
            return new Gdx2DPixmap(inputStream, i4);
        } catch (IOException unused) {
            return null;
        }
    }

    private static native ByteBuffer newPixmap(long[] jArr, int i4, int i5, int i6);

    private static native void setBlend(long j2, int i4);

    private static native void setPixel(long j2, int i4, int i5, int i6);

    private static native void setScale(long j2, int i4);

    public static int toGlFormat(int i4) {
        switch (i4) {
            case 1:
                return GL20.GL_ALPHA;
            case 2:
                return GL20.GL_LUMINANCE_ALPHA;
            case 3:
            case 5:
                return GL20.GL_RGB;
            case 4:
            case 6:
                return GL20.GL_RGBA;
            default:
                throw new GdxRuntimeException(Application.s("٦") + i4);
        }
    }

    public static int toGlType(int i4) {
        switch (i4) {
            case 1:
            case 2:
            case 3:
            case 4:
                return GL20.GL_UNSIGNED_BYTE;
            case 5:
                return GL20.GL_UNSIGNED_SHORT_5_6_5;
            case 6:
                return GL20.GL_UNSIGNED_SHORT_4_4_4_4;
            default:
                throw new GdxRuntimeException(Application.s("٦") + i4);
        }
    }

    public void clear(int i4) {
        clear(this.basePtr, i4);
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        free(this.basePtr);
    }

    public void drawCircle(int i4, int i5, int i6, int i7) {
        drawCircle(this.basePtr, i4, i5, i6, i7);
    }

    public void drawLine(int i4, int i5, int i6, int i7, int i8) {
        drawLine(this.basePtr, i4, i5, i6, i7, i8);
    }

    public void drawPixmap(Gdx2DPixmap gdx2DPixmap, int i4, int i5, int i6, int i7, int i8, int i9) {
        drawPixmap(gdx2DPixmap.basePtr, this.basePtr, i4, i5, i8, i9, i6, i7, i8, i9);
    }

    public void drawPixmap(Gdx2DPixmap gdx2DPixmap, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        drawPixmap(gdx2DPixmap.basePtr, this.basePtr, i4, i5, i6, i7, i8, i9, i10, i11);
    }

    public void drawRect(int i4, int i5, int i6, int i7, int i8) {
        drawRect(this.basePtr, i4, i5, i6, i7, i8);
    }

    public void fillCircle(int i4, int i5, int i6, int i7) {
        fillCircle(this.basePtr, i4, i5, i6, i7);
    }

    public void fillRect(int i4, int i5, int i6, int i7, int i8) {
        fillRect(this.basePtr, i4, i5, i6, i7, i8);
    }

    public void fillTriangle(int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        fillTriangle(this.basePtr, i4, i5, i6, i7, i8, i9, i10);
    }

    public int getFormat() {
        return this.format;
    }

    public String getFormatString() {
        return getFormatString(this.format);
    }

    public int getGLFormat() {
        return getGLInternalFormat();
    }

    public int getGLInternalFormat() {
        return toGlFormat(this.format);
    }

    public int getGLType() {
        return toGlType(this.format);
    }

    public int getHeight() {
        return this.height;
    }

    public int getPixel(int i4, int i5) {
        return getPixel(this.basePtr, i4, i5);
    }

    public ByteBuffer getPixels() {
        return this.pixelPtr;
    }

    public int getWidth() {
        return this.width;
    }

    public void setBlend(int i4) {
        setBlend(this.basePtr, i4);
    }

    public void setPixel(int i4, int i5, int i6) {
        setPixel(this.basePtr, i4, i5, i6);
    }

    public void setScale(int i4) {
        setScale(this.basePtr, i4);
    }
}
