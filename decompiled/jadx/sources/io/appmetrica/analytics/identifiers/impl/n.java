package io.appmetrica.analytics.identifiers.impl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.play.core.common.Application;

/* loaded from: classes4.dex */
public abstract class n extends Binder implements o {
    public n() {
        attachInterface(this, Application.s("\uf656"));
    }

    public static o a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface(Application.s("\uf656"));
        return (queryLocalInterface == null || !(queryLocalInterface instanceof o)) ? new m(iBinder) : (o) queryLocalInterface;
    }

    public abstract /* synthetic */ String a();

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    public abstract /* synthetic */ boolean b();

    @Override // android.os.Binder
    public final boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i5) {
        String s4 = Application.s("\uf656");
        if (i4 == 1) {
            parcel.enforceInterface(s4);
            String a = a();
            parcel2.writeNoException();
            parcel2.writeString(a);
            return true;
        }
        if (i4 != 2) {
            if (i4 != 1598968902) {
                return super.onTransact(i4, parcel, parcel2, i5);
            }
            parcel2.writeString(s4);
            return true;
        }
        parcel.enforceInterface(s4);
        boolean b2 = b();
        parcel2.writeNoException();
        parcel2.writeInt(b2 ? 1 : 0);
        return true;
    }
}
