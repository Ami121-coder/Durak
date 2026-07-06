package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.google.android.play.core.common.Application;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class GLVersion {
    private final String TAG = Application.s("ॆ");
    private int majorVersion;
    private int minorVersion;
    private int releaseVersion;
    private final String rendererString;
    private final Type type;
    private final String vendorString;
    private final String versionString;

    /* loaded from: classes.dex */
    public enum Type {
        OpenGL,
        GLES,
        WebGL,
        NONE
    }

    public GLVersion(Application.ApplicationType applicationType, String str, String str2, String str3) {
        if (applicationType == Application.ApplicationType.Android) {
            this.type = Type.GLES;
        } else if (applicationType == Application.ApplicationType.iOS) {
            this.type = Type.GLES;
        } else if (applicationType == Application.ApplicationType.Desktop) {
            this.type = Type.OpenGL;
        } else if (applicationType == Application.ApplicationType.Applet) {
            this.type = Type.OpenGL;
        } else if (applicationType == Application.ApplicationType.WebGL) {
            this.type = Type.WebGL;
        } else {
            this.type = Type.NONE;
        }
        Type type = this.type;
        if (type == Type.GLES) {
            extractVersion(com.google.android.play.core.common.Application.s("े"), str);
        } else if (type == Type.WebGL) {
            extractVersion(com.google.android.play.core.common.Application.s("ै"), str);
        } else if (type == Type.OpenGL) {
            extractVersion(com.google.android.play.core.common.Application.s("ॉ"), str);
        } else {
            this.majorVersion = -1;
            this.minorVersion = -1;
            this.releaseVersion = -1;
            str2 = "";
            str3 = "";
        }
        this.versionString = str;
        this.vendorString = str2;
        this.rendererString = str3;
    }

    private void extractVersion(String str, String str2) {
        Matcher matcher = Pattern.compile(str).matcher(str2);
        if (matcher.find()) {
            String[] split = matcher.group(1).split(com.google.android.play.core.common.Application.s("ॊ"));
            this.majorVersion = parseInt(split[0], 2);
            this.minorVersion = split.length < 2 ? 0 : parseInt(split[1], 0);
            this.releaseVersion = split.length >= 3 ? parseInt(split[2], 0) : 0;
            return;
        }
        Gdx.app.log(com.google.android.play.core.common.Application.s("ॆ"), com.google.android.play.core.common.Application.s("ो") + str2);
        this.majorVersion = 2;
        this.minorVersion = 0;
        this.releaseVersion = 0;
    }

    private int parseInt(String str, int i4) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            Gdx.app.error(com.google.android.play.core.common.Application.s("ॎ"), com.google.android.play.core.common.Application.s("ौ") + str + com.google.android.play.core.common.Application.s("्") + i4);
            return i4;
        }
    }

    public String getDebugVersionString() {
        StringBuilder sb = new StringBuilder();
        sb.append(com.google.android.play.core.common.Application.s("ॏ"));
        sb.append(this.type);
        sb.append(com.google.android.play.core.common.Application.s("ॐ"));
        sb.append(this.majorVersion);
        String s4 = com.google.android.play.core.common.Application.s("॑");
        sb.append(s4);
        sb.append(this.minorVersion);
        sb.append(s4);
        sb.append(this.releaseVersion);
        sb.append(com.google.android.play.core.common.Application.s("॒"));
        sb.append(this.vendorString);
        sb.append(com.google.android.play.core.common.Application.s("॓"));
        sb.append(this.rendererString);
        return sb.toString();
    }

    public int getMajorVersion() {
        return this.majorVersion;
    }

    public int getMinorVersion() {
        return this.minorVersion;
    }

    public int getReleaseVersion() {
        return this.releaseVersion;
    }

    public String getRendererString() {
        return this.rendererString;
    }

    public Type getType() {
        return this.type;
    }

    public String getVendorString() {
        return this.vendorString;
    }

    public String getVersionString() {
        return this.versionString;
    }

    public boolean isVersionEqualToOrHigher(int i4, int i5) {
        int i6 = this.majorVersion;
        return i6 > i4 || (i6 == i4 && this.minorVersion >= i5);
    }
}
