package androidx.activity.result;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;

@SuppressLint({"\u0002"})
/* loaded from: classes.dex */
public final class ActivityResult implements Parcelable {

    /* renamed from: b, reason: collision with root package name */
    private final int f2020b;

    /* renamed from: c, reason: collision with root package name */
    private final Intent f2021c;

    /* renamed from: d, reason: collision with root package name */
    public static final b f2019d = new b(null);
    public static final Parcelable.Creator<ActivityResult> CREATOR = new a();

    /* loaded from: classes.dex */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityResult createFromParcel(Parcel parcel) {
            p.i(parcel, "parcel");
            return new ActivityResult(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActivityResult[] newArray(int i4) {
            return new ActivityResult[i4];
        }
    }

    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(i iVar) {
            this();
        }

        public final String a(int i4) {
            return i4 != -1 ? i4 != 0 ? String.valueOf(i4) : "RESULT_CANCELED" : "RESULT_OK";
        }
    }

    public ActivityResult(int i4, Intent intent) {
        this.f2020b = i4;
        this.f2021c = intent;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActivityResult(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
        p.i(parcel, "parcel");
    }

    public final Intent c() {
        return this.f2021c;
    }

    public final int d() {
        return this.f2020b;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "ActivityResult{resultCode=" + f2019d.a(this.f2020b) + ", data=" + this.f2021c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        p.i(parcel, "dest");
        parcel.writeInt(this.f2020b);
        parcel.writeInt(this.f2021c == null ? 0 : 1);
        Intent intent = this.f2021c;
        if (intent != null) {
            intent.writeToParcel(parcel, i4);
        }
    }
}
