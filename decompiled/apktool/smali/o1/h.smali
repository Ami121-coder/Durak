.class public Lo1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln1/t;
.implements Landroidx/media3/exoplayer/source/f0;
.implements Landroidx/media3/exoplayer/upstream/Loader$b;
.implements Landroidx/media3/exoplayer/upstream/Loader$f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo1/h$a;,
        Lo1/h$b;
    }
.end annotation


# instance fields
.field public final b:I

.field private final c:[I

.field private final d:[Landroidx/media3/common/a;

.field private final e:[Z

.field private final f:Lo1/i;

.field private final g:Landroidx/media3/exoplayer/source/f0$a;

.field private final h:Landroidx/media3/exoplayer/source/s$a;

.field private final i:Landroidx/media3/exoplayer/upstream/b;

.field private final j:Landroidx/media3/exoplayer/upstream/Loader;

.field private final k:Lo1/g;

.field private final l:Ljava/util/ArrayList;

.field private final m:Ljava/util/List;

.field private final n:Landroidx/media3/exoplayer/source/e0;

.field private final o:[Landroidx/media3/exoplayer/source/e0;

.field private final p:Lo1/c;

.field private q:Lo1/e;

.field private r:Landroidx/media3/common/a;

.field private s:Lo1/h$b;

.field private t:J

.field private u:J

.field private v:I

.field private w:Lo1/a;

.field x:Z


# direct methods
.method public constructor <init>(I[I[Landroidx/media3/common/a;Lo1/i;Landroidx/media3/exoplayer/source/f0$a;Lr1/b;JLandroidx/media3/exoplayer/drm/i;Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/source/s$a;)V
    .locals 1

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lo1/h;->b:I

    const/4 v0, 0x0

    if-nez p2, :cond_0

    new-array p2, v0, [I

    :cond_0
    iput-object p2, p0, Lo1/h;->c:[I

    if-nez p3, :cond_1

    new-array p3, v0, [Landroidx/media3/common/a;

    :cond_1
    iput-object p3, p0, Lo1/h;->d:[Landroidx/media3/common/a;

    iput-object p4, p0, Lo1/h;->f:Lo1/i;

    iput-object p5, p0, Lo1/h;->g:Landroidx/media3/exoplayer/source/f0$a;

    iput-object p12, p0, Lo1/h;->h:Landroidx/media3/exoplayer/source/s$a;

    iput-object p11, p0, Lo1/h;->i:Landroidx/media3/exoplayer/upstream/b;

    new-instance p3, Landroidx/media3/exoplayer/upstream/Loader;

    const-string p4, "ChunkSampleStream"

    invoke-direct {p3, p4}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Ljava/lang/String;)V

    iput-object p3, p0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    new-instance p3, Lo1/g;

    invoke-direct {p3}, Lo1/g;-><init>()V

    iput-object p3, p0, Lo1/h;->k:Lo1/g;

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3}, Ljava/util/ArrayList;-><init>()V

    iput-object p3, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-static {p3}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p3

    iput-object p3, p0, Lo1/h;->m:Ljava/util/List;

    array-length p2, p2

    new-array p3, p2, [Landroidx/media3/exoplayer/source/e0;

    iput-object p3, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    new-array p3, p2, [Z

    iput-object p3, p0, Lo1/h;->e:[Z

    add-int/lit8 p3, p2, 0x1

    new-array p4, p3, [I

    new-array p3, p3, [Landroidx/media3/exoplayer/source/e0;

    invoke-static {p6, p9, p10}, Landroidx/media3/exoplayer/source/e0;->k(Lr1/b;Landroidx/media3/exoplayer/drm/i;Landroidx/media3/exoplayer/drm/h$a;)Landroidx/media3/exoplayer/source/e0;

    move-result-object p5

    iput-object p5, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    aput p1, p4, v0

    aput-object p5, p3, v0

    :goto_0
    if-ge v0, p2, :cond_2

    invoke-static {p6}, Landroidx/media3/exoplayer/source/e0;->l(Lr1/b;)Landroidx/media3/exoplayer/source/e0;

    move-result-object p1

    iget-object p5, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    aput-object p1, p5, v0

    add-int/lit8 p5, v0, 0x1

    aput-object p1, p3, p5

    iget-object p1, p0, Lo1/h;->c:[I

    aget p1, p1, v0

    aput p1, p4, p5

    move v0, p5

    goto :goto_0

    :cond_2
    new-instance p1, Lo1/c;

    invoke-direct {p1, p4, p3}, Lo1/c;-><init>([I[Landroidx/media3/exoplayer/source/e0;)V

    iput-object p1, p0, Lo1/h;->p:Lo1/c;

    iput-wide p7, p0, Lo1/h;->t:J

    iput-wide p7, p0, Lo1/h;->u:J

    return-void
.end method

.method private A(I)V
    .locals 8

    .prologue
    iget-object v0, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lo1/a;

    iget-object v7, p1, Lo1/e;->d:Landroidx/media3/common/a;

    iget-object v0, p0, Lo1/h;->r:Landroidx/media3/common/a;

    invoke-virtual {v7, v0}, Landroidx/media3/common/a;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lo1/h;->h:Landroidx/media3/exoplayer/source/s$a;

    iget v1, p0, Lo1/h;->b:I

    iget v3, p1, Lo1/e;->e:I

    iget-object v4, p1, Lo1/e;->f:Ljava/lang/Object;

    iget-wide v5, p1, Lo1/e;->g:J

    move-object v2, v7

    invoke-virtual/range {v0 .. v6}, Landroidx/media3/exoplayer/source/s$a;->h(ILandroidx/media3/common/a;ILjava/lang/Object;J)V

    :cond_0
    iput-object v7, p0, Lo1/h;->r:Landroidx/media3/common/a;

    return-void
.end method

.method private E(II)I
    .locals 2

    .prologue
    :cond_0
    add-int/lit8 p2, p2, 0x1

    iget-object v0, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge p2, v0, :cond_1

    iget-object v0, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo1/a;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lo1/a;->g(I)I

    move-result v0

    if-le v0, p1, :cond_0

    add-int/lit8 p2, p2, -0x1

    return p2

    :cond_1
    iget-object p1, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    add-int/lit8 p1, p1, -0x1

    return p1
.end method

.method private G()V
    .locals 4

    .prologue
    iget-object v0, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/e0;->V()V

    iget-object v0, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/e0;->V()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method static synthetic i(Lo1/h;)Lo1/a;
    .locals 0

    iget-object p0, p0, Lo1/h;->w:Lo1/a;

    return-object p0
.end method

.method static synthetic m(Lo1/h;)[Z
    .locals 0

    iget-object p0, p0, Lo1/h;->e:[Z

    return-object p0
.end method

.method static synthetic n(Lo1/h;)[I
    .locals 0

    iget-object p0, p0, Lo1/h;->c:[I

    return-object p0
.end method

.method static synthetic o(Lo1/h;)[Landroidx/media3/common/a;
    .locals 0

    iget-object p0, p0, Lo1/h;->d:[Landroidx/media3/common/a;

    return-object p0
.end method

.method static synthetic p(Lo1/h;)J
    .locals 2

    iget-wide v0, p0, Lo1/h;->u:J

    return-wide v0
.end method

.method static synthetic q(Lo1/h;)Landroidx/media3/exoplayer/source/s$a;
    .locals 0

    iget-object p0, p0, Lo1/h;->h:Landroidx/media3/exoplayer/source/s$a;

    return-object p0
.end method

.method private r(I)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lo1/h;->E(II)I

    move-result p1

    iget v1, p0, Lo1/h;->v:I

    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    move-result p1

    if-lez p1, :cond_0

    iget-object v1, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-static {v1, v0, p1}, Ly0/n0;->Q0(Ljava/util/List;II)V

    iget v0, p0, Lo1/h;->v:I

    sub-int/2addr v0, p1

    iput v0, p0, Lo1/h;->v:I

    :cond_0
    return-void
.end method

.method private s(I)V
    .locals 7

    .prologue
    iget-object v0, p0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ly0/a;->g(Z)V

    iget-object v0, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_0
    const/4 v1, -0x1

    if-ge p1, v0, :cond_1

    invoke-direct {p0, p1}, Lo1/h;->w(I)Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_1
    move p1, v1

    :goto_1
    if-ne p1, v1, :cond_2

    return-void

    :cond_2
    invoke-direct {p0}, Lo1/h;->v()Lo1/a;

    move-result-object v0

    iget-wide v5, v0, Lo1/e;->h:J

    invoke-direct {p0, p1}, Lo1/h;->t(I)Lo1/a;

    move-result-object p1

    iget-object v0, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-wide v0, p0, Lo1/h;->u:J

    iput-wide v0, p0, Lo1/h;->t:J

    :cond_3
    const/4 v0, 0x0

    iput-boolean v0, p0, Lo1/h;->x:Z

    iget-object v1, p0, Lo1/h;->h:Landroidx/media3/exoplayer/source/s$a;

    iget v2, p0, Lo1/h;->b:I

    iget-wide v3, p1, Lo1/e;->g:J

    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/source/s$a;->C(IJJ)V

    return-void
.end method

.method private t(I)Lo1/a;
    .locals 3

    .prologue
    iget-object v0, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo1/a;

    iget-object v1, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    invoke-static {v1, p1, v2}, Ly0/n0;->Q0(Ljava/util/List;II)V

    iget p1, p0, Lo1/h;->v:I

    iget-object v1, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lo1/h;->v:I

    iget-object p1, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lo1/a;->g(I)I

    move-result v2

    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/source/e0;->u(I)V

    :goto_0
    iget-object p1, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    array-length v2, p1

    if-ge v1, v2, :cond_0

    aget-object p1, p1, v1

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Lo1/a;->g(I)I

    move-result v2

    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/source/e0;->u(I)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method private v()Lo1/a;
    .locals 2

    iget-object v0, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo1/a;

    return-object v0
.end method

.method private w(I)Z
    .locals 5

    .prologue
    iget-object v0, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lo1/a;

    iget-object v0, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/e0;->D()I

    move-result v0

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Lo1/a;->g(I)I

    move-result v2

    const/4 v3, 0x1

    if-le v0, v2, :cond_0

    return v3

    :cond_0
    move v0, v1

    :cond_1
    iget-object v2, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    array-length v4, v2

    if-ge v0, v4, :cond_2

    aget-object v2, v2, v0

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/e0;->D()I

    move-result v2

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p1, v0}, Lo1/a;->g(I)I

    move-result v4

    if-le v2, v4, :cond_1

    return v3

    :cond_2
    return v1
.end method

.method private x(Lo1/e;)Z
    .locals 0

    instance-of p1, p1, Lo1/a;

    return p1
.end method

.method private z()V
    .locals 3

    .prologue
    iget-object v0, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/e0;->D()I

    move-result v0

    iget v1, p0, Lo1/h;->v:I

    add-int/lit8 v1, v1, -0x1

    invoke-direct {p0, v0, v1}, Lo1/h;->E(II)I

    move-result v0

    :goto_0
    iget v1, p0, Lo1/h;->v:I

    if-gt v1, v0, :cond_0

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Lo1/h;->v:I

    invoke-direct {p0, v1}, Lo1/h;->A(I)V

    goto :goto_0

    :cond_0
    return-void
.end method


# virtual methods
.method public B(Lo1/e;JJZ)V
    .locals 15

    .prologue
    move-object v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x0

    iput-object v2, v0, Lo1/h;->q:Lo1/e;

    iput-object v2, v0, Lo1/h;->w:Lo1/a;

    new-instance v2, Ln1/i;

    iget-wide v4, v1, Lo1/e;->a:J

    iget-object v6, v1, Lo1/e;->b:Lb1/h;

    invoke-virtual/range {p1 .. p1}, Lo1/e;->d()Landroid/net/Uri;

    move-result-object v7

    invoke-virtual/range {p1 .. p1}, Lo1/e;->c()Ljava/util/Map;

    move-result-object v8

    invoke-virtual/range {p1 .. p1}, Lo1/e;->a()J

    move-result-wide v13

    move-object v3, v2

    move-wide/from16 v9, p2

    move-wide/from16 v11, p4

    invoke-direct/range {v3 .. v14}, Ln1/i;-><init>(JLb1/h;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    iget-object v3, v0, Lo1/h;->i:Landroidx/media3/exoplayer/upstream/b;

    iget-wide v4, v1, Lo1/e;->a:J

    invoke-interface {v3, v4, v5}, Landroidx/media3/exoplayer/upstream/b;->c(J)V

    iget-object v3, v0, Lo1/h;->h:Landroidx/media3/exoplayer/source/s$a;

    iget v5, v1, Lo1/e;->c:I

    iget v6, v0, Lo1/h;->b:I

    iget-object v7, v1, Lo1/e;->d:Landroidx/media3/common/a;

    iget v8, v1, Lo1/e;->e:I

    iget-object v9, v1, Lo1/e;->f:Ljava/lang/Object;

    iget-wide v10, v1, Lo1/e;->g:J

    iget-wide v12, v1, Lo1/e;->h:J

    move-object v4, v2

    invoke-virtual/range {v3 .. v13}, Landroidx/media3/exoplayer/source/s$a;->q(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    if-nez p6, :cond_2

    invoke-virtual {p0}, Lo1/h;->y()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-direct {p0}, Lo1/h;->G()V

    goto :goto_0

    :cond_0
    invoke-direct/range {p0 .. p1}, Lo1/h;->x(Lo1/e;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, v0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-direct {p0, v1}, Lo1/h;->t(I)Lo1/a;

    iget-object v1, v0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-wide v1, v0, Lo1/h;->u:J

    iput-wide v1, v0, Lo1/h;->t:J

    :cond_1
    :goto_0
    iget-object v1, v0, Lo1/h;->g:Landroidx/media3/exoplayer/source/f0$a;

    invoke-interface {v1, p0}, Landroidx/media3/exoplayer/source/f0$a;->e(Landroidx/media3/exoplayer/source/f0;)V

    :cond_2
    return-void
.end method

.method public C(Lo1/e;JJ)V
    .locals 15

    move-object v0, p0

    move-object/from16 v1, p1

    const/4 v2, 0x0

    iput-object v2, v0, Lo1/h;->q:Lo1/e;

    iget-object v2, v0, Lo1/h;->f:Lo1/i;

    invoke-interface {v2, v1}, Lo1/i;->e(Lo1/e;)V

    new-instance v2, Ln1/i;

    iget-wide v4, v1, Lo1/e;->a:J

    iget-object v6, v1, Lo1/e;->b:Lb1/h;

    invoke-virtual/range {p1 .. p1}, Lo1/e;->d()Landroid/net/Uri;

    move-result-object v7

    invoke-virtual/range {p1 .. p1}, Lo1/e;->c()Ljava/util/Map;

    move-result-object v8

    invoke-virtual/range {p1 .. p1}, Lo1/e;->a()J

    move-result-wide v13

    move-object v3, v2

    move-wide/from16 v9, p2

    move-wide/from16 v11, p4

    invoke-direct/range {v3 .. v14}, Ln1/i;-><init>(JLb1/h;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    iget-object v3, v0, Lo1/h;->i:Landroidx/media3/exoplayer/upstream/b;

    iget-wide v4, v1, Lo1/e;->a:J

    invoke-interface {v3, v4, v5}, Landroidx/media3/exoplayer/upstream/b;->c(J)V

    iget-object v3, v0, Lo1/h;->h:Landroidx/media3/exoplayer/source/s$a;

    iget v5, v1, Lo1/e;->c:I

    iget v6, v0, Lo1/h;->b:I

    iget-object v7, v1, Lo1/e;->d:Landroidx/media3/common/a;

    iget v8, v1, Lo1/e;->e:I

    iget-object v9, v1, Lo1/e;->f:Ljava/lang/Object;

    iget-wide v10, v1, Lo1/e;->g:J

    iget-wide v12, v1, Lo1/e;->h:J

    move-object v4, v2

    invoke-virtual/range {v3 .. v13}, Landroidx/media3/exoplayer/source/s$a;->t(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    iget-object v1, v0, Lo1/h;->g:Landroidx/media3/exoplayer/source/f0$a;

    invoke-interface {v1, p0}, Landroidx/media3/exoplayer/source/f0$a;->e(Landroidx/media3/exoplayer/source/f0;)V

    return-void
.end method

.method public D(Lo1/e;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 31

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {p1 .. p1}, Lo1/e;->a()J

    move-result-wide v12

    invoke-direct/range {p0 .. p1}, Lo1/h;->x(Lo1/e;)Z

    move-result v14

    iget-object v2, v0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v15, 0x1

    add-int/lit8 v10, v2, -0x1

    const-wide/16 v2, 0x0

    cmp-long v2, v12, v2

    const/4 v11, 0x0

    if-eqz v2, :cond_1

    if-eqz v14, :cond_1

    invoke-direct {v0, v10}, Lo1/h;->w(I)Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    move v8, v11

    goto :goto_1

    :cond_1
    :goto_0
    move v8, v15

    :goto_1
    new-instance v17, Ln1/i;

    iget-wide v3, v1, Lo1/e;->a:J

    iget-object v5, v1, Lo1/e;->b:Lb1/h;

    invoke-virtual/range {p1 .. p1}, Lo1/e;->d()Landroid/net/Uri;

    move-result-object v6

    invoke-virtual/range {p1 .. p1}, Lo1/e;->c()Ljava/util/Map;

    move-result-object v7

    move-object/from16 v2, v17

    move v15, v8

    move-object/from16 v30, v17

    move/from16 v17, v14

    move-object/from16 v14, v30

    move-wide/from16 v8, p2

    move/from16 v29, v10

    move-wide/from16 v10, p4

    invoke-direct/range {v2 .. v13}, Ln1/i;-><init>(JLb1/h;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    new-instance v2, Ln1/j;

    iget v3, v1, Lo1/e;->c:I

    iget v4, v0, Lo1/h;->b:I

    iget-object v5, v1, Lo1/e;->d:Landroidx/media3/common/a;

    iget v6, v1, Lo1/e;->e:I

    iget-object v7, v1, Lo1/e;->f:Ljava/lang/Object;

    iget-wide v8, v1, Lo1/e;->g:J

    invoke-static {v8, v9}, Ly0/n0;->j1(J)J

    move-result-wide v24

    iget-wide v8, v1, Lo1/e;->h:J

    invoke-static {v8, v9}, Ly0/n0;->j1(J)J

    move-result-wide v26

    move-object/from16 v18, v2

    move/from16 v19, v3

    move/from16 v20, v4

    move-object/from16 v21, v5

    move/from16 v22, v6

    move-object/from16 v23, v7

    invoke-direct/range {v18 .. v27}, Ln1/j;-><init>(IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    new-instance v3, Landroidx/media3/exoplayer/upstream/b$c;

    move-object/from16 v4, p6

    move/from16 v5, p7

    invoke-direct {v3, v14, v2, v4, v5}, Landroidx/media3/exoplayer/upstream/b$c;-><init>(Ln1/i;Ln1/j;Ljava/io/IOException;I)V

    iget-object v2, v0, Lo1/h;->f:Lo1/i;

    iget-object v5, v0, Lo1/h;->i:Landroidx/media3/exoplayer/upstream/b;

    invoke-interface {v2, v1, v15, v3, v5}, Lo1/i;->f(Lo1/e;ZLandroidx/media3/exoplayer/upstream/b$c;Landroidx/media3/exoplayer/upstream/b;)Z

    move-result v2

    if-eqz v2, :cond_4

    if-eqz v15, :cond_3

    sget-object v2, Landroidx/media3/exoplayer/upstream/Loader;->f:Landroidx/media3/exoplayer/upstream/Loader$c;

    if-eqz v17, :cond_5

    move/from16 v6, v29

    invoke-direct {v0, v6}, Lo1/h;->t(I)Lo1/a;

    move-result-object v6

    if-ne v6, v1, :cond_2

    const/4 v15, 0x1

    goto :goto_2

    :cond_2
    const/4 v15, 0x0

    :goto_2
    invoke-static {v15}, Ly0/a;->g(Z)V

    iget-object v6, v0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_5

    iget-wide v6, v0, Lo1/h;->u:J

    iput-wide v6, v0, Lo1/h;->t:J

    goto :goto_3

    :cond_3
    const-string v2, "ChunkSampleStream"

    const-string v6, "Ignoring attempt to cancel non-cancelable load."

    invoke-static {v2, v6}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    const/4 v2, 0x0

    :cond_5
    :goto_3
    if-nez v2, :cond_7

    iget-object v2, v0, Lo1/h;->i:Landroidx/media3/exoplayer/upstream/b;

    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/upstream/b;->a(Landroidx/media3/exoplayer/upstream/b$c;)J

    move-result-wide v2

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v6, v2, v6

    if-eqz v6, :cond_6

    const/4 v6, 0x0

    invoke-static {v6, v2, v3}, Landroidx/media3/exoplayer/upstream/Loader;->h(ZJ)Landroidx/media3/exoplayer/upstream/Loader$c;

    move-result-object v2

    goto :goto_4

    :cond_6
    sget-object v2, Landroidx/media3/exoplayer/upstream/Loader;->g:Landroidx/media3/exoplayer/upstream/Loader$c;

    :cond_7
    :goto_4
    invoke-virtual {v2}, Landroidx/media3/exoplayer/upstream/Loader$c;->c()Z

    move-result v3

    xor-int/lit8 v28, v3, 0x1

    iget-object v6, v0, Lo1/h;->h:Landroidx/media3/exoplayer/source/s$a;

    iget v7, v1, Lo1/e;->c:I

    iget v8, v0, Lo1/h;->b:I

    iget-object v9, v1, Lo1/e;->d:Landroidx/media3/common/a;

    iget v10, v1, Lo1/e;->e:I

    iget-object v11, v1, Lo1/e;->f:Ljava/lang/Object;

    iget-wide v12, v1, Lo1/e;->g:J

    iget-wide v4, v1, Lo1/e;->h:J

    move-object/from16 v16, v6

    move-object/from16 v17, v14

    move/from16 v18, v7

    move/from16 v19, v8

    move-object/from16 v20, v9

    move/from16 v21, v10

    move-object/from16 v22, v11

    move-wide/from16 v23, v12

    move-wide/from16 v25, v4

    move-object/from16 v27, p6

    invoke-virtual/range {v16 .. v28}, Landroidx/media3/exoplayer/source/s$a;->v(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    if-nez v3, :cond_8

    const/4 v3, 0x0

    iput-object v3, v0, Lo1/h;->q:Lo1/e;

    iget-object v3, v0, Lo1/h;->i:Landroidx/media3/exoplayer/upstream/b;

    iget-wide v4, v1, Lo1/e;->a:J

    invoke-interface {v3, v4, v5}, Landroidx/media3/exoplayer/upstream/b;->c(J)V

    iget-object v1, v0, Lo1/h;->g:Landroidx/media3/exoplayer/source/f0$a;

    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/source/f0$a;->e(Landroidx/media3/exoplayer/source/f0;)V

    :cond_8
    return-object v2
.end method

.method public F(Lo1/h$b;)V
    .locals 3

    .prologue
    iput-object p1, p0, Lo1/h;->s:Lo1/h$b;

    iget-object p1, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/e0;->R()V

    iget-object p1, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v2, p1, v1

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/e0;->R()V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/upstream/Loader;->m(Landroidx/media3/exoplayer/upstream/Loader$f;)V

    return-void
.end method

.method public H(J)V
    .locals 8

    .prologue
    iput-wide p1, p0, Lo1/h;->u:J

    invoke-virtual {p0}, Lo1/h;->y()Z

    move-result v0

    if-eqz v0, :cond_0

    iput-wide p1, p0, Lo1/h;->t:J

    return-void

    :cond_0
    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget-object v2, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v1, v2, :cond_3

    iget-object v2, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo1/a;

    iget-wide v3, v2, Lo1/e;->g:J

    cmp-long v3, v3, p1

    if-nez v3, :cond_1

    iget-wide v4, v2, Lo1/a;->k:J

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v4, v4, v6

    if-nez v4, :cond_1

    goto :goto_2

    :cond_1
    if-lez v3, :cond_2

    goto :goto_1

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    const/4 v2, 0x0

    :goto_2
    const/4 v1, 0x1

    if-eqz v2, :cond_4

    iget-object v3, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v2, v0}, Lo1/a;->g(I)I

    move-result v2

    invoke-virtual {v3, v2}, Landroidx/media3/exoplayer/source/e0;->Y(I)Z

    move-result v2

    goto :goto_4

    :cond_4
    iget-object v2, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {p0}, Lo1/h;->getNextLoadPositionUs()J

    move-result-wide v3

    cmp-long v3, p1, v3

    if-gez v3, :cond_5

    move v3, v1

    goto :goto_3

    :cond_5
    move v3, v0

    :goto_3
    invoke-virtual {v2, p1, p2, v3}, Landroidx/media3/exoplayer/source/e0;->Z(JZ)Z

    move-result v2

    :goto_4
    if-eqz v2, :cond_6

    iget-object v2, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/e0;->D()I

    move-result v2

    invoke-direct {p0, v2, v0}, Lo1/h;->E(II)I

    move-result v2

    iput v2, p0, Lo1/h;->v:I

    iget-object v2, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    array-length v3, v2

    :goto_5
    if-ge v0, v3, :cond_9

    aget-object v4, v2, v0

    invoke-virtual {v4, p1, p2, v1}, Landroidx/media3/exoplayer/source/e0;->Z(JZ)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    :cond_6
    iput-wide p1, p0, Lo1/h;->t:J

    iput-boolean v0, p0, Lo1/h;->x:Z

    iget-object p1, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    iput v0, p0, Lo1/h;->v:I

    iget-object p1, p0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result p1

    if-eqz p1, :cond_8

    iget-object p1, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/e0;->r()V

    iget-object p1, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    array-length p2, p1

    :goto_6
    if-ge v0, p2, :cond_7

    aget-object v1, p1, v0

    invoke-virtual {v1}, Landroidx/media3/exoplayer/source/e0;->r()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    :cond_7
    iget-object p1, p0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->f()V

    goto :goto_7

    :cond_8
    iget-object p1, p0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->g()V

    invoke-direct {p0}, Lo1/h;->G()V

    :cond_9
    :goto_7
    return-void
.end method

.method public I(JI)Lo1/h$a;
    .locals 2

    .prologue
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    array-length v1, v1

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Lo1/h;->c:[I

    aget v1, v1, v0

    if-ne v1, p3, :cond_0

    iget-object p3, p0, Lo1/h;->e:[Z

    aget-boolean p3, p3, v0

    const/4 v1, 0x1

    xor-int/2addr p3, v1

    invoke-static {p3}, Ly0/a;->g(Z)V

    iget-object p3, p0, Lo1/h;->e:[Z

    aput-boolean v1, p3, v0

    iget-object p3, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    aget-object p3, p3, v0

    invoke-virtual {p3, p1, p2, v1}, Landroidx/media3/exoplayer/source/e0;->Z(JZ)Z

    new-instance p1, Lo1/h$a;

    iget-object p2, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    aget-object p2, p2, v0

    invoke-direct {p1, p0, p0, p2, v0}, Lo1/h$a;-><init>(Lo1/h;Lo1/h;Landroidx/media3/exoplayer/source/e0;I)V

    return-object p1

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1
.end method

.method public a()V
    .locals 1

    .prologue
    iget-object v0, p0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->a()V

    iget-object v0, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/e0;->O()V

    iget-object v0, p0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lo1/h;->f:Lo1/i;

    invoke-interface {v0}, Lo1/i;->a()V

    :cond_0
    return-void
.end method

.method public b(Landroidx/media3/exoplayer/q1;)Z
    .locals 23

    .prologue
    move-object/from16 v0, p0

    iget-boolean v1, v0, Lo1/h;->x:Z

    const/4 v2, 0x0

    if-nez v1, :cond_8

    iget-object v1, v0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result v1

    if-nez v1, :cond_8

    iget-object v1, v0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/upstream/Loader;->i()Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_4

    :cond_0
    invoke-virtual/range {p0 .. p0}, Lo1/h;->y()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v3

    iget-wide v4, v0, Lo1/h;->t:J

    :goto_0
    move-object v10, v3

    move-wide v8, v4

    goto :goto_1

    :cond_1
    iget-object v3, v0, Lo1/h;->m:Ljava/util/List;

    invoke-direct/range {p0 .. p0}, Lo1/h;->v()Lo1/a;

    move-result-object v4

    iget-wide v4, v4, Lo1/e;->h:J

    goto :goto_0

    :goto_1
    iget-object v6, v0, Lo1/h;->f:Lo1/i;

    iget-object v11, v0, Lo1/h;->k:Lo1/g;

    move-object/from16 v7, p1

    invoke-interface/range {v6 .. v11}, Lo1/i;->g(Landroidx/media3/exoplayer/q1;JLjava/util/List;Lo1/g;)V

    iget-object v3, v0, Lo1/h;->k:Lo1/g;

    iget-boolean v4, v3, Lo1/g;->b:Z

    iget-object v5, v3, Lo1/g;->a:Lo1/e;

    invoke-virtual {v3}, Lo1/g;->a()V

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v3, 0x1

    if-eqz v4, :cond_2

    iput-wide v6, v0, Lo1/h;->t:J

    iput-boolean v3, v0, Lo1/h;->x:Z

    return v3

    :cond_2
    if-nez v5, :cond_3

    return v2

    :cond_3
    iput-object v5, v0, Lo1/h;->q:Lo1/e;

    invoke-direct {v0, v5}, Lo1/h;->x(Lo1/e;)Z

    move-result v4

    if-eqz v4, :cond_6

    move-object v4, v5

    check-cast v4, Lo1/a;

    if-eqz v1, :cond_5

    iget-wide v8, v4, Lo1/e;->g:J

    iget-wide v10, v0, Lo1/h;->t:J

    cmp-long v1, v8, v10

    if-eqz v1, :cond_4

    iget-object v1, v0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v1, v10, v11}, Landroidx/media3/exoplayer/source/e0;->b0(J)V

    iget-object v1, v0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    array-length v8, v1

    :goto_2
    if-ge v2, v8, :cond_4

    aget-object v9, v1, v2

    iget-wide v10, v0, Lo1/h;->t:J

    invoke-virtual {v9, v10, v11}, Landroidx/media3/exoplayer/source/e0;->b0(J)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_4
    iput-wide v6, v0, Lo1/h;->t:J

    :cond_5
    iget-object v1, v0, Lo1/h;->p:Lo1/c;

    invoke-virtual {v4, v1}, Lo1/a;->i(Lo1/c;)V

    iget-object v1, v0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_6
    instance-of v1, v5, Lo1/k;

    if-eqz v1, :cond_7

    move-object v1, v5

    check-cast v1, Lo1/k;

    iget-object v2, v0, Lo1/h;->p:Lo1/c;

    invoke-virtual {v1, v2}, Lo1/k;->e(Lo1/f$b;)V

    :cond_7
    :goto_3
    iget-object v1, v0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    iget-object v2, v0, Lo1/h;->i:Landroidx/media3/exoplayer/upstream/b;

    iget v4, v5, Lo1/e;->c:I

    invoke-interface {v2, v4}, Landroidx/media3/exoplayer/upstream/b;->b(I)I

    move-result v2

    invoke-virtual {v1, v5, v0, v2}, Landroidx/media3/exoplayer/upstream/Loader;->n(Landroidx/media3/exoplayer/upstream/Loader$e;Landroidx/media3/exoplayer/upstream/Loader$b;I)J

    move-result-wide v10

    iget-object v12, v0, Lo1/h;->h:Landroidx/media3/exoplayer/source/s$a;

    new-instance v13, Ln1/i;

    iget-wide v7, v5, Lo1/e;->a:J

    iget-object v9, v5, Lo1/e;->b:Lb1/h;

    move-object v6, v13

    invoke-direct/range {v6 .. v11}, Ln1/i;-><init>(JLb1/h;J)V

    iget v14, v5, Lo1/e;->c:I

    iget v15, v0, Lo1/h;->b:I

    iget-object v1, v5, Lo1/e;->d:Landroidx/media3/common/a;

    iget v2, v5, Lo1/e;->e:I

    iget-object v4, v5, Lo1/e;->f:Ljava/lang/Object;

    iget-wide v6, v5, Lo1/e;->g:J

    iget-wide v8, v5, Lo1/e;->h:J

    move-object/from16 v16, v1

    move/from16 v17, v2

    move-object/from16 v18, v4

    move-wide/from16 v19, v6

    move-wide/from16 v21, v8

    invoke-virtual/range {v12 .. v22}, Landroidx/media3/exoplayer/source/s$a;->z(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    return v3

    :cond_8
    :goto_4
    return v2
.end method

.method public c(JLandroidx/media3/exoplayer/v2;)J
    .locals 1

    iget-object v0, p0, Lo1/h;->f:Lo1/i;

    invoke-interface {v0, p1, p2, p3}, Lo1/i;->c(JLandroidx/media3/exoplayer/v2;)J

    move-result-wide p1

    return-wide p1
.end method

.method public d(J)I
    .locals 3

    .prologue
    invoke-virtual {p0}, Lo1/h;->y()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    iget-boolean v2, p0, Lo1/h;->x:Z

    invoke-virtual {v0, p1, p2, v2}, Landroidx/media3/exoplayer/source/e0;->F(JZ)I

    move-result p1

    iget-object p2, p0, Lo1/h;->w:Lo1/a;

    if-eqz p2, :cond_1

    invoke-virtual {p2, v1}, Lo1/a;->g(I)I

    move-result p2

    iget-object v0, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/e0;->D()I

    move-result v0

    sub-int/2addr p2, v0

    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    move-result p1

    :cond_1
    iget-object p2, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/source/e0;->e0(I)V

    invoke-direct {p0}, Lo1/h;->z()V

    return p1
.end method

.method public discardBuffer(JZ)V
    .locals 4

    .prologue
    invoke-virtual {p0}, Lo1/h;->y()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/e0;->y()I

    move-result v0

    iget-object v1, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, p2, p3, v2}, Landroidx/media3/exoplayer/source/e0;->q(JZZ)V

    iget-object p1, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/e0;->y()I

    move-result p1

    if-le p1, v0, :cond_1

    iget-object p2, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/e0;->z()J

    move-result-wide v0

    const/4 p2, 0x0

    :goto_0
    iget-object v2, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    array-length v3, v2

    if-ge p2, v3, :cond_1

    aget-object v2, v2, p2

    iget-object v3, p0, Lo1/h;->e:[Z

    aget-boolean v3, v3, p2

    invoke-virtual {v2, v0, v1, p3, v3}, Landroidx/media3/exoplayer/source/e0;->q(JZZ)V

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_1
    invoke-direct {p0, p1}, Lo1/h;->r(I)V

    return-void
.end method

.method public e(Landroidx/media3/exoplayer/n1;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 3

    .prologue
    invoke-virtual {p0}, Lo1/h;->y()Z

    move-result v0

    const/4 v1, -0x3

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lo1/h;->w:Lo1/a;

    if-eqz v0, :cond_1

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lo1/a;->g(I)I

    move-result v0

    iget-object v2, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/e0;->D()I

    move-result v2

    if-gt v0, v2, :cond_1

    return v1

    :cond_1
    invoke-direct {p0}, Lo1/h;->z()V

    iget-object v0, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    iget-boolean v1, p0, Lo1/h;->x:Z

    invoke-virtual {v0, p1, p2, p3, v1}, Landroidx/media3/exoplayer/source/e0;->S(Landroidx/media3/exoplayer/n1;Landroidx/media3/decoder/DecoderInputBuffer;IZ)I

    move-result p1

    return p1
.end method

.method public bridge synthetic f(Landroidx/media3/exoplayer/upstream/Loader$e;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 0

    check-cast p1, Lo1/e;

    invoke-virtual/range {p0 .. p7}, Lo1/h;->D(Lo1/e;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;

    move-result-object p1

    return-object p1
.end method

.method public getBufferedPositionUs()J
    .locals 4

    .prologue
    iget-boolean v0, p0, Lo1/h;->x:Z

    if-eqz v0, :cond_0

    const-wide/high16 v0, -0x8000000000000000L

    return-wide v0

    :cond_0
    invoke-virtual {p0}, Lo1/h;->y()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-wide v0, p0, Lo1/h;->t:J

    return-wide v0

    :cond_1
    iget-wide v0, p0, Lo1/h;->u:J

    invoke-direct {p0}, Lo1/h;->v()Lo1/a;

    move-result-object v2

    invoke-virtual {v2}, Lo1/l;->f()Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_0

    :cond_2
    iget-object v2, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v3, 0x1

    if-le v2, v3, :cond_3

    iget-object v2, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    add-int/lit8 v3, v3, -0x2

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo1/a;

    goto :goto_0

    :cond_3
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_4

    iget-wide v2, v2, Lo1/e;->h:J

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    :cond_4
    iget-object v2, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/e0;->A()J

    move-result-wide v2

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    return-wide v0
.end method

.method public getNextLoadPositionUs()J
    .locals 2

    .prologue
    invoke-virtual {p0}, Lo1/h;->y()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-wide v0, p0, Lo1/h;->t:J

    return-wide v0

    :cond_0
    iget-boolean v0, p0, Lo1/h;->x:Z

    if-eqz v0, :cond_1

    const-wide/high16 v0, -0x8000000000000000L

    goto :goto_0

    :cond_1
    invoke-direct {p0}, Lo1/h;->v()Lo1/a;

    move-result-object v0

    iget-wide v0, v0, Lo1/e;->h:J

    :goto_0
    return-wide v0
.end method

.method public h()V
    .locals 4

    .prologue
    iget-object v0, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/e0;->T()V

    iget-object v0, p0, Lo1/h;->o:[Landroidx/media3/exoplayer/source/e0;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/e0;->T()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lo1/h;->f:Lo1/i;

    invoke-interface {v0}, Lo1/i;->release()V

    iget-object v0, p0, Lo1/h;->s:Lo1/h$b;

    if-eqz v0, :cond_1

    invoke-interface {v0, p0}, Lo1/h$b;->a(Lo1/h;)V

    :cond_1
    return-void
.end method

.method public isLoading()Z
    .locals 1

    iget-object v0, p0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result v0

    return v0
.end method

.method public isReady()Z
    .locals 2

    .prologue
    invoke-virtual {p0}, Lo1/h;->y()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lo1/h;->n:Landroidx/media3/exoplayer/source/e0;

    iget-boolean v1, p0, Lo1/h;->x:Z

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/source/e0;->L(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public bridge synthetic k(Landroidx/media3/exoplayer/upstream/Loader$e;JJ)V
    .locals 0

    check-cast p1, Lo1/e;

    invoke-virtual/range {p0 .. p5}, Lo1/h;->C(Lo1/e;JJ)V

    return-void
.end method

.method public bridge synthetic l(Landroidx/media3/exoplayer/upstream/Loader$e;JJZ)V
    .locals 0

    check-cast p1, Lo1/e;

    invoke-virtual/range {p0 .. p6}, Lo1/h;->B(Lo1/e;JJZ)V

    return-void
.end method

.method public reevaluateBuffer(J)V
    .locals 3

    .prologue
    iget-object v0, p0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->i()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {p0}, Lo1/h;->y()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lo1/h;->q:Lo1/e;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo1/e;

    invoke-direct {p0, v0}, Lo1/h;->x(Lo1/e;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    invoke-direct {p0, v1}, Lo1/h;->w(I)Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    :cond_1
    iget-object v1, p0, Lo1/h;->f:Lo1/i;

    iget-object v2, p0, Lo1/h;->m:Ljava/util/List;

    invoke-interface {v1, p1, p2, v0, v2}, Lo1/i;->b(JLo1/e;Ljava/util/List;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lo1/h;->j:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->f()V

    invoke-direct {p0, v0}, Lo1/h;->x(Lo1/e;)Z

    move-result p1

    if-eqz p1, :cond_2

    check-cast v0, Lo1/a;

    iput-object v0, p0, Lo1/h;->w:Lo1/a;

    :cond_2
    return-void

    :cond_3
    iget-object v0, p0, Lo1/h;->f:Lo1/i;

    iget-object v1, p0, Lo1/h;->m:Ljava/util/List;

    invoke-interface {v0, p1, p2, v1}, Lo1/i;->i(JLjava/util/List;)I

    move-result p1

    iget-object p2, p0, Lo1/h;->l:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-ge p1, p2, :cond_4

    invoke-direct {p0, p1}, Lo1/h;->s(I)V

    :cond_4
    :goto_0
    return-void
.end method

.method public u()Lo1/i;
    .locals 1

    iget-object v0, p0, Lo1/h;->f:Lo1/i;

    return-object v0
.end method

.method y()Z
    .locals 4

    .prologue
    iget-wide v0, p0, Lo1/h;->t:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method
