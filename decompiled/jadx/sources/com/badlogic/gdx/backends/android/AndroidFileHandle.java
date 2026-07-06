package com.badlogic.gdx.backends.android;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.StreamUtils;
import com.google.android.play.core.common.Application;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;

/* loaded from: classes.dex */
public class AndroidFileHandle extends FileHandle {
    private final AssetManager assets;

    /* JADX INFO: Access modifiers changed from: package-private */
    public AndroidFileHandle(AssetManager assetManager, File file, Files.FileType fileType) {
        super(file, fileType);
        this.assets = assetManager;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AndroidFileHandle(AssetManager assetManager, String str, Files.FileType fileType) {
        super(str.replace('\\', '/'), fileType);
        this.assets = assetManager;
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public FileHandle child(String str) {
        String replace = str.replace('\\', '/');
        return this.file.getPath().length() == 0 ? new AndroidFileHandle(this.assets, new File(replace), this.type) : new AndroidFileHandle(this.assets, new File(this.file, replace), this.type);
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public boolean exists() {
        if (this.type != Files.FileType.Internal) {
            return super.exists();
        }
        String path = this.file.getPath();
        try {
            this.assets.open(path).close();
            return true;
        } catch (Exception unused) {
            try {
                return this.assets.list(path).length > 0;
            } catch (Exception unused2) {
                return false;
            }
        }
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public File file() {
        return this.type == Files.FileType.Local ? new File(Gdx.files.getLocalStoragePath(), this.file.getPath()) : super.file();
    }

    public AssetFileDescriptor getAssetFileDescriptor() {
        AssetManager assetManager = this.assets;
        if (assetManager != null) {
            return assetManager.openFd(path());
        }
        return null;
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public boolean isDirectory() {
        if (this.type != Files.FileType.Internal) {
            return super.isDirectory();
        }
        try {
            return this.assets.list(this.file.getPath()).length > 0;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public long lastModified() {
        return super.lastModified();
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public long length() {
        if (this.type == Files.FileType.Internal) {
            AssetFileDescriptor assetFileDescriptor = null;
            try {
                assetFileDescriptor = this.assets.openFd(this.file.getPath());
                long length = assetFileDescriptor.getLength();
                try {
                    assetFileDescriptor.close();
                } catch (IOException unused) {
                }
                return length;
            } catch (IOException unused2) {
                if (assetFileDescriptor != null) {
                    try {
                        assetFileDescriptor.close();
                    } catch (IOException unused3) {
                    }
                }
            } catch (Throwable th) {
                if (assetFileDescriptor != null) {
                    try {
                        assetFileDescriptor.close();
                    } catch (IOException unused4) {
                    }
                }
                throw th;
            }
        }
        return super.length();
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public FileHandle[] list() {
        if (this.type != Files.FileType.Internal) {
            return super.list();
        }
        try {
            String[] list = this.assets.list(this.file.getPath());
            int length = list.length;
            FileHandle[] fileHandleArr = new FileHandle[length];
            for (int i4 = 0; i4 < length; i4++) {
                fileHandleArr[i4] = new AndroidFileHandle(this.assets, new File(this.file, list[i4]), this.type);
            }
            return fileHandleArr;
        } catch (Exception e4) {
            throw new GdxRuntimeException(Application.s("ѷ") + this.file + Application.s("Ѹ") + this.type + Application.s("ѹ"), e4);
        }
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public FileHandle[] list(FileFilter fileFilter) {
        if (this.type != Files.FileType.Internal) {
            return super.list(fileFilter);
        }
        try {
            String[] list = this.assets.list(this.file.getPath());
            FileHandle[] fileHandleArr = new FileHandle[list.length];
            int i4 = 0;
            for (String str : list) {
                AndroidFileHandle androidFileHandle = new AndroidFileHandle(this.assets, new File(this.file, str), this.type);
                if (fileFilter.accept(androidFileHandle.file())) {
                    fileHandleArr[i4] = androidFileHandle;
                    i4++;
                }
            }
            if (i4 >= list.length) {
                return fileHandleArr;
            }
            FileHandle[] fileHandleArr2 = new FileHandle[i4];
            System.arraycopy(fileHandleArr, 0, fileHandleArr2, 0, i4);
            return fileHandleArr2;
        } catch (Exception e4) {
            throw new GdxRuntimeException(Application.s("ѷ") + this.file + Application.s("Ѹ") + this.type + Application.s("ѹ"), e4);
        }
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public FileHandle[] list(FilenameFilter filenameFilter) {
        if (this.type != Files.FileType.Internal) {
            return super.list(filenameFilter);
        }
        try {
            String[] list = this.assets.list(this.file.getPath());
            FileHandle[] fileHandleArr = new FileHandle[list.length];
            int i4 = 0;
            for (String str : list) {
                if (filenameFilter.accept(this.file, str)) {
                    fileHandleArr[i4] = new AndroidFileHandle(this.assets, new File(this.file, str), this.type);
                    i4++;
                }
            }
            if (i4 >= list.length) {
                return fileHandleArr;
            }
            FileHandle[] fileHandleArr2 = new FileHandle[i4];
            System.arraycopy(fileHandleArr, 0, fileHandleArr2, 0, i4);
            return fileHandleArr2;
        } catch (Exception e4) {
            throw new GdxRuntimeException(Application.s("ѷ") + this.file + Application.s("Ѹ") + this.type + Application.s("ѹ"), e4);
        }
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public FileHandle[] list(String str) {
        if (this.type != Files.FileType.Internal) {
            return super.list(str);
        }
        try {
            String[] list = this.assets.list(this.file.getPath());
            FileHandle[] fileHandleArr = new FileHandle[list.length];
            int i4 = 0;
            for (String str2 : list) {
                if (str2.endsWith(str)) {
                    fileHandleArr[i4] = new AndroidFileHandle(this.assets, new File(this.file, str2), this.type);
                    i4++;
                }
            }
            if (i4 >= list.length) {
                return fileHandleArr;
            }
            FileHandle[] fileHandleArr2 = new FileHandle[i4];
            System.arraycopy(fileHandleArr, 0, fileHandleArr2, 0, i4);
            return fileHandleArr2;
        } catch (Exception e4) {
            throw new GdxRuntimeException(Application.s("ѷ") + this.file + Application.s("Ѹ") + this.type + Application.s("ѹ"), e4);
        }
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public ByteBuffer map(FileChannel.MapMode mapMode) {
        long startOffset;
        long declaredLength;
        FileInputStream fileInputStream;
        if (this.type != Files.FileType.Internal) {
            return super.map(mapMode);
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                AssetFileDescriptor assetFileDescriptor = getAssetFileDescriptor();
                startOffset = assetFileDescriptor.getStartOffset();
                declaredLength = assetFileDescriptor.getDeclaredLength();
                fileInputStream = new FileInputStream(assetFileDescriptor.getFileDescriptor());
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e4) {
            e = e4;
        }
        try {
            MappedByteBuffer map = fileInputStream.getChannel().map(mapMode, startOffset, declaredLength);
            map.order(ByteOrder.nativeOrder());
            StreamUtils.closeQuietly(fileInputStream);
            return map;
        } catch (Exception e5) {
            e = e5;
            throw new GdxRuntimeException(Application.s("Ѻ") + this + Application.s("Ѹ") + this.type + Application.s("ѹ"), e);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            StreamUtils.closeQuietly(fileInputStream2);
            throw th;
        }
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public FileHandle parent() {
        File parentFile = this.file.getParentFile();
        if (parentFile == null) {
            parentFile = this.type == Files.FileType.Absolute ? new File(Application.s("ѻ")) : new File("");
        }
        return new AndroidFileHandle(this.assets, parentFile, this.type);
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public InputStream read() {
        if (this.type != Files.FileType.Internal) {
            return super.read();
        }
        try {
            return this.assets.open(this.file.getPath());
        } catch (IOException e4) {
            throw new GdxRuntimeException(Application.s("Ѽ") + this.file + Application.s("Ѹ") + this.type + Application.s("ѹ"), e4);
        }
    }

    @Override // com.badlogic.gdx.files.FileHandle
    public FileHandle sibling(String str) {
        String replace = str.replace('\\', '/');
        if (this.file.getPath().length() != 0) {
            return Gdx.files.getFileHandle(new File(this.file.getParent(), replace).getPath(), this.type);
        }
        throw new GdxRuntimeException(Application.s("ѽ"));
    }
}
