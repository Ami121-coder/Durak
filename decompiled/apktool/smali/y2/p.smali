.class public final Ly2/p;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly2/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly2/p$b;
    }
.end annotation


# instance fields
.field private final a:Ly2/f0;

.field private final b:Z

.field private final c:Z

.field private final d:Ly2/w;

.field private final e:Ly2/w;

.field private final f:Ly2/w;

.field private g:J

.field private final h:[Z

.field private i:Ljava/lang/String;

.field private j:Lv1/s0;

.field private k:Ly2/p$b;

.field private l:Z

.field private m:J

.field private n:Z

.field private final o:Ly0/b0;


# direct methods
.method public constructor <init>(Ly2/f0;ZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly2/p;->a:Ly2/f0;

    iput-boolean p2, p0, Ly2/p;->b:Z

    iput-boolean p3, p0, Ly2/p;->c:Z

    const/4 p1, 0x3

    new-array p1, p1, [Z

    iput-object p1, p0, Ly2/p;->h:[Z

    new-instance p1, Ly2/w;

    const/4 p2, 0x7

    const/16 p3, 0x80

    invoke-direct {p1, p2, p3}, Ly2/w;-><init>(II)V

    iput-object p1, p0, Ly2/p;->d:Ly2/w;

    new-instance p1, Ly2/w;

    const/16 p2, 0x8

    invoke-direct {p1, p2, p3}, Ly2/w;-><init>(II)V

    iput-object p1, p0, Ly2/p;->e:Ly2/w;

    new-instance p1, Ly2/w;

    const/4 p2, 0x6

    invoke-direct {p1, p2, p3}, Ly2/w;-><init>(II)V

    iput-object p1, p0, Ly2/p;->f:Ly2/w;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Ly2/p;->m:J

    new-instance p1, Ly0/b0;

    invoke-direct {p1}, Ly0/b0;-><init>()V

    iput-object p1, p0, Ly2/p;->o:Ly0/b0;

    return-void
.end method

.method private b()V
    .locals 1

    iget-object v0, p0, Ly2/p;->j:Lv1/s0;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Ly2/p;->k:Ly2/p$b;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private g(JIIJ)V
    .locals 7

    .prologue
    iget-boolean v0, p0, Ly2/p;->l:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ly2/p;->k:Ly2/p$b;

    invoke-virtual {v0}, Ly2/p$b;->d()Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_0
    iget-object v0, p0, Ly2/p;->d:Ly2/w;

    invoke-virtual {v0, p4}, Ly2/w;->b(I)Z

    iget-object v0, p0, Ly2/p;->e:Ly2/w;

    invoke-virtual {v0, p4}, Ly2/w;->b(I)Z

    iget-boolean v0, p0, Ly2/p;->l:Z

    const/4 v1, 0x3

    if-nez v0, :cond_1

    iget-object v0, p0, Ly2/p;->d:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->c()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Ly2/p;->e:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->c()Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, p0, Ly2/p;->d:Ly2/w;

    iget-object v3, v2, Ly2/w;->d:[B

    iget v2, v2, Ly2/w;->e:I

    invoke-static {v3, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v2, p0, Ly2/p;->e:Ly2/w;

    iget-object v3, v2, Ly2/w;->d:[B

    iget v2, v2, Ly2/w;->e:I

    invoke-static {v3, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v2, p0, Ly2/p;->d:Ly2/w;

    iget-object v3, v2, Ly2/w;->d:[B

    iget v2, v2, Ly2/w;->e:I

    invoke-static {v3, v1, v2}, Lz0/a;->l([BII)Lz0/a$c;

    move-result-object v2

    iget-object v3, p0, Ly2/p;->e:Ly2/w;

    iget-object v4, v3, Ly2/w;->d:[B

    iget v3, v3, Ly2/w;->e:I

    invoke-static {v4, v1, v3}, Lz0/a;->j([BII)Lz0/a$b;

    move-result-object v1

    iget v3, v2, Lz0/a$c;->a:I

    iget v4, v2, Lz0/a$c;->b:I

    iget v5, v2, Lz0/a$c;->c:I

    invoke-static {v3, v4, v5}, Ly0/e;->a(III)Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Ly2/p;->j:Lv1/s0;

    new-instance v5, Landroidx/media3/common/a$b;

    invoke-direct {v5}, Landroidx/media3/common/a$b;-><init>()V

    iget-object v6, p0, Ly2/p;->i:Ljava/lang/String;

    invoke-virtual {v5, v6}, Landroidx/media3/common/a$b;->a0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v5

    const-string v6, "video/avc"

    invoke-virtual {v5, v6}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v5

    invoke-virtual {v5, v3}, Landroidx/media3/common/a$b;->O(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v3

    iget v5, v2, Lz0/a$c;->f:I

    invoke-virtual {v3, v5}, Landroidx/media3/common/a$b;->v0(I)Landroidx/media3/common/a$b;

    move-result-object v3

    iget v5, v2, Lz0/a$c;->g:I

    invoke-virtual {v3, v5}, Landroidx/media3/common/a$b;->Y(I)Landroidx/media3/common/a$b;

    move-result-object v3

    new-instance v5, Lv0/h$b;

    invoke-direct {v5}, Lv0/h$b;-><init>()V

    iget v6, v2, Lz0/a$c;->q:I

    invoke-virtual {v5, v6}, Lv0/h$b;->d(I)Lv0/h$b;

    move-result-object v5

    iget v6, v2, Lz0/a$c;->r:I

    invoke-virtual {v5, v6}, Lv0/h$b;->c(I)Lv0/h$b;

    move-result-object v5

    iget v6, v2, Lz0/a$c;->s:I

    invoke-virtual {v5, v6}, Lv0/h$b;->e(I)Lv0/h$b;

    move-result-object v5

    iget v6, v2, Lz0/a$c;->i:I

    add-int/lit8 v6, v6, 0x8

    invoke-virtual {v5, v6}, Lv0/h$b;->g(I)Lv0/h$b;

    move-result-object v5

    iget v6, v2, Lz0/a$c;->j:I

    add-int/lit8 v6, v6, 0x8

    invoke-virtual {v5, v6}, Lv0/h$b;->b(I)Lv0/h$b;

    move-result-object v5

    invoke-virtual {v5}, Lv0/h$b;->a()Lv0/h;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroidx/media3/common/a$b;->P(Lv0/h;)Landroidx/media3/common/a$b;

    move-result-object v3

    iget v5, v2, Lz0/a$c;->h:F

    invoke-virtual {v3, v5}, Landroidx/media3/common/a$b;->k0(F)Landroidx/media3/common/a$b;

    move-result-object v3

    invoke-virtual {v3, v0}, Landroidx/media3/common/a$b;->b0(Ljava/util/List;)Landroidx/media3/common/a$b;

    move-result-object v0

    iget v3, v2, Lz0/a$c;->t:I

    invoke-virtual {v0, v3}, Landroidx/media3/common/a$b;->g0(I)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object v0

    invoke-interface {v4, v0}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Ly2/p;->l:Z

    iget-object v0, p0, Ly2/p;->k:Ly2/p$b;

    invoke-virtual {v0, v2}, Ly2/p$b;->g(Lz0/a$c;)V

    iget-object v0, p0, Ly2/p;->k:Ly2/p$b;

    invoke-virtual {v0, v1}, Ly2/p$b;->f(Lz0/a$b;)V

    iget-object v0, p0, Ly2/p;->d:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->d()V

    iget-object v0, p0, Ly2/p;->e:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->d()V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Ly2/p;->d:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->c()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Ly2/p;->d:Ly2/w;

    iget-object v2, v0, Ly2/w;->d:[B

    iget v0, v0, Ly2/w;->e:I

    invoke-static {v2, v1, v0}, Lz0/a;->l([BII)Lz0/a$c;

    move-result-object v0

    iget-object v1, p0, Ly2/p;->k:Ly2/p$b;

    invoke-virtual {v1, v0}, Ly2/p$b;->g(Lz0/a$c;)V

    iget-object v0, p0, Ly2/p;->d:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->d()V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Ly2/p;->e:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->c()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Ly2/p;->e:Ly2/w;

    iget-object v2, v0, Ly2/w;->d:[B

    iget v0, v0, Ly2/w;->e:I

    invoke-static {v2, v1, v0}, Lz0/a;->j([BII)Lz0/a$b;

    move-result-object v0

    iget-object v1, p0, Ly2/p;->k:Ly2/p$b;

    invoke-virtual {v1, v0}, Ly2/p$b;->f(Lz0/a$b;)V

    iget-object v0, p0, Ly2/p;->e:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->d()V

    :cond_3
    :goto_0
    iget-object v0, p0, Ly2/p;->f:Ly2/w;

    invoke-virtual {v0, p4}, Ly2/w;->b(I)Z

    move-result p4

    if-eqz p4, :cond_4

    iget-object p4, p0, Ly2/p;->f:Ly2/w;

    iget-object v0, p4, Ly2/w;->d:[B

    iget p4, p4, Ly2/w;->e:I

    invoke-static {v0, p4}, Lz0/a;->r([BI)I

    move-result p4

    iget-object v0, p0, Ly2/p;->o:Ly0/b0;

    iget-object v1, p0, Ly2/p;->f:Ly2/w;

    iget-object v1, v1, Ly2/w;->d:[B

    invoke-virtual {v0, v1, p4}, Ly0/b0;->S([BI)V

    iget-object p4, p0, Ly2/p;->o:Ly0/b0;

    const/4 v0, 0x4

    invoke-virtual {p4, v0}, Ly0/b0;->U(I)V

    iget-object p4, p0, Ly2/p;->a:Ly2/f0;

    iget-object v0, p0, Ly2/p;->o:Ly0/b0;

    invoke-virtual {p4, p5, p6, v0}, Ly2/f0;->a(JLy0/b0;)V

    :cond_4
    iget-object p4, p0, Ly2/p;->k:Ly2/p$b;

    iget-boolean p5, p0, Ly2/p;->l:Z

    invoke-virtual {p4, p1, p2, p3, p5}, Ly2/p$b;->c(JIZ)Z

    move-result p1

    if-eqz p1, :cond_5

    const/4 p1, 0x0

    iput-boolean p1, p0, Ly2/p;->n:Z

    :cond_5
    return-void
.end method

.method private h([BII)V
    .locals 1

    .prologue
    iget-boolean v0, p0, Ly2/p;->l:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ly2/p;->k:Ly2/p$b;

    invoke-virtual {v0}, Ly2/p$b;->d()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p0, Ly2/p;->d:Ly2/w;

    invoke-virtual {v0, p1, p2, p3}, Ly2/w;->a([BII)V

    iget-object v0, p0, Ly2/p;->e:Ly2/w;

    invoke-virtual {v0, p1, p2, p3}, Ly2/w;->a([BII)V

    :cond_1
    iget-object v0, p0, Ly2/p;->f:Ly2/w;

    invoke-virtual {v0, p1, p2, p3}, Ly2/w;->a([BII)V

    iget-object v0, p0, Ly2/p;->k:Ly2/p$b;

    invoke-virtual {v0, p1, p2, p3}, Ly2/p$b;->a([BII)V

    return-void
.end method

.method private i(JIJ)V
    .locals 8

    .prologue
    iget-boolean v0, p0, Ly2/p;->l:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ly2/p;->k:Ly2/p$b;

    invoke-virtual {v0}, Ly2/p$b;->d()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p0, Ly2/p;->d:Ly2/w;

    invoke-virtual {v0, p3}, Ly2/w;->e(I)V

    iget-object v0, p0, Ly2/p;->e:Ly2/w;

    invoke-virtual {v0, p3}, Ly2/w;->e(I)V

    :cond_1
    iget-object v0, p0, Ly2/p;->f:Ly2/w;

    invoke-virtual {v0, p3}, Ly2/w;->e(I)V

    iget-object v1, p0, Ly2/p;->k:Ly2/p$b;

    iget-boolean v7, p0, Ly2/p;->n:Z

    move-wide v2, p1

    move v4, p3

    move-wide v5, p4

    invoke-virtual/range {v1 .. v7}, Ly2/p$b;->j(JIJZ)V

    return-void
.end method


# virtual methods
.method public a(Ly0/b0;)V
    .locals 14

    .prologue
    invoke-direct {p0}, Ly2/p;->b()V

    invoke-virtual {p1}, Ly0/b0;->f()I

    move-result v0

    invoke-virtual {p1}, Ly0/b0;->g()I

    move-result v1

    invoke-virtual {p1}, Ly0/b0;->e()[B

    move-result-object v2

    iget-wide v3, p0, Ly2/p;->g:J

    invoke-virtual {p1}, Ly0/b0;->a()I

    move-result v5

    int-to-long v5, v5

    add-long/2addr v3, v5

    iput-wide v3, p0, Ly2/p;->g:J

    iget-object v3, p0, Ly2/p;->j:Lv1/s0;

    invoke-virtual {p1}, Ly0/b0;->a()I

    move-result v4

    invoke-interface {v3, p1, v4}, Lv1/s0;->e(Ly0/b0;I)V

    :goto_0
    iget-object p1, p0, Ly2/p;->h:[Z

    invoke-static {v2, v0, v1, p1}, Lz0/a;->c([BII[Z)I

    move-result p1

    if-ne p1, v1, :cond_0

    invoke-direct {p0, v2, v0, v1}, Ly2/p;->h([BII)V

    return-void

    :cond_0
    invoke-static {v2, p1}, Lz0/a;->f([BI)I

    move-result v6

    sub-int v3, p1, v0

    if-lez v3, :cond_1

    invoke-direct {p0, v2, v0, p1}, Ly2/p;->h([BII)V

    :cond_1
    sub-int v10, v1, p1

    iget-wide v4, p0, Ly2/p;->g:J

    int-to-long v7, v10

    sub-long/2addr v4, v7

    if-gez v3, :cond_2

    neg-int v0, v3

    :goto_1
    move v11, v0

    goto :goto_2

    :cond_2
    const/4 v0, 0x0

    goto :goto_1

    :goto_2
    iget-wide v12, p0, Ly2/p;->m:J

    move-object v7, p0

    move-wide v8, v4

    invoke-direct/range {v7 .. v13}, Ly2/p;->g(JIIJ)V

    iget-wide v7, p0, Ly2/p;->m:J

    move-object v3, p0

    invoke-direct/range {v3 .. v8}, Ly2/p;->i(JIJ)V

    add-int/lit8 v0, p1, 0x3

    goto :goto_0
.end method

.method public c()V
    .locals 2

    .prologue
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Ly2/p;->g:J

    const/4 v0, 0x0

    iput-boolean v0, p0, Ly2/p;->n:Z

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Ly2/p;->m:J

    iget-object v0, p0, Ly2/p;->h:[Z

    invoke-static {v0}, Lz0/a;->a([Z)V

    iget-object v0, p0, Ly2/p;->d:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->d()V

    iget-object v0, p0, Ly2/p;->e:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->d()V

    iget-object v0, p0, Ly2/p;->f:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->d()V

    iget-object v0, p0, Ly2/p;->k:Ly2/p$b;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ly2/p$b;->h()V

    :cond_0
    return-void
.end method

.method public d(Lv1/t;Ly2/k0$d;)V
    .locals 4

    invoke-virtual {p2}, Ly2/k0$d;->a()V

    invoke-virtual {p2}, Ly2/k0$d;->b()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ly2/p;->i:Ljava/lang/String;

    invoke-virtual {p2}, Ly2/k0$d;->c()I

    move-result v0

    const/4 v1, 0x2

    invoke-interface {p1, v0, v1}, Lv1/t;->d(II)Lv1/s0;

    move-result-object v0

    iput-object v0, p0, Ly2/p;->j:Lv1/s0;

    new-instance v1, Ly2/p$b;

    iget-boolean v2, p0, Ly2/p;->b:Z

    iget-boolean v3, p0, Ly2/p;->c:Z

    invoke-direct {v1, v0, v2, v3}, Ly2/p$b;-><init>(Lv1/s0;ZZ)V

    iput-object v1, p0, Ly2/p;->k:Ly2/p$b;

    iget-object v0, p0, Ly2/p;->a:Ly2/f0;

    invoke-virtual {v0, p1, p2}, Ly2/f0;->b(Lv1/t;Ly2/k0$d;)V

    return-void
.end method

.method public e(Z)V
    .locals 2

    .prologue
    invoke-direct {p0}, Ly2/p;->b()V

    if-eqz p1, :cond_0

    iget-object p1, p0, Ly2/p;->k:Ly2/p$b;

    iget-wide v0, p0, Ly2/p;->g:J

    invoke-virtual {p1, v0, v1}, Ly2/p$b;->b(J)V

    :cond_0
    return-void
.end method

.method public f(JI)V
    .locals 0

    .prologue
    iput-wide p1, p0, Ly2/p;->m:J

    iget-boolean p1, p0, Ly2/p;->n:Z

    and-int/lit8 p2, p3, 0x2

    if-eqz p2, :cond_0

    const/4 p2, 0x1

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    or-int/2addr p1, p2

    iput-boolean p1, p0, Ly2/p;->n:Z

    return-void
.end method
