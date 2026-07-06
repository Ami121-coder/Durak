package io.appmetrica.analytics.coreapi.internal.data;

import kotlin.Result;
import kotlin.g;

/* loaded from: classes4.dex */
public interface Parser<IN, OUT> {

    /* loaded from: classes4.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static <IN, OUT> OUT parseOrNull(Parser<? super IN, ? extends OUT> parser, IN in) {
            OUT out;
            try {
                Result.a aVar = Result.b;
                out = (OUT) Result.b(parser.parse(in));
            } catch (Throwable th) {
                Result.a aVar2 = Result.b;
                out = (OUT) Result.b(g.a(th));
            }
            if (Result.g(out)) {
                return null;
            }
            return out;
        }
    }

    OUT parse(IN in);

    OUT parseOrNull(IN in);
}
