package androidx.media3.exoplayer.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.StreamKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import y0.n0;

/* loaded from: classes.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    public final String f6728b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f6729c;

    /* renamed from: d, reason: collision with root package name */
    public final String f6730d;

    /* renamed from: e, reason: collision with root package name */
    public final List f6731e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f6732f;

    /* renamed from: g, reason: collision with root package name */
    public final String f6733g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f6734h;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DownloadRequest createFromParcel(Parcel parcel) {
            return new DownloadRequest(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DownloadRequest[] newArray(int i4) {
            return new DownloadRequest[i4];
        }
    }

    DownloadRequest(Parcel parcel) {
        this.f6728b = (String) n0.h(parcel.readString());
        this.f6729c = Uri.parse((String) n0.h(parcel.readString()));
        this.f6730d = parcel.readString();
        int readInt = parcel.readInt();
        ArrayList arrayList = new ArrayList(readInt);
        for (int i4 = 0; i4 < readInt; i4++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f6731e = Collections.unmodifiableList(arrayList);
        this.f6732f = parcel.createByteArray();
        this.f6733g = parcel.readString();
        this.f6734h = (byte[]) n0.h(parcel.createByteArray());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.f6728b.equals(downloadRequest.f6728b) && this.f6729c.equals(downloadRequest.f6729c) && n0.c(this.f6730d, downloadRequest.f6730d) && this.f6731e.equals(downloadRequest.f6731e) && Arrays.equals(this.f6732f, downloadRequest.f6732f) && n0.c(this.f6733g, downloadRequest.f6733g) && Arrays.equals(this.f6734h, downloadRequest.f6734h);
    }

    public final int hashCode() {
        int hashCode = ((this.f6728b.hashCode() * 961) + this.f6729c.hashCode()) * 31;
        String str = this.f6730d;
        int hashCode2 = (((((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f6731e.hashCode()) * 31) + Arrays.hashCode(this.f6732f)) * 31;
        String str2 = this.f6733g;
        return ((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f6734h);
    }

    public String toString() {
        return this.f6730d + ":" + this.f6728b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f6728b);
        parcel.writeString(this.f6729c.toString());
        parcel.writeString(this.f6730d);
        parcel.writeInt(this.f6731e.size());
        for (int i5 = 0; i5 < this.f6731e.size(); i5++) {
            parcel.writeParcelable((Parcelable) this.f6731e.get(i5), 0);
        }
        parcel.writeByteArray(this.f6732f);
        parcel.writeString(this.f6733g);
        parcel.writeByteArray(this.f6734h);
    }
}
