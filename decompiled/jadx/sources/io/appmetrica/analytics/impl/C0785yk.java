package io.appmetrica.analytics.impl;

import android.content.Context;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufBinaryStateStorageFactory;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateSerializer;
import io.appmetrica.analytics.coreapi.internal.data.TempCacheStorage;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider;
import io.appmetrica.analytics.protobuf.nano.MessageNano;
import java.io.File;

/* renamed from: io.appmetrica.analytics.impl.yk, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0785yk implements ServiceStorageProvider {
    public final Context a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0661tl f12228b;

    /* renamed from: c, reason: collision with root package name */
    public final SQLiteOpenHelper f12229c;

    public C0785yk(Context context, InterfaceC0661tl interfaceC0661tl, SQLiteOpenHelper sQLiteOpenHelper) {
        this.a = context;
        this.f12228b = interfaceC0661tl;
        this.f12229c = sQLiteOpenHelper;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    public final <T, P extends MessageNano> ProtobufBinaryStateStorageFactory<T> createBinaryStateStorageFactory(String str, ProtobufStateSerializer<P> protobufStateSerializer, ProtobufConverter<T, P> protobufConverter) {
        Nm.a.getClass();
        return new Mm(str, protobufStateSerializer, protobufConverter);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    public final File getAppDataStorage() {
        return FileUtils.getAppDataDir(this.a);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    public final File getAppFileStorage() {
        return FileUtils.getAppStorageDirectory(this.a);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    public final SQLiteOpenHelper getDbStorage() {
        return this.f12229c;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    public final File getSdkDataStorage() {
        return FileUtils.sdkStorage(this.a);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    public final TempCacheStorage getTempCacheStorage() {
        C0638sn c0638sn;
        C0760xk B = C0526oa.I.B();
        Context context = this.a;
        synchronized (B) {
            try {
                c0638sn = B.f12181h;
                if (c0638sn == null) {
                    Rm rm = Rm.a;
                    C0613rn c0613rn = B.f12180g;
                    if (c0613rn == null) {
                        c0613rn = new C0613rn(new C0562pl(B.f(context)), Application.s("ﷷ"));
                        B.f12180g = c0613rn;
                    }
                    c0638sn = new C0638sn(context, rm, c0613rn);
                    B.f12181h = c0638sn;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0638sn;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    public final ModulePreferences legacyModulePreferences() {
        return new Ab(this.f12228b);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceStorageProvider
    public final ModulePreferences modulePreferences(String str) {
        return new Xc(str, this.f12228b);
    }
}
