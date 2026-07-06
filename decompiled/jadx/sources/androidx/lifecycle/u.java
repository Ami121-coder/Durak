package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import com.google.android.play.core.common.Application$Application$Application$ProtectedAppComponentFactory;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Application$Application$Application$ProtectedAppComponentFactory
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface u {
    Lifecycle.Event value();
}
