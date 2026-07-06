.class final Landroidx/media3/exoplayer/l2$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/source/s;
.implements Landroidx/media3/exoplayer/drm/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/l2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "a"
.end annotation


# instance fields
.field private final a:Landroidx/media3/exoplayer/l2$c;

.field final synthetic b:Landroidx/media3/exoplayer/l2;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/l2;Landroidx/media3/exoplayer/l2$c;)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Landroidx/media3/exoplayer/l2$a;->a:Landroidx/media3/exoplayer/l2$c;

    return-void
.end method

.method public static synthetic C(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l2$a;->d0(Landroid/util/Pair;)V

    return-void
.end method

.method public static synthetic D(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->i0(Landroid/util/Pair;Ln1/j;)V

    return-void
.end method

.method public static synthetic E(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/i;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/l2$a;->f0(Landroid/util/Pair;Ln1/i;Ln1/j;)V

    return-void
.end method

.method public static synthetic F(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Landroidx/media3/exoplayer/l2$a;->g0(Landroid/util/Pair;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V

    return-void
.end method

.method public static synthetic H(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l2$a;->a0(Landroid/util/Pair;)V

    return-void
.end method

.method public static synthetic I(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l2$a;->Y(Landroid/util/Pair;)V

    return-void
.end method

.method public static synthetic P(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ljava/lang/Exception;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->c0(Landroid/util/Pair;Ljava/lang/Exception;)V

    return-void
.end method

.method public static synthetic T(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->X(Landroid/util/Pair;Ln1/j;)V

    return-void
.end method

.method private V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;
    .locals 2

    .prologue
    const/4 v0, 0x0

    if-eqz p2, :cond_1

    iget-object v1, p0, Landroidx/media3/exoplayer/l2$a;->a:Landroidx/media3/exoplayer/l2$c;

    invoke-static {v1, p2}, Landroidx/media3/exoplayer/l2;->c(Landroidx/media3/exoplayer/l2$c;Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/source/r$b;

    move-result-object p2

    if-nez p2, :cond_0

    return-object v0

    :cond_0
    move-object v0, p2

    :cond_1
    iget-object p2, p0, Landroidx/media3/exoplayer/l2$a;->a:Landroidx/media3/exoplayer/l2$c;

    invoke-static {p2, p1}, Landroidx/media3/exoplayer/l2;->d(Landroidx/media3/exoplayer/l2$c;I)I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p1, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p1

    return-object p1
.end method

.method private synthetic X(Landroid/util/Pair;Ln1/j;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->e(Landroidx/media3/exoplayer/l2;)Le1/a;

    move-result-object v0

    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v0, v1, p1, p2}, Landroidx/media3/exoplayer/source/s;->L(ILandroidx/media3/exoplayer/source/r$b;Ln1/j;)V

    return-void
.end method

.method private synthetic Y(Landroid/util/Pair;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->e(Landroidx/media3/exoplayer/l2;)Le1/a;

    move-result-object v0

    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v0, v1, p1}, Landroidx/media3/exoplayer/drm/h;->G(ILandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method private synthetic Z(Landroid/util/Pair;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->e(Landroidx/media3/exoplayer/l2;)Le1/a;

    move-result-object v0

    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v0, v1, p1}, Landroidx/media3/exoplayer/drm/h;->N(ILandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method private synthetic a0(Landroid/util/Pair;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->e(Landroidx/media3/exoplayer/l2;)Le1/a;

    move-result-object v0

    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v0, v1, p1}, Landroidx/media3/exoplayer/drm/h;->Q(ILandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method private synthetic b0(Landroid/util/Pair;I)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->e(Landroidx/media3/exoplayer/l2;)Le1/a;

    move-result-object v0

    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v0, v1, p1, p2}, Landroidx/media3/exoplayer/drm/h;->J(ILandroidx/media3/exoplayer/source/r$b;I)V

    return-void
.end method

.method private synthetic c0(Landroid/util/Pair;Ljava/lang/Exception;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->e(Landroidx/media3/exoplayer/l2;)Le1/a;

    move-result-object v0

    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v0, v1, p1, p2}, Landroidx/media3/exoplayer/drm/h;->O(ILandroidx/media3/exoplayer/source/r$b;Ljava/lang/Exception;)V

    return-void
.end method

.method private synthetic d0(Landroid/util/Pair;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->e(Landroidx/media3/exoplayer/l2;)Le1/a;

    move-result-object v0

    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v0, v1, p1}, Landroidx/media3/exoplayer/drm/h;->W(ILandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method private synthetic e0(Landroid/util/Pair;Ln1/i;Ln1/j;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->e(Landroidx/media3/exoplayer/l2;)Le1/a;

    move-result-object v0

    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v0, v1, p1, p2, p3}, Landroidx/media3/exoplayer/source/s;->B(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;)V

    return-void
.end method

.method private synthetic f0(Landroid/util/Pair;Ln1/i;Ln1/j;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->e(Landroidx/media3/exoplayer/l2;)Le1/a;

    move-result-object v0

    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v0, v1, p1, p2, p3}, Landroidx/media3/exoplayer/source/s;->y(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;)V

    return-void
.end method

.method private synthetic g0(Landroid/util/Pair;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V
    .locals 8

    iget-object v0, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->e(Landroidx/media3/exoplayer/l2;)Le1/a;

    move-result-object v1

    iget-object v0, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    move-object v3, p1

    check-cast v3, Landroidx/media3/exoplayer/source/r$b;

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    move v7, p5

    invoke-interface/range {v1 .. v7}, Landroidx/media3/exoplayer/source/s;->A(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V

    return-void
.end method

.method private synthetic h0(Landroid/util/Pair;Ln1/i;Ln1/j;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->e(Landroidx/media3/exoplayer/l2;)Le1/a;

    move-result-object v0

    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v0, v1, p1, p2, p3}, Landroidx/media3/exoplayer/source/s;->M(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;)V

    return-void
.end method

.method private synthetic i0(Landroid/util/Pair;Ln1/j;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {v0}, Landroidx/media3/exoplayer/l2;->e(Landroidx/media3/exoplayer/l2;)Le1/a;

    move-result-object v0

    iget-object v1, p1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    iget-object p1, p1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v0, v1, p1, p2}, Landroidx/media3/exoplayer/source/s;->R(ILandroidx/media3/exoplayer/source/r$b;Ln1/j;)V

    return-void
.end method

.method public static synthetic j(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->b0(Landroid/util/Pair;I)V

    return-void
.end method

.method public static synthetic q(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/i;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/l2$a;->h0(Landroid/util/Pair;Ln1/i;Ln1/j;)V

    return-void
.end method

.method public static synthetic u(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/l2$a;->Z(Landroid/util/Pair;)V

    return-void
.end method

.method public static synthetic x(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/i;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/l2$a;->e0(Landroid/util/Pair;Ln1/i;Ln1/j;)V

    return-void
.end method


# virtual methods
.method public A(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V
    .locals 7

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;

    move-result-object v2

    if-eqz v2, :cond_0

    iget-object p1, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {p1}, Landroidx/media3/exoplayer/l2;->b(Landroidx/media3/exoplayer/l2;)Ly0/j;

    move-result-object p1

    new-instance p2, Landroidx/media3/exoplayer/i2;

    move-object v0, p2

    move-object v1, p0

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move v6, p6

    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/i2;-><init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V

    invoke-interface {p1, p2}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public B(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;)V
    .locals 1

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {p2}, Landroidx/media3/exoplayer/l2;->b(Landroidx/media3/exoplayer/l2;)Ly0/j;

    move-result-object p2

    new-instance v0, Landroidx/media3/exoplayer/z1;

    invoke-direct {v0, p0, p1, p3, p4}, Landroidx/media3/exoplayer/z1;-><init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/i;Ln1/j;)V

    invoke-interface {p2, v0}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public G(ILandroidx/media3/exoplayer/source/r$b;)V
    .locals 1

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {p2}, Landroidx/media3/exoplayer/l2;->b(Landroidx/media3/exoplayer/l2;)Ly0/j;

    move-result-object p2

    new-instance v0, Landroidx/media3/exoplayer/b2;

    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/b2;-><init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;)V

    invoke-interface {p2, v0}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public J(ILandroidx/media3/exoplayer/source/r$b;I)V
    .locals 1

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {p2}, Landroidx/media3/exoplayer/l2;->b(Landroidx/media3/exoplayer/l2;)Ly0/j;

    move-result-object p2

    new-instance v0, Landroidx/media3/exoplayer/h2;

    invoke-direct {v0, p0, p1, p3}, Landroidx/media3/exoplayer/h2;-><init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;I)V

    invoke-interface {p2, v0}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public synthetic K(ILandroidx/media3/exoplayer/source/r$b;)V
    .locals 0

    invoke-static {p0, p1, p2}, Li1/e;->a(Landroidx/media3/exoplayer/drm/h;ILandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method public L(ILandroidx/media3/exoplayer/source/r$b;Ln1/j;)V
    .locals 1

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {p2}, Landroidx/media3/exoplayer/l2;->b(Landroidx/media3/exoplayer/l2;)Ly0/j;

    move-result-object p2

    new-instance v0, Landroidx/media3/exoplayer/e2;

    invoke-direct {v0, p0, p1, p3}, Landroidx/media3/exoplayer/e2;-><init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/j;)V

    invoke-interface {p2, v0}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public M(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;)V
    .locals 1

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {p2}, Landroidx/media3/exoplayer/l2;->b(Landroidx/media3/exoplayer/l2;)Ly0/j;

    move-result-object p2

    new-instance v0, Landroidx/media3/exoplayer/d2;

    invoke-direct {v0, p0, p1, p3, p4}, Landroidx/media3/exoplayer/d2;-><init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/i;Ln1/j;)V

    invoke-interface {p2, v0}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public N(ILandroidx/media3/exoplayer/source/r$b;)V
    .locals 1

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {p2}, Landroidx/media3/exoplayer/l2;->b(Landroidx/media3/exoplayer/l2;)Ly0/j;

    move-result-object p2

    new-instance v0, Landroidx/media3/exoplayer/k2;

    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/k2;-><init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;)V

    invoke-interface {p2, v0}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public O(ILandroidx/media3/exoplayer/source/r$b;Ljava/lang/Exception;)V
    .locals 1

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {p2}, Landroidx/media3/exoplayer/l2;->b(Landroidx/media3/exoplayer/l2;)Ly0/j;

    move-result-object p2

    new-instance v0, Landroidx/media3/exoplayer/c2;

    invoke-direct {v0, p0, p1, p3}, Landroidx/media3/exoplayer/c2;-><init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ljava/lang/Exception;)V

    invoke-interface {p2, v0}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public Q(ILandroidx/media3/exoplayer/source/r$b;)V
    .locals 1

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {p2}, Landroidx/media3/exoplayer/l2;->b(Landroidx/media3/exoplayer/l2;)Ly0/j;

    move-result-object p2

    new-instance v0, Landroidx/media3/exoplayer/a2;

    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/a2;-><init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;)V

    invoke-interface {p2, v0}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public R(ILandroidx/media3/exoplayer/source/r$b;Ln1/j;)V
    .locals 1

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {p2}, Landroidx/media3/exoplayer/l2;->b(Landroidx/media3/exoplayer/l2;)Ly0/j;

    move-result-object p2

    new-instance v0, Landroidx/media3/exoplayer/j2;

    invoke-direct {v0, p0, p1, p3}, Landroidx/media3/exoplayer/j2;-><init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/j;)V

    invoke-interface {p2, v0}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public W(ILandroidx/media3/exoplayer/source/r$b;)V
    .locals 1

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {p2}, Landroidx/media3/exoplayer/l2;->b(Landroidx/media3/exoplayer/l2;)Ly0/j;

    move-result-object p2

    new-instance v0, Landroidx/media3/exoplayer/f2;

    invoke-direct {v0, p0, p1}, Landroidx/media3/exoplayer/f2;-><init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;)V

    invoke-interface {p2, v0}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public y(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;)V
    .locals 1

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/l2$a;->V(ILandroidx/media3/exoplayer/source/r$b;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p2, p0, Landroidx/media3/exoplayer/l2$a;->b:Landroidx/media3/exoplayer/l2;

    invoke-static {p2}, Landroidx/media3/exoplayer/l2;->b(Landroidx/media3/exoplayer/l2;)Ly0/j;

    move-result-object p2

    new-instance v0, Landroidx/media3/exoplayer/g2;

    invoke-direct {v0, p0, p1, p3, p4}, Landroidx/media3/exoplayer/g2;-><init>(Landroidx/media3/exoplayer/l2$a;Landroid/util/Pair;Ln1/i;Ln1/j;)V

    invoke-interface {p2, v0}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method
