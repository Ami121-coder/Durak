package io.appmetrica.analytics.coreutils.internal.system;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import java.io.File;

/* loaded from: classes4.dex */
public final class RootChecker {
    private static final String[] a = {Application.s("\uf60d"), Application.s("\uf60e"), Application.s("\uf60f"), Application.s("\uf610"), Application.s("\uf611"), Application.s("\uf612"), Application.s("\uf60b"), Application.s("\uf60c")};

    /* loaded from: classes4.dex */
    public static final class RootStatus {
        public static final int NOT_ROOT = 0;
        public static final int ROOT = 1;
    }

    public static int isRootedPhone() {
        return (isSuperuserApkExists() || isSuperuserNativeLibExists()) ? 1 : 0;
    }

    public static boolean isSuperuserApkExists() {
        try {
            return new File(Application.s("\uf613")).exists();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean isSuperuserNativeLibExists() {
        String[] strArr = a;
        for (int i4 = 0; i4 < 8; i4++) {
            String str = strArr[i4];
            try {
                if (AndroidUtils.isApiAchieved(31)) {
                    continue;
                } else {
                    if (new File(str + Application.s("\uf614")).exists()) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
