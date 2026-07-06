package com.badlogic.gdx.graphics.g3d.particles.influencers;

import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
import com.badlogic.gdx.graphics.g3d.particles.ParticleChannels;
import com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent;
import com.badlogic.gdx.graphics.g3d.particles.values.ScaledNumericValue;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Quaternion;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public abstract class DynamicsModifier extends Influencer {
    public boolean isGlobal;
    protected ParallelArray.FloatChannel lifeChannel;
    protected static final Vector3 TMP_V1 = new Vector3();
    protected static final Vector3 TMP_V2 = new Vector3();
    protected static final Vector3 TMP_V3 = new Vector3();
    protected static final Quaternion TMP_Q = new Quaternion();

    /* loaded from: classes.dex */
    public static abstract class Angular extends Strength {
        protected ParallelArray.FloatChannel angularChannel;
        public ScaledNumericValue phiValue;
        public ScaledNumericValue thetaValue;

        public Angular() {
            this.thetaValue = new ScaledNumericValue();
            this.phiValue = new ScaledNumericValue();
        }

        public Angular(Angular angular) {
            super(angular);
            this.thetaValue = new ScaledNumericValue();
            this.phiValue = new ScaledNumericValue();
            this.thetaValue.load(angular.thetaValue);
            this.phiValue.load(angular.phiValue);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Strength, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void activateParticles(int i4, int i5) {
            super.activateParticles(i4, i5);
            int i6 = this.angularChannel.strideSize;
            int i7 = i4 * i6;
            int i8 = (i5 * i6) + i7;
            while (i7 < i8) {
                float newLowValue = this.thetaValue.newLowValue();
                float newHighValue = this.thetaValue.newHighValue();
                if (!this.thetaValue.isRelative()) {
                    newHighValue -= newLowValue;
                }
                float[] fArr = this.angularChannel.data;
                fArr[i7] = newLowValue;
                fArr[i7 + 1] = newHighValue;
                float newLowValue2 = this.phiValue.newLowValue();
                float newHighValue2 = this.phiValue.newHighValue();
                if (!this.phiValue.isRelative()) {
                    newHighValue2 -= newLowValue2;
                }
                ParallelArray.FloatChannel floatChannel = this.angularChannel;
                float[] fArr2 = floatChannel.data;
                fArr2[i7 + 2] = newLowValue2;
                fArr2[i7 + 3] = newHighValue2;
                i7 += floatChannel.strideSize;
            }
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Strength, com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void allocateChannels() {
            super.allocateChannels();
            ParallelArray.ChannelDescriptor channelDescriptor = ParticleChannels.Interpolation4;
            channelDescriptor.id = this.controller.particleChannels.newId();
            this.angularChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(channelDescriptor);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Strength, com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
        public void read(Json json, JsonValue jsonValue) {
            super.read(json, jsonValue);
            this.thetaValue = (ScaledNumericValue) json.readValue(Application.s("ࡊ"), ScaledNumericValue.class, jsonValue);
            this.phiValue = (ScaledNumericValue) json.readValue(Application.s("ࡋ"), ScaledNumericValue.class, jsonValue);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Strength, com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
        public void write(Json json) {
            super.write(json);
            json.writeValue(Application.s("ࡊ"), this.thetaValue);
            json.writeValue(Application.s("ࡋ"), this.phiValue);
        }
    }

    /* loaded from: classes.dex */
    public static class BrownianAcceleration extends Strength {
        ParallelArray.FloatChannel accelerationChannel;

        public BrownianAcceleration() {
        }

        public BrownianAcceleration(BrownianAcceleration brownianAcceleration) {
            super(brownianAcceleration);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Strength, com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void allocateChannels() {
            super.allocateChannels();
            this.accelerationChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Acceleration);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public BrownianAcceleration copy() {
            return new BrownianAcceleration(this);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void update() {
            int i4 = this.controller.particles.size;
            int i5 = 2;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            while (i6 < i4) {
                float[] fArr = this.strengthChannel.data;
                float scale = fArr[i7] + (fArr[i7 + 1] * this.strengthValue.getScale(this.lifeChannel.data[i5]));
                Vector3 vector3 = DynamicsModifier.TMP_V3;
                vector3.set(MathUtils.random(-1.0f, 1.0f), MathUtils.random(-1.0f, 1.0f), MathUtils.random(-1.0f, 1.0f)).nor().scl(scale);
                ParallelArray.FloatChannel floatChannel = this.accelerationChannel;
                float[] fArr2 = floatChannel.data;
                fArr2[i8] = fArr2[i8] + vector3.f8840x;
                int i9 = i8 + 1;
                fArr2[i9] = fArr2[i9] + vector3.f8841y;
                int i10 = i8 + 2;
                fArr2[i10] = fArr2[i10] + vector3.f8842z;
                i6++;
                i7 += this.strengthChannel.strideSize;
                i8 += floatChannel.strideSize;
                i5 += this.lifeChannel.strideSize;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class CentripetalAcceleration extends Strength {
        ParallelArray.FloatChannel accelerationChannel;
        ParallelArray.FloatChannel positionChannel;

        public CentripetalAcceleration() {
        }

        public CentripetalAcceleration(CentripetalAcceleration centripetalAcceleration) {
            super(centripetalAcceleration);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Strength, com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void allocateChannels() {
            super.allocateChannels();
            this.accelerationChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Acceleration);
            this.positionChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Position);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public CentripetalAcceleration copy() {
            return new CentripetalAcceleration(this);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void update() {
            float f4;
            float f5;
            float f6;
            if (this.isGlobal) {
                f4 = 0.0f;
                f5 = 0.0f;
                f6 = 0.0f;
            } else {
                float[] fArr = this.controller.transform.val;
                f4 = fArr[12];
                f6 = fArr[13];
                f5 = fArr[14];
            }
            int i4 = this.controller.particles.size;
            int i5 = 2;
            int i6 = 0;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i6 < i4) {
                float[] fArr2 = this.strengthChannel.data;
                float scale = fArr2[i7] + (fArr2[i7 + 1] * this.strengthValue.getScale(this.lifeChannel.data[i5]));
                Vector3 vector3 = DynamicsModifier.TMP_V3;
                float[] fArr3 = this.positionChannel.data;
                vector3.set(fArr3[i8] - f4, fArr3[i8 + 1] - f6, fArr3[i8 + 2] - f5).nor().scl(scale);
                ParallelArray.FloatChannel floatChannel = this.accelerationChannel;
                float[] fArr4 = floatChannel.data;
                fArr4[i9] = fArr4[i9] + vector3.f8840x;
                int i10 = i9 + 1;
                fArr4[i10] = fArr4[i10] + vector3.f8841y;
                int i11 = i9 + 2;
                fArr4[i11] = fArr4[i11] + vector3.f8842z;
                i6++;
                i8 += this.positionChannel.strideSize;
                i7 += this.strengthChannel.strideSize;
                i9 += floatChannel.strideSize;
                i5 += this.lifeChannel.strideSize;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class FaceDirection extends DynamicsModifier {
        ParallelArray.FloatChannel accellerationChannel;
        ParallelArray.FloatChannel rotationChannel;

        public FaceDirection() {
        }

        public FaceDirection(FaceDirection faceDirection) {
            super(faceDirection);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void allocateChannels() {
            this.rotationChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Rotation3D);
            this.accellerationChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Acceleration);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public ParticleControllerComponent copy() {
            return new FaceDirection(this);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void update() {
            int i4 = this.controller.particles.size * this.rotationChannel.strideSize;
            int i5 = 0;
            int i6 = 0;
            while (i5 < i4) {
                Vector3 vector3 = DynamicsModifier.TMP_V1;
                float[] fArr = this.accellerationChannel.data;
                Vector3 nor = vector3.set(fArr[i6], fArr[i6 + 1], fArr[i6 + 2]).nor();
                Vector3 nor2 = DynamicsModifier.TMP_V2.set(vector3).crs(Vector3.Y).nor().crs(vector3).nor();
                Vector3 nor3 = DynamicsModifier.TMP_V3.set(nor2).crs(nor).nor();
                Quaternion quaternion = DynamicsModifier.TMP_Q;
                quaternion.setFromAxes(false, nor3.f8840x, nor2.f8840x, nor.f8840x, nor3.f8841y, nor2.f8841y, nor.f8841y, nor3.f8842z, nor2.f8842z, nor.f8842z);
                ParallelArray.FloatChannel floatChannel = this.rotationChannel;
                float[] fArr2 = floatChannel.data;
                fArr2[i5] = quaternion.f8833x;
                fArr2[i5 + 1] = quaternion.f8834y;
                fArr2[i5 + 2] = quaternion.f8835z;
                fArr2[i5 + 3] = quaternion.f8832w;
                i5 += floatChannel.strideSize;
                i6 += this.accellerationChannel.strideSize;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class PolarAcceleration extends Angular {
        ParallelArray.FloatChannel directionalVelocityChannel;

        public PolarAcceleration() {
        }

        public PolarAcceleration(PolarAcceleration polarAcceleration) {
            super(polarAcceleration);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Angular, com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Strength, com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void allocateChannels() {
            super.allocateChannels();
            this.directionalVelocityChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Acceleration);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public PolarAcceleration copy() {
            return new PolarAcceleration(this);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void update() {
            int i4 = this.controller.particles.size * this.directionalVelocityChannel.strideSize;
            int i5 = 0;
            int i6 = 0;
            int i7 = 2;
            int i8 = 0;
            while (i5 < i4) {
                float f4 = this.lifeChannel.data[i7];
                float[] fArr = this.strengthChannel.data;
                float scale = fArr[i8] + (fArr[i8 + 1] * this.strengthValue.getScale(f4));
                float[] fArr2 = this.angularChannel.data;
                float scale2 = fArr2[i6 + 2] + (fArr2[i6 + 3] * this.phiValue.getScale(f4));
                float[] fArr3 = this.angularChannel.data;
                float scale3 = fArr3[i6] + (fArr3[i6 + 1] * this.thetaValue.getScale(f4));
                float cosDeg = MathUtils.cosDeg(scale3);
                float sinDeg = MathUtils.sinDeg(scale3);
                float cosDeg2 = MathUtils.cosDeg(scale2);
                float sinDeg2 = MathUtils.sinDeg(scale2);
                Vector3 vector3 = DynamicsModifier.TMP_V3;
                vector3.set(cosDeg * sinDeg2, cosDeg2, sinDeg * sinDeg2).nor().scl(scale);
                if (!this.isGlobal) {
                    Matrix4 matrix4 = this.controller.transform;
                    Quaternion quaternion = DynamicsModifier.TMP_Q;
                    matrix4.getRotation(quaternion, true);
                    vector3.mul(quaternion);
                }
                ParallelArray.FloatChannel floatChannel = this.directionalVelocityChannel;
                float[] fArr4 = floatChannel.data;
                fArr4[i5] = fArr4[i5] + vector3.f8840x;
                int i9 = i5 + 1;
                fArr4[i9] = fArr4[i9] + vector3.f8841y;
                int i10 = i5 + 2;
                fArr4[i10] = fArr4[i10] + vector3.f8842z;
                i8 += this.strengthChannel.strideSize;
                i5 += floatChannel.strideSize;
                i6 += this.angularChannel.strideSize;
                i7 += this.lifeChannel.strideSize;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class Rotational2D extends Strength {
        ParallelArray.FloatChannel rotationalVelocity2dChannel;

        public Rotational2D() {
        }

        public Rotational2D(Rotational2D rotational2D) {
            super(rotational2D);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Strength, com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void allocateChannels() {
            super.allocateChannels();
            this.rotationalVelocity2dChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.AngularVelocity2D);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public Rotational2D copy() {
            return new Rotational2D(this);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void update() {
            int i4 = this.controller.particles.size * this.rotationalVelocity2dChannel.strideSize;
            int i5 = 0;
            int i6 = 2;
            int i7 = 0;
            while (i5 < i4) {
                float[] fArr = this.rotationalVelocity2dChannel.data;
                float f4 = fArr[i5];
                float[] fArr2 = this.strengthChannel.data;
                fArr[i5] = f4 + fArr2[i7] + (fArr2[i7 + 1] * this.strengthValue.getScale(this.lifeChannel.data[i6]));
                i7 += this.strengthChannel.strideSize;
                i5 += this.rotationalVelocity2dChannel.strideSize;
                i6 += this.lifeChannel.strideSize;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class Rotational3D extends Angular {
        ParallelArray.FloatChannel rotationChannel;
        ParallelArray.FloatChannel rotationalForceChannel;

        public Rotational3D() {
        }

        public Rotational3D(Rotational3D rotational3D) {
            super(rotational3D);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Angular, com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Strength, com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void allocateChannels() {
            super.allocateChannels();
            this.rotationChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Rotation3D);
            this.rotationalForceChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.AngularVelocity3D);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public Rotational3D copy() {
            return new Rotational3D(this);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void update() {
            int i4 = this.controller.particles.size * this.rotationalForceChannel.strideSize;
            int i5 = 0;
            int i6 = 0;
            int i7 = 2;
            int i8 = 0;
            while (i5 < i4) {
                float f4 = this.lifeChannel.data[i7];
                float[] fArr = this.strengthChannel.data;
                float scale = fArr[i8] + (fArr[i8 + 1] * this.strengthValue.getScale(f4));
                float[] fArr2 = this.angularChannel.data;
                float scale2 = fArr2[i6 + 2] + (fArr2[i6 + 3] * this.phiValue.getScale(f4));
                float[] fArr3 = this.angularChannel.data;
                float scale3 = fArr3[i6] + (fArr3[i6 + 1] * this.thetaValue.getScale(f4));
                float cosDeg = MathUtils.cosDeg(scale3);
                float sinDeg = MathUtils.sinDeg(scale3);
                float cosDeg2 = MathUtils.cosDeg(scale2);
                float sinDeg2 = MathUtils.sinDeg(scale2);
                Vector3 vector3 = DynamicsModifier.TMP_V3;
                vector3.set(cosDeg * sinDeg2, cosDeg2, sinDeg * sinDeg2);
                vector3.scl(scale * 0.017453292f);
                ParallelArray.FloatChannel floatChannel = this.rotationalForceChannel;
                float[] fArr4 = floatChannel.data;
                fArr4[i5] = fArr4[i5] + vector3.f8840x;
                int i9 = i5 + 1;
                fArr4[i9] = fArr4[i9] + vector3.f8841y;
                int i10 = i5 + 2;
                fArr4[i10] = fArr4[i10] + vector3.f8842z;
                i8 += this.strengthChannel.strideSize;
                i5 += floatChannel.strideSize;
                i6 += this.angularChannel.strideSize;
                i7 += this.lifeChannel.strideSize;
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class Strength extends DynamicsModifier {
        protected ParallelArray.FloatChannel strengthChannel;
        public ScaledNumericValue strengthValue;

        public Strength() {
            this.strengthValue = new ScaledNumericValue();
        }

        public Strength(Strength strength) {
            super(strength);
            ScaledNumericValue scaledNumericValue = new ScaledNumericValue();
            this.strengthValue = scaledNumericValue;
            scaledNumericValue.load(strength.strengthValue);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void activateParticles(int i4, int i5) {
            int i6 = this.strengthChannel.strideSize;
            int i7 = i4 * i6;
            int i8 = (i5 * i6) + i7;
            while (i7 < i8) {
                float newLowValue = this.strengthValue.newLowValue();
                float newHighValue = this.strengthValue.newHighValue();
                if (!this.strengthValue.isRelative()) {
                    newHighValue -= newLowValue;
                }
                ParallelArray.FloatChannel floatChannel = this.strengthChannel;
                float[] fArr = floatChannel.data;
                fArr[i7] = newLowValue;
                fArr[i7 + 1] = newHighValue;
                i7 += floatChannel.strideSize;
            }
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void allocateChannels() {
            super.allocateChannels();
            ParallelArray.ChannelDescriptor channelDescriptor = ParticleChannels.Interpolation;
            channelDescriptor.id = this.controller.particleChannels.newId();
            this.strengthChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(channelDescriptor);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
        public void read(Json json, JsonValue jsonValue) {
            super.read(json, jsonValue);
            this.strengthValue = (ScaledNumericValue) json.readValue(Application.s("ࡉ"), ScaledNumericValue.class, jsonValue);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
        public void write(Json json) {
            super.write(json);
            json.writeValue(Application.s("ࡉ"), this.strengthValue);
        }
    }

    /* loaded from: classes.dex */
    public static class TangentialAcceleration extends Angular {
        ParallelArray.FloatChannel directionalVelocityChannel;
        ParallelArray.FloatChannel positionChannel;

        public TangentialAcceleration() {
        }

        public TangentialAcceleration(TangentialAcceleration tangentialAcceleration) {
            super(tangentialAcceleration);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Angular, com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier.Strength, com.badlogic.gdx.graphics.g3d.particles.influencers.DynamicsModifier, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void allocateChannels() {
            super.allocateChannels();
            this.directionalVelocityChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Acceleration);
            this.positionChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Position);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public TangentialAcceleration copy() {
            return new TangentialAcceleration(this);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void update() {
            int i4 = this.controller.particles.size * this.directionalVelocityChannel.strideSize;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            int i8 = 2;
            int i9 = 0;
            while (i5 < i4) {
                float f4 = this.lifeChannel.data[i8];
                float[] fArr = this.strengthChannel.data;
                float scale = fArr[i9] + (fArr[i9 + 1] * this.strengthValue.getScale(f4));
                float[] fArr2 = this.angularChannel.data;
                float scale2 = fArr2[i6 + 2] + (fArr2[i6 + 3] * this.phiValue.getScale(f4));
                float[] fArr3 = this.angularChannel.data;
                float scale3 = fArr3[i6] + (fArr3[i6 + 1] * this.thetaValue.getScale(f4));
                float cosDeg = MathUtils.cosDeg(scale3);
                float sinDeg = MathUtils.sinDeg(scale3);
                float cosDeg2 = MathUtils.cosDeg(scale2);
                float sinDeg2 = MathUtils.sinDeg(scale2);
                Vector3 vector3 = DynamicsModifier.TMP_V3;
                vector3.set(cosDeg * sinDeg2, cosDeg2, sinDeg * sinDeg2);
                Vector3 vector32 = DynamicsModifier.TMP_V1;
                float[] fArr4 = this.positionChannel.data;
                vector32.set(fArr4[i7], fArr4[i7 + 1], fArr4[i7 + 2]);
                if (!this.isGlobal) {
                    Matrix4 matrix4 = this.controller.transform;
                    Vector3 vector33 = DynamicsModifier.TMP_V2;
                    matrix4.getTranslation(vector33);
                    vector32.sub(vector33);
                    Matrix4 matrix42 = this.controller.transform;
                    Quaternion quaternion = DynamicsModifier.TMP_Q;
                    matrix42.getRotation(quaternion, true);
                    vector3.mul(quaternion);
                }
                vector3.crs(vector32).nor().scl(scale);
                ParallelArray.FloatChannel floatChannel = this.directionalVelocityChannel;
                float[] fArr5 = floatChannel.data;
                fArr5[i5] = fArr5[i5] + vector3.f8840x;
                int i10 = i5 + 1;
                fArr5[i10] = fArr5[i10] + vector3.f8841y;
                int i11 = i5 + 2;
                fArr5[i11] = fArr5[i11] + vector3.f8842z;
                i9 += this.strengthChannel.strideSize;
                i5 += floatChannel.strideSize;
                i6 += this.angularChannel.strideSize;
                i8 += this.lifeChannel.strideSize;
                i7 += this.positionChannel.strideSize;
            }
        }
    }

    public DynamicsModifier() {
        this.isGlobal = false;
    }

    public DynamicsModifier(DynamicsModifier dynamicsModifier) {
        this.isGlobal = false;
        this.isGlobal = dynamicsModifier.isGlobal;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void allocateChannels() {
        this.lifeChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Life);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
    public void read(Json json, JsonValue jsonValue) {
        super.read(json, jsonValue);
        this.isGlobal = ((Boolean) json.readValue(Application.s("ࡈ"), Boolean.TYPE, jsonValue)).booleanValue();
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
    public void write(Json json) {
        super.write(json);
        json.writeValue(Application.s("ࡈ"), Boolean.valueOf(this.isGlobal));
    }
}
