package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.StreamUtils;
import com.google.android.play.core.common.Application;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.nio.ByteBuffer;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* loaded from: classes.dex */
public class ETC1 {
    public static int ETC1_RGB8_OES = 36196;
    public static int PKM_HEADER_SIZE = 16;

    /* loaded from: classes.dex */
    public static final class ETC1Data implements Disposable {
        public final ByteBuffer compressedData;
        public final int dataOffset;
        public final int height;
        public final int width;

        public ETC1Data(int i4, int i5, ByteBuffer byteBuffer, int i6) {
            this.width = i4;
            this.height = i5;
            this.compressedData = byteBuffer;
            this.dataOffset = i6;
            checkNPOT();
        }

        public ETC1Data(FileHandle fileHandle) {
            DataInputStream dataInputStream;
            byte[] bArr = new byte[GL20.GL_TEXTURE_MAG_FILTER];
            DataInputStream dataInputStream2 = null;
            try {
                try {
                    dataInputStream = new DataInputStream(new BufferedInputStream(new GZIPInputStream(fileHandle.read())));
                } catch (Exception e4) {
                    e = e4;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                this.compressedData = BufferUtils.newUnsafeByteBuffer(dataInputStream.readInt());
                while (true) {
                    int read = dataInputStream.read(bArr);
                    if (read == -1) {
                        this.compressedData.position(0);
                        ByteBuffer byteBuffer = this.compressedData;
                        byteBuffer.limit(byteBuffer.capacity());
                        StreamUtils.closeQuietly(dataInputStream);
                        this.width = ETC1.getWidthPKM(this.compressedData, 0);
                        this.height = ETC1.getHeightPKM(this.compressedData, 0);
                        int i4 = ETC1.PKM_HEADER_SIZE;
                        this.dataOffset = i4;
                        this.compressedData.position(i4);
                        checkNPOT();
                        return;
                    }
                    this.compressedData.put(bArr, 0, read);
                }
            } catch (Exception e5) {
                e = e5;
                dataInputStream2 = dataInputStream;
                throw new GdxRuntimeException(Application.s("ऌ") + fileHandle + Application.s("ऍ"), e);
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                StreamUtils.closeQuietly(dataInputStream2);
                throw th;
            }
        }

        private void checkNPOT() {
            if (MathUtils.isPowerOfTwo(this.width) && MathUtils.isPowerOfTwo(this.height)) {
                return;
            }
            System.out.println(Application.s("ऎ"));
        }

        @Override // com.badlogic.gdx.utils.Disposable
        public void dispose() {
            BufferUtils.disposeUnsafeByteBuffer(this.compressedData);
        }

        public boolean hasPKMHeader() {
            return this.dataOffset == 16;
        }

        public String toString() {
            boolean hasPKMHeader = hasPKMHeader();
            String s4 = Application.s("ए");
            String s5 = Application.s("ऐ");
            if (!hasPKMHeader) {
                return Application.s("औ") + this.width + s5 + this.height + s4 + (this.compressedData.capacity() - ETC1.PKM_HEADER_SIZE);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(ETC1.isValidPKM(this.compressedData, 0) ? Application.s("ऑ") : Application.s("ऒ"));
            sb.append(Application.s("ओ"));
            sb.append(ETC1.getWidthPKM(this.compressedData, 0));
            sb.append(s5);
            sb.append(ETC1.getHeightPKM(this.compressedData, 0));
            sb.append(s4);
            sb.append(this.compressedData.capacity() - ETC1.PKM_HEADER_SIZE);
            return sb.toString();
        }

        public void write(FileHandle fileHandle) {
            DataOutputStream dataOutputStream;
            byte[] bArr = new byte[GL20.GL_TEXTURE_MAG_FILTER];
            this.compressedData.position(0);
            ByteBuffer byteBuffer = this.compressedData;
            byteBuffer.limit(byteBuffer.capacity());
            DataOutputStream dataOutputStream2 = null;
            try {
                try {
                    dataOutputStream = new DataOutputStream(new GZIPOutputStream(fileHandle.write(false)));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e4) {
                e = e4;
            }
            try {
                dataOutputStream.writeInt(this.compressedData.capacity());
                int i4 = 0;
                while (i4 != this.compressedData.capacity()) {
                    int min = Math.min(this.compressedData.remaining(), GL20.GL_TEXTURE_MAG_FILTER);
                    this.compressedData.get(bArr, 0, min);
                    dataOutputStream.write(bArr, 0, min);
                    i4 += min;
                }
                StreamUtils.closeQuietly(dataOutputStream);
                this.compressedData.position(this.dataOffset);
                ByteBuffer byteBuffer2 = this.compressedData;
                byteBuffer2.limit(byteBuffer2.capacity());
            } catch (Exception e5) {
                e = e5;
                throw new GdxRuntimeException(Application.s("क") + fileHandle + Application.s("ऍ"), e);
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream2 = dataOutputStream;
                StreamUtils.closeQuietly(dataOutputStream2);
                throw th;
            }
        }
    }

    public static Pixmap decodeImage(ETC1Data eTC1Data, Pixmap.Format format) {
        int i4;
        int i5;
        int i6;
        if (eTC1Data.hasPKMHeader()) {
            i4 = getWidthPKM(eTC1Data.compressedData, 0);
            i6 = getHeightPKM(eTC1Data.compressedData, 0);
            i5 = 16;
        } else {
            i4 = eTC1Data.width;
            i5 = 0;
            i6 = eTC1Data.height;
        }
        int pixelSize = getPixelSize(format);
        Pixmap pixmap = new Pixmap(i4, i6, format);
        decodeImage(eTC1Data.compressedData, i5, pixmap.getPixels(), 0, i4, i6, pixelSize);
        return pixmap;
    }

    private static native void decodeImage(ByteBuffer byteBuffer, int i4, ByteBuffer byteBuffer2, int i5, int i6, int i7, int i8);

    public static ETC1Data encodeImage(Pixmap pixmap) {
        ByteBuffer encodeImage = encodeImage(pixmap.getPixels(), 0, pixmap.getWidth(), pixmap.getHeight(), getPixelSize(pixmap.getFormat()));
        BufferUtils.newUnsafeByteBuffer(encodeImage);
        return new ETC1Data(pixmap.getWidth(), pixmap.getHeight(), encodeImage, 0);
    }

    private static native ByteBuffer encodeImage(ByteBuffer byteBuffer, int i4, int i5, int i6, int i7);

    public static ETC1Data encodeImagePKM(Pixmap pixmap) {
        ByteBuffer encodeImagePKM = encodeImagePKM(pixmap.getPixels(), 0, pixmap.getWidth(), pixmap.getHeight(), getPixelSize(pixmap.getFormat()));
        BufferUtils.newUnsafeByteBuffer(encodeImagePKM);
        return new ETC1Data(pixmap.getWidth(), pixmap.getHeight(), encodeImagePKM, 16);
    }

    private static native ByteBuffer encodeImagePKM(ByteBuffer byteBuffer, int i4, int i5, int i6, int i7);

    public static native void formatHeader(ByteBuffer byteBuffer, int i4, int i5, int i6);

    public static native int getCompressedDataSize(int i4, int i5);

    static native int getHeightPKM(ByteBuffer byteBuffer, int i4);

    private static int getPixelSize(Pixmap.Format format) {
        if (format == Pixmap.Format.RGB565) {
            return 2;
        }
        if (format == Pixmap.Format.RGB888) {
            return 3;
        }
        throw new GdxRuntimeException(Application.s("ख"));
    }

    static native int getWidthPKM(ByteBuffer byteBuffer, int i4);

    static native boolean isValidPKM(ByteBuffer byteBuffer, int i4);
}
