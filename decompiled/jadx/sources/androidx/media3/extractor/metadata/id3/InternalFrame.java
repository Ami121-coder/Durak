package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import y0.n0;

/* loaded from: classes.dex */
public final class InternalFrame extends Id3Frame {
    public static final Parcelable.Creator<InternalFrame> CREATOR = new a();

    /* renamed from: c, reason: collision with root package name */
    public final String f7538c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7539d;

    /* renamed from: e, reason: collision with root package name */
    public final String f7540e;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InternalFrame createFromParcel(Parcel parcel) {
            return new InternalFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InternalFrame[] newArray(int i4) {
            return new InternalFrame[i4];
        }
    }

    InternalFrame(Parcel parcel) {
        super("----");
        this.f7538c = (String) n0.h(parcel.readString());
        this.f7539d = (String) n0.h(parcel.readString());
        this.f7540e = (String) n0.h(parcel.readString());
    }

    public InternalFrame(String str, String str2, String str3) {
        super("----");
        this.f7538c = str;
        this.f7539d = str2;
        this.f7540e = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || InternalFrame.class != obj.getClass()) {
            return false;
        }
        InternalFrame internalFrame = (InternalFrame) obj;
        return n0.c(this.f7539d, internalFrame.f7539d) && n0.c(this.f7538c, internalFrame.f7538c) && n0.c(this.f7540e, internalFrame.f7540e);
    }

    public int hashCode() {
        String str = this.f7538c;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f7539d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f7540e;
        return hashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f7537b + ": domain=" + this.f7538c + ", description=" + this.f7539d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f7537b);
        parcel.writeString(this.f7538c);
        parcel.writeString(this.f7540e);
    }
}
