.class public final Lio/appmetrica/analytics/impl/bl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/impl/c8;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Xi;

.field public final b:Lio/appmetrica/analytics/impl/Ff;


# direct methods
.method public constructor <init>()V
    .locals 2

    new-instance v0, Lio/appmetrica/analytics/impl/Xi;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Xi;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/impl/Ff;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/Ff;-><init>()V

    invoke-direct {p0, v0, v1}, Lio/appmetrica/analytics/impl/bl;-><init>(Lio/appmetrica/analytics/impl/Xi;Lio/appmetrica/analytics/impl/Ff;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Xi;Lio/appmetrica/analytics/impl/Ff;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/bl;->a:Lio/appmetrica/analytics/impl/Xi;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/bl;->b:Lio/appmetrica/analytics/impl/Ff;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)Lio/appmetrica/analytics/impl/al;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lio/appmetrica/analytics/impl/Ci;",
            ">;)",
            "Lio/appmetrica/analytics/impl/al;"
        }
    .end annotation

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/al;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/al;",
            ")",
            "Ljava/util/List<",
            "Lio/appmetrica/analytics/impl/Ci;",
            ">;"
        }
    .end annotation

    new-instance v0, Lio/appmetrica/analytics/impl/v8;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/v8;-><init>()V

    const/4 v1, 0x2

    iput v1, v0, Lio/appmetrica/analytics/impl/v8;->a:I

    new-instance v2, Lio/appmetrica/analytics/impl/s8;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/s8;-><init>()V

    iput-object v2, v0, Lio/appmetrica/analytics/impl/v8;->c:Lio/appmetrica/analytics/impl/s8;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/bl;->a:Lio/appmetrica/analytics/impl/Xi;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/al;->b:Lio/appmetrica/analytics/impl/bj;

    invoke-virtual {v2, v3}, Lio/appmetrica/analytics/impl/Xi;->a(Lio/appmetrica/analytics/impl/bj;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v2

    iget-object v3, v0, Lio/appmetrica/analytics/impl/v8;->c:Lio/appmetrica/analytics/impl/s8;

    iget-object v4, v2, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v4, Lio/appmetrica/analytics/impl/r8;

    iput-object v4, v3, Lio/appmetrica/analytics/impl/s8;->b:Lio/appmetrica/analytics/impl/r8;

    iget-object v3, p0, Lio/appmetrica/analytics/impl/bl;->b:Lio/appmetrica/analytics/impl/Ff;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/al;->a:Lio/appmetrica/analytics/impl/Gf;

    invoke-virtual {v3, p1}, Lio/appmetrica/analytics/impl/Ff;->a(Lio/appmetrica/analytics/impl/Gf;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object p1

    iget-object v3, v0, Lio/appmetrica/analytics/impl/v8;->c:Lio/appmetrica/analytics/impl/s8;

    iget-object v4, p1, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v4, Lio/appmetrica/analytics/impl/o8;

    iput-object v4, v3, Lio/appmetrica/analytics/impl/s8;->a:Lio/appmetrica/analytics/impl/o8;

    new-array v1, v1, [Lio/appmetrica/analytics/impl/c3;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    const/4 v2, 0x1

    aput-object p1, v1, v2

    new-instance p1, Lio/appmetrica/analytics/impl/b3;

    invoke-static {v1}, Lio/appmetrica/analytics/impl/b3;->b([Lio/appmetrica/analytics/impl/c3;)I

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

    check-cast p1, Lio/appmetrica/analytics/impl/al;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/bl;->a(Lio/appmetrica/analytics/impl/al;)Ljava/util/List;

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
