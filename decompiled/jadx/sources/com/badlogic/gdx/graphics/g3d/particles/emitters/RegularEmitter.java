package com.badlogic.gdx.graphics.g3d.particles.emitters;

import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
import com.badlogic.gdx.graphics.g3d.particles.ParticleChannels;
import com.badlogic.gdx.graphics.g3d.particles.ParticleController;
import com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent;
import com.badlogic.gdx.graphics.g3d.particles.values.RangedNumericValue;
import com.badlogic.gdx.graphics.g3d.particles.values.ScaledNumericValue;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class RegularEmitter extends Emitter implements Json.Serializable {
    private boolean continuous;
    protected float delay;
    protected float delayTimer;
    public RangedNumericValue delayValue;
    protected float duration;
    protected float durationTimer;
    public RangedNumericValue durationValue;
    protected int emission;
    protected int emissionDelta;
    protected int emissionDiff;
    private EmissionMode emissionMode;
    public ScaledNumericValue emissionValue;
    protected int life;
    private ParallelArray.FloatChannel lifeChannel;
    protected int lifeDiff;
    protected int lifeOffset;
    protected int lifeOffsetDiff;
    public ScaledNumericValue lifeOffsetValue;
    public ScaledNumericValue lifeValue;

    /* loaded from: classes.dex */
    public enum EmissionMode {
        Enabled,
        EnabledUntilCycleEnd,
        Disabled
    }

    public RegularEmitter() {
        this.delayValue = new RangedNumericValue();
        this.durationValue = new RangedNumericValue();
        this.lifeOffsetValue = new ScaledNumericValue();
        this.lifeValue = new ScaledNumericValue();
        this.emissionValue = new ScaledNumericValue();
        this.durationValue.setActive(true);
        this.emissionValue.setActive(true);
        this.lifeValue.setActive(true);
        this.continuous = true;
        this.emissionMode = EmissionMode.Enabled;
    }

    public RegularEmitter(RegularEmitter regularEmitter) {
        this();
        set(regularEmitter);
    }

    private void addParticles(int i4) {
        int min = Math.min(i4, this.maxParticleCount - this.controller.particles.size);
        if (min <= 0) {
            return;
        }
        ParticleController particleController = this.controller;
        particleController.activateParticles(particleController.particles.size, min);
        this.controller.particles.size += min;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void activateParticles(int i4, int i5) {
        int i6;
        int scale = this.life + ((int) (this.lifeDiff * this.lifeValue.getScale(this.percent)));
        int scale2 = (int) (this.lifeOffset + (this.lifeOffsetDiff * this.lifeOffsetValue.getScale(this.percent)));
        if (scale2 > 0) {
            if (scale2 >= scale) {
                scale2 = scale - 1;
            }
            i6 = scale - scale2;
        } else {
            i6 = scale;
        }
        float f4 = i6;
        float f5 = scale;
        float f6 = 1.0f - (f4 / f5);
        int i7 = this.lifeChannel.strideSize;
        int i8 = i4 * i7;
        int i9 = (i5 * i7) + i8;
        while (i8 < i9) {
            ParallelArray.FloatChannel floatChannel = this.lifeChannel;
            float[] fArr = floatChannel.data;
            fArr[i8] = f4;
            fArr[i8 + 1] = f5;
            fArr[i8 + 2] = f6;
            i8 += floatChannel.strideSize;
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void allocateChannels() {
        this.lifeChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Life);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public ParticleControllerComponent copy() {
        return new RegularEmitter(this);
    }

    public RangedNumericValue getDelay() {
        return this.delayValue;
    }

    public RangedNumericValue getDuration() {
        return this.durationValue;
    }

    public ScaledNumericValue getEmission() {
        return this.emissionValue;
    }

    public EmissionMode getEmissionMode() {
        return this.emissionMode;
    }

    public ScaledNumericValue getLife() {
        return this.lifeValue;
    }

    public ScaledNumericValue getLifeOffset() {
        return this.lifeOffsetValue;
    }

    public float getPercentComplete() {
        if (this.delayTimer < this.delay) {
            return 0.0f;
        }
        return Math.min(1.0f, this.durationTimer / this.duration);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.emitters.Emitter, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void init() {
        super.init();
        this.emissionDelta = 0;
        this.durationTimer = this.duration;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.emitters.Emitter
    public boolean isComplete() {
        return this.delayTimer >= this.delay && this.durationTimer >= this.duration && this.controller.particles.size == 0;
    }

    public boolean isContinuous() {
        return this.continuous;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.emitters.Emitter, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
    public void read(Json json, JsonValue jsonValue) {
        super.read(json, jsonValue);
        this.continuous = ((Boolean) json.readValue(Application.s("\u083f"), Boolean.TYPE, jsonValue)).booleanValue();
        this.emissionValue = (ScaledNumericValue) json.readValue(Application.s("ࡀ"), ScaledNumericValue.class, jsonValue);
        this.delayValue = (RangedNumericValue) json.readValue(Application.s("ࡁ"), RangedNumericValue.class, jsonValue);
        this.durationValue = (RangedNumericValue) json.readValue(Application.s("ࡂ"), RangedNumericValue.class, jsonValue);
        this.lifeValue = (ScaledNumericValue) json.readValue(Application.s("ࡃ"), ScaledNumericValue.class, jsonValue);
        this.lifeOffsetValue = (ScaledNumericValue) json.readValue(Application.s("ࡄ"), ScaledNumericValue.class, jsonValue);
    }

    public void set(RegularEmitter regularEmitter) {
        super.set((Emitter) regularEmitter);
        this.delayValue.load(regularEmitter.delayValue);
        this.durationValue.load(regularEmitter.durationValue);
        this.lifeOffsetValue.load(regularEmitter.lifeOffsetValue);
        this.lifeValue.load(regularEmitter.lifeValue);
        this.emissionValue.load(regularEmitter.emissionValue);
        this.emission = regularEmitter.emission;
        this.emissionDiff = regularEmitter.emissionDiff;
        this.emissionDelta = regularEmitter.emissionDelta;
        this.lifeOffset = regularEmitter.lifeOffset;
        this.lifeOffsetDiff = regularEmitter.lifeOffsetDiff;
        this.life = regularEmitter.life;
        this.lifeDiff = regularEmitter.lifeDiff;
        this.duration = regularEmitter.duration;
        this.delay = regularEmitter.delay;
        this.durationTimer = regularEmitter.durationTimer;
        this.delayTimer = regularEmitter.delayTimer;
        this.continuous = regularEmitter.continuous;
    }

    public void setContinuous(boolean z4) {
        this.continuous = z4;
    }

    public void setEmissionMode(EmissionMode emissionMode) {
        this.emissionMode = emissionMode;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void start() {
        RangedNumericValue rangedNumericValue = this.delayValue;
        this.delay = rangedNumericValue.active ? rangedNumericValue.newLowValue() : 0.0f;
        this.delayTimer = 0.0f;
        this.durationTimer = 0.0f;
        float newLowValue = this.durationValue.newLowValue();
        this.duration = newLowValue;
        this.percent = this.durationTimer / newLowValue;
        this.emission = (int) this.emissionValue.newLowValue();
        this.emissionDiff = (int) this.emissionValue.newHighValue();
        if (!this.emissionValue.isRelative()) {
            this.emissionDiff -= this.emission;
        }
        this.life = (int) this.lifeValue.newLowValue();
        this.lifeDiff = (int) this.lifeValue.newHighValue();
        if (!this.lifeValue.isRelative()) {
            this.lifeDiff -= this.life;
        }
        ScaledNumericValue scaledNumericValue = this.lifeOffsetValue;
        this.lifeOffset = scaledNumericValue.active ? (int) scaledNumericValue.newLowValue() : 0;
        this.lifeOffsetDiff = (int) this.lifeOffsetValue.newHighValue();
        if (this.lifeOffsetValue.isRelative()) {
            return;
        }
        this.lifeOffsetDiff -= this.lifeOffset;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void update() {
        ParticleController particleController;
        int i4;
        ParticleController particleController2 = this.controller;
        float f4 = particleController2.deltaTime * 1000.0f;
        float f5 = this.delayTimer;
        int i5 = 0;
        if (f5 < this.delay) {
            this.delayTimer = f5 + f4;
        } else {
            EmissionMode emissionMode = this.emissionMode;
            boolean z4 = emissionMode != EmissionMode.Disabled;
            float f6 = this.durationTimer;
            float f7 = this.duration;
            if (f6 < f7) {
                float f8 = f6 + f4;
                this.durationTimer = f8;
                this.percent = f8 / f7;
            } else if (this.continuous && z4 && emissionMode == EmissionMode.Enabled) {
                particleController2.start();
            } else {
                z4 = false;
            }
            if (z4) {
                this.emissionDelta = (int) (this.emissionDelta + f4);
                float scale = this.emission + (this.emissionDiff * this.emissionValue.getScale(this.percent));
                if (scale > 0.0f) {
                    float f9 = 1000.0f / scale;
                    int i6 = this.emissionDelta;
                    if (i6 >= f9) {
                        int min = Math.min((int) (i6 / f9), this.maxParticleCount - this.controller.particles.size);
                        this.emissionDelta = (int) (((int) (this.emissionDelta - (min * f9))) % f9);
                        addParticles(min);
                    }
                }
                int i7 = this.controller.particles.size;
                int i8 = this.minParticleCount;
                if (i7 < i8) {
                    addParticles(i8 - i7);
                }
            }
        }
        int i9 = this.controller.particles.size;
        int i10 = 0;
        while (true) {
            particleController = this.controller;
            ParallelArray parallelArray = particleController.particles;
            i4 = parallelArray.size;
            if (i5 >= i4) {
                break;
            }
            ParallelArray.FloatChannel floatChannel = this.lifeChannel;
            float[] fArr = floatChannel.data;
            float f10 = fArr[i10] - f4;
            fArr[i10] = f10;
            if (f10 <= 0.0f) {
                parallelArray.removeElement(i5);
            } else {
                fArr[i10 + 2] = 1.0f - (f10 / fArr[i10 + 1]);
                i5++;
                i10 += floatChannel.strideSize;
            }
        }
        if (i4 < i9) {
            particleController.killParticles(i4, i9 - i4);
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.emitters.Emitter, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
    public void write(Json json) {
        super.write(json);
        json.writeValue(Application.s("\u083f"), Boolean.valueOf(this.continuous));
        json.writeValue(Application.s("ࡀ"), this.emissionValue);
        json.writeValue(Application.s("ࡁ"), this.delayValue);
        json.writeValue(Application.s("ࡂ"), this.durationValue);
        json.writeValue(Application.s("ࡃ"), this.lifeValue);
        json.writeValue(Application.s("ࡄ"), this.lifeOffsetValue);
    }
}
