package b;

import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import b.a;
import java.util.List;

/* loaded from: classes.dex */
public interface b extends IInterface {
    public static final String J6 = "android$support$customtabs$ICustomTabsService".replace('$', '.');

    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements b {

        /* renamed from: b.b$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0086a implements b {

            /* renamed from: b, reason: collision with root package name */
            private IBinder f8673b;

            C0086a(IBinder iBinder) {
                this.f8673b = iBinder;
            }

            @Override // b.b
            public boolean A(b.a aVar, Uri uri) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.J6);
                    obtain.writeStrongInterface(aVar);
                    C0087b.d(obtain, uri, 0);
                    this.f8673b.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean a(b.a aVar, Uri uri, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.J6);
                    obtain.writeStrongInterface(aVar);
                    C0087b.d(obtain, uri, 0);
                    C0087b.d(obtain, bundle, 0);
                    this.f8673b.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8673b;
            }

            @Override // b.b
            public int b(b.a aVar, String str, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.J6);
                    obtain.writeStrongInterface(aVar);
                    obtain.writeString(str);
                    C0087b.d(obtain, bundle, 0);
                    this.f8673b.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean p(b.a aVar, Bundle bundle) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.J6);
                    obtain.writeStrongInterface(aVar);
                    C0087b.d(obtain, bundle, 0);
                    this.f8673b.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean w(long j2) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.J6);
                    obtain.writeLong(j2);
                    this.f8673b.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // b.b
            public boolean y(b.a aVar) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(b.J6);
                    obtain.writeStrongInterface(aVar);
                    this.f8673b.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public a() {
            attachInterface(this, b.J6);
        }

        public static b N(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(b.J6);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof b)) ? new C0086a(iBinder) : (b) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i5) {
            String str = b.J6;
            if (i4 >= 1 && i4 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i4 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i4) {
                case 2:
                    boolean w2 = w(parcel.readLong());
                    parcel2.writeNoException();
                    parcel2.writeInt(w2 ? 1 : 0);
                    return true;
                case 3:
                    boolean y4 = y(a.AbstractBinderC0084a.N(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    parcel2.writeInt(y4 ? 1 : 0);
                    return true;
                case 4:
                    b.a N = a.AbstractBinderC0084a.N(parcel.readStrongBinder());
                    Uri uri = (Uri) C0087b.c(parcel, Uri.CREATOR);
                    Parcelable.Creator creator = Bundle.CREATOR;
                    boolean v4 = v(N, uri, (Bundle) C0087b.c(parcel, creator), parcel.createTypedArrayList(creator));
                    parcel2.writeNoException();
                    parcel2.writeInt(v4 ? 1 : 0);
                    return true;
                case 5:
                    Bundle f4 = f(parcel.readString(), (Bundle) C0087b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    C0087b.d(parcel2, f4, 1);
                    return true;
                case 6:
                    boolean n4 = n(a.AbstractBinderC0084a.N(parcel.readStrongBinder()), (Bundle) C0087b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(n4 ? 1 : 0);
                    return true;
                case 7:
                    boolean A = A(a.AbstractBinderC0084a.N(parcel.readStrongBinder()), (Uri) C0087b.c(parcel, Uri.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(A ? 1 : 0);
                    return true;
                case 8:
                    int b2 = b(a.AbstractBinderC0084a.N(parcel.readStrongBinder()), parcel.readString(), (Bundle) C0087b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(b2);
                    return true;
                case 9:
                    boolean F = F(a.AbstractBinderC0084a.N(parcel.readStrongBinder()), parcel.readInt(), (Uri) C0087b.c(parcel, Uri.CREATOR), (Bundle) C0087b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(F ? 1 : 0);
                    return true;
                case 10:
                    boolean p4 = p(a.AbstractBinderC0084a.N(parcel.readStrongBinder()), (Bundle) C0087b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(p4 ? 1 : 0);
                    return true;
                case 11:
                    boolean a = a(a.AbstractBinderC0084a.N(parcel.readStrongBinder()), (Uri) C0087b.c(parcel, Uri.CREATOR), (Bundle) C0087b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(a ? 1 : 0);
                    return true;
                case 12:
                    boolean g4 = g(a.AbstractBinderC0084a.N(parcel.readStrongBinder()), (Uri) C0087b.c(parcel, Uri.CREATOR), parcel.readInt(), (Bundle) C0087b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(g4 ? 1 : 0);
                    return true;
                case 13:
                    boolean E = E(a.AbstractBinderC0084a.N(parcel.readStrongBinder()), (Bundle) C0087b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(E ? 1 : 0);
                    return true;
                case 14:
                    boolean i6 = i(a.AbstractBinderC0084a.N(parcel.readStrongBinder()), parcel.readStrongBinder(), (Bundle) C0087b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    parcel2.writeInt(i6 ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i4, parcel, parcel2, i5);
            }
        }
    }

    /* renamed from: b.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0087b {
        /* JADX INFO: Access modifiers changed from: private */
        public static Object c(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void d(Parcel parcel, Parcelable parcelable, int i4) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, i4);
            }
        }
    }

    boolean A(b.a aVar, Uri uri);

    boolean E(b.a aVar, Bundle bundle);

    boolean F(b.a aVar, int i4, Uri uri, Bundle bundle);

    boolean a(b.a aVar, Uri uri, Bundle bundle);

    int b(b.a aVar, String str, Bundle bundle);

    Bundle f(String str, Bundle bundle);

    boolean g(b.a aVar, Uri uri, int i4, Bundle bundle);

    boolean i(b.a aVar, IBinder iBinder, Bundle bundle);

    boolean n(b.a aVar, Bundle bundle);

    boolean p(b.a aVar, Bundle bundle);

    boolean v(b.a aVar, Uri uri, Bundle bundle, List list);

    boolean w(long j2);

    boolean y(b.a aVar);
}
