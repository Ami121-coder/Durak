package o0;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* loaded from: classes.dex */
public final class f {
    private final b a;

    /* loaded from: classes.dex */
    private static class a extends b {
        private final TextView a;

        /* renamed from: b, reason: collision with root package name */
        private final d f12926b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f12927c = true;

        a(TextView textView) {
            this.a = textView;
            this.f12926b = new d(textView);
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f12926b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f12926b;
            return inputFilterArr2;
        }

        private SparseArray g(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i4 = 0; i4 < inputFilterArr.length; i4++) {
                InputFilter inputFilter = inputFilterArr[i4];
                if (inputFilter instanceof d) {
                    sparseArray.put(i4, inputFilter);
                }
            }
            return sparseArray;
        }

        private InputFilter[] h(InputFilter[] inputFilterArr) {
            SparseArray g4 = g(inputFilterArr);
            if (g4.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - g4.size()];
            int i4 = 0;
            for (int i5 = 0; i5 < length; i5++) {
                if (g4.indexOfKey(i5) < 0) {
                    inputFilterArr2[i4] = inputFilterArr[i5];
                    i4++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void k() {
            this.a.setFilters(a(this.a.getFilters()));
        }

        private TransformationMethod m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // o0.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f12927c ? h(inputFilterArr) : f(inputFilterArr);
        }

        @Override // o0.f.b
        public boolean b() {
            return this.f12927c;
        }

        @Override // o0.f.b
        void c(boolean z4) {
            if (z4) {
                l();
            }
        }

        @Override // o0.f.b
        void d(boolean z4) {
            this.f12927c = z4;
            l();
            k();
        }

        @Override // o0.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return this.f12927c ? m(transformationMethod) : j(transformationMethod);
        }

        void i(boolean z4) {
            this.f12927c = z4;
        }

        void l() {
            this.a.setTransformationMethod(e(this.a.getTransformationMethod()));
        }
    }

    /* loaded from: classes.dex */
    static class b {
        b() {
        }

        abstract InputFilter[] a(InputFilter[] inputFilterArr);

        public abstract boolean b();

        abstract void c(boolean z4);

        abstract void d(boolean z4);

        abstract TransformationMethod e(TransformationMethod transformationMethod);
    }

    /* loaded from: classes.dex */
    private static class c extends b {
        private final a a;

        c(TextView textView) {
            this.a = new a(textView);
        }

        private boolean f() {
            return !androidx.emoji2.text.f.i();
        }

        @Override // o0.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return f() ? inputFilterArr : this.a.a(inputFilterArr);
        }

        @Override // o0.f.b
        public boolean b() {
            return this.a.b();
        }

        @Override // o0.f.b
        void c(boolean z4) {
            if (f()) {
                return;
            }
            this.a.c(z4);
        }

        @Override // o0.f.b
        void d(boolean z4) {
            if (f()) {
                this.a.i(z4);
            } else {
                this.a.d(z4);
            }
        }

        @Override // o0.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return f() ? transformationMethod : this.a.e(transformationMethod);
        }
    }

    public f(TextView textView, boolean z4) {
        d0.g.g(textView, "textView cannot be null");
        if (z4) {
            this.a = new a(textView);
        } else {
            this.a = new c(textView);
        }
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.a.a(inputFilterArr);
    }

    public boolean b() {
        return this.a.b();
    }

    public void c(boolean z4) {
        this.a.c(z4);
    }

    public void d(boolean z4) {
        this.a.d(z4);
    }

    public TransformationMethod e(TransformationMethod transformationMethod) {
        return this.a.e(transformationMethod);
    }
}
