package com.badlogic.gdx.graphics.g3d.particles.influencers;

import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
import com.badlogic.gdx.graphics.g3d.particles.ParticleChannels;
import com.badlogic.gdx.graphics.g3d.particles.values.ScaledNumericValue;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public abstract class SimpleInfluencer extends Influencer {
    ParallelArray.FloatChannel interpolationChannel;
    ParallelArray.FloatChannel lifeChannel;
    public ScaledNumericValue value;
    ParallelArray.FloatChannel valueChannel;
    ParallelArray.ChannelDescriptor valueChannelDescriptor;

    public SimpleInfluencer() {
        ScaledNumericValue scaledNumericValue = new ScaledNumericValue();
        this.value = scaledNumericValue;
        scaledNumericValue.setHigh(1.0f);
    }

    public SimpleInfluencer(SimpleInfluencer simpleInfluencer) {
        this();
        set(simpleInfluencer);
    }

    private void set(SimpleInfluencer simpleInfluencer) {
        this.value.load(simpleInfluencer.value);
        this.valueChannelDescriptor = simpleInfluencer.valueChannelDescriptor;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void activateParticles(int i4, int i5) {
        if (this.value.isRelative()) {
            int i6 = this.valueChannel.strideSize;
            int i7 = i4 * i6;
            int i8 = i4 * this.interpolationChannel.strideSize;
            int i9 = (i5 * i6) + i7;
            while (i7 < i9) {
                float newLowValue = this.value.newLowValue();
                float newHighValue = this.value.newHighValue();
                float[] fArr = this.interpolationChannel.data;
                fArr[i8] = newLowValue;
                fArr[i8 + 1] = newHighValue;
                this.valueChannel.data[i7] = newLowValue + (newHighValue * this.value.getScale(0.0f));
                i7 += this.valueChannel.strideSize;
                i8 += this.interpolationChannel.strideSize;
            }
            return;
        }
        int i10 = this.valueChannel.strideSize;
        int i11 = i4 * i10;
        int i12 = i4 * this.interpolationChannel.strideSize;
        int i13 = (i5 * i10) + i11;
        while (i11 < i13) {
            float newLowValue2 = this.value.newLowValue();
            float newHighValue2 = this.value.newHighValue() - newLowValue2;
            float[] fArr2 = this.interpolationChannel.data;
            fArr2[i12] = newLowValue2;
            fArr2[i12 + 1] = newHighValue2;
            this.valueChannel.data[i11] = newLowValue2 + (newHighValue2 * this.value.getScale(0.0f));
            i11 += this.valueChannel.strideSize;
            i12 += this.interpolationChannel.strideSize;
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void allocateChannels() {
        this.valueChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(this.valueChannelDescriptor);
        ParallelArray.ChannelDescriptor channelDescriptor = ParticleChannels.Interpolation;
        channelDescriptor.id = this.controller.particleChannels.newId();
        this.interpolationChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(channelDescriptor);
        this.lifeChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Life);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
    public void read(Json json, JsonValue jsonValue) {
        this.value = (ScaledNumericValue) json.readValue(Application.s("ࡒ"), ScaledNumericValue.class, jsonValue);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void update() {
        int i4 = this.controller.particles.size * this.valueChannel.strideSize;
        int i5 = 0;
        int i6 = 2;
        int i7 = 0;
        while (i5 < i4) {
            float[] fArr = this.valueChannel.data;
            float[] fArr2 = this.interpolationChannel.data;
            fArr[i5] = fArr2[i7] + (fArr2[i7 + 1] * this.value.getScale(this.lifeChannel.data[i6]));
            i5 += this.valueChannel.strideSize;
            i7 += this.interpolationChannel.strideSize;
            i6 += this.lifeChannel.strideSize;
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
    public void write(Json json) {
        json.writeValue(Application.s("ࡒ"), this.value);
    }
}
