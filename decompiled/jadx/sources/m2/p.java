package m2;

import androidx.media3.common.ParserException;
import androidx.media3.extractor.metadata.mp4.SlowMotionData;
import com.google.common.base.Splitter;
import java.util.ArrayList;
import java.util.List;
import v1.l0;
import y0.b0;

/* loaded from: classes.dex */
final class p {

    /* renamed from: d, reason: collision with root package name */
    private static final Splitter f12748d = Splitter.on(':');

    /* renamed from: e, reason: collision with root package name */
    private static final Splitter f12749e = Splitter.on('*');
    private final List a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private int f12750b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f12751c;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class a {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final long f12752b;

        /* renamed from: c, reason: collision with root package name */
        public final int f12753c;

        public a(int i4, long j2, int i5) {
            this.a = i4;
            this.f12752b = j2;
            this.f12753c = i5;
        }
    }

    private void a(v1.s sVar, l0 l0Var) {
        b0 b0Var = new b0(8);
        sVar.readFully(b0Var.e(), 0, 8);
        this.f12751c = b0Var.u() + 8;
        if (b0Var.q() != 1397048916) {
            l0Var.a = 0L;
        } else {
            l0Var.a = sVar.getPosition() - (this.f12751c - 12);
            this.f12750b = 2;
        }
    }

    private static int b(String str) {
        str.hashCode();
        char c2 = 65535;
        switch (str.hashCode()) {
            case -1711564334:
                if (str.equals("SlowMotion_Data")) {
                    c2 = 0;
                    break;
                }
                break;
            case -1332107749:
                if (str.equals("Super_SlowMotion_Edit_Data")) {
                    c2 = 1;
                    break;
                }
                break;
            case -1251387154:
                if (str.equals("Super_SlowMotion_Data")) {
                    c2 = 2;
                    break;
                }
                break;
            case -830665521:
                if (str.equals("Super_SlowMotion_Deflickering_On")) {
                    c2 = 3;
                    break;
                }
                break;
            case 1760745220:
                if (str.equals("Super_SlowMotion_BGM")) {
                    c2 = 4;
                    break;
                }
                break;
        }
        switch (c2) {
            case 0:
                return 2192;
            case 1:
                return 2819;
            case 2:
                return 2816;
            case 3:
                return 2820;
            case 4:
                return 2817;
            default:
                throw ParserException.a("Invalid SEF name", null);
        }
    }

    private void d(v1.s sVar, l0 l0Var) {
        long length = sVar.getLength();
        int i4 = this.f12751c - 20;
        b0 b0Var = new b0(i4);
        sVar.readFully(b0Var.e(), 0, i4);
        for (int i5 = 0; i5 < i4 / 12; i5++) {
            b0Var.V(2);
            short w2 = b0Var.w();
            if (w2 == 2192 || w2 == 2816 || w2 == 2817 || w2 == 2819 || w2 == 2820) {
                this.a.add(new a(w2, (length - this.f12751c) - b0Var.u(), b0Var.u()));
            } else {
                b0Var.V(8);
            }
        }
        if (this.a.isEmpty()) {
            l0Var.a = 0L;
        } else {
            this.f12750b = 3;
            l0Var.a = ((a) this.a.get(0)).f12752b;
        }
    }

    private void e(v1.s sVar, List list) {
        long position = sVar.getPosition();
        int length = (int) ((sVar.getLength() - sVar.getPosition()) - this.f12751c);
        b0 b0Var = new b0(length);
        sVar.readFully(b0Var.e(), 0, length);
        for (int i4 = 0; i4 < this.a.size(); i4++) {
            a aVar = (a) this.a.get(i4);
            b0Var.U((int) (aVar.f12752b - position));
            b0Var.V(4);
            int u2 = b0Var.u();
            int b2 = b(b0Var.E(u2));
            int i5 = aVar.f12753c - (u2 + 8);
            if (b2 == 2192) {
                list.add(f(b0Var, i5));
            } else if (b2 != 2816 && b2 != 2817 && b2 != 2819 && b2 != 2820) {
                throw new IllegalStateException();
            }
        }
    }

    private static SlowMotionData f(b0 b0Var, int i4) {
        ArrayList arrayList = new ArrayList();
        List splitToList = f12749e.splitToList(b0Var.E(i4));
        for (int i5 = 0; i5 < splitToList.size(); i5++) {
            List splitToList2 = f12748d.splitToList((CharSequence) splitToList.get(i5));
            if (splitToList2.size() != 3) {
                throw ParserException.a(null, null);
            }
            try {
                arrayList.add(new SlowMotionData.Segment(Long.parseLong((String) splitToList2.get(0)), Long.parseLong((String) splitToList2.get(1)), 1 << (Integer.parseInt((String) splitToList2.get(2)) - 1)));
            } catch (NumberFormatException e4) {
                throw ParserException.a(null, e4);
            }
        }
        return new SlowMotionData(arrayList);
    }

    public int c(v1.s sVar, l0 l0Var, List list) {
        int i4 = this.f12750b;
        long j2 = 0;
        if (i4 == 0) {
            long length = sVar.getLength();
            if (length != -1 && length >= 8) {
                j2 = length - 8;
            }
            l0Var.a = j2;
            this.f12750b = 1;
        } else if (i4 == 1) {
            a(sVar, l0Var);
        } else if (i4 == 2) {
            d(sVar, l0Var);
        } else {
            if (i4 != 3) {
                throw new IllegalStateException();
            }
            e(sVar, list);
            l0Var.a = 0L;
        }
        return 1;
    }

    public void g() {
        this.a.clear();
        this.f12750b = 0;
    }
}
