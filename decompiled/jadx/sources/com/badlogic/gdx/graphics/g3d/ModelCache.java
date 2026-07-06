package com.badlogic.gdx.graphics.g3d;

import com.badlogic.gdx.graphics.Camera;
import com.badlogic.gdx.graphics.Mesh;
import com.badlogic.gdx.graphics.VertexAttributes;
import com.badlogic.gdx.graphics.g3d.model.MeshPart;
import com.badlogic.gdx.graphics.g3d.utils.MeshBuilder;
import com.badlogic.gdx.graphics.g3d.utils.RenderableSorter;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;
import com.badlogic.gdx.utils.FlushablePool;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.Pool;
import com.google.android.play.core.common.Application;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes.dex */
public class ModelCache implements Disposable, RenderableProvider {
    private boolean building;
    private Camera camera;
    private Array<Renderable> items;
    private MeshBuilder meshBuilder;
    private FlushablePool<MeshPart> meshPartPool;
    private MeshPool meshPool;
    private Array<Renderable> renderables;
    private FlushablePool<Renderable> renderablesPool;
    private RenderableSorter sorter;
    private Array<Renderable> tmp;

    /* loaded from: classes.dex */
    public interface MeshPool extends Disposable {
        void flush();

        Mesh obtain(VertexAttributes vertexAttributes, int i4, int i5);
    }

    /* loaded from: classes.dex */
    public static class SimpleMeshPool implements MeshPool {
        private Array<Mesh> freeMeshes = new Array<>();
        private Array<Mesh> usedMeshes = new Array<>();

        @Override // com.badlogic.gdx.utils.Disposable
        public void dispose() {
            Array.ArrayIterator<Mesh> it = this.usedMeshes.iterator();
            while (it.hasNext()) {
                it.next().dispose();
            }
            this.usedMeshes.clear();
            Array.ArrayIterator<Mesh> it2 = this.freeMeshes.iterator();
            while (it2.hasNext()) {
                it2.next().dispose();
            }
            this.freeMeshes.clear();
        }

        @Override // com.badlogic.gdx.graphics.g3d.ModelCache.MeshPool
        public void flush() {
            this.freeMeshes.addAll(this.usedMeshes);
            this.usedMeshes.clear();
        }

        @Override // com.badlogic.gdx.graphics.g3d.ModelCache.MeshPool
        public Mesh obtain(VertexAttributes vertexAttributes, int i4, int i5) {
            int i6 = this.freeMeshes.size;
            for (int i7 = 0; i7 < i6; i7++) {
                Mesh mesh = this.freeMeshes.get(i7);
                if (mesh.getVertexAttributes().equals(vertexAttributes) && mesh.getMaxVertices() >= i4 && mesh.getMaxIndices() >= i5) {
                    this.freeMeshes.removeIndex(i7);
                    this.usedMeshes.add(mesh);
                    return mesh;
                }
            }
            Mesh mesh2 = new Mesh(false, MeshBuilder.MAX_VERTICES, Math.max(MeshBuilder.MAX_VERTICES, 1 << (32 - Integer.numberOfLeadingZeros(i5 - 1))), vertexAttributes);
            this.usedMeshes.add(mesh2);
            return mesh2;
        }
    }

    /* loaded from: classes.dex */
    public static class Sorter implements RenderableSorter, Comparator<Renderable> {
        @Override // java.util.Comparator
        public int compare(Renderable renderable, Renderable renderable2) {
            int compareTo = renderable.meshPart.mesh.getVertexAttributes().compareTo(renderable2.meshPart.mesh.getVertexAttributes());
            return (compareTo == 0 && (compareTo = renderable.material.compareTo((Attributes) renderable2.material)) == 0) ? renderable.meshPart.primitiveType - renderable2.meshPart.primitiveType : compareTo;
        }

        @Override // com.badlogic.gdx.graphics.g3d.utils.RenderableSorter
        public void sort(Camera camera, Array<Renderable> array) {
            array.sort(this);
        }
    }

    /* loaded from: classes.dex */
    public static class TightMeshPool implements MeshPool {
        private Array<Mesh> freeMeshes = new Array<>();
        private Array<Mesh> usedMeshes = new Array<>();

        @Override // com.badlogic.gdx.utils.Disposable
        public void dispose() {
            Array.ArrayIterator<Mesh> it = this.usedMeshes.iterator();
            while (it.hasNext()) {
                it.next().dispose();
            }
            this.usedMeshes.clear();
            Array.ArrayIterator<Mesh> it2 = this.freeMeshes.iterator();
            while (it2.hasNext()) {
                it2.next().dispose();
            }
            this.freeMeshes.clear();
        }

        @Override // com.badlogic.gdx.graphics.g3d.ModelCache.MeshPool
        public void flush() {
            this.freeMeshes.addAll(this.usedMeshes);
            this.usedMeshes.clear();
        }

        @Override // com.badlogic.gdx.graphics.g3d.ModelCache.MeshPool
        public Mesh obtain(VertexAttributes vertexAttributes, int i4, int i5) {
            int i6 = this.freeMeshes.size;
            for (int i7 = 0; i7 < i6; i7++) {
                Mesh mesh = this.freeMeshes.get(i7);
                if (mesh.getVertexAttributes().equals(vertexAttributes) && mesh.getMaxVertices() == i4 && mesh.getMaxIndices() == i5) {
                    this.freeMeshes.removeIndex(i7);
                    this.usedMeshes.add(mesh);
                    return mesh;
                }
            }
            Mesh mesh2 = new Mesh(true, i4, i5, vertexAttributes);
            this.usedMeshes.add(mesh2);
            return mesh2;
        }
    }

    public ModelCache() {
        this(new Sorter(), new SimpleMeshPool());
    }

    public ModelCache(RenderableSorter renderableSorter, MeshPool meshPool) {
        this.renderables = new Array<>();
        this.renderablesPool = new FlushablePool<Renderable>() { // from class: com.badlogic.gdx.graphics.g3d.ModelCache.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.badlogic.gdx.utils.Pool
            public Renderable newObject() {
                return new Renderable();
            }
        };
        this.meshPartPool = new FlushablePool<MeshPart>() { // from class: com.badlogic.gdx.graphics.g3d.ModelCache.2
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.badlogic.gdx.utils.Pool
            public MeshPart newObject() {
                return new MeshPart();
            }
        };
        this.items = new Array<>();
        this.tmp = new Array<>();
        this.sorter = renderableSorter;
        this.meshPool = meshPool;
        this.meshBuilder = new MeshBuilder();
    }

    private Renderable obtainRenderable(Material material, int i4) {
        Renderable obtain = this.renderablesPool.obtain();
        obtain.bones = null;
        obtain.environment = null;
        obtain.material = material;
        MeshPart meshPart = obtain.meshPart;
        meshPart.mesh = null;
        meshPart.offset = 0;
        meshPart.size = 0;
        meshPart.primitiveType = i4;
        meshPart.center.set(0.0f, 0.0f, 0.0f);
        obtain.meshPart.halfExtents.set(0.0f, 0.0f, 0.0f);
        obtain.meshPart.radius = -1.0f;
        obtain.shader = null;
        obtain.userData = null;
        obtain.worldTransform.idt();
        return obtain;
    }

    public void add(Renderable renderable) {
        if (!this.building) {
            throw new GdxRuntimeException(Application.s("ݫ"));
        }
        if (renderable.bones == null) {
            this.items.add(renderable);
        } else {
            this.renderables.add(renderable);
        }
    }

    public void add(RenderableProvider renderableProvider) {
        renderableProvider.getRenderables(this.tmp, this.renderablesPool);
        int i4 = this.tmp.size;
        for (int i5 = 0; i5 < i4; i5++) {
            add(this.tmp.get(i5));
        }
        this.tmp.clear();
    }

    public <T extends RenderableProvider> void add(Iterable<T> iterable) {
        Iterator<T> it = iterable.iterator();
        while (it.hasNext()) {
            add(it.next());
        }
    }

    public void begin() {
        begin(null);
    }

    public void begin(Camera camera) {
        if (this.building) {
            throw new GdxRuntimeException(Application.s("ݬ"));
        }
        this.building = true;
        this.camera = camera;
        this.renderablesPool.flush();
        this.renderables.clear();
        this.items.clear();
        this.meshPartPool.flush();
        this.meshPool.flush();
    }

    @Override // com.badlogic.gdx.utils.Disposable
    public void dispose() {
        if (this.building) {
            throw new GdxRuntimeException(Application.s("ݭ"));
        }
        this.meshPool.dispose();
    }

    public void end() {
        if (!this.building) {
            throw new GdxRuntimeException(Application.s("ݮ"));
        }
        this.building = false;
        Array<Renderable> array = this.items;
        if (array.size == 0) {
            return;
        }
        this.sorter.sort(this.camera, array);
        Array<Renderable> array2 = this.items;
        int i4 = array2.size;
        int i5 = this.renderables.size;
        Renderable renderable = array2.get(0);
        VertexAttributes vertexAttributes = renderable.meshPart.mesh.getVertexAttributes();
        Material material = renderable.material;
        int i6 = renderable.meshPart.primitiveType;
        int i7 = this.renderables.size;
        this.meshBuilder.begin(vertexAttributes);
        MeshPart part = this.meshBuilder.part("", i6, this.meshPartPool.obtain());
        this.renderables.add(obtainRenderable(material, i6));
        int i8 = this.items.size;
        for (int i9 = 0; i9 < i8; i9++) {
            Renderable renderable2 = this.items.get(i9);
            VertexAttributes vertexAttributes2 = renderable2.meshPart.mesh.getVertexAttributes();
            Material material2 = renderable2.material;
            int i10 = renderable2.meshPart.primitiveType;
            boolean z4 = vertexAttributes2.equals(vertexAttributes) && (this.meshBuilder.getNumVertices() + (renderable2.meshPart.mesh.getNumIndices() > 0 ? renderable2.meshPart.mesh.getNumVertices() : renderable2.meshPart.size) <= 65536);
            if (!z4 || i10 != i6 || !material2.same(material, true)) {
                if (!z4) {
                    MeshBuilder meshBuilder = this.meshBuilder;
                    Mesh end = meshBuilder.end(this.meshPool.obtain(vertexAttributes, meshBuilder.getNumVertices(), this.meshBuilder.getNumIndices()));
                    while (true) {
                        Array<Renderable> array3 = this.renderables;
                        if (i7 >= array3.size) {
                            break;
                        }
                        array3.get(i7).meshPart.mesh = end;
                        i7++;
                    }
                    this.meshBuilder.begin(vertexAttributes2);
                    vertexAttributes = vertexAttributes2;
                }
                MeshPart part2 = this.meshBuilder.part("", i10, this.meshPartPool.obtain());
                Array<Renderable> array4 = this.renderables;
                MeshPart meshPart = array4.get(array4.size - 1).meshPart;
                meshPart.offset = part.offset;
                meshPart.size = part.size;
                this.renderables.add(obtainRenderable(material2, i10));
                part = part2;
                material = material2;
                i6 = i10;
            }
            this.meshBuilder.setVertexTransform(renderable2.worldTransform);
            MeshBuilder meshBuilder2 = this.meshBuilder;
            MeshPart meshPart2 = renderable2.meshPart;
            meshBuilder2.addMesh(meshPart2.mesh, meshPart2.offset, meshPart2.size);
        }
        MeshBuilder meshBuilder3 = this.meshBuilder;
        Mesh end2 = meshBuilder3.end(this.meshPool.obtain(vertexAttributes, meshBuilder3.getNumVertices(), this.meshBuilder.getNumIndices()));
        while (true) {
            Array<Renderable> array5 = this.renderables;
            int i11 = array5.size;
            if (i7 >= i11) {
                MeshPart meshPart3 = array5.get(i11 - 1).meshPart;
                meshPart3.offset = part.offset;
                meshPart3.size = part.size;
                return;
            }
            array5.get(i7).meshPart.mesh = end2;
            i7++;
        }
    }

    @Override // com.badlogic.gdx.graphics.g3d.RenderableProvider
    public void getRenderables(Array<Renderable> array, Pool<Renderable> pool) {
        if (this.building) {
            throw new GdxRuntimeException(Application.s("ݯ"));
        }
        Array.ArrayIterator<Renderable> it = this.renderables.iterator();
        while (it.hasNext()) {
            Renderable next = it.next();
            next.shader = null;
            next.environment = null;
        }
        array.addAll(this.renderables);
    }
}
