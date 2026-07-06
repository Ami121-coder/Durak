package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Pool;

/* loaded from: classes.dex */
public class ParticleEffectPool extends Pool<PooledEffect> {
    private final ParticleEffect effect;

    /* loaded from: classes.dex */
    public class PooledEffect extends ParticleEffect {
        PooledEffect(ParticleEffect particleEffect) {
            super(particleEffect);
        }

        public void free() {
            ParticleEffectPool.this.free(this);
        }
    }

    public ParticleEffectPool(ParticleEffect particleEffect, int i4, int i5) {
        super(i4, i5);
        this.effect = particleEffect;
    }

    @Override // com.badlogic.gdx.utils.Pool
    public void free(PooledEffect pooledEffect) {
        super.free((ParticleEffectPool) pooledEffect);
        pooledEffect.reset(false);
        float f4 = pooledEffect.xSizeScale;
        ParticleEffect particleEffect = this.effect;
        if (f4 == particleEffect.xSizeScale && pooledEffect.ySizeScale == particleEffect.ySizeScale && pooledEffect.motionScale == particleEffect.motionScale) {
            return;
        }
        Array<ParticleEmitter> emitters = pooledEffect.getEmitters();
        Array<ParticleEmitter> emitters2 = this.effect.getEmitters();
        for (int i4 = 0; i4 < emitters.size; i4++) {
            ParticleEmitter particleEmitter = emitters.get(i4);
            ParticleEmitter particleEmitter2 = emitters2.get(i4);
            particleEmitter.matchSize(particleEmitter2);
            particleEmitter.matchMotion(particleEmitter2);
        }
        ParticleEffect particleEffect2 = this.effect;
        pooledEffect.xSizeScale = particleEffect2.xSizeScale;
        pooledEffect.ySizeScale = particleEffect2.ySizeScale;
        pooledEffect.motionScale = particleEffect2.motionScale;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.badlogic.gdx.utils.Pool
    public PooledEffect newObject() {
        PooledEffect pooledEffect = new PooledEffect(this.effect);
        pooledEffect.start();
        return pooledEffect;
    }
}
