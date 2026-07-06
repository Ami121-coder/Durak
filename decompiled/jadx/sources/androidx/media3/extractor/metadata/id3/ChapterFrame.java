package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import y0.n0;

/* loaded from: classes.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new a();

    /* renamed from: c, reason: collision with root package name */
    public final String f7519c;

    /* renamed from: d, reason: collision with root package name */
    public final int f7520d;

    /* renamed from: e, reason: collision with root package name */
    public final int f7521e;

    /* renamed from: f, reason: collision with root package name */
    public final long f7522f;

    /* renamed from: g, reason: collision with root package name */
    public final long f7523g;

    /* renamed from: h, reason: collision with root package name */
    private final Id3Frame[] f7524h;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChapterFrame createFromParcel(Parcel parcel) {
            return new ChapterFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChapterFrame[] newArray(int i4) {
            return new ChapterFrame[i4];
        }
    }

    ChapterFrame(Parcel parcel) {
        super("CHAP");
        this.f7519c = (String) n0.h(parcel.readString());
        this.f7520d = parcel.readInt();
        this.f7521e = parcel.readInt();
        this.f7522f = parcel.readLong();
        this.f7523g = parcel.readLong();
        int readInt = parcel.readInt();
        this.f7524h = new Id3Frame[readInt];
        for (int i4 = 0; i4 < readInt; i4++) {
            this.f7524h[i4] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public ChapterFrame(String str, int i4, int i5, long j2, long j4, Id3Frame[] id3FrameArr) {
        super("CHAP");
        this.f7519c = str;
        this.f7520d = i4;
        this.f7521e = i5;
        this.f7522f = j2;
        this.f7523g = j4;
        this.f7524h = id3FrameArr;
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterFrame.class != obj.getClass()) {
            return false;
        }
        ChapterFrame chapterFrame = (ChapterFrame) obj;
        return this.f7520d == chapterFrame.f7520d && this.f7521e == chapterFrame.f7521e && this.f7522f == chapterFrame.f7522f && this.f7523g == chapterFrame.f7523g && n0.c(this.f7519c, chapterFrame.f7519c) && Arrays.equals(this.f7524h, chapterFrame.f7524h);
    }

    public int hashCode() {
        int i4 = (((((((527 + this.f7520d) * 31) + this.f7521e) * 31) + ((int) this.f7522f)) * 31) + ((int) this.f7523g)) * 31;
        String str = this.f7519c;
        return i4 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f7519c);
        parcel.writeInt(this.f7520d);
        parcel.writeInt(this.f7521e);
        parcel.writeLong(this.f7522f);
        parcel.writeLong(this.f7523g);
        parcel.writeInt(this.f7524h.length);
        for (Id3Frame id3Frame : this.f7524h) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
