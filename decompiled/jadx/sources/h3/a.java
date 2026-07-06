package h3;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    private static final Map f9392e = new HashMap();
    private final File a;

    /* renamed from: b, reason: collision with root package name */
    private final Lock f9393b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f9394c;

    /* renamed from: d, reason: collision with root package name */
    private FileChannel f9395d;

    public a(String str, File file, boolean z4) {
        File file2 = new File(file, str + ".lck");
        this.a = file2;
        this.f9393b = a(file2.getAbsolutePath());
        this.f9394c = z4;
    }

    private static Lock a(String str) {
        Lock lock;
        Map map = f9392e;
        synchronized (map) {
            try {
                lock = (Lock) map.get(str);
                if (lock == null) {
                    lock = new ReentrantLock();
                    map.put(str, lock);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lock;
    }

    public void b() {
        this.f9393b.lock();
        if (this.f9394c) {
            try {
                FileChannel channel = new FileOutputStream(this.a).getChannel();
                this.f9395d = channel;
                channel.lock();
            } catch (IOException e4) {
                throw new IllegalStateException("Unable to grab copy lock.", e4);
            }
        }
    }

    public void c() {
        FileChannel fileChannel = this.f9395d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
        this.f9393b.unlock();
    }
}
