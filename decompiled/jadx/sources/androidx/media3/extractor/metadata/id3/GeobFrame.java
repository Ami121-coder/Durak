package androidx.media3.extractor.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import y0.n0;

/* loaded from: classes.dex */
public final class GeobFrame extends Id3Frame {
    public static final Parcelable.Creator<GeobFrame> CREATOR = new a();

    /* renamed from: c, reason: collision with root package name */
    public final String f7533c;

    /* renamed from: d, reason: collision with root package name */
    public final String f7534d;

    /* renamed from: e, reason: collision with root package name */
    public final String f7535e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f7536f;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public GeobFrame createFromParcel(Parcel parcel) {
            return new GeobFrame(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public GeobFrame[] newArray(int i4) {
            return new GeobFrame[i4];
        }
    }

    GeobFrame(Parcel parcel) {
        super("GEOB");
        this.f7533c = (String) n0.h(parcel.readString());
        this.f7534d = (String) n0.h(parcel.readString());
        this.f7535e = (String) n0.h(parcel.readString());
        this.f7536f = (byte[]) n0.h(parcel.createByteArray());
    }

    public GeobFrame(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f7533c = str;
        this.f7534d = str2;
        this.f7535e = str3;
        this.f7536f = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || GeobFrame.class != obj.getClass()) {
            return false;
        }
        GeobFrame geobFrame = (GeobFrame) obj;
        return n0.c(this.f7533c, geobFrame.f7533c) && n0.c(this.f7534d, geobFrame.f7534d) && n0.c(this.f7535e, geobFrame.f7535e) && Arrays.equals(this.f7536f, geobFrame.f7536f);
    }

    public int hashCode() {
        String str = this.f7533c;
        int hashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f7534d;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f7535e;
        return ((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Arrays.hashCode(this.f7536f);
    }

    @Override // androidx.media3.extractor.metadata.id3.Id3Frame
    public String toString() {
        return this.f7537b + ": mimeType=" + this.f7533c + ", filename=" + this.f7534d + ", description=" + this.f7535e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f7533c);
        parcel.writeString(this.f7534d);
        parcel.writeString(this.f7535e);
        parcel.writeByteArray(this.f7536f);
    }
}
