package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.b;
import com.google.common.primitives.Longs;
import v0.t;

/* loaded from: classes.dex */
public final class Mp4TimestampData implements Metadata.Entry {
    public static final Parcelable.Creator<Mp4TimestampData> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final long f5909b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5910c;

    /* renamed from: d, reason: collision with root package name */
    public final long f5911d;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Mp4TimestampData createFromParcel(Parcel parcel) {
            return new Mp4TimestampData(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Mp4TimestampData[] newArray(int i4) {
            return new Mp4TimestampData[i4];
        }
    }

    public Mp4TimestampData(long j2, long j4, long j5) {
        this.f5909b = j2;
        this.f5910c = j4;
        this.f5911d = j5;
    }

    private Mp4TimestampData(Parcel parcel) {
        this.f5909b = parcel.readLong();
        this.f5910c = parcel.readLong();
        this.f5911d = parcel.readLong();
    }

    /* synthetic */ Mp4TimestampData(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Mp4TimestampData)) {
            return false;
        }
        Mp4TimestampData mp4TimestampData = (Mp4TimestampData) obj;
        return this.f5909b == mp4TimestampData.f5909b && this.f5910c == mp4TimestampData.f5910c && this.f5911d == mp4TimestampData.f5911d;
    }

    public int hashCode() {
        return ((((527 + Longs.hashCode(this.f5909b)) * 31) + Longs.hashCode(this.f5910c)) * 31) + Longs.hashCode(this.f5911d);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ androidx.media3.common.a q() {
        return t.b(this);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ void s(b.C0047b c0047b) {
        t.c(this, c0047b);
    }

    @Override // androidx.media3.common.Metadata.Entry
    public /* synthetic */ byte[] t() {
        return t.a(this);
    }

    public String toString() {
        return "Mp4Timestamp: creation time=" + this.f5909b + ", modification time=" + this.f5910c + ", timescale=" + this.f5911d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeLong(this.f5909b);
        parcel.writeLong(this.f5910c);
        parcel.writeLong(this.f5911d);
    }
}
