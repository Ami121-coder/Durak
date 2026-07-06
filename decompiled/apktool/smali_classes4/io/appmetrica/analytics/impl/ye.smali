.class public final Lio/appmetrica/analytics/impl/ye;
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
.method public final a(Lio/appmetrica/analytics/impl/xe;)Lio/appmetrica/analytics/impl/sm;
    .locals 3

    new-instance v0, Lio/appmetrica/analytics/impl/sm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/sm;-><init>()V

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/xe;->a:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/sm;->a:J

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/xe;->b:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/sm;->b:J

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/sm;)Lio/appmetrica/analytics/impl/xe;
    .locals 5

    new-instance v0, Lio/appmetrica/analytics/impl/xe;

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/sm;->a:J

    iget-wide v3, p1, Lio/appmetrica/analytics/impl/sm;->b:J

    invoke-direct {v0, v1, v2, v3, v4}, Lio/appmetrica/analytics/impl/xe;-><init>(JJ)V

    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/xe;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/ye;->a(Lio/appmetrica/analytics/impl/xe;)Lio/appmetrica/analytics/impl/sm;

    move-result-object p1

    return-object p1
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    check-cast p1, Lio/appmetrica/analytics/impl/sm;

    new-instance v0, Lio/appmetrica/analytics/impl/xe;

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/sm;->a:J

    iget-wide v3, p1, Lio/appmetrica/analytics/impl/sm;->b:J

    invoke-direct {v0, v1, v2, v3, v4}, Lio/appmetrica/analytics/impl/xe;-><init>(JJ)V

    return-object v0
.end method
