.class public final Lio/appmetrica/analytics/impl/Cm;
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
.method public final a(Lio/appmetrica/analytics/impl/tm;)Lio/appmetrica/analytics/impl/Bm;
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/Bm;

    iget p1, p1, Lio/appmetrica/analytics/impl/tm;->a:I

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/Bm;-><init>(I)V

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/Bm;)Lio/appmetrica/analytics/impl/tm;
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/impl/tm;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/tm;-><init>()V

    iget p1, p1, Lio/appmetrica/analytics/impl/Bm;->a:I

    iput p1, v0, Lio/appmetrica/analytics/impl/tm;->a:I

    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/Bm;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Cm;->a(Lio/appmetrica/analytics/impl/Bm;)Lio/appmetrica/analytics/impl/tm;

    move-result-object p1

    return-object p1
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lio/appmetrica/analytics/impl/tm;

    new-instance v0, Lio/appmetrica/analytics/impl/Bm;

    iget p1, p1, Lio/appmetrica/analytics/impl/tm;->a:I

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/impl/Bm;-><init>(I)V

    return-object v0
.end method
