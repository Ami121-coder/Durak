package io.appmetrica.analytics.coreapi.internal.annotations;

import com.google.android.play.core.common.Application$Application$Application$ProtectedAppComponentFactory;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Application$Application$Application$ProtectedAppComponentFactory
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR})
@Retention(RetentionPolicy.CLASS)
/* loaded from: classes4.dex */
public @interface DoNotInline {
}
