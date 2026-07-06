.class public final Lio/appmetrica/analytics/impl/Wk;
.super Lio/appmetrica/analytics/impl/K2;
.source "SourceFile"


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/k2;)V
    .locals 0

    invoke-direct {p0, p1}, Lio/appmetrica/analytics/impl/K2;-><init>(Lio/appmetrica/analytics/impl/k2;)V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/co;Lio/appmetrica/analytics/impl/eo;Lio/appmetrica/analytics/impl/j2;)Lio/appmetrica/analytics/impl/eo;
    .locals 1

    .prologue
    if-eqz p2, :cond_1

    iget-object p2, p2, Lio/appmetrica/analytics/impl/eo;->c:Lio/appmetrica/analytics/impl/fo;

    iget-boolean p2, p2, Lio/appmetrica/analytics/impl/fo;->b:Z

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return-object p1

    :cond_1
    :goto_0
    check-cast p3, Lio/appmetrica/analytics/impl/Ad;

    invoke-virtual {p3}, Lio/appmetrica/analytics/impl/Ad;->a()Lio/appmetrica/analytics/impl/eo;

    move-result-object p2

    iget-object p3, p2, Lio/appmetrica/analytics/impl/eo;->c:Lio/appmetrica/analytics/impl/fo;

    const/4 v0, 0x1

    iput-boolean v0, p3, Lio/appmetrica/analytics/impl/fo;->a:Z

    iget-object p3, p0, Lio/appmetrica/analytics/impl/K2;->a:Lio/appmetrica/analytics/impl/k2;

    invoke-interface {p3, p1, p2}, Lio/appmetrica/analytics/impl/k2;->a(Lio/appmetrica/analytics/impl/co;Lio/appmetrica/analytics/impl/eo;)Lio/appmetrica/analytics/impl/eo;

    move-result-object p1

    return-object p1
.end method
