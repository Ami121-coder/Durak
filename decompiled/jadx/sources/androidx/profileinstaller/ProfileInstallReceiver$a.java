package androidx.profileinstaller;

import androidx.profileinstaller.e;

/* loaded from: classes.dex */
class ProfileInstallReceiver$a implements e.c {
    final /* synthetic */ ProfileInstallReceiver a;

    ProfileInstallReceiver$a(ProfileInstallReceiver profileInstallReceiver) {
        this.a = profileInstallReceiver;
    }

    @Override // androidx.profileinstaller.e.c
    public void a(int i4, Object obj) {
        e.f7639b.a(i4, obj);
        this.a.setResultCode(i4);
    }

    @Override // androidx.profileinstaller.e.c
    public void b(int i4, Object obj) {
        e.f7639b.b(i4, obj);
    }
}
