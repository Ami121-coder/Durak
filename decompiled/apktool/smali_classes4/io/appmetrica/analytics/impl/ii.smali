.class public final Lio/appmetrica/analytics/impl/ii;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Ta;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/appmetrica/analytics/impl/Af;

.field public final c:Lio/appmetrica/analytics/impl/vi;

.field public final d:Landroid/os/Handler;

.field public final e:Lio/appmetrica/analytics/impl/Nl;

.field public final f:Lio/appmetrica/analytics/impl/tc;

.field public final g:Ljava/util/LinkedHashMap;

.field public final h:Lio/appmetrica/analytics/impl/Dn;

.field public final i:Ljava/util/List;

.field public j:Lio/appmetrica/analytics/impl/ic;

.field public k:Lio/appmetrica/analytics/impl/m6;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/impl/vi;Landroid/os/Handler;Lio/appmetrica/analytics/impl/Nl;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/ii;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/ii;->b:Lio/appmetrica/analytics/impl/Af;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/ii;->c:Lio/appmetrica/analytics/impl/vi;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/ii;->d:Landroid/os/Handler;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/ii;->e:Lio/appmetrica/analytics/impl/Nl;

    new-instance p4, Lio/appmetrica/analytics/impl/tc;

    invoke-direct {p4, p1, p2, p3, p5}, Lio/appmetrica/analytics/impl/tc;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Nl;)V

    iput-object p4, p0, Lio/appmetrica/analytics/impl/ii;->f:Lio/appmetrica/analytics/impl/tc;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/ii;->g:Ljava/util/LinkedHashMap;

    new-instance p2, Lio/appmetrica/analytics/impl/Dn;

    new-instance p3, Lio/appmetrica/analytics/impl/ki;

    invoke-direct {p3, p1}, Lio/appmetrica/analytics/impl/ki;-><init>(Ljava/util/Map;)V

    invoke-direct {p2, p3}, Lio/appmetrica/analytics/impl/Dn;-><init>(Lio/appmetrica/analytics/impl/ro;)V

    iput-object p2, p0, Lio/appmetrica/analytics/impl/ii;->h:Lio/appmetrica/analytics/impl/Dn;

    const-string p1, "\ufbee"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "\ufbef"

    invoke-static {p2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    filled-new-array {p1, p2}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, La7/r;->m([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/ii;->i:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final bridge synthetic a(Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/l0;)Lio/appmetrica/analytics/impl/Ja;
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, Lio/appmetrica/analytics/impl/ii;->d(Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/l0;)Lio/appmetrica/analytics/impl/ic;

    move-result-object p1

    return-object p1
.end method

.method public final a()Lio/appmetrica/analytics/impl/Ta;
    .locals 0

    return-object p0
.end method

.method public final declared-synchronized a(Lio/appmetrica/analytics/AppMetricaConfig;)Lio/appmetrica/analytics/impl/Va;
    .locals 4

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ii;->k:Lio/appmetrica/analytics/impl/m6;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/m6;->a(Lio/appmetrica/analytics/AppMetricaConfig;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance v0, Lio/appmetrica/analytics/impl/n6;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/ii;->b:Lio/appmetrica/analytics/impl/Af;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/ii;->f:Lio/appmetrica/analytics/impl/tc;

    iget-object v2, v2, Lio/appmetrica/analytics/impl/tc;->e:Lio/appmetrica/analytics/impl/E8;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/ii;->c:Lio/appmetrica/analytics/impl/vi;

    invoke-direct {v0, v1, v2, v3, p1}, Lio/appmetrica/analytics/impl/n6;-><init>(Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/impl/E8;Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/AppMetricaConfig;)V

    new-instance p1, Lio/appmetrica/analytics/impl/m6;

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/m6;-><init>(Lio/appmetrica/analytics/impl/n6;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/ii;->k:Lio/appmetrica/analytics/impl/m6;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v0, p1

    :goto_0
    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized a(Lio/appmetrica/analytics/ReporterConfig;)V
    .locals 4

    .prologue
    const/4 v0, 0x0

    monitor-enter p0

    :try_start_0
    iget-object v1, p0, Lio/appmetrica/analytics/impl/ii;->g:Ljava/util/LinkedHashMap;

    iget-object v2, p1, Lio/appmetrica/analytics/ReporterConfig;->apiKey:Ljava/lang/String;

    invoke-interface {v1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p1, Lio/appmetrica/analytics/ReporterConfig;->apiKey:Ljava/lang/String;

    invoke-static {v1}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getOrCreatePublicLogger(Ljava/lang/String;)Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v1

    iget-object p1, p1, Lio/appmetrica/analytics/ReporterConfig;->apiKey:Ljava/lang/String;

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/ApiKeyUtils;->createPartialApiKey(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    aput-object p1, v2, v0

    const-string p1, "\ufbf0"

    invoke-static {p1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1, v2}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->warning(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/ii;->b(Lio/appmetrica/analytics/ReporterConfig;)Lio/appmetrica/analytics/impl/Sa;

    sget-object v1, Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;->INSTANCE:Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "\ufbf1"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, Lio/appmetrica/analytics/ReporterConfig;->apiKey:Ljava/lang/String;

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/ApiKeyUtils;->createPartialApiKey(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-array v0, v0, [Ljava/lang/Object;

    const-string v2, "\ufbf2"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, p1, v0}, Lio/appmetrica/analytics/logger/common/BaseImportantLogger;->info(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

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

.method public final bridge synthetic b(Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/l0;)Lio/appmetrica/analytics/impl/Ja;
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, Lio/appmetrica/analytics/impl/ii;->c(Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/l0;)Lio/appmetrica/analytics/impl/ic;

    move-result-object p1

    return-object p1
.end method

.method public final declared-synchronized b(Lio/appmetrica/analytics/ReporterConfig;)Lio/appmetrica/analytics/impl/Sa;
    .locals 7

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ii;->g:Ljava/util/LinkedHashMap;

    iget-object v1, p1, Lio/appmetrica/analytics/ReporterConfig;->apiKey:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/Sa;

    if-nez v0, :cond_2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/ii;->i:Ljava/util/List;

    iget-object v1, p1, Lio/appmetrica/analytics/ReporterConfig;->apiKey:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/ii;->e:Lio/appmetrica/analytics/impl/Nl;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Nl;->i()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    new-instance v6, Lio/appmetrica/analytics/impl/zc;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/ii;->a:Landroid/content/Context;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/ii;->b:Lio/appmetrica/analytics/impl/Af;

    iget-object v4, p0, Lio/appmetrica/analytics/impl/ii;->c:Lio/appmetrica/analytics/impl/vi;

    new-instance v5, Lio/appmetrica/analytics/impl/N9;

    invoke-direct {v5, v1}, Lio/appmetrica/analytics/impl/N9;-><init>(Landroid/content/Context;)V

    move-object v0, v6

    move-object v3, p1

    invoke-direct/range {v0 .. v5}, Lio/appmetrica/analytics/impl/zc;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/ReporterConfig;Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/N9;)V

    new-instance v0, Lio/appmetrica/analytics/impl/pb;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/ii;->d:Landroid/os/Handler;

    invoke-direct {v0, v1, v6}, Lio/appmetrica/analytics/impl/pb;-><init>(Landroid/os/Handler;Lio/appmetrica/analytics/impl/J2;)V

    iput-object v0, v6, Lio/appmetrica/analytics/impl/J2;->i:Lio/appmetrica/analytics/impl/pb;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/ii;->e:Lio/appmetrica/analytics/impl/Nl;

    iget-object v1, v6, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    if-eqz v0, :cond_1

    iget-object v1, v1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Nl;->g()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lio/appmetrica/analytics/internal/CounterConfiguration;->setUuid(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_1
    invoke-virtual {v6}, Lio/appmetrica/analytics/impl/J2;->k()V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/ii;->g:Ljava/util/LinkedHashMap;

    iget-object p1, p1, Lio/appmetrica/analytics/ReporterConfig;->apiKey:Ljava/lang/String;

    invoke-interface {v0, p1, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v0, v6

    :cond_2
    monitor-exit p0

    return-object v0

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final b()Lio/appmetrica/analytics/impl/ii;
    .locals 0

    return-object p0
.end method

.method public final declared-synchronized c(Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/l0;)Lio/appmetrica/analytics/impl/ic;
    .locals 4

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ii;->j:Lio/appmetrica/analytics/impl/ic;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object p3, p0, Lio/appmetrica/analytics/impl/ii;->f:Lio/appmetrica/analytics/impl/tc;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "\ufbf3"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/AppMetricaConfig;->toJson()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {p2, v2, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object p2, p3, Lio/appmetrica/analytics/impl/tc;->f:Lio/appmetrica/analytics/impl/Eh;

    iget-object p2, p2, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {p2, p1}, Lio/appmetrica/analytics/internal/CounterConfiguration;->applyFromAnonymousConfig(Lio/appmetrica/analytics/AppMetricaConfig;)V

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ii;->h:Lio/appmetrica/analytics/impl/Dn;

    iget-object v2, p1, Lio/appmetrica/analytics/AppMetricaConfig;->apiKey:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lio/appmetrica/analytics/impl/Dn;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/ii;->f:Lio/appmetrica/analytics/impl/tc;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "\ufbf3"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/AppMetricaConfig;->toJson()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {p2, v2, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object p2, v0, Lio/appmetrica/analytics/impl/tc;->f:Lio/appmetrica/analytics/impl/Eh;

    iget-object p2, p2, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {p2, p1}, Lio/appmetrica/analytics/internal/CounterConfiguration;->applyFromAnonymousConfig(Lio/appmetrica/analytics/AppMetricaConfig;)V

    new-instance v0, Lio/appmetrica/analytics/impl/ic;

    iget-object p2, p0, Lio/appmetrica/analytics/impl/ii;->f:Lio/appmetrica/analytics/impl/tc;

    invoke-direct {v0, p2}, Lio/appmetrica/analytics/impl/ic;-><init>(Lio/appmetrica/analytics/impl/tc;)V

    new-instance p2, Lio/appmetrica/analytics/impl/pb;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/ii;->d:Landroid/os/Handler;

    invoke-direct {p2, v1, v0}, Lio/appmetrica/analytics/impl/pb;-><init>(Landroid/os/Handler;Lio/appmetrica/analytics/impl/J2;)V

    iput-object p2, v0, Lio/appmetrica/analytics/impl/J2;->i:Lio/appmetrica/analytics/impl/pb;

    iget-object p2, p0, Lio/appmetrica/analytics/impl/ii;->e:Lio/appmetrica/analytics/impl/Nl;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    if-eqz p2, :cond_1

    iget-object v1, v1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {p2}, Lio/appmetrica/analytics/impl/Nl;->g()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Lio/appmetrica/analytics/internal/CounterConfiguration;->setUuid(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    invoke-virtual {v0, p1, p3}, Lio/appmetrica/analytics/impl/ic;->a(Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/impl/l0;)V

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/ic;->k()V

    iget-object p2, p0, Lio/appmetrica/analytics/impl/ii;->c:Lio/appmetrica/analytics/impl/vi;

    new-instance p3, Lio/appmetrica/analytics/impl/hi;

    invoke-direct {p3, v0}, Lio/appmetrica/analytics/impl/hi;-><init>(Lio/appmetrica/analytics/impl/ic;)V

    iget-object p2, p2, Lio/appmetrica/analytics/impl/vi;->f:Lio/appmetrica/analytics/impl/Xj;

    iput-object p3, p2, Lio/appmetrica/analytics/impl/Xj;->c:Lio/appmetrica/analytics/impl/Yk;

    iget-object p2, p0, Lio/appmetrica/analytics/impl/ii;->g:Ljava/util/LinkedHashMap;

    iget-object p1, p1, Lio/appmetrica/analytics/AppMetricaConfig;->apiKey:Ljava/lang/String;

    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/ii;->j:Lio/appmetrica/analytics/impl/ic;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit p0

    return-object v0

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized d(Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/impl/l0;)Lio/appmetrica/analytics/impl/ic;
    .locals 2

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ii;->j:Lio/appmetrica/analytics/impl/ic;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lio/appmetrica/analytics/impl/ii;->f:Lio/appmetrica/analytics/impl/tc;

    invoke-virtual {v1, p1, p2}, Lio/appmetrica/analytics/impl/tc;->a(Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    invoke-virtual {v0, p1, p3}, Lio/appmetrica/analytics/impl/ic;->a(Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/impl/l0;)V

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p0, Lio/appmetrica/analytics/impl/ii;->g:Ljava/util/LinkedHashMap;

    iget-object p1, p1, Lio/appmetrica/analytics/AppMetricaConfig;->apiKey:Ljava/lang/String;

    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/ii;->h:Lio/appmetrica/analytics/impl/Dn;

    iget-object v1, p1, Lio/appmetrica/analytics/AppMetricaConfig;->apiKey:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Dn;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/ii;->f:Lio/appmetrica/analytics/impl/tc;

    invoke-virtual {v0, p1, p2}, Lio/appmetrica/analytics/impl/tc;->a(Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    new-instance v0, Lio/appmetrica/analytics/impl/ic;

    iget-object p2, p0, Lio/appmetrica/analytics/impl/ii;->f:Lio/appmetrica/analytics/impl/tc;

    invoke-direct {v0, p2}, Lio/appmetrica/analytics/impl/ic;-><init>(Lio/appmetrica/analytics/impl/tc;)V

    new-instance p2, Lio/appmetrica/analytics/impl/pb;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/ii;->d:Landroid/os/Handler;

    invoke-direct {p2, v1, v0}, Lio/appmetrica/analytics/impl/pb;-><init>(Landroid/os/Handler;Lio/appmetrica/analytics/impl/J2;)V

    iput-object p2, v0, Lio/appmetrica/analytics/impl/J2;->i:Lio/appmetrica/analytics/impl/pb;

    iget-object p2, p0, Lio/appmetrica/analytics/impl/ii;->e:Lio/appmetrica/analytics/impl/Nl;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/J2;->b:Lio/appmetrica/analytics/impl/Eh;

    if-eqz p2, :cond_1

    iget-object v1, v1, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {p2}, Lio/appmetrica/analytics/impl/Nl;->g()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Lio/appmetrica/analytics/internal/CounterConfiguration;->setUuid(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    invoke-virtual {v0, p1, p3}, Lio/appmetrica/analytics/impl/ic;->a(Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/impl/l0;)V

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/ic;->k()V

    iget-object p2, p0, Lio/appmetrica/analytics/impl/ii;->c:Lio/appmetrica/analytics/impl/vi;

    new-instance p3, Lio/appmetrica/analytics/impl/hi;

    invoke-direct {p3, v0}, Lio/appmetrica/analytics/impl/hi;-><init>(Lio/appmetrica/analytics/impl/ic;)V

    iget-object p2, p2, Lio/appmetrica/analytics/impl/vi;->f:Lio/appmetrica/analytics/impl/Xj;

    iput-object p3, p2, Lio/appmetrica/analytics/impl/Xj;->c:Lio/appmetrica/analytics/impl/Yk;

    iget-object p2, p0, Lio/appmetrica/analytics/impl/ii;->g:Ljava/util/LinkedHashMap;

    iget-object p1, p1, Lio/appmetrica/analytics/AppMetricaConfig;->apiKey:Ljava/lang/String;

    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/ii;->j:Lio/appmetrica/analytics/impl/ic;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit p0

    return-object v0

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
