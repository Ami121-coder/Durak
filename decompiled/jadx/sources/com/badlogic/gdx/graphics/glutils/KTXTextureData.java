package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.CubemapData;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.TextureData;
import com.badlogic.gdx.graphics.glutils.ETC1;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.StreamUtils;
import com.google.android.play.core.common.Application;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.zip.GZIPInputStream;

/* loaded from: classes.dex */
public class KTXTextureData implements TextureData, CubemapData {
    private static final int GL_TEXTURE_1D = 4660;
    private static final int GL_TEXTURE_1D_ARRAY_EXT = 4660;
    private static final int GL_TEXTURE_2D_ARRAY_EXT = 4660;
    private static final int GL_TEXTURE_3D = 4660;
    private ByteBuffer compressedData;
    private FileHandle file;
    private int glBaseInternalFormat;
    private int glFormat;
    private int glInternalFormat;
    private int glType;
    private int glTypeSize;
    private int imagePos;
    private int numberOfArrayElements;
    private int numberOfFaces;
    private int numberOfMipmapLevels;
    private boolean useMipMaps;
    private int pixelWidth = -1;
    private int pixelHeight = -1;
    private int pixelDepth = -1;

    public KTXTextureData(FileHandle fileHandle, boolean z4) {
        this.file = fileHandle;
        this.useMipMaps = z4;
    }

    @Override // com.badlogic.gdx.graphics.CubemapData
    public void consumeCubemapData() {
        consumeCustomData(GL20.GL_TEXTURE_CUBE_MAP);
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void consumeCustomData(int i4) {
        boolean z4;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z5;
        if (this.compressedData == null) {
            throw new GdxRuntimeException(Application.s("অ"));
        }
        IntBuffer newIntBuffer = BufferUtils.newIntBuffer(16);
        int i9 = this.glType;
        int i10 = 1;
        if (i9 != 0 && this.glFormat != 0) {
            z4 = false;
        } else {
            if (i9 + this.glFormat != 0) {
                throw new GdxRuntimeException(Application.s("\u0984"));
            }
            z4 = true;
        }
        if (this.pixelHeight > 0) {
            i6 = 3553;
            i5 = 2;
        } else {
            i5 = 1;
            i6 = 4660;
        }
        if (this.pixelDepth > 0) {
            i5 = 3;
            i6 = 4660;
        }
        int i11 = this.numberOfFaces;
        if (i11 == 6) {
            if (i5 != 2) {
                throw new GdxRuntimeException(Application.s("ॼ"));
            }
            i6 = 34067;
        } else if (i11 != 1) {
            throw new GdxRuntimeException(Application.s("ঃ"));
        }
        if (this.numberOfArrayElements > 0) {
            if (i6 != 4660 && i6 != 3553) {
                throw new GdxRuntimeException(Application.s("ॽ"));
            }
            i5++;
            i6 = 4660;
        }
        if (i6 == 4660) {
            throw new GdxRuntimeException(Application.s("ং"));
        }
        int i12 = GL20.GL_TEXTURE_CUBE_MAP_POSITIVE_X;
        if (i11 != 6 || i4 == 34067) {
            if (i11 != 6 || i4 != 34067) {
                if (i4 != i6 && (34069 > i4 || i4 > 34074 || i4 != 3553)) {
                    throw new GdxRuntimeException(Application.s("ॿ") + Integer.toHexString(i4) + Application.s("ঀ") + Integer.toHexString(i6));
                }
                i12 = i4;
            }
            i7 = -1;
        } else {
            if (34069 > i4 || i4 > 34074) {
                throw new GdxRuntimeException(Application.s("ॾ"));
            }
            i7 = i4 - GL20.GL_TEXTURE_CUBE_MAP_POSITIVE_X;
        }
        Gdx.gl.glGetIntegerv(GL20.GL_UNPACK_ALIGNMENT, newIntBuffer);
        int i13 = newIntBuffer.get(0);
        int i14 = 4;
        if (i13 != 4) {
            Gdx.gl.glPixelStorei(GL20.GL_UNPACK_ALIGNMENT, 4);
        }
        int i15 = this.glInternalFormat;
        int i16 = this.glFormat;
        int i17 = this.imagePos;
        int i18 = 0;
        while (i18 < this.numberOfMipmapLevels) {
            int max = Math.max(i10, this.pixelWidth >> i18);
            int max2 = Math.max(i10, this.pixelHeight >> i18);
            Math.max(i10, this.pixelDepth >> i18);
            this.compressedData.position(i17);
            int i19 = this.compressedData.getInt();
            int i20 = (i19 + 3) & (-4);
            i17 += i14;
            int i21 = 0;
            while (i21 < this.numberOfFaces) {
                this.compressedData.position(i17);
                i17 += i20;
                if (i7 == -1 || i7 == i21) {
                    ByteBuffer slice = this.compressedData.slice();
                    slice.limit(i20);
                    i8 = i7;
                    if (i5 != 1 && i5 == 2) {
                        int i22 = this.numberOfArrayElements;
                        if (i22 > 0) {
                            max2 = i22;
                        }
                        if (!z4) {
                            z5 = z4;
                            Gdx.gl.glTexImage2D(i12 + i21, i18, i15, max, max2, 0, i16, this.glType, slice);
                        } else if (i15 == ETC1.ETC1_RGB8_OES) {
                            z5 = z4;
                            if (Gdx.graphics.supportsExtension(Application.s("ঁ"))) {
                                Gdx.gl.glCompressedTexImage2D(i12 + i21, i18, i15, max, max2, 0, i19, slice);
                            } else {
                                Pixmap decodeImage = ETC1.decodeImage(new ETC1.ETC1Data(max, max2, slice, 0), Pixmap.Format.RGB888);
                                Gdx.gl.glTexImage2D(i12 + i21, i18, decodeImage.getGLInternalFormat(), decodeImage.getWidth(), decodeImage.getHeight(), 0, decodeImage.getGLFormat(), decodeImage.getGLType(), decodeImage.getPixels());
                                decodeImage.dispose();
                            }
                        } else {
                            z5 = z4;
                            Gdx.gl.glCompressedTexImage2D(i12 + i21, i18, i15, max, max2, 0, i19, slice);
                        }
                        i21++;
                        i7 = i8;
                        z4 = z5;
                    }
                } else {
                    i8 = i7;
                }
                z5 = z4;
                i21++;
                i7 = i8;
                z4 = z5;
            }
            i18++;
            z4 = z4;
            i10 = 1;
            i14 = 4;
        }
        if (i13 != i14) {
            Gdx.gl.glPixelStorei(GL20.GL_UNPACK_ALIGNMENT, i13);
        }
        if (useMipMaps()) {
            Gdx.gl.glGenerateMipmap(i12);
        }
        disposePreparedData();
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap consumePixmap() {
        throw new GdxRuntimeException(Application.s("আ"));
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean disposePixmap() {
        throw new GdxRuntimeException(Application.s("আ"));
    }

    public void disposePreparedData() {
        ByteBuffer byteBuffer = this.compressedData;
        if (byteBuffer != null) {
            BufferUtils.disposeUnsafeByteBuffer(byteBuffer);
        }
        this.compressedData = null;
    }

    public ByteBuffer getData(int i4, int i5) {
        int i6 = this.imagePos;
        for (int i7 = 0; i7 < this.numberOfMipmapLevels; i7++) {
            int i8 = (this.compressedData.getInt(i6) + 3) & (-4);
            i6 += 4;
            if (i7 == i4) {
                for (int i9 = 0; i9 < this.numberOfFaces; i9++) {
                    if (i9 == i5) {
                        this.compressedData.position(i6);
                        ByteBuffer slice = this.compressedData.slice();
                        slice.limit(i8);
                        return slice;
                    }
                    i6 += i8;
                }
            } else {
                i6 += i8 * this.numberOfFaces;
            }
        }
        return null;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public Pixmap.Format getFormat() {
        throw new GdxRuntimeException(Application.s("ই"));
    }

    public int getGlInternalFormat() {
        return this.glInternalFormat;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getHeight() {
        return this.pixelHeight;
    }

    public int getNumberOfFaces() {
        return this.numberOfFaces;
    }

    public int getNumberOfMipMapLevels() {
        return this.numberOfMipmapLevels;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public TextureData.TextureDataType getType() {
        return TextureData.TextureDataType.Custom;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public int getWidth() {
        return this.pixelWidth;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean isManaged() {
        return true;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean isPrepared() {
        return this.compressedData != null;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public void prepare() {
        DataInputStream dataInputStream;
        if (this.compressedData != null) {
            throw new GdxRuntimeException(Application.s("\u098d"));
        }
        FileHandle fileHandle = this.file;
        if (fileHandle == null) {
            throw new GdxRuntimeException(Application.s("ঌ"));
        }
        if (fileHandle.name().endsWith(Application.s("ঈ"))) {
            byte[] bArr = new byte[GL20.GL_TEXTURE_MAG_FILTER];
            DataInputStream dataInputStream2 = null;
            try {
                try {
                    dataInputStream = new DataInputStream(new BufferedInputStream(new GZIPInputStream(this.file.read())));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e4) {
                e = e4;
            }
            try {
                this.compressedData = BufferUtils.newUnsafeByteBuffer(dataInputStream.readInt());
                while (true) {
                    int read = dataInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    } else {
                        this.compressedData.put(bArr, 0, read);
                    }
                }
                this.compressedData.position(0);
                ByteBuffer byteBuffer = this.compressedData;
                byteBuffer.limit(byteBuffer.capacity());
                StreamUtils.closeQuietly(dataInputStream);
            } catch (Exception e5) {
                e = e5;
                throw new GdxRuntimeException(Application.s("উ") + this.file + Application.s("ঊ"), e);
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                StreamUtils.closeQuietly(dataInputStream2);
                throw th;
            }
        } else {
            this.compressedData = ByteBuffer.wrap(this.file.readBytes());
        }
        byte b2 = this.compressedData.get();
        String s4 = Application.s("ঋ");
        if (b2 != -85) {
            throw new GdxRuntimeException(s4);
        }
        if (this.compressedData.get() != 75) {
            throw new GdxRuntimeException(s4);
        }
        if (this.compressedData.get() != 84) {
            throw new GdxRuntimeException(s4);
        }
        if (this.compressedData.get() != 88) {
            throw new GdxRuntimeException(s4);
        }
        if (this.compressedData.get() != 32) {
            throw new GdxRuntimeException(s4);
        }
        if (this.compressedData.get() != 49) {
            throw new GdxRuntimeException(s4);
        }
        if (this.compressedData.get() != 49) {
            throw new GdxRuntimeException(s4);
        }
        if (this.compressedData.get() != -69) {
            throw new GdxRuntimeException(s4);
        }
        if (this.compressedData.get() != 13) {
            throw new GdxRuntimeException(s4);
        }
        if (this.compressedData.get() != 10) {
            throw new GdxRuntimeException(s4);
        }
        if (this.compressedData.get() != 26) {
            throw new GdxRuntimeException(s4);
        }
        if (this.compressedData.get() != 10) {
            throw new GdxRuntimeException(s4);
        }
        int i4 = this.compressedData.getInt();
        if (i4 != 67305985 && i4 != 16909060) {
            throw new GdxRuntimeException(s4);
        }
        if (i4 != 67305985) {
            ByteBuffer byteBuffer2 = this.compressedData;
            ByteOrder order = byteBuffer2.order();
            ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
            if (order == byteOrder) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            }
            byteBuffer2.order(byteOrder);
        }
        this.glType = this.compressedData.getInt();
        this.glTypeSize = this.compressedData.getInt();
        this.glFormat = this.compressedData.getInt();
        this.glInternalFormat = this.compressedData.getInt();
        this.glBaseInternalFormat = this.compressedData.getInt();
        this.pixelWidth = this.compressedData.getInt();
        this.pixelHeight = this.compressedData.getInt();
        this.pixelDepth = this.compressedData.getInt();
        this.numberOfArrayElements = this.compressedData.getInt();
        this.numberOfFaces = this.compressedData.getInt();
        int i5 = this.compressedData.getInt();
        this.numberOfMipmapLevels = i5;
        if (i5 == 0) {
            this.numberOfMipmapLevels = 1;
            this.useMipMaps = true;
        }
        this.imagePos = this.compressedData.position() + this.compressedData.getInt();
        if (this.compressedData.isDirect()) {
            return;
        }
        int i6 = this.imagePos;
        for (int i7 = 0; i7 < this.numberOfMipmapLevels; i7++) {
            i6 += (((this.compressedData.getInt(i6) + 3) & (-4)) * this.numberOfFaces) + 4;
        }
        this.compressedData.limit(i6);
        this.compressedData.position(0);
        ByteBuffer newUnsafeByteBuffer = BufferUtils.newUnsafeByteBuffer(i6);
        newUnsafeByteBuffer.order(this.compressedData.order());
        newUnsafeByteBuffer.put(this.compressedData);
        this.compressedData = newUnsafeByteBuffer;
    }

    @Override // com.badlogic.gdx.graphics.TextureData
    public boolean useMipMaps() {
        return this.useMipMaps;
    }
}
