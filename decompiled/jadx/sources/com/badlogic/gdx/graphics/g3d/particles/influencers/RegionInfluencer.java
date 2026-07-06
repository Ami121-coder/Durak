package com.badlogic.gdx.graphics.g3d.particles.influencers;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g3d.particles.ParallelArray;
import com.badlogic.gdx.graphics.g3d.particles.ParticleChannels;
import com.badlogic.gdx.graphics.g3d.particles.ResourceData;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonValue;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public abstract class RegionInfluencer extends Influencer {
    private static final String ASSET_DATA = Application.s("ࡐ");
    public String atlasName;
    ParallelArray.FloatChannel regionChannel;
    public Array<AspectTextureRegion> regions;

    /* loaded from: classes.dex */
    public static class Animated extends RegionInfluencer {
        ParallelArray.FloatChannel lifeChannel;

        public Animated() {
        }

        public Animated(Texture texture) {
            super(texture);
        }

        public Animated(TextureRegion textureRegion) {
            super(textureRegion);
        }

        public Animated(Animated animated) {
            super(animated);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.influencers.RegionInfluencer, com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void allocateChannels() {
            super.allocateChannels();
            this.lifeChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.Life);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public Animated copy() {
            return new Animated(this);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void update() {
            int i4 = this.controller.particles.size * this.regionChannel.strideSize;
            int i5 = 0;
            int i6 = 2;
            while (i5 < i4) {
                AspectTextureRegion aspectTextureRegion = this.regions.get((int) (this.lifeChannel.data[i6] * (r3.size - 1)));
                ParallelArray.FloatChannel floatChannel = this.regionChannel;
                float[] fArr = floatChannel.data;
                fArr[i5] = aspectTextureRegion.f8795u;
                fArr[i5 + 1] = aspectTextureRegion.f8796v;
                fArr[i5 + 2] = aspectTextureRegion.u2;
                fArr[i5 + 3] = aspectTextureRegion.f8797v2;
                fArr[i5 + 4] = 0.5f;
                fArr[i5 + 5] = aspectTextureRegion.halfInvAspectRatio;
                i5 += floatChannel.strideSize;
                i6 += this.lifeChannel.strideSize;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class AspectTextureRegion {
        public float halfInvAspectRatio;
        public String imageName;

        /* renamed from: u, reason: collision with root package name */
        public float f8795u;
        public float u2;

        /* renamed from: v, reason: collision with root package name */
        public float f8796v;

        /* renamed from: v2, reason: collision with root package name */
        public float f8797v2;

        public AspectTextureRegion() {
        }

        public AspectTextureRegion(TextureRegion textureRegion) {
            set(textureRegion);
        }

        public AspectTextureRegion(AspectTextureRegion aspectTextureRegion) {
            set(aspectTextureRegion);
        }

        public void set(TextureRegion textureRegion) {
            this.f8795u = textureRegion.getU();
            this.f8796v = textureRegion.getV();
            this.u2 = textureRegion.getU2();
            this.f8797v2 = textureRegion.getV2();
            this.halfInvAspectRatio = (textureRegion.getRegionHeight() / textureRegion.getRegionWidth()) * 0.5f;
            if (textureRegion instanceof TextureAtlas.AtlasRegion) {
                this.imageName = ((TextureAtlas.AtlasRegion) textureRegion).name;
            }
        }

        public void set(AspectTextureRegion aspectTextureRegion) {
            this.f8795u = aspectTextureRegion.f8795u;
            this.f8796v = aspectTextureRegion.f8796v;
            this.u2 = aspectTextureRegion.u2;
            this.f8797v2 = aspectTextureRegion.f8797v2;
            this.halfInvAspectRatio = aspectTextureRegion.halfInvAspectRatio;
            this.imageName = aspectTextureRegion.imageName;
        }

        public void updateUV(TextureAtlas textureAtlas) {
            String str = this.imageName;
            if (str == null) {
                return;
            }
            TextureAtlas.AtlasRegion findRegion = textureAtlas.findRegion(str);
            this.f8795u = findRegion.getU();
            this.f8796v = findRegion.getV();
            this.u2 = findRegion.getU2();
            this.f8797v2 = findRegion.getV2();
            this.halfInvAspectRatio = (findRegion.getRegionHeight() / findRegion.getRegionWidth()) * 0.5f;
        }
    }

    /* loaded from: classes.dex */
    public static class Random extends RegionInfluencer {
        public Random() {
        }

        public Random(Texture texture) {
            super(texture);
        }

        public Random(TextureRegion textureRegion) {
            super(textureRegion);
        }

        public Random(Random random) {
            super(random);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void activateParticles(int i4, int i5) {
            int i6 = this.regionChannel.strideSize;
            int i7 = i4 * i6;
            int i8 = (i5 * i6) + i7;
            while (i7 < i8) {
                AspectTextureRegion random = this.regions.random();
                ParallelArray.FloatChannel floatChannel = this.regionChannel;
                float[] fArr = floatChannel.data;
                fArr[i7] = random.f8795u;
                fArr[i7 + 1] = random.f8796v;
                fArr[i7 + 2] = random.u2;
                fArr[i7 + 3] = random.f8797v2;
                fArr[i7 + 4] = 0.5f;
                fArr[i7 + 5] = random.halfInvAspectRatio;
                i7 += floatChannel.strideSize;
            }
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public Random copy() {
            return new Random(this);
        }
    }

    /* loaded from: classes.dex */
    public static class Single extends RegionInfluencer {
        public Single() {
        }

        public Single(Texture texture) {
            super(texture);
        }

        public Single(TextureRegion textureRegion) {
            super(textureRegion);
        }

        public Single(Single single) {
            super(single);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public Single copy() {
            return new Single(this);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
        public void init() {
            int i4 = 0;
            AspectTextureRegion aspectTextureRegion = this.regions.items[0];
            int i5 = this.controller.emitter.maxParticleCount * this.regionChannel.strideSize;
            while (i4 < i5) {
                ParallelArray.FloatChannel floatChannel = this.regionChannel;
                float[] fArr = floatChannel.data;
                fArr[i4] = aspectTextureRegion.f8795u;
                fArr[i4 + 1] = aspectTextureRegion.f8796v;
                fArr[i4 + 2] = aspectTextureRegion.u2;
                fArr[i4 + 3] = aspectTextureRegion.f8797v2;
                fArr[i4 + 4] = 0.5f;
                fArr[i4 + 5] = aspectTextureRegion.halfInvAspectRatio;
                i4 += floatChannel.strideSize;
            }
        }
    }

    public RegionInfluencer() {
        this(1);
        AspectTextureRegion aspectTextureRegion = new AspectTextureRegion();
        aspectTextureRegion.f8796v = 0.0f;
        aspectTextureRegion.f8795u = 0.0f;
        aspectTextureRegion.f8797v2 = 1.0f;
        aspectTextureRegion.u2 = 1.0f;
        aspectTextureRegion.halfInvAspectRatio = 0.5f;
        this.regions.add(aspectTextureRegion);
    }

    public RegionInfluencer(int i4) {
        this.regions = new Array<>(false, i4, AspectTextureRegion.class);
    }

    public RegionInfluencer(Texture texture) {
        this(new TextureRegion(texture));
    }

    public RegionInfluencer(RegionInfluencer regionInfluencer) {
        this(regionInfluencer.regions.size);
        this.regions.ensureCapacity(regionInfluencer.regions.size);
        int i4 = 0;
        while (true) {
            Array<AspectTextureRegion> array = regionInfluencer.regions;
            if (i4 >= array.size) {
                return;
            }
            this.regions.add(new AspectTextureRegion(array.get(i4)));
            i4++;
        }
    }

    public RegionInfluencer(TextureRegion... textureRegionArr) {
        setAtlasName(null);
        this.regions = new Array<>(false, textureRegionArr.length, AspectTextureRegion.class);
        add(textureRegionArr);
    }

    public void add(TextureRegion... textureRegionArr) {
        this.regions.ensureCapacity(textureRegionArr.length);
        for (TextureRegion textureRegion : textureRegionArr) {
            this.regions.add(new AspectTextureRegion(textureRegion));
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent
    public void allocateChannels() {
        this.regionChannel = (ParallelArray.FloatChannel) this.controller.particles.addChannel(ParticleChannels.TextureRegion);
    }

    public void clear() {
        this.atlasName = null;
        this.regions.clear();
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.graphics.g3d.particles.ResourceData.Configurable
    public void load(AssetManager assetManager, ResourceData resourceData) {
        super.load(assetManager, resourceData);
        ResourceData.SaveData saveData = resourceData.getSaveData(Application.s("ࡐ"));
        if (saveData == null) {
            return;
        }
        TextureAtlas textureAtlas = (TextureAtlas) assetManager.get(saveData.loadAsset());
        Array.ArrayIterator<AspectTextureRegion> it = this.regions.iterator();
        while (it.hasNext()) {
            it.next().updateUV(textureAtlas);
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
    public void read(Json json, JsonValue jsonValue) {
        this.regions.clear();
        this.regions.addAll((Array<? extends AspectTextureRegion>) json.readValue(Application.s("ࡑ"), Array.class, AspectTextureRegion.class, jsonValue));
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.graphics.g3d.particles.ResourceData.Configurable
    public void save(AssetManager assetManager, ResourceData resourceData) {
        super.save(assetManager, resourceData);
        if (this.atlasName != null) {
            String s4 = Application.s("ࡐ");
            ResourceData.SaveData saveData = resourceData.getSaveData(s4);
            if (saveData == null) {
                saveData = resourceData.createSaveData(s4);
            }
            saveData.saveAsset(this.atlasName, TextureAtlas.class);
        }
    }

    public void setAtlasName(String str) {
        this.atlasName = str;
    }

    @Override // com.badlogic.gdx.graphics.g3d.particles.ParticleControllerComponent, com.badlogic.gdx.utils.Json.Serializable
    public void write(Json json) {
        json.writeValue(Application.s("ࡑ"), this.regions, Array.class, AspectTextureRegion.class);
    }
}
