.class public final Lio/appmetrica/analytics/impl/tc;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/appmetrica/analytics/impl/vi;

.field public final c:Lio/appmetrica/analytics/impl/Bd;

.field public final d:Lio/appmetrica/analytics/impl/N9;

.field public final e:Lio/appmetrica/analytics/impl/E8;

.field public final f:Lio/appmetrica/analytics/impl/Eh;

.field public final g:Lio/appmetrica/analytics/impl/f2;

.field public final h:Lio/appmetrica/analytics/impl/s6;

.field public final i:Lio/appmetrica/analytics/impl/q;

.field public final j:Lio/appmetrica/analytics/impl/Je;

.field public final k:Lio/appmetrica/analytics/impl/Qn;

.field public final l:Lio/appmetrica/analytics/impl/Dg;

.field public final m:Lio/appmetrica/analytics/impl/w6;

.field public final n:Lio/appmetrica/analytics/impl/d0;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Nl;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/tc;->a:Landroid/content/Context;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/tc;->b:Lio/appmetrica/analytics/impl/vi;

    new-instance p3, Lio/appmetrica/analytics/impl/Bd;

    invoke-direct {p3, p2}, Lio/appmetrica/analytics/impl/Bd;-><init>(Lio/appmetrica/analytics/impl/Af;)V

    iput-object p3, p0, Lio/appmetrica/analytics/impl/tc;->c:Lio/appmetrica/analytics/impl/Bd;

    new-instance p3, Lio/appmetrica/analytics/impl/N9;

    invoke-direct {p3, p1}, Lio/appmetrica/analytics/impl/N9;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, Lio/appmetrica/analytics/impl/tc;->d:Lio/appmetrica/analytics/impl/N9;

    new-instance p1, Lio/appmetrica/analytics/impl/E8;

    new-instance p4, Lio/appmetrica/analytics/impl/ql;

    invoke-static {}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getMainPublicOrAnonymousLogger()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v0

    const-string v1, "\ufd21"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p4, v0, v1}, Lio/appmetrica/analytics/impl/ql;-><init>(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Ljava/lang/String;)V

    invoke-direct {p1, p4}, Lio/appmetrica/analytics/impl/E8;-><init>(Lio/appmetrica/analytics/impl/ql;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/tc;->e:Lio/appmetrica/analytics/impl/E8;

    new-instance p4, Lio/appmetrica/analytics/impl/Eh;

    new-instance v0, Lio/appmetrica/analytics/internal/CounterConfiguration;

    sget-object v1, Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;->MAIN:Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/internal/CounterConfiguration;-><init>(Lio/appmetrica/analytics/internal/CounterConfigurationReporterType;)V

    invoke-direct {p4, p2, v0, p1}, Lio/appmetrica/analytics/impl/Eh;-><init>(Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/internal/CounterConfiguration;Lio/appmetrica/analytics/impl/E8;)V

    iput-object p4, p0, Lio/appmetrica/analytics/impl/tc;->f:Lio/appmetrica/analytics/impl/Eh;

    new-instance p1, Lio/appmetrica/analytics/impl/f2;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/f2;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/tc;->g:Lio/appmetrica/analytics/impl/f2;

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object p1

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/c4;->n()Lio/appmetrica/analytics/impl/s6;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/tc;->h:Lio/appmetrica/analytics/impl/s6;

    new-instance p1, Lio/appmetrica/analytics/impl/q;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/q;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/tc;->i:Lio/appmetrica/analytics/impl/q;

    new-instance p1, Lio/appmetrica/analytics/impl/Je;

    invoke-direct {p1, p3}, Lio/appmetrica/analytics/impl/Je;-><init>(Lio/appmetrica/analytics/impl/N9;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/tc;->j:Lio/appmetrica/analytics/impl/Je;

    new-instance p1, Lio/appmetrica/analytics/impl/Qn;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/Qn;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/tc;->k:Lio/appmetrica/analytics/impl/Qn;

    new-instance p1, Lio/appmetrica/analytics/impl/Dg;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/Dg;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/tc;->l:Lio/appmetrica/analytics/impl/Dg;

    new-instance p1, Lio/appmetrica/analytics/impl/w6;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/w6;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/tc;->m:Lio/appmetrica/analytics/impl/w6;

    new-instance p1, Lio/appmetrica/analytics/impl/d0;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/d0;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/tc;->n:Lio/appmetrica/analytics/impl/d0;

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/d0;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->n:Lio/appmetrica/analytics/impl/d0;

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V
    .locals 6

    .prologue
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\ufd22"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lio/appmetrica/analytics/AppMetricaConfig;->toJson()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    invoke-virtual {p2, v0, v2}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->f:Lio/appmetrica/analytics/impl/Eh;

    iget-object v0, v0, Lio/appmetrica/analytics/impl/I3;->b:Lio/appmetrica/analytics/internal/CounterConfiguration;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/internal/CounterConfiguration;->applyFromConfig(Lio/appmetrica/analytics/AppMetricaConfig;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->f:Lio/appmetrica/analytics/impl/Eh;

    iget-object v2, p1, Lio/appmetrica/analytics/AppMetricaConfig;->userProfileID:Ljava/lang/String;

    monitor-enter v0

    :try_start_0
    iput-object v2, v0, Lio/appmetrica/analytics/impl/Eh;->f:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->f:Lio/appmetrica/analytics/impl/Eh;

    new-instance v2, Lio/appmetrica/analytics/impl/tf;

    iget-object v3, p1, Lio/appmetrica/analytics/AppMetricaConfig;->preloadInfo:Lio/appmetrica/analytics/PreloadInfo;

    iget-object v4, p1, Lio/appmetrica/analytics/AppMetricaConfig;->additionalConfig:Ljava/util/Map;

    const-string v5, "\ufd23"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    goto :goto_0

    :cond_0
    move v4, v1

    :goto_0
    invoke-direct {v2, v3, p2, v4}, Lio/appmetrica/analytics/impl/tf;-><init>(Lio/appmetrica/analytics/PreloadInfo;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Z)V

    iput-object v2, v0, Lio/appmetrica/analytics/impl/Eh;->d:Lio/appmetrica/analytics/impl/tf;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "\ufd24"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, Lio/appmetrica/analytics/AppMetricaConfig;->sessionTimeout:Ljava/lang/Integer;

    if-nez p1, :cond_1

    const/16 p1, 0xa

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-array v0, v1, [Ljava/lang/Object;

    invoke-virtual {p2, p1, v0}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final b()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->a:Landroid/content/Context;

    return-object v0
.end method

.method public final c()Lio/appmetrica/analytics/impl/w6;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->m:Lio/appmetrica/analytics/impl/w6;

    return-object v0
.end method

.method public final d()Lio/appmetrica/analytics/impl/N9;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->d:Lio/appmetrica/analytics/impl/N9;

    return-object v0
.end method

.method public final e()Lio/appmetrica/analytics/impl/Je;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->j:Lio/appmetrica/analytics/impl/Je;

    return-object v0
.end method

.method public final f()Lio/appmetrica/analytics/impl/s6;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->h:Lio/appmetrica/analytics/impl/s6;

    return-object v0
.end method

.method public final g()Lio/appmetrica/analytics/impl/Dg;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->l:Lio/appmetrica/analytics/impl/Dg;

    return-object v0
.end method

.method public final h()Lio/appmetrica/analytics/impl/Eh;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->f:Lio/appmetrica/analytics/impl/Eh;

    return-object v0
.end method

.method public final i()Lio/appmetrica/analytics/impl/vi;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->b:Lio/appmetrica/analytics/impl/vi;

    return-object v0
.end method

.method public final j()Lio/appmetrica/analytics/impl/Qn;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/tc;->k:Lio/appmetrica/analytics/impl/Qn;

    return-object v0
.end method
