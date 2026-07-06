.class public final Lio/appmetrica/analytics/impl/cl;
.super Lio/appmetrica/analytics/ecommerce/ECommerceEvent;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Gf;

.field public final b:Lio/appmetrica/analytics/impl/wg;

.field public final c:Lio/appmetrica/analytics/impl/c8;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/ecommerce/ECommerceProduct;Lio/appmetrica/analytics/ecommerce/ECommerceReferrer;)V
    .locals 1

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/Gf;

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/Gf;-><init>(Lio/appmetrica/analytics/ecommerce/ECommerceProduct;)V

    if-nez p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance p1, Lio/appmetrica/analytics/impl/wg;

    invoke-direct {p1, p2}, Lio/appmetrica/analytics/impl/wg;-><init>(Lio/appmetrica/analytics/ecommerce/ECommerceReferrer;)V

    :goto_0
    new-instance p2, Lio/appmetrica/analytics/impl/dl;

    invoke-direct {p2}, Lio/appmetrica/analytics/impl/dl;-><init>()V

    invoke-direct {p0, v0, p1, p2}, Lio/appmetrica/analytics/impl/cl;-><init>(Lio/appmetrica/analytics/impl/Gf;Lio/appmetrica/analytics/impl/wg;Lio/appmetrica/analytics/impl/c8;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Gf;Lio/appmetrica/analytics/impl/wg;Lio/appmetrica/analytics/impl/c8;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/Gf;",
            "Lio/appmetrica/analytics/impl/wg;",
            "Lio/appmetrica/analytics/impl/c8;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Lio/appmetrica/analytics/ecommerce/ECommerceEvent;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/cl;->a:Lio/appmetrica/analytics/impl/Gf;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/cl;->b:Lio/appmetrica/analytics/impl/wg;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/cl;->c:Lio/appmetrica/analytics/impl/c8;

    return-void
.end method


# virtual methods
.method public final a()Lio/appmetrica/analytics/impl/c8;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/appmetrica/analytics/impl/c8;"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/cl;->c:Lio/appmetrica/analytics/impl/c8;

    return-object v0
.end method

.method public final getPublicDescription()Ljava/lang/String;
    .locals 1

    const-string v0, "\ufb50"

    invoke-static {v0}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final toProto()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lio/appmetrica/analytics/impl/Ci;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lio/appmetrica/analytics/impl/cl;->c:Lio/appmetrica/analytics/impl/c8;

    invoke-interface {v0, p0}, Lio/appmetrica/analytics/coreapi/internal/data/Converter;->fromModel(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\ufb51"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/cl;->a:Lio/appmetrica/analytics/impl/Gf;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufb52"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/cl;->b:Lio/appmetrica/analytics/impl/wg;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\ufb53"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/cl;->c:Lio/appmetrica/analytics/impl/c8;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
