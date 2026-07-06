package c;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public interface b extends IInterface {
    public static final String N6 = "android$support$customtabs$trusted$ITrustedWebActivityService".replace('$', '.');

    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements b {
        public a() {
            attachInterface(this, b.N6);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i4, Parcel parcel, Parcel parcel2, int i5) {
            String str = b.N6;
            if (i4 >= 1 && i4 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i4 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            switch (i4) {
                case 2:
                    Bundle o2 = o((Bundle) C0092b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    C0092b.d(parcel2, o2, 1);
                    return true;
                case 3:
                    G((Bundle) C0092b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    int C = C();
                    parcel2.writeNoException();
                    parcel2.writeInt(C);
                    return true;
                case 5:
                    Bundle t4 = t();
                    parcel2.writeNoException();
                    C0092b.d(parcel2, t4, 1);
                    return true;
                case 6:
                    Bundle D = D((Bundle) C0092b.c(parcel, Bundle.CREATOR));
                    parcel2.writeNoException();
                    C0092b.d(parcel2, D, 1);
                    return true;
                case 7:
                    Bundle k4 = k();
                    parcel2.writeNoException();
                    C0092b.d(parcel2, k4, 1);
                    return true;
                case 8:
                default:
                    return super.onTransact(i4, parcel, parcel2, i5);
                case 9:
                    Bundle h4 = h(parcel.readString(), (Bundle) C0092b.c(parcel, Bundle.CREATOR), parcel.readStrongBinder());
                    parcel2.writeNoException();
                    C0092b.d(parcel2, h4, 1);
                    return true;
            }
        }
    }

    /* renamed from: c.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0092b {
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

    int C();

    Bundle D(Bundle bundle);

    void G(Bundle bundle);

    Bundle h(String str, Bundle bundle, IBinder iBinder);

    Bundle k();

    Bundle o(Bundle bundle);

    Bundle t();
}
