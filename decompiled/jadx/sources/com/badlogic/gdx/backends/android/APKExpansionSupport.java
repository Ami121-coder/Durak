package com.badlogic.gdx.backends.android;

import android.content.Context;
import android.os.Environment;
import com.google.android.play.core.common.Application;
import java.io.File;
import java.util.Vector;

/* loaded from: classes.dex */
public class APKExpansionSupport {
    private static final String EXP_PATH = Application.s("ю");

    static String[] getAPKExpansionFiles(Context context, int i4, int i5) {
        String packageName = context.getPackageName();
        Vector vector = new Vector();
        if (Environment.getExternalStorageState().equals(Application.s("э"))) {
            File file = new File(Environment.getExternalStorageDirectory().toString() + Application.s("ю") + packageName);
            if (file.exists()) {
                String s4 = Application.s("я");
                String s5 = Application.s("ѐ");
                if (i4 > 0) {
                    String str = file + File.separator + Application.s("ё") + i4 + s5 + packageName + s4;
                    if (new File(str).isFile()) {
                        vector.add(str);
                    }
                }
                if (i5 > 0) {
                    String str2 = file + File.separator + Application.s("ђ") + i5 + s5 + packageName + s4;
                    if (new File(str2).isFile()) {
                        vector.add(str2);
                    }
                }
            }
        }
        String[] strArr = new String[vector.size()];
        vector.toArray(strArr);
        return strArr;
    }

    public static ZipResourceFile getAPKExpansionZipFile(Context context, int i4, int i5) {
        return getResourceZipFile(getAPKExpansionFiles(context, i4, i5));
    }

    public static ZipResourceFile getResourceZipFile(String[] strArr) {
        ZipResourceFile zipResourceFile = null;
        for (String str : strArr) {
            if (zipResourceFile == null) {
                zipResourceFile = new ZipResourceFile(str);
            } else {
                zipResourceFile.addPatchFile(str);
            }
        }
        return zipResourceFile;
    }
}
