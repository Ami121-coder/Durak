.class public final Lio/appmetrica/analytics/impl/C0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/Da;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/appmetrica/analytics/impl/Ca;

.field public final c:Lio/appmetrica/analytics/impl/Ue;

.field public final d:Lio/appmetrica/analytics/impl/Nl;

.field public final e:Lio/appmetrica/analytics/impl/ig;

.field public final f:Lio/appmetrica/analytics/impl/Af;

.field public final g:Lio/appmetrica/analytics/impl/ii;

.field public final h:Lio/appmetrica/analytics/impl/vi;

.field public final i:Lio/appmetrica/analytics/impl/E7;

.field public final j:Lio/appmetrica/analytics/impl/Vk;

.field public volatile k:Lio/appmetrica/analytics/impl/kc;

.field public final l:Lio/appmetrica/analytics/impl/m0;

.field public m:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Ca;)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/C0;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/C0;->b:Lio/appmetrica/analytics/impl/Ca;

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/c4;->b(Landroid/content/Context;)Lio/appmetrica/analytics/impl/Ue;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/C0;->c:Lio/appmetrica/analytics/impl/Ue;

    invoke-static {}, Lio/appmetrica/analytics/impl/sd;->a()Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v2

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/c4;->m()Lio/appmetrica/analytics/impl/Z3;

    move-result-object v3

    new-instance v4, Lio/appmetrica/analytics/impl/L3;

    invoke-direct {v4, p1}, Lio/appmetrica/analytics/impl/L3;-><init>(Landroid/content/Context;)V

    invoke-virtual {v3, v4}, Lio/appmetrica/analytics/impl/Z3;->a(Lio/appmetrica/analytics/impl/I5;)V

    invoke-static {p1}, Lio/appmetrica/analytics/impl/D0;->a(Landroid/content/Context;)Lio/appmetrica/analytics/impl/cd;

    move-result-object v3

    invoke-virtual {v3, v1}, Lio/appmetrica/analytics/impl/cd;->a(Ljava/util/ArrayList;)V

    invoke-interface {p2}, Lio/appmetrica/analytics/impl/Ca;->b()Landroid/os/Handler;

    move-result-object v1

    invoke-static {v1, p0}, Lio/appmetrica/analytics/impl/D0;->a(Landroid/os/Handler;Lio/appmetrica/analytics/impl/C0;)Lio/appmetrica/analytics/impl/C6;

    move-result-object v1

    invoke-static {p1, v1}, Lio/appmetrica/analytics/impl/D0;->a(Landroid/content/Context;Lio/appmetrica/analytics/impl/C6;)Lio/appmetrica/analytics/impl/Af;

    move-result-object v1

    iput-object v1, p0, Lio/appmetrica/analytics/impl/C0;->f:Lio/appmetrica/analytics/impl/Af;

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/c4;->j()Lio/appmetrica/analytics/impl/E7;

    move-result-object v3

    iput-object v3, p0, Lio/appmetrica/analytics/impl/C0;->i:Lio/appmetrica/analytics/impl/E7;

    invoke-interface {p2}, Lio/appmetrica/analytics/impl/Ca;->getDefaultExecutor()Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;

    move-result-object v4

    invoke-static {v1, p1, v4}, Lio/appmetrica/analytics/impl/D0;->a(Lio/appmetrica/analytics/impl/Af;Landroid/content/Context;Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;)Lio/appmetrica/analytics/impl/vi;

    move-result-object v4

    iput-object v4, p0, Lio/appmetrica/analytics/impl/C0;->h:Lio/appmetrica/analytics/impl/vi;

    invoke-virtual {v3, v4}, Lio/appmetrica/analytics/impl/E7;->a(Lio/appmetrica/analytics/impl/vi;)V

    invoke-interface {p2}, Lio/appmetrica/analytics/impl/Ca;->b()Landroid/os/Handler;

    move-result-object v3

    invoke-static {p1, v4, v0, v3}, Lio/appmetrica/analytics/impl/D0;->a(Landroid/content/Context;Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Ue;Landroid/os/Handler;)Lio/appmetrica/analytics/impl/Nl;

    move-result-object v3

    iput-object v3, p0, Lio/appmetrica/analytics/impl/C0;->d:Lio/appmetrica/analytics/impl/Nl;

    invoke-virtual {v4, v3}, Lio/appmetrica/analytics/impl/vi;->a(Lio/appmetrica/analytics/impl/Nl;)V

    invoke-interface {p2}, Lio/appmetrica/analytics/impl/Ca;->b()Landroid/os/Handler;

    move-result-object v5

    invoke-static {v4, v0, v5}, Lio/appmetrica/analytics/impl/D0;->a(Lio/appmetrica/analytics/impl/vi;Lio/appmetrica/analytics/impl/Ue;Landroid/os/Handler;)Lio/appmetrica/analytics/impl/ig;

    move-result-object v5

    iput-object v5, p0, Lio/appmetrica/analytics/impl/C0;->e:Lio/appmetrica/analytics/impl/ig;

    invoke-interface {p2}, Lio/appmetrica/analytics/impl/Ca;->b()Landroid/os/Handler;

    move-result-object p2

    invoke-static {p1, v1, v4, p2, v3}, Lio/appmetrica/analytics/impl/D0;->a(Landroid/content/Context;Lio/appmetrica/analytics/impl/Af;Lio/appmetrica/analytics/impl/vi;Landroid/os/Handler;Lio/appmetrica/analytics/impl/Nl;)Lio/appmetrica/analytics/impl/ii;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/C0;->g:Lio/appmetrica/analytics/impl/ii;

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/c4;->o()Lio/appmetrica/analytics/impl/Vk;

    move-result-object p1

    iput-object p1, p0, Lio/appmetrica/analytics/impl/C0;->j:Lio/appmetrica/analytics/impl/Vk;

    new-instance p1, Lio/appmetrica/analytics/impl/m0;

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/m0;-><init>(Lio/appmetrica/analytics/impl/Ue;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/C0;->l:Lio/appmetrica/analytics/impl/m0;

    return-void
.end method

.method public static final synthetic a(Lio/appmetrica/analytics/impl/C0;)Lio/appmetrica/analytics/impl/E7;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/C0;->i:Lio/appmetrica/analytics/impl/E7;

    return-object p0
.end method

.method public static final synthetic b(Lio/appmetrica/analytics/impl/C0;)Lio/appmetrica/analytics/impl/ii;
    .locals 0

    iget-object p0, p0, Lio/appmetrica/analytics/impl/C0;->g:Lio/appmetrica/analytics/impl/ii;

    return-object p0
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/Ta;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->g:Lio/appmetrica/analytics/impl/ii;

    return-object v0
.end method

.method public final a(ILandroid/os/Bundle;)V
    .locals 1

    iget-object p1, p0, Lio/appmetrica/analytics/impl/C0;->d:Lio/appmetrica/analytics/impl/Nl;

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, Lio/appmetrica/analytics/impl/Nl;->b(Landroid/os/Bundle;Lio/appmetrica/analytics/StartupParamsCallback;)V

    return-void
.end method

.method public final a(Landroid/location/Location;)V
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/C0;->j()Lio/appmetrica/analytics/impl/Ja;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/appmetrica/analytics/impl/Ja;->a(Landroid/location/Location;)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/AppMetricaLibraryAdapterConfig;)V
    .locals 4

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->l:Lio/appmetrica/analytics/impl/m0;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/m0;->b:Lio/appmetrica/analytics/impl/w0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "\uf6f7"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lio/appmetrica/analytics/AppMetricaConfig;->newConfigBuilder(Ljava/lang/String;)Lio/appmetrica/analytics/AppMetricaConfig$Builder;

    move-result-object v2

    iget-object v3, v1, Lio/appmetrica/analytics/impl/w0;->a:Lio/appmetrica/analytics/impl/s6;

    invoke-virtual {v3}, Lio/appmetrica/analytics/impl/s6;->b()Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v1, v1, Lio/appmetrica/analytics/impl/w0;->b:Lio/appmetrica/analytics/impl/da;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/da;->a:Ljava/lang/Boolean;

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/AppMetricaConfig$Builder;->handleFirstActivationAsUpdate(Z)Lio/appmetrica/analytics/AppMetricaConfig$Builder;

    :cond_0
    iget-object p1, p1, Lio/appmetrica/analytics/AppMetricaLibraryAdapterConfig;->advIdentifiersTracking:Ljava/lang/Boolean;

    if-nez p1, :cond_1

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :cond_1
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v2, p1}, Lio/appmetrica/analytics/AppMetricaConfig$Builder;->withAdvIdentifiersTracking(Z)Lio/appmetrica/analytics/AppMetricaConfig$Builder;

    invoke-virtual {v2}, Lio/appmetrica/analytics/AppMetricaConfig$Builder;->build()Lio/appmetrica/analytics/AppMetricaConfig;

    move-result-object p1

    iget-object v0, v0, Lio/appmetrica/analytics/impl/m0;->a:Lio/appmetrica/analytics/impl/Ue;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Ue;->f()Lio/appmetrica/analytics/AppMetricaConfig$Builder;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Lio/appmetrica/analytics/AppMetricaConfig$Builder;->build()Lio/appmetrica/analytics/AppMetricaConfig;

    move-result-object v1

    iget-object v1, v1, Lio/appmetrica/analytics/AppMetricaConfig;->advIdentifiersTracking:Ljava/lang/Boolean;

    if-nez v1, :cond_3

    iget-object p1, p1, Lio/appmetrica/analytics/AppMetricaConfig;->advIdentifiersTracking:Ljava/lang/Boolean;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/AppMetricaConfig$Builder;->withAdvIdentifiersTracking(Z)Lio/appmetrica/analytics/AppMetricaConfig$Builder;

    :cond_3
    invoke-virtual {v0}, Lio/appmetrica/analytics/AppMetricaConfig$Builder;->build()Lio/appmetrica/analytics/AppMetricaConfig;

    move-result-object p1

    :goto_0
    invoke-static {}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getMainPublicOrAnonymousLogger()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v0

    new-instance v1, Lio/appmetrica/analytics/impl/B0;

    invoke-direct {v1, p0, p1, v0}, Lio/appmetrica/analytics/impl/B0;-><init>(Lio/appmetrica/analytics/impl/C0;Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    const/4 v2, 0x0

    invoke-virtual {p0, v0, p1, v1, v2}, Lio/appmetrica/analytics/impl/C0;->a(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/impl/xc;Z)Z

    move-result p1

    if-eqz p1, :cond_4

    sget-object p1, Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;->INSTANCE:Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;

    new-array v0, v2, [Ljava/lang/Object;

    const-string v1, "\uf6f8"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\uf6f9"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v1, v2, v0}, Lio/appmetrica/analytics/logger/common/BaseImportantLogger;->info(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_4
    return-void
.end method

.method public final a(Lio/appmetrica/analytics/DeferredDeeplinkListener;)V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->e:Lio/appmetrica/analytics/impl/ig;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/ig;->a(Lio/appmetrica/analytics/DeferredDeeplinkListener;)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/DeferredDeeplinkParametersListener;)V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->e:Lio/appmetrica/analytics/impl/ig;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/ig;->a(Lio/appmetrica/analytics/DeferredDeeplinkParametersListener;)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/ReporterConfig;)V
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->g:Lio/appmetrica/analytics/impl/ii;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/ii;->a(Lio/appmetrica/analytics/ReporterConfig;)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/StartupParamsCallback;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/StartupParamsCallback;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->d:Lio/appmetrica/analytics/impl/Nl;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/C0;->f:Lio/appmetrica/analytics/impl/Af;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Af;->a:Landroid/content/ContentValues;

    const-string v2, "\uf6fa"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/ContentValues;->getAsString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lio/appmetrica/analytics/impl/hb;->c(Ljava/lang/String;)Ljava/util/HashMap;

    move-result-object v1

    invoke-virtual {v0, p1, p2, v1}, Lio/appmetrica/analytics/impl/Nl;->a(Lio/appmetrica/analytics/StartupParamsCallback;Ljava/util/List;Ljava/util/Map;)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/AppMetricaConfig;Z)V
    .locals 7

    .prologue
    const/4 v0, 0x1

    iget-object v1, p2, Lio/appmetrica/analytics/AppMetricaConfig;->logs:Ljava/lang/Boolean;

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v2, v1}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {p1, v0}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->setEnabled(Z)V

    sget-object v1, Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;->Companion:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger$Companion;

    invoke-virtual {v1}, Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger$Companion;->getAnonymousInstance()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v1

    invoke-virtual {v1, v0}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->setEnabled(Z)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1, v3}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->setEnabled(Z)V

    sget-object v1, Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;->Companion:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger$Companion;

    invoke-virtual {v1}, Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger$Companion;->getAnonymousInstance()Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v1

    invoke-virtual {v1, v3}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->setEnabled(Z)V

    :goto_0
    iget-object v1, p2, Lio/appmetrica/analytics/AppMetricaConfig;->crashReporting:Ljava/lang/Boolean;

    invoke-static {v1, v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lio/appmetrica/analytics/impl/C0;->b:Lio/appmetrica/analytics/impl/Ca;

    invoke-interface {v1}, Lio/appmetrica/analytics/impl/Ca;->d()Lio/appmetrica/analytics/impl/lb;

    move-result-object v1

    iget-object v4, p0, Lio/appmetrica/analytics/impl/C0;->a:Landroid/content/Context;

    invoke-virtual {v1, v4, p2, p0}, Lio/appmetrica/analytics/impl/lb;->a(Landroid/content/Context;Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/impl/Ua;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/C0;->b:Lio/appmetrica/analytics/impl/Ca;

    invoke-interface {v1}, Lio/appmetrica/analytics/impl/Ca;->d()Lio/appmetrica/analytics/impl/lb;

    move-result-object v1

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/lb;->b()V

    new-array v1, v3, [Ljava/lang/Object;

    const-string v4, "\uf6fb"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    iget-object v1, p0, Lio/appmetrica/analytics/impl/C0;->b:Lio/appmetrica/analytics/impl/Ca;

    invoke-interface {v1}, Lio/appmetrica/analytics/impl/Ca;->d()Lio/appmetrica/analytics/impl/lb;

    move-result-object v1

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/lb;->a()V

    new-array v1, v3, [Ljava/lang/Object;

    const-string v4, "\uf6fc"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1, v4, v1}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->info(Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_1
    iget-object v1, p2, Lio/appmetrica/analytics/AppMetricaConfig;->sessionsAutoTrackingEnabled:Ljava/lang/Boolean;

    invoke-static {v1, v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->j:Lio/appmetrica/analytics/impl/Vk;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Vk;->a()Lio/appmetrica/analytics/impl/n;

    goto :goto_3

    :cond_2
    iget-object v1, p0, Lio/appmetrica/analytics/impl/C0;->j:Lio/appmetrica/analytics/impl/Vk;

    monitor-enter v1

    :try_start_0
    iget-boolean v2, v1, Lio/appmetrica/analytics/impl/Vk;->g:Z

    if-eqz v2, :cond_3

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Vk;->a:Lio/appmetrica/analytics/impl/o;

    iget-object v4, v1, Lio/appmetrica/analytics/impl/Vk;->c:Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityLifecycleListener;

    new-array v5, v0, [Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityEvent;

    sget-object v6, Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityEvent;->RESUMED:Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityEvent;

    aput-object v6, v5, v3

    invoke-virtual {v2, v4, v5}, Lio/appmetrica/analytics/impl/o;->unregisterListener(Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityLifecycleListener;[Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityEvent;)V

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Vk;->a:Lio/appmetrica/analytics/impl/o;

    iget-object v4, v1, Lio/appmetrica/analytics/impl/Vk;->d:Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityLifecycleListener;

    new-array v0, v0, [Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityEvent;

    sget-object v5, Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityEvent;->PAUSED:Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityEvent;

    aput-object v5, v0, v3

    invoke-virtual {v2, v4, v0}, Lio/appmetrica/analytics/impl/o;->unregisterListener(Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityLifecycleListener;[Lio/appmetrica/analytics/coreapi/internal/lifecycle/ActivityEvent;)V

    iput-boolean v3, v1, Lio/appmetrica/analytics/impl/Vk;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_5

    :cond_3
    :goto_2
    monitor-exit v1

    :goto_3
    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->f:Lio/appmetrica/analytics/impl/Af;

    invoke-virtual {v0, p2}, Lio/appmetrica/analytics/impl/Af;->d(Lio/appmetrica/analytics/AppMetricaConfig;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->d:Lio/appmetrica/analytics/impl/Nl;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/Nl;->e:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    iget-object p1, p2, Lio/appmetrica/analytics/AppMetricaConfig;->customHosts:Ljava/util/List;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Nl;->b(Ljava/util/List;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/C0;->d:Lio/appmetrica/analytics/impl/Nl;

    iget-object v0, p2, Lio/appmetrica/analytics/AppMetricaConfig;->additionalConfig:Ljava/util/Map;

    const-string v1, "\uf6fd"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Ljava/util/Map;

    if-eqz v1, :cond_4

    check-cast v0, Ljava/util/Map;

    goto :goto_4

    :cond_4
    const/4 v0, 0x0

    :goto_4
    invoke-virtual {p1, v0}, Lio/appmetrica/analytics/impl/Nl;->a(Ljava/util/Map;)V

    iget-object p1, p2, Lio/appmetrica/analytics/AppMetricaConfig;->additionalConfig:Ljava/util/Map;

    const-string v0, "\uf6fe"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->d:Lio/appmetrica/analytics/impl/Nl;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Nl;->a(Ljava/lang/String;)V

    if-eqz p1, :cond_5

    iget-object p1, p0, Lio/appmetrica/analytics/impl/C0;->d:Lio/appmetrica/analytics/impl/Nl;

    const-string v0, "\uf6ff"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lio/appmetrica/analytics/impl/Nl;->b(Ljava/lang/String;)V

    :cond_5
    iget-object p1, p0, Lio/appmetrica/analytics/impl/C0;->h:Lio/appmetrica/analytics/impl/vi;

    iget-object v0, p2, Lio/appmetrica/analytics/AppMetricaConfig;->locationTracking:Ljava/lang/Boolean;

    iget-object v1, p2, Lio/appmetrica/analytics/AppMetricaConfig;->dataSendingEnabled:Ljava/lang/Boolean;

    iget-object p2, p2, Lio/appmetrica/analytics/AppMetricaConfig;->advIdentifiersTracking:Ljava/lang/Boolean;

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p3

    invoke-virtual {p1, v0, v1, p2, p3}, Lio/appmetrica/analytics/impl/vi;->a(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/C0;->d:Lio/appmetrica/analytics/impl/Nl;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Nl;->i()V

    return-void

    :goto_5
    monitor-exit v1

    throw p1
.end method

.method public final a(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/C0;->j()Lio/appmetrica/analytics/impl/Ja;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/appmetrica/analytics/impl/Ja;->a(Ljava/lang/String;)V

    return-void
.end method

.method public final a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/C0;->j()Lio/appmetrica/analytics/impl/Ja;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/appmetrica/analytics/impl/Ja;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final a(Z)V
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/C0;->j()Lio/appmetrica/analytics/impl/Ja;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/appmetrica/analytics/impl/Ja;->a(Z)V

    return-void
.end method

.method public final a(ZZ)V
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/C0;->j()Lio/appmetrica/analytics/impl/Ja;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/appmetrica/analytics/impl/Ja;->a(ZZ)V

    return-void
.end method

.method public final a(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/impl/xc;Z)Z
    .locals 1

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->k:Lio/appmetrica/analytics/impl/kc;

    if-nez v0, :cond_1

    invoke-virtual {p0, p1, p2, p4}, Lio/appmetrica/analytics/impl/C0;->a(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/AppMetricaConfig;Z)V

    iget-object p1, p0, Lio/appmetrica/analytics/impl/C0;->e:Lio/appmetrica/analytics/impl/ig;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/ig;->a()V

    invoke-interface {p3}, Lio/appmetrica/analytics/impl/xc;->a()Lio/appmetrica/analytics/impl/ic;

    move-result-object p1

    new-instance p2, Lio/appmetrica/analytics/impl/kc;

    new-instance p3, Lio/appmetrica/analytics/impl/z7;

    invoke-direct {p3, p1}, Lio/appmetrica/analytics/impl/z7;-><init>(Lio/appmetrica/analytics/impl/Ja;)V

    invoke-direct {p2, p1, p3}, Lio/appmetrica/analytics/impl/kc;-><init>(Lio/appmetrica/analytics/impl/Ja;Lio/appmetrica/analytics/impl/z7;)V

    iget-object p4, p0, Lio/appmetrica/analytics/impl/C0;->b:Lio/appmetrica/analytics/impl/Ca;

    invoke-interface {p4}, Lio/appmetrica/analytics/impl/Ca;->c()Lio/appmetrica/analytics/impl/T1;

    move-result-object p4

    invoke-virtual {p4, p3}, Lio/appmetrica/analytics/impl/T1;->a(Lio/appmetrica/analytics/impl/z7;)V

    iput-object p2, p0, Lio/appmetrica/analytics/impl/C0;->k:Lio/appmetrica/analytics/impl/kc;

    iget-object p2, p0, Lio/appmetrica/analytics/impl/C0;->j:Lio/appmetrica/analytics/impl/Vk;

    iget-object p2, p2, Lio/appmetrica/analytics/impl/Vk;->b:Lio/appmetrica/analytics/impl/n5;

    monitor-enter p2

    :try_start_0
    iput-object p1, p2, Lio/appmetrica/analytics/impl/n5;->a:Ljava/lang/Object;

    iget-object p3, p2, Lio/appmetrica/analytics/impl/n5;->b:Ljava/util/ArrayList;

    invoke-virtual {p3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_0

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Lio/appmetrica/analytics/impl/ae;

    invoke-interface {p4, p1}, Lio/appmetrica/analytics/impl/ae;->consume(Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    iget-object p1, p2, Lio/appmetrica/analytics/impl/n5;->b:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p2

    const/4 p1, 0x1

    goto :goto_2

    :goto_1
    monitor-exit p2

    throw p1

    :cond_1
    invoke-interface {p3}, Lio/appmetrica/analytics/impl/xc;->a()Lio/appmetrica/analytics/impl/ic;

    const/4 p1, 0x0

    :goto_2
    return p1
.end method

.method public final b(Lio/appmetrica/analytics/AppMetricaConfig;)V
    .locals 7

    .prologue
    iget-object v0, p1, Lio/appmetrica/analytics/AppMetricaConfig;->apiKey:Ljava/lang/String;

    invoke-static {v0}, Lio/appmetrica/analytics/coreutils/internal/logger/LoggerStorage;->getOrCreateMainPublicLogger(Ljava/lang/String;)Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    move-result-object v0

    new-instance v1, Lio/appmetrica/analytics/impl/A0;

    invoke-direct {v1, p0, p1, v0}, Lio/appmetrica/analytics/impl/A0;-><init>(Lio/appmetrica/analytics/impl/C0;Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    const/4 v2, 0x1

    invoke-virtual {p0, v0, p1, v1, v2}, Lio/appmetrica/analytics/impl/C0;->a(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/AppMetricaConfig;Lio/appmetrica/analytics/impl/xc;Z)Z

    move-result v1

    const/4 v3, 0x0

    if-nez v1, :cond_0

    iget-boolean v4, p0, Lio/appmetrica/analytics/impl/C0;->m:Z

    if-nez v4, :cond_0

    invoke-virtual {p0, v0, p1, v2}, Lio/appmetrica/analytics/impl/C0;->a(Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;Lio/appmetrica/analytics/AppMetricaConfig;Z)V

    move v4, v2

    goto :goto_0

    :cond_0
    move v4, v3

    :goto_0
    if-nez v1, :cond_2

    if-eqz v4, :cond_1

    goto :goto_1

    :cond_1
    new-array v5, v3, [Ljava/lang/Object;

    const-string v6, "\uf700"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6, v5}, Lio/appmetrica/analytics/logger/common/BaseReleaseLogger;->warning(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    :goto_1
    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->c:Lio/appmetrica/analytics/impl/Ue;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Ue;->a(Lio/appmetrica/analytics/AppMetricaConfig;)V

    :goto_2
    const-string v0, "\uf6f8"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v1, :cond_3

    sget-object v1, Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;->INSTANCE:Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "\uf701"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v6, p1, Lio/appmetrica/analytics/AppMetricaConfig;->apiKey:Ljava/lang/String;

    invoke-static {v6}, Lio/appmetrica/analytics/coreutils/internal/ApiKeyUtils;->createPartialApiKey(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    new-array v6, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v0, v5, v6}, Lio/appmetrica/analytics/logger/common/BaseImportantLogger;->info(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_3
    if-eqz v4, :cond_4

    sget-object v1, Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;->INSTANCE:Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "\uf702"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, Lio/appmetrica/analytics/AppMetricaConfig;->apiKey:Ljava/lang/String;

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/ApiKeyUtils;->createPartialApiKey(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-array v3, v3, [Ljava/lang/Object;

    invoke-virtual {v1, v0, p1, v3}, Lio/appmetrica/analytics/logger/common/BaseImportantLogger;->info(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_4
    iput-boolean v2, p0, Lio/appmetrica/analytics/impl/C0;->m:Z

    return-void
.end method

.method public final c(Lio/appmetrica/analytics/ReporterConfig;)Lio/appmetrica/analytics/impl/Sa;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->g:Lio/appmetrica/analytics/impl/ii;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/ii;->b(Lio/appmetrica/analytics/ReporterConfig;)Lio/appmetrica/analytics/impl/Sa;

    move-result-object p1

    return-object p1
.end method

.method public final clearAppEnvironment()V
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/C0;->j()Lio/appmetrica/analytics/impl/Ja;

    move-result-object v0

    invoke-interface {v0}, Lio/appmetrica/analytics/IReporter;->clearAppEnvironment()V

    return-void
.end method

.method public final d()Lio/appmetrica/analytics/impl/Y9;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->d:Lio/appmetrica/analytics/impl/Nl;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Nl;->e()Lio/appmetrica/analytics/impl/Y9;

    move-result-object v0

    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->d:Lio/appmetrica/analytics/impl/Nl;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Nl;->d()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final g()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->d:Lio/appmetrica/analytics/impl/Nl;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Nl;->b()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final h()Lio/appmetrica/analytics/AdvIdentifiersResult;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->d:Lio/appmetrica/analytics/impl/Nl;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/Nl;->a()Lio/appmetrica/analytics/AdvIdentifiersResult;

    move-result-object v0

    return-object v0
.end method

.method public final i()Lio/appmetrica/analytics/impl/kc;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->k:Lio/appmetrica/analytics/impl/kc;

    return-object v0
.end method

.method public final j()Lio/appmetrica/analytics/impl/Ja;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->k:Lio/appmetrica/analytics/impl/kc;

    invoke-static {v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;)V

    iget-object v0, v0, Lio/appmetrica/analytics/impl/kc;->a:Lio/appmetrica/analytics/impl/Ja;

    return-object v0
.end method

.method public final k()Lio/appmetrica/analytics/impl/ii;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/C0;->g:Lio/appmetrica/analytics/impl/ii;

    return-object v0
.end method

.method public final putAppEnvironmentValue(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/C0;->j()Lio/appmetrica/analytics/impl/Ja;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lio/appmetrica/analytics/IReporter;->putAppEnvironmentValue(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final setDataSendingEnabled(Z)V
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/C0;->j()Lio/appmetrica/analytics/impl/Ja;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/appmetrica/analytics/IReporter;->setDataSendingEnabled(Z)V

    return-void
.end method

.method public final setUserProfileID(Ljava/lang/String;)V
    .locals 1

    invoke-virtual {p0}, Lio/appmetrica/analytics/impl/C0;->j()Lio/appmetrica/analytics/impl/Ja;

    move-result-object v0

    invoke-interface {v0, p1}, Lio/appmetrica/analytics/IReporter;->setUserProfileID(Ljava/lang/String;)V

    return-void
.end method
