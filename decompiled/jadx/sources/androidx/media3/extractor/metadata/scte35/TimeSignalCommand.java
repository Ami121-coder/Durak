package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import y0.b0;
import y0.g0;

/* loaded from: classes.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final long f7595b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7596c;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand createFromParcel(Parcel parcel) {
            return new TimeSignalCommand(parcel.readLong(), parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeSignalCommand[] newArray(int i4) {
            return new TimeSignalCommand[i4];
        }
    }

    private TimeSignalCommand(long j2, long j4) {
        this.f7595b = j2;
        this.f7596c = j4;
    }

    /* synthetic */ TimeSignalCommand(long j2, long j4, a aVar) {
        this(j2, j4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static TimeSignalCommand a(b0 b0Var, long j2, g0 g0Var) {
        long b2 = b(b0Var, j2);
        return new TimeSignalCommand(b2, g0Var.b(b2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static long b(b0 b0Var, long j2) {
        long H = b0Var.H();
        if ((128 & H) != 0) {
            return 8589934591L & ((((H & 1) << 32) | b0Var.J()) + j2);
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 TimeSignalCommand { ptsTime=" + this.f7595b + ", playbackPositionUs= " + this.f7596c + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeLong(this.f7595b);
        parcel.writeLong(this.f7596c);
    }
}
