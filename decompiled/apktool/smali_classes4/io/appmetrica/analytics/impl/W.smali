.class public final Lio/appmetrica/analytics/impl/W;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/wn;


# direct methods
.method public constructor <init>(Lio/appmetrica/analytics/impl/wn;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/W;->a:Lio/appmetrica/analytics/impl/wn;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/V;)Lio/appmetrica/analytics/impl/S5;
    .locals 6

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/S5;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/S5;-><init>()V

    iget-object v1, p1, Lio/appmetrica/analytics/impl/V;->a:Lio/appmetrica/analytics/impl/vn;

    if-eqz v1, :cond_0

    iget-object v2, p0, Lio/appmetrica/analytics/impl/W;->a:Lio/appmetrica/analytics/impl/wn;

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/wn;->a(Lio/appmetrica/analytics/impl/vn;)Lio/appmetrica/analytics/impl/b6;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/S5;->a:Lio/appmetrica/analytics/impl/b6;

    :cond_0
    iget-object v1, p1, Lio/appmetrica/analytics/impl/V;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    new-array v1, v1, [Lio/appmetrica/analytics/impl/b6;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/S5;->b:[Lio/appmetrica/analytics/impl/b6;

    iget-object v1, p1, Lio/appmetrica/analytics/impl/V;->b:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/appmetrica/analytics/impl/vn;

    iget-object v4, v0, Lio/appmetrica/analytics/impl/S5;->b:[Lio/appmetrica/analytics/impl/b6;

    iget-object v5, p0, Lio/appmetrica/analytics/impl/W;->a:Lio/appmetrica/analytics/impl/wn;

    invoke-virtual {v5, v3}, Lio/appmetrica/analytics/impl/wn;->a(Lio/appmetrica/analytics/impl/vn;)Lio/appmetrica/analytics/impl/b6;

    move-result-object v3

    aput-object v3, v4, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    iget-object p1, p1, Lio/appmetrica/analytics/impl/V;->c:Ljava/lang/String;

    if-eqz p1, :cond_2

    iput-object p1, v0, Lio/appmetrica/analytics/impl/S5;->c:Ljava/lang/String;

    :cond_2
    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/S5;)Lio/appmetrica/analytics/impl/V;
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/V;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/W;->a(Lio/appmetrica/analytics/impl/V;)Lio/appmetrica/analytics/impl/S5;

    move-result-object p1

    return-object p1
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/S5;

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method
