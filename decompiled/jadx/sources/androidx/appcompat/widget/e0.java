package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.transition.Transition;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class e0 extends ListPopupWindow implements d0 {

    /* renamed from: c, reason: collision with root package name */
    private static Method f2870c;

    /* renamed from: b, reason: collision with root package name */
    private d0 f2871b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static void a(PopupWindow popupWindow, Transition transition) {
            popupWindow.setEnterTransition(transition);
        }

        static void b(PopupWindow popupWindow, Transition transition) {
            popupWindow.setExitTransition(transition);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class b {
        static void a(PopupWindow popupWindow, boolean z4) {
            popupWindow.setTouchModal(z4);
        }
    }

    /* loaded from: classes.dex */
    public static class c extends a0 {

        /* renamed from: o, reason: collision with root package name */
        final int f2872o;

        /* renamed from: p, reason: collision with root package name */
        final int f2873p;

        /* renamed from: q, reason: collision with root package name */
        private d0 f2874q;

        /* renamed from: r, reason: collision with root package name */
        private MenuItem f2875r;

        public c(Context context, boolean z4) {
            super(context, z4);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f2872o = 21;
                this.f2873p = 22;
            } else {
                this.f2872o = 22;
                this.f2873p = 21;
            }
        }

        @Override // androidx.appcompat.widget.a0
        public /* bridge */ /* synthetic */ int d(int i4, int i5, int i6, int i7, int i8) {
            return super.d(i4, i5, i6, i7, i8);
        }

        @Override // androidx.appcompat.widget.a0
        public /* bridge */ /* synthetic */ boolean e(MotionEvent motionEvent, int i4) {
            return super.e(motionEvent, i4);
        }

        @Override // androidx.appcompat.widget.a0, android.view.ViewGroup, android.view.View
        public /* bridge */ /* synthetic */ boolean hasFocus() {
            return super.hasFocus();
        }

        @Override // androidx.appcompat.widget.a0, android.view.View
        public /* bridge */ /* synthetic */ boolean hasWindowFocus() {
            return super.hasWindowFocus();
        }

        @Override // androidx.appcompat.widget.a0, android.view.View
        public /* bridge */ /* synthetic */ boolean isFocused() {
            return super.isFocused();
        }

        @Override // androidx.appcompat.widget.a0, android.view.View
        public /* bridge */ /* synthetic */ boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override // androidx.appcompat.widget.a0, android.view.View
        public boolean onHoverEvent(MotionEvent motionEvent) {
            androidx.appcompat.view.menu.d dVar;
            int i4;
            int pointToPosition;
            int i5;
            if (this.f2874q != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i4 = headerViewListAdapter.getHeadersCount();
                    dVar = (androidx.appcompat.view.menu.d) headerViewListAdapter.getWrappedAdapter();
                } else {
                    dVar = (androidx.appcompat.view.menu.d) adapter;
                    i4 = 0;
                }
                androidx.appcompat.view.menu.g item = (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i5 = pointToPosition - i4) < 0 || i5 >= dVar.getCount()) ? null : dVar.getItem(i5);
                MenuItem menuItem = this.f2875r;
                if (menuItem != item) {
                    androidx.appcompat.view.menu.e b2 = dVar.b();
                    if (menuItem != null) {
                        this.f2874q.f(b2, menuItem);
                    }
                    this.f2875r = item;
                    if (item != null) {
                        this.f2874q.a(b2, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public boolean onKeyDown(int i4, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i4 == this.f2872o) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i4 != this.f2873p) {
                return super.onKeyDown(i4, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (androidx.appcompat.view.menu.d) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (androidx.appcompat.view.menu.d) adapter).b().e(false);
            return true;
        }

        @Override // androidx.appcompat.widget.a0, android.widget.AbsListView, android.view.View
        public /* bridge */ /* synthetic */ boolean onTouchEvent(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public void setHoverListener(d0 d0Var) {
            this.f2874q = d0Var;
        }

        @Override // androidx.appcompat.widget.a0, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f2870c = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public e0(Context context, AttributeSet attributeSet, int i4, int i5) {
        super(context, attributeSet, i4, i5);
    }

    @Override // androidx.appcompat.widget.d0
    public void a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        d0 d0Var = this.f2871b;
        if (d0Var != null) {
            d0Var.a(eVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    a0 createDropDownListView(Context context, boolean z4) {
        c cVar = new c(context, z4);
        cVar.setHoverListener(this);
        return cVar;
    }

    @Override // androidx.appcompat.widget.d0
    public void f(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        d0 d0Var = this.f2871b;
        if (d0Var != null) {
            d0Var.f(eVar, menuItem);
        }
    }

    public void k(Object obj) {
        a.a(this.mPopup, (Transition) obj);
    }

    public void l(Object obj) {
        a.b(this.mPopup, (Transition) obj);
    }

    public void m(d0 d0Var) {
        this.f2871b = d0Var;
    }

    public void n(boolean z4) {
        if (Build.VERSION.SDK_INT > 28) {
            b.a(this.mPopup, z4);
            return;
        }
        Method method = f2870c;
        if (method != null) {
            try {
                method.invoke(this.mPopup, Boolean.valueOf(z4));
            } catch (Exception unused) {
                Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
            }
        }
    }
}
