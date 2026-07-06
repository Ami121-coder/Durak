.class public final Lio/appmetrica/analytics/impl/N9;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/appmetrica/analytics/impl/Um;

.field public final c:Lio/appmetrica/analytics/impl/X2;

.field public final d:Lio/appmetrica/analytics/coreutils/internal/services/SafePackageManager;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    new-instance v0, Lio/appmetrica/analytics/impl/Um;

    const-string v1, "\uf8ad"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Lio/appmetrica/analytics/impl/Um;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    new-instance v1, Lio/appmetrica/analytics/impl/X2;

    const-string v2, "\uf8ae"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, p1, v2}, Lio/appmetrica/analytics/impl/X2;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    new-instance v2, Lio/appmetrica/analytics/coreutils/internal/services/SafePackageManager;

    invoke-direct {v2}, Lio/appmetrica/analytics/coreutils/internal/services/SafePackageManager;-><init>()V

    invoke-direct {p0, p1, v0, v1, v2}, Lio/appmetrica/analytics/impl/N9;-><init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Um;Lio/appmetrica/analytics/impl/X2;Lio/appmetrica/analytics/coreutils/internal/services/SafePackageManager;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lio/appmetrica/analytics/impl/Um;Lio/appmetrica/analytics/impl/X2;Lio/appmetrica/analytics/coreutils/internal/services/SafePackageManager;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/N9;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/N9;->b:Lio/appmetrica/analytics/impl/Um;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/N9;->c:Lio/appmetrica/analytics/impl/X2;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/N9;->d:Lio/appmetrica/analytics/coreutils/internal/services/SafePackageManager;

    return-void
.end method
