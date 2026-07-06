package androidx.media3.extractor.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import y0.b0;
import y0.n0;

/* loaded from: classes.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final long f7565b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7566c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f7567d;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PrivateCommand createFromParcel(Parcel parcel) {
            return new PrivateCommand(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PrivateCommand[] newArray(int i4) {
            return new PrivateCommand[i4];
        }
    }

    private PrivateCommand(long j2, byte[] bArr, long j4) {
        this.f7565b = j4;
        this.f7566c = j2;
        this.f7567d = bArr;
    }

    private PrivateCommand(Parcel parcel) {
        this.f7565b = parcel.readLong();
        this.f7566c = parcel.readLong();
        this.f7567d = (byte[]) n0.h(parcel.createByteArray());
    }

    /* synthetic */ PrivateCommand(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static PrivateCommand a(b0 b0Var, int i4, long j2) {
        long J = b0Var.J();
        int i5 = i4 - 4;
        byte[] bArr = new byte[i5];
        b0Var.l(bArr, 0, i5);
        return new PrivateCommand(J, bArr, j2);
    }

    @Override // androidx.media3.extractor.metadata.scte35.SpliceCommand
    public String toString() {
        return "SCTE-35 PrivateCommand { ptsAdjustment=" + this.f7565b + ", identifier= " + this.f7566c + " }";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeLong(this.f7565b);
        parcel.writeLong(this.f7566c);
        parcel.writeByteArray(this.f7567d);
    }
}
