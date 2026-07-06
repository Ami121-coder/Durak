package com.badlogic.gdx.graphics.g3d.particles.renderers;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g3d.ModelInstance;
import com.badlogic.gdx.graphics.g3d.attributes.BlendingAttribute;
import com.badlogic.gdx.graphics.g3d.attributes.ColorAttribute;
import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
import com.badlogic.gdx.graphics.g3d.particles.ParticleChannels;
import com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent;
import com.badlogic.gdx.graphics.g3d.particles.batches.ModelInstanceParticleBatch;
import com.badlogic.gdx.graphics.g3d.particles.batches.ParticleBatch;

/* loaded from: classes.dex */
public class ModelInstanceRenderer extends ParticleControllerRenderer<ModelInstanceControllerRenderData, ModelInstanceParticleBatch> {
    private boolean hasColor;
    private boolean hasRotation;
    private boolean hasScale;

    public ModelInstanceRenderer() {
        super(new ModelInstanceControllerRenderData());
    }

    public ModelInstanceRenderer(ModelInstanceParticleBatch modelInstanceParticleBatch) {
        this();
        setBatch(modelInstanceParticleBatch);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void allocateChannels() {
        ((ModelInstanceControllerRenderData) this.renderData).positionChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Position);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public ParticleControllerComponent copy() {
        return new ModelInstanceRenderer((ModelInstanceParticleBatch) this.batch);
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void init() {
        ((ModelInstanceControllerRenderData) this.renderData).modelInstanceChannel = (ParallelArray.ObjectChannel) this.controller.particles.getChannel(ParticleChannels.ModelInstance);
        ((ModelInstanceControllerRenderData) this.renderData).colorChannel = (ParallelArray.FloatChannel) this.controller.particles.getChannel(ParticleChannels.Color);
        ((ModelInstanceControllerRenderData) this.renderData).scaleChannel = (ParallelArray.FloatChannel) this.controller.particles.getChannel(ParticleChannels.Scale);
        ((ModelInstanceControllerRenderData) this.renderData).rotationChannel = (ParallelArray.FloatChannel) this.controller.particles.getChannel(ParticleChannels.Rotation3D);
        D d3 = this.renderData;
        this.hasColor = ((ModelInstanceControllerRenderData) d3).colorChannel != null;
        this.hasScale = ((ModelInstanceControllerRenderData) d3).scaleChannel != null;
        this.hasRotation = ((ModelInstanceControllerRenderData) d3).rotationChannel != null;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.renderers.ParticleControllerRenderer
    public boolean isCompatible(ParticleBatch<?> particleBatch) {
        return particleBatch instanceof ModelInstanceParticleBatch;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.renderers.ParticleControllerRenderer, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void update() {
        float f4;
        float f5;
        float f6;
        float f7;
        int i4 = this.controller.particles.size;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i4) {
            D d3 = this.renderData;
            ModelInstance modelInstance = ((ModelInstanceControllerRenderData) d3).modelInstanceChannel.data[i5];
            float f8 = this.hasScale ? ((ModelInstanceControllerRenderData) d3).scaleChannel.data[i5] : 1.0f;
            if (this.hasRotation) {
                int i7 = ((ModelInstanceControllerRenderData) d3).rotationChannel.strideSize * i5;
                float f9 = ((ModelInstanceControllerRenderData) d3).rotationChannel.data[i7];
                float f10 = ((ModelInstanceControllerRenderData) d3).rotationChannel.data[i7 + 1];
                float f11 = ((ModelInstanceControllerRenderData) d3).rotationChannel.data[i7 + 2];
                f7 = ((ModelInstanceControllerRenderData) d3).rotationChannel.data[i7 + 3];
                f4 = f9;
                f5 = f10;
                f6 = f11;
            } else {
                f4 = 0.0f;
                f5 = 0.0f;
                f6 = 0.0f;
                f7 = 1.0f;
            }
            modelInstance.transform.set(((ModelInstanceControllerRenderData) d3).positionChannel.data[i6], ((ModelInstanceControllerRenderData) d3).positionChannel.data[i6 + 1], ((ModelInstanceControllerRenderData) d3).positionChannel.data[i6 + 2], f4, f5, f6, f7, f8, f8, f8);
            if (this.hasColor) {
                int i8 = ((ModelInstanceControllerRenderData) this.renderData).colorChannel.strideSize * i5;
                ColorAttribute colorAttribute = (ColorAttribute) modelInstance.materials.get(0).get(ColorAttribute.Diffuse);
                BlendingAttribute blendingAttribute = (BlendingAttribute) modelInstance.materials.get(0).get(BlendingAttribute.Type);
                Color color = colorAttribute.color;
                D d4 = this.renderData;
                color.f8773r = ((ModelInstanceControllerRenderData) d4).colorChannel.data[i8];
                color.f8772g = ((ModelInstanceControllerRenderData) d4).colorChannel.data[i8 + 1];
                color.f8771b = ((ModelInstanceControllerRenderData) d4).colorChannel.data[i8 + 2];
                if (blendingAttribute != null) {
                    blendingAttribute.opacity = ((ModelInstanceControllerRenderData) d4).colorChannel.data[i8 + 3];
                }
            }
            i5++;
            i6 += ((ModelInstanceControllerRenderData) this.renderData).positionChannel.strideSize;
        }
        super.update();
    }
}
