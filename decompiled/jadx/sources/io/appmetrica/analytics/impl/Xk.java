package io.appmetrica.analytics.impl;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class Xk {
    public final InterfaceC0443l2 a;

    public Xk(InterfaceC0443l2 interfaceC0443l2) {
        this.a = interfaceC0443l2;
    }

    public final ArrayList a(Iterable iterable) {
        String str;
        String a;
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            String s4 = Application.s("縉");
            try {
                a = this.a.a(str2);
            } catch (NoSuchAlgorithmException unused) {
            }
            if (a == null || (str = StringUtils.toHexString(MessageDigest.getInstance(Application.s("繁")).digest(a.getBytes(t7.a.b)))) == null) {
                PublicLogger.Companion.getAnonymousInstance().info(s4 + str2 + Application.s("署"), new Object[0]);
                str = null;
            }
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}
