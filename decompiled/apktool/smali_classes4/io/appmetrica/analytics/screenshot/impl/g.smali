.class public final Lio/appmetrica/analytics/screenshot/impl/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/Converter;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/screenshot/impl/e;)Lio/appmetrica/analytics/screenshot/impl/N;
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/screenshot/impl/N;

    invoke-direct {v0}, Lio/appmetrica/analytics/screenshot/impl/N;-><init>()V

    iget-boolean p1, p1, Lio/appmetrica/analytics/screenshot/impl/e;->a:Z

    iput-boolean p1, v0, Lio/appmetrica/analytics/screenshot/impl/N;->a:Z

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/screenshot/impl/N;)Lio/appmetrica/analytics/screenshot/impl/e;
    .locals 1

    new-instance v0, Lio/appmetrica/analytics/screenshot/impl/e;

    iget-boolean p1, p1, Lio/appmetrica/analytics/screenshot/impl/N;->a:Z

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/screenshot/impl/e;-><init>(Z)V

    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/screenshot/impl/e;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/screenshot/impl/g;->a(Lio/appmetrica/analytics/screenshot/impl/e;)Lio/appmetrica/analytics/screenshot/impl/N;

    move-result-object p1

    return-object p1
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lio/appmetrica/analytics/screenshot/impl/N;

    new-instance v0, Lio/appmetrica/analytics/screenshot/impl/e;

    iget-boolean p1, p1, Lio/appmetrica/analytics/screenshot/impl/N;->a:Z

    invoke-direct {v0, p1}, Lio/appmetrica/analytics/screenshot/impl/e;-><init>(Z)V

    return-object v0
.end method
