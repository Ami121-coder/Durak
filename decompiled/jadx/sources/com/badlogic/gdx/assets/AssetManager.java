package com.badlogic.gdx.assets;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.assets.AssetLoaderParameters;
import com.badlogic.gdx.assets.loaders.AssetLoader;
import com.badlogic.gdx.assets.loaders.BitmapFontLoader;
import com.badlogic.gdx.assets.loaders.CubemapLoader;
import com.badlogic.gdx.assets.loaders.FileHandleResolver;
import com.badlogic.gdx.assets.loaders.I18NBundleLoader;
import com.badlogic.gdx.assets.loaders.MusicLoader;
import com.badlogic.gdx.assets.loaders.ParticleEffectLoader;
import com.badlogic.gdx.assets.loaders.PixmapLoader;
import com.badlogic.gdx.assets.loaders.ShaderProgramLoader;
import com.badlogic.gdx.assets.loaders.SkinLoader;
import com.badlogic.gdx.assets.loaders.SoundLoader;
import com.badlogic.gdx.assets.loaders.TextureAtlasLoader;
import com.badlogic.gdx.assets.loaders.TextureLoader;
import com.badlogic.gdx.assets.loaders.resolvers.InternalFileHandleResolver;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Cubemap;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.ParticleEffect;
import com.badlogic.gdx.graphics.g2d.PolygonRegion;
import com.badlogic.gdx.graphics.g2d.PolygonRegionLoader;
import com.badlogic.gdx.graphics.g2d.TextureAtlas;
import com.badlogic.gdx.graphics.g3d.Model;
import com.badlogic.gdx.graphics.g3d.loader.G3dModelLoader;
import com.badlogic.gdx.graphics.g3d.loader.ObjLoader;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.I18NBundle;
import com.badlogic.gdx.utils.JsonReader;
import com.badlogic.gdx.utils.Logger;
import com.badlogic.gdx.utils.Null;
import com.badlogic.gdx.utils.ObjectIntMap;
import com.badlogic.gdx.utils.ObjectMap;
import com.badlogic.gdx.utils.ObjectSet;
import com.badlogic.gdx.utils.TimeUtils;
import com.badlogic.gdx.utils.UBJsonReader;
import com.badlogic.gdx.utils.async.AsyncExecutor;
import com.badlogic.gdx.utils.async.ThreadUtils;
import com.badlogic.gdx.utils.reflect.ClassReflection;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class AssetManager implements Disposable {
    final ObjectMap<String, Array<String>> assetDependencies;
    final ObjectMap<String, Class> assetTypes;
    final ObjectMap<Class, ObjectMap<String, RefCountedContainer>> assets;
    final AsyncExecutor executor;
    final ObjectSet<String> injected;
    AssetErrorListener listener;
    final Array<AssetDescriptor> loadQueue;
    int loaded;
    final ObjectMap<Class, ObjectMap<String, AssetLoader>> loaders;
    Logger log;
    int peakTasks;
    final FileHandleResolver resolver;
    final Array<AssetLoadingTask> tasks;
    int toLoad;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class RefCountedContainer {
        Object object;
        int refCount = 1;

        RefCountedContainer() {
        }
    }

    public AssetManager() {
        this(new InternalFileHandleResolver());
    }

    public AssetManager(FileHandleResolver fileHandleResolver) {
        this(fileHandleResolver, true);
    }

    public AssetManager(FileHandleResolver fileHandleResolver, boolean z4) {
        this.assets = new ObjectMap<>();
        this.assetTypes = new ObjectMap<>();
        this.assetDependencies = new ObjectMap<>();
        this.injected = new ObjectSet<>();
        this.loaders = new ObjectMap<>();
        this.loadQueue = new Array<>();
        this.tasks = new Array<>();
        String s4 = Application.s("М");
        this.log = new Logger(s4, 0);
        this.resolver = fileHandleResolver;
        if (z4) {
            setLoader(BitmapFont.class, new BitmapFontLoader(fileHandleResolver));
            setLoader(Music.class, new MusicLoader(fileHandleResolver));
            setLoader(Pixmap.class, new PixmapLoader(fileHandleResolver));
            setLoader(Sound.class, new SoundLoader(fileHandleResolver));
            setLoader(TextureAtlas.class, new TextureAtlasLoader(fileHandleResolver));
            setLoader(Texture.class, new TextureLoader(fileHandleResolver));
            setLoader(Skin.class, new SkinLoader(fileHandleResolver));
            setLoader(ParticleEffect.class, new ParticleEffectLoader(fileHandleResolver));
            setLoader(com.badlogic.gdx.graphics.g3d.particles.ParticleEffect.class, new com.badlogic.gdx.graphics.g3d.particles.ParticleEffectLoader(fileHandleResolver));
            setLoader(PolygonRegion.class, new PolygonRegionLoader(fileHandleResolver));
            setLoader(I18NBundle.class, new I18NBundleLoader(fileHandleResolver));
            setLoader(Model.class, Application.s("Н"), new G3dModelLoader(new JsonReader(), fileHandleResolver));
            setLoader(Model.class, Application.s("О"), new G3dModelLoader(new UBJsonReader(), fileHandleResolver));
            setLoader(Model.class, Application.s("П"), new ObjLoader(fileHandleResolver));
            setLoader(ShaderProgram.class, new ShaderProgramLoader(fileHandleResolver));
            setLoader(Cubemap.class, new CubemapLoader(fileHandleResolver));
        }
        this.executor = new AsyncExecutor(1, s4);
    }

    private void addTask(AssetDescriptor assetDescriptor) {
        AssetLoader loader = getLoader(assetDescriptor.type, assetDescriptor.fileName);
        if (loader != null) {
            this.tasks.add(new AssetLoadingTask(this, assetDescriptor, loader, this.executor));
            this.peakTasks++;
        } else {
            throw new GdxRuntimeException(Application.s("Р") + ClassReflection.getSimpleName(assetDescriptor.type));
        }
    }

    private void handleTaskError(Throwable th) {
        this.log.error(Application.s("С"), th);
        if (this.tasks.isEmpty()) {
            throw new GdxRuntimeException(th);
        }
        AssetLoadingTask pop = this.tasks.pop();
        AssetDescriptor assetDescriptor = pop.assetDesc;
        if (pop.dependenciesLoaded && pop.dependencies != null) {
            Array.ArrayIterator<AssetDescriptor> it = pop.dependencies.iterator();
            while (it.hasNext()) {
                unload(it.next().fileName);
            }
        }
        this.tasks.clear();
        AssetErrorListener assetErrorListener = this.listener;
        if (assetErrorListener == null) {
            throw new GdxRuntimeException(th);
        }
        assetErrorListener.error(assetDescriptor, th);
    }

    private void incrementRefCountedDependencies(String str) {
        Array<String> array = this.assetDependencies.get(str);
        if (array == null) {
            return;
        }
        Array.ArrayIterator<String> it = array.iterator();
        while (it.hasNext()) {
            String next = it.next();
            this.assets.get(this.assetTypes.get(next)).get(next).refCount++;
            incrementRefCountedDependencies(next);
        }
    }

    private synchronized void injectDependency(String str, AssetDescriptor assetDescriptor) {
        try {
            Array<String> array = this.assetDependencies.get(str);
            if (array == null) {
                array = new Array<>();
                this.assetDependencies.put(str, array);
            }
            array.add(assetDescriptor.fileName);
            if (isLoaded(assetDescriptor.fileName)) {
                this.log.debug(Application.s("Т") + assetDescriptor);
                RefCountedContainer refCountedContainer = this.assets.get(this.assetTypes.get(assetDescriptor.fileName)).get(assetDescriptor.fileName);
                refCountedContainer.refCount = refCountedContainer.refCount + 1;
                incrementRefCountedDependencies(assetDescriptor.fileName);
            } else {
                this.log.info(Application.s("У") + assetDescriptor);
                addTask(assetDescriptor);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void nextTask() {
        AssetLoaderParameters.LoadedCallback loadedCallback;
        AssetDescriptor removeIndex = this.loadQueue.removeIndex(0);
        if (!isLoaded(removeIndex.fileName)) {
            this.log.info(Application.s("Х") + removeIndex);
            addTask(removeIndex);
            return;
        }
        this.log.debug(Application.s("Ф") + removeIndex);
        RefCountedContainer refCountedContainer = this.assets.get(this.assetTypes.get(removeIndex.fileName)).get(removeIndex.fileName);
        refCountedContainer.refCount = refCountedContainer.refCount + 1;
        incrementRefCountedDependencies(removeIndex.fileName);
        AssetLoaderParameters assetLoaderParameters = removeIndex.params;
        if (assetLoaderParameters != null && (loadedCallback = assetLoaderParameters.loadedCallback) != null) {
            loadedCallback.finishedLoading(this, removeIndex.fileName, removeIndex.type);
        }
        this.loaded++;
    }

    private boolean updateTask() {
        AssetLoaderParameters.LoadedCallback loadedCallback;
        AssetLoadingTask peek = this.tasks.peek();
        try {
            if (!peek.cancel) {
                if (!peek.update()) {
                    return false;
                }
            }
        } catch (RuntimeException e4) {
            peek.cancel = true;
            taskFailed(peek.assetDesc, e4);
        }
        Array<AssetLoadingTask> array = this.tasks;
        if (array.size == 1) {
            this.loaded++;
            this.peakTasks = 0;
        }
        array.pop();
        if (peek.cancel) {
            return true;
        }
        AssetDescriptor assetDescriptor = peek.assetDesc;
        addAsset(assetDescriptor.fileName, assetDescriptor.type, peek.asset);
        AssetDescriptor assetDescriptor2 = peek.assetDesc;
        AssetLoaderParameters assetLoaderParameters = assetDescriptor2.params;
        if (assetLoaderParameters != null && (loadedCallback = assetLoaderParameters.loadedCallback) != null) {
            loadedCallback.finishedLoading(this, assetDescriptor2.fileName, assetDescriptor2.type);
        }
        long nanoTime = TimeUtils.nanoTime();
        this.log.debug(Application.s("Ц") + (((float) (nanoTime - peek.startTime)) / 1000000.0f) + Application.s("Ч") + peek.assetDesc);
        return true;
    }

    protected <T> void addAsset(String str, Class<T> cls, T t4) {
        this.assetTypes.put(str, cls);
        ObjectMap<String, RefCountedContainer> objectMap = this.assets.get(cls);
        if (objectMap == null) {
            objectMap = new ObjectMap<>();
            this.assets.put(cls, objectMap);
        }
        RefCountedContainer refCountedContainer = new RefCountedContainer();
        refCountedContainer.object = t4;
        objectMap.put(str, refCountedContainer);
    }

    public void clear() {
        synchronized (this) {
            this.loadQueue.clear();
        }
        finishLoading();
        synchronized (this) {
            try {
                ObjectIntMap objectIntMap = new ObjectIntMap();
                while (this.assetTypes.size > 0) {
                    objectIntMap.clear(51);
                    Array<String> array = this.assetTypes.keys().toArray();
                    Array.ArrayIterator<String> it = array.iterator();
                    while (it.hasNext()) {
                        Array<String> array2 = this.assetDependencies.get(it.next());
                        if (array2 != null) {
                            Array.ArrayIterator<String> it2 = array2.iterator();
                            while (it2.hasNext()) {
                                objectIntMap.getAndIncrement(it2.next(), 0, 1);
                            }
                        }
                    }
                    Array.ArrayIterator<String> it3 = array.iterator();
                    while (it3.hasNext()) {
                        String next = it3.next();
                        if (objectIntMap.get(next, 0) == 0) {
                            unload(next);
                        }
                    }
                }
                this.assets.clear(51);
                this.assetTypes.clear(51);
                this.assetDependencies.clear(51);
                this.loaded = 0;
                this.toLoad = 0;
                this.peakTasks = 0;
                this.loadQueue.clear();
                this.tasks.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized boolean contains(String str) {
        Array<AssetLoadingTask> array = this.tasks;
        if (array.size > 0 && array.first().assetDesc.fileName.equals(str)) {
            return true;
        }
        int i4 = 0;
        while (true) {
            Array<AssetDescriptor> array2 = this.loadQueue;
            if (i4 >= array2.size) {
                return isLoaded(str);
            }
            if (array2.get(i4).fileName.equals(str)) {
                return true;
            }
            i4++;
        }
    }

    public synchronized boolean contains(String str, Class cls) {
        Array<AssetLoadingTask> array = this.tasks;
        if (array.size > 0) {
            AssetDescriptor assetDescriptor = array.first().assetDesc;
            if (assetDescriptor.type == cls && assetDescriptor.fileName.equals(str)) {
                return true;
            }
        }
        int i4 = 0;
        while (true) {
            Array<AssetDescriptor> array2 = this.loadQueue;
            if (i4 >= array2.size) {
                return isLoaded(str, cls);
            }
            AssetDescriptor assetDescriptor2 = array2.get(i4);
            if (assetDescriptor2.type == cls && assetDescriptor2.fileName.equals(str)) {
                return true;
            }
            i4++;
        }
    }

    public synchronized <T> boolean containsAsset(T t4) {
        ObjectMap<String, RefCountedContainer> objectMap = this.assets.get(t4.getClass());
        if (objectMap == null) {
            return false;
        }
        ObjectMap.Values<RefCountedContainer> it = objectMap.values().iterator();
        while (it.hasNext()) {
            Object obj = it.next().object;
            if (obj == t4 || t4.equals(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        this.log.debug(Application.s("Ш"));
        clear();
        this.executor.dispose();
    }

    public void finishLoading() {
        this.log.debug(Application.s("Щ"));
        while (!update()) {
            ThreadUtils.yield();
        }
        this.log.debug(Application.s("Ъ"));
    }

    public <T> T finishLoadingAsset(AssetDescriptor assetDescriptor) {
        return (T) finishLoadingAsset(assetDescriptor.fileName);
    }

    public <T> T finishLoadingAsset(String str) {
        ObjectMap<String, RefCountedContainer> objectMap;
        RefCountedContainer refCountedContainer;
        this.log.debug(Application.s("Ы") + str);
        while (true) {
            synchronized (this) {
                try {
                    Class cls = this.assetTypes.get(str);
                    if (cls != null && (objectMap = this.assets.get(cls)) != null && (refCountedContainer = objectMap.get(str)) != null) {
                        this.log.debug(Application.s("Ь") + str);
                        return (T) refCountedContainer.object;
                    }
                    update();
                } catch (Throwable th) {
                    throw th;
                }
            }
            ThreadUtils.yield();
        }
    }

    public synchronized <T> T get(AssetDescriptor<T> assetDescriptor) {
        return (T) get(assetDescriptor.fileName, assetDescriptor.type, true);
    }

    public synchronized <T> T get(String str) {
        return (T) get(str, true);
    }

    public synchronized <T> T get(String str, Class<T> cls) {
        return (T) get(str, cls, true);
    }

    @Null
    public synchronized <T> T get(String str, Class<T> cls, boolean z4) {
        RefCountedContainer refCountedContainer;
        ObjectMap<String, RefCountedContainer> objectMap = this.assets.get(cls);
        if (objectMap != null && (refCountedContainer = objectMap.get(str)) != null) {
            return (T) refCountedContainer.object;
        }
        if (!z4) {
            return null;
        }
        throw new GdxRuntimeException(Application.s("Э") + str);
    }

    @Null
    public synchronized <T> T get(String str, boolean z4) {
        ObjectMap<String, RefCountedContainer> objectMap;
        RefCountedContainer refCountedContainer;
        Class cls = this.assetTypes.get(str);
        if (cls != null && (objectMap = this.assets.get(cls)) != null && (refCountedContainer = objectMap.get(str)) != null) {
            return (T) refCountedContainer.object;
        }
        if (!z4) {
            return null;
        }
        throw new GdxRuntimeException(Application.s("Э") + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized <T> Array<T> getAll(Class<T> cls, Array<T> array) {
        ObjectMap<String, RefCountedContainer> objectMap = this.assets.get(cls);
        if (objectMap != null) {
            ObjectMap.Values<RefCountedContainer> it = objectMap.values().iterator();
            while (it.hasNext()) {
                array.add(it.next().object);
            }
        }
        return array;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized <T> String getAssetFileName(T t4) {
        try {
            ObjectMap.Keys<Class> it = this.assets.keys().iterator();
            while (it.hasNext()) {
                ObjectMap.Entries<String, RefCountedContainer> it2 = this.assets.get(it.next()).iterator();
                while (it2.hasNext()) {
                    ObjectMap.Entry next = it2.next();
                    Object obj = ((RefCountedContainer) next.value).object;
                    if (obj != t4 && !t4.equals(obj)) {
                    }
                    return (String) next.key;
                }
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Array<String> getAssetNames() {
        return this.assetTypes.keys().toArray();
    }

    public synchronized Class getAssetType(String str) {
        return this.assetTypes.get(str);
    }

    public synchronized Array<String> getDependencies(String str) {
        return this.assetDependencies.get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public synchronized String getDiagnostics() {
        StringBuilder sb;
        try {
            sb = new StringBuilder(256);
            ObjectMap.Entries<String, Class> it = this.assetTypes.iterator();
            while (it.hasNext()) {
                ObjectMap.Entry next = it.next();
                String str = (String) next.key;
                Class cls = (Class) next.value;
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(str);
                sb.append(Application.s("Ю"));
                sb.append(ClassReflection.getSimpleName(cls));
                sb.append(Application.s("Я"));
                sb.append(this.assets.get(cls).get(str).refCount);
                Array<String> array = this.assetDependencies.get(str);
                if (array != null) {
                    sb.append(Application.s("а"));
                    Array.ArrayIterator<String> it2 = array.iterator();
                    while (it2.hasNext()) {
                        sb.append(it2.next());
                        sb.append(',');
                    }
                    sb.append(']');
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return sb.toString();
    }

    public FileHandleResolver getFileHandleResolver() {
        return this.resolver;
    }

    public synchronized int getLoadedAssets() {
        return this.assetTypes.size;
    }

    public <T> AssetLoader getLoader(Class<T> cls) {
        return getLoader(cls, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> AssetLoader getLoader(Class<T> cls, String str) {
        ObjectMap<String, AssetLoader> objectMap = this.loaders.get(cls);
        AssetLoader assetLoader = null;
        if (objectMap != null && objectMap.size >= 1) {
            if (str == null) {
                return objectMap.get("");
            }
            ObjectMap.Entries<String, AssetLoader> it = objectMap.entries().iterator();
            int i4 = -1;
            while (it.hasNext()) {
                ObjectMap.Entry next = it.next();
                if (((String) next.key).length() > i4 && str.endsWith((String) next.key)) {
                    assetLoader = (AssetLoader) next.value;
                    i4 = ((String) next.key).length();
                }
            }
        }
        return assetLoader;
    }

    public Logger getLogger() {
        return this.log;
    }

    public synchronized float getProgress() {
        try {
            int i4 = this.toLoad;
            if (i4 == 0) {
                return 1.0f;
            }
            float f4 = this.loaded;
            int i5 = this.peakTasks;
            if (i5 > 0) {
                f4 += (i5 - this.tasks.size) / i5;
            }
            return Math.min(1.0f, f4 / i4);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized int getQueuedAssets() {
        return this.loadQueue.size + this.tasks.size;
    }

    public synchronized int getReferenceCount(String str) {
        Class cls;
        cls = this.assetTypes.get(str);
        if (cls == null) {
            throw new GdxRuntimeException(Application.s("Э") + str);
        }
        return this.assets.get(cls).get(str).refCount;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void injectDependencies(String str, Array<AssetDescriptor> array) {
        try {
            ObjectSet<String> objectSet = this.injected;
            Array.ArrayIterator<AssetDescriptor> it = array.iterator();
            while (it.hasNext()) {
                AssetDescriptor next = it.next();
                if (!objectSet.contains(next.fileName)) {
                    objectSet.add(next.fileName);
                    injectDependency(str, next);
                }
            }
            objectSet.clear(32);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean isFinished() {
        boolean z4;
        if (this.loadQueue.size == 0) {
            z4 = this.tasks.size == 0;
        }
        return z4;
    }

    public synchronized boolean isLoaded(AssetDescriptor assetDescriptor) {
        return isLoaded(assetDescriptor.fileName);
    }

    public synchronized boolean isLoaded(String str) {
        if (str == null) {
            return false;
        }
        return this.assetTypes.containsKey(str);
    }

    public synchronized boolean isLoaded(String str, Class cls) {
        ObjectMap<String, RefCountedContainer> objectMap = this.assets.get(cls);
        if (objectMap == null) {
            return false;
        }
        return objectMap.get(str) != null;
    }

    public synchronized void load(AssetDescriptor assetDescriptor) {
        load(assetDescriptor.fileName, assetDescriptor.type, assetDescriptor.params);
    }

    public synchronized <T> void load(String str, Class<T> cls) {
        load(str, cls, null);
    }

    public synchronized <T> void load(String str, Class<T> cls, AssetLoaderParameters<T> assetLoaderParameters) {
        try {
            if (getLoader(cls, str) == null) {
                throw new GdxRuntimeException(Application.s("Р") + ClassReflection.getSimpleName(cls));
            }
            int i4 = 0;
            if (this.loadQueue.size == 0) {
                this.loaded = 0;
                this.toLoad = 0;
                this.peakTasks = 0;
            }
            int i5 = 0;
            while (true) {
                Array<AssetDescriptor> array = this.loadQueue;
                if (i5 < array.size) {
                    AssetDescriptor assetDescriptor = array.get(i5);
                    if (assetDescriptor.fileName.equals(str) && !assetDescriptor.type.equals(cls)) {
                        throw new GdxRuntimeException(Application.s("б") + str + Application.s("в") + ClassReflection.getSimpleName(cls) + Application.s("г") + ClassReflection.getSimpleName(assetDescriptor.type) + Application.s("д"));
                    }
                    i5++;
                } else {
                    while (true) {
                        Array<AssetLoadingTask> array2 = this.tasks;
                        if (i4 < array2.size) {
                            AssetDescriptor assetDescriptor2 = array2.get(i4).assetDesc;
                            if (assetDescriptor2.fileName.equals(str) && !assetDescriptor2.type.equals(cls)) {
                                throw new GdxRuntimeException(Application.s("б") + str + Application.s("е") + ClassReflection.getSimpleName(cls) + Application.s("г") + ClassReflection.getSimpleName(assetDescriptor2.type) + Application.s("д"));
                            }
                            i4++;
                        } else {
                            Class cls2 = this.assetTypes.get(str);
                            if (cls2 != null && !cls2.equals(cls)) {
                                throw new GdxRuntimeException(Application.s("б") + str + Application.s("ж") + ClassReflection.getSimpleName(cls) + Application.s("г") + ClassReflection.getSimpleName(cls2) + Application.s("д"));
                            }
                            this.toLoad++;
                            AssetDescriptor assetDescriptor3 = new AssetDescriptor(str, cls, assetLoaderParameters);
                            this.loadQueue.add(assetDescriptor3);
                            this.log.debug(Application.s("з") + assetDescriptor3);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void setErrorListener(AssetErrorListener assetErrorListener) {
        this.listener = assetErrorListener;
    }

    public synchronized <T, P extends AssetLoaderParameters<T>> void setLoader(Class<T> cls, AssetLoader<T, P> assetLoader) {
        setLoader(cls, null, assetLoader);
    }

    public synchronized <T, P extends AssetLoaderParameters<T>> void setLoader(Class<T> cls, String str, AssetLoader<T, P> assetLoader) {
        try {
            if (cls == null) {
                throw new IllegalArgumentException(Application.s("л"));
            }
            if (assetLoader == null) {
                throw new IllegalArgumentException(Application.s("к"));
            }
            this.log.debug(Application.s("и") + ClassReflection.getSimpleName(cls) + Application.s("й") + ClassReflection.getSimpleName(assetLoader.getClass()));
            ObjectMap<String, AssetLoader> objectMap = this.loaders.get(cls);
            if (objectMap == null) {
                ObjectMap<Class, ObjectMap<String, AssetLoader>> objectMap2 = this.loaders;
                ObjectMap<String, AssetLoader> objectMap3 = new ObjectMap<>();
                objectMap2.put(cls, objectMap3);
                objectMap = objectMap3;
            }
            if (str == null) {
                str = "";
            }
            objectMap.put(str, assetLoader);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void setLogger(Logger logger) {
        this.log = logger;
    }

    public synchronized void setReferenceCount(String str, int i4) {
        Class cls = this.assetTypes.get(str);
        if (cls == null) {
            throw new GdxRuntimeException(Application.s("Э") + str);
        }
        this.assets.get(cls).get(str).refCount = i4;
    }

    protected void taskFailed(AssetDescriptor assetDescriptor, RuntimeException runtimeException) {
        throw runtimeException;
    }

    public synchronized void unload(String str) {
        AssetLoaderParameters assetLoaderParameters;
        AssetLoaderParameters.LoadedCallback loadedCallback;
        Array<AssetLoadingTask> array = this.tasks;
        if (array.size > 0) {
            AssetLoadingTask first = array.first();
            if (first.assetDesc.fileName.equals(str)) {
                this.log.info(Application.s("м") + str);
                first.cancel = true;
                first.unload();
                return;
            }
        }
        Class cls = this.assetTypes.get(str);
        int i4 = 0;
        while (true) {
            Array<AssetDescriptor> array2 = this.loadQueue;
            if (i4 >= array2.size) {
                i4 = -1;
                break;
            } else if (array2.get(i4).fileName.equals(str)) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 != -1) {
            this.toLoad--;
            AssetDescriptor removeIndex = this.loadQueue.removeIndex(i4);
            this.log.info(Application.s("н") + str);
            if (cls != null && (assetLoaderParameters = removeIndex.params) != null && (loadedCallback = assetLoaderParameters.loadedCallback) != null) {
                loadedCallback.finishedLoading(this, removeIndex.fileName, removeIndex.type);
            }
            return;
        }
        if (cls == null) {
            throw new GdxRuntimeException(Application.s("Э") + str);
        }
        RefCountedContainer refCountedContainer = this.assets.get(cls).get(str);
        int i5 = refCountedContainer.refCount - 1;
        refCountedContainer.refCount = i5;
        if (i5 <= 0) {
            this.log.info(Application.s("о") + str);
            Object obj = refCountedContainer.object;
            if (obj instanceof Disposable) {
                ((Disposable) obj).dispose();
            }
            this.assetTypes.remove(str);
            this.assets.get(cls).remove(str);
        } else {
            this.log.info(Application.s("п") + str);
        }
        Array<String> array3 = this.assetDependencies.get(str);
        if (array3 != null) {
            Array.ArrayIterator<String> it = array3.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (isLoaded(next)) {
                    unload(next);
                }
            }
        }
        if (refCountedContainer.refCount <= 0) {
            this.assetDependencies.remove(str);
        }
    }

    public synchronized boolean update() {
        boolean z4 = false;
        try {
            if (this.tasks.size == 0) {
                while (this.loadQueue.size != 0 && this.tasks.size == 0) {
                    nextTask();
                }
                if (this.tasks.size == 0) {
                    return true;
                }
            }
            if (updateTask() && this.loadQueue.size == 0) {
                if (this.tasks.size == 0) {
                    z4 = true;
                }
            }
            return z4;
        } catch (Throwable th) {
            handleTaskError(th);
            return this.loadQueue.size == 0;
        }
    }

    public boolean update(int i4) {
        boolean update;
        if (Gdx.app.getType() == Application.ApplicationType.WebGL) {
            return update();
        }
        long millis = TimeUtils.millis() + i4;
        while (true) {
            update = update();
            if (update || TimeUtils.millis() > millis) {
                break;
            }
            ThreadUtils.yield();
        }
        return update;
    }
}
