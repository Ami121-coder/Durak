package o0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.f;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
final class g implements TextWatcher {

    /* renamed from: b, reason: collision with root package name */
    private final EditText f12928b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f12929c;

    /* renamed from: d, reason: collision with root package name */
    private f.AbstractC0034f f12930d;

    /* renamed from: e, reason: collision with root package name */
    private int f12931e = Integer.MAX_VALUE;

    /* renamed from: f, reason: collision with root package name */
    private int f12932f = 0;

    /* renamed from: g, reason: collision with root package name */
    private boolean f12933g = true;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class a extends f.AbstractC0034f {
        private final Reference a;

        a(EditText editText) {
            this.a = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.f.AbstractC0034f
        public void b() {
            super.b();
            g.b((EditText) this.a.get(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(EditText editText, boolean z4) {
        this.f12928b = editText;
        this.f12929c = z4;
    }

    private f.AbstractC0034f a() {
        if (this.f12930d == null) {
            this.f12930d = new a(this.f12928b);
        }
        return this.f12930d;
    }

    static void b(EditText editText, int i4) {
        if (i4 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.f.c().p(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        return (this.f12933g && (this.f12929c || androidx.emoji2.text.f.i())) ? false : true;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
    }

    public void c(boolean z4) {
        if (this.f12933g != z4) {
            if (this.f12930d != null) {
                androidx.emoji2.text.f.c().u(this.f12930d);
            }
            this.f12933g = z4;
            if (z4) {
                b(this.f12928b, androidx.emoji2.text.f.c().e());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i4, int i5, int i6) {
        if (this.f12928b.isInEditMode() || d() || i5 > i6 || !(charSequence instanceof Spannable)) {
            return;
        }
        int e4 = androidx.emoji2.text.f.c().e();
        if (e4 != 0) {
            if (e4 == 1) {
                androidx.emoji2.text.f.c().s((Spannable) charSequence, i4, i4 + i6, this.f12931e, this.f12932f);
                return;
            } else if (e4 != 3) {
                return;
            }
        }
        androidx.emoji2.text.f.c().t(a());
    }
}
