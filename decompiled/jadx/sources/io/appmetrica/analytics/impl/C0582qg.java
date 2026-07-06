package io.appmetrica.analytics.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.play.core.common.Application;
import java.util.HashMap;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.qg, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0582qg {
    public static K7 a(String str) {
        HashMap hashMap;
        HashMap b2 = b(str);
        if (b2.isEmpty()) {
            b2 = b(Uri.decode(str));
        }
        String decode = Uri.decode((String) b2.get(Application.s("ﳬ")));
        if (TextUtils.isEmpty(decode)) {
            hashMap = null;
        } else {
            HashMap b5 = b(decode);
            hashMap = new HashMap(b5.size());
            for (Map.Entry entry : b5.entrySet()) {
                hashMap.put(Uri.decode((String) entry.getKey()), Uri.decode((String) entry.getValue()));
            }
        }
        return new K7(decode, hashMap, str);
    }

    public static HashMap b(String str) {
        HashMap hashMap = new HashMap();
        if (str != null) {
            int lastIndexOf = str.lastIndexOf(63);
            if (lastIndexOf >= 0) {
                str = str.substring(lastIndexOf + 1);
            }
            String s4 = Application.s("ﳭ");
            if (str.contains(s4)) {
                for (String str2 : str.split(Application.s("ﳮ"))) {
                    int indexOf = str2.indexOf(s4);
                    if (indexOf >= 0) {
                        hashMap.put(str2.substring(0, indexOf), str2.substring(indexOf + 1));
                    } else {
                        hashMap.put(str2, "");
                    }
                }
            }
        }
        return hashMap;
    }
}
