.class public final Lio/appmetrica/analytics/impl/Ze;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/of;


# direct methods
.method public constructor <init>()V
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/of;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/of;-><init>()V

    invoke-direct {p0, v0}, Lio/appmetrica/analytics/impl/Ze;-><init>(Lio/appmetrica/analytics/impl/of;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/of;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ze;->a:Lio/appmetrica/analytics/impl/of;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/lf;)Lio/appmetrica/analytics/impl/bf;
    .locals 4

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/bf;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/lf;->a:Ljava/lang/String;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/lf;->b:Ljava/lang/String;

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_0

    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    :cond_0
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    :goto_0
    iget-object v2, p0, Lio/appmetrica/analytics/impl/Ze;->a:Lio/appmetrica/analytics/impl/of;

    iget p1, p1, Lio/appmetrica/analytics/impl/lf;->c:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v2, p1}, Lio/appmetrica/analytics/impl/of;->a(Ljava/lang/Integer;)Lio/appmetrica/analytics/impl/T7;

    move-result-object p1

    invoke-direct {v0, v1, v3, p1}, Lio/appmetrica/analytics/impl/bf;-><init>(Ljava/lang/String;Lorg/json/JSONObject;Lio/appmetrica/analytics/impl/T7;)V

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/bf;)Lio/appmetrica/analytics/impl/lf;
    .locals 2

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/lf;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/lf;-><init>()V

    iget-object v1, p1, Lio/appmetrica/analytics/impl/bf;->a:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p1, Lio/appmetrica/analytics/impl/bf;->a:Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/lf;->a:Ljava/lang/String;

    :cond_0
    iget-object v1, p1, Lio/appmetrica/analytics/impl/bf;->b:Lorg/json/JSONObject;

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/lf;->b:Ljava/lang/String;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Ze;->a:Lio/appmetrica/analytics/impl/of;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/bf;->c:Lio/appmetrica/analytics/impl/T7;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/of;->a(Lio/appmetrica/analytics/impl/T7;)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, v0, Lio/appmetrica/analytics/impl/lf;->c:I

    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/bf;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Ze;->a(Lio/appmetrica/analytics/impl/bf;)Lio/appmetrica/analytics/impl/lf;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/lf;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Ze;->a(Lio/appmetrica/analytics/impl/lf;)Lio/appmetrica/analytics/impl/bf;

    move-result-object p1

    return-object p1
.end method
