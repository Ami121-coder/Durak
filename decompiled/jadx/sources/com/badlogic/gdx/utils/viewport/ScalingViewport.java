package com.badlogic.gdx.utils.viewport;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.Scaling;

/* loaded from: classes.dex */
public class ScalingViewport extends Viewport {
    private Scaling scaling;

    public ScalingViewport(Scaling scaling, float f4, float f5) {
        this(scaling, f4, f5, new OrthographicCamera());
    }

    public ScalingViewport(Scaling scaling, float f4, float f5, Camera camera) {
        this.scaling = scaling;
        setWorldSize(f4, f5);
        setCamera(camera);
    }

    public Scaling getScaling() {
        return this.scaling;
    }

    public void setScaling(Scaling scaling) {
        this.scaling = scaling;
    }

    @Override // com.badlogic.gdx.utils.viewport.Viewport
    public void update(int i4, int i5, boolean z4) {
        Vector2 apply = this.scaling.apply(getWorldWidth(), getWorldHeight(), i4, i5);
        int round = Math.round(apply.f8838x);
        int round2 = Math.round(apply.f8839y);
        setScreenBounds((i4 - round) / 2, (i5 - round2) / 2, round, round2);
        apply(z4);
    }
}
