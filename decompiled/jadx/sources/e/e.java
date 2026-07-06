package e;

import f.d;
import kotlin.jvm.internal.p;

/* loaded from: classes.dex */
public final class e {
    private d.InterfaceC0101d a = d.b.a;

    /* loaded from: classes.dex */
    public static final class a {
        private d.InterfaceC0101d a = d.b.a;

        public final e a() {
            e eVar = new e();
            eVar.b(this.a);
            return eVar;
        }

        public final a b(d.InterfaceC0101d interfaceC0101d) {
            p.i(interfaceC0101d, "mediaType");
            this.a = interfaceC0101d;
            return this;
        }
    }

    public final d.InterfaceC0101d a() {
        return this.a;
    }

    public final void b(d.InterfaceC0101d interfaceC0101d) {
        p.i(interfaceC0101d, "<set-?>");
        this.a = interfaceC0101d;
    }
}
