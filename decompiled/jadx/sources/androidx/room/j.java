package androidx.room;

import j3.c;
import java.io.File;

/* loaded from: classes.dex */
class j implements c.InterfaceC0106c {
    private final String a;

    /* renamed from: b, reason: collision with root package name */
    private final File f8066b;

    /* renamed from: c, reason: collision with root package name */
    private final c.InterfaceC0106c f8067c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(String str, File file, c.InterfaceC0106c interfaceC0106c) {
        this.a = str;
        this.f8066b = file;
        this.f8067c = interfaceC0106c;
    }

    @Override // j3.c.InterfaceC0106c
    public j3.c a(c.b bVar) {
        return new i(bVar.a, this.a, this.f8066b, bVar.f12538c.a, this.f8067c.a(bVar));
    }
}
