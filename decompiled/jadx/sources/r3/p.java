package r3;

import androidx.webkit.ProfileStore;
import java.lang.reflect.InvocationHandler;
import java.util.List;
import org.chromium.support_lib_boundary.ProfileBoundaryInterface;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;

/* loaded from: classes.dex */
public class p implements ProfileStore {

    /* renamed from: b, reason: collision with root package name */
    private static ProfileStore f13390b;
    private final ProfileStoreBoundaryInterface a;

    private p(ProfileStoreBoundaryInterface profileStoreBoundaryInterface) {
        this.a = profileStoreBoundaryInterface;
    }

    public static ProfileStore a() {
        if (f13390b == null) {
            f13390b = new p(y.d().getProfileStore());
        }
        return f13390b;
    }

    @Override // androidx.webkit.ProfileStore
    public boolean deleteProfile(String str) {
        if (x.f13401c0.c()) {
            return this.a.deleteProfile(str);
        }
        throw x.a();
    }

    @Override // androidx.webkit.ProfileStore
    public List getAllProfileNames() {
        if (x.f13401c0.c()) {
            return this.a.getAllProfileNames();
        }
        throw x.a();
    }

    @Override // androidx.webkit.ProfileStore
    public q3.b getOrCreateProfile(String str) {
        if (x.f13401c0.c()) {
            return new o((ProfileBoundaryInterface) r8.a.a(ProfileBoundaryInterface.class, this.a.getOrCreateProfile(str)));
        }
        throw x.a();
    }

    @Override // androidx.webkit.ProfileStore
    public q3.b getProfile(String str) {
        if (!x.f13401c0.c()) {
            throw x.a();
        }
        InvocationHandler profile = this.a.getProfile(str);
        if (profile != null) {
            return new o((ProfileBoundaryInterface) r8.a.a(ProfileBoundaryInterface.class, profile));
        }
        return null;
    }
}
