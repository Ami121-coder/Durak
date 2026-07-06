.class public final Lio/appmetrica/analytics/billing/internal/config/BillingConfig;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:I

.field private final b:I


# direct methods
.method public constructor <init>()V
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/billing/impl/s;

    invoke-direct {v0}, Lio/appmetrica/analytics/billing/impl/s;-><init>()V

    iget v0, v0, Lio/appmetrica/analytics/billing/impl/s;->a:I

    new-instance v1, Lio/appmetrica/analytics/billing/impl/s;

    invoke-direct {v1}, Lio/appmetrica/analytics/billing/impl/s;-><init>()V

    iget v1, v1, Lio/appmetrica/analytics/billing/impl/s;->b:I

    invoke-direct {p0, v0, v1}, Lio/appmetrica/analytics/billing/internal/config/BillingConfig;-><init>(II)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lio/appmetrica/analytics/billing/internal/config/BillingConfig;->a:I

    iput p2, p0, Lio/appmetrica/analytics/billing/internal/config/BillingConfig;->b:I

    return-void
.end method


# virtual methods
.method public final getFirstCollectingInappMaxAgeSeconds()I
    .locals 1

    iget v0, p0, Lio/appmetrica/analytics/billing/internal/config/BillingConfig;->b:I

    return v0
.end method

.method public final getSendFrequencySeconds()I
    .locals 1

    iget v0, p0, Lio/appmetrica/analytics/billing/internal/config/BillingConfig;->a:I

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\uf518"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lio/appmetrica/analytics/billing/internal/config/BillingConfig;->a:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "\uf519"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lio/appmetrica/analytics/billing/internal/config/BillingConfig;->b:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
