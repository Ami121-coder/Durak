.class public final Lio/appmetrica/analytics/impl/xm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/networktasks/internal/UnderlyingNetworkTask;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/zm;

.field public b:Lio/appmetrica/analytics/impl/cm;

.field public c:Lio/appmetrica/analytics/impl/Il;

.field public final d:Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;

.field public final e:Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;

.field public final f:Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;

.field public final g:Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;

.field public final h:Lio/appmetrica/analytics/impl/Ql;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/zm;Lio/appmetrica/analytics/impl/Ql;Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/xm;->a:Lio/appmetrica/analytics/impl/zm;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/xm;->h:Lio/appmetrica/analytics/impl/Ql;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/xm;->d:Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/xm;->f:Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;

    iput-object p6, p0, Lio/appmetrica/analytics/impl/xm;->e:Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/xm;->g:Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;

    invoke-interface {p6}, Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;->getConfig()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/appmetrica/analytics/impl/am;

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/am;->k()Ljava/util/List;

    move-result-object p1

    invoke-virtual {p3, p1}, Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;->setHosts(Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/zm;Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/zm;",
            "Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer<",
            "Lio/appmetrica/analytics/impl/am;",
            ">;",
            "Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;",
            "Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;",
            "Lio/appmetrica/analytics/networktasks/internal/ConfigProvider<",
            "Lio/appmetrica/analytics/impl/am;",
            ">;)V"
        }
    .end annotation

    new-instance v2, Lio/appmetrica/analytics/impl/Ql;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/Ql;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    invoke-direct/range {v0 .. v6}, Lio/appmetrica/analytics/impl/xm;-><init>(Lio/appmetrica/analytics/impl/zm;Lio/appmetrica/analytics/impl/Ql;Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;)V

    return-void
.end method


# virtual methods
.method public final description()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\ufdd8"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/xm;->a:Lio/appmetrica/analytics/impl/zm;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/zm;->a:Lio/appmetrica/analytics/impl/Am;

    iget-object v1, v1, Lio/appmetrica/analytics/impl/Am;->f:Lio/appmetrica/analytics/impl/w4;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/R4;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final getFullUrlFormer()Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer<",
            "*>;"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/xm;->g:Lio/appmetrica/analytics/networktasks/internal/FullUrlFormer;

    return-object v0
.end method

.method public final getRequestDataHolder()Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/xm;->d:Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;

    return-object v0
.end method

.method public final getResponseDataHolder()Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/xm;->f:Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;

    return-object v0
.end method

.method public final getRetryPolicyConfig()Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;
    .locals 1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/xm;->e:Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;

    invoke-interface {v0}, Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;->getConfig()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/am;

    invoke-virtual {v0}, Lio/appmetrica/analytics/networktasks/internal/BaseRequestConfig;->getRetryPolicyConfig()Lio/appmetrica/analytics/networktasks/internal/RetryPolicyConfig;

    move-result-object v0

    return-object v0
.end method

.method public final getSslSocketFactory()Ljavax/net/ssl/SSLSocketFactory;
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/oa;->I:Lio/appmetrica/analytics/impl/oa;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/oa;->z()Lio/appmetrica/analytics/impl/L2;

    move-result-object v0

    check-cast v0, Lio/appmetrica/analytics/impl/zl;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return-object v0
.end method

.method public final onCreateTask()Z
    .locals 3

    iget-object v0, p0, Lio/appmetrica/analytics/impl/xm;->d:Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;

    const-string v1, "\ufdd9"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/String;

    move-result-object v1

    const-string v2, "\ufdda"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Lio/appmetrica/analytics/networktasks/internal/RequestDataHolder;->setHeader(Ljava/lang/String;[Ljava/lang/String;)V

    iget-object v0, p0, Lio/appmetrica/analytics/impl/xm;->a:Lio/appmetrica/analytics/impl/zm;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/zm;->g()Z

    move-result v0

    return v0
.end method

.method public final onPerformRequest()V
    .locals 0

    return-void
.end method

.method public final onPostRequestComplete(Z)V
    .locals 0

    .prologue
    if-nez p1, :cond_0

    sget-object p1, Lio/appmetrica/analytics/impl/Il;->d:Lio/appmetrica/analytics/impl/Il;

    iput-object p1, p0, Lio/appmetrica/analytics/impl/xm;->c:Lio/appmetrica/analytics/impl/Il;

    :cond_0
    return-void
.end method

.method public final onRequestComplete()Z
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/xm;->h:Lio/appmetrica/analytics/impl/Ql;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/xm;->f:Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/Ql;->a(Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;)Lio/appmetrica/analytics/impl/cm;

    move-result-object v0

    iput-object v0, p0, Lio/appmetrica/analytics/impl/xm;->b:Lio/appmetrica/analytics/impl/cm;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final onRequestError(Ljava/lang/Throwable;)V
    .locals 0

    sget-object p1, Lio/appmetrica/analytics/impl/Il;->c:Lio/appmetrica/analytics/impl/Il;

    iput-object p1, p0, Lio/appmetrica/analytics/impl/xm;->c:Lio/appmetrica/analytics/impl/Il;

    return-void
.end method

.method public final onShouldNotExecute()V
    .locals 1

    sget-object v0, Lio/appmetrica/analytics/impl/Il;->c:Lio/appmetrica/analytics/impl/Il;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/xm;->c:Lio/appmetrica/analytics/impl/Il;

    return-void
.end method

.method public final onSuccessfulTaskFinished()V
    .locals 4

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/xm;->b:Lio/appmetrica/analytics/impl/cm;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/xm;->f:Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;

    invoke-virtual {v0}, Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;->getResponseHeaders()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/appmetrica/analytics/impl/xm;->a:Lio/appmetrica/analytics/impl/zm;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/xm;->b:Lio/appmetrica/analytics/impl/cm;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/xm;->e:Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;

    invoke-interface {v2}, Lio/appmetrica/analytics/networktasks/internal/ConfigProvider;->getConfig()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/appmetrica/analytics/impl/am;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/xm;->f:Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;

    invoke-virtual {v3}, Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;->getResponseHeaders()Ljava/util/Map;

    move-result-object v3

    invoke-virtual {v0, v1, v2, v3}, Lio/appmetrica/analytics/impl/zm;->a(Lio/appmetrica/analytics/impl/cm;Lio/appmetrica/analytics/impl/am;Ljava/util/Map;)V

    :cond_0
    return-void
.end method

.method public final onTaskAdded()V
    .locals 0

    return-void
.end method

.method public final onTaskFinished()V
    .locals 0

    return-void
.end method

.method public final onTaskRemoved()V
    .locals 0

    return-void
.end method

.method public final onUnsuccessfulTaskFinished()V
    .locals 2

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/xm;->c:Lio/appmetrica/analytics/impl/Il;

    if-nez v0, :cond_0

    sget-object v0, Lio/appmetrica/analytics/impl/Il;->b:Lio/appmetrica/analytics/impl/Il;

    iput-object v0, p0, Lio/appmetrica/analytics/impl/xm;->c:Lio/appmetrica/analytics/impl/Il;

    :cond_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/xm;->a:Lio/appmetrica/analytics/impl/zm;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/xm;->c:Lio/appmetrica/analytics/impl/Il;

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/zm;->a(Lio/appmetrica/analytics/impl/Il;)V

    return-void
.end method
