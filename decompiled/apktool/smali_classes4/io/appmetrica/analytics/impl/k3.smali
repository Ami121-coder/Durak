.class public final Lio/appmetrica/analytics/impl/k3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/Converter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Ff;

.field public final b:Lio/appmetrica/analytics/impl/w7;

.field public final c:Lio/appmetrica/analytics/impl/wf;

.field public final d:Lio/appmetrica/analytics/impl/fg;


# direct methods
.method public constructor <init>()V
    .locals 4

    new-instance v0, Lio/appmetrica/analytics/impl/Ff;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Ff;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/impl/w7;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/w7;-><init>()V

    new-instance v2, Lio/appmetrica/analytics/impl/wf;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/wf;-><init>()V

    new-instance v3, Lio/appmetrica/analytics/impl/fg;

    invoke-direct {v3}, Lio/appmetrica/analytics/impl/fg;-><init>()V

    invoke-direct {p0, v0, v1, v2, v3}, Lio/appmetrica/analytics/impl/k3;-><init>(Lio/appmetrica/analytics/impl/Ff;Lio/appmetrica/analytics/impl/w7;Lio/appmetrica/analytics/impl/wf;Lio/appmetrica/analytics/impl/fg;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Ff;Lio/appmetrica/analytics/impl/w7;Lio/appmetrica/analytics/impl/wf;Lio/appmetrica/analytics/impl/fg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/k3;->a:Lio/appmetrica/analytics/impl/Ff;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/k3;->b:Lio/appmetrica/analytics/impl/w7;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/k3;->c:Lio/appmetrica/analytics/impl/wf;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/k3;->d:Lio/appmetrica/analytics/impl/fg;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/l3;)Lio/appmetrica/analytics/impl/Ci;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/l3;",
            ")",
            "Lio/appmetrica/analytics/impl/Ci;"
        }
    .end annotation

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/f8;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/f8;-><init>()V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/k3;->a:Lio/appmetrica/analytics/impl/Ff;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/l3;->a:Lio/appmetrica/analytics/impl/Gf;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/Ff;->a(Lio/appmetrica/analytics/impl/Gf;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v1

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v2, Lio/appmetrica/analytics/impl/o8;

    iput-object v2, v0, Lio/appmetrica/analytics/impl/f8;->a:Lio/appmetrica/analytics/impl/o8;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/k3;->b:Lio/appmetrica/analytics/impl/w7;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/l3;->b:Ljava/math/BigDecimal;

    invoke-virtual {v2, v3}, Lio/appmetrica/analytics/impl/w7;->a(Ljava/math/BigDecimal;)Lio/appmetrica/analytics/impl/h8;

    move-result-object v2

    iput-object v2, v0, Lio/appmetrica/analytics/impl/f8;->c:Lio/appmetrica/analytics/impl/h8;

    iget-object v2, p0, Lio/appmetrica/analytics/impl/k3;->c:Lio/appmetrica/analytics/impl/wf;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/l3;->c:Lio/appmetrica/analytics/impl/yf;

    invoke-virtual {v2, v3}, Lio/appmetrica/analytics/impl/wf;->a(Lio/appmetrica/analytics/impl/yf;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v2

    iget-object v3, v2, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v3, Lio/appmetrica/analytics/impl/n8;

    iput-object v3, v0, Lio/appmetrica/analytics/impl/f8;->d:Lio/appmetrica/analytics/impl/n8;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/l3;->d:Lio/appmetrica/analytics/impl/wg;

    if-eqz p1, :cond_0

    iget-object v3, p0, Lio/appmetrica/analytics/impl/k3;->d:Lio/appmetrica/analytics/impl/fg;

    invoke-virtual {v3, p1}, Lio/appmetrica/analytics/impl/fg;->a(Lio/appmetrica/analytics/impl/wg;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object p1

    iget-object v3, p1, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v3, Lio/appmetrica/analytics/impl/q8;

    iput-object v3, v0, Lio/appmetrica/analytics/impl/f8;->b:Lio/appmetrica/analytics/impl/q8;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    const/4 v3, 0x3

    new-array v3, v3, [Lio/appmetrica/analytics/impl/c3;

    const/4 v4, 0x0

    aput-object v1, v3, v4

    const/4 v1, 0x1

    aput-object v2, v3, v1

    const/4 v1, 0x2

    aput-object p1, v3, v1

    new-instance p1, Lio/appmetrica/analytics/impl/b3;

    invoke-static {v3}, Lio/appmetrica/analytics/impl/b3;->b([Lio/appmetrica/analytics/impl/c3;)I

    move-result v1

    invoke-direct {p1, v1}, Lio/appmetrica/analytics/impl/b3;-><init>(I)V

    new-instance v1, Lio/appmetrica/analytics/impl/Ci;

    invoke-direct {v1, v0, p1}, Lio/appmetrica/analytics/impl/Ci;-><init>(Ljava/lang/Object;Lio/appmetrica/analytics/impl/c3;)V

    return-object v1
.end method

.method public final a(Lio/appmetrica/analytics/impl/Ci;)Lio/appmetrica/analytics/impl/l3;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/Ci;",
            ")",
            "Lio/appmetrica/analytics/impl/l3;"
        }
    .end annotation

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/l3;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/k3;->a(Lio/appmetrica/analytics/impl/l3;)Lio/appmetrica/analytics/impl/Ci;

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
