package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class L6 extends InterruptionSafeThread {
    public final Y4 a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ M6 f10309b;

    public L6(M6 m6, Y4 y4) {
        this.f10309b = m6;
        this.a = y4;
    }

    public final synchronized void a(ArrayList arrayList) {
        try {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ContentValues contentValues = (ContentValues) it.next();
                this.f10309b.getClass();
                Integer asInteger = contentValues.getAsInteger(Application.s("\uf842"));
                asInteger.intValue();
                arrayList2.add(asInteger);
            }
            Iterator it2 = this.f10309b.f10352j.iterator();
            while (it2.hasNext()) {
                ((T8) it2.next()).a(arrayList2);
            }
            ((C0446l5) this.a.f10825p).e();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i4;
        while (isRunning()) {
            try {
                synchronized (this) {
                    try {
                        if (M6.a(this.f10309b)) {
                            wait();
                        }
                    } catch (Throwable th) {
                        throw th;
                        break;
                    }
                }
            } catch (Throwable unused) {
                stopRunning();
            }
            synchronized (this.f10309b.f10347e) {
                arrayList = new ArrayList(this.f10309b.f10348f);
                this.f10309b.f10348f.clear();
            }
            M6 m6 = this.f10309b;
            m6.getClass();
            if (!arrayList.isEmpty()) {
                long j2 = ((C0408jh) m6.f10350h.f10820k.a()).f11520v;
                m6.f10344b.lock();
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    SQLiteDatabase writableDatabase = m6.f10345c.getWritableDatabase();
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.beginTransaction();
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                ContentValues contentValues = (ContentValues) it.next();
                                writableDatabase.insertOrThrow(Application.s("\uf843"), null, contentValues);
                                m6.f10351i.incrementAndGet();
                                m6.a(contentValues, Application.s("\uf844"));
                            }
                            if (m6.f10351i.get() > j2) {
                                i4 = m6.a(writableDatabase);
                                m6.f10351i.addAndGet(-i4);
                            } else {
                                i4 = 0;
                            }
                            writableDatabase.setTransactionSuccessful();
                            if (i4 != 0) {
                                Iterator it2 = m6.f10352j.iterator();
                                while (it2.hasNext()) {
                                    ((T8) it2.next()).a();
                                }
                            }
                        } catch (Throwable unused2) {
                            sQLiteDatabase = writableDatabase;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.endTransaction();
                            }
                            m6.f10344b.unlock();
                            a(arrayList);
                        }
                    }
                    if (writableDatabase != null) {
                        try {
                            writableDatabase.endTransaction();
                        } catch (Throwable unused3) {
                        }
                    }
                } catch (Throwable unused4) {
                }
                m6.f10344b.unlock();
            }
            a(arrayList);
        }
    }
}
