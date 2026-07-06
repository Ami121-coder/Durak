package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class ViewGroupKt {

    /* loaded from: classes.dex */
    public static final class a implements kotlin.sequences.i {
        final /* synthetic */ ViewGroup a;

        a(ViewGroup viewGroup) {
            this.a = viewGroup;
        }

        public Iterator iterator() {
            return ViewGroupKt.d(this.a);
        }
    }

    /* loaded from: classes.dex */
    public static final class b implements Iterator, m7.a {

        /* renamed from: b, reason: collision with root package name */
        private int f4632b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewGroup f4633c;

        b(ViewGroup viewGroup) {
            this.f4633c = viewGroup;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public View next() {
            ViewGroup viewGroup = this.f4633c;
            int i4 = this.f4632b;
            this.f4632b = i4 + 1;
            View childAt = viewGroup.getChildAt(i4);
            if (childAt != null) {
                return childAt;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4632b < this.f4633c.getChildCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            ViewGroup viewGroup = this.f4633c;
            int i4 = this.f4632b - 1;
            this.f4632b = i4;
            viewGroup.removeViewAt(i4);
        }
    }

    /* loaded from: classes.dex */
    public static final class c implements kotlin.sequences.i {
        final /* synthetic */ ViewGroup a;

        public c(ViewGroup viewGroup) {
            this.a = viewGroup;
        }

        public Iterator iterator() {
            return new t0(ViewGroupKt.b(this.a).iterator(), new l7.l() { // from class: androidx.core.view.ViewGroupKt$descendants$1$1
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Iterator invoke(View view) {
                    kotlin.sequences.i b2;
                    ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
                    if (viewGroup == null || (b2 = ViewGroupKt.b(viewGroup)) == null) {
                        return null;
                    }
                    return b2.iterator();
                }
            });
        }
    }

    public static final View a(ViewGroup viewGroup, int i4) {
        View childAt = viewGroup.getChildAt(i4);
        if (childAt != null) {
            return childAt;
        }
        throw new IndexOutOfBoundsException("Index: " + i4 + ", Size: " + viewGroup.getChildCount());
    }

    public static final kotlin.sequences.i b(ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    public static final kotlin.sequences.i c(ViewGroup viewGroup) {
        return new c(viewGroup);
    }

    public static final Iterator d(ViewGroup viewGroup) {
        return new b(viewGroup);
    }
}
