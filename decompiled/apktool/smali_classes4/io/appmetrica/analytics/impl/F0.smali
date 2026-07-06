.class public final Lio/appmetrica/analytics/impl/F0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Cb;

.field public final b:Lio/appmetrica/analytics/impl/Db;

.field public final c:Lio/appmetrica/analytics/impl/Fb;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/c4;->d()Lio/appmetrica/analytics/impl/z0;

    move-result-object v0

    new-instance v1, Lio/appmetrica/analytics/impl/Cb;

    invoke-direct {v1, v0}, Lio/appmetrica/analytics/impl/Cb;-><init>(Lio/appmetrica/analytics/impl/z0;)V

    iput-object v1, p0, Lio/appmetrica/analytics/impl/F0;->a:Lio/appmetrica/analytics/impl/Cb;

    new-instance v0, Lio/appmetrica/analytics/impl/Db;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Db;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/F0;->b:Lio/appmetrica/analytics/impl/Db;

    new-instance v0, Lio/appmetrica/analytics/impl/Fb;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Fb;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/F0;->c:Lio/appmetrica/analytics/impl/Fb;

    return-void
.end method

.method public static final a(Lio/appmetrica/analytics/impl/F0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    .prologue
    const/4 v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x3

    iget-object p0, p0, Lio/appmetrica/analytics/impl/F0;->c:Lio/appmetrica/analytics/impl/Fb;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "\uf744"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez p1, :cond_0

    const-string p1, "\uf745"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :cond_0
    invoke-static {v4, p1}, Lz6/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object p1

    const-string v4, "\uf746"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez p2, :cond_1

    const-string p2, "\uf745"

    invoke-static {p2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    :cond_1
    invoke-static {v4, p2}, Lz6/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object p2

    const-string v4, "\uf747"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez p3, :cond_2

    const-string p3, "\uf745"

    invoke-static {p3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    :cond_2
    invoke-static {v4, p3}, Lz6/g;->a(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object p3

    new-array v4, v3, [Lkotlin/Pair;

    aput-object p1, v4, v2

    aput-object p2, v4, v1

    aput-object p3, v4, v0

    invoke-static {v4}, Lkotlin/collections/c;->o([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    const/4 p2, 0x4

    invoke-static {p2}, Lio/appmetrica/analytics/ModuleEvent;->newBuilder(I)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object p2

    const-string p3, "\uf748"

    invoke-static {p3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Lio/appmetrica/analytics/ModuleEvent$Builder;->withName(Ljava/lang/String;)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object p2

    monitor-enter p0

    :try_start_0
    iget-object p3, p0, Lio/appmetrica/analytics/impl/Fb;->a:Ljava/util/List;

    if-nez p3, :cond_3

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object p3

    iget-object p3, p3, Lio/appmetrica/analytics/impl/c4;->g:Lio/appmetrica/analytics/impl/F5;

    invoke-virtual {p3}, Lio/appmetrica/analytics/impl/F5;->a()Landroid/content/Context;

    move-result-object p3

    if-eqz p3, :cond_3

    new-instance v4, Lio/appmetrica/analytics/impl/Pd;

    invoke-direct {v4}, Lio/appmetrica/analytics/impl/Pd;-><init>()V

    new-instance v5, Lio/appmetrica/analytics/impl/en;

    invoke-direct {v5, p3}, Lio/appmetrica/analytics/impl/en;-><init>(Landroid/content/Context;)V

    new-instance p3, Lio/appmetrica/analytics/impl/Io;

    invoke-direct {p3}, Lio/appmetrica/analytics/impl/Io;-><init>()V

    new-array v3, v3, [Lio/appmetrica/analytics/impl/t;

    aput-object v4, v3, v2

    aput-object v5, v3, v1

    aput-object p3, v3, v0

    invoke-static {v3}, La7/r;->m([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p3

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Fb;->a:Ljava/util/List;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_3
    :goto_0
    iget-object p3, p0, Lio/appmetrica/analytics/impl/Fb;->a:Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    if-eqz p3, :cond_4

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lio/appmetrica/analytics/impl/t;

    invoke-interface {p3, p1}, Lio/appmetrica/analytics/impl/t;->a(Ljava/util/Map;)Ljava/util/Map;

    goto :goto_1

    :cond_4
    invoke-virtual {p2, p1}, Lio/appmetrica/analytics/ModuleEvent$Builder;->withAttributes(Ljava/util/Map;)Lio/appmetrica/analytics/ModuleEvent$Builder;

    move-result-object p0

    invoke-virtual {p0}, Lio/appmetrica/analytics/ModuleEvent$Builder;->build()Lio/appmetrica/analytics/ModuleEvent;

    move-result-object p0

    invoke-static {p0}, Lio/appmetrica/analytics/ModulesFacade;->reportEvent(Lio/appmetrica/analytics/ModuleEvent;)V

    return-void

    :goto_2
    monitor-exit p0

    throw p1
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/F0;->a:Lio/appmetrica/analytics/impl/Cb;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Cb;->c:Lio/appmetrica/analytics/impl/gl;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/gl;->a(Ljava/lang/Void;)Lio/appmetrica/analytics/impl/po;

    move-result-object v1

    iget-boolean v1, v1, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v1, :cond_0

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Cb;->d:Lio/appmetrica/analytics/impl/be;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/be;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    move-result-object v1

    iget-boolean v1, v1, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v1, :cond_0

    iget-object v1, v0, Lio/appmetrica/analytics/impl/Cb;->e:Lio/appmetrica/analytics/impl/be;

    invoke-virtual {v1, p2}, Lio/appmetrica/analytics/impl/be;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    move-result-object v1

    iget-boolean v1, v1, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v1, :cond_0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Cb;->f:Lio/appmetrica/analytics/impl/be;

    invoke-virtual {v0, p3}, Lio/appmetrica/analytics/impl/be;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    move-result-object v0

    iget-boolean v0, v0, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/F0;->b:Lio/appmetrica/analytics/impl/Db;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/c4;->c:Lio/appmetrica/analytics/impl/S3;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/S3;->a()Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    move-result-object v0

    new-instance v1, Lio/appmetrica/analytics/impl/cp;

    invoke-direct {v1, p0, p1, p2, p3}, Lio/appmetrica/analytics/impl/cp;-><init>(Lio/appmetrica/analytics/impl/F0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    check-cast v0, Lio/appmetrica/analytics/impl/A9;

    iget-object p1, v0, Lio/appmetrica/analytics/impl/A9;->b:Landroid/os/Handler;

    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\uf749"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\uf74a"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\uf74b"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    sget-object p2, Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;->Companion:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger$Companion;

    invoke-virtual {p2}, Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger$Companion;->getAnonymousInstance()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object p2

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "\uf74c"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 p3, 0x0

    new-array p3, p3, [Ljava/lang/Object;

    invoke-virtual {p2, p1, p3}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->warning(Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    return-void
.end method
