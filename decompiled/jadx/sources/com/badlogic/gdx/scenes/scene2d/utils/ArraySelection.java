package com.badlogic.gdx.scenes.scene2d.utils;

import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.OrderedSet;
import com.google.android.play.core.common.Application;

/* loaded from: classes.dex */
public class ArraySelection<T> extends Selection<T> {
    private Array<T> array;
    private boolean rangeSelect = true;
    private T rangeStart;

    public ArraySelection(Array<T> array) {
        this.array = array;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Selection
    protected void changed() {
        this.rangeStart = null;
    }

    @Override // com.badlogic.gdx.scenes.scene2d.utils.Selection
    public void choose(T t4) {
        if (t4 == null) {
            throw new IllegalArgumentException(Application.s("భ"));
        }
        if (this.isDisabled) {
            return;
        }
        if (!this.rangeSelect || !this.multiple) {
            super.choose(t4);
            return;
        }
        if (this.selected.size > 0 && UIUtils.shift()) {
            T t5 = this.rangeStart;
            int indexOf = t5 == null ? -1 : this.array.indexOf(t5, false);
            if (indexOf != -1) {
                T t7 = this.rangeStart;
                snapshot();
                int indexOf2 = this.array.indexOf(t4, false);
                if (indexOf > indexOf2) {
                    int i4 = indexOf;
                    indexOf = indexOf2;
                    indexOf2 = i4;
                }
                if (!UIUtils.ctrl()) {
                    this.selected.clear(8);
                }
                while (indexOf <= indexOf2) {
                    this.selected.add(this.array.get(indexOf));
                    indexOf++;
                }
                if (fireChangeEvent()) {
                    revert();
                } else {
                    changed();
                }
                this.rangeStart = t7;
                cleanup();
                return;
            }
        }
        super.choose(t4);
        this.rangeStart = t4;
    }

    public boolean getRangeSelect() {
        return this.rangeSelect;
    }

    public void setRangeSelect(boolean z4) {
        this.rangeSelect = z4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void validate() {
        Array<T> array = this.array;
        if (array.size == 0) {
            clear();
            return;
        }
        OrderedSet.OrderedSetIterator<T> it = items().iterator();
        boolean z4 = false;
        while (it.hasNext()) {
            if (!array.contains(it.next(), false)) {
                it.remove();
                z4 = true;
            }
        }
        if (this.required && this.selected.size == 0) {
            set(array.first());
        } else if (z4) {
            changed();
        }
    }
}
