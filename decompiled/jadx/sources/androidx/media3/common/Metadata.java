package androidx.media3.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.b;
import com.google.common.primitives.Longs;
import java.util.Arrays;
import java.util.List;
import y0.n0;

/* loaded from: classes.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    private final Entry[] f5681b;

    /* renamed from: c, reason: collision with root package name */
    public final long f5682c;

    /* loaded from: classes.dex */
    public interface Entry extends Parcelable {
        androidx.media3.common.a q();

        void s(b.C0047b c0047b);

        byte[] t();
    }

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Metadata[] newArray(int i4) {
            return new Metadata[i4];
        }
    }

    public Metadata(long j2, List list) {
        this(j2, (Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(long j2, Entry... entryArr) {
        this.f5682c = j2;
        this.f5681b = entryArr;
    }

    Metadata(Parcel parcel) {
        this.f5681b = new Entry[parcel.readInt()];
        int i4 = 0;
        while (true) {
            Entry[] entryArr = this.f5681b;
            if (i4 >= entryArr.length) {
                this.f5682c = parcel.readLong();
                return;
            } else {
                entryArr[i4] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
                i4++;
            }
        }
    }

    public Metadata(List list) {
        this((Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(Entry... entryArr) {
        this(-9223372036854775807L, entryArr);
    }

    public Metadata a(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata(this.f5682c, (Entry[]) n0.J0(this.f5681b, entryArr));
    }

    public Metadata b(Metadata metadata) {
        return metadata == null ? this : a(metadata.f5681b);
    }

    public Metadata c(long j2) {
        return this.f5682c == j2 ? this : new Metadata(j2, this.f5681b);
    }

    public Entry d(int i4) {
        return this.f5681b[i4];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int e() {
        return this.f5681b.length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        Metadata metadata = (Metadata) obj;
        return Arrays.equals(this.f5681b, metadata.f5681b) && this.f5682c == metadata.f5682c;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.f5681b) * 31) + Longs.hashCode(this.f5682c);
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("entries=");
        sb.append(Arrays.toString(this.f5681b));
        if (this.f5682c == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + this.f5682c;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeInt(this.f5681b.length);
        for (Entry entry : this.f5681b) {
            parcel.writeParcelable(entry, 0);
        }
        parcel.writeLong(this.f5682c);
    }
}
