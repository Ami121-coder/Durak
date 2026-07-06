package androidx.room;

import android.os.RemoteException;
import android.util.Log;
import androidx.room.c;

/* loaded from: classes.dex */
class MultiInstanceInvalidationService$b extends c.a {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ MultiInstanceInvalidationService f7967b;

    MultiInstanceInvalidationService$b(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f7967b = multiInstanceInvalidationService;
    }

    @Override // androidx.room.c
    public void M(b bVar, int i4) {
        synchronized (this.f7967b.d) {
            this.f7967b.d.unregister(bVar);
            this.f7967b.c.remove(Integer.valueOf(i4));
        }
    }

    @Override // androidx.room.c
    public void r(int i4, String[] strArr) {
        synchronized (this.f7967b.d) {
            try {
                String str = (String) this.f7967b.c.get(Integer.valueOf(i4));
                if (str == null) {
                    Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int beginBroadcast = this.f7967b.d.beginBroadcast();
                for (int i5 = 0; i5 < beginBroadcast; i5++) {
                    try {
                        Integer num = (Integer) this.f7967b.d.getBroadcastCookie(i5);
                        int intValue = num.intValue();
                        String str2 = (String) this.f7967b.c.get(num);
                        if (i4 != intValue && str.equals(str2)) {
                            try {
                                ((b) this.f7967b.d.getBroadcastItem(i5)).d(strArr);
                            } catch (RemoteException e4) {
                                Log.w("ROOM", "Error invoking a remote callback", e4);
                            }
                        }
                    } finally {
                        this.f7967b.d.finishBroadcast();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.room.c
    public int u(b bVar, String str) {
        if (str == null) {
            return 0;
        }
        synchronized (this.f7967b.d) {
            try {
                MultiInstanceInvalidationService multiInstanceInvalidationService = this.f7967b;
                int i4 = multiInstanceInvalidationService.b + 1;
                multiInstanceInvalidationService.b = i4;
                if (multiInstanceInvalidationService.d.register(bVar, Integer.valueOf(i4))) {
                    this.f7967b.c.put(Integer.valueOf(i4), str);
                    return i4;
                }
                MultiInstanceInvalidationService multiInstanceInvalidationService2 = this.f7967b;
                multiInstanceInvalidationService2.b--;
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
