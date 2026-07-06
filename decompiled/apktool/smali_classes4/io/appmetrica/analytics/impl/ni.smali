.class public final Lio/appmetrica/analytics/impl/ni;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/HashMap;

.field public final b:Lio/appmetrica/analytics/impl/z0;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/z0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/ni;->a:Ljava/util/HashMap;

    iput-object p1, p0, Lio/appmetrica/analytics/impl/ni;->b:Lio/appmetrica/analytics/impl/z0;

    return-void
.end method

.method public static a()Lio/appmetrica/analytics/impl/ni;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/mi;->a:Lio/appmetrica/analytics/impl/ni;

    return-object v0
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/String;)Lio/appmetrica/analytics/impl/fi;
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ni;->a:Ljava/util/HashMap;

    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/fi;

    if-nez v0, :cond_2

    iget-object v1, p0, Lio/appmetrica/analytics/impl/ni;->a:Ljava/util/HashMap;

    monitor-enter v1

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ni;->a:Ljava/util/HashMap;

    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/fi;

    if-nez v0, :cond_1

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/c4;->c:Lio/appmetrica/analytics/impl/S3;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/S3;->a()Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    move-result-object v0

    iget-object v2, p0, Lio/appmetrica/analytics/impl/ni;->b:Lio/appmetrica/analytics/impl/z0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lio/appmetrica/analytics/impl/y0;->e:Lio/appmetrica/analytics/impl/y0;

    if-nez v2, :cond_0

    new-instance v2, Lio/appmetrica/analytics/impl/li;

    invoke-direct {v2, p0, p1}, Lio/appmetrica/analytics/impl/li;-><init>(Lio/appmetrica/analytics/impl/ni;Landroid/content/Context;)V

    check-cast v0, Lio/appmetrica/analytics/impl/A9;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/A9;->b:Landroid/os/Handler;

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    new-instance v0, Lio/appmetrica/analytics/impl/fi;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    new-instance v2, Lio/appmetrica/analytics/impl/z0;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/z0;-><init>()V

    invoke-direct {v0, p1, p2, v2}, Lio/appmetrica/analytics/impl/fi;-><init>(Landroid/content/Context;Ljava/lang/String;Lio/appmetrica/analytics/impl/z0;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/ni;->a:Ljava/util/HashMap;

    invoke-virtual {p1, p2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, p2}, Lio/appmetrica/analytics/impl/fi;->d(Ljava/lang/String;)V

    :cond_1
    monitor-exit v1

    goto :goto_2

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_2
    :goto_2
    return-object v0
.end method
