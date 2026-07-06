.class public Lio/appmetrica/analytics/AppMetricaLibraryAdapter;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static a:Lio/appmetrica/analytics/impl/F0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/F0;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/F0;-><init>()V

    sput-object v0, Lio/appmetrica/analytics/AppMetricaLibraryAdapter;->a:Lio/appmetrica/analytics/impl/F0;

    return-void
.end method

.method public static activate(Landroid/content/Context;)V
    .locals 3

    .prologue
    sget-object v0, Lio/appmetrica/analytics/AppMetricaLibraryAdapter;->a:Lio/appmetrica/analytics/impl/F0;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/F0;->a:Lio/appmetrica/analytics/impl/Cb;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Cb;->a:Lio/appmetrica/analytics/impl/be;

    invoke-virtual {v1, p0}, Lio/appmetrica/analytics/impl/be;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    move-result-object v1

    iget-boolean v1, v1, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v1, :cond_0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/F0;->b:Lio/appmetrica/analytics/impl/Db;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/c4;->g:Lio/appmetrica/analytics/impl/F5;

    invoke-virtual {v0, p0}, Lio/appmetrica/analytics/impl/F5;->a(Landroid/content/Context;)V

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/c4;->b()Lio/appmetrica/analytics/impl/b0;

    move-result-object v0

    invoke-static {}, Lio/appmetrica/analytics/AppMetricaLibraryAdapterConfig;->newConfigBuilder()Lio/appmetrica/analytics/AppMetricaLibraryAdapterConfig$Builder;

    move-result-object v1

    invoke-virtual {v1}, Lio/appmetrica/analytics/AppMetricaLibraryAdapterConfig$Builder;->build()Lio/appmetrica/analytics/AppMetricaLibraryAdapterConfig;

    move-result-object v1

    invoke-virtual {v0, p0, v1}, Lio/appmetrica/analytics/impl/b0;->a(Landroid/content/Context;Lio/appmetrica/analytics/AppMetricaLibraryAdapterConfig;)V

    goto :goto_0

    :cond_0
    sget-object p0, Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;->INSTANCE:Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    const-string v1, "\uf469"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "\uf46a"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v1, v2, v0}, Lio/appmetrica/analytics/logger/common/BaseImportantLogger;->info(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public static activate(Landroid/content/Context;Lio/appmetrica/analytics/AppMetricaLibraryAdapterConfig;)V
    .locals 3

    .prologue
    sget-object v0, Lio/appmetrica/analytics/AppMetricaLibraryAdapter;->a:Lio/appmetrica/analytics/impl/F0;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/F0;->a:Lio/appmetrica/analytics/impl/Cb;

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Cb;->a:Lio/appmetrica/analytics/impl/be;

    invoke-virtual {v2, p0}, Lio/appmetrica/analytics/impl/be;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    move-result-object v2

    iget-boolean v2, v2, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v2, :cond_0

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Cb;->b:Lio/appmetrica/analytics/impl/be;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/be;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    move-result-object v1

    iget-boolean v1, v1, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v1, :cond_0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/F0;->b:Lio/appmetrica/analytics/impl/Db;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/c4;->g:Lio/appmetrica/analytics/impl/F5;

    invoke-virtual {v0, p0}, Lio/appmetrica/analytics/impl/F5;->a(Landroid/content/Context;)V

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/c4;->b()Lio/appmetrica/analytics/impl/b0;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lio/appmetrica/analytics/impl/b0;->a(Landroid/content/Context;Lio/appmetrica/analytics/AppMetricaLibraryAdapterConfig;)V

    goto :goto_0

    :cond_0
    sget-object p0, Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;->INSTANCE:Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;

    const/4 p1, 0x0

    new-array p1, p1, [Ljava/lang/Object;

    const-string v0, "\uf469"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "\uf46b"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1, p1}, Lio/appmetrica/analytics/logger/common/BaseImportantLogger;->info(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    return-void
.end method

.method public static reportEvent(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/AppMetricaLibraryAdapter;->a:Lio/appmetrica/analytics/impl/F0;

    invoke-virtual {v0, p0, p1, p2}, Lio/appmetrica/analytics/impl/F0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static setAdvIdentifiersTracking(Z)V
    .locals 3

    .prologue
    sget-object v0, Lio/appmetrica/analytics/AppMetricaLibraryAdapter;->a:Lio/appmetrica/analytics/impl/F0;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/F0;->a:Lio/appmetrica/analytics/impl/Cb;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Cb;->c:Lio/appmetrica/analytics/impl/gl;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/gl;->a(Ljava/lang/Void;)Lio/appmetrica/analytics/impl/po;

    move-result-object v1

    iget-boolean v1, v1, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v1, :cond_0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/F0;->b:Lio/appmetrica/analytics/impl/Db;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lio/appmetrica/analytics/ModulesFacade;->setAdvIdentifiersTracking(Z)V

    :cond_0
    return-void
.end method

.method public static setProxy(Lio/appmetrica/analytics/impl/F0;)V
    .locals 0

    sput-object p0, Lio/appmetrica/analytics/AppMetricaLibraryAdapter;->a:Lio/appmetrica/analytics/impl/F0;

    return-void
.end method

.method public static subscribeForAutoCollectedData(Landroid/content/Context;Ljava/lang/String;)V
    .locals 5

    .prologue
    sget-object v0, Lio/appmetrica/analytics/AppMetricaLibraryAdapter;->a:Lio/appmetrica/analytics/impl/F0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;->INSTANCE:Lio/appmetrica/analytics/logger/appmetrica/internal/ImportantLogger;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "\uf46c"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Lio/appmetrica/analytics/coreutils/internal/ApiKeyUtils;->createPartialApiKey(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    new-array v3, v3, [Ljava/lang/Object;

    const-string v4, "\uf469"

    invoke-static {v4}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4, v2, v3}, Lio/appmetrica/analytics/logger/common/BaseImportantLogger;->info(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v1, v0, Lio/appmetrica/analytics/impl/F0;->a:Lio/appmetrica/analytics/impl/Cb;

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Cb;->g:Lio/appmetrica/analytics/impl/h0;

    invoke-virtual {v2, p1}, Lio/appmetrica/analytics/impl/h0;->a(Ljava/lang/String;)Lio/appmetrica/analytics/impl/po;

    move-result-object v2

    iget-boolean v2, v2, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v2, :cond_0

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Cb;->a:Lio/appmetrica/analytics/impl/be;

    invoke-virtual {v1, p0}, Lio/appmetrica/analytics/impl/be;->a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;

    move-result-object v1

    iget-boolean v1, v1, Lio/appmetrica/analytics/impl/po;->a:Z

    if-eqz v1, :cond_0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/F0;->b:Lio/appmetrica/analytics/impl/Db;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/c4;->g:Lio/appmetrica/analytics/impl/F5;

    invoke-virtual {v0, p0}, Lio/appmetrica/analytics/impl/F5;->a(Landroid/content/Context;)V

    invoke-static {}, Lio/appmetrica/analytics/impl/c4;->l()Lio/appmetrica/analytics/impl/c4;

    move-result-object v0

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/c4;->b()Lio/appmetrica/analytics/impl/b0;

    move-result-object v0

    iget-object v1, v0, Lio/appmetrica/analytics/impl/b0;->c:Lio/appmetrica/analytics/impl/S3;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/S3;->a()Lio/appmetrica/analytics/coreapi/internal/executors/IHandlerExecutor;

    move-result-object v1

    new-instance v2, Lio/appmetrica/analytics/impl/a0;

    invoke-direct {v2, v0, p0}, Lio/appmetrica/analytics/impl/a0;-><init>(Lio/appmetrica/analytics/impl/b0;Landroid/content/Context;)V

    iget-wide v3, v0, Lio/appmetrica/analytics/impl/b0;->d:J

    invoke-interface {v1, v2, v3, v4}, Lio/appmetrica/analytics/coreapi/internal/executors/ICommonExecutor;->executeDelayed(Ljava/lang/Runnable;J)V

    invoke-static {p0, p1}, Lio/appmetrica/analytics/ModulesFacade;->subscribeForAutoCollectedData(Landroid/content/Context;Ljava/lang/String;)V

    :cond_0
    return-void
.end method
