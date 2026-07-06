package androidx.room;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class d {
    final Set a = Collections.newSetFromMap(new IdentityHashMap());

    /* renamed from: b, reason: collision with root package name */
    private final RoomDatabase f8014b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(RoomDatabase roomDatabase) {
        this.f8014b = roomDatabase;
    }
}
