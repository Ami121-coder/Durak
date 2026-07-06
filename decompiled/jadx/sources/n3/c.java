package n3;

import android.graphics.Rect;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.t;

/* loaded from: classes.dex */
public class c extends r {

    /* renamed from: b, reason: collision with root package name */
    private float f12908b = 3.0f;

    private static float h(float f4, float f5, float f6, float f7) {
        float f8 = f6 - f4;
        float f9 = f7 - f5;
        return (float) Math.sqrt((f8 * f8) + (f9 * f9));
    }

    @Override // n3.g
    public long c(ViewGroup viewGroup, Transition transition, t tVar, t tVar2) {
        int i4;
        int round;
        int i5;
        if (tVar == null && tVar2 == null) {
            return 0L;
        }
        if (tVar2 == null || e(tVar) == 0) {
            i4 = -1;
        } else {
            tVar = tVar2;
            i4 = 1;
        }
        int f4 = f(tVar);
        int g4 = g(tVar);
        Rect epicenter = transition.getEpicenter();
        if (epicenter != null) {
            i5 = epicenter.centerX();
            round = epicenter.centerY();
        } else {
            viewGroup.getLocationOnScreen(new int[2]);
            int round2 = Math.round(r5[0] + (viewGroup.getWidth() / 2) + viewGroup.getTranslationX());
            round = Math.round(r5[1] + (viewGroup.getHeight() / 2) + viewGroup.getTranslationY());
            i5 = round2;
        }
        float h4 = h(f4, g4, i5, round) / h(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long duration = transition.getDuration();
        if (duration < 0) {
            duration = 300;
        }
        return Math.round((((float) (duration * i4)) / this.f12908b) * h4);
    }
}
