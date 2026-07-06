.class public final Lio/appmetrica/analytics/impl/dl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/c8;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Ff;

.field public final b:Lio/appmetrica/analytics/impl/fg;


# direct methods
.method public constructor <init>()V
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/Ff;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Ff;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/impl/fg;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/fg;-><init>()V

    invoke-direct {p0, v0, v1}, Lio/appmetrica/analytics/impl/dl;-><init>(Lio/appmetrica/analytics/impl/Ff;Lio/appmetrica/analytics/impl/fg;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Ff;Lio/appmetrica/analytics/impl/fg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/dl;->a:Lio/appmetrica/analytics/impl/Ff;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/dl;->b:Lio/appmetrica/analytics/impl/fg;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)Lio/appmetrica/analytics/impl/cl;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lio/appmetrica/analytics/impl/Ci;",
            ">;)",
            "Lio/appmetrica/analytics/impl/cl;"
        }
    .end annotation

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/cl;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/cl;",
            ")",
            "Ljava/util/List<",
            "Lio/appmetrica/analytics/impl/Ci;",
            ">;"
        }
    .end annotation

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/v8;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/v8;-><init>()V

    const/4 v1, 0x3

    iput v1, v0, Lio/appmetrica/analytics/impl/v8;->a:I

    new-instance v1, Lio/appmetrica/analytics/impl/t8;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/t8;-><init>()V

    iput-object v1, v0, Lio/appmetrica/analytics/impl/v8;->d:Lio/appmetrica/analytics/impl/t8;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/dl;->a:Lio/appmetrica/analytics/impl/Ff;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/cl;->a:Lio/appmetrica/analytics/impl/Gf;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/Ff;->a(Lio/appmetrica/analytics/impl/Gf;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v1

    iget-object v2, v0, Lio/appmetrica/analytics/impl/v8;->d:Lio/appmetrica/analytics/impl/t8;

    iget-object v3, v1, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v3, Lio/appmetrica/analytics/impl/o8;

    iput-object v3, v2, Lio/appmetrica/analytics/impl/t8;->a:Lio/appmetrica/analytics/impl/o8;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/cl;->b:Lio/appmetrica/analytics/impl/wg;

    if-eqz p1, :cond_0

    iget-object v2, p0, Lio/appmetrica/analytics/impl/dl;->b:Lio/appmetrica/analytics/impl/fg;

    invoke-virtual {v2, p1}, Lio/appmetrica/analytics/impl/fg;->a(Lio/appmetrica/analytics/impl/wg;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object p1

    iget-object v2, v0, Lio/appmetrica/analytics/impl/v8;->d:Lio/appmetrica/analytics/impl/t8;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v3, Lio/appmetrica/analytics/impl/q8;

    iput-object v3, v2, Lio/appmetrica/analytics/impl/t8;->b:Lio/appmetrica/analytics/impl/q8;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    const/4 v2, 0x2

    new-array v2, v2, [Lio/appmetrica/analytics/impl/c3;

    const/4 v3, 0x0

    aput-object v1, v2, v3

    const/4 v1, 0x1

    aput-object p1, v2, v1

    new-instance p1, Lio/appmetrica/analytics/impl/b3;

    invoke-static {v2}, Lio/appmetrica/analytics/impl/b3;->b([Lio/appmetrica/analytics/impl/c3;)I

    move-result v1

    invoke-direct {p1, v1}, Lio/appmetrica/analytics/impl/b3;-><init>(I)V

    new-instance v1, Lio/appmetrica/analytics/impl/Ci;

    invoke-direct {v1, v0, p1}, Lio/appmetrica/analytics/impl/Ci;-><init>(Ljava/lang/Object;Lio/appmetrica/analytics/impl/c3;)V

    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/cl;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/dl;->a(Lio/appmetrica/analytics/impl/cl;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/util/List;

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method
