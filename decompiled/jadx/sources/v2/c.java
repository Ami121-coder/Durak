package v2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import x0.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class c {
    public final String a;

    /* renamed from: b, reason: collision with root package name */
    public final String f14294b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f14295c;

    /* renamed from: d, reason: collision with root package name */
    public final long f14296d;

    /* renamed from: e, reason: collision with root package name */
    public final long f14297e;

    /* renamed from: f, reason: collision with root package name */
    public final g f14298f;

    /* renamed from: g, reason: collision with root package name */
    private final String[] f14299g;

    /* renamed from: h, reason: collision with root package name */
    public final String f14300h;

    /* renamed from: i, reason: collision with root package name */
    public final String f14301i;

    /* renamed from: j, reason: collision with root package name */
    public final c f14302j;

    /* renamed from: k, reason: collision with root package name */
    private final HashMap f14303k;

    /* renamed from: l, reason: collision with root package name */
    private final HashMap f14304l;

    /* renamed from: m, reason: collision with root package name */
    private List f14305m;

    private c(String str, String str2, long j2, long j4, g gVar, String[] strArr, String str3, String str4, c cVar) {
        this.a = str;
        this.f14294b = str2;
        this.f14301i = str4;
        this.f14298f = gVar;
        this.f14299g = strArr;
        this.f14295c = str2 != null;
        this.f14296d = j2;
        this.f14297e = j4;
        this.f14300h = (String) y0.a.e(str3);
        this.f14302j = cVar;
        this.f14303k = new HashMap();
        this.f14304l = new HashMap();
    }

    private void b(Map map, a.b bVar, int i4, int i5, int i6) {
        g f4 = f.f(this.f14298f, this.f14299g, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) bVar.e();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            bVar.o(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (f4 != null) {
            f.a(spannableStringBuilder2, i4, i5, f4, this.f14302j, map, i6);
            if ("p".equals(this.a)) {
                if (f4.k() != Float.MAX_VALUE) {
                    bVar.m((f4.k() * (-90.0f)) / 100.0f);
                }
                if (f4.m() != null) {
                    bVar.p(f4.m());
                }
                if (f4.h() != null) {
                    bVar.j(f4.h());
                }
            }
        }
    }

    public static c c(String str, long j2, long j4, g gVar, String[] strArr, String str2, String str3, c cVar) {
        return new c(str, null, j2, j4, gVar, strArr, str2, str3, cVar);
    }

    public static c d(String str) {
        return new c(null, f.b(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    private static void e(SpannableStringBuilder spannableStringBuilder) {
        for (a aVar : (a[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), a.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(aVar), spannableStringBuilder.getSpanEnd(aVar), "");
        }
        for (int i4 = 0; i4 < spannableStringBuilder.length(); i4++) {
            if (spannableStringBuilder.charAt(i4) == ' ') {
                int i5 = i4 + 1;
                int i6 = i5;
                while (i6 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i6) == ' ') {
                    i6++;
                }
                int i7 = i6 - i5;
                if (i7 > 0) {
                    spannableStringBuilder.delete(i4, i7 + i4);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i8 = 0; i8 < spannableStringBuilder.length() - 1; i8++) {
            if (spannableStringBuilder.charAt(i8) == '\n') {
                int i9 = i8 + 1;
                if (spannableStringBuilder.charAt(i9) == ' ') {
                    spannableStringBuilder.delete(i9, i8 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i10 = 0; i10 < spannableStringBuilder.length() - 1; i10++) {
            if (spannableStringBuilder.charAt(i10) == ' ') {
                int i11 = i10 + 1;
                if (spannableStringBuilder.charAt(i11) == '\n') {
                    spannableStringBuilder.delete(i10, i11);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    private void i(TreeSet treeSet, boolean z4) {
        boolean equals = "p".equals(this.a);
        boolean equals2 = "div".equals(this.a);
        if (z4 || equals || (equals2 && this.f14301i != null)) {
            long j2 = this.f14296d;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
            long j4 = this.f14297e;
            if (j4 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j4));
            }
        }
        if (this.f14305m == null) {
            return;
        }
        for (int i4 = 0; i4 < this.f14305m.size(); i4++) {
            ((c) this.f14305m.get(i4)).i(treeSet, z4 || equals);
        }
    }

    private static SpannableStringBuilder k(String str, Map map) {
        if (!map.containsKey(str)) {
            a.b bVar = new a.b();
            bVar.o(new SpannableStringBuilder());
            map.put(str, bVar);
        }
        return (SpannableStringBuilder) y0.a.e(((a.b) map.get(str)).e());
    }

    private void n(long j2, String str, List list) {
        if (!"".equals(this.f14300h)) {
            str = this.f14300h;
        }
        if (m(j2) && "div".equals(this.a) && this.f14301i != null) {
            list.add(new Pair(str, this.f14301i));
            return;
        }
        for (int i4 = 0; i4 < g(); i4++) {
            f(i4).n(j2, str, list);
        }
    }

    private void o(long j2, Map map, Map map2, String str, Map map3) {
        int i4;
        if (m(j2)) {
            String str2 = "".equals(this.f14300h) ? str : this.f14300h;
            Iterator it = this.f14304l.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                int intValue = this.f14303k.containsKey(str3) ? ((Integer) this.f14303k.get(str3)).intValue() : 0;
                int intValue2 = ((Integer) entry.getValue()).intValue();
                if (intValue != intValue2) {
                    b(map, (a.b) y0.a.e((a.b) map3.get(str3)), intValue, intValue2, ((e) y0.a.e((e) map2.get(str2))).f14317j);
                }
            }
            while (i4 < g()) {
                f(i4).o(j2, map, map2, str2, map3);
                i4++;
            }
        }
    }

    private void p(long j2, boolean z4, String str, Map map) {
        this.f14303k.clear();
        this.f14304l.clear();
        if ("metadata".equals(this.a)) {
            return;
        }
        if (!"".equals(this.f14300h)) {
            str = this.f14300h;
        }
        if (this.f14295c && z4) {
            k(str, map).append((CharSequence) y0.a.e(this.f14294b));
            return;
        }
        if ("br".equals(this.a) && z4) {
            k(str, map).append('\n');
            return;
        }
        if (m(j2)) {
            for (Map.Entry entry : map.entrySet()) {
                this.f14303k.put((String) entry.getKey(), Integer.valueOf(((CharSequence) y0.a.e(((a.b) entry.getValue()).e())).length()));
            }
            boolean equals = "p".equals(this.a);
            for (int i4 = 0; i4 < g(); i4++) {
                f(i4).p(j2, z4 || equals, str, map);
            }
            if (equals) {
                f.c(k(str, map));
            }
            for (Map.Entry entry2 : map.entrySet()) {
                this.f14304l.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) y0.a.e(((a.b) entry2.getValue()).e())).length()));
            }
        }
    }

    public void a(c cVar) {
        if (this.f14305m == null) {
            this.f14305m = new ArrayList();
        }
        this.f14305m.add(cVar);
    }

    public c f(int i4) {
        List list = this.f14305m;
        if (list != null) {
            return (c) list.get(i4);
        }
        throw new IndexOutOfBoundsException();
    }

    public int g() {
        List list = this.f14305m;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List h(long j2, Map map, Map map2, Map map3) {
        List<Pair> arrayList = new ArrayList();
        n(j2, this.f14300h, arrayList);
        TreeMap treeMap = new TreeMap();
        p(j2, false, this.f14300h, treeMap);
        o(j2, map, map2, this.f14300h, treeMap);
        ArrayList arrayList2 = new ArrayList();
        for (Pair pair : arrayList) {
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] decode = Base64.decode(str, 0);
                Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length);
                e eVar = (e) y0.a.e((e) map2.get(pair.first));
                arrayList2.add(new a.b().f(decodeByteArray).k(eVar.f14309b).l(0).h(eVar.f14310c, 0).i(eVar.f14312e).n(eVar.f14313f).g(eVar.f14314g).r(eVar.f14317j).a());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            e eVar2 = (e) y0.a.e((e) map2.get(entry.getKey()));
            a.b bVar = (a.b) entry.getValue();
            e((SpannableStringBuilder) y0.a.e(bVar.e()));
            bVar.h(eVar2.f14310c, eVar2.f14311d);
            bVar.i(eVar2.f14312e);
            bVar.k(eVar2.f14309b);
            bVar.n(eVar2.f14313f);
            bVar.q(eVar2.f14316i, eVar2.f14315h);
            bVar.r(eVar2.f14317j);
            arrayList2.add(bVar.a());
        }
        return arrayList2;
    }

    public long[] j() {
        TreeSet treeSet = new TreeSet();
        int i4 = 0;
        i(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i4] = ((Long) it.next()).longValue();
            i4++;
        }
        return jArr;
    }

    public String[] l() {
        return this.f14299g;
    }

    public boolean m(long j2) {
        long j4 = this.f14296d;
        return (j4 == -9223372036854775807L && this.f14297e == -9223372036854775807L) || (j4 <= j2 && this.f14297e == -9223372036854775807L) || ((j4 == -9223372036854775807L && j2 < this.f14297e) || (j4 <= j2 && j2 < this.f14297e));
    }
}
