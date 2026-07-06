package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import java.util.HashMap;

/* renamed from: io.appmetrica.analytics.impl.ge, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0328ge {
    public final HashMap a;

    public C0328ge() {
        HashMap hashMap = new HashMap();
        this.a = hashMap;
        hashMap.put(Application.s("ﮜ"), Application.s("ﮝ"));
        hashMap.put(Application.s("ﮞ"), Application.s("ﮟ"));
        hashMap.put(Application.s("ﮠ"), Application.s("ﮡ"));
        hashMap.put(Application.s("ﮢ"), Application.s("ﮣ"));
        hashMap.put(Application.s("ﮤ"), Application.s("ﮥ"));
        hashMap.put(Application.s("ﮦ"), Application.s("ﮧ"));
        hashMap.put(Application.s("ﮨ"), Application.s("ﮩ"));
        hashMap.put(Application.s("ﮪ"), Application.s("ﮫ"));
        hashMap.put(Application.s("ﮬ"), Application.s("ﮭ"));
        hashMap.put(Application.s("ﮮ"), Application.s("ﮯ"));
        hashMap.put(Application.s("ﮰ"), Application.s("ﮱ"));
    }

    public final String a(String str) {
        return this.a.containsKey(str) ? (String) this.a.get(str) : str;
    }
}
