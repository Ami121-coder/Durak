package o0;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* loaded from: classes.dex */
public final class a {
    private final b a;

    /* renamed from: b, reason: collision with root package name */
    private int f12917b = Integer.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    private int f12918c = 0;

    /* renamed from: o0.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static class C0119a extends b {
        private final EditText a;

        /* renamed from: b, reason: collision with root package name */
        private final g f12919b;

        C0119a(EditText editText, boolean z4) {
            this.a = editText;
            g gVar = new g(editText, z4);
            this.f12919b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(o0.b.getInstance());
        }

        @Override // o0.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // o0.a.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.a, inputConnection, editorInfo);
        }

        @Override // o0.a.b
        void c(boolean z4) {
            this.f12919b.c(z4);
        }
    }

    /* loaded from: classes.dex */
    static class b {
        b() {
        }

        abstract KeyListener a(KeyListener keyListener);

        abstract InputConnection b(InputConnection inputConnection, EditorInfo editorInfo);

        abstract void c(boolean z4);
    }

    public a(EditText editText, boolean z4) {
        d0.g.g(editText, "editText cannot be null");
        this.a = new C0119a(editText, z4);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.a.b(inputConnection, editorInfo);
    }

    public void c(boolean z4) {
        this.a.c(z4);
    }
}
