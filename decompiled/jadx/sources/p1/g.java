package p1;

import java.util.Objects;
import p2.l;
import p2.s;
import q2.c;

/* loaded from: classes.dex */
public interface g {
    public static final g a = new a();

    /* loaded from: classes.dex */
    class a implements g {

        /* renamed from: b, reason: collision with root package name */
        private final p2.h f13080b = new p2.h();

        a() {
        }

        @Override // p1.g
        public boolean a(androidx.media3.common.a aVar) {
            String str = aVar.f5726n;
            return this.f13080b.a(aVar) || Objects.equals(str, "application/cea-608") || Objects.equals(str, "application/x-mp4-cea-608") || Objects.equals(str, "application/cea-708");
        }

        @Override // p1.g
        public l b(androidx.media3.common.a aVar) {
            String str = aVar.f5726n;
            if (str != null) {
                char c2 = 65535;
                switch (str.hashCode()) {
                    case 930165504:
                        if (str.equals("application/x-mp4-cea-608")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case 1566015601:
                        if (str.equals("application/cea-608")) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case 1566016562:
                        if (str.equals("application/cea-708")) {
                            c2 = 2;
                            break;
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                    case 1:
                        return new q2.a(str, aVar.G, 16000L);
                    case 2:
                        return new c(aVar.G, aVar.f5729q);
                }
            }
            if (!this.f13080b.a(aVar)) {
                throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
            }
            s c4 = this.f13080b.c(aVar);
            return new b(c4.getClass().getSimpleName() + "Decoder", c4);
        }
    }

    boolean a(androidx.media3.common.a aVar);

    l b(androidx.media3.common.a aVar);
}
