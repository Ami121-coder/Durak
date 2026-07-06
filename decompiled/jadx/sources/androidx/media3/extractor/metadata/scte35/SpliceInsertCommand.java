package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import y0.b0;
import y0.g0;

/* loaded from: classes.dex */
public final class SpliceInsertCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceInsertCommand> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final long f7568b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f7569c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7570d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f7571e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f7572f;

    /* renamed from: g, reason: collision with root package name */
    public final long f7573g;

    /* renamed from: h, reason: collision with root package name */
    public final long f7574h;

    /* renamed from: i, reason: collision with root package name */
    public final List f7575i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f7576j;

    /* renamed from: k, reason: collision with root package name */
    public final long f7577k;

    /* renamed from: l, reason: collision with root package name */
    public final int f7578l;

    /* renamed from: m, reason: collision with root package name */
    public final int f7579m;

    /* renamed from: n, reason: collision with root package name */
    public final int f7580n;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand createFromParcel(Parcel parcel) {
            return new SpliceInsertCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceInsertCommand[] newArray(int i4) {
            return new SpliceInsertCommand[i4];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final long f7581b;

        /* renamed from: c, reason: collision with root package name */
        public final long f7582c;

        private b(int i4, long j2, long j4) {
            this.a = i4;
            this.f7581b = j2;
            this.f7582c = j4;
        }

        /* synthetic */ b(int i4, long j2, long j4, a aVar) {
            this(i4, j2, j4);
        }

        public static b a(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong(), parcel.readLong());
        }

        public void b(Parcel parcel) {
            parcel.writeInt(this.a);
            parcel.writeLong(this.f7581b);
            parcel.writeLong(this.f7582c);
        }
    }

    private SpliceInsertCommand(long j2, boolean z4, boolean z5, boolean z6, boolean z7, long j4, long j5, List list, boolean z8, long j6, int i4, int i5, int i6) {
        this.f7568b = j2;
        this.f7569c = z4;
        this.f7570d = z5;
        this.f7571e = z6;
        this.f7572f = z7;
        this.f7573g = j4;
        this.f7574h = j5;
        this.f7575i = Collections.unmodifiableList(list);
        this.f7576j = z8;
        this.f7577k = j6;
        this.f7578l = i4;
        this.f7579m = i5;
        this.f7580n = i6;
    }

    private SpliceInsertCommand(Parcel parcel) {
        this.f7568b = parcel.readLong();
        this.f7569c = parcel.readByte() == 1;
        this.f7570d = parcel.readByte() == 1;
        this.f7571e = parcel.readByte() == 1;
        this.f7572f = parcel.readByte() == 1;
        this.f7573g = parcel.readLong();
        this.f7574h = parcel.readLong();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i4 = 0; i4 < readInt; i4++) {
            arrayList.add(b.a(parcel));
        }
        this.f7575i = Collections.unmodifiableList(arrayList);
        this.f7576j = parcel.readByte() == 1;
        this.f7577k = parcel.readLong();
        this.f7578l = parcel.readInt();
        this.f7579m = parcel.readInt();
        this.f7580n = parcel.readInt();
    }

    /* synthetic */ SpliceInsertCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SpliceInsertCommand a(b0 b0Var, long j2, g0 g0Var) {
        List list;
        boolean z4;
        boolean z5;
        long j4;
        boolean z6;
        long j5;
        int i4;
        int i5;
        int i6;
        boolean z7;
        boolean z8;
        long j6;
        long J = b0Var.J();
        boolean z9 = (b0Var.H() & 128) != 0;
        List emptyList = Collections.emptyList();
        if (z9) {
            list = emptyList;
            z4 = false;
            z5 = false;
            j4 = -9223372036854775807L;
            z6 = false;
            j5 = -9223372036854775807L;
            i4 = 0;
            i5 = 0;
            i6 = 0;
            z7 = false;
        } else {
            int H = b0Var.H();
            boolean z10 = (H & 128) != 0;
            boolean z11 = (H & 64) != 0;
            boolean z12 = (H & 32) != 0;
            boolean z13 = (H & 16) != 0;
            long b2 = (!z11 || z13) ? -9223372036854775807L : TimeSignalCommand.b(b0Var, j2);
            if (!z11) {
                int H2 = b0Var.H();
                ArrayList arrayList = new ArrayList(H2);
                for (int i7 = 0; i7 < H2; i7++) {
                    int H3 = b0Var.H();
                    long b5 = !z13 ? TimeSignalCommand.b(b0Var, j2) : -9223372036854775807L;
                    arrayList.add(new b(H3, b5, g0Var.b(b5), null));
                }
                emptyList = arrayList;
            }
            if (z12) {
                long H4 = b0Var.H();
                boolean z14 = (128 & H4) != 0;
                j6 = ((((H4 & 1) << 32) | b0Var.J()) * 1000) / 90;
                z8 = z14;
            } else {
                z8 = false;
                j6 = -9223372036854775807L;
            }
            i4 = b0Var.N();
            z7 = z11;
            i5 = b0Var.H();
            i6 = b0Var.H();
            list = emptyList;
            long j7 = b2;
            z6 = z8;
            j5 = j6;
            z5 = z13;
            z4 = z10;
            j4 = j7;
        }
        return new SpliceInsertCommand(J, z9, z4, z7, z5, j4, g0Var.b(j4), list, z6, j5, i4, i5, i6);
    }

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 SpliceInsertCommand { programSplicePts=" + this.f7573g + ", programSplicePlaybackPositionUs= " + this.f7574h + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeLong(this.f7568b);
        parcel.writeByte(this.f7569c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7570d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7571e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7572f ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f7573g);
        parcel.writeLong(this.f7574h);
        int size = this.f7575i.size();
        parcel.writeInt(size);
        for (int i5 = 0; i5 < size; i5++) {
            ((b) this.f7575i.get(i5)).b(parcel);
        }
        parcel.writeByte(this.f7576j ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f7577k);
        parcel.writeInt(this.f7578l);
        parcel.writeInt(this.f7579m);
        parcel.writeInt(this.f7580n);
    }
}
