package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class GdxNativesLoader {
    public static boolean disableNativesLoading;
    private static boolean nativesLoaded;

    public static synchronized void load() {
        synchronized (GdxNativesLoader.class) {
            if (nativesLoaded) {
                return;
            }
            if (disableNativesLoading) {
                return;
            }
            new SharedLibraryLoader().load(Application.s("ഔ"));
            nativesLoaded = true;
        }
    }
}
