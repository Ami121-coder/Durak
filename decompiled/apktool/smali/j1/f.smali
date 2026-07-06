.class public Lj1/f;
.super Landroidx/media3/exoplayer/n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lj1/f$a;,
        Lj1/f$b;
    }
.end annotation


# instance fields
.field private A:I

.field private B:I

.field private C:Landroidx/media3/common/a;

.field private D:Lj1/c;

.field private E:Landroidx/media3/decoder/DecoderInputBuffer;

.field private F:Lj1/d;

.field private G:Landroid/graphics/Bitmap;

.field private H:Z

.field private I:Lj1/f$b;

.field private J:Lj1/f$b;

.field private K:I

.field private final s:Lj1/c$a;

.field private final t:Landroidx/media3/decoder/DecoderInputBuffer;

.field private final u:Ljava/util/ArrayDeque;

.field private v:Z

.field private w:Z

.field private x:Lj1/f$a;

.field private y:J

.field private z:J


# direct methods
.method public constructor <init>(Lj1/c$a;Lj1/d;)V
    .locals 1

    const/4 v0, 0x4

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/n;-><init>(I)V

    iput-object p1, p0, Lj1/f;->s:Lj1/c$a;

    invoke-static {p2}, Lj1/f;->e0(Lj1/d;)Lj1/d;

    move-result-object p1

    iput-object p1, p0, Lj1/f;->F:Lj1/d;

    invoke-static {}, Landroidx/media3/decoder/DecoderInputBuffer;->s()Landroidx/media3/decoder/DecoderInputBuffer;

    move-result-object p1

    iput-object p1, p0, Lj1/f;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    sget-object p1, Lj1/f$a;->c:Lj1/f$a;

    iput-object p1, p0, Lj1/f;->x:Lj1/f$a;

    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, Lj1/f;->u:Ljava/util/ArrayDeque;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Lj1/f;->z:J

    iput-wide p1, p0, Lj1/f;->y:J

    const/4 p1, 0x0

    iput p1, p0, Lj1/f;->A:I

    const/4 p1, 0x1

    iput p1, p0, Lj1/f;->B:I

    return-void
.end method

.method private a0(Landroidx/media3/common/a;)Z
    .locals 1

    .prologue
    iget-object v0, p0, Lj1/f;->s:Lj1/c$a;

    invoke-interface {v0, p1}, Lj1/c$a;->a(Landroidx/media3/common/a;)I

    move-result p1

    const/4 v0, 0x4

    invoke-static {v0}, Landroidx/media3/exoplayer/r2;->a(I)I

    move-result v0

    if-eq p1, v0, :cond_1

    const/4 v0, 0x3

    invoke-static {v0}, Landroidx/media3/exoplayer/r2;->a(I)I

    move-result v0

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method private b0(I)Landroid/graphics/Bitmap;
    .locals 4

    iget-object v0, p0, Lj1/f;->G:Landroid/graphics/Bitmap;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lj1/f;->G:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    iget-object v1, p0, Lj1/f;->C:Landroidx/media3/common/a;

    invoke-static {v1}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/common/a;

    iget v1, v1, Landroidx/media3/common/a;->I:I

    div-int/2addr v0, v1

    iget-object v1, p0, Lj1/f;->G:Landroid/graphics/Bitmap;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    iget-object v2, p0, Lj1/f;->C:Landroidx/media3/common/a;

    invoke-static {v2}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/common/a;

    iget v2, v2, Landroidx/media3/common/a;->J:I

    div-int/2addr v1, v2

    iget-object v2, p0, Lj1/f;->C:Landroidx/media3/common/a;

    iget v2, v2, Landroidx/media3/common/a;->I:I

    rem-int v3, p1, v2

    mul-int/2addr v3, v0

    div-int/2addr p1, v2

    mul-int/2addr p1, v1

    iget-object v2, p0, Lj1/f;->G:Landroid/graphics/Bitmap;

    invoke-static {v2, v3, p1, v0, v1}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    move-result-object p1

    return-object p1
.end method

.method private c0(JJ)Z
    .locals 13

    .prologue
    move-object v8, p0

    iget-object v0, v8, Lj1/f;->G:Landroid/graphics/Bitmap;

    const/4 v9, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v8, Lj1/f;->I:Lj1/f$b;

    if-nez v0, :cond_0

    return v9

    :cond_0
    iget v0, v8, Lj1/f;->B:I

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->getState()I

    move-result v0

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    return v9

    :cond_1
    iget-object v0, v8, Lj1/f;->G:Landroid/graphics/Bitmap;

    const/4 v10, 0x3

    const/4 v11, 0x1

    if-nez v0, :cond_6

    iget-object v0, v8, Lj1/f;->D:Lj1/c;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v8, Lj1/f;->D:Lj1/c;

    invoke-interface {v0}, Lj1/c;->a()Lj1/e;

    move-result-object v0

    if-nez v0, :cond_2

    return v9

    :cond_2
    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj1/e;

    invoke-virtual {v1}, Ld1/a;->j()Z

    move-result v1

    if-eqz v1, :cond_5

    iget v1, v8, Lj1/f;->A:I

    if-ne v1, v10, :cond_3

    invoke-direct {p0}, Lj1/f;->l0()V

    iget-object v0, v8, Lj1/f;->C:Landroidx/media3/common/a;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-direct {p0}, Lj1/f;->f0()V

    goto :goto_0

    :cond_3
    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj1/e;

    invoke-virtual {v0}, Ld1/h;->o()V

    iget-object v0, v8, Lj1/f;->u:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_4

    iput-boolean v11, v8, Lj1/f;->w:Z

    :cond_4
    :goto_0
    return v9

    :cond_5
    iget-object v1, v0, Lj1/e;->f:Landroid/graphics/Bitmap;

    const-string v2, "Non-EOS buffer came back from the decoder without bitmap."

    invoke-static {v1, v2}, Ly0/a;->j(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Lj1/e;->f:Landroid/graphics/Bitmap;

    iput-object v1, v8, Lj1/f;->G:Landroid/graphics/Bitmap;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj1/e;

    invoke-virtual {v0}, Ld1/h;->o()V

    :cond_6
    iget-boolean v0, v8, Lj1/f;->H:Z

    if-eqz v0, :cond_e

    iget-object v0, v8, Lj1/f;->G:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_e

    iget-object v0, v8, Lj1/f;->I:Lj1/f$b;

    if-eqz v0, :cond_e

    iget-object v0, v8, Lj1/f;->C:Landroidx/media3/common/a;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v8, Lj1/f;->C:Landroidx/media3/common/a;

    iget v1, v0, Landroidx/media3/common/a;->I:I

    if-ne v1, v11, :cond_7

    iget v2, v0, Landroidx/media3/common/a;->J:I

    if-eq v2, v11, :cond_8

    :cond_7
    const/4 v2, -0x1

    if-eq v1, v2, :cond_8

    iget v0, v0, Landroidx/media3/common/a;->J:I

    if-eq v0, v2, :cond_8

    move v12, v11

    goto :goto_1

    :cond_8
    move v12, v9

    :goto_1
    iget-object v0, v8, Lj1/f;->I:Lj1/f$b;

    invoke-virtual {v0}, Lj1/f$b;->d()Z

    move-result v0

    if-nez v0, :cond_a

    iget-object v0, v8, Lj1/f;->I:Lj1/f$b;

    if-eqz v12, :cond_9

    invoke-virtual {v0}, Lj1/f$b;->c()I

    move-result v1

    invoke-direct {p0, v1}, Lj1/f;->b0(I)Landroid/graphics/Bitmap;

    move-result-object v1

    goto :goto_2

    :cond_9
    iget-object v1, v8, Lj1/f;->G:Landroid/graphics/Bitmap;

    invoke-static {v1}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/Bitmap;

    :goto_2
    invoke-virtual {v0, v1}, Lj1/f$b;->e(Landroid/graphics/Bitmap;)V

    :cond_a
    iget-object v0, v8, Lj1/f;->I:Lj1/f$b;

    invoke-virtual {v0}, Lj1/f$b;->b()Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Landroid/graphics/Bitmap;

    iget-object v0, v8, Lj1/f;->I:Lj1/f$b;

    invoke-virtual {v0}, Lj1/f$b;->a()J

    move-result-wide v6

    move-object v0, p0

    move-wide v1, p1

    move-wide/from16 v3, p3

    invoke-virtual/range {v0 .. v7}, Lj1/f;->k0(JJLandroid/graphics/Bitmap;J)Z

    move-result v0

    if-nez v0, :cond_b

    return v9

    :cond_b
    iget-object v0, v8, Lj1/f;->I:Lj1/f$b;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj1/f$b;

    invoke-virtual {v0}, Lj1/f$b;->a()J

    move-result-wide v0

    invoke-direct {p0, v0, v1}, Lj1/f;->j0(J)V

    iput v10, v8, Lj1/f;->B:I

    const/4 v0, 0x0

    if-eqz v12, :cond_c

    iget-object v1, v8, Lj1/f;->I:Lj1/f$b;

    invoke-static {v1}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj1/f$b;

    invoke-virtual {v1}, Lj1/f$b;->c()I

    move-result v1

    iget-object v2, v8, Lj1/f;->C:Landroidx/media3/common/a;

    invoke-static {v2}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/common/a;

    iget v2, v2, Landroidx/media3/common/a;->J:I

    iget-object v3, v8, Lj1/f;->C:Landroidx/media3/common/a;

    invoke-static {v3}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/common/a;

    iget v3, v3, Landroidx/media3/common/a;->I:I

    mul-int/2addr v2, v3

    sub-int/2addr v2, v11

    if-ne v1, v2, :cond_d

    :cond_c
    iput-object v0, v8, Lj1/f;->G:Landroid/graphics/Bitmap;

    :cond_d
    iget-object v1, v8, Lj1/f;->J:Lj1/f$b;

    iput-object v1, v8, Lj1/f;->I:Lj1/f$b;

    iput-object v0, v8, Lj1/f;->J:Lj1/f$b;

    return v11

    :cond_e
    return v9
.end method

.method private d0(J)Z
    .locals 7

    .prologue
    iget-boolean v0, p0, Lj1/f;->H:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lj1/f;->I:Lj1/f$b;

    if-eqz v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->G()Landroidx/media3/exoplayer/n1;

    move-result-object v0

    iget-object v2, p0, Lj1/f;->D:Lj1/c;

    if-eqz v2, :cond_c

    iget v3, p0, Lj1/f;->A:I

    const/4 v4, 0x3

    if-eq v3, v4, :cond_c

    iget-boolean v3, p0, Lj1/f;->v:Z

    if-eqz v3, :cond_1

    goto/16 :goto_3

    :cond_1
    iget-object v3, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    if-nez v3, :cond_2

    invoke-interface {v2}, Ld1/g;->e()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/decoder/DecoderInputBuffer;

    iput-object v2, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    if-nez v2, :cond_2

    return v1

    :cond_2
    iget v2, p0, Lj1/f;->A:I

    const/4 v3, 0x2

    const/4 v5, 0x0

    if-ne v2, v3, :cond_3

    iget-object p1, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-static {p1}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    const/4 p2, 0x4

    invoke-virtual {p1, p2}, Ld1/a;->n(I)V

    iget-object p1, p0, Lj1/f;->D:Lj1/c;

    invoke-static {p1}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lj1/c;

    iget-object p2, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-interface {p1, p2}, Lj1/c;->f(Landroidx/media3/decoder/DecoderInputBuffer;)V

    iput-object v5, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    iput v4, p0, Lj1/f;->A:I

    return v1

    :cond_3
    iget-object v2, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-virtual {p0, v0, v2, v1}, Landroidx/media3/exoplayer/n;->X(Landroidx/media3/exoplayer/n1;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    move-result v2

    const/4 v4, -0x5

    const/4 v6, 0x1

    if-eq v2, v4, :cond_b

    const/4 v0, -0x4

    if-eq v2, v0, :cond_5

    const/4 p1, -0x3

    if-ne v2, p1, :cond_4

    return v1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :cond_5
    iget-object v0, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-virtual {v0}, Landroidx/media3/decoder/DecoderInputBuffer;->q()V

    iget-object v0, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    iget-object v0, v0, Landroidx/media3/decoder/DecoderInputBuffer;->e:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    if-gtz v0, :cond_7

    iget-object v0, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-virtual {v0}, Ld1/a;->j()Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_0

    :cond_6
    move v0, v1

    goto :goto_1

    :cond_7
    :goto_0
    move v0, v6

    :goto_1
    if-eqz v0, :cond_8

    iget-object v2, p0, Lj1/f;->D:Lj1/c;

    invoke-static {v2}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lj1/c;

    iget-object v3, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-static {v3}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-interface {v2, v3}, Lj1/c;->f(Landroidx/media3/decoder/DecoderInputBuffer;)V

    iput v1, p0, Lj1/f;->K:I

    :cond_8
    iget-object v2, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-static {v2}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-direct {p0, p1, p2, v2}, Lj1/f;->i0(JLandroidx/media3/decoder/DecoderInputBuffer;)V

    iget-object p1, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-static {p1}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-virtual {p1}, Ld1/a;->j()Z

    move-result p1

    if-eqz p1, :cond_9

    iput-boolean v6, p0, Lj1/f;->v:Z

    iput-object v5, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    return v1

    :cond_9
    iget-wide p1, p0, Lj1/f;->z:J

    iget-object v1, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-static {v1}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/decoder/DecoderInputBuffer;

    iget-wide v1, v1, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    invoke-static {p1, p2, v1, v2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p1

    iput-wide p1, p0, Lj1/f;->z:J

    if-eqz v0, :cond_a

    iput-object v5, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    goto :goto_2

    :cond_a
    iget-object p1, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-static {p1}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-virtual {p1}, Landroidx/media3/decoder/DecoderInputBuffer;->g()V

    :goto_2
    iget-boolean p1, p0, Lj1/f;->H:Z

    xor-int/2addr p1, v6

    return p1

    :cond_b
    iget-object p1, v0, Landroidx/media3/exoplayer/n1;->b:Landroidx/media3/common/a;

    invoke-static {p1}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/a;

    iput-object p1, p0, Lj1/f;->C:Landroidx/media3/common/a;

    iput v3, p0, Lj1/f;->A:I

    return v6

    :cond_c
    :goto_3
    return v1
.end method

.method private static e0(Lj1/d;)Lj1/d;
    .locals 0

    .prologue
    if-nez p0, :cond_0

    sget-object p0, Lj1/d;->a:Lj1/d;

    :cond_0
    return-object p0
.end method

.method private f0()V
    .locals 3

    .prologue
    iget-object v0, p0, Lj1/f;->C:Landroidx/media3/common/a;

    invoke-direct {p0, v0}, Lj1/f;->a0(Landroidx/media3/common/a;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lj1/f;->D:Lj1/c;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ld1/g;->release()V

    :cond_0
    iget-object v0, p0, Lj1/f;->s:Lj1/c$a;

    invoke-interface {v0}, Lj1/c$a;->b()Lj1/c;

    move-result-object v0

    iput-object v0, p0, Lj1/f;->D:Lj1/c;

    return-void

    :cond_1
    new-instance v0, Landroidx/media3/exoplayer/image/ImageDecoderException;

    const-string v1, "Provided decoder factory can\'t create decoder for format."

    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/image/ImageDecoderException;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lj1/f;->C:Landroidx/media3/common/a;

    const/16 v2, 0xfa5

    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/n;->C(Ljava/lang/Throwable;Landroidx/media3/common/a;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    throw v0
.end method

.method private g0(Lj1/f$b;)Z
    .locals 3

    .prologue
    iget-object v0, p0, Lj1/f;->C:Landroidx/media3/common/a;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/a;

    iget v0, v0, Landroidx/media3/common/a;->I:I

    const/4 v1, 0x1

    const/4 v2, -0x1

    if-eq v0, v2, :cond_1

    iget-object v0, p0, Lj1/f;->C:Landroidx/media3/common/a;

    iget v0, v0, Landroidx/media3/common/a;->J:I

    if-eq v0, v2, :cond_1

    invoke-virtual {p1}, Lj1/f$b;->c()I

    move-result p1

    iget-object v0, p0, Lj1/f;->C:Landroidx/media3/common/a;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/a;

    iget v0, v0, Landroidx/media3/common/a;->J:I

    iget-object v2, p0, Lj1/f;->C:Landroidx/media3/common/a;

    iget v2, v2, Landroidx/media3/common/a;->I:I

    mul-int/2addr v0, v2

    sub-int/2addr v0, v1

    if-ne p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :cond_1
    :goto_0
    return v1
.end method

.method private h0(I)V
    .locals 1

    iget v0, p0, Lj1/f;->B:I

    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, p0, Lj1/f;->B:I

    return-void
.end method

.method private i0(JLandroidx/media3/decoder/DecoderInputBuffer;)V
    .locals 8

    .prologue
    invoke-virtual {p3}, Ld1/a;->j()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iput-boolean v1, p0, Lj1/f;->H:Z

    return-void

    :cond_0
    new-instance v0, Lj1/f$b;

    iget v2, p0, Lj1/f;->K:I

    iget-wide v3, p3, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    invoke-direct {v0, v2, v3, v4}, Lj1/f$b;-><init>(IJ)V

    iput-object v0, p0, Lj1/f;->J:Lj1/f$b;

    iget p3, p0, Lj1/f;->K:I

    add-int/2addr p3, v1

    iput p3, p0, Lj1/f;->K:I

    iget-boolean p3, p0, Lj1/f;->H:Z

    if-nez p3, :cond_5

    invoke-virtual {v0}, Lj1/f$b;->a()J

    move-result-wide v2

    const-wide/16 v4, 0x7530

    sub-long v6, v2, v4

    cmp-long p3, v6, p1

    const/4 v0, 0x0

    if-gtz p3, :cond_1

    add-long/2addr v4, v2

    cmp-long p3, p1, v4

    if-gtz p3, :cond_1

    move p3, v1

    goto :goto_0

    :cond_1
    move p3, v0

    :goto_0
    iget-object v4, p0, Lj1/f;->I:Lj1/f$b;

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Lj1/f$b;->a()J

    move-result-wide v4

    cmp-long v4, v4, p1

    if-gtz v4, :cond_2

    cmp-long p1, p1, v2

    if-gez p1, :cond_2

    move p1, v1

    goto :goto_1

    :cond_2
    move p1, v0

    :goto_1
    iget-object p2, p0, Lj1/f;->J:Lj1/f$b;

    invoke-static {p2}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lj1/f$b;

    invoke-direct {p0, p2}, Lj1/f;->g0(Lj1/f$b;)Z

    move-result p2

    if-nez p3, :cond_4

    if-nez p1, :cond_4

    if-eqz p2, :cond_3

    goto :goto_2

    :cond_3
    move v1, v0

    :cond_4
    :goto_2
    iput-boolean v1, p0, Lj1/f;->H:Z

    if-eqz p1, :cond_5

    if-nez p3, :cond_5

    return-void

    :cond_5
    iget-object p1, p0, Lj1/f;->J:Lj1/f$b;

    iput-object p1, p0, Lj1/f;->I:Lj1/f$b;

    const/4 p1, 0x0

    iput-object p1, p0, Lj1/f;->J:Lj1/f$b;

    return-void
.end method

.method private j0(J)V
    .locals 2

    .prologue
    iput-wide p1, p0, Lj1/f;->y:J

    :goto_0
    iget-object v0, p0, Lj1/f;->u:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lj1/f;->u:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj1/f$a;

    iget-wide v0, v0, Lj1/f$a;->a:J

    cmp-long v0, p1, v0

    if-ltz v0, :cond_0

    iget-object v0, p0, Lj1/f;->u:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj1/f$a;

    iput-object v0, p0, Lj1/f;->x:Lj1/f$a;

    goto :goto_0

    :cond_0
    return-void
.end method

.method private l0()V
    .locals 3

    .prologue
    const/4 v0, 0x0

    iput-object v0, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    const/4 v1, 0x0

    iput v1, p0, Lj1/f;->A:I

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v1, p0, Lj1/f;->z:J

    iget-object v1, p0, Lj1/f;->D:Lj1/c;

    if-eqz v1, :cond_0

    invoke-interface {v1}, Ld1/g;->release()V

    iput-object v0, p0, Lj1/f;->D:Lj1/c;

    :cond_0
    return-void
.end method

.method private m0(Lj1/d;)V
    .locals 0

    invoke-static {p1}, Lj1/f;->e0(Lj1/d;)Lj1/d;

    move-result-object p1

    iput-object p1, p0, Lj1/f;->F:Lj1/d;

    return-void
.end method

.method private n0()Z
    .locals 4

    .prologue
    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->getState()I

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v0, v1, :cond_0

    move v0, v3

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    iget v1, p0, Lj1/f;->B:I

    if-eqz v1, :cond_3

    if-eq v1, v3, :cond_2

    const/4 v0, 0x3

    if-ne v1, v0, :cond_1

    return v2

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_2
    return v3

    :cond_3
    return v0
.end method


# virtual methods
.method protected M()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lj1/f;->C:Landroidx/media3/common/a;

    sget-object v0, Lj1/f$a;->c:Lj1/f$a;

    iput-object v0, p0, Lj1/f;->x:Lj1/f$a;

    iget-object v0, p0, Lj1/f;->u:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    invoke-direct {p0}, Lj1/f;->l0()V

    iget-object v0, p0, Lj1/f;->F:Lj1/d;

    invoke-interface {v0}, Lj1/d;->a()V

    return-void
.end method

.method protected N(ZZ)V
    .locals 0

    iput p2, p0, Lj1/f;->B:I

    return-void
.end method

.method protected P(JZ)V
    .locals 0

    .prologue
    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lj1/f;->h0(I)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lj1/f;->w:Z

    iput-boolean p1, p0, Lj1/f;->v:Z

    const/4 p2, 0x0

    iput-object p2, p0, Lj1/f;->G:Landroid/graphics/Bitmap;

    iput-object p2, p0, Lj1/f;->I:Lj1/f$b;

    iput-object p2, p0, Lj1/f;->J:Lj1/f$b;

    iput-boolean p1, p0, Lj1/f;->H:Z

    iput-object p2, p0, Lj1/f;->E:Landroidx/media3/decoder/DecoderInputBuffer;

    iget-object p1, p0, Lj1/f;->D:Lj1/c;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ld1/g;->flush()V

    :cond_0
    iget-object p1, p0, Lj1/f;->u:Ljava/util/ArrayDeque;

    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    return-void
.end method

.method protected Q()V
    .locals 0

    invoke-direct {p0}, Lj1/f;->l0()V

    return-void
.end method

.method protected S()V
    .locals 1

    invoke-direct {p0}, Lj1/f;->l0()V

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lj1/f;->h0(I)V

    return-void
.end method

.method protected V([Landroidx/media3/common/a;JJLandroidx/media3/exoplayer/source/r$b;)V
    .locals 4

    .prologue
    invoke-super/range {p0 .. p6}, Landroidx/media3/exoplayer/n;->V([Landroidx/media3/common/a;JJLandroidx/media3/exoplayer/source/r$b;)V

    iget-object p1, p0, Lj1/f;->x:Lj1/f$a;

    iget-wide p1, p1, Lj1/f$a;->b:J

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, p1, v0

    if-eqz p1, :cond_1

    iget-object p1, p0, Lj1/f;->u:Ljava/util/ArrayDeque;

    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-wide p1, p0, Lj1/f;->z:J

    cmp-long p3, p1, v0

    if-eqz p3, :cond_1

    iget-wide v2, p0, Lj1/f;->y:J

    cmp-long p3, v2, v0

    if-eqz p3, :cond_0

    cmp-long p1, v2, p1

    if-ltz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lj1/f;->u:Ljava/util/ArrayDeque;

    new-instance p2, Lj1/f$a;

    iget-wide v0, p0, Lj1/f;->z:J

    invoke-direct {p2, v0, v1, p4, p5}, Lj1/f$a;-><init>(JJ)V

    invoke-virtual {p1, p2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    :goto_0
    new-instance p1, Lj1/f$a;

    invoke-direct {p1, v0, v1, p4, p5}, Lj1/f$a;-><init>(JJ)V

    iput-object p1, p0, Lj1/f;->x:Lj1/f$a;

    :goto_1
    return-void
.end method

.method public a(Landroidx/media3/common/a;)I
    .locals 1

    iget-object v0, p0, Lj1/f;->s:Lj1/c$a;

    invoke-interface {v0, p1}, Lj1/c$a;->a(Landroidx/media3/common/a;)I

    move-result p1

    return p1
.end method

.method public e(JJ)V
    .locals 3

    .prologue
    iget-boolean v0, p0, Lj1/f;->w:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lj1/f;->C:Landroidx/media3/common/a;

    if-nez v0, :cond_3

    invoke-virtual {p0}, Landroidx/media3/exoplayer/n;->G()Landroidx/media3/exoplayer/n1;

    move-result-object v0

    iget-object v1, p0, Lj1/f;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-virtual {v1}, Landroidx/media3/decoder/DecoderInputBuffer;->g()V

    iget-object v1, p0, Lj1/f;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    const/4 v2, 0x2

    invoke-virtual {p0, v0, v1, v2}, Landroidx/media3/exoplayer/n;->X(Landroidx/media3/exoplayer/n1;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    move-result v1

    const/4 v2, -0x5

    if-ne v1, v2, :cond_1

    iget-object v0, v0, Landroidx/media3/exoplayer/n1;->b:Landroidx/media3/common/a;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/a;

    iput-object v0, p0, Lj1/f;->C:Landroidx/media3/common/a;

    invoke-direct {p0}, Lj1/f;->f0()V

    goto :goto_0

    :cond_1
    const/4 p1, -0x4

    if-ne v1, p1, :cond_2

    iget-object p1, p0, Lj1/f;->t:Landroidx/media3/decoder/DecoderInputBuffer;

    invoke-virtual {p1}, Ld1/a;->j()Z

    move-result p1

    invoke-static {p1}, Ly0/a;->g(Z)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lj1/f;->v:Z

    iput-boolean p1, p0, Lj1/f;->w:Z

    :cond_2
    return-void

    :cond_3
    :goto_0
    :try_start_0
    const-string v0, "drainAndFeedDecoder"

    invoke-static {v0}, Ly0/h0;->a(Ljava/lang/String;)V

    :goto_1
    invoke-direct {p0, p1, p2, p3, p4}, Lj1/f;->c0(JJ)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_1

    :cond_4
    :goto_2
    invoke-direct {p0, p1, p2}, Lj1/f;->d0(J)Z

    move-result p3

    if-eqz p3, :cond_5

    goto :goto_2

    :cond_5
    invoke-static {}, Ly0/h0;->b()V
    :try_end_0
    .catch Landroidx/media3/exoplayer/image/ImageDecoderException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const/4 p2, 0x0

    const/16 p3, 0xfa3

    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/exoplayer/n;->C(Ljava/lang/Throwable;Landroidx/media3/common/a;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    throw p1
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "ImageRenderer"

    return-object v0
.end method

.method public handleMessage(ILjava/lang/Object;)V
    .locals 1

    .prologue
    const/16 v0, 0xf

    if-eq p1, v0, :cond_0

    invoke-super {p0, p1, p2}, Landroidx/media3/exoplayer/n;->handleMessage(ILjava/lang/Object;)V

    goto :goto_1

    :cond_0
    instance-of p1, p2, Lj1/d;

    if-eqz p1, :cond_1

    check-cast p2, Lj1/d;

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    :goto_0
    invoke-direct {p0, p2}, Lj1/f;->m0(Lj1/d;)V

    :goto_1
    return-void
.end method

.method public isEnded()Z
    .locals 1

    iget-boolean v0, p0, Lj1/f;->w:Z

    return v0
.end method

.method public isReady()Z
    .locals 2

    .prologue
    iget v0, p0, Lj1/f;->B:I

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lj1/f;->H:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method protected k0(JJLandroid/graphics/Bitmap;J)Z
    .locals 0

    .prologue
    sub-long p1, p6, p1

    invoke-direct {p0}, Lj1/f;->n0()Z

    move-result p3

    if-nez p3, :cond_1

    const-wide/16 p3, 0x7530

    cmp-long p1, p1, p3

    if-gez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    iget-object p1, p0, Lj1/f;->F:Lj1/d;

    iget-object p2, p0, Lj1/f;->x:Lj1/f$a;

    iget-wide p2, p2, Lj1/f$a;->b:J

    sub-long/2addr p6, p2

    invoke-interface {p1, p6, p7, p5}, Lj1/d;->b(JLandroid/graphics/Bitmap;)V

    const/4 p1, 0x1

    return p1
.end method
