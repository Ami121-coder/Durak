package io.appmetrica.analytics.networktasks.internal;

import com.google.android.play.core.common.Application;
import io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.p;
import z6.q;

/* loaded from: classes4.dex */
public final class NetworkServiceLocator implements NetworkServiceLifecycleObserver {
    public static final Companion Companion = new Companion(null);

    /* renamed from: b, reason: collision with root package name */
    private static volatile NetworkServiceLocator f12382b;
    private final NetworkCore a;

    /* loaded from: classes4.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final NetworkServiceLocator getInstance() {
            NetworkServiceLocator networkServiceLocator = NetworkServiceLocator.f12382b;
            if (networkServiceLocator != null) {
                return networkServiceLocator;
            }
            p.w(Application.s("\ufeff"));
            return null;
        }

        public final void init(IExecutionPolicy iExecutionPolicy) {
            if (NetworkServiceLocator.f12382b == null) {
                synchronized (NetworkServiceLocator.class) {
                    try {
                        if (NetworkServiceLocator.f12382b == null) {
                            NetworkServiceLocator.f12382b = new NetworkServiceLocator(iExecutionPolicy);
                        }
                        q qVar = q.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final void init(NetworkServiceLocator networkServiceLocator) {
            NetworkServiceLocator.f12382b = networkServiceLocator;
        }
    }

    public NetworkServiceLocator(IExecutionPolicy iExecutionPolicy) {
        NetworkCore networkCore = new NetworkCore(iExecutionPolicy);
        networkCore.setName(Application.s("\uff00"));
        networkCore.start();
        this.a = networkCore;
    }

    public static final NetworkServiceLocator getInstance() {
        return Companion.getInstance();
    }

    public static final void init(IExecutionPolicy iExecutionPolicy) {
        Companion.init(iExecutionPolicy);
    }

    public static final void init(NetworkServiceLocator networkServiceLocator) {
        Companion.init(networkServiceLocator);
    }

    public final NetworkCore getNetworkCore() {
        return this.a;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.NetworkServiceLifecycleObserver
    public void onCreate() {
    }

    @Override // io.appmetrica.analytics.networktasks.internal.NetworkServiceLifecycleObserver
    public void onDestroy() {
        this.a.stopTasks();
    }
}
