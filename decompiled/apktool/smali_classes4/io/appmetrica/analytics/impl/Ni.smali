.class public final Lio/appmetrica/analytics/impl/Ni;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/appmetrica/analytics/Revenue;

.field public final b:Lio/appmetrica/analytics/impl/Tm;

.field public final c:Lio/appmetrica/analytics/impl/cn;

.field public final d:Lio/appmetrica/analytics/impl/cn;

.field public final e:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/Revenue;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Ni;->e:Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ni;->a:Lio/appmetrica/analytics/Revenue;

    new-instance p1, Lio/appmetrica/analytics/impl/Tm;

    const/16 v0, 0x7800

    const-string v1, "\uf8c0"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p1, v0, v1, p2}, Lio/appmetrica/analytics/impl/Tm;-><init>(ILjava/lang/String;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ni;->b:Lio/appmetrica/analytics/impl/Tm;

    new-instance p1, Lio/appmetrica/analytics/impl/cn;

    new-instance v0, Lio/appmetrica/analytics/impl/Tm;

    const v1, 0x2d000

    const-string v2, "\uf8c1"

    invoke-static {v2}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2, p2}, Lio/appmetrica/analytics/impl/Tm;-><init>(ILjava/lang/String;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    const-string v1, "\uf8c2"

    invoke-static {v1}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p1, v0, v1}, Lio/appmetrica/analytics/impl/cn;-><init>(Lio/appmetrica/analytics/impl/Kn;Ljava/lang/Object;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ni;->c:Lio/appmetrica/analytics/impl/cn;

    new-instance p1, Lio/appmetrica/analytics/impl/cn;

    new-instance v0, Lio/appmetrica/analytics/impl/Wm;

    const/16 v2, 0x3e8

    const-string v3, "\uf8c3"

    invoke-static {v3}, Lcom/google/android/play/core/common/Application;->s(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v2, v3, p2}, Lio/appmetrica/analytics/impl/Wm;-><init>(ILjava/lang/String;Lio/appmetrica/analytics/logger/appmetrica/internal/PublicLogger;)V

    invoke-direct {p1, v0, v1}, Lio/appmetrica/analytics/impl/cn;-><init>(Lio/appmetrica/analytics/impl/Kn;Ljava/lang/Object;)V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ni;->d:Lio/appmetrica/analytics/impl/cn;

    return-void
.end method
