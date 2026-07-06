.class public final Lio/appmetrica/analytics/impl/pg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/jg;


# instance fields
.field public final a:Ljava/util/HashSet;

.field public b:Z

.field public c:Lio/appmetrica/analytics/impl/mg;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-static {}, Lio/appmetrica/analytics/impl/oa;->k()Lio/appmetrica/analytics/impl/oa;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/oa;->u()Lio/appmetrica/analytics/impl/kg;

    move-result-object v0

    invoke-direct {p0, v0}, Lio/appmetrica/analytics/impl/pg;-><init>(Lio/appmetrica/analytics/impl/kg;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/kg;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/pg;->a:Ljava/util/HashSet;

    new-instance v0, Lio/appmetrica/analytics/impl/wl;

    invoke-direct {v0, p0}, Lio/appmetrica/analytics/impl/wl;-><init>(Lio/appmetrica/analytics/impl/jg;)V

    invoke-virtual {p1, v0}, Lio/appmetrica/analytics/impl/kg;->a(Lio/appmetrica/analytics/impl/og;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/kg;->a()V

    return-void
.end method


# virtual methods
.method public final declared-synchronized a(Lio/appmetrica/analytics/impl/eg;)V
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/pg;->a:Ljava/util/HashSet;

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/pg;->b:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/pg;->c:Lio/appmetrica/analytics/impl/mg;

    invoke-interface {p1, v0}, Lio/appmetrica/analytics/impl/eg;->a(Lio/appmetrica/analytics/impl/mg;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/pg;->a:Ljava/util/HashSet;

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z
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

.method public final declared-synchronized a(Lio/appmetrica/analytics/impl/mg;)V
    .locals 6

    .prologue
    const/4 v0, 0x1

    monitor-enter p0

    if-eqz p1, :cond_0

    :try_start_0
    invoke-static {}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getMainPublicOrAnonymousLogger()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v1

    iget-object v2, p1, Lio/appmetrica/analytics/impl/mg;->d:Lio/appmetrica/analytics/impl/lg;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/lg;->a:Ljava/lang/String;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/mg;->a:Ljava/lang/String;

    const/4 v4, 0x2

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object v2, v4, v5

    aput-object v3, v4, v0

    const-string v2, "\ufcdd"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, v4}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    iput-object p1, p0, Lio/appmetrica/analytics/impl/pg;->c:Lio/appmetrica/analytics/impl/mg;

    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/pg;->b:Z

    iget-object p1, p0, Lio/appmetrica/analytics/impl/pg;->a:Ljava/util/HashSet;

    invoke-virtual {p1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/eg;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/pg;->c:Lio/appmetrica/analytics/impl/mg;

    invoke-interface {v0, v1}, Lio/appmetrica/analytics/impl/eg;->a(Lio/appmetrica/analytics/impl/mg;)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, Lio/appmetrica/analytics/impl/pg;->a:Ljava/util/HashSet;

    invoke-virtual {p1}, Ljava/util/HashSet;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
