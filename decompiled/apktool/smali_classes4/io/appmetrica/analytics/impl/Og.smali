.class public Lio/appmetrica/analytics/impl/Og;
.super Lio/appmetrica/analytics/impl/wh;
.source "SourceFile"


# instance fields
.field public final e:Lio/appmetrica/analytics/impl/uh;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/p0;Lio/appmetrica/analytics/impl/Yk;Lio/appmetrica/analytics/impl/uh;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lio/appmetrica/analytics/impl/wh;-><init>(Lio/appmetrica/analytics/impl/p0;Lio/appmetrica/analytics/impl/Yk;)V

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Og;->e:Lio/appmetrica/analytics/impl/uh;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/internal/IAppMetricaService;)V
    .locals 3

    iget-object v0, p0, Lio/appmetrica/analytics/impl/Og;->e:Lio/appmetrica/analytics/impl/uh;

    iget-object v1, v0, Lio/appmetrica/analytics/impl/uh;->a:Lio/appmetrica/analytics/impl/Q5;

    iget-object v2, v0, Lio/appmetrica/analytics/impl/uh;->e:Lio/appmetrica/analytics/impl/Eh;

    iget v0, v0, Lio/appmetrica/analytics/impl/uh;->c:I

    invoke-virtual {v2}, Lio/appmetrica/analytics/impl/Eh;->c()Landroid/os/Bundle;

    move-result-object v2

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/Q5;->d(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Lio/appmetrica/analytics/internal/IAppMetricaService;->reportData(ILandroid/os/Bundle;)V

    return-void
.end method

.method public final a(Ljava/lang/Throwable;)V
    .locals 0

    return-void
.end method
