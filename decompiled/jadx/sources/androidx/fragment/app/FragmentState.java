package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.Lifecycle;

/* JADX INFO: Access modifiers changed from: package-private */
@SuppressLint({"\u0002"})
/* loaded from: classes.dex */
public final class FragmentState implements Parcelable {
    public static final Parcelable.Creator<FragmentState> CREATOR = new a();

    /* renamed from: b, reason: collision with root package name */
    final String f5339b;

    /* renamed from: c, reason: collision with root package name */
    final String f5340c;

    /* renamed from: d, reason: collision with root package name */
    final boolean f5341d;

    /* renamed from: e, reason: collision with root package name */
    final int f5342e;

    /* renamed from: f, reason: collision with root package name */
    final int f5343f;

    /* renamed from: g, reason: collision with root package name */
    final String f5344g;

    /* renamed from: h, reason: collision with root package name */
    final boolean f5345h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f5346i;

    /* renamed from: j, reason: collision with root package name */
    final boolean f5347j;

    /* renamed from: k, reason: collision with root package name */
    final Bundle f5348k;

    /* renamed from: l, reason: collision with root package name */
    final boolean f5349l;

    /* renamed from: m, reason: collision with root package name */
    final int f5350m;

    /* renamed from: n, reason: collision with root package name */
    Bundle f5351n;

    /* loaded from: classes.dex */
    class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FragmentState createFromParcel(Parcel parcel) {
            return new FragmentState(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FragmentState[] newArray(int i4) {
            return new FragmentState[i4];
        }
    }

    FragmentState(Parcel parcel) {
        this.f5339b = parcel.readString();
        this.f5340c = parcel.readString();
        this.f5341d = parcel.readInt() != 0;
        this.f5342e = parcel.readInt();
        this.f5343f = parcel.readInt();
        this.f5344g = parcel.readString();
        this.f5345h = parcel.readInt() != 0;
        this.f5346i = parcel.readInt() != 0;
        this.f5347j = parcel.readInt() != 0;
        this.f5348k = parcel.readBundle();
        this.f5349l = parcel.readInt() != 0;
        this.f5351n = parcel.readBundle();
        this.f5350m = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentState(Fragment fragment) {
        this.f5339b = fragment.getClass().getName();
        this.f5340c = fragment.mWho;
        this.f5341d = fragment.mFromLayout;
        this.f5342e = fragment.mFragmentId;
        this.f5343f = fragment.mContainerId;
        this.f5344g = fragment.mTag;
        this.f5345h = fragment.mRetainInstance;
        this.f5346i = fragment.mRemoving;
        this.f5347j = fragment.mDetached;
        this.f5348k = fragment.mArguments;
        this.f5349l = fragment.mHidden;
        this.f5350m = fragment.mMaxState.ordinal();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment a(k kVar, ClassLoader classLoader) {
        Fragment a3 = kVar.a(classLoader, this.f5339b);
        Bundle bundle = this.f5348k;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
        }
        a3.setArguments(this.f5348k);
        a3.mWho = this.f5340c;
        a3.mFromLayout = this.f5341d;
        a3.mRestored = true;
        a3.mFragmentId = this.f5342e;
        a3.mContainerId = this.f5343f;
        a3.mTag = this.f5344g;
        a3.mRetainInstance = this.f5345h;
        a3.mRemoving = this.f5346i;
        a3.mDetached = this.f5347j;
        a3.mHidden = this.f5349l;
        a3.mMaxState = Lifecycle.State.values()[this.f5350m];
        Bundle bundle2 = this.f5351n;
        if (bundle2 != null) {
            a3.mSavedFragmentState = bundle2;
        } else {
            a3.mSavedFragmentState = new Bundle();
        }
        return a3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentState{");
        sb.append(this.f5339b);
        sb.append(" (");
        sb.append(this.f5340c);
        sb.append(")}:");
        if (this.f5341d) {
            sb.append(" fromLayout");
        }
        if (this.f5343f != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f5343f));
        }
        String str = this.f5344g;
        if (str != null && !str.isEmpty()) {
            sb.append(" tag=");
            sb.append(this.f5344g);
        }
        if (this.f5345h) {
            sb.append(" retainInstance");
        }
        if (this.f5346i) {
            sb.append(" removing");
        }
        if (this.f5347j) {
            sb.append(" detached");
        }
        if (this.f5349l) {
            sb.append(" hidden");
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i4) {
        parcel.writeString(this.f5339b);
        parcel.writeString(this.f5340c);
        parcel.writeInt(this.f5341d ? 1 : 0);
        parcel.writeInt(this.f5342e);
        parcel.writeInt(this.f5343f);
        parcel.writeString(this.f5344g);
        parcel.writeInt(this.f5345h ? 1 : 0);
        parcel.writeInt(this.f5346i ? 1 : 0);
        parcel.writeInt(this.f5347j ? 1 : 0);
        parcel.writeBundle(this.f5348k);
        parcel.writeInt(this.f5349l ? 1 : 0);
        parcel.writeBundle(this.f5351n);
        parcel.writeInt(this.f5350m);
    }
}
