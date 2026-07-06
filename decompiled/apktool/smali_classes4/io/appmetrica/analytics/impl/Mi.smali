.class public final Lio/appmetrica/analytics/impl/Mi;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/ro;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/qo;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/impl/qo;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/qo;-><init>()V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/Mi;->a:Lio/appmetrica/analytics/impl/qo;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/Revenue;)Lio/appmetrica/analytics/impl/po;
    .locals 6

    .prologue
    const/4 v0, 0x1

    const/4 v1, 0x0

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Mi;->a:Lio/appmetrica/analytics/impl/qo;

    new-instance v3, Lio/appmetrica/analytics/impl/Rf;

    invoke-direct {v3}, Lio/appmetrica/analytics/impl/Rf;-><init>()V

    iget-object p1, p1, Lio/appmetrica/analytics/Revenue;->quantity:Ljava/lang/Integer;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-lez v4, :cond_0

    goto :goto_0

    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "\uf87e"

    invoke-static {v5}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v4, Lio/appmetrica/analytics/impl/po;

    invoke-direct {v4, v3, v1, p1}, Lio/appmetrica/analytics/impl/po;-><init>(Lio/appmetrica/analytics/impl/ro;ZLjava/lang/String;)V

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v4, Lio/appmetrica/analytics/impl/po;

    const-string p1, ""

    invoke-direct {v4, v3, v0, p1}, Lio/appmetrica/analytics/impl/po;-><init>(Lio/appmetrica/analytics/impl/ro;ZLjava/lang/String;)V

    :goto_1
    new-array p1, v0, [Lio/appmetrica/analytics/impl/po;

    aput-object v4, p1, v1

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, p1}, Lio/appmetrica/analytics/impl/qo;->a(Ljava/util/List;)Lio/appmetrica/analytics/impl/po;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic a(Ljava/lang/Object;)Lio/appmetrica/analytics/impl/po;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/Revenue;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Mi;->a(Lio/appmetrica/analytics/Revenue;)Lio/appmetrica/analytics/impl/po;

    move-result-object p1

    return-object p1
.end method
