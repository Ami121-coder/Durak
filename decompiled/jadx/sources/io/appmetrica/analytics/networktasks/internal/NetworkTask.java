package io.appmetrica.analytics.networktasks.internal;

import io.appmetrica.analytics.coreapi.internal.io.IExecutionPolicy;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes4.dex */
public class NetworkTask {
    private int a = 1;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f12383b;

    /* renamed from: c, reason: collision with root package name */
    private final IExecutionPolicy f12384c;

    /* renamed from: d, reason: collision with root package name */
    private final ExponentialBackoffPolicy f12385d;

    /* renamed from: e, reason: collision with root package name */
    private final UnderlyingNetworkTask f12386e;

    /* renamed from: f, reason: collision with root package name */
    private final List f12387f;

    /* renamed from: g, reason: collision with root package name */
    private final String f12388g;

    /* loaded from: classes4.dex */
    public enum Method {
        GET,
        POST
    }

    /* loaded from: classes4.dex */
    public interface ShouldTryNextHostCondition {
        boolean shouldTryNextHost(int i4);
    }

    public NetworkTask(Executor executor, IExecutionPolicy iExecutionPolicy, ExponentialBackoffPolicy exponentialBackoffPolicy, UnderlyingNetworkTask underlyingNetworkTask, List<ShouldTryNextHostCondition> list, String str) {
        this.f12383b = executor;
        this.f12384c = iExecutionPolicy;
        this.f12385d = exponentialBackoffPolicy;
        this.f12386e = underlyingNetworkTask;
        this.f12387f = list;
        this.f12388g = str;
    }

    private synchronized boolean a(int i4) {
        if (!a(i4)) {
            return false;
        }
        this.a = i4;
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0018. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0065 A[Catch: all -> 0x001f, TryCatch #0 {all -> 0x001f, blocks: (B:3:0x0001, B:5:0x000a, B:6:0x0018, B:7:0x001b, B:8:0x0077, B:10:0x0081, B:22:0x002a, B:33:0x003f, B:34:0x0042, B:36:0x0047, B:38:0x004c, B:40:0x0051, B:46:0x005d, B:47:0x0060, B:49:0x0065, B:51:0x006a, B:54:0x0071, B:13:0x0084), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean a(int... r14) {
        /*
            r13 = this;
            monitor-enter(r13)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            int r1 = r13.a     // Catch: java.lang.Throwable -> L1f
            int r2 = r14.length     // Catch: java.lang.Throwable -> L1f
            r3 = 0
            r4 = r3
        L8:
            if (r4 >= r2) goto L84
            r5 = r14[r4]     // Catch: java.lang.Throwable -> L1f
            int r5 = io.appmetrica.analytics.networktasks.impl.e.a(r5)     // Catch: java.lang.Throwable -> L1f
            r6 = 4
            r7 = 2
            r8 = 6
            r9 = 5
            r10 = 3
            r11 = 9
            r12 = 1
            switch(r5) {
                case 0: goto L76;
                case 1: goto L6d;
                case 2: goto L63;
                case 3: goto L54;
                case 4: goto L4a;
                case 5: goto L4a;
                case 6: goto L45;
                case 7: goto L2f;
                case 8: goto L22;
                default: goto L1b;
            }     // Catch: java.lang.Throwable -> L1f
        L1b:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L1f
            goto L77
        L1f:
            r14 = move-exception
            goto L8f
        L22:
            if (r1 != r12) goto L26
            goto L76
        L26:
            if (r1 == r11) goto L29
            goto L2a
        L29:
            r12 = r3
        L2a:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r12)     // Catch: java.lang.Throwable -> L1f
            goto L77
        L2f:
            if (r1 == r9) goto L42
            if (r1 == r8) goto L42
            r5 = 7
            if (r1 == r5) goto L42
            if (r1 == r7) goto L42
            if (r1 == r10) goto L42
            if (r1 != r6) goto L3d
            goto L42
        L3d:
            if (r1 != r11) goto L76
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L1f
            goto L77
        L42:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            goto L77
        L45:
            if (r1 != r10) goto L63
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            goto L77
        L4a:
            if (r1 != r6) goto L4f
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            goto L77
        L4f:
            if (r1 != r11) goto L76
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L1f
            goto L77
        L54:
            if (r1 == r10) goto L60
            if (r1 == r9) goto L60
            if (r1 != r8) goto L5b
            goto L60
        L5b:
            if (r1 != r11) goto L76
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L1f
            goto L77
        L60:
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            goto L77
        L63:
            if (r1 != r7) goto L68
            java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            goto L77
        L68:
            if (r1 != r11) goto L76
            java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L1f
            goto L77
        L6d:
            if (r1 != r12) goto L70
            goto L71
        L70:
            r12 = r3
        L71:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r12)     // Catch: java.lang.Throwable -> L1f
            goto L77
        L76:
            r5 = 0
        L77:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            boolean r6 = r6.equals(r5)     // Catch: java.lang.Throwable -> L1f
            if (r6 != 0) goto L81
            r0 = r5
            goto L84
        L81:
            int r4 = r4 + 1
            goto L8
        L84:
            java.lang.Boolean r14 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L1f
            r14.equals(r0)     // Catch: java.lang.Throwable -> L1f
            boolean r14 = r14.equals(r0)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r13)
            return r14
        L8f:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L1f
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.networktasks.internal.NetworkTask.a(int[]):boolean");
    }

    public String description() {
        return this.f12386e.description();
    }

    public IExecutionPolicy getConnectionExecutionPolicy() {
        return this.f12384c;
    }

    public Executor getExecutor() {
        return this.f12383b;
    }

    public ExponentialBackoffPolicy getExponentialBackoffPolicy() {
        return this.f12385d;
    }

    public RequestDataHolder getRequestDataHolder() {
        return this.f12386e.getRequestDataHolder();
    }

    public ResponseDataHolder getResponseDataHolder() {
        return this.f12386e.getResponseDataHolder();
    }

    public RetryPolicyConfig getRetryPolicyConfig() {
        return this.f12386e.getRetryPolicyConfig();
    }

    public SSLSocketFactory getSslSocketFactory() {
        return this.f12386e.getSslSocketFactory();
    }

    public UnderlyingNetworkTask getUnderlyingTask() {
        return this.f12386e;
    }

    public String getUrl() {
        return this.f12386e.getFullUrlFormer().getUrl();
    }

    public String getUserAgent() {
        return this.f12388g;
    }

    public boolean isRemoved() {
        return this.a == 9;
    }

    public boolean onCreateNetworkTask() {
        if (a(3)) {
            return this.f12386e.onCreateTask();
        }
        return false;
    }

    public boolean onPerformRequest() {
        boolean a = a(4);
        if (a) {
            this.f12386e.getFullUrlFormer().incrementAttemptNumber();
            this.f12386e.getFullUrlFormer().buildAndSetFullHostUrl();
            this.f12386e.onPerformRequest();
        }
        return a;
    }

    public boolean onRequestComplete() {
        boolean z4;
        boolean z5;
        synchronized (this) {
            try {
                if (a(5, 6)) {
                    z4 = this.f12386e.onRequestComplete();
                    if (z4) {
                        this.a = 5;
                    } else {
                        this.a = 6;
                    }
                    z5 = true;
                } else {
                    z4 = false;
                    z5 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z5) {
            this.f12386e.onPostRequestComplete(z4);
        }
        return z4;
    }

    public void onRequestError(Throwable th) {
        if (a(6)) {
            this.f12386e.onRequestError(th);
        }
    }

    public void onShouldNotExecute() {
        if (a(7)) {
            this.f12386e.onShouldNotExecute();
        }
    }

    public boolean onTaskAdded() {
        boolean a = a(2);
        if (a) {
            this.f12386e.onTaskAdded();
        }
        return a;
    }

    public void onTaskFinished() {
        int i4;
        boolean a;
        synchronized (this) {
            i4 = this.a;
            a = a(8);
        }
        if (a) {
            this.f12386e.onTaskFinished();
            if (i4 == 5) {
                this.f12386e.onSuccessfulTaskFinished();
            } else if (i4 == 6 || i4 == 7) {
                this.f12386e.onUnsuccessfulTaskFinished();
            }
        }
    }

    public void onTaskRemoved() {
        if (a(9)) {
            this.f12386e.onTaskRemoved();
        }
    }

    public synchronized boolean shouldTryNextHost() {
        boolean hasMoreHosts;
        boolean z4;
        int i4;
        try {
            hasMoreHosts = this.f12386e.getFullUrlFormer().hasMoreHosts();
            int responseCode = this.f12386e.getResponseDataHolder().getResponseCode();
            Iterator it = this.f12387f.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z4 = true;
                    break;
                }
                if (!((ShouldTryNextHostCondition) it.next()).shouldTryNextHost(responseCode)) {
                    z4 = false;
                    break;
                }
            }
            i4 = this.a;
        } catch (Throwable th) {
            throw th;
        }
        return i4 != 9 && i4 != 8 && hasMoreHosts && z4;
    }
}
