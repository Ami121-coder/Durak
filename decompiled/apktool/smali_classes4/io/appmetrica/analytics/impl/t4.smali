.class public final Lio/appmetrica/analytics/impl/t4;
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

    iget-object v0, p2, Lio/appmetrica/analytics/impl/eo;->c:Lio/appmetrica/analytics/impl/fo;

    iget-boolean v0, v0, Lio/appmetrica/analytics/impl/fo;->b:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Lio/appmetrica/analytics/impl/fo;

    invoke-direct {p1}, Lio/appmetrica/analytics/impl/fo;-><init>()V

    iput-object p1, p2, Lio/appmetrica/analytics/impl/eo;->c:Lio/appmetrica/analytics/impl/fo;

    return-object p2

    :cond_1
    :goto_0
    iget-object p2, p0, Lio/appmetrica/analytics/impl/K2;->a:Lio/appmetrica/analytics/impl/k2;

    check-cast p3, Lio/appmetrica/analytics/impl/Ad;

    invoke-virtual {p3}, Lio/appmetrica/analytics/impl/Ad;->a()Lio/appmetrica/analytics/impl/eo;

    move-result-object p3

    invoke-interface {p2, p1, p3}, Lio/appmetrica/analytics/impl/k2;->a(Lio/appmetrica/analytics/impl/co;Lio/appmetrica/analytics/impl/eo;)Lio/appmetrica/analytics/impl/eo;

    move-result-object p1

    return-object p1
.end method
