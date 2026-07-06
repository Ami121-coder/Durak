package com.badlogic.gdx.graphics;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.utils.ByteArray;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.StreamUtils;
import com.google.android.play.core.common.Application;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.zip.CRC32;
import java.util.zip.CheckedOutputStream;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;

/* loaded from: classes.dex */
public class PixmapIO {

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class CIM {
        private static final int BUFFER_SIZE = 32000;
        private static final byte[] writeBuffer = new byte[BUFFER_SIZE];
        private static final byte[] readBuffer = new byte[BUFFER_SIZE];

        private CIM() {
        }

        /* JADX WARN: Not initialized variable reg: 1, insn: 0x0059: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:27:0x0059 */
        public static Pixmap read(FileHandle fileHandle) {
            Exception e4;
            Closeable closeable;
            Closeable closeable2 = null;
            try {
                try {
                    DataInputStream dataInputStream = new DataInputStream(new InflaterInputStream(new BufferedInputStream(fileHandle.read())));
                    try {
                        Pixmap pixmap = new Pixmap(dataInputStream.readInt(), dataInputStream.readInt(), Pixmap.Format.fromGdx2DPixmapFormat(dataInputStream.readInt()));
                        ByteBuffer pixels = pixmap.getPixels();
                        pixels.position(0);
                        pixels.limit(pixels.capacity());
                        synchronized (readBuffer) {
                            while (true) {
                                try {
                                    byte[] bArr = readBuffer;
                                    int read = dataInputStream.read(bArr);
                                    if (read > 0) {
                                        pixels.put(bArr, 0, read);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        pixels.position(0);
                        pixels.limit(pixels.capacity());
                        StreamUtils.closeQuietly(dataInputStream);
                        return pixmap;
                    } catch (Exception e5) {
                        e4 = e5;
                        throw new GdxRuntimeException(Application.s("ש") + fileHandle + Application.s("ת"), e4);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    closeable2 = closeable;
                    StreamUtils.closeQuietly(closeable2);
                    throw th;
                }
            } catch (Exception e6) {
                e4 = e6;
            } catch (Throwable th3) {
                th = th3;
                StreamUtils.closeQuietly(closeable2);
                throw th;
            }
        }

        public static void write(FileHandle fileHandle, Pixmap pixmap) {
            DataOutputStream dataOutputStream;
            DataOutputStream dataOutputStream2 = null;
            try {
                try {
                    dataOutputStream = new DataOutputStream(new DeflaterOutputStream(fileHandle.write(false)));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e4) {
                e = e4;
            }
            try {
                dataOutputStream.writeInt(pixmap.getWidth());
                dataOutputStream.writeInt(pixmap.getHeight());
                dataOutputStream.writeInt(Pixmap.Format.toGdx2DPixmapFormat(pixmap.getFormat()));
                ByteBuffer pixels = pixmap.getPixels();
                pixels.position(0);
                pixels.limit(pixels.capacity());
                int capacity = pixels.capacity() % BUFFER_SIZE;
                int capacity2 = pixels.capacity() / BUFFER_SIZE;
                synchronized (writeBuffer) {
                    for (int i4 = 0; i4 < capacity2; i4++) {
                        try {
                            byte[] bArr = writeBuffer;
                            pixels.get(bArr);
                            dataOutputStream.write(bArr);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    byte[] bArr2 = writeBuffer;
                    pixels.get(bArr2, 0, capacity);
                    dataOutputStream.write(bArr2, 0, capacity);
                }
                pixels.position(0);
                pixels.limit(pixels.capacity());
                StreamUtils.closeQuietly(dataOutputStream);
            } catch (Exception e5) {
                e = e5;
                throw new GdxRuntimeException(Application.s("\u05eb") + fileHandle + Application.s("ת"), e);
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream2 = dataOutputStream;
                StreamUtils.closeQuietly(dataOutputStream2);
                throw th;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class PNG implements Disposable {
        private static final byte COLOR_ARGB = 6;
        private static final byte COMPRESSION_DEFLATE = 0;
        private static final byte FILTER_NONE = 0;
        private static final int IDAT = 1229209940;
        private static final int IEND = 1229278788;
        private static final int IHDR = 1229472850;
        private static final byte INTERLACE_NONE = 0;
        private static final byte PAETH = 4;
        private static final byte[] SIGNATURE = {-119, 80, 78, 71, 13, 10, 26, 10};
        private final ChunkBuffer buffer;
        private ByteArray curLineBytes;
        private final Deflater deflater;
        private boolean flipY;
        private int lastLineLen;
        private ByteArray lineOutBytes;
        private ByteArray prevLineBytes;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public static class ChunkBuffer extends DataOutputStream {
            final ByteArrayOutputStream buffer;
            final CRC32 crc;

            ChunkBuffer(int i4) {
                this(new ByteArrayOutputStream(i4), new CRC32());
            }

            private ChunkBuffer(ByteArrayOutputStream byteArrayOutputStream, CRC32 crc32) {
                super(new CheckedOutputStream(byteArrayOutputStream, crc32));
                this.buffer = byteArrayOutputStream;
                this.crc = crc32;
            }

            public void endChunk(DataOutputStream dataOutputStream) {
                flush();
                dataOutputStream.writeInt(this.buffer.size() - 4);
                this.buffer.writeTo(dataOutputStream);
                dataOutputStream.writeInt((int) this.crc.getValue());
                this.buffer.reset();
                this.crc.reset();
            }
        }

        public PNG() {
            this(GL20.GL_COLOR_BUFFER_BIT);
        }

        public PNG(int i4) {
            this.flipY = true;
            this.buffer = new ChunkBuffer(i4);
            this.deflater = new Deflater();
        }

        @Override // com.badlogic.gdx.utils.Disposable
        public void dispose() {
            this.deflater.end();
        }

        public void setCompression(int i4) {
            this.deflater.setLevel(i4);
        }

        public void setFlipY(boolean z4) {
            this.flipY = z4;
        }

        public void write(FileHandle fileHandle, Pixmap pixmap) {
            OutputStream write = fileHandle.write(false);
            try {
                write(write, pixmap);
            } finally {
                StreamUtils.closeQuietly(write);
            }
        }

        public void write(OutputStream outputStream, Pixmap pixmap) {
            byte[] ensureCapacity;
            byte[] ensureCapacity2;
            byte[] ensureCapacity3;
            boolean z4;
            int i4;
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(this.buffer, this.deflater);
            DataOutputStream dataOutputStream = new DataOutputStream(outputStream);
            dataOutputStream.write(SIGNATURE);
            this.buffer.writeInt(IHDR);
            this.buffer.writeInt(pixmap.getWidth());
            this.buffer.writeInt(pixmap.getHeight());
            this.buffer.writeByte(8);
            this.buffer.writeByte(6);
            int i5 = 0;
            this.buffer.writeByte(0);
            this.buffer.writeByte(0);
            this.buffer.writeByte(0);
            this.buffer.endChunk(dataOutputStream);
            this.buffer.writeInt(IDAT);
            this.deflater.reset();
            int width = pixmap.getWidth() * 4;
            ByteArray byteArray = this.lineOutBytes;
            if (byteArray == null) {
                ByteArray byteArray2 = new ByteArray(width);
                this.lineOutBytes = byteArray2;
                ensureCapacity = byteArray2.items;
                ByteArray byteArray3 = new ByteArray(width);
                this.curLineBytes = byteArray3;
                ensureCapacity2 = byteArray3.items;
                ByteArray byteArray4 = new ByteArray(width);
                this.prevLineBytes = byteArray4;
                ensureCapacity3 = byteArray4.items;
            } else {
                ensureCapacity = byteArray.ensureCapacity(width);
                ensureCapacity2 = this.curLineBytes.ensureCapacity(width);
                ensureCapacity3 = this.prevLineBytes.ensureCapacity(width);
                int i6 = this.lastLineLen;
                for (int i7 = 0; i7 < i6; i7++) {
                    ensureCapacity3[i7] = 0;
                }
            }
            this.lastLineLen = width;
            ByteBuffer pixels = pixmap.getPixels();
            int position = pixels.position();
            int i8 = 1;
            boolean z5 = pixmap.getFormat() == Pixmap.Format.RGBA8888;
            int height = pixmap.getHeight();
            int i9 = 0;
            boolean z6 = z5;
            while (i9 < height) {
                int i10 = this.flipY ? (height - i9) - i8 : i9;
                if (z6) {
                    pixels.position(i10 * width);
                    pixels.get(ensureCapacity2, i5, width);
                    i4 = i5;
                    z4 = z6;
                } else {
                    int i11 = i5;
                    int i12 = i11;
                    boolean z7 = z6;
                    while (i11 < pixmap.getWidth()) {
                        int pixel = pixmap.getPixel(i11, i10);
                        ensureCapacity2[i12] = (byte) ((pixel >> 24) & 255);
                        int i13 = i10;
                        ensureCapacity2[i12 + 1] = (byte) ((pixel >> 16) & 255);
                        int i14 = i12 + 3;
                        ensureCapacity2[i12 + 2] = (byte) ((pixel >> 8) & 255);
                        i12 += 4;
                        ensureCapacity2[i14] = (byte) (pixel & 255);
                        i11++;
                        z7 = z7;
                        i10 = i13;
                    }
                    z4 = z7;
                    i4 = 0;
                }
                ensureCapacity[i4] = (byte) (ensureCapacity2[i4] - ensureCapacity3[i4]);
                ensureCapacity[1] = (byte) (ensureCapacity2[1] - ensureCapacity3[1]);
                ensureCapacity[2] = (byte) (ensureCapacity2[2] - ensureCapacity3[2]);
                ensureCapacity[3] = (byte) (ensureCapacity2[3] - ensureCapacity3[3]);
                int i15 = 4;
                while (i15 < width) {
                    int i16 = i15 - 4;
                    int i17 = ensureCapacity2[i16] & 255;
                    int i18 = ensureCapacity3[i15] & 255;
                    int i19 = ensureCapacity3[i16] & 255;
                    int i20 = ((i17 == true ? 1 : 0) + (i18 == true ? 1 : 0)) - (i19 == true ? 1 : 0);
                    int i21 = i20 - (i17 == true ? 1 : 0);
                    if (i21 < 0) {
                        i21 = -i21;
                    }
                    byte[] bArr = ensureCapacity3;
                    int i22 = i20 - (i18 == true ? 1 : 0);
                    if (i22 < 0) {
                        i22 = -i22;
                    }
                    int i23 = i20 - (i19 == true ? 1 : 0);
                    if (i23 < 0) {
                        i23 = -i23;
                    }
                    ensureCapacity[i15] = (byte) (ensureCapacity2[i15] - ((i21 > i22 || i21 > i23) ? i22 <= i23 ? i18 == true ? 1 : 0 : i19 == true ? 1 : 0 : i17 == true ? 1 : 0));
                    i15++;
                    ensureCapacity3 = bArr;
                }
                byte[] bArr2 = ensureCapacity3;
                deflaterOutputStream.write(4);
                i5 = 0;
                deflaterOutputStream.write(ensureCapacity, 0, width);
                i9++;
                ensureCapacity3 = ensureCapacity2;
                z6 = z4;
                ensureCapacity2 = bArr2;
                i8 = 1;
            }
            pixels.position(position);
            deflaterOutputStream.finish();
            this.buffer.endChunk(dataOutputStream);
            this.buffer.writeInt(IEND);
            this.buffer.endChunk(dataOutputStream);
            outputStream.flush();
        }
    }

    public static Pixmap readCIM(FileHandle fileHandle) {
        return CIM.read(fileHandle);
    }

    public static void writeCIM(FileHandle fileHandle, Pixmap pixmap) {
        CIM.write(fileHandle, pixmap);
    }

    public static void writePNG(FileHandle fileHandle, Pixmap pixmap) {
        writePNG(fileHandle, pixmap, -1, false);
    }

    public static void writePNG(FileHandle fileHandle, Pixmap pixmap, int i4, boolean z4) {
        try {
            PNG png = new PNG((int) (pixmap.getWidth() * pixmap.getHeight() * 1.5f));
            try {
                png.setFlipY(z4);
                png.setCompression(i4);
                png.write(fileHandle, pixmap);
            } finally {
                png.dispose();
            }
        } catch (IOException e4) {
            throw new GdxRuntimeException(Application.s("\u05ec") + fileHandle, e4);
        }
    }
}
