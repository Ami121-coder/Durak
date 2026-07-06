package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AlertController;

/* loaded from: classes.dex */
public class a extends u implements DialogInterface {

    /* renamed from: g, reason: collision with root package name */
    final AlertController f2185g;

    /* renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0004a {
        private final AlertController.b a;

        /* renamed from: b, reason: collision with root package name */
        private final int f2186b;

        public C0004a(Context context) {
            this(context, a.m(context, 0));
        }

        public C0004a(Context context, int i4) {
            this.a = new AlertController.b(new ContextThemeWrapper(context, a.m(context, i4)));
            this.f2186b = i4;
        }

        public a a() {
            a aVar = new a(this.a.a, this.f2186b);
            this.a.a(aVar.f2185g);
            aVar.setCancelable(this.a.f2096r);
            if (this.a.f2096r) {
                aVar.setCanceledOnTouchOutside(true);
            }
            aVar.setOnCancelListener(this.a.f2097s);
            aVar.setOnDismissListener(this.a.f2098t);
            DialogInterface.OnKeyListener onKeyListener = this.a.f2099u;
            if (onKeyListener != null) {
                aVar.setOnKeyListener(onKeyListener);
            }
            return aVar;
        }

        public Context b() {
            return this.a.a;
        }

        public C0004a c(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.a;
            bVar.f2101w = listAdapter;
            bVar.f2102x = onClickListener;
            return this;
        }

        public C0004a d(View view) {
            this.a.f2085g = view;
            return this;
        }

        public C0004a e(Drawable drawable) {
            this.a.f2082d = drawable;
            return this;
        }

        public C0004a f(DialogInterface.OnKeyListener onKeyListener) {
            this.a.f2099u = onKeyListener;
            return this;
        }

        public C0004a g(ListAdapter listAdapter, int i4, DialogInterface.OnClickListener onClickListener) {
            AlertController.b bVar = this.a;
            bVar.f2101w = listAdapter;
            bVar.f2102x = onClickListener;
            bVar.I = i4;
            bVar.H = true;
            return this;
        }

        public C0004a h(CharSequence charSequence) {
            this.a.f2084f = charSequence;
            return this;
        }
    }

    protected a(Context context, int i4) {
        super(context, m(context, i4));
        this.f2185g = new AlertController(getContext(), this, getWindow());
    }

    static int m(Context context, int i4) {
        if (((i4 >>> 24) & 255) >= 1) {
            return i4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(g.a.f9059l, typedValue, true);
        return typedValue.resourceId;
    }

    public ListView l() {
        return this.f2185g.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.u, androidx.activity.q, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2185g.e();
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i4, KeyEvent keyEvent) {
        if (this.f2185g.f(i4, keyEvent)) {
            return true;
        }
        return super.onKeyDown(i4, keyEvent);
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i4, KeyEvent keyEvent) {
        if (this.f2185g.g(i4, keyEvent)) {
            return true;
        }
        return super.onKeyUp(i4, keyEvent);
    }

    @Override // androidx.appcompat.app.u, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        this.f2185g.p(charSequence);
    }
}
