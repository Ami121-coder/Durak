package m2;

import androidx.media3.common.Metadata;
import androidx.media3.common.a;
import androidx.media3.container.MdtaMetadataEntry;
import androidx.media3.extractor.metadata.id3.ApicFrame;
import androidx.media3.extractor.metadata.id3.CommentFrame;
import androidx.media3.extractor.metadata.id3.Id3Frame;
import androidx.media3.extractor.metadata.id3.InternalFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import com.google.common.collect.ImmutableList;
import v1.e0;
import y0.b0;

/* loaded from: classes.dex */
abstract class j {
    private static CommentFrame a(int i4, b0 b0Var) {
        int q4 = b0Var.q();
        if (b0Var.q() == 1684108385) {
            b0Var.V(8);
            String C = b0Var.C(q4 - 16);
            return new CommentFrame("und", C, C);
        }
        y0.n.h("MetadataUtil", "Failed to parse comment attribute: " + a.a(i4));
        return null;
    }

    private static ApicFrame b(b0 b0Var) {
        int q4 = b0Var.q();
        if (b0Var.q() != 1684108385) {
            y0.n.h("MetadataUtil", "Failed to parse cover art attribute");
            return null;
        }
        int b2 = a.b(b0Var.q());
        String str = b2 == 13 ? "image/jpeg" : b2 == 14 ? "image/png" : null;
        if (str == null) {
            y0.n.h("MetadataUtil", "Unrecognized cover art flags: " + b2);
            return null;
        }
        b0Var.V(4);
        int i4 = q4 - 16;
        byte[] bArr = new byte[i4];
        b0Var.l(bArr, 0, i4);
        return new ApicFrame(str, null, 3, bArr);
    }

    public static Metadata.Entry c(b0 b0Var) {
        int f4 = b0Var.f() + b0Var.q();
        int q4 = b0Var.q();
        int i4 = (q4 >> 24) & 255;
        try {
            if (i4 == 169 || i4 == 253) {
                int i5 = 16777215 & q4;
                if (i5 == 6516084) {
                    return a(q4, b0Var);
                }
                if (i5 == 7233901 || i5 == 7631467) {
                    return j(q4, "TIT2", b0Var);
                }
                if (i5 == 6516589 || i5 == 7828084) {
                    return j(q4, "TCOM", b0Var);
                }
                if (i5 == 6578553) {
                    return j(q4, "TDRC", b0Var);
                }
                if (i5 == 4280916) {
                    return j(q4, "TPE1", b0Var);
                }
                if (i5 == 7630703) {
                    return j(q4, "TSSE", b0Var);
                }
                if (i5 == 6384738) {
                    return j(q4, "TALB", b0Var);
                }
                if (i5 == 7108978) {
                    return j(q4, "USLT", b0Var);
                }
                if (i5 == 6776174) {
                    return j(q4, "TCON", b0Var);
                }
                if (i5 == 6779504) {
                    return j(q4, "TIT1", b0Var);
                }
            } else {
                if (q4 == 1735291493) {
                    return i(b0Var);
                }
                if (q4 == 1684632427) {
                    return d(q4, "TPOS", b0Var);
                }
                if (q4 == 1953655662) {
                    return d(q4, "TRCK", b0Var);
                }
                if (q4 == 1953329263) {
                    return f(q4, "TBPM", b0Var, true, false);
                }
                if (q4 == 1668311404) {
                    return f(q4, "TCMP", b0Var, true, true);
                }
                if (q4 == 1668249202) {
                    return b(b0Var);
                }
                if (q4 == 1631670868) {
                    return j(q4, "TPE2", b0Var);
                }
                if (q4 == 1936682605) {
                    return j(q4, "TSOT", b0Var);
                }
                if (q4 == 1936679276) {
                    return j(q4, "TSOA", b0Var);
                }
                if (q4 == 1936679282) {
                    return j(q4, "TSOP", b0Var);
                }
                if (q4 == 1936679265) {
                    return j(q4, "TSO2", b0Var);
                }
                if (q4 == 1936679791) {
                    return j(q4, "TSOC", b0Var);
                }
                if (q4 == 1920233063) {
                    return f(q4, "ITUNESADVISORY", b0Var, false, false);
                }
                if (q4 == 1885823344) {
                    return f(q4, "ITUNESGAPLESS", b0Var, false, true);
                }
                if (q4 == 1936683886) {
                    return j(q4, "TVSHOWSORT", b0Var);
                }
                if (q4 == 1953919848) {
                    return j(q4, "TVSHOW", b0Var);
                }
                if (q4 == 757935405) {
                    return g(b0Var, f4);
                }
            }
            y0.n.b("MetadataUtil", "Skipped unknown metadata entry: " + a.a(q4));
            b0Var.U(f4);
            return null;
        } finally {
            b0Var.U(f4);
        }
    }

    private static TextInformationFrame d(int i4, String str, b0 b0Var) {
        int q4 = b0Var.q();
        if (b0Var.q() == 1684108385 && q4 >= 22) {
            b0Var.V(10);
            int N = b0Var.N();
            if (N > 0) {
                String str2 = "" + N;
                int N2 = b0Var.N();
                if (N2 > 0) {
                    str2 = str2 + "/" + N2;
                }
                return new TextInformationFrame(str, null, ImmutableList.of(str2));
            }
        }
        y0.n.h("MetadataUtil", "Failed to parse index/count attribute: " + a.a(i4));
        return null;
    }

    private static int e(b0 b0Var) {
        int q4 = b0Var.q();
        if (b0Var.q() == 1684108385) {
            b0Var.V(8);
            int i4 = q4 - 16;
            if (i4 == 1) {
                return b0Var.H();
            }
            if (i4 == 2) {
                return b0Var.N();
            }
            if (i4 == 3) {
                return b0Var.K();
            }
            if (i4 == 4 && (b0Var.j() & 128) == 0) {
                return b0Var.L();
            }
        }
        y0.n.h("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    private static Id3Frame f(int i4, String str, b0 b0Var, boolean z4, boolean z5) {
        int e4 = e(b0Var);
        if (z5) {
            e4 = Math.min(1, e4);
        }
        if (e4 >= 0) {
            return z4 ? new TextInformationFrame(str, null, ImmutableList.of(Integer.toString(e4))) : new CommentFrame("und", str, Integer.toString(e4));
        }
        y0.n.h("MetadataUtil", "Failed to parse uint8 attribute: " + a.a(i4));
        return null;
    }

    private static Id3Frame g(b0 b0Var, int i4) {
        String str = null;
        String str2 = null;
        int i5 = -1;
        int i6 = -1;
        while (b0Var.f() < i4) {
            int f4 = b0Var.f();
            int q4 = b0Var.q();
            int q5 = b0Var.q();
            b0Var.V(4);
            if (q5 == 1835360622) {
                str = b0Var.C(q4 - 12);
            } else if (q5 == 1851878757) {
                str2 = b0Var.C(q4 - 12);
            } else {
                if (q5 == 1684108385) {
                    i5 = f4;
                    i6 = q4;
                }
                b0Var.V(q4 - 12);
            }
        }
        if (str == null || str2 == null || i5 == -1) {
            return null;
        }
        b0Var.U(i5);
        b0Var.V(16);
        return new InternalFrame(str, str2, b0Var.C(i6 - 16));
    }

    public static MdtaMetadataEntry h(b0 b0Var, int i4, String str) {
        while (true) {
            int f4 = b0Var.f();
            if (f4 >= i4) {
                return null;
            }
            int q4 = b0Var.q();
            if (b0Var.q() == 1684108385) {
                int q5 = b0Var.q();
                int q6 = b0Var.q();
                int i5 = q4 - 16;
                byte[] bArr = new byte[i5];
                b0Var.l(bArr, 0, i5);
                return new MdtaMetadataEntry(str, bArr, q6, q5);
            }
            b0Var.U(f4 + q4);
        }
    }

    private static TextInformationFrame i(b0 b0Var) {
        String a = i2.c.a(e(b0Var) - 1);
        if (a != null) {
            return new TextInformationFrame("TCON", null, ImmutableList.of(a));
        }
        y0.n.h("MetadataUtil", "Failed to parse standard genre code");
        return null;
    }

    private static TextInformationFrame j(int i4, String str, b0 b0Var) {
        int q4 = b0Var.q();
        if (b0Var.q() == 1684108385) {
            b0Var.V(8);
            return new TextInformationFrame(str, null, ImmutableList.of(b0Var.C(q4 - 16)));
        }
        y0.n.h("MetadataUtil", "Failed to parse text attribute: " + a.a(i4));
        return null;
    }

    public static void k(int i4, e0 e0Var, a.b bVar) {
        if (i4 == 1 && e0Var.a()) {
            bVar.V(e0Var.a).W(e0Var.f14195b);
        }
    }

    public static void l(int i4, Metadata metadata, a.b bVar, Metadata... metadataArr) {
        Metadata metadata2 = new Metadata(new Metadata.Entry[0]);
        if (metadata != null) {
            for (int i5 = 0; i5 < metadata.e(); i5++) {
                Metadata.Entry d3 = metadata.d(i5);
                if (d3 instanceof MdtaMetadataEntry) {
                    MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) d3;
                    if (!mdtaMetadataEntry.f5902b.equals("com.android.capture.fps")) {
                        metadata2 = metadata2.a(mdtaMetadataEntry);
                    } else if (i4 == 2) {
                        metadata2 = metadata2.a(mdtaMetadataEntry);
                    }
                }
            }
        }
        for (Metadata metadata3 : metadataArr) {
            metadata2 = metadata2.b(metadata3);
        }
        if (metadata2.e() > 0) {
            bVar.h0(metadata2);
        }
    }
}
