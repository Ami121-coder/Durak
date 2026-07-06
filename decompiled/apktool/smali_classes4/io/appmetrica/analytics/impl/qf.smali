.class public final Lio/appmetrica/analytics/impl/qf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/of;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/impl/of;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/of;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/qf;->a:Lio/appmetrica/analytics/impl/of;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/pf;)Lio/appmetrica/analytics/impl/kf;
    .locals 2

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/kf;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/kf;-><init>()V

    iget-object v1, p1, Lio/appmetrica/analytics/impl/pf;->a:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p1, Lio/appmetrica/analytics/impl/pf;->a:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/kf;->a:Ljava/lang/String;

    :cond_0
    iget-object v1, p1, Lio/appmetrica/analytics/impl/pf;->b:Lorg/json/JSONObject;

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/kf;->b:Ljava/lang/String;

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/pf;->c:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/kf;->c:Z

    iget-boolean v1, p1, Lio/appmetrica/analytics/impl/pf;->d:Z

    iput-boolean v1, v0, Lio/appmetrica/analytics/impl/kf;->d:Z

    iget-object v1, p0, Lio/appmetrica/analytics/impl/qf;->a:Lio/appmetrica/analytics/impl/of;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/pf;->e:Lio/appmetrica/analytics/impl/T7;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/of;->a(Lio/appmetrica/analytics/impl/T7;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, v0, Lio/appmetrica/analytics/impl/kf;->e:I

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/kf;)Lio/appmetrica/analytics/impl/pf;
    .locals 7

    .prologue
    new-instance v6, Lio/appmetrica/analytics/impl/pf;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/kf;->a:Ljava/lang/String;

    iget-object v0, p1, Lio/appmetrica/analytics/impl/kf;->b:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_0

    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    :cond_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    move-object v2, v0

    :goto_0
    iget-boolean v3, p1, Lio/appmetrica/analytics/impl/kf;->c:Z

    iget-boolean v4, p1, Lio/appmetrica/analytics/impl/kf;->d:Z

    iget-object v0, p0, Lio/appmetrica/analytics/impl/qf;->a:Lio/appmetrica/analytics/impl/of;

    iget p1, p1, Lio/appmetrica/analytics/impl/kf;->e:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/of;->a(Ljava/lang/Integer;)Lio/appmetrica/analytics/impl/T7;

    move-result-object v5

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, Lio/appmetrica/analytics/impl/pf;-><init>(Ljava/lang/String;Lorg/json/JSONObject;ZZLio/appmetrica/analytics/impl/T7;)V

    return-object v6
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/pf;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/qf;->a(Lio/appmetrica/analytics/impl/pf;)Lio/appmetrica/analytics/impl/kf;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/kf;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/qf;->a(Lio/appmetrica/analytics/impl/kf;)Lio/appmetrica/analytics/impl/pf;

    move-result-object p1

    return-object p1
.end method
