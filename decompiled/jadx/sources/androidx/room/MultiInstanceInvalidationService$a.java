package androidx.room;

import android.os.RemoteCallbackList;
import java.util.HashMap;

/* loaded from: classes.dex */
class MultiInstanceInvalidationService$a extends RemoteCallbackList {
    final /* synthetic */ MultiInstanceInvalidationService a;

    MultiInstanceInvalidationService$a(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onCallbackDied(b bVar, Object obj) {
        HashMap hashMap = this.a.c;
        Integer num = (Integer) obj;
        num.intValue();
        hashMap.remove(num);
    }
}
