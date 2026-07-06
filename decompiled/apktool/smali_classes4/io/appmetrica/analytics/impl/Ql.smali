.class public final Lio/appmetrica/analytics/impl/Ql;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/networktasks/internal/NetworkResponseHandler;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Xl;

.field public final b:Lio/appmetrica/analytics/impl/W2;


# direct methods
.method public constructor <init>()V
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/Xl;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Xl;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/impl/W2;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/W2;-><init>()V

    invoke-direct {p0, v0, v1}, Lio/appmetrica/analytics/impl/Ql;-><init>(Lio/appmetrica/analytics/impl/Xl;Lio/appmetrica/analytics/impl/W2;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Xl;Lio/appmetrica/analytics/impl/W2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ql;->a:Lio/appmetrica/analytics/impl/Xl;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Ql;->b:Lio/appmetrica/analytics/impl/W2;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;)Lio/appmetrica/analytics/impl/cm;
    .locals 8

    .prologue
    invoke-virtual {p1}, Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;->getResponseCode()I

    move-result v0

    const/16 v1, 0xc8

    const/4 v2, 0x0

    if-ne v1, v0, :cond_4

    invoke-virtual {p1}, Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;->getResponseData()[B

    move-result-object v0

    invoke-virtual {p1}, Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;->getResponseHeaders()Ljava/util/Map;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v3, "\uf944"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Lio/appmetrica/analytics/coreutils/internal/collection/CollectionUtils;->getFromMapIgnoreCase(Ljava/util/Map;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    invoke-static {v1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Collection;)Z

    move-result v3

    if-nez v3, :cond_1

    const/4 v3, 0x0

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    const-string v3, "\uf945"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Ql;->b:Lio/appmetrica/analytics/impl/W2;

    invoke-virtual {p1}, Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;->getResponseData()[B

    move-result-object p1

    invoke-virtual {v0, p1}, Lio/appmetrica/analytics/impl/W2;->a([B)[B

    move-result-object v0

    :cond_1
    if-eqz v0, :cond_4

    iget-object p1, p0, Lio/appmetrica/analytics/impl/Ql;->a:Lio/appmetrica/analytics/impl/Xl;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lio/appmetrica/analytics/impl/cm;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/cm;-><init>()V

    const/4 v3, 0x2

    const/4 v4, 0x1

    :try_start_0
    iget-object v5, p1, Lio/appmetrica/analytics/impl/Xl;->h:Lio/appmetrica/analytics/impl/ib;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, Lio/appmetrica/analytics/impl/gb;

    new-instance v6, Ljava/lang/String;

    const-string v7, "\uf946"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, v0, v7}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    invoke-direct {v5, v6}, Lio/appmetrica/analytics/impl/gb;-><init>(Ljava/lang/String;)V

    const-string v0, "\uf947"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    if-eqz v0, :cond_2

    const-string v6, "\uf948"

    invoke-static {v6}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "\uf949"

    invoke-static {v7}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_2
    const-string v6, ""

    move-object v0, v6

    :goto_1
    :try_start_1
    iput-object v0, v1, Lio/appmetrica/analytics/impl/cm;->h:Ljava/lang/String;

    iput-object v6, v1, Lio/appmetrica/analytics/impl/cm;->i:Ljava/lang/String;

    invoke-virtual {p1, v1, v5}, Lio/appmetrica/analytics/impl/Xl;->a(Lio/appmetrica/analytics/impl/cm;Lio/appmetrica/analytics/impl/gb;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object p1, v1, Lio/appmetrica/analytics/impl/cm;->i:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_3

    goto :goto_2

    :cond_3
    move v4, v3

    :goto_2
    iput v4, v1, Lio/appmetrica/analytics/impl/cm;->a:I

    goto :goto_3

    :catchall_0
    new-instance v1, Lio/appmetrica/analytics/impl/cm;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/cm;-><init>()V

    iput v4, v1, Lio/appmetrica/analytics/impl/cm;->a:I

    :goto_3
    iget p1, v1, Lio/appmetrica/analytics/impl/cm;->a:I

    if-ne v3, p1, :cond_4

    return-object v1

    :cond_4
    return-object v2
.end method

.method public final bridge synthetic handle(Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Ql;->a(Lio/appmetrica/analytics/networktasks/internal/ResponseDataHolder;)Lio/appmetrica/analytics/impl/cm;

    move-result-object p1

    return-object p1
.end method
