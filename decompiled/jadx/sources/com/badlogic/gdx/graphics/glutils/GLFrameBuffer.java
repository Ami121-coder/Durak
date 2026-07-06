package com.badlogic.gdx.graphics.glutils;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.GL30;
import com.badlogic.gdx.graphics.GLTexture;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.BufferUtils;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.IntArray;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class GLFrameBuffer<T extends GLTexture> implements Disposable {
    protected static final int GL_DEPTH24_STENCIL8_OES = 35056;
    protected static int defaultFramebufferHandle;
    protected GLFrameBufferBuilder<? extends GLFrameBuffer<T>> bufferBuilder;
    private IntBuffer defaultDrawBuffers;
    protected int depthStencilPackedBufferHandle;
    protected int depthbufferHandle;
    protected int framebufferHandle;
    protected boolean hasDepthStencilPackedBuffer;
    protected boolean isMRT;
    protected int stencilbufferHandle;
    protected static final Map<Application, Array<GLFrameBuffer>> buffers = new HashMap();
    protected static boolean defaultFramebufferHandleInitialized = false;
    static final IntBuffer singleInt = BufferUtils.newIntBuffer(1);
    protected Array<T> textureAttachments = new Array<>();
    protected final IntArray colorBufferHandles = new IntArray();

    /* loaded from: classes.dex */
    public static class FloatFrameBufferBuilder extends GLFrameBufferBuilder<FloatFrameBuffer> {
        public FloatFrameBufferBuilder(int i4, int i5) {
            super(i4, i5);
        }

        public FloatFrameBufferBuilder(int i4, int i5, int i6) {
            super(i4, i5, i6);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.badlogic.gdx.graphics.glutils.GLFrameBuffer.GLFrameBufferBuilder
        public FloatFrameBuffer build() {
            return new FloatFrameBuffer(this);
        }
    }

    /* loaded from: classes.dex */
    public static class FrameBufferBuilder extends GLFrameBufferBuilder<FrameBuffer> {
        public FrameBufferBuilder(int i4, int i5) {
            super(i4, i5);
        }

        public FrameBufferBuilder(int i4, int i5, int i6) {
            super(i4, i5, i6);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.badlogic.gdx.graphics.glutils.GLFrameBuffer.GLFrameBufferBuilder
        public FrameBuffer build() {
            return new FrameBuffer(this);
        }
    }

    /* loaded from: classes.dex */
    public static class FrameBufferCubemapBuilder extends GLFrameBufferBuilder<FrameBufferCubemap> {
        public FrameBufferCubemapBuilder(int i4, int i5) {
            super(i4, i5);
        }

        public FrameBufferCubemapBuilder(int i4, int i5, int i6) {
            super(i4, i5, i6);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.badlogic.gdx.graphics.glutils.GLFrameBuffer.GLFrameBufferBuilder
        public FrameBufferCubemap build() {
            return new FrameBufferCubemap(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class FrameBufferRenderBufferAttachmentSpec {
        int internalFormat;

        public FrameBufferRenderBufferAttachmentSpec(int i4) {
            this.internalFormat = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes.dex */
    public static class FrameBufferTextureAttachmentSpec {
        int format;
        int internalFormat;
        boolean isDepth;
        boolean isFloat;
        boolean isGpuOnly;
        boolean isStencil;
        int type;

        public FrameBufferTextureAttachmentSpec(int i4, int i5, int i6) {
            this.internalFormat = i4;
            this.format = i5;
            this.type = i6;
        }

        public boolean isColorTexture() {
            return (this.isDepth || this.isStencil) ? false : true;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class GLFrameBufferBuilder<U extends GLFrameBuffer<? extends GLTexture>> {
        protected Array<FrameBufferRenderBufferAttachmentSpec> colorRenderBufferSpecs;
        protected FrameBufferRenderBufferAttachmentSpec depthRenderBufferSpec;
        protected boolean hasDepthRenderBuffer;
        protected boolean hasPackedStencilDepthRenderBuffer;
        protected boolean hasStencilRenderBuffer;
        protected int height;
        protected FrameBufferRenderBufferAttachmentSpec packedStencilDepthRenderBufferSpec;
        protected int samples;
        protected FrameBufferRenderBufferAttachmentSpec stencilRenderBufferSpec;
        protected Array<FrameBufferTextureAttachmentSpec> textureAttachmentSpecs;
        protected int width;

        public GLFrameBufferBuilder(int i4, int i5) {
            this(i4, i5, 0);
        }

        public GLFrameBufferBuilder(int i4, int i5, int i6) {
            this.textureAttachmentSpecs = new Array<>();
            this.colorRenderBufferSpecs = new Array<>();
            this.width = i4;
            this.height = i5;
            this.samples = i6;
        }

        public GLFrameBufferBuilder<U> addBasicColorTextureAttachment(Pixmap.Format format) {
            int glFormat = Pixmap.Format.toGlFormat(format);
            return addColorTextureAttachment(glFormat, glFormat, Pixmap.Format.toGlType(format));
        }

        public GLFrameBufferBuilder<U> addBasicDepthRenderBuffer() {
            return addDepthRenderBuffer(GL20.GL_DEPTH_COMPONENT16);
        }

        public GLFrameBufferBuilder<U> addBasicStencilDepthPackedRenderBuffer() {
            return addStencilDepthPackedRenderBuffer(35056);
        }

        public GLFrameBufferBuilder<U> addBasicStencilRenderBuffer() {
            return addStencilRenderBuffer(GL20.GL_STENCIL_INDEX8);
        }

        public GLFrameBufferBuilder<U> addColorRenderBuffer(int i4) {
            this.colorRenderBufferSpecs.add(new FrameBufferRenderBufferAttachmentSpec(i4));
            return this;
        }

        public GLFrameBufferBuilder<U> addColorTextureAttachment(int i4, int i5, int i6) {
            this.textureAttachmentSpecs.add(new FrameBufferTextureAttachmentSpec(i4, i5, i6));
            return this;
        }

        public GLFrameBufferBuilder<U> addDepthRenderBuffer(int i4) {
            this.depthRenderBufferSpec = new FrameBufferRenderBufferAttachmentSpec(i4);
            this.hasDepthRenderBuffer = true;
            return this;
        }

        public GLFrameBufferBuilder<U> addDepthTextureAttachment(int i4, int i5) {
            FrameBufferTextureAttachmentSpec frameBufferTextureAttachmentSpec = new FrameBufferTextureAttachmentSpec(i4, GL20.GL_DEPTH_COMPONENT, i5);
            frameBufferTextureAttachmentSpec.isDepth = true;
            this.textureAttachmentSpecs.add(frameBufferTextureAttachmentSpec);
            return this;
        }

        public GLFrameBufferBuilder<U> addFloatAttachment(int i4, int i5, int i6, boolean z4) {
            FrameBufferTextureAttachmentSpec frameBufferTextureAttachmentSpec = new FrameBufferTextureAttachmentSpec(i4, i5, i6);
            frameBufferTextureAttachmentSpec.isFloat = true;
            frameBufferTextureAttachmentSpec.isGpuOnly = z4;
            this.textureAttachmentSpecs.add(frameBufferTextureAttachmentSpec);
            return this;
        }

        public GLFrameBufferBuilder<U> addStencilDepthPackedRenderBuffer(int i4) {
            this.packedStencilDepthRenderBufferSpec = new FrameBufferRenderBufferAttachmentSpec(i4);
            this.hasPackedStencilDepthRenderBuffer = true;
            return this;
        }

        public GLFrameBufferBuilder<U> addStencilRenderBuffer(int i4) {
            this.stencilRenderBufferSpec = new FrameBufferRenderBufferAttachmentSpec(i4);
            this.hasStencilRenderBuffer = true;
            return this;
        }

        public GLFrameBufferBuilder<U> addStencilTextureAttachment(int i4, int i5) {
            FrameBufferTextureAttachmentSpec frameBufferTextureAttachmentSpec = new FrameBufferTextureAttachmentSpec(i4, GL20.GL_STENCIL_ATTACHMENT, i5);
            frameBufferTextureAttachmentSpec.isStencil = true;
            this.textureAttachmentSpecs.add(frameBufferTextureAttachmentSpec);
            return this;
        }

        public abstract U build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GLFrameBuffer() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public GLFrameBuffer(GLFrameBufferBuilder<? extends GLFrameBuffer<T>> gLFrameBufferBuilder) {
        this.bufferBuilder = gLFrameBufferBuilder;
        build();
    }

    private static void addManagedFrameBuffer(Application application, GLFrameBuffer gLFrameBuffer) {
        Map<Application, Array<GLFrameBuffer>> map = buffers;
        Array<GLFrameBuffer> array = map.get(application);
        if (array == null) {
            array = new Array<>();
        }
        array.add(gLFrameBuffer);
        map.put(application, array);
    }

    private void checkValidBuilder() {
        if (this.bufferBuilder.samples > 0 && !Gdx.graphics.isGL31Available()) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ढ"));
        }
        GLFrameBufferBuilder<? extends GLFrameBuffer<T>> gLFrameBufferBuilder = this.bufferBuilder;
        if (gLFrameBufferBuilder.samples > 0 && gLFrameBufferBuilder.textureAttachmentSpecs.size > 0) {
            throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ण"));
        }
        if (!Gdx.graphics.isGL30Available()) {
            boolean z4 = Gdx.graphics.supportsExtension(com.google.android.play.core.common.Application.s("त")) || Gdx.graphics.supportsExtension(com.google.android.play.core.common.Application.s("थ"));
            GLFrameBufferBuilder<? extends GLFrameBuffer<T>> gLFrameBufferBuilder2 = this.bufferBuilder;
            if (gLFrameBufferBuilder2.hasPackedStencilDepthRenderBuffer && !z4) {
                throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("द"));
            }
            Array<FrameBufferTextureAttachmentSpec> array = gLFrameBufferBuilder2.textureAttachmentSpecs;
            if (array.size > 1) {
                throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("फ"));
            }
            Array.ArrayIterator<FrameBufferTextureAttachmentSpec> it = array.iterator();
            while (it.hasNext()) {
                FrameBufferTextureAttachmentSpec next = it.next();
                if (next.isDepth) {
                    throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("प"));
                }
                if (next.isStencil) {
                    throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ऩ"));
                }
                if (next.isFloat && !Gdx.graphics.supportsExtension(com.google.android.play.core.common.Application.s("ध"))) {
                    throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("न"));
                }
            }
        }
        GLFrameBufferBuilder<? extends GLFrameBuffer<T>> gLFrameBufferBuilder3 = this.bufferBuilder;
        if (gLFrameBufferBuilder3.hasPackedStencilDepthRenderBuffer) {
            if (gLFrameBufferBuilder3.hasDepthRenderBuffer || gLFrameBufferBuilder3.hasStencilRenderBuffer) {
                throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ब"));
            }
        }
    }

    public static void clearAllFrameBuffers(Application application) {
        buffers.remove(application);
    }

    public static String getManagedStatus() {
        return getManagedStatus(new StringBuilder()).toString();
    }

    public static StringBuilder getManagedStatus(StringBuilder sb) {
        sb.append(com.google.android.play.core.common.Application.s("भ"));
        Iterator<Application> it = buffers.keySet().iterator();
        while (it.hasNext()) {
            sb.append(buffers.get(it.next()).size);
            sb.append(com.google.android.play.core.common.Application.s("म"));
        }
        sb.append(com.google.android.play.core.common.Application.s("य"));
        return sb;
    }

    public static void invalidateAllFrameBuffers(Application application) {
        Array<GLFrameBuffer> array;
        if (Gdx.gl20 == null || (array = buffers.get(application)) == null) {
            return;
        }
        for (int i4 = 0; i4 < array.size; i4++) {
            array.get(i4).build();
        }
    }

    public static void unbind() {
        Gdx.gl20.glBindFramebuffer(GL20.GL_FRAMEBUFFER, defaultFramebufferHandle);
    }

    protected abstract void attachFrameBufferColorTexture(T t4);

    public void begin() {
        bind();
        setFrameBufferViewport();
    }

    public void bind() {
        Gdx.gl20.glBindFramebuffer(GL20.GL_FRAMEBUFFER, this.framebufferHandle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0235 A[LOOP:2: B:78:0x022f->B:80:0x0235, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x024a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void build() {
        /*
            Method dump skipped, instructions count: 903
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.badlogic.gdx.graphics.glutils.GLFrameBuffer.build():void");
    }

    protected abstract T createTexture(FrameBufferTextureAttachmentSpec frameBufferTextureAttachmentSpec);

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        GL20 gl20 = Gdx.gl20;
        Array.ArrayIterator<T> it = this.textureAttachments.iterator();
        while (it.hasNext()) {
            disposeColorTexture(it.next());
        }
        gl20.glDeleteRenderbuffer(this.depthStencilPackedBufferHandle);
        gl20.glDeleteRenderbuffer(this.depthbufferHandle);
        gl20.glDeleteRenderbuffer(this.stencilbufferHandle);
        gl20.glDeleteFramebuffer(this.framebufferHandle);
        Map<Application, Array<GLFrameBuffer>> map = buffers;
        if (map.get(Gdx.app) != null) {
            map.get(Gdx.app).removeValue(this, true);
        }
    }

    protected abstract void disposeColorTexture(T t4);

    public void end() {
        end(0, 0, Gdx.graphics.getBackBufferWidth(), Gdx.graphics.getBackBufferHeight());
    }

    public void end(int i4, int i5, int i6, int i7) {
        unbind();
        Gdx.gl20.glViewport(i4, i5, i6, i7);
    }

    public int getColorBufferHandle(int i4) {
        return this.colorBufferHandles.get(i4);
    }

    public T getColorBufferTexture() {
        return this.textureAttachments.first();
    }

    public int getDepthBufferHandle() {
        return this.depthbufferHandle;
    }

    protected int getDepthStencilPackedBuffer() {
        return this.depthStencilPackedBufferHandle;
    }

    public int getFramebufferHandle() {
        return this.framebufferHandle;
    }

    public int getHeight() {
        return this.bufferBuilder.height;
    }

    public int getStencilBufferHandle() {
        return this.stencilbufferHandle;
    }

    public Array<T> getTextureAttachments() {
        return this.textureAttachments;
    }

    public int getWidth() {
        return this.bufferBuilder.width;
    }

    protected void setFrameBufferViewport() {
        GL20 gl20 = Gdx.gl20;
        GLFrameBufferBuilder<? extends GLFrameBuffer<T>> gLFrameBufferBuilder = this.bufferBuilder;
        gl20.glViewport(0, 0, gLFrameBufferBuilder.width, gLFrameBufferBuilder.height);
    }

    public void transfer(GLFrameBuffer<T> gLFrameBuffer) {
        Array.ArrayIterator<FrameBufferTextureAttachmentSpec> it = gLFrameBuffer.bufferBuilder.textureAttachmentSpecs.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            FrameBufferTextureAttachmentSpec next = it.next();
            if (next.isDepth) {
                GLFrameBufferBuilder<? extends GLFrameBuffer<T>> gLFrameBufferBuilder = this.bufferBuilder;
                if (gLFrameBufferBuilder.hasDepthRenderBuffer || gLFrameBufferBuilder.hasPackedStencilDepthRenderBuffer) {
                    i4 |= 256;
                }
            }
            if (next.isStencil) {
                GLFrameBufferBuilder<? extends GLFrameBuffer<T>> gLFrameBufferBuilder2 = this.bufferBuilder;
                if (gLFrameBufferBuilder2.hasStencilRenderBuffer || gLFrameBufferBuilder2.hasPackedStencilDepthRenderBuffer) {
                    i4 |= 1024;
                }
            }
            if (this.colorBufferHandles.size > 0) {
                i4 |= GL20.GL_COLOR_BUFFER_BIT;
            }
        }
        transfer(gLFrameBuffer, i4);
    }

    public void transfer(GLFrameBuffer<T> gLFrameBuffer, int i4) {
        if (gLFrameBuffer.getWidth() != getWidth() || gLFrameBuffer.getHeight() != getHeight()) {
            throw new IllegalArgumentException(com.google.android.play.core.common.Application.s("श"));
        }
        Gdx.gl.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, this.framebufferHandle);
        Gdx.gl.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, gLFrameBuffer.framebufferHandle);
        Array.ArrayIterator<FrameBufferTextureAttachmentSpec> it = gLFrameBuffer.bufferBuilder.textureAttachmentSpecs.iterator();
        int i5 = i4;
        int i6 = 0;
        int i7 = 0;
        while (it.hasNext()) {
            if (it.next().isColorTexture()) {
                Gdx.gl30.glReadBuffer(i6 + GL20.GL_COLOR_ATTACHMENT0);
                IntBuffer intBuffer = singleInt;
                intBuffer.clear();
                intBuffer.put(i7 + GL20.GL_COLOR_ATTACHMENT0);
                intBuffer.flip();
                Gdx.gl30.glDrawBuffers(1, intBuffer);
                Gdx.gl30.glBlitFramebuffer(0, 0, getWidth(), getHeight(), 0, 0, gLFrameBuffer.getWidth(), gLFrameBuffer.getHeight(), i5, GL20.GL_NEAREST);
                i6++;
                i5 = 16384;
            }
            i7++;
        }
        if (i5 != 16384) {
            Gdx.gl30.glBlitFramebuffer(0, 0, getWidth(), getHeight(), 0, 0, gLFrameBuffer.getWidth(), gLFrameBuffer.getHeight(), i5, GL20.GL_NEAREST);
        }
        IntBuffer intBuffer2 = gLFrameBuffer.defaultDrawBuffers;
        if (intBuffer2 != null) {
            Gdx.gl30.glDrawBuffers(intBuffer2.limit(), gLFrameBuffer.defaultDrawBuffers);
        }
        Gdx.gl.glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, 0);
        Gdx.gl.glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, 0);
    }
}
