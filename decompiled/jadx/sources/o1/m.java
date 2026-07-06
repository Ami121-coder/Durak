package o1;

import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public interface m {
    public static final m a = new a();

    /* loaded from: classes.dex */
    class a implements m {
        a() {
        }

        @Override // o1.m
        public long a() {
            throw new NoSuchElementException();
        }

        @Override // o1.m
        public long b() {
            throw new NoSuchElementException();
        }

        @Override // o1.m
        public boolean next() {
            return false;
        }
    }

    long a();

    long b();

    boolean next();
}
