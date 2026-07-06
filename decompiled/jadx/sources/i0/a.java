package i0;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import i0.b;

/* loaded from: classes.dex */
public abstract class a extends BaseAdapter implements Filterable, b.a {

    /* renamed from: b, reason: collision with root package name */
    protected boolean f9465b;

    /* renamed from: c, reason: collision with root package name */
    protected boolean f9466c;

    /* renamed from: d, reason: collision with root package name */
    protected Cursor f9467d;

    /* renamed from: e, reason: collision with root package name */
    protected Context f9468e;

    /* renamed from: f, reason: collision with root package name */
    protected int f9469f;

    /* renamed from: g, reason: collision with root package name */
    protected C0104a f9470g;

    /* renamed from: h, reason: collision with root package name */
    protected DataSetObserver f9471h;

    /* renamed from: i, reason: collision with root package name */
    protected i0.b f9472i;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0104a extends ContentObserver {
        C0104a() {
            super(new Handler());
        }

        @Override // android.database.ContentObserver
        public boolean deliverSelfNotifications() {
            return true;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z4) {
            a.this.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            a aVar = a.this;
            aVar.f9465b = true;
            aVar.notifyDataSetChanged();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            a aVar = a.this;
            aVar.f9465b = false;
            aVar.notifyDataSetInvalidated();
        }
    }

    public a(Context context, Cursor cursor, boolean z4) {
        f(context, cursor, z4 ? 1 : 2);
    }

    public void a(Cursor cursor) {
        Cursor j2 = j(cursor);
        if (j2 != null) {
            j2.close();
        }
    }

    public abstract CharSequence b(Cursor cursor);

    @Override // i0.b.a
    public Cursor d() {
        return this.f9467d;
    }

    public abstract void e(View view, Context context, Cursor cursor);

    void f(Context context, Cursor cursor, int i4) {
        if ((i4 & 1) == 1) {
            i4 |= 2;
            this.f9466c = true;
        } else {
            this.f9466c = false;
        }
        boolean z4 = cursor != null;
        this.f9467d = cursor;
        this.f9465b = z4;
        this.f9468e = context;
        this.f9469f = z4 ? cursor.getColumnIndexOrThrow("_id") : -1;
        if ((i4 & 2) == 2) {
            this.f9470g = new C0104a();
            this.f9471h = new b();
        } else {
            this.f9470g = null;
            this.f9471h = null;
        }
        if (z4) {
            C0104a c0104a = this.f9470g;
            if (c0104a != null) {
                cursor.registerContentObserver(c0104a);
            }
            DataSetObserver dataSetObserver = this.f9471h;
            if (dataSetObserver != null) {
                cursor.registerDataSetObserver(dataSetObserver);
            }
        }
    }

    public abstract View g(Context context, Cursor cursor, ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public int getCount() {
        Cursor cursor;
        if (!this.f9465b || (cursor = this.f9467d) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i4, View view, ViewGroup viewGroup) {
        if (!this.f9465b) {
            return null;
        }
        this.f9467d.moveToPosition(i4);
        if (view == null) {
            view = g(this.f9468e, this.f9467d, viewGroup);
        }
        e(view, this.f9468e, this.f9467d);
        return view;
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f9472i == null) {
            this.f9472i = new i0.b(this);
        }
        return this.f9472i;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i4) {
        Cursor cursor;
        if (!this.f9465b || (cursor = this.f9467d) == null) {
            return null;
        }
        cursor.moveToPosition(i4);
        return this.f9467d;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i4) {
        Cursor cursor;
        if (this.f9465b && (cursor = this.f9467d) != null && cursor.moveToPosition(i4)) {
            return this.f9467d.getLong(this.f9469f);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i4, View view, ViewGroup viewGroup) {
        if (!this.f9465b) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (this.f9467d.moveToPosition(i4)) {
            if (view == null) {
                view = h(this.f9468e, this.f9467d, viewGroup);
            }
            e(view, this.f9468e, this.f9467d);
            return view;
        }
        throw new IllegalStateException("couldn't move cursor to position " + i4);
    }

    public abstract View h(Context context, Cursor cursor, ViewGroup viewGroup);

    protected void i() {
        Cursor cursor;
        if (!this.f9466c || (cursor = this.f9467d) == null || cursor.isClosed()) {
            return;
        }
        this.f9465b = this.f9467d.requery();
    }

    public Cursor j(Cursor cursor) {
        Cursor cursor2 = this.f9467d;
        if (cursor == cursor2) {
            return null;
        }
        if (cursor2 != null) {
            C0104a c0104a = this.f9470g;
            if (c0104a != null) {
                cursor2.unregisterContentObserver(c0104a);
            }
            DataSetObserver dataSetObserver = this.f9471h;
            if (dataSetObserver != null) {
                cursor2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.f9467d = cursor;
        if (cursor != null) {
            C0104a c0104a2 = this.f9470g;
            if (c0104a2 != null) {
                cursor.registerContentObserver(c0104a2);
            }
            DataSetObserver dataSetObserver2 = this.f9471h;
            if (dataSetObserver2 != null) {
                cursor.registerDataSetObserver(dataSetObserver2);
            }
            this.f9469f = cursor.getColumnIndexOrThrow("_id");
            this.f9465b = true;
            notifyDataSetChanged();
        } else {
            this.f9469f = -1;
            this.f9465b = false;
            notifyDataSetInvalidated();
        }
        return cursor2;
    }
}
