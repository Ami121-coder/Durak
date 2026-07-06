package com.badlogic.gdx.utils;

import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public enum Os {
    Windows,
    Linux,
    MacOsX,
    Android,
    IOS;

    public String getJniPlatform() {
        return this == Windows ? Application.s("ด") : this == Linux ? Application.s("ต") : this == MacOsX ? Application.s("ถ") : "";
    }

    public String getLibExtension() {
        if (this == Windows) {
            return Application.s("ท");
        }
        Os os = Linux;
        String s4 = Application.s("ธ");
        return this == os ? s4 : this == MacOsX ? Application.s("น") : this == Android ? s4 : "";
    }

    public String getLibPrefix() {
        return (this == Linux || this == Android || this == MacOsX) ? Application.s("บ") : "";
    }
}
