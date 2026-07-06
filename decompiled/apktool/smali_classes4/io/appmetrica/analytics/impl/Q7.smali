.class public abstract Lio/appmetrica/analytics/impl/Q7;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;

.field public final c:Lio/appmetrica/analytics/impl/S7;

.field public final d:Lio/appmetrica/analytics/impl/ao;

.field public final e:Lio/appmetrica/analytics/impl/Hm;

.field public final f:Lio/appmetrica/analytics/impl/Ti;

.field public final g:Lio/appmetrica/analytics/impl/Ri;

.field public final h:Lio/appmetrica/analytics/impl/A6;

.field public i:Lio/appmetrica/analytics/impl/R7;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;Lio/appmetrica/analytics/impl/S7;Lio/appmetrica/analytics/impl/ao;Lio/appmetrica/analytics/impl/Hm;Lio/appmetrica/analytics/impl/Ti;Lio/appmetrica/analytics/impl/Ri;Lio/appmetrica/analytics/impl/A6;Lio/appmetrica/analytics/impl/R7;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Q7;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Q7;->b:Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Q7;->c:Lio/appmetrica/analytics/impl/S7;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/Q7;->d:Lio/appmetrica/analytics/impl/ao;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/Q7;->e:Lio/appmetrica/analytics/impl/Hm;

    iput-object p6, p0, Lio/appmetrica/analytics/impl/Q7;->f:Lio/appmetrica/analytics/impl/Ti;

    iput-object p7, p0, Lio/appmetrica/analytics/impl/Q7;->g:Lio/appmetrica/analytics/impl/Ri;

    iput-object p8, p0, Lio/appmetrica/analytics/impl/Q7;->h:Lio/appmetrica/analytics/impl/A6;

    iput-object p9, p0, Lio/appmetrica/analytics/impl/Q7;->i:Lio/appmetrica/analytics/impl/R7;

    return-void
.end method


# virtual methods
.method public final declared-synchronized a()Lio/appmetrica/analytics/impl/R7;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/appmetrica/analytics/impl/R7;"
        }
    .end annotation

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Q7;->i:Lio/appmetrica/analytics/impl/R7;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/U7;)Lio/appmetrica/analytics/impl/U7;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/U7;",
            ")",
            "Lio/appmetrica/analytics/impl/U7;"
        }
    .end annotation

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Q7;->h:Lio/appmetrica/analytics/impl/A6;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Q7;->a:Landroid/content/Context;

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/impl/A6;->a(Landroid/content/Context;)V

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Q7;->b(Lio/appmetrica/analytics/impl/U7;)Z

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/Q7;->c()Lio/appmetrica/analytics/impl/U7;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final b()Lio/appmetrica/analytics/impl/U7;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/appmetrica/analytics/impl/U7;"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Q7;->h:Lio/appmetrica/analytics/impl/A6;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Q7;->a:Landroid/content/Context;

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/impl/A6;->a(Landroid/content/Context;)V

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/Q7;->c()Lio/appmetrica/analytics/impl/U7;

    move-result-object v0

    return-object v0
.end method

.method public final declared-synchronized b(Lio/appmetrica/analytics/impl/U7;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/U7;",
            ")Z"
        }
    .end annotation

    .prologue
    const/4 v0, 0x1

    const/4 v1, 0x0

    monitor-enter p0

    :try_start_0
    invoke-interface {p1}, Lio/appmetrica/analytics/impl/U7;->a()Lio/appmetrica/analytics/impl/T7;

    move-result-object v2

    sget-object v3, Lio/appmetrica/analytics/impl/T7;->b:Lio/appmetrica/analytics/impl/T7;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v2, v3, :cond_0

    monitor-exit p0

    return v1

    :cond_0
    :try_start_1
    iget-object v2, p0, Lio/appmetrica/analytics/impl/Q7;->i:Lio/appmetrica/analytics/impl/R7;

    invoke-interface {v2}, Lio/appmetrica/analytics/impl/R7;->b()Ljava/lang/Object;

    move-result-object v2

    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v2, :cond_1

    monitor-exit p0

    return v1

    :cond_1
    :try_start_2
    iget-object v2, p0, Lio/appmetrica/analytics/impl/Q7;->d:Lio/appmetrica/analytics/impl/ao;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/Q7;->i:Lio/appmetrica/analytics/impl/R7;

    invoke-interface {v3}, Lio/appmetrica/analytics/impl/R7;->a()Ljava/util/List;

    move-result-object v3

    invoke-interface {v2, v3, p1}, Ll7/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-eqz v2, :cond_2

    move v3, v0

    goto :goto_0

    :cond_2
    move v3, v1

    :goto_0
    if-nez v2, :cond_3

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Q7;->i:Lio/appmetrica/analytics/impl/R7;

    invoke-interface {v2}, Lio/appmetrica/analytics/impl/R7;->a()Ljava/util/List;

    move-result-object v2

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_3
    :goto_1
    iget-object v4, p0, Lio/appmetrica/analytics/impl/Q7;->c:Lio/appmetrica/analytics/impl/S7;

    iget-object v5, p0, Lio/appmetrica/analytics/impl/Q7;->i:Lio/appmetrica/analytics/impl/R7;

    invoke-interface {v5}, Lio/appmetrica/analytics/impl/R7;->b()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, p1, v5}, Lio/appmetrica/analytics/impl/S7;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    move v4, v0

    goto :goto_2

    :cond_4
    iget-object p1, p0, Lio/appmetrica/analytics/impl/Q7;->i:Lio/appmetrica/analytics/impl/R7;

    invoke-interface {p1}, Lio/appmetrica/analytics/impl/R7;->b()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/U7;

    move v4, v1

    :goto_2
    if-nez v4, :cond_5

    if-eqz v3, :cond_6

    :cond_5
    iget-object v3, p0, Lio/appmetrica/analytics/impl/Q7;->i:Lio/appmetrica/analytics/impl/R7;

    iget-object v5, p0, Lio/appmetrica/analytics/impl/Q7;->e:Lio/appmetrica/analytics/impl/Hm;

    invoke-interface {v5, p1, v2}, Ll7/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/R7;

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Q7;->i:Lio/appmetrica/analytics/impl/R7;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Q7;->b:Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;

    invoke-interface {v2, p1}, Lio/appmetrica/analytics/coreapi/internal/data/ProtobufStateStorage;->save(Ljava/lang/Object;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/Q7;->i:Lio/appmetrica/analytics/impl/R7;

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/Object;

    aput-object v3, v2, v1

    aput-object p1, v2, v0

    const-string p1, "\uf6be"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v2}, Lio/appmetrica/analytics/impl/ej;->a(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_6
    monitor-exit p0

    return v4

    :goto_3
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1
.end method

.method public final declared-synchronized c()Lio/appmetrica/analytics/impl/U7;
    .locals 2

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Q7;->g:Lio/appmetrica/analytics/impl/Ri;

    invoke-interface {v0}, Lio/appmetrica/analytics/impl/Ri;->a()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Q7;->f:Lio/appmetrica/analytics/impl/Ti;

    invoke-interface {v0}, Ll7/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/U7;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Q7;->g:Lio/appmetrica/analytics/impl/Ri;

    invoke-interface {v1}, Lio/appmetrica/analytics/impl/Ri;->b()V

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/Q7;->b(Lio/appmetrica/analytics/impl/U7;)Z

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Q7;->i:Lio/appmetrica/analytics/impl/R7;

    invoke-interface {v0}, Lio/appmetrica/analytics/impl/R7;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/U7;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method
