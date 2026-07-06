.class public final Landroidx/media3/exoplayer/audio/e$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Landroid/os/Handler;

.field private final b:Landroidx/media3/exoplayer/audio/e;


# direct methods
.method public constructor <init>(Landroid/os/Handler;Landroidx/media3/exoplayer/audio/e;)V
    .locals 0

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p2, :cond_0

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/Handler;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    iput-object p2, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    return-void
.end method

.method private synthetic A(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/audio/e;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/e;->f(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic B(Landroidx/media3/exoplayer/o;)V
    .locals 1

    invoke-virtual {p1}, Landroidx/media3/exoplayer/o;->c()V

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/audio/e;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/e;->n(Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method private synthetic C(Landroidx/media3/exoplayer/o;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/audio/e;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/e;->h(Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method private synthetic D(Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/audio/e;

    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/audio/e;->l(Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V

    return-void
.end method

.method private synthetic E(J)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/audio/e;

    invoke-interface {v0, p1, p2}, Landroidx/media3/exoplayer/audio/e;->k(J)V

    return-void
.end method

.method private synthetic F(Z)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/audio/e;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/e;->onSkipSilenceEnabledChanged(Z)V

    return-void
.end method

.method private synthetic G(IJJ)V
    .locals 7

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Landroidx/media3/exoplayer/audio/e;

    move v2, p1

    move-wide v3, p2

    move-wide v5, p4

    invoke-interface/range {v1 .. v6}, Landroidx/media3/exoplayer/audio/e;->v(IJJ)V

    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/audio/e$a;Z)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e$a;->F(Z)V

    return-void
.end method

.method public static synthetic b(Landroidx/media3/exoplayer/audio/e$a;IJJ)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Landroidx/media3/exoplayer/audio/e$a;->G(IJJ)V

    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/audio/e$a;Landroidx/media3/exoplayer/o;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e$a;->C(Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/audio/e$a;Landroidx/media3/exoplayer/o;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e$a;->B(Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method public static synthetic e(Landroidx/media3/exoplayer/audio/e$a;J)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/audio/e$a;->E(J)V

    return-void
.end method

.method public static synthetic f(Landroidx/media3/exoplayer/audio/e$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e$a;->y(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    return-void
.end method

.method public static synthetic g(Landroidx/media3/exoplayer/audio/e$a;Ljava/lang/Exception;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e$a;->v(Ljava/lang/Exception;)V

    return-void
.end method

.method public static synthetic h(Landroidx/media3/exoplayer/audio/e$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/audio/e$a;->D(Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V

    return-void
.end method

.method public static synthetic i(Landroidx/media3/exoplayer/audio/e$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e$a;->x(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    return-void
.end method

.method public static synthetic j(Landroidx/media3/exoplayer/audio/e$a;Ljava/lang/Exception;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e$a;->w(Ljava/lang/Exception;)V

    return-void
.end method

.method public static synthetic k(Landroidx/media3/exoplayer/audio/e$a;Ljava/lang/String;JJ)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Landroidx/media3/exoplayer/audio/e$a;->z(Ljava/lang/String;JJ)V

    return-void
.end method

.method public static synthetic l(Landroidx/media3/exoplayer/audio/e$a;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/e$a;->A(Ljava/lang/String;)V

    return-void
.end method

.method private synthetic v(Ljava/lang/Exception;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/audio/e;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/e;->t(Ljava/lang/Exception;)V

    return-void
.end method

.method private synthetic w(Ljava/lang/Exception;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/audio/e;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/e;->c(Ljava/lang/Exception;)V

    return-void
.end method

.method private synthetic x(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/audio/e;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/e;->a(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    return-void
.end method

.method private synthetic y(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/audio/e;

    invoke-interface {v0, p1}, Landroidx/media3/exoplayer/audio/e;->b(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    return-void
.end method

.method private synthetic z(Ljava/lang/String;JJ)V
    .locals 7

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->b:Landroidx/media3/exoplayer/audio/e;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Landroidx/media3/exoplayer/audio/e;

    move-object v2, p1

    move-wide v3, p2

    move-wide v5, p4

    invoke-interface/range {v1 .. v6}, Landroidx/media3/exoplayer/audio/e;->g(Ljava/lang/String;JJ)V

    return-void
.end method


# virtual methods
.method public H(J)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v1, Lf1/q;

    invoke-direct {v1, p0, p1, p2}, Lf1/q;-><init>(Landroidx/media3/exoplayer/audio/e$a;J)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public I(Z)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v1, Lf1/s;

    invoke-direct {v1, p0, p1}, Lf1/s;-><init>(Landroidx/media3/exoplayer/audio/e$a;Z)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public J(IJJ)V
    .locals 9

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v8, Lf1/r;

    move-object v1, v8

    move-object v2, p0

    move v3, p1

    move-wide v4, p2

    move-wide v6, p4

    invoke-direct/range {v1 .. v7}, Lf1/r;-><init>(Landroidx/media3/exoplayer/audio/e$a;IJJ)V

    invoke-virtual {v0, v8}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public m(Ljava/lang/Exception;)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v1, Lf1/k;

    invoke-direct {v1, p0, p1}, Lf1/k;-><init>(Landroidx/media3/exoplayer/audio/e$a;Ljava/lang/Exception;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public n(Ljava/lang/Exception;)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v1, Lf1/l;

    invoke-direct {v1, p0, p1}, Lf1/l;-><init>(Landroidx/media3/exoplayer/audio/e$a;Ljava/lang/Exception;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public o(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v1, Lf1/i;

    invoke-direct {v1, p0, p1}, Lf1/i;-><init>(Landroidx/media3/exoplayer/audio/e$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public p(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v1, Lf1/j;

    invoke-direct {v1, p0, p1}, Lf1/j;-><init>(Landroidx/media3/exoplayer/audio/e$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public q(Ljava/lang/String;JJ)V
    .locals 9

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v8, Lf1/n;

    move-object v1, v8

    move-object v2, p0

    move-object v3, p1

    move-wide v4, p2

    move-wide v6, p4

    invoke-direct/range {v1 .. v7}, Lf1/n;-><init>(Landroidx/media3/exoplayer/audio/e$a;Ljava/lang/String;JJ)V

    invoke-virtual {v0, v8}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public r(Ljava/lang/String;)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v1, Lf1/o;

    invoke-direct {v1, p0, p1}, Lf1/o;-><init>(Landroidx/media3/exoplayer/audio/e$a;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public s(Landroidx/media3/exoplayer/o;)V
    .locals 2

    .prologue
    invoke-virtual {p1}, Landroidx/media3/exoplayer/o;->c()V

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v1, Lf1/p;

    invoke-direct {v1, p0, p1}, Lf1/p;-><init>(Landroidx/media3/exoplayer/audio/e$a;Landroidx/media3/exoplayer/o;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public t(Landroidx/media3/exoplayer/o;)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v1, Lf1/h;

    invoke-direct {v1, p0, p1}, Lf1/h;-><init>(Landroidx/media3/exoplayer/audio/e$a;Landroidx/media3/exoplayer/o;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public u(Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/e$a;->a:Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v1, Lf1/m;

    invoke-direct {v1, p0, p1, p2}, Lf1/m;-><init>(Landroidx/media3/exoplayer/audio/e$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method
