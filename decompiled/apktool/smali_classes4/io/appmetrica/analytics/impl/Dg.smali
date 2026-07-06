.class public final Lio/appmetrica/analytics/impl/Dg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/appmetrica/analytics/coreapi/internal/data/ProtobufConverter;


# instance fields
.field public final a:Lio/appmetrica/analytics/impl/En;

.field public final b:Lio/appmetrica/analytics/impl/W;

.field public final c:Lio/appmetrica/analytics/impl/i6;

.field public final d:Lio/appmetrica/analytics/impl/Al;

.field public final e:Lio/appmetrica/analytics/impl/He;

.field public final f:Lio/appmetrica/analytics/impl/Ie;


# direct methods
.method public constructor <init>()V
    .locals 7

    new-instance v1, Lio/appmetrica/analytics/impl/En;

    invoke-direct {v1}, Lio/appmetrica/analytics/impl/En;-><init>()V

    new-instance v2, Lio/appmetrica/analytics/impl/W;

    new-instance v0, Lio/appmetrica/analytics/impl/wn;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/wn;-><init>()V

    invoke-direct {v2, v0}, Lio/appmetrica/analytics/impl/W;-><init>(Lio/appmetrica/analytics/impl/wn;)V

    new-instance v3, Lio/appmetrica/analytics/impl/i6;

    invoke-direct {v3}, Lio/appmetrica/analytics/impl/i6;-><init>()V

    new-instance v4, Lio/appmetrica/analytics/impl/Al;

    invoke-direct {v4}, Lio/appmetrica/analytics/impl/Al;-><init>()V

    new-instance v5, Lio/appmetrica/analytics/impl/He;

    invoke-direct {v5}, Lio/appmetrica/analytics/impl/He;-><init>()V

    new-instance v6, Lio/appmetrica/analytics/impl/Ie;

    invoke-direct {v6}, Lio/appmetrica/analytics/impl/Ie;-><init>()V

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lio/appmetrica/analytics/impl/Dg;-><init>(Lio/appmetrica/analytics/impl/En;Lio/appmetrica/analytics/impl/W;Lio/appmetrica/analytics/impl/i6;Lio/appmetrica/analytics/impl/Al;Lio/appmetrica/analytics/impl/He;Lio/appmetrica/analytics/impl/Ie;)V

    return-void
.end method

.method public constructor <init>(Lio/appmetrica/analytics/impl/En;Lio/appmetrica/analytics/impl/W;Lio/appmetrica/analytics/impl/i6;Lio/appmetrica/analytics/impl/Al;Lio/appmetrica/analytics/impl/He;Lio/appmetrica/analytics/impl/Ie;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/appmetrica/analytics/impl/Dg;->a:Lio/appmetrica/analytics/impl/En;

    iput-object p2, p0, Lio/appmetrica/analytics/impl/Dg;->b:Lio/appmetrica/analytics/impl/W;

    iput-object p3, p0, Lio/appmetrica/analytics/impl/Dg;->c:Lio/appmetrica/analytics/impl/i6;

    iput-object p4, p0, Lio/appmetrica/analytics/impl/Dg;->d:Lio/appmetrica/analytics/impl/Al;

    iput-object p5, p0, Lio/appmetrica/analytics/impl/Dg;->e:Lio/appmetrica/analytics/impl/He;

    iput-object p6, p0, Lio/appmetrica/analytics/impl/Dg;->f:Lio/appmetrica/analytics/impl/Ie;

    return-void
.end method


# virtual methods
.method public final a(Lio/appmetrica/analytics/impl/Y5;)Lio/appmetrica/analytics/impl/Cg;
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method

.method public final a(Lio/appmetrica/analytics/impl/Cg;)Lio/appmetrica/analytics/impl/Y5;
    .locals 3

    .prologue
    new-instance v0, Lio/appmetrica/analytics/impl/Y5;

    invoke-direct {v0}, Lio/appmetrica/analytics/impl/Y5;-><init>()V

    iget-object v1, p1, Lio/appmetrica/analytics/impl/Cg;->a:Ljava/lang/String;

    iget-object v2, v0, Lio/appmetrica/analytics/impl/Y5;->f:Ljava/lang/String;

    invoke-static {v1, v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Lio/appmetrica/analytics/coreutils/internal/StringUtils;->correctIllFormedString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/Y5;->f:Ljava/lang/String;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/Cg;->b:Lio/appmetrica/analytics/impl/Pn;

    if-eqz p1, :cond_5

    iget-object v1, p1, Lio/appmetrica/analytics/impl/Pn;->a:Lio/appmetrica/analytics/impl/Fn;

    if-eqz v1, :cond_0

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Dg;->a:Lio/appmetrica/analytics/impl/En;

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/En;->a(Lio/appmetrica/analytics/impl/Fn;)Lio/appmetrica/analytics/impl/c6;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/Y5;->a:Lio/appmetrica/analytics/impl/c6;

    :cond_0
    iget-object v1, p1, Lio/appmetrica/analytics/impl/Pn;->b:Lio/appmetrica/analytics/impl/V;

    if-eqz v1, :cond_1

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Dg;->b:Lio/appmetrica/analytics/impl/W;

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/W;->a(Lio/appmetrica/analytics/impl/V;)Lio/appmetrica/analytics/impl/S5;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/Y5;->b:Lio/appmetrica/analytics/impl/S5;

    :cond_1
    iget-object v1, p1, Lio/appmetrica/analytics/impl/Pn;->c:Ljava/util/List;

    if-eqz v1, :cond_2

    iget-object v2, p0, Lio/appmetrica/analytics/impl/Dg;->d:Lio/appmetrica/analytics/impl/Al;

    invoke-virtual {v2, v1}, Lio/appmetrica/analytics/impl/Al;->a(Ljava/util/List;)[Lio/appmetrica/analytics/impl/a6;

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/Y5;->e:[Lio/appmetrica/analytics/impl/a6;

    :cond_2
    iget-object v1, p1, Lio/appmetrica/analytics/impl/Pn;->g:Ljava/lang/String;

    iget-object v2, v0, Lio/appmetrica/analytics/impl/Y5;->c:Ljava/lang/String;

    invoke-static {v1, v2}, Lio/appmetrica/analytics/coreutils/internal/WrapUtils;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iput-object v1, v0, Lio/appmetrica/analytics/impl/Y5;->c:Ljava/lang/String;

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Dg;->c:Lio/appmetrica/analytics/impl/i6;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/Pn;->h:Ljava/lang/Boolean;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/me;->a(Ljava/lang/Boolean;)I

    move-result v1

    iput v1, v0, Lio/appmetrica/analytics/impl/Y5;->d:I

    iget-object v1, p1, Lio/appmetrica/analytics/impl/Pn;->d:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Dg;->e:Lio/appmetrica/analytics/impl/He;

    iget-object v2, p1, Lio/appmetrica/analytics/impl/Pn;->d:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lio/appmetrica/analytics/impl/He;->a(Ljava/lang/String;)[B

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/Y5;->i:[B

    :cond_3
    iget-object v1, p1, Lio/appmetrica/analytics/impl/Pn;->e:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_4

    iget-object v1, p1, Lio/appmetrica/analytics/impl/Pn;->e:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    move-result-object v1

    iput-object v1, v0, Lio/appmetrica/analytics/impl/Y5;->j:[B

    :cond_4
    iget-object v1, p1, Lio/appmetrica/analytics/impl/Pn;->f:Ljava/util/Map;

    invoke-static {v1}, Lio/appmetrica/analytics/impl/ko;->a(Ljava/util/Map;)Z

    move-result v1

    if-nez v1, :cond_5

    iget-object v1, p0, Lio/appmetrica/analytics/impl/Dg;->f:Lio/appmetrica/analytics/impl/Ie;

    iget-object p1, p1, Lio/appmetrica/analytics/impl/Pn;->f:Ljava/util/Map;

    invoke-virtual {v1, p1}, Lio/appmetrica/analytics/impl/Ie;->a(Ljava/util/Map;)[Lio/appmetrica/analytics/impl/U5;

    move-result-object p1

    iput-object p1, v0, Lio/appmetrica/analytics/impl/Y5;->k:[Lio/appmetrica/analytics/impl/U5;

    :cond_5
    return-object v0
.end method

.method public final bridge synthetic fromModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/Cg;

    invoke-virtual {p0, p1}, Lio/appmetrica/analytics/impl/Dg;->a(Lio/appmetrica/analytics/impl/Cg;)Lio/appmetrica/analytics/impl/Y5;

    move-result-object p1

    return-object p1
.end method

.method public final toModel(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lio/appmetrica/analytics/impl/Y5;

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method
