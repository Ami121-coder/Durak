package io.appmetrica.analytics.networktasks.impl;

import android.net.Uri;
import com.google.android.play.core.common.Application;
import kotlin.jvm.internal.p;

/* loaded from: classes4.dex */
public final class c {
    public final String a;

    public c(String str) {
        this.a = a(str);
    }

    public static String a(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        Uri parse = Uri.parse(str);
        return p.e(Application.s("ﻃ"), parse.getScheme()) ? parse.buildUpon().scheme(Application.s("ﻄ")).build().toString() : str;
    }
}
