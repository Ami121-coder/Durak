package com.badlogic.gdx.graphics.g3d.particles;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.badlogic.gdx.utils.reflect.ArrayReflection;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ParallelArray {
    public int capacity;
    Array<Channel> arrays = new Array<>(false, 2, Channel.class);
    public int size = 0;

    /* loaded from: classes.dex */
    public abstract class Channel {
        public Object data;
        public int id;
        public int strideSize;

        public Channel(int i4, Object obj, int i5) {
            this.id = i4;
            this.strideSize = i5;
            this.data = obj;
        }

        public abstract void add(int i4, Object... objArr);

        protected abstract void setCapacity(int i4);

        public abstract void swap(int i4, int i5);
    }

    /* loaded from: classes.dex */
    public static class ChannelDescriptor {
        public int count;
        public int id;
        public Class<?> type;

        public ChannelDescriptor(int i4, Class<?> cls, int i5) {
            this.id = i4;
            this.type = cls;
            this.count = i5;
        }
    }

    /* loaded from: classes.dex */
    public interface ChannelInitializer<T extends Channel> {
        void init(T t4);
    }

    /* loaded from: classes.dex */
    public class FloatChannel extends Channel {
        public float[] data;

        public FloatChannel(int i4, int i5, int i6) {
            super(i4, new float[i6 * i5], i5);
            this.data = (float[]) super.data;
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParallelArray.Channel
        public void add(int i4, Object... objArr) {
            int i5 = this.strideSize;
            int i6 = ParallelArray.this.size * i5;
            int i7 = i5 + i6;
            int i8 = 0;
            while (i6 < i7) {
                this.data[i6] = ((Float) objArr[i8]).floatValue();
                i6++;
                i8++;
            }
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParallelArray.Channel
        public void setCapacity(int i4) {
            int i5 = this.strideSize * i4;
            float[] fArr = new float[i5];
            float[] fArr2 = this.data;
            System.arraycopy(fArr2, 0, fArr, 0, Math.min(fArr2.length, i5));
            this.data = fArr;
            super.data = fArr;
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParallelArray.Channel
        public void swap(int i4, int i5) {
            int i6 = this.strideSize;
            int i7 = i4 * i6;
            int i8 = i5 * i6;
            int i9 = i6 + i7;
            while (i7 < i9) {
                float[] fArr = this.data;
                float f4 = fArr[i7];
                fArr[i7] = fArr[i8];
                fArr[i8] = f4;
                i7++;
                i8++;
            }
        }
    }

    /* loaded from: classes.dex */
    public class IntChannel extends Channel {
        public int[] data;

        public IntChannel(int i4, int i5, int i6) {
            super(i4, new int[i6 * i5], i5);
            this.data = (int[]) super.data;
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParallelArray.Channel
        public void add(int i4, Object... objArr) {
            int i5 = this.strideSize;
            int i6 = ParallelArray.this.size * i5;
            int i7 = i5 + i6;
            int i8 = 0;
            while (i6 < i7) {
                this.data[i6] = ((Integer) objArr[i8]).intValue();
                i6++;
                i8++;
            }
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParallelArray.Channel
        public void setCapacity(int i4) {
            int i5 = this.strideSize * i4;
            int[] iArr = new int[i5];
            int[] iArr2 = this.data;
            System.arraycopy(iArr2, 0, iArr, 0, Math.min(iArr2.length, i5));
            this.data = iArr;
            super.data = iArr;
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParallelArray.Channel
        public void swap(int i4, int i5) {
            int i6 = this.strideSize;
            int i7 = i4 * i6;
            int i8 = i5 * i6;
            int i9 = i6 + i7;
            while (i7 < i9) {
                int[] iArr = this.data;
                int i10 = iArr[i7];
                iArr[i7] = iArr[i8];
                iArr[i8] = i10;
                i7++;
                i8++;
            }
        }
    }

    /* loaded from: classes.dex */
    public class ObjectChannel<T> extends Channel {
        Class<T> componentType;
        public T[] data;

        public ObjectChannel(int i4, int i5, int i6, Class<T> cls) {
            super(i4, ArrayReflection.newInstance(cls, i6 * i5), i5);
            this.componentType = cls;
            this.data = (T[]) ((Object[]) super.data);
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParallelArray.Channel
        public void add(int i4, Object... objArr) {
            int i5 = this.strideSize;
            int i6 = ParallelArray.this.size * i5;
            int i7 = i5 + i6;
            int i8 = 0;
            while (i6 < i7) {
                ((T[]) this.data)[i6] = objArr[i8];
                i6++;
                i8++;
            }
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParallelArray.Channel
        public void setCapacity(int i4) {
            T[] tArr = (T[]) ((Object[]) ArrayReflection.newInstance(this.componentType, this.strideSize * i4));
            T[] tArr2 = this.data;
            System.arraycopy(tArr2, 0, tArr, 0, Math.min(tArr2.length, tArr.length));
            this.data = tArr;
            super.data = tArr;
        }

        @Override // com.badlogic.gdx.graphics.g3d.particles.ParallelArray.Channel
        public void swap(int i4, int i5) {
            int i6 = this.strideSize;
            int i7 = i4 * i6;
            int i8 = i5 * i6;
            int i9 = i6 + i7;
            while (i7 < i9) {
                T[] tArr = this.data;
                T t4 = tArr[i7];
                tArr[i7] = tArr[i8];
                tArr[i8] = t4;
                i7++;
                i8++;
            }
        }
    }

    public ParallelArray(int i4) {
        this.capacity = i4;
    }

    private <T extends Channel> T allocateChannel(ChannelDescriptor channelDescriptor) {
        Class<?> cls = channelDescriptor.type;
        return cls == Float.TYPE ? new FloatChannel(channelDescriptor.id, channelDescriptor.count, this.capacity) : cls == Integer.TYPE ? new IntChannel(channelDescriptor.id, channelDescriptor.count, this.capacity) : new ObjectChannel(channelDescriptor.id, channelDescriptor.count, this.capacity, cls);
    }

    private int findIndex(int i4) {
        int i5 = 0;
        while (true) {
            Array<Channel> array = this.arrays;
            if (i5 >= array.size) {
                return -1;
            }
            if (array.items[i5].id == i4) {
                return i5;
            }
            i5++;
        }
    }

    public <T extends Channel> T addChannel(ChannelDescriptor channelDescriptor) {
        return (T) addChannel(channelDescriptor, null);
    }

    public <T extends Channel> T addChannel(ChannelDescriptor channelDescriptor, ChannelInitializer<T> channelInitializer) {
        T t4 = (T) getChannel(channelDescriptor);
        if (t4 == null) {
            t4 = (T) allocateChannel(channelDescriptor);
            if (channelInitializer != null) {
                channelInitializer.init(t4);
            }
            this.arrays.add(t4);
        }
        return t4;
    }

    public void addElement(Object... objArr) {
        if (this.size == this.capacity) {
            throw new GdxRuntimeException(Application.s("ࠌ"));
        }
        Array.ArrayIterator<Channel> it = this.arrays.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            Channel next = it.next();
            next.add(i4, objArr);
            i4 += next.strideSize;
        }
        this.size++;
    }

    public void clear() {
        this.arrays.clear();
        this.size = 0;
    }

    public <T extends Channel> T getChannel(ChannelDescriptor channelDescriptor) {
        Array.ArrayIterator<Channel> it = this.arrays.iterator();
        while (it.hasNext()) {
            T t4 = (T) it.next();
            if (t4.id == channelDescriptor.id) {
                return t4;
            }
        }
        return null;
    }

    public <T> void removeArray(int i4) {
        this.arrays.removeIndex(findIndex(i4));
    }

    public void removeElement(int i4) {
        int i5 = this.size - 1;
        Array.ArrayIterator<Channel> it = this.arrays.iterator();
        while (it.hasNext()) {
            it.next().swap(i4, i5);
        }
        this.size = i5;
    }

    public void setCapacity(int i4) {
        if (this.capacity != i4) {
            Array.ArrayIterator<Channel> it = this.arrays.iterator();
            while (it.hasNext()) {
                it.next().setCapacity(i4);
            }
            this.capacity = i4;
        }
    }
}
