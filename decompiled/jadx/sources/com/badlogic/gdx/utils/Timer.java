package com.badlogic.gdx.utils;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.LifecycleListener;

/* loaded from: classes.dex */
public class Timer {
    static TimerThread thread;
    static final Object threadLock = new Object();
    long stopTimeMillis;
    final Array<Task> tasks = new Array<>(false, 8);

    /* loaded from: classes.dex */
    public static abstract class Task implements Runnable {
        final Application app;
        long executeTimeMillis;
        long intervalMillis;
        int repeatCount;
        volatile Timer timer;

        public Task() {
            Application application = Gdx.app;
            this.app = application;
            if (application == null) {
                throw new IllegalStateException(com.google.android.play.core.common.Application.s("\u09c5"));
            }
        }

        public void cancel() {
            synchronized (Timer.threadLock) {
                try {
                    Timer.access$000().removePostedTask(this);
                    Timer timer = this.timer;
                    if (timer != null) {
                        synchronized (timer) {
                            timer.tasks.removeValue(this, true);
                            reset();
                        }
                    } else {
                        reset();
                    }
                } finally {
                }
            }
        }

        public synchronized long getExecuteTimeMillis() {
            return this.executeTimeMillis;
        }

        public boolean isScheduled() {
            return this.timer != null;
        }

        synchronized void reset() {
            this.executeTimeMillis = 0L;
            this.timer = null;
        }

        @Override // java.lang.Runnable
        public abstract void run();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class TimerThread implements Runnable, LifecycleListener {
        final Application app;
        Timer instance;
        long pauseTimeMillis;
        final Array<Timer> instances = new Array<>(1);
        final Array<Task> postedTasks = new Array<>(2);
        final Array<Task> runTasks = new Array<>(2);
        private final Runnable runPostedTasks = new Runnable() { // from class: com.badlogic.gdx.utils.Timer.TimerThread.1
            @Override // java.lang.Runnable
            public void run() {
                TimerThread.this.runPostedTasks();
            }
        };
        final Files files = Gdx.files;

        public TimerThread() {
            Application application = Gdx.app;
            this.app = application;
            application.addLifecycleListener(this);
            resume();
            Thread thread = new Thread(this, com.google.android.play.core.common.Application.s("ຎ"));
            thread.setDaemon(true);
            thread.start();
        }

        void addPostedTask(Task task) {
            synchronized (this.postedTasks) {
                try {
                    if (this.postedTasks.isEmpty()) {
                        task.app.postRunnable(this.runPostedTasks);
                    }
                    this.postedTasks.add(task);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.badlogic.gdx.LifecycleListener
        public void dispose() {
            Object obj = Timer.threadLock;
            synchronized (obj) {
                try {
                    synchronized (this.postedTasks) {
                        this.postedTasks.clear();
                    }
                    if (Timer.thread == this) {
                        Timer.thread = null;
                    }
                    this.instances.clear();
                    obj.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.app.removeLifecycleListener(this);
        }

        @Override // com.badlogic.gdx.LifecycleListener
        public void pause() {
            Object obj = Timer.threadLock;
            synchronized (obj) {
                this.pauseTimeMillis = System.nanoTime() / 1000000;
                obj.notifyAll();
            }
        }

        void removePostedTask(Task task) {
            synchronized (this.postedTasks) {
                try {
                    Array<Task> array = this.postedTasks;
                    Task[] taskArr = array.items;
                    for (int i4 = array.size - 1; i4 >= 0; i4--) {
                        if (taskArr[i4] == task) {
                            this.postedTasks.removeIndex(i4);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.badlogic.gdx.LifecycleListener
        public void resume() {
            synchronized (Timer.threadLock) {
                try {
                    long nanoTime = (System.nanoTime() / 1000000) - this.pauseTimeMillis;
                    int i4 = this.instances.size;
                    for (int i5 = 0; i5 < i4; i5++) {
                        this.instances.get(i5).delay(nanoTime);
                    }
                    this.pauseTimeMillis = 0L;
                    Timer.threadLock.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                synchronized (Timer.threadLock) {
                    try {
                        if (Timer.thread != this || this.files != Gdx.files) {
                            break;
                        }
                        long j2 = 5000;
                        if (this.pauseTimeMillis == 0) {
                            long nanoTime = System.nanoTime() / 1000000;
                            int i4 = this.instances.size;
                            long j4 = 5000;
                            for (int i5 = 0; i5 < i4; i5++) {
                                try {
                                    j4 = this.instances.get(i5).update(this, nanoTime, j4);
                                } catch (Throwable th) {
                                    throw new GdxRuntimeException(com.google.android.play.core.common.Application.s("ຏ") + this.instances.get(i5).getClass().getName(), th);
                                }
                            }
                            j2 = j4;
                        }
                        if (Timer.thread != this || this.files != Gdx.files) {
                            break;
                        } else if (j2 > 0) {
                            try {
                                Timer.threadLock.wait(j2);
                            } catch (InterruptedException unused) {
                            }
                        }
                    } finally {
                    }
                }
            }
            dispose();
        }

        void runPostedTasks() {
            synchronized (this.postedTasks) {
                this.runTasks.addAll(this.postedTasks);
                this.postedTasks.clear();
            }
            Array<Task> array = this.runTasks;
            Task[] taskArr = array.items;
            int i4 = array.size;
            for (int i5 = 0; i5 < i4; i5++) {
                taskArr[i5].run();
            }
            this.runTasks.clear();
        }
    }

    public Timer() {
        start();
    }

    static /* synthetic */ TimerThread access$000() {
        return thread();
    }

    public static Timer instance() {
        Timer timer;
        synchronized (threadLock) {
            try {
                TimerThread thread2 = thread();
                if (thread2.instance == null) {
                    thread2.instance = new Timer();
                }
                timer = thread2.instance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return timer;
    }

    public static Task post(Task task) {
        return instance().postTask(task);
    }

    public static Task schedule(Task task, float f4) {
        return instance().scheduleTask(task, f4);
    }

    public static Task schedule(Task task, float f4, float f5) {
        return instance().scheduleTask(task, f4, f5);
    }

    public static Task schedule(Task task, float f4, float f5, int i4) {
        return instance().scheduleTask(task, f4, f5, i4);
    }

    private static TimerThread thread() {
        TimerThread timerThread;
        synchronized (threadLock) {
            try {
                TimerThread timerThread2 = thread;
                if (timerThread2 != null) {
                    if (timerThread2.files != Gdx.files) {
                    }
                    timerThread = thread;
                }
                if (timerThread2 != null) {
                    timerThread2.dispose();
                }
                thread = new TimerThread();
                timerThread = thread;
            } catch (Throwable th) {
                throw th;
            }
        }
        return timerThread;
    }

    public void clear() {
        synchronized (threadLock) {
            TimerThread thread2 = thread();
            synchronized (this) {
                synchronized (thread2.postedTasks) {
                    try {
                        int i4 = this.tasks.size;
                        for (int i5 = 0; i5 < i4; i5++) {
                            Task task = this.tasks.get(i5);
                            thread2.removePostedTask(task);
                            task.reset();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.tasks.clear();
            }
        }
    }

    public synchronized void delay(long j2) {
        int i4 = this.tasks.size;
        for (int i5 = 0; i5 < i4; i5++) {
            Task task = this.tasks.get(i5);
            synchronized (task) {
                task.executeTimeMillis += j2;
            }
        }
    }

    public synchronized boolean isEmpty() {
        return this.tasks.size == 0;
    }

    public Task postTask(Task task) {
        return scheduleTask(task, 0.0f, 0.0f, 0);
    }

    public Task scheduleTask(Task task, float f4) {
        return scheduleTask(task, f4, 0.0f, 0);
    }

    public Task scheduleTask(Task task, float f4, float f5) {
        return scheduleTask(task, f4, f5, -1);
    }

    public Task scheduleTask(Task task, float f4, float f5, int i4) {
        Object obj = threadLock;
        synchronized (obj) {
            synchronized (this) {
                synchronized (task) {
                    if (task.timer != null) {
                        throw new IllegalArgumentException(com.google.android.play.core.common.Application.s("ຐ"));
                    }
                    task.timer = this;
                    long nanoTime = System.nanoTime() / 1000000;
                    long j2 = (f4 * 1000.0f) + nanoTime;
                    long j4 = thread.pauseTimeMillis;
                    if (j4 > 0) {
                        j2 -= nanoTime - j4;
                    }
                    task.executeTimeMillis = j2;
                    task.intervalMillis = f5 * 1000.0f;
                    task.repeatCount = i4;
                    this.tasks.add(task);
                }
            }
            obj.notifyAll();
        }
        return task;
    }

    public void start() {
        Object obj = threadLock;
        synchronized (obj) {
            try {
                Array<Timer> array = thread().instances;
                if (array.contains(this, true)) {
                    return;
                }
                array.add(this);
                if (this.stopTimeMillis > 0) {
                    delay((System.nanoTime() / 1000000) - this.stopTimeMillis);
                    this.stopTimeMillis = 0L;
                }
                obj.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void stop() {
        synchronized (threadLock) {
            try {
                if (thread().instances.removeValue(this, true)) {
                    this.stopTimeMillis = System.nanoTime() / 1000000;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    synchronized long update(TimerThread timerThread, long j2, long j4) {
        int i4 = this.tasks.size;
        int i5 = 0;
        while (i5 < i4) {
            Task task = this.tasks.get(i5);
            synchronized (task) {
                try {
                    long j5 = task.executeTimeMillis;
                    if (j5 > j2) {
                        j4 = Math.min(j4, j5 - j2);
                    } else {
                        if (task.repeatCount == 0) {
                            task.timer = null;
                            this.tasks.removeIndex(i5);
                            i5--;
                            i4--;
                        } else {
                            long j6 = task.intervalMillis;
                            task.executeTimeMillis = j2 + j6;
                            j4 = Math.min(j4, j6);
                            int i6 = task.repeatCount;
                            if (i6 > 0) {
                                task.repeatCount = i6 - 1;
                            }
                        }
                        timerThread.addPostedTask(task);
                    }
                } finally {
                }
            }
            i5++;
        }
        return j4;
    }
}
