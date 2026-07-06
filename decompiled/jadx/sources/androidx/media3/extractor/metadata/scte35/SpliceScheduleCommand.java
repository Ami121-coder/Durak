package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import y0.b0;

/* loaded from: classes.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final List f7583b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand createFromParcel(Parcel parcel) {
            return new SpliceScheduleCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SpliceScheduleCommand[] newArray(int i4) {
            return new SpliceScheduleCommand[i4];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        public final int a;

        /* renamed from: b, reason: collision with root package name */
        public final long f7584b;

        private b(int i4, long j2) {
            this.a = i4;
            this.f7584b = j2;
        }

        /* synthetic */ b(int i4, long j2, a aVar) {
            this(i4, j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static b c(Parcel parcel) {
            return new b(parcel.readInt(), parcel.readLong());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(Parcel parcel) {
            parcel.writeInt(this.a);
            parcel.writeLong(this.f7584b);
        }
    }

    /* loaded from: classes.dex */
    public static final class c {
        public final long a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f7585b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f7586c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f7587d;

        /* renamed from: e, reason: collision with root package name */
        public final long f7588e;

        /* renamed from: f, reason: collision with root package name */
        public final List f7589f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f7590g;

        /* renamed from: h, reason: collision with root package name */
        public final long f7591h;

        /* renamed from: i, reason: collision with root package name */
        public final int f7592i;

        /* renamed from: j, reason: collision with root package name */
        public final int f7593j;

        /* renamed from: k, reason: collision with root package name */
        public final int f7594k;

        private c(long j2, boolean z4, boolean z5, boolean z6, List list, long j4, boolean z7, long j5, int i4, int i5, int i6) {
            this.a = j2;
            this.f7585b = z4;
            this.f7586c = z5;
            this.f7587d = z6;
            this.f7589f = Collections.unmodifiableList(list);
            this.f7588e = j4;
            this.f7590g = z7;
            this.f7591h = j5;
            this.f7592i = i4;
            this.f7593j = i5;
            this.f7594k = i6;
        }

        private c(Parcel parcel) {
            this.a = parcel.readLong();
            this.f7585b = parcel.readByte() == 1;
            this.f7586c = parcel.readByte() == 1;
            this.f7587d = parcel.readByte() == 1;
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i4 = 0; i4 < readInt; i4++) {
                arrayList.add(b.c(parcel));
            }
            this.f7589f = Collections.unmodifiableList(arrayList);
            this.f7588e = parcel.readLong();
            this.f7590g = parcel.readByte() == 1;
            this.f7591h = parcel.readLong();
            this.f7592i = parcel.readInt();
            this.f7593j = parcel.readInt();
            this.f7594k = parcel.readInt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c d(Parcel parcel) {
            return new c(parcel);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static c e(b0 b0Var) {
            ArrayList arrayList;
            boolean z4;
            long j2;
            boolean z5;
            long j4;
            int i4;
            int i5;
            int i6;
            boolean z6;
            boolean z7;
            long j5;
            long J = b0Var.J();
            boolean z8 = (b0Var.H() & 128) != 0;
            ArrayList arrayList2 = new ArrayList();
            if (z8) {
                arrayList = arrayList2;
                z4 = false;
                j2 = -9223372036854775807L;
                z5 = false;
                j4 = -9223372036854775807L;
                i4 = 0;
                i5 = 0;
                i6 = 0;
                z6 = false;
            } else {
                int H = b0Var.H();
                boolean z9 = (H & 128) != 0;
                boolean z10 = (H & 64) != 0;
                boolean z11 = (H & 32) != 0;
                long J2 = z10 ? b0Var.J() : -9223372036854775807L;
                if (!z10) {
                    int H2 = b0Var.H();
                    ArrayList arrayList3 = new ArrayList(H2);
                    for (int i7 = 0; i7 < H2; i7++) {
                        arrayList3.add(new b(b0Var.H(), b0Var.J(), null));
                    }
                    arrayList2 = arrayList3;
                }
                if (z11) {
                    long H3 = b0Var.H();
                    boolean z12 = (128 & H3) != 0;
                    j5 = ((((H3 & 1) << 32) | b0Var.J()) * 1000) / 90;
                    z7 = z12;
                } else {
                    z7 = false;
                    j5 = -9223372036854775807L;
                }
                int N = b0Var.N();
                int H4 = b0Var.H();
                z6 = z10;
                i6 = b0Var.H();
                j4 = j5;
                arrayList = arrayList2;
                long j6 = J2;
                i4 = N;
                i5 = H4;
                j2 = j6;
                boolean z13 = z9;
                z5 = z7;
                z4 = z13;
            }
            return new c(J, z8, z4, z6, arrayList, j2, z5, j4, i4, i5, i6);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(Parcel parcel) {
            parcel.writeLong(this.a);
            parcel.writeByte(this.f7585b ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f7586c ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f7587d ? (byte) 1 : (byte) 0);
            int size = this.f7589f.size();
            parcel.writeInt(size);
            for (int i4 = 0; i4 < size; i4++) {
                ((b) this.f7589f.get(i4)).d(parcel);
            }
            parcel.writeLong(this.f7588e);
            parcel.writeByte(this.f7590g ? (byte) 1 : (byte) 0);
            parcel.writeLong(this.f7591h);
            parcel.writeInt(this.f7592i);
            parcel.writeInt(this.f7593j);
            parcel.writeInt(this.f7594k);
        }
    }

    private SpliceScheduleCommand(Parcel parcel) {
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i4 = 0; i4 < readInt; i4++) {
            arrayList.add(c.d(parcel));
        }
        this.f7583b = Collections.unmodifiableList(arrayList);
    }

    /* synthetic */ SpliceScheduleCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    private SpliceScheduleCommand(List list) {
        this.f7583b = Collections.unmodifiableList(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SpliceScheduleCommand a(b0 b0Var) {
        int H = b0Var.H();
        ArrayList arrayList = new ArrayList(H);
        for (int i4 = 0; i4 < H; i4++) {
            arrayList.add(c.e(b0Var));
        }
        return new SpliceScheduleCommand(arrayList);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        int size = this.f7583b.size();
        parcel.writeInt(size);
        for (int i5 = 0; i5 < size; i5++) {
            ((c) this.f7583b.get(i5)).f(parcel);
        }
    }
}
