.class final Landroidx/media3/exoplayer/source/u$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq1/y;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final a:Lq1/y;

.field private final b:Lv0/c0;


# direct methods
.method public constructor <init>(Lq1/y;Lv0/c0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    iput-object p2, p0, Landroidx/media3/exoplayer/source/u$a;->b:Lv0/c0;

    return-void
.end method


# virtual methods
.method public a(IJ)Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0, p1, p2, p3}, Lq1/y;->a(IJ)Z

    move-result p1

    return p1
.end method

.method public b(Landroidx/media3/common/a;)I
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/u$a;->b:Lv0/c0;

    invoke-virtual {v1, p1}, Lv0/c0;->b(Landroidx/media3/common/a;)I

    move-result p1

    invoke-interface {v0, p1}, Lq1/b0;->k(I)I

    move-result p1

    return p1
.end method

.method public c()I
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0}, Lq1/y;->c()I

    move-result v0

    return v0
.end method

.method public d(JJJLjava/util/List;[Lo1/m;)V
    .locals 10

    move-object v0, p0

    iget-object v1, v0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    move-wide v2, p1

    move-wide v4, p3

    move-wide v6, p5

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    invoke-interface/range {v1 .. v9}, Lq1/y;->d(JJJLjava/util/List;[Lo1/m;)V

    return-void
.end method

.method public disable()V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0}, Lq1/y;->disable()V

    return-void
.end method

.method public e(I)Landroidx/media3/common/a;
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->b:Lv0/c0;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v1, p1}, Lq1/b0;->f(I)I

    move-result p1

    invoke-virtual {v0, p1}, Lv0/c0;->a(I)Landroidx/media3/common/a;

    move-result-object p1

    return-object p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Landroidx/media3/exoplayer/source/u$a;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Landroidx/media3/exoplayer/source/u$a;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    iget-object v3, p1, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Landroidx/media3/exoplayer/source/u$a;->b:Lv0/c0;

    iget-object p1, p1, Landroidx/media3/exoplayer/source/u$a;->b:Lv0/c0;

    invoke-virtual {v1, p1}, Lv0/c0;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    move v0, v2

    :goto_0
    return v0
.end method

.method public f(I)I
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0, p1}, Lq1/b0;->f(I)I

    move-result p1

    return p1
.end method

.method public g(IJ)Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0, p1, p2, p3}, Lq1/y;->g(IJ)Z

    move-result p1

    return p1
.end method

.method public h(F)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0, p1}, Lq1/y;->h(F)V

    return-void
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->b:Lv0/c0;

    invoke-virtual {v0}, Lv0/c0;->hashCode()I

    move-result v0

    const/16 v1, 0x20f

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    add-int/2addr v1, v0

    return v1
.end method

.method public i()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0}, Lq1/y;->i()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public j()V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0}, Lq1/y;->j()V

    return-void
.end method

.method public k(I)I
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0, p1}, Lq1/b0;->k(I)I

    move-result p1

    return p1
.end method

.method public l()Lv0/c0;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->b:Lv0/c0;

    return-object v0
.end method

.method public length()I
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0}, Lq1/b0;->length()I

    move-result v0

    return v0
.end method

.method public m(Z)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0, p1}, Lq1/y;->m(Z)V

    return-void
.end method

.method public n()V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0}, Lq1/y;->n()V

    return-void
.end method

.method public o(JLo1/e;Ljava/util/List;)Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0, p1, p2, p3, p4}, Lq1/y;->o(JLo1/e;Ljava/util/List;)Z

    move-result p1

    return p1
.end method

.method public p(JLjava/util/List;)I
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0, p1, p2, p3}, Lq1/y;->p(JLjava/util/List;)I

    move-result p1

    return p1
.end method

.method public q()I
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0}, Lq1/y;->q()I

    move-result v0

    return v0
.end method

.method public r()Landroidx/media3/common/a;
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->b:Lv0/c0;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v1}, Lq1/y;->q()I

    move-result v1

    invoke-virtual {v0, v1}, Lv0/c0;->a(I)Landroidx/media3/common/a;

    move-result-object v0

    return-object v0
.end method

.method public s()I
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0}, Lq1/y;->s()I

    move-result v0

    return v0
.end method

.method public t()V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/u$a;->a:Lq1/y;

    invoke-interface {v0}, Lq1/y;->t()V

    return-void
.end method
