package io.appmetrica.analytics.impl;

import android.content.Context;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.a7, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0166a7 {
    public final J6 a;

    /* renamed from: b, reason: collision with root package name */
    public final List f10909b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f10910c;

    public C0166a7(J6 j6, ArrayList arrayList, boolean z4) {
        this.a = j6;
        this.f10909b = arrayList;
        this.f10910c = z4;
    }

    public final String a(Context context, Y6 y62) {
        File parentFile;
        try {
            File a = this.a.a(context, y62.b());
            if (!a.exists() && (parentFile = a.getParentFile()) != null && (parentFile.exists() || parentFile.mkdirs())) {
                a(context, y62.a(), a);
            }
            return a.getPath();
        } catch (Throwable unused) {
            return y62.b();
        }
    }

    public final void a(Context context, String str, File file) {
        List list = this.f10909b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File a = ((J6) it.next()).a(context, str);
            if (a.exists()) {
                try {
                    if (this.f10910c) {
                        FileUtils.copyToNullable(a, file);
                    } else {
                        FileUtils.move(a, file);
                    }
                    String path = a.getPath();
                    String path2 = file.getPath();
                    for (String str2 : a7.r.m(new String[]{Application.s("𣏕"), Application.s("㮝"), Application.s("䀘")})) {
                        File file2 = new File(path + str2);
                        File file3 = new File(path2 + str2);
                        if (this.f10910c) {
                            FileUtils.copyToNullable(file2, file3);
                        } else {
                            FileUtils.move(file2, file3);
                        }
                    }
                    return;
                } catch (Throwable unused) {
                    continue;
                }
            }
        }
    }
}
