package com.badlogic.gdx.graphics.g3d.particles.influencers;

import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
import com.badlogic.gdx.graphics.g3d.particles.ParticleChannels;
import com.badlogic.gdx.graphics.g3d.particles.ParticleController;
import com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.google.android.play.core.common.Application;
import java.util.Arrays;

/* loaded from: classes.dex */
public class DynamicsInfluencer extends Influencer {
    private ParallelArray.FloatChannel accellerationChannel;
    private ParallelArray.FloatChannel angularVelocityChannel;
    boolean has2dAngularVelocity;
    boolean has3dAngularVelocity;
    boolean hasAcceleration;
    private ParallelArray.FloatChannel positionChannel;
    private ParallelArray.FloatChannel previousPositionChannel;
    private ParallelArray.FloatChannel rotationChannel;
    public Array<DynamicsModifier> velocities;

    public DynamicsInfluencer() {
        this.velocities = new Array<>(true, 3, DynamicsModifier.class);
    }

    public DynamicsInfluencer(DynamicsInfluencer dynamicsInfluencer) {
        this((DynamicsModifier[]) dynamicsInfluencer.velocities.toArray(DynamicsModifier.class));
    }

    public DynamicsInfluencer(DynamicsModifier... dynamicsModifierArr) {
        this.velocities = new Array<>(true, dynamicsModifierArr.length, DynamicsModifier.class);
        for (DynamicsModifier dynamicsModifier : dynamicsModifierArr) {
            this.velocities.add((DynamicsModifier) dynamicsModifier.copy());
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void activateParticles(int i4, int i5) {
        if (this.hasAcceleration) {
            int i6 = this.positionChannel.strideSize;
            int i7 = i4 * i6;
            int i8 = (i6 * i5) + i7;
            while (i7 < i8) {
                float[] fArr = this.previousPositionChannel.data;
                ParallelArray.FloatChannel floatChannel = this.positionChannel;
                float[] fArr2 = floatChannel.data;
                fArr[i7] = fArr2[i7];
                int i9 = i7 + 1;
                fArr[i9] = fArr2[i9];
                int i10 = i7 + 2;
                fArr[i10] = fArr2[i10];
                i7 += floatChannel.strideSize;
            }
        }
        if (this.has2dAngularVelocity) {
            int i11 = this.rotationChannel.strideSize;
            int i12 = i4 * i11;
            int i13 = (i11 * i5) + i12;
            while (i12 < i13) {
                ParallelArray.FloatChannel floatChannel2 = this.rotationChannel;
                float[] fArr3 = floatChannel2.data;
                fArr3[i12] = 1.0f;
                fArr3[i12 + 1] = 0.0f;
                i12 += floatChannel2.strideSize;
            }
        } else if (this.has3dAngularVelocity) {
            int i14 = this.rotationChannel.strideSize;
            int i15 = i4 * i14;
            int i16 = (i14 * i5) + i15;
            while (i15 < i16) {
                ParallelArray.FloatChannel floatChannel3 = this.rotationChannel;
                float[] fArr4 = floatChannel3.data;
                fArr4[i15] = 0.0f;
                fArr4[i15 + 1] = 0.0f;
                fArr4[i15 + 2] = 0.0f;
                fArr4[i15 + 3] = 1.0f;
                i15 += floatChannel3.strideSize;
            }
        }
        int i17 = 0;
        while (true) {
            Array<DynamicsModifier> array = this.velocities;
            if (i17 >= array.size) {
                return;
            }
            array.items[i17].activateParticles(i4, i5);
            i17++;
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void allocateChannels() {
        int i4 = 0;
        while (true) {
            Array<DynamicsModifier> array = this.velocities;
            if (i4 >= array.size) {
                break;
            }
            array.items[i4].allocateChannels();
            i4++;
        }
        ParallelArray.FloatChannel floatChannel = (ParallelArray.FloatChannel) this.controller.particles.getChannel(ParticleChannels.Acceleration);
        this.accellerationChannel = floatChannel;
        boolean z4 = floatChannel != null;
        this.hasAcceleration = z4;
        if (z4) {
            this.positionChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Position);
            this.previousPositionChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.PreviousPosition);
        }
        ParallelArray.FloatChannel floatChannel2 = (ParallelArray.FloatChannel) this.controller.particles.getChannel(ParticleChannels.AngularVelocity2D);
        this.angularVelocityChannel = floatChannel2;
        boolean z5 = floatChannel2 != null;
        this.has2dAngularVelocity = z5;
        if (z5) {
            this.rotationChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Rotation2D);
            this.has3dAngularVelocity = false;
            return;
        }
        ParallelArray.FloatChannel floatChannel3 = (ParallelArray.FloatChannel) this.controller.particles.getChannel(ParticleChannels.AngularVelocity3D);
        this.angularVelocityChannel = floatChannel3;
        boolean z6 = floatChannel3 != null;
        this.has3dAngularVelocity = z6;
        if (z6) {
            this.rotationChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Rotation3D);
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public DynamicsInfluencer copy() {
        return new DynamicsInfluencer(this);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void init() {
        int i4 = 0;
        while (true) {
            Array<DynamicsModifier> array = this.velocities;
            if (i4 >= array.size) {
                return;
            }
            array.items[i4].init();
            i4++;
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
    public void read(Json json, JsonValue jsonValue) {
        this.velocities.addAll((Array<? extends DynamicsModifier>) json.readValue(Application.s("ࡇ"), Array.class, DynamicsModifier.class, jsonValue));
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void set(ParticleController particleController) {
        super.set(particleController);
        int i4 = 0;
        while (true) {
            Array<DynamicsModifier> array = this.velocities;
            if (i4 >= array.size) {
                return;
            }
            array.items[i4].set(particleController);
            i4++;
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void update() {
        if (this.hasAcceleration) {
            ParallelArray.FloatChannel floatChannel = this.accellerationChannel;
            Arrays.fill(floatChannel.data, 0, this.controller.particles.size * floatChannel.strideSize, 0.0f);
        }
        if (this.has2dAngularVelocity || this.has3dAngularVelocity) {
            ParallelArray.FloatChannel floatChannel2 = this.angularVelocityChannel;
            Arrays.fill(floatChannel2.data, 0, this.controller.particles.size * floatChannel2.strideSize, 0.0f);
        }
        int i4 = 0;
        while (true) {
            Array<DynamicsModifier> array = this.velocities;
            if (i4 >= array.size) {
                break;
            }
            array.items[i4].update();
            i4++;
        }
        if (this.hasAcceleration) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                ParticleController particleController = this.controller;
                if (i5 >= particleController.particles.size) {
                    break;
                }
                ParallelArray.FloatChannel floatChannel3 = this.positionChannel;
                float[] fArr = floatChannel3.data;
                float f4 = fArr[i6];
                int i7 = i6 + 1;
                float f5 = fArr[i7];
                int i8 = i6 + 2;
                float f6 = fArr[i8];
                float[] fArr2 = this.previousPositionChannel.data;
                float f7 = (f4 * 2.0f) - fArr2[i6];
                float[] fArr3 = this.accellerationChannel.data;
                float f8 = fArr3[i6];
                float f9 = particleController.deltaTimeSqr;
                fArr[i6] = f7 + (f8 * f9);
                fArr[i7] = ((f5 * 2.0f) - fArr2[i7]) + (fArr3[i7] * f9);
                fArr[i8] = ((2.0f * f6) - fArr2[i8]) + (fArr3[i8] * f9);
                fArr2[i6] = f4;
                fArr2[i7] = f5;
                fArr2[i8] = f6;
                i5++;
                i6 += floatChannel3.strideSize;
            }
        }
        if (!this.has2dAngularVelocity) {
            if (this.has3dAngularVelocity) {
                int i9 = 0;
                int i10 = 0;
                int i11 = 0;
                while (i10 < this.controller.particles.size) {
                    float[] fArr4 = this.angularVelocityChannel.data;
                    float f10 = fArr4[i11];
                    float f11 = fArr4[i11 + 1];
                    float f12 = fArr4[i11 + 2];
                    float[] fArr5 = this.rotationChannel.data;
                    float f13 = fArr5[i9];
                    int i12 = i9 + 1;
                    float f14 = fArr5[i12];
                    int i13 = i9 + 2;
                    float f15 = fArr5[i13];
                    int i14 = i9 + 3;
                    float f16 = fArr5[i14];
                    Quaternion quaternion = ParticleControllerComponent.TMP_Q;
                    quaternion.set(f10, f11, f12, 0.0f).mul(f13, f14, f15, f16).mul(this.controller.deltaTime * 0.5f).add(f13, f14, f15, f16).nor();
                    ParallelArray.FloatChannel floatChannel4 = this.rotationChannel;
                    float[] fArr6 = floatChannel4.data;
                    fArr6[i9] = quaternion.f8833x;
                    fArr6[i12] = quaternion.f8834y;
                    fArr6[i13] = quaternion.f8835z;
                    fArr6[i14] = quaternion.f8832w;
                    i10++;
                    i9 += floatChannel4.strideSize;
                    i11 += this.angularVelocityChannel.strideSize;
                }
                return;
            }
            return;
        }
        int i15 = 0;
        int i16 = 0;
        while (true) {
            ParticleController particleController2 = this.controller;
            if (i15 >= particleController2.particles.size) {
                return;
            }
            float f17 = this.angularVelocityChannel.data[i15] * particleController2.deltaTime;
            if (f17 != 0.0f) {
                float cosDeg = MathUtils.cosDeg(f17);
                float sinDeg = MathUtils.sinDeg(f17);
                float[] fArr7 = this.rotationChannel.data;
                float f18 = fArr7[i16];
                int i17 = i16 + 1;
                float f19 = fArr7[i17];
                fArr7[i16] = (f18 * cosDeg) - (f19 * sinDeg);
                fArr7[i17] = (f19 * cosDeg) + (f18 * sinDeg);
            }
            i15++;
            i16 += this.rotationChannel.strideSize;
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
    public void write(Json json) {
        json.writeValue(Application.s("ࡇ"), this.velocities, Array.class, DynamicsModifier.class);
    }
}
