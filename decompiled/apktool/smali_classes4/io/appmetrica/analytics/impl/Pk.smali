.class public final Lio/appmetrica/analytics/impl/Pk;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/wo;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/wo;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Pk;->a:Lio/appmetrica/analytics/impl/wo;

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 5

    .prologue
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Pk;->a:Lio/appmetrica/analytics/impl/wo;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lio/appmetrica/analytics/impl/wo;->a:Lio/appmetrica/analytics/impl/xo;

    invoke-virtual {v1}, Lio/appmetrica/analytics/impl/xo;->a()Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "\uf924"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-wide/16 v3, -0x1

    invoke-virtual {v1, v2, v3, v4}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    const-wide v3, 0x2540be400L

    cmp-long v0, v1, v3

    if-gez v0, :cond_0

    goto :goto_0

    :cond_0
    const-wide/16 v3, 0x1

    add-long/2addr v3, v1

    :goto_0
    iget-object v0, p0, Lio/appmetrica/analytics/impl/Pk;->a:Lio/appmetrica/analytics/impl/wo;

    invoke-virtual {v0, v3, v4}, Lio/appmetrica/analytics/impl/wo;->b(J)V

    return-wide v3

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method
