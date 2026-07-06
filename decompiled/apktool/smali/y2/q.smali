.class public final Ly2/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly2/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly2/q$a;
    }
.end annotation


# instance fields
.field private final a:Ly2/f0;

.field private b:Ljava/lang/String;

.field private c:Lv1/s0;

.field private d:Ly2/q$a;

.field private e:Z

.field private final f:[Z

.field private final g:Ly2/w;

.field private final h:Ly2/w;

.field private final i:Ly2/w;

.field private final j:Ly2/w;

.field private final k:Ly2/w;

.field private l:J

.field private m:J

.field private final n:Ly0/b0;


# direct methods
.method public constructor <init>(Ly2/f0;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ly2/q;->a:Ly2/f0;

    const/4 p1, 0x3

    new-array p1, p1, [Z

    iput-object p1, p0, Ly2/q;->f:[Z

    new-instance p1, Ly2/w;

    const/16 v0, 0x20

    const/16 v1, 0x80

    invoke-direct {p1, v0, v1}, Ly2/w;-><init>(II)V

    iput-object p1, p0, Ly2/q;->g:Ly2/w;

    new-instance p1, Ly2/w;

    const/16 v0, 0x21

    invoke-direct {p1, v0, v1}, Ly2/w;-><init>(II)V

    iput-object p1, p0, Ly2/q;->h:Ly2/w;

    new-instance p1, Ly2/w;

    const/16 v0, 0x22

    invoke-direct {p1, v0, v1}, Ly2/w;-><init>(II)V

    iput-object p1, p0, Ly2/q;->i:Ly2/w;

    new-instance p1, Ly2/w;

    const/16 v0, 0x27

    invoke-direct {p1, v0, v1}, Ly2/w;-><init>(II)V

    iput-object p1, p0, Ly2/q;->j:Ly2/w;

    new-instance p1, Ly2/w;

    const/16 v0, 0x28

    invoke-direct {p1, v0, v1}, Ly2/w;-><init>(II)V

    iput-object p1, p0, Ly2/q;->k:Ly2/w;

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Ly2/q;->m:J

    new-instance p1, Ly0/b0;

    invoke-direct {p1}, Ly0/b0;-><init>()V

    iput-object p1, p0, Ly2/q;->n:Ly0/b0;

    return-void
.end method

.method private b()V
    .locals 1

    iget-object v0, p0, Ly2/q;->c:Lv1/s0;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Ly2/q;->d:Ly2/q$a;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private g(JIIJ)V
    .locals 2

    .prologue
    iget-object v0, p0, Ly2/q;->d:Ly2/q$a;

    iget-boolean v1, p0, Ly2/q;->e:Z

    invoke-virtual {v0, p1, p2, p3, v1}, Ly2/q$a;->b(JIZ)V

    iget-boolean p1, p0, Ly2/q;->e:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Ly2/q;->g:Ly2/w;

    invoke-virtual {p1, p4}, Ly2/w;->b(I)Z

    iget-object p1, p0, Ly2/q;->h:Ly2/w;

    invoke-virtual {p1, p4}, Ly2/w;->b(I)Z

    iget-object p1, p0, Ly2/q;->i:Ly2/w;

    invoke-virtual {p1, p4}, Ly2/w;->b(I)Z

    iget-object p1, p0, Ly2/q;->g:Ly2/w;

    invoke-virtual {p1}, Ly2/w;->c()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Ly2/q;->h:Ly2/w;

    invoke-virtual {p1}, Ly2/w;->c()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Ly2/q;->i:Ly2/w;

    invoke-virtual {p1}, Ly2/w;->c()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Ly2/q;->c:Lv1/s0;

    iget-object p2, p0, Ly2/q;->b:Ljava/lang/String;

    iget-object p3, p0, Ly2/q;->g:Ly2/w;

    iget-object v0, p0, Ly2/q;->h:Ly2/w;

    iget-object v1, p0, Ly2/q;->i:Ly2/w;

    invoke-static {p2, p3, v0, v1}, Ly2/q;->i(Ljava/lang/String;Ly2/w;Ly2/w;Ly2/w;)Landroidx/media3/common/a;

    move-result-object p2

    invoke-interface {p1, p2}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Ly2/q;->e:Z

    :cond_0
    iget-object p1, p0, Ly2/q;->j:Ly2/w;

    invoke-virtual {p1, p4}, Ly2/w;->b(I)Z

    move-result p1

    const/4 p2, 0x5

    if-eqz p1, :cond_1

    iget-object p1, p0, Ly2/q;->j:Ly2/w;

    iget-object p3, p1, Ly2/w;->d:[B

    iget p1, p1, Ly2/w;->e:I

    invoke-static {p3, p1}, Lz0/a;->r([BI)I

    move-result p1

    iget-object p3, p0, Ly2/q;->n:Ly0/b0;

    iget-object v0, p0, Ly2/q;->j:Ly2/w;

    iget-object v0, v0, Ly2/w;->d:[B

    invoke-virtual {p3, v0, p1}, Ly0/b0;->S([BI)V

    iget-object p1, p0, Ly2/q;->n:Ly0/b0;

    invoke-virtual {p1, p2}, Ly0/b0;->V(I)V

    iget-object p1, p0, Ly2/q;->a:Ly2/f0;

    iget-object p3, p0, Ly2/q;->n:Ly0/b0;

    invoke-virtual {p1, p5, p6, p3}, Ly2/f0;->a(JLy0/b0;)V

    :cond_1
    iget-object p1, p0, Ly2/q;->k:Ly2/w;

    invoke-virtual {p1, p4}, Ly2/w;->b(I)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Ly2/q;->k:Ly2/w;

    iget-object p3, p1, Ly2/w;->d:[B

    iget p1, p1, Ly2/w;->e:I

    invoke-static {p3, p1}, Lz0/a;->r([BI)I

    move-result p1

    iget-object p3, p0, Ly2/q;->n:Ly0/b0;

    iget-object p4, p0, Ly2/q;->k:Ly2/w;

    iget-object p4, p4, Ly2/w;->d:[B

    invoke-virtual {p3, p4, p1}, Ly0/b0;->S([BI)V

    iget-object p1, p0, Ly2/q;->n:Ly0/b0;

    invoke-virtual {p1, p2}, Ly0/b0;->V(I)V

    iget-object p1, p0, Ly2/q;->a:Ly2/f0;

    iget-object p2, p0, Ly2/q;->n:Ly0/b0;

    invoke-virtual {p1, p5, p6, p2}, Ly2/f0;->a(JLy0/b0;)V

    :cond_2
    return-void
.end method

.method private h([BII)V
    .locals 1

    .prologue
    iget-object v0, p0, Ly2/q;->d:Ly2/q$a;

    invoke-virtual {v0, p1, p2, p3}, Ly2/q$a;->f([BII)V

    iget-boolean v0, p0, Ly2/q;->e:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Ly2/q;->g:Ly2/w;

    invoke-virtual {v0, p1, p2, p3}, Ly2/w;->a([BII)V

    iget-object v0, p0, Ly2/q;->h:Ly2/w;

    invoke-virtual {v0, p1, p2, p3}, Ly2/w;->a([BII)V

    iget-object v0, p0, Ly2/q;->i:Ly2/w;

    invoke-virtual {v0, p1, p2, p3}, Ly2/w;->a([BII)V

    :cond_0
    iget-object v0, p0, Ly2/q;->j:Ly2/w;

    invoke-virtual {v0, p1, p2, p3}, Ly2/w;->a([BII)V

    iget-object v0, p0, Ly2/q;->k:Ly2/w;

    invoke-virtual {v0, p1, p2, p3}, Ly2/w;->a([BII)V

    return-void
.end method

.method private static i(Ljava/lang/String;Ly2/w;Ly2/w;Ly2/w;)Landroidx/media3/common/a;
    .locals 8

    iget v0, p1, Ly2/w;->e:I

    iget v1, p2, Ly2/w;->e:I

    add-int/2addr v1, v0

    iget v2, p3, Ly2/w;->e:I

    add-int/2addr v1, v2

    new-array v1, v1, [B

    iget-object v2, p1, Ly2/w;->d:[B

    const/4 v3, 0x0

    invoke-static {v2, v3, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p2, Ly2/w;->d:[B

    iget v2, p1, Ly2/w;->e:I

    iget v4, p2, Ly2/w;->e:I

    invoke-static {v0, v3, v1, v2, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v0, p3, Ly2/w;->d:[B

    iget p1, p1, Ly2/w;->e:I

    iget v2, p2, Ly2/w;->e:I

    add-int/2addr p1, v2

    iget p3, p3, Ly2/w;->e:I

    invoke-static {v0, v3, v1, p1, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object p1, p2, Ly2/w;->d:[B

    const/4 p3, 0x3

    iget p2, p2, Ly2/w;->e:I

    invoke-static {p1, p3, p2}, Lz0/a;->h([BII)Lz0/a$a;

    move-result-object p1

    iget v2, p1, Lz0/a$a;->a:I

    iget-boolean v3, p1, Lz0/a$a;->b:Z

    iget v4, p1, Lz0/a$a;->c:I

    iget v5, p1, Lz0/a$a;->d:I

    iget-object v6, p1, Lz0/a$a;->h:[I

    iget v7, p1, Lz0/a$a;->i:I

    invoke-static/range {v2 .. v7}, Ly0/e;->c(IZII[II)Ljava/lang/String;

    move-result-object p2

    new-instance p3, Landroidx/media3/common/a$b;

    invoke-direct {p3}, Landroidx/media3/common/a$b;-><init>()V

    invoke-virtual {p3, p0}, Landroidx/media3/common/a$b;->a0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object p0

    const-string p3, "video/hevc"

    invoke-virtual {p0, p3}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object p0

    invoke-virtual {p0, p2}, Landroidx/media3/common/a$b;->O(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object p0

    iget p2, p1, Lz0/a$a;->k:I

    invoke-virtual {p0, p2}, Landroidx/media3/common/a$b;->v0(I)Landroidx/media3/common/a$b;

    move-result-object p0

    iget p2, p1, Lz0/a$a;->l:I

    invoke-virtual {p0, p2}, Landroidx/media3/common/a$b;->Y(I)Landroidx/media3/common/a$b;

    move-result-object p0

    new-instance p2, Lv0/h$b;

    invoke-direct {p2}, Lv0/h$b;-><init>()V

    iget p3, p1, Lz0/a$a;->o:I

    invoke-virtual {p2, p3}, Lv0/h$b;->d(I)Lv0/h$b;

    move-result-object p2

    iget p3, p1, Lz0/a$a;->p:I

    invoke-virtual {p2, p3}, Lv0/h$b;->c(I)Lv0/h$b;

    move-result-object p2

    iget p3, p1, Lz0/a$a;->q:I

    invoke-virtual {p2, p3}, Lv0/h$b;->e(I)Lv0/h$b;

    move-result-object p2

    iget p3, p1, Lz0/a$a;->f:I

    add-int/lit8 p3, p3, 0x8

    invoke-virtual {p2, p3}, Lv0/h$b;->g(I)Lv0/h$b;

    move-result-object p2

    iget p3, p1, Lz0/a$a;->g:I

    add-int/lit8 p3, p3, 0x8

    invoke-virtual {p2, p3}, Lv0/h$b;->b(I)Lv0/h$b;

    move-result-object p2

    invoke-virtual {p2}, Lv0/h$b;->a()Lv0/h;

    move-result-object p2

    invoke-virtual {p0, p2}, Landroidx/media3/common/a$b;->P(Lv0/h;)Landroidx/media3/common/a$b;

    move-result-object p0

    iget p2, p1, Lz0/a$a;->m:F

    invoke-virtual {p0, p2}, Landroidx/media3/common/a$b;->k0(F)Landroidx/media3/common/a$b;

    move-result-object p0

    iget p1, p1, Lz0/a$a;->n:I

    invoke-virtual {p0, p1}, Landroidx/media3/common/a$b;->g0(I)Landroidx/media3/common/a$b;

    move-result-object p0

    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/media3/common/a$b;->b0(Ljava/util/List;)Landroidx/media3/common/a$b;

    move-result-object p0

    invoke-virtual {p0}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object p0

    return-object p0
.end method

.method private j(JIIJ)V
    .locals 8

    .prologue
    iget-object v0, p0, Ly2/q;->d:Ly2/q$a;

    iget-boolean v7, p0, Ly2/q;->e:Z

    move-wide v1, p1

    move v3, p3

    move v4, p4

    move-wide v5, p5

    invoke-virtual/range {v0 .. v7}, Ly2/q$a;->h(JIIJZ)V

    iget-boolean p1, p0, Ly2/q;->e:Z

    if-nez p1, :cond_0

    iget-object p1, p0, Ly2/q;->g:Ly2/w;

    invoke-virtual {p1, p4}, Ly2/w;->e(I)V

    iget-object p1, p0, Ly2/q;->h:Ly2/w;

    invoke-virtual {p1, p4}, Ly2/w;->e(I)V

    iget-object p1, p0, Ly2/q;->i:Ly2/w;

    invoke-virtual {p1, p4}, Ly2/w;->e(I)V

    :cond_0
    iget-object p1, p0, Ly2/q;->j:Ly2/w;

    invoke-virtual {p1, p4}, Ly2/w;->e(I)V

    iget-object p1, p0, Ly2/q;->k:Ly2/w;

    invoke-virtual {p1, p4}, Ly2/w;->e(I)V

    return-void
.end method


# virtual methods
.method public a(Ly0/b0;)V
    .locals 16

    .prologue
    move-object/from16 v7, p0

    invoke-direct/range {p0 .. p0}, Ly2/q;->b()V

    :cond_0
    invoke-virtual/range {p1 .. p1}, Ly0/b0;->a()I

    move-result v0

    if-lez v0, :cond_4

    invoke-virtual/range {p1 .. p1}, Ly0/b0;->f()I

    move-result v0

    invoke-virtual/range {p1 .. p1}, Ly0/b0;->g()I

    move-result v8

    invoke-virtual/range {p1 .. p1}, Ly0/b0;->e()[B

    move-result-object v9

    iget-wide v1, v7, Ly2/q;->l:J

    invoke-virtual/range {p1 .. p1}, Ly0/b0;->a()I

    move-result v3

    int-to-long v3, v3

    add-long/2addr v1, v3

    iput-wide v1, v7, Ly2/q;->l:J

    iget-object v1, v7, Ly2/q;->c:Lv1/s0;

    invoke-virtual/range {p1 .. p1}, Ly0/b0;->a()I

    move-result v2

    move-object/from16 v10, p1

    invoke-interface {v1, v10, v2}, Lv1/s0;->e(Ly0/b0;I)V

    :goto_0
    if-ge v0, v8, :cond_0

    iget-object v1, v7, Ly2/q;->f:[Z

    invoke-static {v9, v0, v8, v1}, Lz0/a;->c([BII[Z)I

    move-result v11

    if-ne v11, v8, :cond_1

    invoke-direct {v7, v9, v0, v8}, Ly2/q;->h([BII)V

    return-void

    :cond_1
    invoke-static {v9, v11}, Lz0/a;->e([BI)I

    move-result v12

    sub-int v1, v11, v0

    if-lez v1, :cond_2

    invoke-direct {v7, v9, v0, v11}, Ly2/q;->h([BII)V

    :cond_2
    sub-int v13, v8, v11

    iget-wide v2, v7, Ly2/q;->l:J

    int-to-long v4, v13

    sub-long v14, v2, v4

    if-gez v1, :cond_3

    neg-int v0, v1

    :goto_1
    move v4, v0

    goto :goto_2

    :cond_3
    const/4 v0, 0x0

    goto :goto_1

    :goto_2
    iget-wide v5, v7, Ly2/q;->m:J

    move-object/from16 v0, p0

    move-wide v1, v14

    move v3, v13

    invoke-direct/range {v0 .. v6}, Ly2/q;->g(JIIJ)V

    iget-wide v5, v7, Ly2/q;->m:J

    move v4, v12

    invoke-direct/range {v0 .. v6}, Ly2/q;->j(JIIJ)V

    add-int/lit8 v0, v11, 0x3

    goto :goto_0

    :cond_4
    return-void
.end method

.method public c()V
    .locals 2

    .prologue
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Ly2/q;->l:J

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Ly2/q;->m:J

    iget-object v0, p0, Ly2/q;->f:[Z

    invoke-static {v0}, Lz0/a;->a([Z)V

    iget-object v0, p0, Ly2/q;->g:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->d()V

    iget-object v0, p0, Ly2/q;->h:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->d()V

    iget-object v0, p0, Ly2/q;->i:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->d()V

    iget-object v0, p0, Ly2/q;->j:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->d()V

    iget-object v0, p0, Ly2/q;->k:Ly2/w;

    invoke-virtual {v0}, Ly2/w;->d()V

    iget-object v0, p0, Ly2/q;->d:Ly2/q$a;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ly2/q$a;->g()V

    :cond_0
    return-void
.end method

.method public d(Lv1/t;Ly2/k0$d;)V
    .locals 2

    invoke-virtual {p2}, Ly2/k0$d;->a()V

    invoke-virtual {p2}, Ly2/k0$d;->b()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ly2/q;->b:Ljava/lang/String;

    invoke-virtual {p2}, Ly2/k0$d;->c()I

    move-result v0

    const/4 v1, 0x2

    invoke-interface {p1, v0, v1}, Lv1/t;->d(II)Lv1/s0;

    move-result-object v0

    iput-object v0, p0, Ly2/q;->c:Lv1/s0;

    new-instance v1, Ly2/q$a;

    invoke-direct {v1, v0}, Ly2/q$a;-><init>(Lv1/s0;)V

    iput-object v1, p0, Ly2/q;->d:Ly2/q$a;

    iget-object v0, p0, Ly2/q;->a:Ly2/f0;

    invoke-virtual {v0, p1, p2}, Ly2/f0;->b(Lv1/t;Ly2/k0$d;)V

    return-void
.end method

.method public e(Z)V
    .locals 2

    .prologue
    invoke-direct {p0}, Ly2/q;->b()V

    if-eqz p1, :cond_0

    iget-object p1, p0, Ly2/q;->d:Ly2/q$a;

    iget-wide v0, p0, Ly2/q;->l:J

    invoke-virtual {p1, v0, v1}, Ly2/q$a;->a(J)V

    :cond_0
    return-void
.end method

.method public f(JI)V
    .locals 0

    iput-wide p1, p0, Ly2/q;->m:J

    return-void
.end method
