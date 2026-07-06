package androidx.media3.extractor.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.b;
import com.google.common.primitives.Longs;
import v0.t;

/* loaded from: classes.dex */
public final class MotionPhotoMetadata implements Metadata.Entry {
    public static final Parcelable.Creator<MotionPhotoMetadata> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final long f7553b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7554c;

    /* renamed from: d, reason: collision with root package name */
    public final long f7555d;

    /* renamed from: e, reason: collision with root package name */
    public final long f7556e;

    /* renamed from: f, reason: collision with root package name */
    public final long f7557f;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata createFromParcel(Parcel parcel) {
            return new MotionPhotoMetadata(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MotionPhotoMetadata[] newArray(int i4) {
            return new MotionPhotoMetadata[i4];
        }
    }

    public MotionPhotoMetadata(long j2, long j4, long j5, long j6, long j7) {
        this.f7553b = j2;
        this.f7554c = j4;
        this.f7555d = j5;
        this.f7556e = j6;
        this.f7557f = j7;
    }

    private MotionPhotoMetadata(Parcel parcel) {
        this.f7553b = parcel.readLong();
        this.f7554c = parcel.readLong();
        this.f7555d = parcel.readLong();
        this.f7556e = parcel.readLong();
        this.f7557f = parcel.readLong();
    }

    /* synthetic */ MotionPhotoMetadata(Parcel parcel, a aVar) {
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
        if (obj == null || MotionPhotoMetadata.class != obj.getClass()) {
            return false;
        }
        MotionPhotoMetadata motionPhotoMetadata = (MotionPhotoMetadata) obj;
        return this.f7553b == motionPhotoMetadata.f7553b && this.f7554c == motionPhotoMetadata.f7554c && this.f7555d == motionPhotoMetadata.f7555d && this.f7556e == motionPhotoMetadata.f7556e && this.f7557f == motionPhotoMetadata.f7557f;
    }

    public int hashCode() {
        return ((((((((527 + Longs.hashCode(this.f7553b)) * 31) + Longs.hashCode(this.f7554c)) * 31) + Longs.hashCode(this.f7555d)) * 31) + Longs.hashCode(this.f7556e)) * 31) + Longs.hashCode(this.f7557f);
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
        return "Motion photo metadata: photoStartPosition=" + this.f7553b + ", photoSize=" + this.f7554c + ", photoPresentationTimestampUs=" + this.f7555d + ", videoStartPosition=" + this.f7556e + ", videoSize=" + this.f7557f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeLong(this.f7553b);
        parcel.writeLong(this.f7554c);
        parcel.writeLong(this.f7555d);
        parcel.writeLong(this.f7556e);
        parcel.writeLong(this.f7557f);
    }
}
