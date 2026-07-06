.class public final Lio/appmetrica/analytics/impl/g3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/nm;)Lio/appmetrica/analytics/impl/e3;
    .locals 3

    new-instance v0, Lio/appmetrica/analytics/impl/e3;

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/nm;->a:J

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/e3;-><init>(J)V

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/e3;)Lio/appmetrica/analytics/impl/nm;
    .locals 3

    new-instance v0, Lio/appmetrica/analytics/impl/nm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/nm;-><init>()V

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/e3;->a:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/nm;->a:J

    return-object v0
.end method

.method public final fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lio/appmetrica/analytics/impl/e3;

    new-instance v0, Lio/appmetrica/analytics/impl/nm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/nm;-><init>()V

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/e3;->a:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/nm;->a:J

    return-object v0
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lio/appmetrica/analytics/impl/nm;

    new-instance v0, Lio/appmetrica/analytics/impl/e3;

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/nm;->a:J

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/e3;-><init>(J)V

    return-object v0
.end method
