package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
class f extends FrameLayout {

    /* renamed from: b, reason: collision with root package name */
    private ViewGroup f8205b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8206c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(ViewGroup viewGroup) {
        super(viewGroup.getContext());
        setClipChildren(false);
        this.f8205b = viewGroup;
        viewGroup.setTag(n3.e.f12909b, this);
        y.b(this.f8205b).c(this);
        this.f8206c = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f b(ViewGroup viewGroup) {
        return (f) viewGroup.getTag(n3.e.f12909b);
    }

    private int c(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int childCount = getChildCount() - 1;
        int i4 = 0;
        while (i4 <= childCount) {
            int i5 = (i4 + childCount) / 2;
            d(((h) getChildAt(i5)).f8217d, arrayList2);
            if (f(arrayList, arrayList2)) {
                i4 = i5 + 1;
            } else {
                childCount = i5 - 1;
            }
            arrayList2.clear();
        }
        return i4;
    }

    private static void d(View view, ArrayList arrayList) {
        Object parent = view.getParent();
        if (parent instanceof ViewGroup) {
            d((View) parent, arrayList);
        }
        arrayList.add(view);
    }

    private static boolean e(View view, View view2) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        int childCount = viewGroup.getChildCount();
        if (view.getZ() != view2.getZ()) {
            return view.getZ() > view2.getZ();
        }
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = viewGroup.getChildAt(y.a(viewGroup, i4));
            if (childAt == view) {
                return false;
            }
            if (childAt == view2) {
                break;
            }
        }
        return true;
    }

    private static boolean f(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty() || arrayList2.isEmpty() || arrayList.get(0) != arrayList2.get(0)) {
            return true;
        }
        int min = Math.min(arrayList.size(), arrayList2.size());
        for (int i4 = 1; i4 < min; i4++) {
            View view = (View) arrayList.get(i4);
            View view2 = (View) arrayList2.get(i4);
            if (view != view2) {
                return e(view, view2);
            }
        }
        return arrayList2.size() == min;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(h hVar) {
        ArrayList arrayList = new ArrayList();
        d(hVar.f8217d, arrayList);
        int c2 = c(arrayList);
        if (c2 < 0 || c2 >= getChildCount()) {
            addView(hVar);
        } else {
            addView(hVar, c2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        if (!this.f8206c) {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
        y.b(this.f8205b).d(this);
        y.b(this.f8205b).c(this);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        if (!this.f8206c) {
            throw new IllegalStateException("This GhostViewHolder is detached!");
        }
        super.onViewAdded(view);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if ((getChildCount() == 1 && getChildAt(0) == view) || getChildCount() == 0) {
            this.f8205b.setTag(n3.e.f12909b, null);
            y.b(this.f8205b).d(this);
            this.f8206c = false;
        }
    }
}
