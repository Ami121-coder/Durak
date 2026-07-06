.class public final Lio/appmetrica/analytics/impl/Vg;
.super Lio/appmetrica/analytics/impl/Qg;
.source "SourceFile"


# instance fields
.field public final b:Lio/appmetrica/analytics/impl/wo;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;)V
    .locals 1

    invoke-virtual {p1}, Lio/appmetrica/analytics/impl/Y4;->u()Lio/appmetrica/analytics/impl/wo;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lio/appmetrica/analytics/impl/Vg;-><init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/wo;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Y4;Lio/appmetrica/analytics/impl/wo;)V
    .locals 0

    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/Qg;-><init>(Lio/appmetrica/analytics/impl/Y4;)V

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Vg;->b:Lio/appmetrica/analytics/impl/wo;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/Q5;)Z
    .locals 4

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Qg;->a:Lio/appmetrica/analytics/impl/Y4;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vg;->b:Lio/appmetrica/analytics/impl/wo;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/wo;->c()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Vg;->b:Lio/appmetrica/analytics/impl/wo;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/wo;->d()Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v0, v0, Lio/appmetrica/analytics/impl/Y4;->n:Lio/appmetrica/analytics/impl/l9;

    sget-object v1, Lio/appmetrica/analytics/impl/cb;->A:Lio/appmetrica/analytics/impl/cb;

    invoke-static {p1, v1}, Lio/appmetrica/analytics/impl/Q5;->a(Lio/appmetrica/analytics/impl/Q5;Lio/appmetrica/analytics/impl/cb;)Lio/appmetrica/analytics/impl/Q5;

    move-result-object p1

    iget-object v0, v0, Lio/appmetrica/analytics/impl/l9;->c:Lio/appmetrica/analytics/impl/Qk;

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/Qk;->b(Lio/appmetrica/analytics/impl/Q5;)Lio/appmetrica/analytics/impl/Ck;

    :cond_0
    iget-object p1, p0, Lio/appmetrica/analytics/impl/Vg;->b:Lio/appmetrica/analytics/impl/wo;

    monitor-enter p1

    :try_start_0
    iget-object v0, p1, Lio/appmetrica/analytics/impl/wo;->a:Lio/appmetrica/analytics/impl/xo;

    invoke-virtual {v0}, Lio/appmetrica/analytics/impl/xo;->a()Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "\ufa02"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/appmetrica/analytics/impl/xo;->a(Lorg/json/JSONObject;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit p1

    throw v0

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method
