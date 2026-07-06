.class final Lp2/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/s0;


# instance fields
.field private final a:Lv1/s0;

.field private final b:Lp2/s$a;

.field private final c:Lp2/d;

.field private final d:Ly0/b0;

.field private e:I

.field private f:I

.field private g:[B

.field private h:Lp2/s;

.field private i:Landroidx/media3/common/a;


# direct methods
.method public constructor <init>(Lv1/s0;Lp2/s$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp2/w;->a:Lv1/s0;

    iput-object p2, p0, Lp2/w;->b:Lp2/s$a;

    new-instance p1, Lp2/d;

    invoke-direct {p1}, Lp2/d;-><init>()V

    iput-object p1, p0, Lp2/w;->c:Lp2/d;

    const/4 p1, 0x0

    iput p1, p0, Lp2/w;->e:I

    iput p1, p0, Lp2/w;->f:I

    sget-object p1, Ly0/n0;->f:[B

    iput-object p1, p0, Lp2/w;->g:[B

    new-instance p1, Ly0/b0;

    invoke-direct {p1}, Ly0/b0;-><init>()V

    iput-object p1, p0, Lp2/w;->d:Ly0/b0;

    return-void
.end method

.method public static synthetic g(Lp2/w;JILp2/e;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lp2/w;->i(JILp2/e;)V

    return-void
.end method

.method private h(I)V
    .locals 4

    .prologue
    iget-object v0, p0, Lp2/w;->g:[B

    array-length v0, v0

    iget v1, p0, Lp2/w;->f:I

    sub-int/2addr v0, v1

    if-lt v0, p1, :cond_0

    return-void

    :cond_0
    iget v0, p0, Lp2/w;->e:I

    sub-int/2addr v1, v0

    mul-int/lit8 v0, v1, 0x2

    add-int/2addr p1, v1

    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    iget-object v0, p0, Lp2/w;->g:[B

    array-length v2, v0

    if-gt p1, v2, :cond_1

    move-object p1, v0

    goto :goto_0

    :cond_1
    new-array p1, p1, [B

    :goto_0
    iget v2, p0, Lp2/w;->e:I

    const/4 v3, 0x0

    invoke-static {v0, v2, p1, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput v3, p0, Lp2/w;->e:I

    iput v1, p0, Lp2/w;->f:I

    iput-object p1, p0, Lp2/w;->g:[B

    return-void
.end method

.method private synthetic i(JILp2/e;)V
    .locals 0

    invoke-direct {p0, p4, p1, p2, p3}, Lp2/w;->j(Lp2/e;JI)V

    return-void
.end method

.method private j(Lp2/e;JI)V
    .locals 8

    .prologue
    iget-object v0, p0, Lp2/w;->i:Landroidx/media3/common/a;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lp2/w;->c:Lp2/d;

    iget-object v1, p1, Lp2/e;->a:Lcom/google/common/collect/ImmutableList;

    iget-wide v2, p1, Lp2/e;->c:J

    invoke-virtual {v0, v1, v2, v3}, Lp2/d;->a(Ljava/util/List;J)[B

    move-result-object v0

    iget-object v1, p0, Lp2/w;->d:Ly0/b0;

    invoke-virtual {v1, v0}, Ly0/b0;->R([B)V

    iget-object v1, p0, Lp2/w;->a:Lv1/s0;

    iget-object v2, p0, Lp2/w;->d:Ly0/b0;

    array-length v3, v0

    invoke-interface {v1, v2, v3}, Lv1/s0;->e(Ly0/b0;I)V

    iget-wide v1, p1, Lp2/e;->b:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, v1, v3

    const-wide v3, 0x7fffffffffffffffL

    if-nez p1, :cond_1

    iget-object p1, p0, Lp2/w;->i:Landroidx/media3/common/a;

    iget-wide v1, p1, Landroidx/media3/common/a;->s:J

    cmp-long p1, v1, v3

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ly0/a;->g(Z)V

    :goto_1
    move-wide v2, p2

    goto :goto_2

    :cond_1
    iget-object p1, p0, Lp2/w;->i:Landroidx/media3/common/a;

    iget-wide v5, p1, Landroidx/media3/common/a;->s:J

    cmp-long p1, v5, v3

    if-nez p1, :cond_2

    add-long/2addr p2, v1

    goto :goto_1

    :cond_2
    add-long p2, v1, v5

    goto :goto_1

    :goto_2
    iget-object v1, p0, Lp2/w;->a:Lv1/s0;

    array-length v5, v0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move v4, p4

    invoke-interface/range {v1 .. v7}, Lv1/s0;->a(JIIILv1/s0$a;)V

    return-void
.end method


# virtual methods
.method public a(JIIILv1/s0$a;)V
    .locals 8

    .prologue
    iget-object v0, p0, Lp2/w;->h:Lp2/s;

    if-nez v0, :cond_0

    iget-object v1, p0, Lp2/w;->a:Lv1/s0;

    move-wide v2, p1

    move v4, p3

    move v5, p4

    move v6, p5

    move-object v7, p6

    invoke-interface/range {v1 .. v7}, Lv1/s0;->a(JIIILv1/s0$a;)V

    return-void

    :cond_0
    const/4 v0, 0x0

    if-nez p6, :cond_1

    const/4 p6, 0x1

    goto :goto_0

    :cond_1
    move p6, v0

    :goto_0
    const-string v1, "DRM on subtitles is not supported"

    invoke-static {p6, v1}, Ly0/a;->b(ZLjava/lang/Object;)V

    iget p6, p0, Lp2/w;->f:I

    sub-int/2addr p6, p5

    sub-int/2addr p6, p4

    iget-object v1, p0, Lp2/w;->h:Lp2/s;

    iget-object v2, p0, Lp2/w;->g:[B

    invoke-static {}, Lp2/s$b;->b()Lp2/s$b;

    move-result-object v5

    new-instance v6, Lp2/v;

    invoke-direct {v6, p0, p1, p2, p3}, Lp2/v;-><init>(Lp2/w;JI)V

    move v3, p6

    move v4, p4

    invoke-interface/range {v1 .. v6}, Lp2/s;->a([BIILp2/s$b;Ly0/h;)V

    add-int/2addr p6, p4

    iput p6, p0, Lp2/w;->e:I

    iget p1, p0, Lp2/w;->f:I

    if-ne p6, p1, :cond_2

    iput v0, p0, Lp2/w;->e:I

    iput v0, p0, Lp2/w;->f:I

    :cond_2
    return-void
.end method

.method public b(Landroidx/media3/common/a;)V
    .locals 4

    .prologue
    iget-object v0, p1, Landroidx/media3/common/a;->n:Ljava/lang/String;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, Landroidx/media3/common/a;->n:Ljava/lang/String;

    invoke-static {v0}, Lv0/u;->i(Ljava/lang/String;)I

    move-result v0

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->a(Z)V

    iget-object v0, p0, Lp2/w;->i:Landroidx/media3/common/a;

    invoke-virtual {p1, v0}, Landroidx/media3/common/a;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    iput-object p1, p0, Lp2/w;->i:Landroidx/media3/common/a;

    iget-object v0, p0, Lp2/w;->b:Lp2/s$a;

    invoke-interface {v0, p1}, Lp2/s$a;->a(Landroidx/media3/common/a;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lp2/w;->b:Lp2/s$a;

    invoke-interface {v0, p1}, Lp2/s$a;->c(Landroidx/media3/common/a;)Lp2/s;

    move-result-object v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    iput-object v0, p0, Lp2/w;->h:Lp2/s;

    :cond_2
    iget-object v0, p0, Lp2/w;->h:Lp2/s;

    if-nez v0, :cond_3

    iget-object v0, p0, Lp2/w;->a:Lv1/s0;

    invoke-interface {v0, p1}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    goto :goto_2

    :cond_3
    iget-object v0, p0, Lp2/w;->a:Lv1/s0;

    invoke-virtual {p1}, Landroidx/media3/common/a;->a()Landroidx/media3/common/a$b;

    move-result-object v1

    const-string v2, "application/x-media3-cues"

    invoke-virtual {v1, v2}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v1

    iget-object v2, p1, Landroidx/media3/common/a;->n:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroidx/media3/common/a$b;->O(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v1

    const-wide v2, 0x7fffffffffffffffL

    invoke-virtual {v1, v2, v3}, Landroidx/media3/common/a$b;->s0(J)Landroidx/media3/common/a$b;

    move-result-object v1

    iget-object v2, p0, Lp2/w;->b:Lp2/s$a;

    invoke-interface {v2, p1}, Lp2/s$a;->b(Landroidx/media3/common/a;)I

    move-result p1

    invoke-virtual {v1, p1}, Landroidx/media3/common/a$b;->S(I)Landroidx/media3/common/a$b;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object p1

    invoke-interface {v0, p1}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    :goto_2
    return-void
.end method

.method public c(Ly0/b0;II)V
    .locals 1

    .prologue
    iget-object v0, p0, Lp2/w;->h:Lp2/s;

    if-nez v0, :cond_0

    iget-object v0, p0, Lp2/w;->a:Lv1/s0;

    invoke-interface {v0, p1, p2, p3}, Lv1/s0;->c(Ly0/b0;II)V

    return-void

    :cond_0
    invoke-direct {p0, p2}, Lp2/w;->h(I)V

    iget-object p3, p0, Lp2/w;->g:[B

    iget v0, p0, Lp2/w;->f:I

    invoke-virtual {p1, p3, v0, p2}, Ly0/b0;->l([BII)V

    iget p1, p0, Lp2/w;->f:I

    add-int/2addr p1, p2

    iput p1, p0, Lp2/w;->f:I

    return-void
.end method

.method public synthetic d(Lv0/i;IZ)I
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lv1/r0;->a(Lv1/s0;Lv0/i;IZ)I

    move-result p1

    return p1
.end method

.method public synthetic e(Ly0/b0;I)V
    .locals 0

    invoke-static {p0, p1, p2}, Lv1/r0;->b(Lv1/s0;Ly0/b0;I)V

    return-void
.end method

.method public f(Lv0/i;IZI)I
    .locals 1

    .prologue
    iget-object v0, p0, Lp2/w;->h:Lp2/s;

    if-nez v0, :cond_0

    iget-object v0, p0, Lp2/w;->a:Lv1/s0;

    invoke-interface {v0, p1, p2, p3, p4}, Lv1/s0;->f(Lv0/i;IZI)I

    move-result p1

    return p1

    :cond_0
    invoke-direct {p0, p2}, Lp2/w;->h(I)V

    iget-object p4, p0, Lp2/w;->g:[B

    iget v0, p0, Lp2/w;->f:I

    invoke-interface {p1, p4, v0, p2}, Lv0/i;->read([BII)I

    move-result p1

    const/4 p2, -0x1

    if-ne p1, p2, :cond_2

    if-eqz p3, :cond_1

    return p2

    :cond_1
    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1

    :cond_2
    iget p2, p0, Lp2/w;->f:I

    add-int/2addr p2, p1

    iput p2, p0, Lp2/w;->f:I

    return p1
.end method

.method public k()V
    .locals 1

    .prologue
    iget-object v0, p0, Lp2/w;->h:Lp2/s;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lp2/s;->reset()V

    :cond_0
    return-void
.end method
