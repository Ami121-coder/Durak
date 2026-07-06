.class public final Lio/appmetrica/analytics/impl/D9;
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
.method public final a(Lio/appmetrica/analytics/impl/pm;)Lio/appmetrica/analytics/impl/C9;
    .locals 3

    new-instance v0, Lio/appmetrica/analytics/impl/C9;

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/pm;->a:J

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/C9;-><init>(J)V

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/C9;)Lio/appmetrica/analytics/impl/pm;
    .locals 3

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/pm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/pm;-><init>()V

    if-eqz p1, :cond_0

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/C9;->a:J

    iput-wide v1, v0, Lio/appmetrica/analytics/impl/pm;->a:J

    :cond_0
    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/C9;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/D9;->a(Lio/appmetrica/analytics/impl/C9;)Lio/appmetrica/analytics/impl/pm;

    move-result-object p1

    return-object p1
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lio/appmetrica/analytics/impl/pm;

    new-instance v0, Lio/appmetrica/analytics/impl/C9;

    iget-wide v1, p1, Lio/appmetrica/analytics/impl/pm;->a:J

    invoke-direct {v0, v1, v2}, Lio/appmetrica/analytics/impl/C9;-><init>(J)V

    return-object v0
.end method
