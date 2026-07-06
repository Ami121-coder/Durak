.class final Lz2/b$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lz2/b$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz2/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field private final a:Lv1/t;

.field private final b:Lv1/s0;

.field private final c:Lz2/c;

.field private final d:Landroidx/media3/common/a;

.field private final e:I

.field private f:J

.field private g:I

.field private h:J


# direct methods
.method public constructor <init>(Lv1/t;Lv1/s0;Lz2/c;Ljava/lang/String;I)V
    .locals 1

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz2/b$c;->a:Lv1/t;

    iput-object p2, p0, Lz2/b$c;->b:Lv1/s0;

    iput-object p3, p0, Lz2/b$c;->c:Lz2/c;

    iget p1, p3, Lz2/c;->b:I

    iget p2, p3, Lz2/c;->f:I

    mul-int/2addr p1, p2

    div-int/lit8 p1, p1, 0x8

    iget p2, p3, Lz2/c;->e:I

    if-ne p2, p1, :cond_0

    iget p2, p3, Lz2/c;->c:I

    mul-int v0, p2, p1

    mul-int/lit8 v0, v0, 0x8

    mul-int/2addr p2, p1

    div-int/lit8 p2, p2, 0xa

    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lz2/b$c;->e:I

    new-instance p2, Landroidx/media3/common/a$b;

    invoke-direct {p2}, Landroidx/media3/common/a$b;-><init>()V

    invoke-virtual {p2, p4}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object p2

    invoke-virtual {p2, v0}, Landroidx/media3/common/a$b;->M(I)Landroidx/media3/common/a$b;

    move-result-object p2

    invoke-virtual {p2, v0}, Landroidx/media3/common/a$b;->j0(I)Landroidx/media3/common/a$b;

    move-result-object p2

    invoke-virtual {p2, p1}, Landroidx/media3/common/a$b;->f0(I)Landroidx/media3/common/a$b;

    move-result-object p1

    iget p2, p3, Lz2/c;->b:I

    invoke-virtual {p1, p2}, Landroidx/media3/common/a$b;->N(I)Landroidx/media3/common/a$b;

    move-result-object p1

    iget p2, p3, Lz2/c;->c:I

    invoke-virtual {p1, p2}, Landroidx/media3/common/a$b;->p0(I)Landroidx/media3/common/a$b;

    move-result-object p1

    invoke-virtual {p1, p5}, Landroidx/media3/common/a$b;->i0(I)Landroidx/media3/common/a$b;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object p1

    iput-object p1, p0, Lz2/b$c;->d:Landroidx/media3/common/a;

    return-void

    :cond_0
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p4, "Expected block size: "

    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, "; got: "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, p3, Lz2/c;->e:I

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x0

    invoke-static {p1, p2}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1
.end method


# virtual methods
.method public a(Lv1/s;J)Z
    .locals 18

    .prologue
    move-object/from16 v0, p0

    move-wide/from16 v1, p2

    :goto_0
    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    const/4 v6, 0x1

    if-lez v5, :cond_1

    iget v7, v0, Lz2/b$c;->g:I

    iget v8, v0, Lz2/b$c;->e:I

    if-ge v7, v8, :cond_1

    sub-int/2addr v8, v7

    int-to-long v7, v8

    invoke-static {v7, v8, v1, v2}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v7

    long-to-int v5, v7

    iget-object v7, v0, Lz2/b$c;->b:Lv1/s0;

    move-object/from16 v8, p1

    invoke-interface {v7, v8, v5, v6}, Lv1/s0;->d(Lv0/i;IZ)I

    move-result v5

    const/4 v6, -0x1

    if-ne v5, v6, :cond_0

    move-wide v1, v3

    goto :goto_0

    :cond_0
    iget v3, v0, Lz2/b$c;->g:I

    add-int/2addr v3, v5

    iput v3, v0, Lz2/b$c;->g:I

    int-to-long v3, v5

    sub-long/2addr v1, v3

    goto :goto_0

    :cond_1
    iget-object v1, v0, Lz2/b$c;->c:Lz2/c;

    iget v2, v1, Lz2/c;->e:I

    iget v3, v0, Lz2/b$c;->g:I

    div-int/2addr v3, v2

    if-lez v3, :cond_2

    iget-wide v7, v0, Lz2/b$c;->f:J

    iget-wide v9, v0, Lz2/b$c;->h:J

    iget v1, v1, Lz2/c;->c:I

    int-to-long v13, v1

    const-wide/32 v11, 0xf4240

    invoke-static/range {v9 .. v14}, Ly0/n0;->S0(JJJ)J

    move-result-wide v9

    add-long v12, v7, v9

    mul-int v15, v3, v2

    iget v1, v0, Lz2/b$c;->g:I

    sub-int/2addr v1, v15

    iget-object v11, v0, Lz2/b$c;->b:Lv1/s0;

    const/4 v14, 0x1

    const/16 v17, 0x0

    move/from16 v16, v1

    invoke-interface/range {v11 .. v17}, Lv1/s0;->a(JIIILv1/s0$a;)V

    iget-wide v7, v0, Lz2/b$c;->h:J

    int-to-long v2, v3

    add-long/2addr v7, v2

    iput-wide v7, v0, Lz2/b$c;->h:J

    iput v1, v0, Lz2/b$c;->g:I

    :cond_2
    if-gtz v5, :cond_3

    goto :goto_1

    :cond_3
    const/4 v6, 0x0

    :goto_1
    return v6
.end method

.method public b(IJ)V
    .locals 9

    iget-object v0, p0, Lz2/b$c;->a:Lv1/t;

    new-instance v8, Lz2/e;

    iget-object v2, p0, Lz2/b$c;->c:Lz2/c;

    const/4 v3, 0x1

    int-to-long v4, p1

    move-object v1, v8

    move-wide v6, p2

    invoke-direct/range {v1 .. v7}, Lz2/e;-><init>(Lz2/c;IJJ)V

    invoke-interface {v0, v8}, Lv1/t;->e(Lv1/m0;)V

    iget-object p1, p0, Lz2/b$c;->b:Lv1/s0;

    iget-object p2, p0, Lz2/b$c;->d:Landroidx/media3/common/a;

    invoke-interface {p1, p2}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    return-void
.end method

.method public c(J)V
    .locals 0

    iput-wide p1, p0, Lz2/b$c;->f:J

    const/4 p1, 0x0

    iput p1, p0, Lz2/b$c;->g:I

    const-wide/16 p1, 0x0

    iput-wide p1, p0, Lz2/b$c;->h:J

    return-void
.end method
