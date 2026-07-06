.class public final Lio/appmetrica/analytics/impl/U;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Ba;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:Lio/appmetrica/analytics/impl/N;

.field public final g:Lio/appmetrica/analytics/impl/N;

.field public final h:Lio/appmetrica/analytics/impl/N;

.field public i:Ljava/util/concurrent/FutureTask;

.field public final j:Lio/appmetrica/analytics/impl/J;

.field public volatile k:Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;

.field public l:Lio/appmetrica/analytics/impl/G;

.field public m:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;Lio/appmetrica/analytics/impl/em;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/U;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/U;->b:Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;

    const-string p1, "\uf9bd"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/U;->c:Ljava/lang/String;

    const-string p1, "\uf9be"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/U;->d:Ljava/lang/String;

    const-string p1, "\uf9bf"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/U;->e:Ljava/lang/String;

    new-instance p1, Lio/appmetrica/analytics/impl/N;

    new-instance p2, Lio/appmetrica/analytics/impl/yg;

    const-string v0, "\uf9c0"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Lio/appmetrica/analytics/impl/yg;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lio/appmetrica/analytics/impl/N;-><init>(Lio/appmetrica/analytics/impl/K;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/U;->f:Lio/appmetrica/analytics/impl/N;

    new-instance p1, Lio/appmetrica/analytics/impl/N;

    new-instance p2, Lio/appmetrica/analytics/impl/yg;

    const-string v0, "\uf9c1"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Lio/appmetrica/analytics/impl/yg;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lio/appmetrica/analytics/impl/N;-><init>(Lio/appmetrica/analytics/impl/K;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/U;->g:Lio/appmetrica/analytics/impl/N;

    new-instance p1, Lio/appmetrica/analytics/impl/N;

    new-instance p2, Lio/appmetrica/analytics/impl/yg;

    const-string v0, "\uf9c2"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Lio/appmetrica/analytics/impl/yg;-><init>(Ljava/lang/String;)V

    invoke-direct {p1, p2}, Lio/appmetrica/analytics/impl/N;-><init>(Lio/appmetrica/analytics/impl/K;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/U;->h:Lio/appmetrica/analytics/impl/N;

    new-instance p1, Lio/appmetrica/analytics/impl/J;

    invoke-direct {p1, p3}, Lio/appmetrica/analytics/impl/J;-><init>(Lio/appmetrica/analytics/impl/em;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/U;->j:Lio/appmetrica/analytics/impl/J;

    new-instance p1, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;

    invoke-direct {p1}, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/U;->k:Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;

    new-instance p1, Lio/appmetrica/analytics/impl/G;

    const/4 p2, 0x4

    invoke-direct {p1, p2, p2, p2}, Lio/appmetrica/analytics/impl/G;-><init>(III)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/U;->l:Lio/appmetrica/analytics/impl/G;

    return-void
.end method

.method public static final synthetic a(Lio/appmetrica/analytics/impl/U;)Landroid/content/Context;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/U;->a:Landroid/content/Context;

    return-object p0
.end method

.method public static final a(ZLio/appmetrica/analytics/impl/G;Lio/appmetrica/analytics/impl/U;Lio/appmetrica/analytics/impl/Fi;)Ljava/lang/Void;
    .locals 7

    .prologue
    if-nez p0, :cond_0

    iget-object p0, p2, Lio/appmetrica/analytics/impl/U;->l:Lio/appmetrica/analytics/impl/G;

    invoke-static {p1, p0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_4

    :cond_0
    iget-object p0, p2, Lio/appmetrica/analytics/impl/U;->k:Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;

    new-instance v0, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;

    iget v1, p1, Lio/appmetrica/analytics/impl/G;->a:I

    new-instance v2, Lio/appmetrica/analytics/impl/Q;

    invoke-direct {v2, p2}, Lio/appmetrica/analytics/impl/Q;-><init>(Lio/appmetrica/analytics/impl/U;)V

    invoke-virtual {p2, v1, v2}, Lio/appmetrica/analytics/impl/U;->a(ILl7/a;)Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    move-result-object v1

    invoke-virtual {p0}, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;->getGoogle()Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    move-result-object v2

    iget-object v3, v1, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;->mStatus:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    sget-object v4, Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;->UNKNOWN:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    if-ne v3, v4, :cond_1

    new-instance v5, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    iget-object v2, v2, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;->mAdTrackingInfo:Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfo;

    iget-object v1, v1, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;->mErrorExplanation:Ljava/lang/String;

    invoke-direct {v5, v2, v3, v1}, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;-><init>(Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfo;Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;Ljava/lang/String;)V

    move-object v1, v5

    :cond_1
    iget v2, p1, Lio/appmetrica/analytics/impl/G;->b:I

    new-instance v3, Lio/appmetrica/analytics/impl/S;

    invoke-direct {v3, p2}, Lio/appmetrica/analytics/impl/S;-><init>(Lio/appmetrica/analytics/impl/U;)V

    invoke-virtual {p2, v2, v3}, Lio/appmetrica/analytics/impl/U;->a(ILl7/a;)Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    move-result-object v2

    invoke-virtual {p0}, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;->getHuawei()Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    move-result-object v3

    iget-object v5, v2, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;->mStatus:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    if-ne v5, v4, :cond_2

    new-instance v6, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    iget-object v3, v3, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;->mAdTrackingInfo:Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfo;

    iget-object v2, v2, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;->mErrorExplanation:Ljava/lang/String;

    invoke-direct {v6, v3, v5, v2}, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;-><init>(Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfo;Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;Ljava/lang/String;)V

    move-object v2, v6

    :cond_2
    iget p1, p1, Lio/appmetrica/analytics/impl/G;->c:I

    new-instance v3, Lio/appmetrica/analytics/impl/T;

    invoke-direct {v3, p2, p3}, Lio/appmetrica/analytics/impl/T;-><init>(Lio/appmetrica/analytics/impl/U;Lio/appmetrica/analytics/impl/Fi;)V

    invoke-virtual {p2, p1, v3}, Lio/appmetrica/analytics/impl/U;->a(ILl7/a;)Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    move-result-object p1

    invoke-virtual {p0}, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;->getYandex()Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    move-result-object p0

    iget-object p3, p1, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;->mStatus:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    if-ne p3, v4, :cond_3

    new-instance v3, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    iget-object p0, p0, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;->mAdTrackingInfo:Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfo;

    iget-object p1, p1, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;->mErrorExplanation:Ljava/lang/String;

    invoke-direct {v3, p0, p3, p1}, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;-><init>(Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfo;Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;Ljava/lang/String;)V

    move-object p1, v3

    :cond_3
    invoke-direct {v0, v1, v2, p1}, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;-><init>(Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;)V

    iput-object v0, p2, Lio/appmetrica/analytics/impl/U;->k:Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;

    :cond_4
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final synthetic b(Lio/appmetrica/analytics/impl/U;)Lio/appmetrica/analytics/impl/K;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/U;->f:Lio/appmetrica/analytics/impl/N;

    return-object p0
.end method

.method public static final synthetic c(Lio/appmetrica/analytics/impl/U;)Lio/appmetrica/analytics/impl/K;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/U;->g:Lio/appmetrica/analytics/impl/N;

    return-object p0
.end method

.method public static final synthetic d(Lio/appmetrica/analytics/impl/U;)Lio/appmetrica/analytics/impl/K;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/U;->h:Lio/appmetrica/analytics/impl/N;

    return-object p0
.end method

.method public static final e(Lio/appmetrica/analytics/impl/U;)Ljava/lang/Void;
    .locals 6

    new-instance v0, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/U;->l:Lio/appmetrica/analytics/impl/G;

    iget v1, v1, Lio/appmetrica/analytics/impl/G;->a:I

    new-instance v2, Lio/appmetrica/analytics/impl/Q;

    invoke-direct {v2, p0}, Lio/appmetrica/analytics/impl/Q;-><init>(Lio/appmetrica/analytics/impl/U;)V

    invoke-virtual {p0, v1, v2}, Lio/appmetrica/analytics/impl/U;->a(ILl7/a;)Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    move-result-object v1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/U;->l:Lio/appmetrica/analytics/impl/G;

    iget v2, v2, Lio/appmetrica/analytics/impl/G;->b:I

    new-instance v3, Lio/appmetrica/analytics/impl/S;

    invoke-direct {v3, p0}, Lio/appmetrica/analytics/impl/S;-><init>(Lio/appmetrica/analytics/impl/U;)V

    invoke-virtual {p0, v2, v3}, Lio/appmetrica/analytics/impl/U;->a(ILl7/a;)Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    move-result-object v2

    iget-object v3, p0, Lio/appmetrica/analytics/impl/U;->l:Lio/appmetrica/analytics/impl/G;

    iget v3, v3, Lio/appmetrica/analytics/impl/G;->c:I

    new-instance v4, Lio/appmetrica/analytics/impl/Xd;

    invoke-direct {v4}, Lio/appmetrica/analytics/impl/Xd;-><init>()V

    new-instance v5, Lio/appmetrica/analytics/impl/T;

    invoke-direct {v5, p0, v4}, Lio/appmetrica/analytics/impl/T;-><init>(Lio/appmetrica/analytics/impl/U;Lio/appmetrica/analytics/impl/Fi;)V

    invoke-virtual {p0, v3, v5}, Lio/appmetrica/analytics/impl/U;->a(ILl7/a;)Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    move-result-object v3

    invoke-direct {v0, v1, v2, v3}, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;-><init>(Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/U;->k:Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;

    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public final a(ILl7/a;)Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;
    .locals 2

    .prologue
    const/4 v0, 0x0

    if-eqz p1, :cond_4

    const/4 v1, 0x1

    sub-int/2addr p1, v1

    if-eqz p1, :cond_3

    if-eq p1, v1, :cond_2

    const/4 p2, 0x2

    if-eq p1, p2, :cond_1

    const/4 p2, 0x3

    if-ne p1, p2, :cond_0

    new-instance p1, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    sget-object p2, Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;->UNKNOWN:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/U;->e:Ljava/lang/String;

    invoke-direct {p1, v0, p2, v1}, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;-><init>(Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfo;Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    new-instance p1, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    sget-object p2, Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;->FEATURE_DISABLED:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/U;->d:Ljava/lang/String;

    invoke-direct {p1, v0, p2, v1}, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;-><init>(Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfo;Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    new-instance p1, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    sget-object p2, Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;->FORBIDDEN_BY_CLIENT_CONFIG:Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/U;->c:Ljava/lang/String;

    invoke-direct {p1, v0, p2, v1}, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;-><init>(Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfo;Lio/appmetrica/analytics/coreapi/internal/identifiers/IdentifierStatus;Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    invoke-interface {p2}, Ll7/a;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/coreapi/internal/identifiers/AdTrackingInfoResult;

    :goto_0
    return-object p1

    :cond_4
    throw v0
.end method

.method public final declared-synchronized a()Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    new-instance v0, Lio/appmetrica/analytics/impl/Xd;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Xd;-><init>()V

    invoke-virtual {p0, v0}, Lio/appmetrica/analytics/impl/U;->a(Lio/appmetrica/analytics/impl/Fi;)Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;

    move-result-object v0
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

.method public final declared-synchronized a(Lio/appmetrica/analytics/impl/Fi;)Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;
    .locals 1

    .prologue
    monitor-enter p0

    const/4 v0, 0x1

    :try_start_0
    invoke-virtual {p0, p1, v0}, Lio/appmetrica/analytics/impl/U;->a(Lio/appmetrica/analytics/impl/Fi;Z)Ljava/util/concurrent/FutureTask;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {p1}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    :goto_0
    :try_start_2
    iget-object p1, p0, Lio/appmetrica/analytics/impl/U;->k:Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-object p1

    :goto_1
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/Fi;Z)Ljava/util/concurrent/FutureTask;
    .locals 3

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/U;->j:Lio/appmetrica/analytics/impl/J;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/J;->a()Lio/appmetrica/analytics/impl/G;

    move-result-object v0

    new-instance v1, Ljava/util/concurrent/FutureTask;

    new-instance v2, Lio/appmetrica/analytics/impl/up;

    invoke-direct {v2, p2, v0, p0, p1}, Lio/appmetrica/analytics/impl/up;-><init>(ZLio/appmetrica/analytics/impl/G;Lio/appmetrica/analytics/impl/U;Lio/appmetrica/analytics/impl/Fi;)V

    invoke-direct {v1, v2}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    iput-object v1, p0, Lio/appmetrica/analytics/impl/U;->i:Ljava/util/concurrent/FutureTask;

    iget-object p1, p0, Lio/appmetrica/analytics/impl/U;->b:Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;

    invoke-interface {p1, v1}, Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;->execute(Ljava/lang/Runnable;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/U;->i:Ljava/util/concurrent/FutureTask;

    if-nez p1, :cond_0

    const-string p1, "\uf9c3"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V

    const/4 p1, 0x0

    :cond_0
    return-object p1
.end method

.method public final declared-synchronized a(Lio/appmetrica/analytics/impl/em;)V
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/U;->j:Lio/appmetrica/analytics/impl/J;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/J;->a(Lio/appmetrica/analytics/impl/em;)V

    new-instance p1, Lio/appmetrica/analytics/impl/Xd;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/Xd;-><init>()V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lio/appmetrica/analytics/impl/U;->a(Lio/appmetrica/analytics/impl/Fi;Z)Ljava/util/concurrent/FutureTask;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized b(Z)V
    .locals 1

    .prologue
    monitor-enter p0

    const/4 v0, 0x1

    :try_start_0
    iput-boolean v0, p0, Lio/appmetrica/analytics/impl/U;->m:Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/U;->j:Lio/appmetrica/analytics/impl/J;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/J;->b:Lio/appmetrica/analytics/coreutils/internal/toggle/SavableToggle;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/coreutils/internal/toggle/SavableToggle;->update(Z)V

    new-instance p1, Lio/appmetrica/analytics/impl/Xd;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/Xd;-><init>()V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lio/appmetrica/analytics/impl/U;->a(Lio/appmetrica/analytics/impl/Fi;Z)Ljava/util/concurrent/FutureTask;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized c(Z)V
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lio/appmetrica/analytics/impl/U;->m:Z

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/U;->b(Z)V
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

.method public final declared-synchronized getIdentifiers()Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;
    .locals 1

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/U;->i:Ljava/util/concurrent/FutureTask;

    if-nez v0, :cond_0

    const-string v0, "\uf9c3"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lkotlin/jvm/internal/p;->w(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    :try_start_1
    invoke-virtual {v0}, Ljava/util/concurrent/FutureTask;->get()Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    :try_start_2
    iget-object v0, p0, Lio/appmetrica/analytics/impl/U;->k:Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v0
.end method

.method public final declared-synchronized getIdentifiers(Landroid/content/Context;)Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;
    .locals 0

    .prologue
    monitor-enter p0

    :try_start_0
    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/U;->getIdentifiers()Lio/appmetrica/analytics/coreapi/internal/identifiers/AdvertisingIdsHolder;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized init()V
    .locals 2

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/U;->i:Ljava/util/concurrent/FutureTask;

    if-nez v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/U;->j:Lio/appmetrica/analytics/impl/J;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/J;->a()Lio/appmetrica/analytics/impl/G;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/U;->l:Lio/appmetrica/analytics/impl/G;

    new-instance v0, Ljava/util/concurrent/FutureTask;

    new-instance v1, Lio/appmetrica/analytics/impl/vp;

    invoke-direct {v1, p0}, Lio/appmetrica/analytics/impl/vp;-><init>(Lio/appmetrica/analytics/impl/U;)V

    invoke-direct {v0, v1}, Ljava/util/concurrent/FutureTask;-><init>(Ljava/util/concurrent/Callable;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/U;->i:Ljava/util/concurrent/FutureTask;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/U;->b:Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;

    invoke-interface {v1, v0}, Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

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

    throw v0
.end method
