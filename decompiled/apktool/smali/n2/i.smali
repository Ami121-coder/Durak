.class abstract Ln2/i;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln2/i$b;,
        Ln2/i$c;
    }
.end annotation


# instance fields
.field private final a:Ln2/e;

.field private b:Lv1/s0;

.field private c:Lv1/t;

.field private d:Ln2/g;

.field private e:J

.field private f:J

.field private g:J

.field private h:I

.field private i:I

.field private j:Ln2/i$b;

.field private k:J

.field private l:Z

.field private m:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ln2/e;

    invoke-direct {v0}, Ln2/e;-><init>()V

    iput-object v0, p0, Ln2/i;->a:Ln2/e;

    new-instance v0, Ln2/i$b;

    invoke-direct {v0}, Ln2/i$b;-><init>()V

    iput-object v0, p0, Ln2/i;->j:Ln2/i$b;

    return-void
.end method

.method private a()V
    .locals 1

    iget-object v0, p0, Ln2/i;->b:Lv1/s0;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Ln2/i;->c:Lv1/t;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private h(Lv1/s;)Z
    .locals 4

    .prologue
    :goto_0
    iget-object v0, p0, Ln2/i;->a:Ln2/e;

    invoke-virtual {v0, p1}, Ln2/e;->d(Lv1/s;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x3

    iput p1, p0, Ln2/i;->h:I

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-interface {p1}, Lv1/s;->getPosition()J

    move-result-wide v0

    iget-wide v2, p0, Ln2/i;->f:J

    sub-long/2addr v0, v2

    iput-wide v0, p0, Ln2/i;->k:J

    iget-object v0, p0, Ln2/i;->a:Ln2/e;

    invoke-virtual {v0}, Ln2/e;->c()Ly0/b0;

    move-result-object v0

    iget-wide v1, p0, Ln2/i;->f:J

    iget-object v3, p0, Ln2/i;->j:Ln2/i$b;

    invoke-virtual {p0, v0, v1, v2, v3}, Ln2/i;->i(Ly0/b0;JLn2/i$b;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Lv1/s;->getPosition()J

    move-result-wide v0

    iput-wide v0, p0, Ln2/i;->f:J

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    return p1
.end method

.method private j(Lv1/s;)I
    .locals 13

    .prologue
    invoke-direct {p0, p1}, Ln2/i;->h(Lv1/s;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, -0x1

    return v0

    :cond_0
    iget-object v0, p0, Ln2/i;->j:Ln2/i$b;

    iget-object v0, v0, Ln2/i$b;->a:Landroidx/media3/common/a;

    iget v1, v0, Landroidx/media3/common/a;->C:I

    iput v1, p0, Ln2/i;->i:I

    iget-boolean v1, p0, Ln2/i;->m:Z

    const/4 v2, 0x1

    if-nez v1, :cond_1

    iget-object v1, p0, Ln2/i;->b:Lv1/s0;

    invoke-interface {v1, v0}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    iput-boolean v2, p0, Ln2/i;->m:Z

    :cond_1
    iget-object v0, p0, Ln2/i;->j:Ln2/i$b;

    iget-object v0, v0, Ln2/i$b;->b:Ln2/g;

    const/4 v11, 0x0

    if-eqz v0, :cond_2

    iput-object v0, p0, Ln2/i;->d:Ln2/g;

    goto :goto_1

    :cond_2
    invoke-interface {p1}, Lv1/s;->getLength()J

    move-result-wide v0

    const-wide/16 v3, -0x1

    cmp-long v0, v0, v3

    if-nez v0, :cond_3

    new-instance v0, Ln2/i$c;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ln2/i$c;-><init>(Ln2/i$a;)V

    iput-object v0, p0, Ln2/i;->d:Ln2/g;

    goto :goto_1

    :cond_3
    iget-object v0, p0, Ln2/i;->a:Ln2/e;

    invoke-virtual {v0}, Ln2/e;->b()Ln2/f;

    move-result-object v0

    iget v1, v0, Ln2/f;->b:I

    and-int/lit8 v1, v1, 0x4

    if-eqz v1, :cond_4

    move v10, v2

    goto :goto_0

    :cond_4
    move v10, v11

    :goto_0
    new-instance v12, Ln2/a;

    iget-wide v2, p0, Ln2/i;->f:J

    invoke-interface {p1}, Lv1/s;->getLength()J

    move-result-wide v4

    iget v1, v0, Ln2/f;->h:I

    iget v6, v0, Ln2/f;->i:I

    add-int/2addr v1, v6

    int-to-long v6, v1

    iget-wide v8, v0, Ln2/f;->c:J

    move-object v0, v12

    move-object v1, p0

    invoke-direct/range {v0 .. v10}, Ln2/a;-><init>(Ln2/i;JJJJZ)V

    iput-object v12, p0, Ln2/i;->d:Ln2/g;

    :goto_1
    const/4 v0, 0x2

    iput v0, p0, Ln2/i;->h:I

    iget-object v0, p0, Ln2/i;->a:Ln2/e;

    invoke-virtual {v0}, Ln2/e;->f()V

    return v11
.end method

.method private k(Lv1/s;Lv1/l0;)I
    .locals 17

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Ln2/i;->d:Ln2/g;

    invoke-interface {v2, v1}, Ln2/g;->a(Lv1/s;)J

    move-result-wide v2

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    const/4 v7, 0x1

    if-ltz v6, :cond_0

    move-object/from16 v6, p2

    iput-wide v2, v6, Lv1/l0;->a:J

    return v7

    :cond_0
    const-wide/16 v8, -0x1

    cmp-long v6, v2, v8

    if-gez v6, :cond_1

    const-wide/16 v10, 0x2

    add-long/2addr v2, v10

    neg-long v2, v2

    invoke-virtual {v0, v2, v3}, Ln2/i;->e(J)V

    :cond_1
    iget-boolean v2, v0, Ln2/i;->l:Z

    if-nez v2, :cond_2

    iget-object v2, v0, Ln2/i;->d:Ln2/g;

    invoke-interface {v2}, Ln2/g;->b()Lv1/m0;

    move-result-object v2

    invoke-static {v2}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lv1/m0;

    iget-object v3, v0, Ln2/i;->c:Lv1/t;

    invoke-interface {v3, v2}, Lv1/t;->e(Lv1/m0;)V

    iput-boolean v7, v0, Ln2/i;->l:Z

    :cond_2
    iget-wide v2, v0, Ln2/i;->k:J

    cmp-long v2, v2, v4

    if-gtz v2, :cond_4

    iget-object v2, v0, Ln2/i;->a:Ln2/e;

    invoke-virtual {v2, v1}, Ln2/e;->d(Lv1/s;)Z

    move-result v1

    if-eqz v1, :cond_3

    goto :goto_0

    :cond_3
    const/4 v1, 0x3

    iput v1, v0, Ln2/i;->h:I

    const/4 v1, -0x1

    return v1

    :cond_4
    :goto_0
    iput-wide v4, v0, Ln2/i;->k:J

    iget-object v1, v0, Ln2/i;->a:Ln2/e;

    invoke-virtual {v1}, Ln2/e;->c()Ly0/b0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ln2/i;->f(Ly0/b0;)J

    move-result-wide v2

    cmp-long v4, v2, v4

    if-ltz v4, :cond_5

    iget-wide v4, v0, Ln2/i;->g:J

    add-long v6, v4, v2

    iget-wide v10, v0, Ln2/i;->e:J

    cmp-long v6, v6, v10

    if-ltz v6, :cond_5

    invoke-virtual {v0, v4, v5}, Ln2/i;->b(J)J

    move-result-wide v11

    iget-object v4, v0, Ln2/i;->b:Lv1/s0;

    invoke-virtual {v1}, Ly0/b0;->g()I

    move-result v5

    invoke-interface {v4, v1, v5}, Lv1/s0;->e(Ly0/b0;I)V

    iget-object v10, v0, Ln2/i;->b:Lv1/s0;

    invoke-virtual {v1}, Ly0/b0;->g()I

    move-result v14

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/4 v13, 0x1

    invoke-interface/range {v10 .. v16}, Lv1/s0;->a(JIIILv1/s0$a;)V

    iput-wide v8, v0, Ln2/i;->e:J

    :cond_5
    iget-wide v4, v0, Ln2/i;->g:J

    add-long/2addr v4, v2

    iput-wide v4, v0, Ln2/i;->g:J

    const/4 v1, 0x0

    return v1
.end method


# virtual methods
.method protected b(J)J
    .locals 2

    const-wide/32 v0, 0xf4240

    mul-long/2addr p1, v0

    iget v0, p0, Ln2/i;->i:I

    int-to-long v0, v0

    div-long/2addr p1, v0

    return-wide p1
.end method

.method protected c(J)J
    .locals 2

    iget v0, p0, Ln2/i;->i:I

    int-to-long v0, v0

    mul-long/2addr v0, p1

    const-wide/32 p1, 0xf4240

    div-long/2addr v0, p1

    return-wide v0
.end method

.method d(Lv1/t;Lv1/s0;)V
    .locals 0

    iput-object p1, p0, Ln2/i;->c:Lv1/t;

    iput-object p2, p0, Ln2/i;->b:Lv1/s0;

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Ln2/i;->l(Z)V

    return-void
.end method

.method protected e(J)V
    .locals 0

    iput-wide p1, p0, Ln2/i;->g:J

    return-void
.end method

.method protected abstract f(Ly0/b0;)J
.end method

.method final g(Lv1/s;Lv1/l0;)I
    .locals 3

    .prologue
    invoke-direct {p0}, Ln2/i;->a()V

    iget v0, p0, Ln2/i;->h:I

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    const/4 v2, 0x2

    if-eq v0, v1, :cond_2

    if-eq v0, v2, :cond_1

    const/4 p1, 0x3

    if-ne v0, p1, :cond_0

    const/4 p1, -0x1

    return p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :cond_1
    iget-object v0, p0, Ln2/i;->d:Ln2/g;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {p0, p1, p2}, Ln2/i;->k(Lv1/s;Lv1/l0;)I

    move-result p1

    return p1

    :cond_2
    iget-wide v0, p0, Ln2/i;->f:J

    long-to-int p2, v0

    invoke-interface {p1, p2}, Lv1/s;->h(I)V

    iput v2, p0, Ln2/i;->h:I

    const/4 p1, 0x0

    return p1

    :cond_3
    invoke-direct {p0, p1}, Ln2/i;->j(Lv1/s;)I

    move-result p1

    return p1
.end method

.method protected abstract i(Ly0/b0;JLn2/i$b;)Z
.end method

.method protected l(Z)V
    .locals 4

    .prologue
    const-wide/16 v0, 0x0

    if-eqz p1, :cond_0

    new-instance p1, Ln2/i$b;

    invoke-direct {p1}, Ln2/i$b;-><init>()V

    iput-object p1, p0, Ln2/i;->j:Ln2/i$b;

    iput-wide v0, p0, Ln2/i;->f:J

    const/4 p1, 0x0

    iput p1, p0, Ln2/i;->h:I

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    iput p1, p0, Ln2/i;->h:I

    :goto_0
    const-wide/16 v2, -0x1

    iput-wide v2, p0, Ln2/i;->e:J

    iput-wide v0, p0, Ln2/i;->g:J

    return-void
.end method

.method final m(JJ)V
    .locals 2

    .prologue
    iget-object v0, p0, Ln2/i;->a:Ln2/e;

    invoke-virtual {v0}, Ln2/e;->e()V

    const-wide/16 v0, 0x0

    cmp-long p1, p1, v0

    if-nez p1, :cond_0

    iget-boolean p1, p0, Ln2/i;->l:Z

    xor-int/lit8 p1, p1, 0x1

    invoke-virtual {p0, p1}, Ln2/i;->l(Z)V

    goto :goto_0

    :cond_0
    iget p1, p0, Ln2/i;->h:I

    if-eqz p1, :cond_1

    invoke-virtual {p0, p3, p4}, Ln2/i;->c(J)J

    move-result-wide p1

    iput-wide p1, p0, Ln2/i;->e:J

    iget-object p1, p0, Ln2/i;->d:Ln2/g;

    invoke-static {p1}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ln2/g;

    iget-wide p2, p0, Ln2/i;->e:J

    invoke-interface {p1, p2, p3}, Ln2/g;->c(J)V

    const/4 p1, 0x2

    iput p1, p0, Ln2/i;->h:I

    :cond_1
    :goto_0
    return-void
.end method
