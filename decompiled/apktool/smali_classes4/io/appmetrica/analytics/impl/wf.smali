.class public final Lio/appmetrica/analytics/impl/wf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/Converter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Y;

.field public final b:Lio/appmetrica/analytics/impl/xf;


# direct methods
.method public constructor <init>()V
    .locals 3

    new-instance v0, Lio/appmetrica/analytics/impl/Y;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Y;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/impl/xf;

    const/16 v2, 0x1e

    invoke-direct {v1, v2}, Lio/appmetrica/analytics/impl/xf;-><init>(I)V

    invoke-direct {p0, v0, v1}, Lio/appmetrica/analytics/impl/wf;-><init>(Lio/appmetrica/analytics/impl/Y;Lio/appmetrica/analytics/impl/xf;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Y;Lio/appmetrica/analytics/impl/xf;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/wf;->a:Lio/appmetrica/analytics/impl/Y;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/wf;->b:Lio/appmetrica/analytics/impl/xf;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/yf;)Lio/appmetrica/analytics/impl/Ci;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/yf;",
            ")",
            "Lio/appmetrica/analytics/impl/Ci;"
        }
    .end annotation

    .prologue
    const/4 v0, 0x1

    new-instance v1, Lio/appmetrica/analytics/impl/n8;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/n8;-><init>()V

    iget-object v2, p0, Lio/appmetrica/analytics/impl/wf;->a:Lio/appmetrica/analytics/impl/Y;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/yf;->a:Lio/appmetrica/analytics/impl/Z;

    invoke-virtual {v2, v3}, Lio/appmetrica/analytics/impl/Y;->a(Lio/appmetrica/analytics/impl/Z;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v2

    iget-object v3, v2, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v3, Lio/appmetrica/analytics/impl/d8;

    iput-object v3, v1, Lio/appmetrica/analytics/impl/n8;->a:Lio/appmetrica/analytics/impl/d8;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/wf;->b:Lio/appmetrica/analytics/impl/xf;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/yf;->b:Ljava/util/List;

    invoke-virtual {v3, p1}, Lio/appmetrica/analytics/impl/ra;->a(Ljava/util/List;)Lio/appmetrica/analytics/impl/Ln;

    move-result-object p1

    iget-object v3, p1, Lio/appmetrica/analytics/impl/Ln;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/Collection;

    invoke-static {v3}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Collection;)Z

    move-result v3

    const/4 v4, 0x0

    if-nez v3, :cond_0

    iget-object v3, p1, Lio/appmetrica/analytics/impl/Ln;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    new-array v3, v3, [Lio/appmetrica/analytics/impl/d8;

    iput-object v3, v1, Lio/appmetrica/analytics/impl/n8;->b:[Lio/appmetrica/analytics/impl/d8;

    move v3, v4

    move v5, v3

    :goto_0
    iget-object v6, p1, Lio/appmetrica/analytics/impl/Ln;->a:Ljava/lang/Object;

    check-cast v6, Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    if-ge v3, v6, :cond_1

    iget-object v6, p0, Lio/appmetrica/analytics/impl/wf;->a:Lio/appmetrica/analytics/impl/Y;

    iget-object v7, p1, Lio/appmetrica/analytics/impl/Ln;->a:Ljava/lang/Object;

    check-cast v7, Ljava/util/List;

    invoke-interface {v7, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lio/appmetrica/analytics/impl/Z;

    invoke-virtual {v6, v7}, Lio/appmetrica/analytics/impl/Y;->a(Lio/appmetrica/analytics/impl/Z;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v6

    iget-object v7, v1, Lio/appmetrica/analytics/impl/n8;->b:[Lio/appmetrica/analytics/impl/d8;

    iget-object v8, v6, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v8, Lio/appmetrica/analytics/impl/d8;

    aput-object v8, v7, v3

    iget-object v6, v6, Lio/appmetrica/analytics/impl/Ci;->b:Lio/appmetrica/analytics/impl/c3;

    invoke-interface {v6}, Lio/appmetrica/analytics/impl/c3;->getBytesTruncated()I

    move-result v6

    add-int/2addr v5, v6

    add-int/2addr v3, v0

    goto :goto_0

    :cond_0
    move v5, v4

    :cond_1
    new-instance v3, Lio/appmetrica/analytics/impl/b3;

    invoke-direct {v3, v5}, Lio/appmetrica/analytics/impl/b3;-><init>(I)V

    const/4 v5, 0x3

    new-array v5, v5, [Lio/appmetrica/analytics/impl/c3;

    aput-object v2, v5, v4

    aput-object p1, v5, v0

    const/4 p1, 0x2

    aput-object v3, v5, p1

    new-instance p1, Lio/appmetrica/analytics/impl/b3;

    invoke-static {v5}, Lio/appmetrica/analytics/impl/b3;->b([Lio/appmetrica/analytics/impl/c3;)I

    move-result v0

    invoke-direct {p1, v0}, Lio/appmetrica/analytics/impl/b3;-><init>(I)V

    new-instance v0, Lio/appmetrica/analytics/impl/Ci;

    invoke-direct {v0, v1, p1}, Lio/appmetrica/analytics/impl/Ci;-><init>(Ljava/lang/Object;Lio/appmetrica/analytics/impl/c3;)V

    return-object v0
.end method

.method public final a(Lio/appmetrica/analytics/impl/Ci;)Lio/appmetrica/analytics/impl/yf;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/Ci;",
            ")",
            "Lio/appmetrica/analytics/impl/yf;"
        }
    .end annotation

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/yf;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/wf;->a(Lio/appmetrica/analytics/impl/yf;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object p1

    return-object p1
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/Ci;

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method
