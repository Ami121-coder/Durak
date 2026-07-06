package h1;

import android.net.Uri;
import androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import y0.n0;

/* loaded from: classes.dex */
public class c implements m1.b {
    public final long a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9314b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9315c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f9316d;

    /* renamed from: e, reason: collision with root package name */
    public final long f9317e;

    /* renamed from: f, reason: collision with root package name */
    public final long f9318f;

    /* renamed from: g, reason: collision with root package name */
    public final long f9319g;

    /* renamed from: h, reason: collision with root package name */
    public final long f9320h;

    /* renamed from: i, reason: collision with root package name */
    public final o f9321i;

    /* renamed from: j, reason: collision with root package name */
    public final l f9322j;

    /* renamed from: k, reason: collision with root package name */
    public final Uri f9323k;

    /* renamed from: l, reason: collision with root package name */
    public final h f9324l;

    /* renamed from: m, reason: collision with root package name */
    private final List f9325m;

    public c(long j2, long j4, long j5, boolean z4, long j6, long j7, long j8, long j9, h hVar, o oVar, l lVar, Uri uri, List list) {
        this.a = j2;
        this.f9314b = j4;
        this.f9315c = j5;
        this.f9316d = z4;
        this.f9317e = j6;
        this.f9318f = j7;
        this.f9319g = j8;
        this.f9320h = j9;
        this.f9324l = hVar;
        this.f9321i = oVar;
        this.f9323k = uri;
        this.f9322j = lVar;
        this.f9325m = list == null ? Collections.emptyList() : list;
    }

    private static ArrayList c(List list, LinkedList linkedList) {
        StreamKey streamKey = (StreamKey) linkedList.poll();
        int i4 = streamKey.f5692b;
        ArrayList arrayList = new ArrayList();
        do {
            int i5 = streamKey.f5693c;
            a aVar = (a) list.get(i5);
            List list2 = aVar.f9307c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add((j) list2.get(streamKey.f5694d));
                streamKey = (StreamKey) linkedList.poll();
                if (streamKey.f5692b != i4) {
                    break;
                }
            } while (streamKey.f5693c == i5);
            arrayList.add(new a(aVar.a, aVar.f9306b, arrayList2, aVar.f9308d, aVar.f9309e, aVar.f9310f));
        } while (streamKey.f5692b == i4);
        linkedList.addFirst(streamKey);
        return arrayList;
    }

    @Override // m1.b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final c a(List list) {
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= e()) {
                break;
            }
            if (((StreamKey) linkedList.peek()).f5692b != i4) {
                long f4 = f(i4);
                if (f4 != -9223372036854775807L) {
                    j2 += f4;
                }
            } else {
                g d3 = d(i4);
                arrayList.add(new g(d3.a, d3.f9344b - j2, c(d3.f9345c, linkedList), d3.f9346d));
            }
            i4++;
        }
        long j4 = this.f9314b;
        return new c(this.a, j4 != -9223372036854775807L ? j4 - j2 : -9223372036854775807L, this.f9315c, this.f9316d, this.f9317e, this.f9318f, this.f9319g, this.f9320h, this.f9324l, this.f9321i, this.f9322j, this.f9323k, arrayList);
    }

    public final g d(int i4) {
        return (g) this.f9325m.get(i4);
    }

    public final int e() {
        return this.f9325m.size();
    }

    public final long f(int i4) {
        long j2;
        long j4;
        if (i4 == this.f9325m.size() - 1) {
            j2 = this.f9314b;
            if (j2 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            j4 = ((g) this.f9325m.get(i4)).f9344b;
        } else {
            j2 = ((g) this.f9325m.get(i4 + 1)).f9344b;
            j4 = ((g) this.f9325m.get(i4)).f9344b;
        }
        return j2 - j4;
    }

    public final long g(int i4) {
        return n0.G0(f(i4));
    }
}
