package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import y0.n0;

/* loaded from: classes.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new a();

    /* renamed from: e, reason: collision with root package name */
    private static final String f5689e = n0.t0(0);

    /* renamed from: f, reason: collision with root package name */
    private static final String f5690f = n0.t0(1);

    /* renamed from: g, reason: collision with root package name */
    private static final String f5691g = n0.t0(2);

    /* renamed from: b, reason: collision with root package name */
    public final int f5692b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5693c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5694d;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StreamKey createFromParcel(Parcel parcel) {
            return new StreamKey(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public StreamKey[] newArray(int i4) {
            return new StreamKey[i4];
        }
    }

    public StreamKey(int i4, int i5, int i6) {
        this.f5692b = i4;
        this.f5693c = i5;
        this.f5694d = i6;
    }

    StreamKey(Parcel parcel) {
        this.f5692b = parcel.readInt();
        this.f5693c = parcel.readInt();
        this.f5694d = parcel.readInt();
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(StreamKey streamKey) {
        int i4 = this.f5692b - streamKey.f5692b;
        if (i4 != 0) {
            return i4;
        }
        int i5 = this.f5693c - streamKey.f5693c;
        return i5 == 0 ? this.f5694d - streamKey.f5694d : i5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StreamKey.class != obj.getClass()) {
            return false;
        }
        StreamKey streamKey = (StreamKey) obj;
        return this.f5692b == streamKey.f5692b && this.f5693c == streamKey.f5693c && this.f5694d == streamKey.f5694d;
    }

    public int hashCode() {
        return (((this.f5692b * 31) + this.f5693c) * 31) + this.f5694d;
    }

    public String toString() {
        return this.f5692b + "." + this.f5693c + "." + this.f5694d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f5692b);
        parcel.writeInt(this.f5693c);
        parcel.writeInt(this.f5694d);
    }
}
