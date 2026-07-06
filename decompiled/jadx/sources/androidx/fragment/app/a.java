package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.y;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class a extends y implements FragmentManager.k {

    /* renamed from: t, reason: collision with root package name */
    final FragmentManager f5383t;

    /* renamed from: u, reason: collision with root package name */
    boolean f5384u;

    /* renamed from: v, reason: collision with root package name */
    int f5385v;

    /* renamed from: w, reason: collision with root package name */
    boolean f5386w;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(FragmentManager fragmentManager) {
        super(fragmentManager.t0(), fragmentManager.v0() != null ? fragmentManager.v0().f().getClassLoader() : null);
        this.f5385v = -1;
        this.f5386w = false;
        this.f5383t = fragmentManager;
    }

    @Override // androidx.fragment.app.FragmentManager.k
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.I0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f5507i) {
            return true;
        }
        this.f5383t.i(this);
        return true;
    }

    @Override // androidx.fragment.app.y
    public int f() {
        return o(false);
    }

    @Override // androidx.fragment.app.y
    public int g() {
        return o(true);
    }

    @Override // androidx.fragment.app.y
    public void h() {
        j();
        this.f5383t.c0(this, false);
    }

    @Override // androidx.fragment.app.y
    public void i() {
        j();
        this.f5383t.c0(this, true);
    }

    @Override // androidx.fragment.app.y
    void k(int i4, Fragment fragment, String str, int i5) {
        super.k(i4, fragment, str, i5);
        fragment.mFragmentManager = this.f5383t;
    }

    @Override // androidx.fragment.app.y
    public y l(Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f5383t) {
            return super.l(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void n(int i4) {
        if (this.f5507i) {
            if (FragmentManager.I0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i4);
            }
            int size = this.f5501c.size();
            for (int i5 = 0; i5 < size; i5++) {
                y.a aVar = (y.a) this.f5501c.get(i5);
                Fragment fragment = aVar.f5518b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i4;
                    if (FragmentManager.I0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f5518b + " to " + aVar.f5518b.mBackStackNesting);
                    }
                }
            }
        }
    }

    int o(boolean z4) {
        if (this.f5384u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.I0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new d0("FragmentManager"));
            p("  ", printWriter);
            printWriter.close();
        }
        this.f5384u = true;
        if (this.f5507i) {
            this.f5385v = this.f5383t.m();
        } else {
            this.f5385v = -1;
        }
        this.f5383t.Z(this, z4);
        return this.f5385v;
    }

    public void p(String str, PrintWriter printWriter) {
        q(str, printWriter, true);
    }

    public void q(String str, PrintWriter printWriter, boolean z4) {
        String str2;
        if (z4) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f5509k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f5385v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f5384u);
            if (this.f5506h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f5506h));
            }
            if (this.f5502d != 0 || this.f5503e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5502d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5503e));
            }
            if (this.f5504f != 0 || this.f5505g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f5504f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f5505g));
            }
            if (this.f5510l != 0 || this.f5511m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5510l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f5511m);
            }
            if (this.f5512n != 0 || this.f5513o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f5512n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f5513o);
            }
        }
        if (this.f5501c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f5501c.size();
        for (int i4 = 0; i4 < size; i4++) {
            y.a aVar = (y.a) this.f5501c.get(i4);
            switch (aVar.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i4);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f5518b);
            if (z4) {
                if (aVar.f5520d != 0 || aVar.f5521e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f5520d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f5521e));
                }
                if (aVar.f5522f != 0 || aVar.f5523g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f5522f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f5523g));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        int size = this.f5501c.size();
        for (int i4 = 0; i4 < size; i4++) {
            y.a aVar = (y.a) this.f5501c.get(i4);
            Fragment fragment = aVar.f5518b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f5386w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f5506h);
                fragment.setSharedElementNames(this.f5514p, this.f5515q);
            }
            switch (aVar.a) {
                case 1:
                    fragment.setAnimations(aVar.f5520d, aVar.f5521e, aVar.f5522f, aVar.f5523g);
                    this.f5383t.p1(fragment, false);
                    this.f5383t.j(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.a);
                case 3:
                    fragment.setAnimations(aVar.f5520d, aVar.f5521e, aVar.f5522f, aVar.f5523g);
                    this.f5383t.h1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f5520d, aVar.f5521e, aVar.f5522f, aVar.f5523g);
                    this.f5383t.F0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f5520d, aVar.f5521e, aVar.f5522f, aVar.f5523g);
                    this.f5383t.p1(fragment, false);
                    this.f5383t.t1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f5520d, aVar.f5521e, aVar.f5522f, aVar.f5523g);
                    this.f5383t.x(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f5520d, aVar.f5521e, aVar.f5522f, aVar.f5523g);
                    this.f5383t.p1(fragment, false);
                    this.f5383t.o(fragment);
                    break;
                case 8:
                    this.f5383t.r1(fragment);
                    break;
                case 9:
                    this.f5383t.r1(null);
                    break;
                case 10:
                    this.f5383t.q1(fragment, aVar.f5525i);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s() {
        for (int size = this.f5501c.size() - 1; size >= 0; size--) {
            y.a aVar = (y.a) this.f5501c.get(size);
            Fragment fragment = aVar.f5518b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f5386w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.m1(this.f5506h));
                fragment.setSharedElementNames(this.f5515q, this.f5514p);
            }
            switch (aVar.a) {
                case 1:
                    fragment.setAnimations(aVar.f5520d, aVar.f5521e, aVar.f5522f, aVar.f5523g);
                    this.f5383t.p1(fragment, true);
                    this.f5383t.h1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.a);
                case 3:
                    fragment.setAnimations(aVar.f5520d, aVar.f5521e, aVar.f5522f, aVar.f5523g);
                    this.f5383t.j(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f5520d, aVar.f5521e, aVar.f5522f, aVar.f5523g);
                    this.f5383t.t1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f5520d, aVar.f5521e, aVar.f5522f, aVar.f5523g);
                    this.f5383t.p1(fragment, true);
                    this.f5383t.F0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f5520d, aVar.f5521e, aVar.f5522f, aVar.f5523g);
                    this.f5383t.o(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f5520d, aVar.f5521e, aVar.f5522f, aVar.f5523g);
                    this.f5383t.p1(fragment, true);
                    this.f5383t.x(fragment);
                    break;
                case 8:
                    this.f5383t.r1(null);
                    break;
                case 9:
                    this.f5383t.r1(fragment);
                    break;
                case 10:
                    this.f5383t.q1(fragment, aVar.f5524h);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment t(ArrayList arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i4 = 0;
        while (i4 < this.f5501c.size()) {
            y.a aVar = (y.a) this.f5501c.get(i4);
            int i5 = aVar.a;
            if (i5 != 1) {
                if (i5 == 2) {
                    Fragment fragment3 = aVar.f5518b;
                    int i6 = fragment3.mContainerId;
                    boolean z4 = false;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        Fragment fragment4 = (Fragment) arrayList.get(size);
                        if (fragment4.mContainerId == i6) {
                            if (fragment4 == fragment3) {
                                z4 = true;
                            } else {
                                if (fragment4 == fragment2) {
                                    this.f5501c.add(i4, new y.a(9, fragment4, true));
                                    i4++;
                                    fragment2 = null;
                                }
                                y.a aVar2 = new y.a(3, fragment4, true);
                                aVar2.f5520d = aVar.f5520d;
                                aVar2.f5522f = aVar.f5522f;
                                aVar2.f5521e = aVar.f5521e;
                                aVar2.f5523g = aVar.f5523g;
                                this.f5501c.add(i4, aVar2);
                                arrayList.remove(fragment4);
                                i4++;
                            }
                        }
                    }
                    if (z4) {
                        this.f5501c.remove(i4);
                        i4--;
                    } else {
                        aVar.a = 1;
                        aVar.f5519c = true;
                        arrayList.add(fragment3);
                    }
                } else if (i5 == 3 || i5 == 6) {
                    arrayList.remove(aVar.f5518b);
                    Fragment fragment5 = aVar.f5518b;
                    if (fragment5 == fragment2) {
                        this.f5501c.add(i4, new y.a(9, fragment5));
                        i4++;
                        fragment2 = null;
                    }
                } else if (i5 != 7) {
                    if (i5 == 8) {
                        this.f5501c.add(i4, new y.a(9, fragment2, true));
                        aVar.f5519c = true;
                        i4++;
                        fragment2 = aVar.f5518b;
                    }
                }
                i4++;
            }
            arrayList.add(aVar.f5518b);
            i4++;
        }
        return fragment2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f5385v >= 0) {
            sb.append(" #");
            sb.append(this.f5385v);
        }
        if (this.f5509k != null) {
            sb.append(" ");
            sb.append(this.f5509k);
        }
        sb.append("}");
        return sb.toString();
    }

    public String u() {
        return this.f5509k;
    }

    public void v() {
        if (this.f5517s != null) {
            for (int i4 = 0; i4 < this.f5517s.size(); i4++) {
                ((Runnable) this.f5517s.get(i4)).run();
            }
            this.f5517s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Fragment w(ArrayList arrayList, Fragment fragment) {
        for (int size = this.f5501c.size() - 1; size >= 0; size--) {
            y.a aVar = (y.a) this.f5501c.get(size);
            int i4 = aVar.a;
            if (i4 != 1) {
                if (i4 != 3) {
                    switch (i4) {
                        case 8:
                            fragment = null;
                            break;
                        case 9:
                            fragment = aVar.f5518b;
                            break;
                        case 10:
                            aVar.f5525i = aVar.f5524h;
                            break;
                    }
                }
                arrayList.add(aVar.f5518b);
            }
            arrayList.remove(aVar.f5518b);
        }
        return fragment;
    }
}
