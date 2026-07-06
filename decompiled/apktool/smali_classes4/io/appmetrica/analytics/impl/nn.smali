.class public final Lio/appmetrica/analytics/impl/nn;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/pn;

.field public final b:Lio/appmetrica/analytics/impl/pn;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/appmetrica/analytics/coreutils/internal/services/SafePackageManager;

    invoke-direct {v0}, Lio/appmetrica/analytics/coreutils/internal/services/SafePackageManager;-><init>()V

    const-string v1, "\ufca7"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lio/appmetrica/analytics/coreutils/internal/services/SafePackageManager;->hasSystemFeature(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lio/appmetrica/analytics/impl/M2;

    new-instance v1, Lio/appmetrica/analytics/impl/ml;

    invoke-direct {v1, p1}, Lio/appmetrica/analytics/impl/ml;-><init>(Landroid/content/Context;)V

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/M2;-><init>(Lio/appmetrica/analytics/impl/qn;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/nn;->a:Lio/appmetrica/analytics/impl/pn;

    new-instance v0, Lio/appmetrica/analytics/impl/M2;

    new-instance v1, Lio/appmetrica/analytics/impl/Mc;

    invoke-direct {v1, p1}, Lio/appmetrica/analytics/impl/Mc;-><init>(Landroid/content/Context;)V

    invoke-direct {v0, v1}, Lio/appmetrica/analytics/impl/M2;-><init>(Lio/appmetrica/analytics/impl/qn;)V

    iput-object v0, p0, Lio/appmetrica/analytics/impl/nn;->b:Lio/appmetrica/analytics/impl/pn;

    goto :goto_0

    :cond_0
    new-instance p1, Lio/appmetrica/analytics/impl/Z7;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/Z7;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/nn;->a:Lio/appmetrica/analytics/impl/pn;

    new-instance p1, Lio/appmetrica/analytics/impl/Z7;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/Z7;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/nn;->b:Lio/appmetrica/analytics/impl/pn;

    :goto_0
    return-void
.end method
