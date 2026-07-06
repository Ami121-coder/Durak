.class public final Lio/appmetrica/analytics/impl/kg;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/HashSet;

.field public b:Lio/appmetrica/analytics/impl/mg;

.field public c:Z

.field public final d:Lio/appmetrica/analytics/impl/vo;

.field public final e:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/vo;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/kg;->a:Ljava/util/HashSet;

    iput-object p1, p0, Lio/appmetrica/analytics/impl/kg;->e:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/kg;->d:Lio/appmetrica/analytics/impl/vo;

    invoke-virtual {p2}, Lio/appmetrica/analytics/impl/vo;->b()Lio/appmetrica/analytics/impl/mg;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/kg;->b:Lio/appmetrica/analytics/impl/mg;

    invoke-virtual {p2}, Lio/appmetrica/analytics/impl/vo;->c()Z

    move-result p1

    iput-boolean p1, p0, Lio/appmetrica/analytics/impl/kg;->c:Z

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    .prologue
    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/kg;->c:Z

    if-nez v0, :cond_0

    new-instance v0, Lio/appmetrica/analytics/impl/dg;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/kg;->e:Landroid/content/Context;

    new-instance v2, Lio/appmetrica/analytics/impl/ug;

    sget-object v3, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    iget-object v3, v3, Lio/appmetrica/analytics/impl/oa;->d:Lio/appmetrica/analytics/impl/jk;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/jk;->a()Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    move-result-object v3

    invoke-static {v1, v3}, Lio/appmetrica/analytics/impl/ug;->a(Landroid/content/Context;Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;)Lio/appmetrica/analytics/impl/Pa;

    move-result-object v3

    invoke-direct {v2, v3}, Lio/appmetrica/analytics/impl/ug;-><init>(Lio/appmetrica/analytics/impl/Pa;)V

    new-instance v4, Lio/appmetrica/analytics/impl/Aa;

    invoke-direct {v4, v1}, Lio/appmetrica/analytics/impl/Aa;-><init>(Landroid/content/Context;)V

    new-instance v5, Lio/appmetrica/analytics/impl/vg;

    invoke-direct {v5, v1}, Lio/appmetrica/analytics/impl/vg;-><init>(Landroid/content/Context;)V

    invoke-direct {v0, p0, v2, v4, v5}, Lio/appmetrica/analytics/impl/dg;-><init>(Lio/appmetrica/analytics/impl/kg;Lio/appmetrica/analytics/impl/ug;Lio/appmetrica/analytics/impl/Aa;Lio/appmetrica/analytics/impl/vg;)V

    iget-object v0, v0, Lio/appmetrica/analytics/impl/dg;->f:Lz6/f;

    invoke-interface {v0}, Lz6/f;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/rg;

    :try_start_0
    invoke-interface {v3, v0}, Lio/appmetrica/analytics/impl/Pa;->a(Lio/appmetrica/analytics/impl/rg;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/impl/rg;->a(Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    return-void
.end method

.method public final declared-synchronized a(Lio/appmetrica/analytics/impl/mg;)V
    .locals 2

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/kg;->a:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/appmetrica/analytics/impl/og;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/og;->a(Lio/appmetrica/analytics/impl/mg;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized a(Lio/appmetrica/analytics/impl/og;)V
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/kg;->a:Ljava/util/HashSet;

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/kg;->c:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/kg;->b:Lio/appmetrica/analytics/impl/mg;

    invoke-virtual {p1, v0}, Lio/appmetrica/analytics/impl/og;->a(Lio/appmetrica/analytics/impl/mg;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
