package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import y0.n0;

/* loaded from: classes.dex */
public final class MlltFrame extends Id3Frame {
    public static final Parcelable.Creator<MlltFrame> CREATOR = new a();

    /* renamed from: c, reason: collision with root package name */
    public final int f7541c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7542d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7543e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f7544f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f7545g;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MlltFrame createFromParcel(Parcel parcel) {
            return new MlltFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MlltFrame[] newArray(int i4) {
            return new MlltFrame[i4];
        }
    }

    public MlltFrame(int i4, int i5, int i6, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.f7541c = i4;
        this.f7542d = i5;
        this.f7543e = i6;
        this.f7544f = iArr;
        this.f7545g = iArr2;
    }

    MlltFrame(Parcel parcel) {
        super("MLLT");
        this.f7541c = parcel.readInt();
        this.f7542d = parcel.readInt();
        this.f7543e = parcel.readInt();
        this.f7544f = (int[]) n0.h(parcel.createIntArray());
        this.f7545g = (int[]) n0.h(parcel.createIntArray());
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MlltFrame.class != obj.getClass()) {
            return false;
        }
        MlltFrame mlltFrame = (MlltFrame) obj;
        return this.f7541c == mlltFrame.f7541c && this.f7542d == mlltFrame.f7542d && this.f7543e == mlltFrame.f7543e && Arrays.equals(this.f7544f, mlltFrame.f7544f) && Arrays.equals(this.f7545g, mlltFrame.f7545g);
    }

    public int hashCode() {
        return ((((((((527 + this.f7541c) * 31) + this.f7542d) * 31) + this.f7543e) * 31) + Arrays.hashCode(this.f7544f)) * 31) + Arrays.hashCode(this.f7545g);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f7541c);
        parcel.writeInt(this.f7542d);
        parcel.writeInt(this.f7543e);
        parcel.writeIntArray(this.f7544f);
        parcel.writeIntArray(this.f7545g);
    }
}
