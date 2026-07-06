package com.badlogic.gdx.assets.loaders.resolvers;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.loaders.FileHandleResolver;
import com.badlogic.gdx.files.FileHandle;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ResolutionFileResolver implements FileHandleResolver {
    protected final FileHandleResolver baseResolver;
    protected final Resolution[] descriptors;

    /* loaded from: classes.dex */
    public static class Resolution {
        public final String folder;
        public final int portraitHeight;
        public final int portraitWidth;

        public Resolution(int i4, int i5, String str) {
            this.portraitWidth = i4;
            this.portraitHeight = i5;
            this.folder = str;
        }
    }

    public ResolutionFileResolver(FileHandleResolver fileHandleResolver, Resolution... resolutionArr) {
        if (resolutionArr.length == 0) {
            throw new IllegalArgumentException(Application.s("ы"));
        }
        this.baseResolver = fileHandleResolver;
        this.descriptors = resolutionArr;
    }

    public static Resolution choose(Resolution... resolutionArr) {
        int i4;
        int i5;
        int backBufferWidth = Gdx.graphics.getBackBufferWidth();
        int backBufferHeight = Gdx.graphics.getBackBufferHeight();
        int i6 = 0;
        Resolution resolution = resolutionArr[0];
        if (backBufferWidth < backBufferHeight) {
            int length = resolutionArr.length;
            while (i6 < length) {
                Resolution resolution2 = resolutionArr[i6];
                int i7 = resolution2.portraitWidth;
                if (backBufferWidth >= i7 && i7 >= resolution.portraitWidth && backBufferHeight >= (i5 = resolution2.portraitHeight) && i5 >= resolution.portraitHeight) {
                    resolution = resolution2;
                }
                i6++;
            }
        } else {
            int length2 = resolutionArr.length;
            while (i6 < length2) {
                Resolution resolution3 = resolutionArr[i6];
                int i8 = resolution3.portraitHeight;
                if (backBufferWidth >= i8 && i8 >= resolution.portraitHeight && backBufferHeight >= (i4 = resolution3.portraitWidth) && i4 >= resolution.portraitWidth) {
                    resolution = resolution3;
                }
                i6++;
            }
        }
        return resolution;
    }

    @Override // com.badlogic.gdx.assets.loaders.FileHandleResolver
    public FileHandle resolve(String str) {
        FileHandle resolve = this.baseResolver.resolve(resolve(new FileHandle(str), choose(this.descriptors).folder));
        return !resolve.exists() ? this.baseResolver.resolve(str) : resolve;
    }

    protected String resolve(FileHandle fileHandle, String str) {
        FileHandle parent = fileHandle.parent();
        String s4 = Application.s("ь");
        String str2 = "";
        if (parent != null && !parent.name().equals("")) {
            str2 = parent + s4;
        }
        return str2 + str + s4 + fileHandle.name();
    }
}
