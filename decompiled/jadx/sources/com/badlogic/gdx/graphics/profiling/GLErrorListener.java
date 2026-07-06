package com.badlogic.gdx.graphics.profiling;

import com.badlogic.gdx.utils.GdxRuntimeException;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public interface GLErrorListener {
    public static final GLErrorListener LOGGING_LISTENER = new GLErrorListener() { // from class: com.badlogic.gdx.graphics.profiling.GLErrorListener.1
        /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        
            r2 = r2 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if (r2 >= r1.length) goto L13;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        
            r0 = r1[r2].getMethodName();
         */
        @Override // com.badlogic.gdx.graphics.profiling.GLErrorListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void onError(int r6) {
            /*
                r5 = this;
                r0 = 0
                java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Exception -> L2e
                java.lang.StackTraceElement[] r1 = r1.getStackTrace()     // Catch: java.lang.Exception -> L2e
                r2 = 0
            La:
                int r3 = r1.length     // Catch: java.lang.Exception -> L2e
                if (r2 >= r3) goto L2e
                java.lang.String r3 = "ি"
                java.lang.String r3 = com.google.android.play.core.common.Application.s(r3)     // Catch: java.lang.Exception -> L2e
                r4 = r1[r2]     // Catch: java.lang.Exception -> L2e
                java.lang.String r4 = r4.getMethodName()     // Catch: java.lang.Exception -> L2e
                boolean r3 = r3.equals(r4)     // Catch: java.lang.Exception -> L2e
                if (r3 == 0) goto L2b
                int r2 = r2 + 1
                int r3 = r1.length     // Catch: java.lang.Exception -> L2e
                if (r2 >= r3) goto L2e
                r1 = r1[r2]     // Catch: java.lang.Exception -> L2e
                java.lang.String r0 = r1.getMethodName()     // Catch: java.lang.Exception -> L2e
                goto L2e
            L2b:
                int r2 = r2 + 1
                goto La
            L2e:
                java.lang.String r1 = "ী"
                java.lang.String r1 = com.google.android.play.core.common.Application.s(r1)
                java.lang.String r2 = "ু"
                java.lang.String r2 = com.google.android.play.core.common.Application.s(r2)
                if (r0 == 0) goto L61
                com.badlogic.gdx.Application r3 = com.badlogic.gdx.Gdx.app
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r4.append(r1)
                java.lang.String r6 = com.badlogic.gdx.graphics.profiling.GLInterceptor.resolveErrorNumber(r6)
                r4.append(r6)
                java.lang.String r6 = "ূ"
                java.lang.String r6 = com.google.android.play.core.common.Application.s(r6)
                r4.append(r6)
                r4.append(r0)
                java.lang.String r6 = r4.toString()
                r3.error(r2, r6)
                goto L87
            L61:
                com.badlogic.gdx.Application r0 = com.badlogic.gdx.Gdx.app
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r1)
                java.lang.String r6 = com.badlogic.gdx.graphics.profiling.GLInterceptor.resolveErrorNumber(r6)
                r3.append(r6)
                java.lang.String r6 = "ৃ"
                java.lang.String r6 = com.google.android.play.core.common.Application.s(r6)
                r3.append(r6)
                java.lang.String r6 = r3.toString()
                java.lang.Exception r1 = new java.lang.Exception
                r1.<init>()
                r0.error(r2, r6, r1)
            L87:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.profiling.GLErrorListener.AnonymousClass1.onError(int):void");
        }
    };
    public static final GLErrorListener THROWING_LISTENER = new GLErrorListener() { // from class: com.badlogic.gdx.graphics.profiling.GLErrorListener.2
        @Override // com.badlogic.gdx.graphics.profiling.GLErrorListener
        public void onError(int i4) {
            throw new GdxRuntimeException(Application.s("ৄ") + GLInterceptor.resolveErrorNumber(i4));
        }
    };

    void onError(int i4);
}
