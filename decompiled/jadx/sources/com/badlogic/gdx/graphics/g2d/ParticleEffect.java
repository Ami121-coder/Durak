package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.collision.BoundingBox;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.StreamUtils;
import com.google.android.play.core.common.Application;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Writer;

/* loaded from: classes.dex */
public class ParticleEffect implements Disposable {
    private BoundingBox bounds;
    private final Array<ParticleEmitter> emitters;
    protected float motionScale;
    private boolean ownsTexture;
    protected float xSizeScale;
    protected float ySizeScale;

    public ParticleEffect() {
        this.xSizeScale = 1.0f;
        this.ySizeScale = 1.0f;
        this.motionScale = 1.0f;
        this.emitters = new Array<>(8);
    }

    public ParticleEffect(ParticleEffect particleEffect) {
        this.xSizeScale = 1.0f;
        this.ySizeScale = 1.0f;
        this.motionScale = 1.0f;
        this.emitters = new Array<>(true, particleEffect.emitters.size);
        int i4 = particleEffect.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.emitters.add(newEmitter(particleEffect.emitters.get(i5)));
        }
    }

    public void allowCompletion() {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.emitters.get(i5).allowCompletion();
        }
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        if (this.ownsTexture) {
            int i4 = this.emitters.size;
            for (int i5 = 0; i5 < i4; i5++) {
                Array.ArrayIterator<Sprite> it = this.emitters.get(i5).getSprites().iterator();
                while (it.hasNext()) {
                    it.next().getTexture().dispose();
                }
            }
        }
    }

    public void draw(Batch batch) {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.emitters.get(i5).draw(batch);
        }
    }

    public void draw(Batch batch, float f4) {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.emitters.get(i5).draw(batch, f4);
        }
    }

    public ParticleEmitter findEmitter(String str) {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            ParticleEmitter particleEmitter = this.emitters.get(i5);
            if (particleEmitter.getName().equals(str)) {
                return particleEmitter;
            }
        }
        return null;
    }

    public void flipY() {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.emitters.get(i5).flipY();
        }
    }

    public BoundingBox getBoundingBox() {
        if (this.bounds == null) {
            this.bounds = new BoundingBox();
        }
        BoundingBox boundingBox = this.bounds;
        boundingBox.inf();
        Array.ArrayIterator<ParticleEmitter> it = this.emitters.iterator();
        while (it.hasNext()) {
            boundingBox.ext(it.next().getBoundingBox());
        }
        return boundingBox;
    }

    public Array<ParticleEmitter> getEmitters() {
        return this.emitters;
    }

    public boolean isComplete() {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            if (!this.emitters.get(i5).isComplete()) {
                return false;
            }
        }
        return true;
    }

    public void load(FileHandle fileHandle, FileHandle fileHandle2) {
        loadEmitters(fileHandle);
        loadEmitterImages(fileHandle2);
    }

    public void load(FileHandle fileHandle, TextureAtlas textureAtlas) {
        load(fileHandle, textureAtlas, null);
    }

    public void load(FileHandle fileHandle, TextureAtlas textureAtlas, String str) {
        loadEmitters(fileHandle);
        loadEmitterImages(textureAtlas, str);
    }

    public void loadEmitterImages(FileHandle fileHandle) {
        this.ownsTexture = true;
        ObjectMap objectMap = new ObjectMap(this.emitters.size);
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            ParticleEmitter particleEmitter = this.emitters.get(i5);
            if (particleEmitter.getImagePaths().size != 0) {
                Array<Sprite> array = new Array<>();
                Array.ArrayIterator<String> it = particleEmitter.getImagePaths().iterator();
                while (it.hasNext()) {
                    String name = new File(it.next().replace('\\', '/')).getName();
                    Sprite sprite = (Sprite) objectMap.get(name);
                    if (sprite == null) {
                        sprite = new Sprite(loadTexture(fileHandle.child(name)));
                        objectMap.put(name, sprite);
                    }
                    array.add(sprite);
                }
                particleEmitter.setSprites(array);
            }
        }
    }

    public void loadEmitterImages(TextureAtlas textureAtlas) {
        loadEmitterImages(textureAtlas, null);
    }

    public void loadEmitterImages(TextureAtlas textureAtlas, String str) {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            ParticleEmitter particleEmitter = this.emitters.get(i5);
            if (particleEmitter.getImagePaths().size != 0) {
                Array<Sprite> array = new Array<>();
                Array.ArrayIterator<String> it = particleEmitter.getImagePaths().iterator();
                while (it.hasNext()) {
                    String name = new File(it.next().replace('\\', '/')).getName();
                    int lastIndexOf = name.lastIndexOf(46);
                    if (lastIndexOf != -1) {
                        name = name.substring(0, lastIndexOf);
                    }
                    if (str != null) {
                        name = str + name;
                    }
                    Sprite createSprite = textureAtlas.createSprite(name);
                    if (createSprite == null) {
                        throw new IllegalArgumentException(Application.s("ٯ") + name);
                    }
                    array.add(createSprite);
                }
                particleEmitter.setSprites(array);
            }
        }
    }

    public void loadEmitters(FileHandle fileHandle) {
        InputStream read = fileHandle.read();
        this.emitters.clear();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(read), 512);
                do {
                    try {
                        this.emitters.add(newEmitter(bufferedReader2));
                    } catch (IOException e4) {
                        e = e4;
                        bufferedReader = bufferedReader2;
                        throw new GdxRuntimeException(Application.s("ٰ") + fileHandle, e);
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        StreamUtils.closeQuietly(bufferedReader);
                        throw th;
                    }
                } while (bufferedReader2.readLine() != null);
                StreamUtils.closeQuietly(bufferedReader2);
            } catch (IOException e5) {
                e = e5;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    protected Texture loadTexture(FileHandle fileHandle) {
        return new Texture(fileHandle, false);
    }

    protected ParticleEmitter newEmitter(ParticleEmitter particleEmitter) {
        return new ParticleEmitter(particleEmitter);
    }

    protected ParticleEmitter newEmitter(BufferedReader bufferedReader) {
        return new ParticleEmitter(bufferedReader);
    }

    public void preAllocateParticles() {
        Array.ArrayIterator<ParticleEmitter> it = this.emitters.iterator();
        while (it.hasNext()) {
            it.next().preAllocateParticles();
        }
    }

    public void reset() {
        reset(true, true);
    }

    public void reset(boolean z4) {
        reset(z4, true);
    }

    public void reset(boolean z4, boolean z5) {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.emitters.get(i5).reset(z5);
        }
        if (z4) {
            float f4 = this.xSizeScale;
            if (f4 == 1.0f && this.ySizeScale == 1.0f && this.motionScale == 1.0f) {
                return;
            }
            scaleEffect(1.0f / f4, 1.0f / this.ySizeScale, 1.0f / this.motionScale);
            this.motionScale = 1.0f;
            this.ySizeScale = 1.0f;
            this.xSizeScale = 1.0f;
        }
    }

    public void save(Writer writer) {
        int i4 = this.emitters.size;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i4) {
            ParticleEmitter particleEmitter = this.emitters.get(i5);
            int i7 = i6 + 1;
            if (i6 > 0) {
                writer.write(Application.s("ٱ"));
            }
            particleEmitter.save(writer);
            i5++;
            i6 = i7;
        }
    }

    public void scaleEffect(float f4) {
        scaleEffect(f4, f4, f4);
    }

    public void scaleEffect(float f4, float f5) {
        scaleEffect(f4, f4, f5);
    }

    public void scaleEffect(float f4, float f5, float f6) {
        this.xSizeScale *= f4;
        this.ySizeScale *= f5;
        this.motionScale *= f6;
        Array.ArrayIterator<ParticleEmitter> it = this.emitters.iterator();
        while (it.hasNext()) {
            ParticleEmitter next = it.next();
            next.scaleSize(f4, f5);
            next.scaleMotion(f6);
        }
    }

    public void setDuration(int i4) {
        int i5 = this.emitters.size;
        for (int i6 = 0; i6 < i5; i6++) {
            ParticleEmitter particleEmitter = this.emitters.get(i6);
            particleEmitter.setContinuous(false);
            particleEmitter.duration = i4;
            particleEmitter.durationTimer = 0.0f;
        }
    }

    public void setEmittersCleanUpBlendFunction(boolean z4) {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.emitters.get(i5).setCleansUpBlendFunction(z4);
        }
    }

    public void setFlip(boolean z4, boolean z5) {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.emitters.get(i5).setFlip(z4, z5);
        }
    }

    public void setPosition(float f4, float f5) {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.emitters.get(i5).setPosition(f4, f5);
        }
    }

    public void start() {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.emitters.get(i5).start();
        }
    }

    public void update(float f4) {
        int i4 = this.emitters.size;
        for (int i5 = 0; i5 < i4; i5++) {
            this.emitters.get(i5).update(f4);
        }
    }
}
