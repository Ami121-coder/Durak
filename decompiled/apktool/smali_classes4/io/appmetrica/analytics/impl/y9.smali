.class public final Lio/appmetrica/analytics/impl/y9;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/concurrent/locks/ReentrantLock;

.field public final b:Lio/appmetrica/analytics/impl/Z9;


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/impl/Z9;

    invoke-direct {v1, p1, p2}, Lio/appmetrica/analytics/impl/Z9;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-direct {p0, v0, v1}, Lio/appmetrica/analytics/impl/y9;-><init>(Ljava/util/concurrent/locks/ReentrantLock;Lio/appmetrica/analytics/impl/Z9;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/locks/ReentrantLock;Lio/appmetrica/analytics/impl/Z9;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/y9;->a:Ljava/util/concurrent/locks/ReentrantLock;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/y9;->b:Lio/appmetrica/analytics/impl/Z9;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y9;->a:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y9;->b:Lio/appmetrica/analytics/impl/Z9;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Z9;->a()V

    return-void
.end method

.method public final b()V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y9;->b:Lio/appmetrica/analytics/impl/Z9;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Z9;->b()V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y9;->a:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-void
.end method

.method public final c()V
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/y9;->b:Lio/appmetrica/analytics/impl/Z9;

    monitor-enter v0

    :try_start_0
    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Z9;->b()V

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Z9;->a:Ljava/io/File;

    invoke-virtual {v1}, Ljava/io/File;->delete()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/y9;->a:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
