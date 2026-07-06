package com.badlogic.gdx.graphics.g3d.particles.influencers;

import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
import com.badlogic.gdx.graphics.g3d.particles.ParticleChannels;
import com.badlogic.gdx.graphics.g3d.particles.values.GradientColorValue;
import com.badlogic.gdx.graphics.g3d.particles.values.ScaledNumericValue;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public abstract class ColorInfluencer extends Influencer {
    ParallelArray.FloatChannel colorChannel;

    /* loaded from: classes.dex */
    public static class Random extends ColorInfluencer {
        ParallelArray.FloatChannel colorChannel;

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void activateParticles(int i4, int i5) {
            int i6 = this.colorChannel.strideSize;
            int i7 = i4 * i6;
            int i8 = (i5 * i6) + i7;
            while (i7 < i8) {
                this.colorChannel.data[i7] = MathUtils.random();
                this.colorChannel.data[i7 + 1] = MathUtils.random();
                this.colorChannel.data[i7 + 2] = MathUtils.random();
                this.colorChannel.data[i7 + 3] = MathUtils.random();
                i7 += this.colorChannel.strideSize;
            }
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.ColorInfluencer, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void allocateChannels() {
            this.colorChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Color);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public Random copy() {
            return new Random();
        }
    }

    /* loaded from: classes.dex */
    public static class Single extends ColorInfluencer {
        ParallelArray.FloatChannel alphaInterpolationChannel;
        public ScaledNumericValue alphaValue;
        public GradientColorValue colorValue;
        ParallelArray.FloatChannel lifeChannel;

        public Single() {
            this.colorValue = new GradientColorValue();
            ScaledNumericValue scaledNumericValue = new ScaledNumericValue();
            this.alphaValue = scaledNumericValue;
            scaledNumericValue.setHigh(1.0f);
        }

        public Single(Single single) {
            this();
            set(single);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void activateParticles(int i4, int i5) {
            int i6 = this.colorChannel.strideSize;
            int i7 = i4 * i6;
            int i8 = this.alphaInterpolationChannel.strideSize * i4;
            int i9 = (i4 * this.lifeChannel.strideSize) + 2;
            int i10 = (i5 * i6) + i7;
            while (i7 < i10) {
                float newLowValue = this.alphaValue.newLowValue();
                float newHighValue = this.alphaValue.newHighValue() - newLowValue;
                this.colorValue.getColor(0.0f, this.colorChannel.data, i7);
                this.colorChannel.data[i7 + 3] = (this.alphaValue.getScale(this.lifeChannel.data[i9]) * newHighValue) + newLowValue;
                ParallelArray.FloatChannel floatChannel = this.alphaInterpolationChannel;
                float[] fArr = floatChannel.data;
                fArr[i8] = newLowValue;
                fArr[i8 + 1] = newHighValue;
                i7 += this.colorChannel.strideSize;
                i8 += floatChannel.strideSize;
                i9 += this.lifeChannel.strideSize;
            }
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.ColorInfluencer, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void allocateChannels() {
            super.allocateChannels();
            ParallelArray.ChannelDescriptor channelDescriptor = ParticleChannels.Interpolation;
            channelDescriptor.id = this.controller.particleChannels.newId();
            this.alphaInterpolationChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(channelDescriptor);
            this.lifeChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Life);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public Single copy() {
            return new Single(this);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
        public void read(Json json, JsonValue jsonValue) {
            this.alphaValue = (ScaledNumericValue) json.readValue(Application.s("ࡅ"), ScaledNumericValue.class, jsonValue);
            this.colorValue = (GradientColorValue) json.readValue(Application.s("ࡆ"), GradientColorValue.class, jsonValue);
        }

        public void set(Single single) {
            this.colorValue.load(single.colorValue);
            this.alphaValue.load(single.alphaValue);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void update() {
            int i4 = this.controller.particles.size * this.colorChannel.strideSize;
            int i5 = 0;
            int i6 = 2;
            int i7 = 0;
            while (i5 < i4) {
                float f4 = this.lifeChannel.data[i6];
                this.colorValue.getColor(f4, this.colorChannel.data, i5);
                float[] fArr = this.alphaInterpolationChannel.data;
                this.colorChannel.data[i5 + 3] = fArr[i7] + (fArr[i7 + 1] * this.alphaValue.getScale(f4));
                i5 += this.colorChannel.strideSize;
                i7 += this.alphaInterpolationChannel.strideSize;
                i6 += this.lifeChannel.strideSize;
            }
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
        public void write(Json json) {
            json.writeValue(Application.s("ࡅ"), this.alphaValue);
            json.writeValue(Application.s("ࡆ"), this.colorValue);
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void allocateChannels() {
        this.colorChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Color);
    }
}
