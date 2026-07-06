.class public final Lio/appmetrica/analytics/impl/fg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/Converter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/Xi;

.field public final b:Lio/appmetrica/analytics/impl/ta;

.field public final c:Lio/appmetrica/analytics/impl/ta;


# direct methods
.method public constructor <init>()V
    .locals 4

    new-instance v0, Lio/appmetrica/analytics/impl/Xi;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Xi;-><init>()V

    new-instance v1, Lio/appmetrica/analytics/impl/ta;

    const/16 v2, 0x64

    invoke-direct {v1, v2}, Lio/appmetrica/analytics/impl/ta;-><init>(I)V

    new-instance v2, Lio/appmetrica/analytics/impl/ta;

    const/16 v3, 0x800

    invoke-direct {v2, v3}, Lio/appmetrica/analytics/impl/ta;-><init>(I)V

    invoke-direct {p0, v0, v1, v2}, Lio/appmetrica/analytics/impl/fg;-><init>(Lio/appmetrica/analytics/impl/Xi;Lio/appmetrica/analytics/impl/ta;Lio/appmetrica/analytics/impl/ta;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/Xi;Lio/appmetrica/analytics/impl/ta;Lio/appmetrica/analytics/impl/ta;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/fg;->a:Lio/appmetrica/analytics/impl/Xi;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/fg;->b:Lio/appmetrica/analytics/impl/ta;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/fg;->c:Lio/appmetrica/analytics/impl/ta;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/wg;)Lio/appmetrica/analytics/impl/Ci;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/wg;",
            ")",
            "Lio/appmetrica/analytics/impl/Ci;"
        }
    .end annotation

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/q8;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/q8;-><init>()V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/fg;->b:Lio/appmetrica/analytics/impl/ta;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/wg;->a:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/ta;->a(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Ln;

    move-result-object v1

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Ln;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->getUTF8Bytes(Ljava/lang/String;)[B

    move-result-object v2

    iput-object v2, v0, Lio/appmetrica/analytics/impl/q8;->a:[B

    iget-object v2, p0, Lio/appmetrica/analytics/impl/fg;->c:Lio/appmetrica/analytics/impl/ta;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/wg;->b:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lio/appmetrica/analytics/impl/ta;->a(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Ln;

    move-result-object v2

    iget-object v3, v2, Lio/appmetrica/analytics/impl/Ln;->a:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->getUTF8Bytes(Ljava/lang/String;)[B

    move-result-object v3

    iput-object v3, v0, Lio/appmetrica/analytics/impl/q8;->b:[B

    iget-object p1, p1, Lio/appmetrica/analytics/impl/wg;->c:Lio/appmetrica/analytics/impl/bj;

    if-eqz p1, :cond_0

    iget-object v3, p0, Lio/appmetrica/analytics/impl/fg;->a:Lio/appmetrica/analytics/impl/Xi;

    invoke-virtual {v3, p1}, Lio/appmetrica/analytics/impl/Xi;->a(Lio/appmetrica/analytics/impl/bj;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object p1

    iget-object v3, p1, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v3, Lio/appmetrica/analytics/impl/r8;

    iput-object v3, v0, Lio/appmetrica/analytics/impl/q8;->c:Lio/appmetrica/analytics/impl/r8;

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

.method public final a(Lio/appmetrica/analytics/impl/Ci;)Lio/appmetrica/analytics/impl/wg;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/Ci;",
            ")",
            "Lio/appmetrica/analytics/impl/wg;"
        }
    .end annotation

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/wg;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/fg;->a(Lio/appmetrica/analytics/impl/wg;)Lio/appmetrica/analytics/impl/Ci;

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
