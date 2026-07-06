.class public final Lio/appmetrica/analytics/impl/ig;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/eg;


# instance fields
.field public final a:Z

.field public final b:Lio/appmetrica/analytics/impl/vi;

.field public final c:Lio/appmetrica/analytics/impl/Ue;

.field public final d:Lio/appmetrica/analytics/impl/M7;

.field public final e:Lio/appmetrica/analytics/impl/qg;

.field public final f:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Ue;Landroid/os/Handler;)V
    .locals 1

    invoke-virtual {p2}, Lio/appmetrica/analytics/impl/Ue;->s()Z

    move-result v0

    invoke-direct {p0, p1, p2, p3, v0}, Lio/appmetrica/analytics/impl/ig;-><init>(Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Ue;Landroid/os/Handler;Z)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Ue;Landroid/os/Handler;Z)V
    .locals 7

    new-instance v5, Lio/appmetrica/analytics/impl/M7;

    invoke-direct {v5, p4}, Lio/appmetrica/analytics/impl/M7;-><init>(Z)V

    new-instance v6, Lio/appmetrica/analytics/impl/qg;

    invoke-direct {v6}, Lio/appmetrica/analytics/impl/qg;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v6}, Lio/appmetrica/analytics/impl/ig;-><init>(Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Ue;Landroid/os/Handler;ZLio/appmetrica/analytics/impl/M7;Lio/appmetrica/analytics/impl/qg;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Ue;Landroid/os/Handler;ZLio/appmetrica/analytics/impl/M7;Lio/appmetrica/analytics/impl/qg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/ig;->b:Lio/appmetrica/analytics/impl/vi;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/ig;->c:Lio/appmetrica/analytics/impl/Ue;

    iput-boolean p4, p0, Lio/appmetrica/analytics/impl/ig;->a:Z

    iput-object p5, p0, Lio/appmetrica/analytics/impl/ig;->d:Lio/appmetrica/analytics/impl/M7;

    iput-object p6, p0, Lio/appmetrica/analytics/impl/ig;->e:Lio/appmetrica/analytics/impl/qg;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/ig;->f:Landroid/os/Handler;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 10

    .prologue
    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/ig;->a:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/ig;->b:Lio/appmetrica/analytics/impl/vi;

    new-instance v1, Lio/appmetrica/analytics/impl/sg;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/ig;->f:Landroid/os/Handler;

    invoke-direct {v1, v2, p0}, Lio/appmetrica/analytics/impl/sg;-><init>(Landroid/os/Handler;Lio/appmetrica/analytics/impl/eg;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    const-string v3, "\ufbed"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    invoke-static {}, Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;->getAnonymousInstance()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v9

    sget-object v1, Lio/appmetrica/analytics/impl/x9;->a:Ljava/util/Set;

    new-instance v1, Lio/appmetrica/analytics/impl/N3;

    sget-object v3, Lio/appmetrica/analytics/impl/cb;->c:Lio/appmetrica/analytics/impl/cb;

    const/16 v7, 0x1002

    const/4 v8, 0x0

    const-string v5, ""

    const-string v6, ""

    move-object v4, v1

    invoke-direct/range {v4 .. v9}, Lio/appmetrica/analytics/impl/N3;-><init>(Ljava/lang/String;Ljava/lang/String;IILio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iput-object v2, v1, Lio/appmetrica/analytics/impl/Q5;->m:Landroid/os/Bundle;

    iget-object v2, v0, Lio/appmetrica/analytics/impl/vi;->a:Lio/appmetrica/analytics/impl/G4;

    invoke-static {v1, v2}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-virtual {v0, v1, v2, v4, v3}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/Eh;ILjava/util/Map;)V

    :cond_0
    return-void
.end method

.method public final declared-synchronized a(Lio/appmetrica/analytics/DeferredDeeplinkListener;)V
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ig;->d:Lio/appmetrica/analytics/impl/M7;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/M7;->b:Lio/appmetrica/analytics/DeferredDeeplinkListener;

    iget-boolean p1, v0, Lio/appmetrica/analytics/impl/M7;->a:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/M7;->a(I)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/M7;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    :try_start_1
    iget-object p1, p0, Lio/appmetrica/analytics/impl/ig;->c:Lio/appmetrica/analytics/impl/Ue;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->u()Lio/appmetrica/analytics/impl/Ue;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p0

    return-void

    :catchall_1
    move-exception p1

    goto :goto_2

    :goto_1
    :try_start_2
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ig;->c:Lio/appmetrica/analytics/impl/Ue;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Ue;->u()Lio/appmetrica/analytics/impl/Ue;

    throw p1

    :goto_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1
.end method

.method public final declared-synchronized a(Lio/appmetrica/analytics/DeferredDeeplinkParametersListener;)V
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ig;->d:Lio/appmetrica/analytics/impl/M7;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/M7;->c:Lio/appmetrica/analytics/DeferredDeeplinkParametersListener;

    iget-boolean p1, v0, Lio/appmetrica/analytics/impl/M7;->a:Z

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/M7;->a(I)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/M7;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    :try_start_1
    iget-object p1, p0, Lio/appmetrica/analytics/impl/ig;->c:Lio/appmetrica/analytics/impl/Ue;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Ue;->u()Lio/appmetrica/analytics/impl/Ue;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit p0

    return-void

    :catchall_1
    move-exception p1

    goto :goto_2

    :goto_1
    :try_start_2
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ig;->c:Lio/appmetrica/analytics/impl/Ue;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Ue;->u()Lio/appmetrica/analytics/impl/Ue;

    throw p1

    :goto_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/mg;)V
    .locals 2

    .prologue
    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    iget-object p1, p1, Lio/appmetrica/analytics/impl/mg;->a:Ljava/lang/String;

    :goto_0
    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/ig;->a:Z

    if-nez v0, :cond_1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ig;->d:Lio/appmetrica/analytics/impl/M7;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/ig;->e:Lio/appmetrica/analytics/impl/qg;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/qg;->a(Ljava/lang/String;)Lio/appmetrica/analytics/impl/K7;

    move-result-object p1

    iput-object p1, v0, Lio/appmetrica/analytics/impl/M7;->d:Lio/appmetrica/analytics/impl/K7;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/M7;->a()V

    monitor-exit p0

    goto :goto_1

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    :goto_1
    return-void
.end method
