package l1;

/* loaded from: classes.dex */
public interface a {
    public static final a a = new C0114a();

    /* renamed from: l1.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0114a implements a {
        C0114a() {
        }

        @Override // l1.a
        public boolean a(androidx.media3.common.a aVar) {
            String str = aVar.f5726n;
            return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
        }

        @Override // l1.a
        public e2.a b(androidx.media3.common.a aVar) {
            String str = aVar.f5726n;
            if (str != null) {
                char c2 = 65535;
                switch (str.hashCode()) {
                    case -1354451219:
                        if (str.equals("application/vnd.dvb.ait")) {
                            c2 = 0;
                            break;
                        }
                        break;
                    case -1348231605:
                        if (str.equals("application/x-icy")) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case -1248341703:
                        if (str.equals("application/id3")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case 1154383568:
                        if (str.equals("application/x-emsg")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case 1652648887:
                        if (str.equals("application/x-scte35")) {
                            c2 = 4;
                            break;
                        }
                        break;
                }
                switch (c2) {
                    case 0:
                        return new f2.a();
                    case 1:
                        return new h2.a();
                    case 2:
                        return new i2.b();
                    case 3:
                        return new g2.a();
                    case 4:
                        return new androidx.media3.extractor.metadata.scte35.a();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }
    }

    boolean a(androidx.media3.common.a aVar);

    e2.a b(androidx.media3.common.a aVar);
}
