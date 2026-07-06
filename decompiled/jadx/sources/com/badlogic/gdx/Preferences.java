package com.badlogic.gdx;

import java.util.Map;

/* loaded from: classes.dex */
public interface Preferences {
    void clear();

    boolean contains(String str);

    void flush();

    Map<String, ?> get();

    boolean getBoolean(String str);

    boolean getBoolean(String str, boolean z4);

    float getFloat(String str);

    float getFloat(String str, float f4);

    int getInteger(String str);

    int getInteger(String str, int i4);

    long getLong(String str);

    long getLong(String str, long j2);

    String getString(String str);

    String getString(String str, String str2);

    Preferences put(Map<String, ?> map);

    Preferences putBoolean(String str, boolean z4);

    Preferences putFloat(String str, float f4);

    Preferences putInteger(String str, int i4);

    Preferences putLong(String str, long j2);

    Preferences putString(String str, String str2);

    void remove(String str);
}
