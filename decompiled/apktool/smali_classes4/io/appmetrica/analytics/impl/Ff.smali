.class public final Lio/appmetrica/analytics/impl/Ff;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/Converter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/se;

.field public final b:Lio/appmetrica/analytics/impl/wf;

.field public final c:Lio/appmetrica/analytics/impl/m3;

.field public final d:Lio/appmetrica/analytics/impl/Hf;

.field public final e:Lio/appmetrica/analytics/impl/ta;

.field public final f:Lio/appmetrica/analytics/impl/ta;


# direct methods
.method public constructor <init>()V
    .locals 7

    new-instance v1, Lio/appmetrica/analytics/impl/se;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/se;-><init>()V

    new-instance v2, Lio/appmetrica/analytics/impl/wf;

    invoke-direct {v2}, Lio/appmetrica/analytics/impl/wf;-><init>()V

    new-instance v3, Lio/appmetrica/analytics/impl/m3;

    invoke-direct {v3}, Lio/appmetrica/analytics/impl/m3;-><init>()V

    new-instance v4, Lio/appmetrica/analytics/impl/Hf;

    invoke-direct {v4}, Lio/appmetrica/analytics/impl/Hf;-><init>()V

    new-instance v5, Lio/appmetrica/analytics/impl/ta;

    const/16 v0, 0x64

    invoke-direct {v5, v0}, Lio/appmetrica/analytics/impl/ta;-><init>(I)V

    new-instance v6, Lio/appmetrica/analytics/impl/ta;

    const/16 v0, 0x3e8

    invoke-direct {v6, v0}, Lio/appmetrica/analytics/impl/ta;-><init>(I)V

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lio/appmetrica/analytics/impl/Ff;-><init>(Lio/appmetrica/analytics/impl/se;Lio/appmetrica/analytics/impl/wf;Lio/appmetrica/analytics/impl/m3;Lio/appmetrica/analytics/impl/Hf;Lio/appmetrica/analytics/impl/ta;Lio/appmetrica/analytics/impl/ta;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/se;Lio/appmetrica/analytics/impl/wf;Lio/appmetrica/analytics/impl/m3;Lio/appmetrica/analytics/impl/Hf;Lio/appmetrica/analytics/impl/ta;Lio/appmetrica/analytics/impl/ta;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Ff;->a:Lio/appmetrica/analytics/impl/se;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Ff;->b:Lio/appmetrica/analytics/impl/wf;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Ff;->c:Lio/appmetrica/analytics/impl/m3;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/Ff;->d:Lio/appmetrica/analytics/impl/Hf;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/Ff;->e:Lio/appmetrica/analytics/impl/ta;

    iput-object p6, p0, Lio/appmetrica/analytics/impl/Ff;->f:Lio/appmetrica/analytics/impl/ta;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/Gf;)Lio/appmetrica/analytics/impl/Ci;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/Gf;",
            ")",
            "Lio/appmetrica/analytics/impl/Ci;"
        }
    .end annotation

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/o8;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/o8;-><init>()V

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Ff;->e:Lio/appmetrica/analytics/impl/ta;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/Gf;->a:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/ta;->a(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Ln;

    move-result-object v1

    iget-object v2, v1, Lio/appmetrica/analytics/impl/Ln;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->getUTF8Bytes(Ljava/lang/String;)[B

    move-result-object v2

    iput-object v2, v0, Lio/appmetrica/analytics/impl/o8;->a:[B

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Ff;->f:Lio/appmetrica/analytics/impl/ta;

    iget-object v3, p1, Lio/appmetrica/analytics/impl/Gf;->b:Ljava/lang/String;

    invoke-virtual {v2, v3}, Lio/appmetrica/analytics/impl/ta;->a(Ljava/lang/String;)Lio/appmetrica/analytics/impl/Ln;

    move-result-object v2

    iget-object v3, v2, Lio/appmetrica/analytics/impl/Ln;->a:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->getUTF8Bytes(Ljava/lang/String;)[B

    move-result-object v3

    iput-object v3, v0, Lio/appmetrica/analytics/impl/o8;->b:[B

    iget-object v3, p1, Lio/appmetrica/analytics/impl/Gf;->c:Ljava/util/List;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    iget-object v5, p0, Lio/appmetrica/analytics/impl/Ff;->c:Lio/appmetrica/analytics/impl/m3;

    invoke-virtual {v5, v3}, Lio/appmetrica/analytics/impl/m3;->a(Ljava/util/List;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v3

    iget-object v5, v3, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v5, Lio/appmetrica/analytics/impl/g8;

    iput-object v5, v0, Lio/appmetrica/analytics/impl/o8;->c:Lio/appmetrica/analytics/impl/g8;

    goto :goto_0

    :cond_0
    move-object v3, v4

    :goto_0
    iget-object v5, p1, Lio/appmetrica/analytics/impl/Gf;->d:Ljava/util/Map;

    if-eqz v5, :cond_1

    iget-object v6, p0, Lio/appmetrica/analytics/impl/Ff;->a:Lio/appmetrica/analytics/impl/se;

    invoke-virtual {v6, v5}, Lio/appmetrica/analytics/impl/se;->a(Ljava/util/Map;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v5

    iget-object v6, v5, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v6, Lio/appmetrica/analytics/impl/m8;

    iput-object v6, v0, Lio/appmetrica/analytics/impl/o8;->d:Lio/appmetrica/analytics/impl/m8;

    goto :goto_1

    :cond_1
    move-object v5, v4

    :goto_1
    iget-object v6, p1, Lio/appmetrica/analytics/impl/Gf;->e:Lio/appmetrica/analytics/impl/yf;

    if-eqz v6, :cond_2

    iget-object v7, p0, Lio/appmetrica/analytics/impl/Ff;->b:Lio/appmetrica/analytics/impl/wf;

    invoke-virtual {v7, v6}, Lio/appmetrica/analytics/impl/wf;->a(Lio/appmetrica/analytics/impl/yf;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v6

    iget-object v7, v6, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v7, Lio/appmetrica/analytics/impl/n8;

    iput-object v7, v0, Lio/appmetrica/analytics/impl/o8;->e:Lio/appmetrica/analytics/impl/n8;

    goto :goto_2

    :cond_2
    move-object v6, v4

    :goto_2
    iget-object v7, p1, Lio/appmetrica/analytics/impl/Gf;->f:Lio/appmetrica/analytics/impl/yf;

    if-eqz v7, :cond_3

    iget-object v8, p0, Lio/appmetrica/analytics/impl/Ff;->b:Lio/appmetrica/analytics/impl/wf;

    invoke-virtual {v8, v7}, Lio/appmetrica/analytics/impl/wf;->a(Lio/appmetrica/analytics/impl/yf;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v7

    iget-object v8, v7, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast v8, Lio/appmetrica/analytics/impl/n8;

    iput-object v8, v0, Lio/appmetrica/analytics/impl/o8;->f:Lio/appmetrica/analytics/impl/n8;

    goto :goto_3

    :cond_3
    move-object v7, v4

    :goto_3
    iget-object p1, p1, Lio/appmetrica/analytics/impl/Gf;->g:Ljava/util/List;

    if-eqz p1, :cond_4

    iget-object v4, p0, Lio/appmetrica/analytics/impl/Ff;->d:Lio/appmetrica/analytics/impl/Hf;

    invoke-virtual {v4, p1}, Lio/appmetrica/analytics/impl/Hf;->a(Ljava/util/List;)Lio/appmetrica/analytics/impl/Ci;

    move-result-object v4

    iget-object p1, v4, Lio/appmetrica/analytics/impl/Ci;->a:Ljava/lang/Object;

    check-cast p1, [Lio/appmetrica/analytics/impl/p8;

    iput-object p1, v0, Lio/appmetrica/analytics/impl/o8;->g:[Lio/appmetrica/analytics/impl/p8;

    :cond_4
    const/4 p1, 0x7

    new-array p1, p1, [Lio/appmetrica/analytics/impl/c3;

    const/4 v8, 0x0

    aput-object v1, p1, v8

    const/4 v1, 0x1

    aput-object v2, p1, v1

    const/4 v1, 0x2

    aput-object v3, p1, v1

    const/4 v1, 0x3

    aput-object v5, p1, v1

    const/4 v1, 0x4

    aput-object v6, p1, v1

    const/4 v1, 0x5

    aput-object v7, p1, v1

    const/4 v1, 0x6

    aput-object v4, p1, v1

    new-instance v1, Lio/appmetrica/analytics/impl/b3;

    invoke-static {p1}, Lio/appmetrica/analytics/impl/b3;->b([Lio/appmetrica/analytics/impl/c3;)I

    move-result p1

    invoke-direct {v1, p1}, Lio/appmetrica/analytics/impl/b3;-><init>(I)V

    new-instance p1, Lio/appmetrica/analytics/impl/Ci;

    invoke-direct {p1, v0, v1}, Lio/appmetrica/analytics/impl/Ci;-><init>(Ljava/lang/Object;Lio/appmetrica/analytics/impl/c3;)V

    return-object p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/Ci;)Lio/appmetrica/analytics/impl/Gf;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/appmetrica/analytics/impl/Ci;",
            ")",
            "Lio/appmetrica/analytics/impl/Gf;"
        }
    .end annotation

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/Gf;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Ff;->a(Lio/appmetrica/analytics/impl/Gf;)Lio/appmetrica/analytics/impl/Ci;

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
