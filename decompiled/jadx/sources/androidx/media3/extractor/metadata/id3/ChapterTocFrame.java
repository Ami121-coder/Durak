package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import y0.n0;

/* loaded from: classes.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new a();

    /* renamed from: c, reason: collision with root package name */
    public final String f7525c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7526d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f7527e;

    /* renamed from: f, reason: collision with root package name */
    public final String[] f7528f;

    /* renamed from: g, reason: collision with root package name */
    private final Id3Frame[] f7529g;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ChapterTocFrame createFromParcel(Parcel parcel) {
            return new ChapterTocFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ChapterTocFrame[] newArray(int i4) {
            return new ChapterTocFrame[i4];
        }
    }

    ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        this.f7525c = (String) n0.h(parcel.readString());
        this.f7526d = parcel.readByte() != 0;
        this.f7527e = parcel.readByte() != 0;
        this.f7528f = (String[]) n0.h(parcel.createStringArray());
        int readInt = parcel.readInt();
        this.f7529g = new Id3Frame[readInt];
        for (int i4 = 0; i4 < readInt; i4++) {
            this.f7529g[i4] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }

    public ChapterTocFrame(String str, boolean z4, boolean z5, String[] strArr, Id3Frame[] id3FrameArr) {
        super("CTOC");
        this.f7525c = str;
        this.f7526d = z4;
        this.f7527e = z5;
        this.f7528f = strArr;
        this.f7529g = id3FrameArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f7526d == chapterTocFrame.f7526d && this.f7527e == chapterTocFrame.f7527e && n0.c(this.f7525c, chapterTocFrame.f7525c) && Arrays.equals(this.f7528f, chapterTocFrame.f7528f) && Arrays.equals(this.f7529g, chapterTocFrame.f7529g);
    }

    public int hashCode() {
        int i4 = (((527 + (this.f7526d ? 1 : 0)) * 31) + (this.f7527e ? 1 : 0)) * 31;
        String str = this.f7525c;
        return i4 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f7525c);
        parcel.writeByte(this.f7526d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f7527e ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f7528f);
        parcel.writeInt(this.f7529g.length);
        for (Id3Frame id3Frame : this.f7529g) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }
}
