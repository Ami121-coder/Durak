.class public final Lio/appmetrica/analytics/impl/fe;
.super Lio/appmetrica/analytics/impl/u4;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/lang/String;DLio/appmetrica/analytics/impl/ro;Lio/appmetrica/analytics/impl/K2;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "D",
            "Lio/appmetrica/analytics/impl/ro;",
            "Lio/appmetrica/analytics/impl/K2;",
            ")V"
        }
    .end annotation

    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    const/4 v1, 0x1

    move-object v0, p0

    move-object v2, p1

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, Lio/appmetrica/analytics/impl/u4;-><init>(ILjava/lang/String;Ljava/lang/Object;Lio/appmetrica/analytics/impl/ro;Lio/appmetrica/analytics/impl/K2;)V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/eo;)V
    .locals 2

    iget-object p1, p1, Lio/appmetrica/analytics/impl/eo;->d:Lio/appmetrica/analytics/impl/go;

    iget-object v0, p0, Lio/appmetrica/analytics/impl/u4;->f:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Double;

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    iput-wide v0, p1, Lio/appmetrica/analytics/impl/go;->b:D

    return-void
.end method
