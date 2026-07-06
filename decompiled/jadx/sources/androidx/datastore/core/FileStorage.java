package androidx.datastore.core;

import androidx.datastore.core.FileStorage;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class FileStorage implements u {

    /* renamed from: d, reason: collision with root package name */
    public static final a f4826d = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final Set f4827e = new LinkedHashSet();

    /* renamed from: f, reason: collision with root package name */
    private static final Object f4828f = new Object();
    private final s a;

    /* renamed from: b, reason: collision with root package name */
    private final l7.l f4829b;

    /* renamed from: c, reason: collision with root package name */
    private final l7.a f4830c;

    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.i iVar) {
            this();
        }

        public final Set a() {
            return FileStorage.f4827e;
        }

        public final Object b() {
            return FileStorage.f4828f;
        }
    }

    public FileStorage(s sVar, l7.l lVar, l7.a aVar) {
        kotlin.jvm.internal.p.i(sVar, "serializer");
        kotlin.jvm.internal.p.i(lVar, "coordinatorProducer");
        kotlin.jvm.internal.p.i(aVar, "produceFile");
        this.a = sVar;
        this.f4829b = lVar;
        this.f4830c = aVar;
    }

    public /* synthetic */ FileStorage(s sVar, l7.l lVar, l7.a aVar, int i4, kotlin.jvm.internal.i iVar) {
        this(sVar, (i4 & 2) != 0 ? new l7.l() { // from class: androidx.datastore.core.FileStorage.1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final m invoke(File file) {
                kotlin.jvm.internal.p.i(file, "it");
                return o.a(file);
            }
        } : lVar, aVar);
    }

    @Override // androidx.datastore.core.u
    public v a() {
        final File canonicalFile = ((File) this.f4830c.invoke()).getCanonicalFile();
        synchronized (f4828f) {
            String absolutePath = canonicalFile.getAbsolutePath();
            Set set = f4827e;
            if (set.contains(absolutePath)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            kotlin.jvm.internal.p.h(absolutePath, "path");
            set.add(absolutePath);
        }
        kotlin.jvm.internal.p.h(canonicalFile, "file");
        return new FileStorageConnection(canonicalFile, this.a, (m) this.f4829b.invoke(canonicalFile), new l7.a() { // from class: androidx.datastore.core.FileStorage$createConnection$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m5invoke();
                return z6.q.a;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m5invoke() {
                FileStorage.a aVar = FileStorage.f4826d;
                Object b2 = aVar.b();
                File file = canonicalFile;
                synchronized (b2) {
                    aVar.a().remove(file.getAbsolutePath());
                    z6.q qVar = z6.q.a;
                }
            }
        });
    }
}
