package b;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public interface c extends IInterface {
    public static final String K6 = "android$support$customtabs$IEngagementSignalsCallback".replace('$', '.');

    /* loaded from: classes.dex */
    public static abstract class a extends Binder implements c {

        /* renamed from: b.c$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0088a implements c {

            /* renamed from: b, reason: collision with root package name */
            private IBinder f8674b;

            C0088a(IBinder iBinder) {
                this.f8674b = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f8674b;
            }
        }

        public static c N(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(c.K6);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof c)) ? new C0088a(iBinder) : (c) queryLocalInterface;
        }
    }
}
