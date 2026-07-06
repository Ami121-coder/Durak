package com.badlogic.gdx.graphics.g2d;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.utils.Array;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class DistanceFieldFont extends BitmapFont {
    private float distanceFieldSmoothing;

    /* loaded from: classes.dex */
    private static class DistanceFieldFontCache extends BitmapFontCache {
        public DistanceFieldFontCache(DistanceFieldFont distanceFieldFont) {
            super(distanceFieldFont, distanceFieldFont.usesIntegerPositions());
        }

        public DistanceFieldFontCache(DistanceFieldFont distanceFieldFont, boolean z4) {
            super(distanceFieldFont, z4);
        }

        private float getSmoothingFactor() {
            DistanceFieldFont distanceFieldFont = (DistanceFieldFont) super.getFont();
            return distanceFieldFont.getDistanceFieldSmoothing() * distanceFieldFont.getScaleX();
        }

        private void setSmoothingUniform(Batch batch, float f4) {
            batch.flush();
            batch.getShader().setUniformf(Application.s("ٖ"), f4);
        }

        @Override // com.badlogic.gdx.graphics.g2d.BitmapFontCache
        public void draw(Batch batch) {
            setSmoothingUniform(batch, getSmoothingFactor());
            super.draw(batch);
            setSmoothingUniform(batch, 0.0f);
        }

        @Override // com.badlogic.gdx.graphics.g2d.BitmapFontCache
        public void draw(Batch batch, int i4, int i5) {
            setSmoothingUniform(batch, getSmoothingFactor());
            super.draw(batch, i4, i5);
            setSmoothingUniform(batch, 0.0f);
        }
    }

    public DistanceFieldFont(FileHandle fileHandle) {
        super(fileHandle);
    }

    public DistanceFieldFont(FileHandle fileHandle, FileHandle fileHandle2, boolean z4) {
        super(fileHandle, fileHandle2, z4);
    }

    public DistanceFieldFont(FileHandle fileHandle, FileHandle fileHandle2, boolean z4, boolean z5) {
        super(fileHandle, fileHandle2, z4, z5);
    }

    public DistanceFieldFont(FileHandle fileHandle, TextureRegion textureRegion) {
        super(fileHandle, textureRegion);
    }

    public DistanceFieldFont(FileHandle fileHandle, TextureRegion textureRegion, boolean z4) {
        super(fileHandle, textureRegion, z4);
    }

    public DistanceFieldFont(FileHandle fileHandle, boolean z4) {
        super(fileHandle, z4);
    }

    public DistanceFieldFont(BitmapFont.BitmapFontData bitmapFontData, TextureRegion textureRegion, boolean z4) {
        super(bitmapFontData, textureRegion, z4);
    }

    public DistanceFieldFont(BitmapFont.BitmapFontData bitmapFontData, Array<TextureRegion> array, boolean z4) {
        super(bitmapFontData, array, z4);
    }

    public static ShaderProgram createDistanceFieldShader() {
        ShaderProgram shaderProgram = new ShaderProgram(Application.s("ٗ"), Application.s("٘"));
        if (shaderProgram.isCompiled()) {
            return shaderProgram;
        }
        throw new IllegalArgumentException(Application.s("ٙ") + shaderProgram.getLog());
    }

    public float getDistanceFieldSmoothing() {
        return this.distanceFieldSmoothing;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.badlogic.gdx.graphics.g2d.BitmapFont
    public void load(BitmapFont.BitmapFontData bitmapFontData) {
        super.load(bitmapFontData);
        Array.ArrayIterator<TextureRegion> it = getRegions().iterator();
        while (it.hasNext()) {
            Texture texture = it.next().getTexture();
            Texture.TextureFilter textureFilter = Texture.TextureFilter.Linear;
            texture.setFilter(textureFilter, textureFilter);
        }
    }

    @Override // com.badlogic.gdx.graphics.g2d.BitmapFont
    public BitmapFontCache newFontCache() {
        return new DistanceFieldFontCache(this, this.integer);
    }

    public void setDistanceFieldSmoothing(float f4) {
        this.distanceFieldSmoothing = f4;
    }
}
