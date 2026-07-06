package y;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public interface a extends IInterface {
    public static final String T6 = "androidx$core$app$unusedapprestrictions$IUnusedAppRestrictionsBackportCallback".replace('$', '.');

    /* renamed from: y.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0145a extends Binder implements a {

        /* renamed from: y.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0146a implements a {

            /* renamed from: b, reason: collision with root package name */
            private IBinder f14563b;

            C0146a(IBinder iBinder) {
                this.f14563b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f14563b;
            }
        }

        public static a N(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(a.T6);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new C0146a(iBinder) : (a) queryLocalInterface;
        }
    }
}
