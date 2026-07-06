.class public final Lo1/h$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln1/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lo1/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final b:Lo1/h;

.field private final c:Landroidx/media3/exoplayer/source/e0;

.field private final d:I

.field private e:Z

.field final synthetic f:Lo1/h;


# direct methods
.method public constructor <init>(Lo1/h;Lo1/h;Landroidx/media3/exoplayer/source/e0;I)V
    .locals 0

    iput-object p1, p0, Lo1/h$a;->f:Lo1/h;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lo1/h$a;->b:Lo1/h;

    iput-object p3, p0, Lo1/h$a;->c:Landroidx/media3/exoplayer/source/e0;

    iput p4, p0, Lo1/h$a;->d:I

    return-void
.end method

.method private b()V
    .locals 8

    .prologue
    iget-boolean v0, p0, Lo1/h$a;->e:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lo1/h$a;->f:Lo1/h;

    invoke-static {v0}, Lo1/h;->q(Lo1/h;)Landroidx/media3/exoplayer/source/s$a;

    move-result-object v1

    iget-object v0, p0, Lo1/h$a;->f:Lo1/h;

    invoke-static {v0}, Lo1/h;->n(Lo1/h;)[I

    move-result-object v0

    iget v2, p0, Lo1/h$a;->d:I

    aget v2, v0, v2

    iget-object v0, p0, Lo1/h$a;->f:Lo1/h;

    invoke-static {v0}, Lo1/h;->o(Lo1/h;)[Landroidx/media3/common/a;

    move-result-object v0

    iget v3, p0, Lo1/h$a;->d:I

    aget-object v3, v0, v3

    iget-object v0, p0, Lo1/h$a;->f:Lo1/h;

    invoke-static {v0}, Lo1/h;->p(Lo1/h;)J

    move-result-wide v6

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-virtual/range {v1 .. v7}, Landroidx/media3/exoplayer/source/s$a;->h(ILandroidx/media3/common/a;ILjava/lang/Object;J)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lo1/h$a;->e:Z

    :cond_0
    return-void
.end method


# virtual methods
.method public a()V
    .locals 0

    return-void
.end method

.method public c()V
    .locals 3

    iget-object v0, p0, Lo1/h$a;->f:Lo1/h;

    invoke-static {v0}, Lo1/h;->m(Lo1/h;)[Z

    move-result-object v0

    iget v1, p0, Lo1/h$a;->d:I

    aget-boolean v0, v0, v1

    invoke-static {v0}, Ly0/a;->g(Z)V

    iget-object v0, p0, Lo1/h$a;->f:Lo1/h;

    invoke-static {v0}, Lo1/h;->m(Lo1/h;)[Z

    move-result-object v0

    iget v1, p0, Lo1/h$a;->d:I

    const/4 v2, 0x0

    aput-boolean v2, v0, v1

    return-void
.end method

.method public d(J)I
    .locals 2

    .prologue
    iget-object v0, p0, Lo1/h$a;->f:Lo1/h;

    invoke-virtual {v0}, Lo1/h;->y()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v0, p0, Lo1/h$a;->c:Landroidx/media3/exoplayer/source/e0;

    iget-object v1, p0, Lo1/h$a;->f:Lo1/h;

    iget-boolean v1, v1, Lo1/h;->x:Z

    invoke-virtual {v0, p1, p2, v1}, Landroidx/media3/exoplayer/source/e0;->F(JZ)I

    move-result p1

    iget-object p2, p0, Lo1/h$a;->f:Lo1/h;

    invoke-static {p2}, Lo1/h;->i(Lo1/h;)Lo1/a;

    move-result-object p2

    if-eqz p2, :cond_1

    iget-object p2, p0, Lo1/h$a;->f:Lo1/h;

    invoke-static {p2}, Lo1/h;->i(Lo1/h;)Lo1/a;

    move-result-object p2

    iget v0, p0, Lo1/h$a;->d:I

    add-int/lit8 v0, v0, 0x1

    invoke-virtual {p2, v0}, Lo1/a;->g(I)I

    move-result p2

    iget-object v0, p0, Lo1/h$a;->c:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/e0;->D()I

    move-result v0

    sub-int/2addr p2, v0

    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    move-result p1

    :cond_1
    iget-object p2, p0, Lo1/h$a;->c:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/source/e0;->e0(I)V

    if-lez p1, :cond_2

    invoke-direct {p0}, Lo1/h$a;->b()V

    :cond_2
    return p1
.end method

.method public e(Landroidx/media3/exoplayer/n1;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 3

    .prologue
    iget-object v0, p0, Lo1/h$a;->f:Lo1/h;

    invoke-virtual {v0}, Lo1/h;->y()Z

    move-result v0

    const/4 v1, -0x3

    if-eqz v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lo1/h$a;->f:Lo1/h;

    invoke-static {v0}, Lo1/h;->i(Lo1/h;)Lo1/a;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lo1/h$a;->f:Lo1/h;

    invoke-static {v0}, Lo1/h;->i(Lo1/h;)Lo1/a;

    move-result-object v0

    iget v2, p0, Lo1/h$a;->d:I

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v0, v2}, Lo1/a;->g(I)I

    move-result v0

    iget-object v2, p0, Lo1/h$a;->c:Landroidx/media3/exoplayer/source/e0;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/e0;->D()I

    move-result v2

    if-gt v0, v2, :cond_1

    return v1

    :cond_1
    invoke-direct {p0}, Lo1/h$a;->b()V

    iget-object v0, p0, Lo1/h$a;->c:Landroidx/media3/exoplayer/source/e0;

    iget-object v1, p0, Lo1/h$a;->f:Lo1/h;

    iget-boolean v1, v1, Lo1/h;->x:Z

    invoke-virtual {v0, p1, p2, p3, v1}, Landroidx/media3/exoplayer/source/e0;->S(Landroidx/media3/exoplayer/n1;Landroidx/media3/decoder/DecoderInputBuffer;IZ)I

    move-result p1

    return p1
.end method

.method public isReady()Z
    .locals 2

    .prologue
    iget-object v0, p0, Lo1/h$a;->f:Lo1/h;

    invoke-virtual {v0}, Lo1/h;->y()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lo1/h$a;->c:Landroidx/media3/exoplayer/source/e0;

    iget-object v1, p0, Lo1/h$a;->f:Lo1/h;

    iget-boolean v1, v1, Lo1/h;->x:Z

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
