package com.badlogic.gdx.backends.android;

import android.content.res.AssetFileDescriptor;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.google.android.play.core.common.Application;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Collection;
import java.util.HashMap;
import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes.dex */
public class ZipResourceFile {
    static final boolean LOGV = false;
    static final String LOG_TAG = Application.s("Ԛ");
    static final int kCDECRC = 16;
    static final int kCDECommentLen = 32;
    static final int kCDECompLen = 20;
    static final int kCDEExtraLen = 30;
    static final int kCDELen = 46;
    static final int kCDELocalOffset = 42;
    static final int kCDEMethod = 10;
    static final int kCDEModWhen = 12;
    static final int kCDENameLen = 28;
    static final int kCDESignature = 33639248;
    static final int kCDEUncompLen = 24;
    static final int kCompressDeflated = 8;
    static final int kCompressStored = 0;
    static final int kEOCDFileOffset = 16;
    static final int kEOCDLen = 22;
    static final int kEOCDNumEntries = 8;
    static final int kEOCDSignature = 101010256;
    static final int kEOCDSize = 12;
    static final int kLFHExtraLen = 28;
    static final int kLFHLen = 30;
    static final int kLFHNameLen = 26;
    static final int kLFHSignature = 67324752;
    static final int kMaxCommentLen = 65535;
    static final int kMaxEOCDSearch = 65557;
    static final int kZipEntryAdj = 10000;
    private HashMap<String, ZipEntryRO> mHashMap = new HashMap<>();
    public HashMap<File, ZipFile> mZipFiles = new HashMap<>();
    ByteBuffer mLEByteBuffer = ByteBuffer.allocate(4);

    /* loaded from: classes.dex */
    public static final class ZipEntryRO {
        public long mCRC32;
        public long mCompressedLength;
        public final File mFile;
        public final String mFileName;
        public long mLocalHdrOffset;
        public int mMethod;
        public long mOffset = -1;
        public long mUncompressedLength;
        public long mWhenModified;
        public final String mZipFileName;

        public ZipEntryRO(String str, File file, String str2) {
            this.mFileName = str2;
            this.mZipFileName = str;
            this.mFile = file;
        }

        public AssetFileDescriptor getAssetFileDescriptor() {
            if (this.mMethod != 0) {
                return null;
            }
            try {
                return new AssetFileDescriptor(ParcelFileDescriptor.open(this.mFile, 268435456), getOffset(), this.mUncompressedLength);
            } catch (FileNotFoundException e4) {
                e4.printStackTrace();
                return null;
            }
        }

        public long getOffset() {
            return this.mOffset;
        }

        public File getZipFile() {
            return this.mFile;
        }

        public String getZipFileName() {
            return this.mZipFileName;
        }

        public boolean isUncompressed() {
            return this.mMethod == 0;
        }

        public void setOffsetFromFile(RandomAccessFile randomAccessFile, ByteBuffer byteBuffer) {
            long j2 = this.mLocalHdrOffset;
            try {
                randomAccessFile.seek(j2);
                randomAccessFile.readFully(byteBuffer.array());
                if (byteBuffer.getInt(0) != ZipResourceFile.kLFHSignature) {
                    Log.w(Application.s("ԗ"), Application.s("Ԙ"));
                    throw new IOException();
                }
                this.mOffset = j2 + 30 + (byteBuffer.getShort(26) & 65535) + (byteBuffer.getShort(28) & 65535);
            } catch (FileNotFoundException e4) {
                e4.printStackTrace();
            } catch (IOException e5) {
                e5.printStackTrace();
            }
        }
    }

    public ZipResourceFile(String str) {
        addPatchFile(str);
    }

    private static int read4LE(RandomAccessFile randomAccessFile) {
        return swapEndian(randomAccessFile.readInt());
    }

    private static int swapEndian(int i4) {
        return ((i4 & 255) << 24) + ((65280 & i4) << 8) + ((16711680 & i4) >>> 8) + ((i4 >>> 24) & 255);
    }

    private static int swapEndian(short s4) {
        return ((s4 & 65280) >>> 8) | ((s4 & 255) << 8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addPatchFile(String str) {
        String str2 = str;
        File file = new File(str2);
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, Application.s("ԙ"));
        long length = randomAccessFile.length();
        if (length < 22) {
            randomAccessFile.close();
            throw new IOException();
        }
        long j2 = 65557 > length ? length : 65557L;
        randomAccessFile.seek(0L);
        int read4LE = read4LE(randomAccessFile);
        String s4 = Application.s("Ԛ");
        if (read4LE == kEOCDSignature) {
            Log.i(s4, Application.s("Ԥ"));
            throw new IOException();
        }
        if (read4LE != kLFHSignature) {
            Log.v(s4, Application.s("ԣ"));
            throw new IOException();
        }
        randomAccessFile.seek(length - j2);
        ByteBuffer allocate = ByteBuffer.allocate((int) j2);
        byte[] array = allocate.array();
        randomAccessFile.readFully(array);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        int length2 = array.length - 22;
        while (length2 >= 0 && (array[length2] != 80 || allocate.getInt(length2) != kEOCDSignature)) {
            length2--;
        }
        if (length2 < 0) {
            Log.d(s4, Application.s("ԛ") + str2 + Application.s("Ԝ"));
        }
        short s5 = allocate.getShort(length2 + 8);
        long j4 = allocate.getInt(length2 + 12) & 4294967295L;
        long j5 = allocate.getInt(length2 + 16) & 4294967295L;
        long j6 = j5 + j4;
        String s6 = Application.s("ԝ");
        if (j6 > length) {
            Log.w(s4, Application.s("Ԡ") + j5 + Application.s("ԡ") + j4 + Application.s("Ԣ") + length2 + s6);
            throw new IOException();
        }
        if (s5 == 0) {
            Log.w(s4, Application.s("ԟ"));
            throw new IOException();
        }
        MappedByteBuffer map = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, j5, j4);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        map.order(byteOrder);
        short s7 = 65535;
        byte[] bArr = new byte[65535];
        ByteBuffer allocate2 = ByteBuffer.allocate(30);
        allocate2.order(byteOrder);
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i5 < s5) {
            if (map.getInt(i6) != kCDESignature) {
                Log.w(s4, Application.s("Ԟ") + i6 + s6);
                throw new IOException();
            }
            int i7 = map.getShort(i6 + 28) & s7;
            int i8 = map.getShort(i6 + 30) & s7;
            int i9 = map.getShort(i6 + 32) & s7;
            map.position(i6 + 46);
            map.get(bArr, i4, i7);
            map.position(i4);
            String str3 = new String(bArr, i4, i7);
            ZipEntryRO zipEntryRO = new ZipEntryRO(str2, file, str3);
            zipEntryRO.mMethod = map.getShort(i6 + 10) & 65535;
            zipEntryRO.mWhenModified = map.getInt(i6 + 12) & 4294967295L;
            zipEntryRO.mCRC32 = map.getLong(i6 + 16) & 4294967295L;
            zipEntryRO.mCompressedLength = map.getLong(i6 + 20) & 4294967295L;
            zipEntryRO.mUncompressedLength = map.getLong(i6 + 24) & 4294967295L;
            zipEntryRO.mLocalHdrOffset = map.getInt(i6 + 42) & 4294967295L;
            allocate2.clear();
            zipEntryRO.setOffsetFromFile(randomAccessFile, allocate2);
            this.mHashMap.put(str3, zipEntryRO);
            i6 += i7 + 46 + i8 + i9;
            i5++;
            str2 = str;
            s7 = 65535;
            file = file;
            i4 = 0;
        }
    }

    public ZipEntryRO[] getAllEntries() {
        Collection<ZipEntryRO> values = this.mHashMap.values();
        return (ZipEntryRO[]) values.toArray(new ZipEntryRO[values.size()]);
    }

    public AssetFileDescriptor getAssetFileDescriptor(String str) {
        ZipEntryRO zipEntryRO = this.mHashMap.get(str);
        if (zipEntryRO != null) {
            return zipEntryRO.getAssetFileDescriptor();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ZipEntryRO[] getEntriesAt(String str) {
        Vector vector = new Vector();
        Collection<ZipEntryRO> values = this.mHashMap.values();
        if (str == null) {
            str = "";
        }
        int length = str.length();
        for (ZipEntryRO zipEntryRO : values) {
            if (zipEntryRO.mFileName.startsWith(str) && -1 == zipEntryRO.mFileName.indexOf(47, length)) {
                vector.add(zipEntryRO);
            }
        }
        return (ZipEntryRO[]) vector.toArray(new ZipEntryRO[vector.size()]);
    }

    public InputStream getInputStream(String str) {
        ZipEntryRO zipEntryRO = this.mHashMap.get(str);
        if (zipEntryRO == null) {
            return null;
        }
        if (zipEntryRO.isUncompressed()) {
            return zipEntryRO.getAssetFileDescriptor().createInputStream();
        }
        ZipFile zipFile = this.mZipFiles.get(zipEntryRO.getZipFile());
        if (zipFile == null) {
            zipFile = new ZipFile(zipEntryRO.getZipFile(), 1);
            this.mZipFiles.put(zipEntryRO.getZipFile(), zipFile);
        }
        ZipEntry entry = zipFile.getEntry(str);
        if (entry != null) {
            return zipFile.getInputStream(entry);
        }
        return null;
    }
}
