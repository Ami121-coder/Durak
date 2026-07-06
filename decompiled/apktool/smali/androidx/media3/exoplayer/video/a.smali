.class public final Landroidx/media3/exoplayer/video/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt1/v;
.implements Lv0/g0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/video/a$b;,
        Landroidx/media3/exoplayer/video/a$h;,
        Landroidx/media3/exoplayer/video/a$c;,
        Landroidx/media3/exoplayer/video/a$d;,
        Landroidx/media3/exoplayer/video/a$g;,
        Landroidx/media3/exoplayer/video/a$e;,
        Landroidx/media3/exoplayer/video/a$f;
    }
.end annotation


# static fields
.field private static final n:Ljava/util/concurrent/Executor;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Landroidx/media3/exoplayer/video/a$h;

.field private final c:Landroidx/media3/exoplayer/video/g;

.field private final d:Landroidx/media3/exoplayer/video/h;

.field private final e:Lv0/y$a;

.field private final f:Ly0/d;

.field private final g:Ljava/util/concurrent/CopyOnWriteArraySet;

.field private h:Landroidx/media3/common/a;

.field private i:Lt1/i;

.field private j:Ly0/j;

.field private k:Landroid/util/Pair;

.field private l:I

.field private m:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lt1/b;

    invoke-direct {v0}, Lt1/b;-><init>()V

    sput-object v0, Landroidx/media3/exoplayer/video/a;->n:Ljava/util/concurrent/Executor;

    return-void
.end method

.method private constructor <init>(Landroidx/media3/exoplayer/video/a$b;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Landroidx/media3/exoplayer/video/a$b;->a(Landroidx/media3/exoplayer/video/a$b;)Landroid/content/Context;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/video/a;->a:Landroid/content/Context;

    new-instance v1, Landroidx/media3/exoplayer/video/a$h;

    invoke-direct {v1, p0, v0}, Landroidx/media3/exoplayer/video/a$h;-><init>(Landroidx/media3/exoplayer/video/a;Landroid/content/Context;)V

    iput-object v1, p0, Landroidx/media3/exoplayer/video/a;->b:Landroidx/media3/exoplayer/video/a$h;

    invoke-static {p1}, Landroidx/media3/exoplayer/video/a$b;->b(Landroidx/media3/exoplayer/video/a$b;)Ly0/d;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/video/a;->f:Ly0/d;

    invoke-static {p1}, Landroidx/media3/exoplayer/video/a$b;->c(Landroidx/media3/exoplayer/video/a$b;)Landroidx/media3/exoplayer/video/g;

    move-result-object v2

    iput-object v2, p0, Landroidx/media3/exoplayer/video/a;->c:Landroidx/media3/exoplayer/video/g;

    invoke-virtual {v2, v0}, Landroidx/media3/exoplayer/video/g;->o(Ly0/d;)V

    new-instance v0, Landroidx/media3/exoplayer/video/h;

    new-instance v3, Landroidx/media3/exoplayer/video/a$c;

    const/4 v4, 0x0

    invoke-direct {v3, p0, v4}, Landroidx/media3/exoplayer/video/a$c;-><init>(Landroidx/media3/exoplayer/video/a;Landroidx/media3/exoplayer/video/a$a;)V

    invoke-direct {v0, v3, v2}, Landroidx/media3/exoplayer/video/h;-><init>(Landroidx/media3/exoplayer/video/h$a;Landroidx/media3/exoplayer/video/g;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/video/a;->d:Landroidx/media3/exoplayer/video/h;

    invoke-static {p1}, Landroidx/media3/exoplayer/video/a$b;->d(Landroidx/media3/exoplayer/video/a$b;)Lv0/y$a;

    move-result-object p1

    invoke-static {p1}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lv0/y$a;

    iput-object p1, p0, Landroidx/media3/exoplayer/video/a;->e:Lv0/y$a;

    new-instance p1, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/video/a;->g:Ljava/util/concurrent/CopyOnWriteArraySet;

    const/4 p1, 0x0

    iput p1, p0, Landroidx/media3/exoplayer/video/a;->m:I

    invoke-virtual {p0, v1}, Landroidx/media3/exoplayer/video/a;->u(Landroidx/media3/exoplayer/video/a$d;)V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/video/a$b;Landroidx/media3/exoplayer/video/a$a;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/a;-><init>(Landroidx/media3/exoplayer/video/a$b;)V

    return-void
.end method

.method private A(Landroidx/media3/common/a;)Lv0/f0;
    .locals 11

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/video/a;->m:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->g(Z)V

    iget-object v0, p1, Landroidx/media3/common/a;->A:Lv0/h;

    invoke-static {v0}, Landroidx/media3/exoplayer/video/a;->y(Lv0/h;)Lv0/h;

    move-result-object v0

    iget v1, v0, Lv0/h;->c:I

    const/4 v2, 0x7

    if-ne v1, v2, :cond_1

    sget v1, Ly0/n0;->a:I

    const/16 v2, 0x22

    if-ge v1, v2, :cond_1

    invoke-virtual {v0}, Lv0/h;->a()Lv0/h$b;

    move-result-object v0

    const/4 v1, 0x6

    invoke-virtual {v0, v1}, Lv0/h$b;->e(I)Lv0/h$b;

    move-result-object v0

    invoke-virtual {v0}, Lv0/h$b;->a()Lv0/h;

    move-result-object v0

    :cond_1
    move-object v3, v0

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->f:Ly0/d;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-static {v1}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/os/Looper;

    const/4 v10, 0x0

    invoke-interface {v0, v1, v10}, Ly0/d;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)Ly0/j;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/video/a;->j:Ly0/j;

    :try_start_0
    iget-object v1, p0, Landroidx/media3/exoplayer/video/a;->e:Lv0/y$a;

    iget-object v2, p0, Landroidx/media3/exoplayer/video/a;->a:Landroid/content/Context;

    sget-object v4, Lv0/k;->a:Lv0/k;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Lt1/a;

    invoke-direct {v6, v0}, Lt1/a;-><init>(Ly0/j;)V

    invoke-static {}, Lcom/google/common/collect/ImmutableList;->of()Lcom/google/common/collect/ImmutableList;

    move-result-object v7

    const-wide/16 v8, 0x0

    move-object v5, p0

    invoke-interface/range {v1 .. v9}, Lv0/y$a;->a(Landroid/content/Context;Lv0/h;Lv0/k;Lv0/g0;Ljava/util/concurrent/Executor;Ljava/util/List;J)Lv0/y;

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->k:Landroid/util/Pair;

    if-eqz v0, :cond_2

    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Landroid/view/Surface;

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Ly0/c0;

    invoke-virtual {v0}, Ly0/c0;->b()I

    move-result v2

    invoke-virtual {v0}, Ly0/c0;->a()I

    move-result v0

    invoke-direct {p0, v1, v2, v0}, Landroidx/media3/exoplayer/video/a;->E(Landroid/view/Surface;II)V
    :try_end_0
    .catch Landroidx/media3/common/VideoFrameProcessingException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_2
    :goto_1
    throw v10

    :goto_2
    new-instance v1, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;

    invoke-direct {v1, v0, p1}, Landroidx/media3/exoplayer/video/VideoSink$VideoSinkException;-><init>(Ljava/lang/Throwable;Landroidx/media3/common/a;)V

    throw v1
.end method

.method private B()Z
    .locals 2

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/video/a;->m:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return v1
.end method

.method private C()Z
    .locals 1

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/video/a;->l:I

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->d:Landroidx/media3/exoplayer/video/h;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/h;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private static synthetic D(Ljava/lang/Runnable;)V
    .locals 0

    return-void
.end method

.method private E(Landroid/view/Surface;II)V
    .locals 0

    return-void
.end method

.method private I(F)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->d:Landroidx/media3/exoplayer/video/h;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/video/h;->j(F)V

    return-void
.end method

.method private J(Lt1/i;)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/video/a;->i:Lt1/i;

    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/video/a;)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/video/a;->x()V

    return-void
.end method

.method public static synthetic d(Ljava/lang/Runnable;)V
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/video/a;->D(Ljava/lang/Runnable;)V

    return-void
.end method

.method static synthetic e(Landroidx/media3/exoplayer/video/a;)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/video/a;->w()V

    return-void
.end method

.method static synthetic f(Landroidx/media3/exoplayer/video/a;)Z
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/video/a;->C()Z

    move-result p0

    return p0
.end method

.method static synthetic g(Landroidx/media3/exoplayer/video/a;J)Z
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/video/a;->z(J)Z

    move-result p0

    return p0
.end method

.method static synthetic h(Landroidx/media3/exoplayer/video/a;Lt1/i;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/a;->J(Lt1/i;)V

    return-void
.end method

.method static synthetic i(Landroidx/media3/exoplayer/video/a;F)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/a;->I(F)V

    return-void
.end method

.method static synthetic j(Lv0/h;)Lv0/h;
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/video/a;->y(Lv0/h;)Lv0/h;

    move-result-object p0

    return-object p0
.end method

.method static synthetic k(Landroidx/media3/exoplayer/video/a;)Landroidx/media3/common/a;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/video/a;->h:Landroidx/media3/common/a;

    return-object p0
.end method

.method static synthetic l(Landroidx/media3/exoplayer/video/a;Landroidx/media3/common/a;)Landroidx/media3/common/a;
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/video/a;->h:Landroidx/media3/common/a;

    return-object p1
.end method

.method static synthetic m(Landroidx/media3/exoplayer/video/a;)Ljava/util/concurrent/CopyOnWriteArraySet;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/video/a;->g:Ljava/util/concurrent/CopyOnWriteArraySet;

    return-object p0
.end method

.method static synthetic n(Landroidx/media3/exoplayer/video/a;)Landroid/util/Pair;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/video/a;->k:Landroid/util/Pair;

    return-object p0
.end method

.method static synthetic o(Landroidx/media3/exoplayer/video/a;)Lt1/i;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/video/a;->i:Lt1/i;

    return-object p0
.end method

.method static synthetic p(Landroidx/media3/exoplayer/video/a;)Ly0/d;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/video/a;->f:Ly0/d;

    return-object p0
.end method

.method static synthetic q(Landroidx/media3/exoplayer/video/a;)Lv0/y;
    .locals 0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p0, 0x0

    return-object p0
.end method

.method static synthetic r()Ljava/util/concurrent/Executor;
    .locals 1

    sget-object v0, Landroidx/media3/exoplayer/video/a;->n:Ljava/util/concurrent/Executor;

    return-object v0
.end method

.method static synthetic s(Landroidx/media3/exoplayer/video/a;)Landroidx/media3/exoplayer/video/g;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/video/a;->c:Landroidx/media3/exoplayer/video/g;

    return-object p0
.end method

.method static synthetic t(Landroidx/media3/exoplayer/video/a;Landroidx/media3/common/a;)Lv0/f0;
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/video/a;->A(Landroidx/media3/common/a;)Lv0/f0;

    const/4 p0, 0x0

    return-object p0
.end method

.method private w()V
    .locals 2

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/video/a;->B()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/video/a;->l:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Landroidx/media3/exoplayer/video/a;->l:I

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->d:Landroidx/media3/exoplayer/video/h;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/h;->b()V

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->j:Ly0/j;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly0/j;

    new-instance v1, Lt1/c;

    invoke-direct {v1, p0}, Lt1/c;-><init>(Landroidx/media3/exoplayer/video/a;)V

    invoke-interface {v0, v1}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private x()V
    .locals 2

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/video/a;->l:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Landroidx/media3/exoplayer/video/a;->l:I

    if-lez v0, :cond_0

    return-void

    :cond_0
    if-ltz v0, :cond_1

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->d:Landroidx/media3/exoplayer/video/h;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/video/h;->b()V

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    iget v1, p0, Landroidx/media3/exoplayer/video/a;->l:I

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private static y(Lv0/h;)Lv0/h;
    .locals 1

    .prologue
    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lv0/h;->g()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-object p0

    :cond_1
    :goto_0
    sget-object p0, Lv0/h;->h:Lv0/h;

    return-object p0
.end method

.method private z(J)Z
    .locals 1

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/video/a;->l:I

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->d:Landroidx/media3/exoplayer/video/h;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/video/h;->d(J)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method


# virtual methods
.method public F()V
    .locals 3

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/video/a;->m:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->j:Ly0/j;

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v0, v2}, Ly0/j;->d(Ljava/lang/Object;)V

    :cond_1
    iput-object v2, p0, Landroidx/media3/exoplayer/video/a;->k:Landroid/util/Pair;

    iput v1, p0, Landroidx/media3/exoplayer/video/a;->m:I

    return-void
.end method

.method public G(JJ)V
    .locals 1

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/video/a;->l:I

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->d:Landroidx/media3/exoplayer/video/h;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/video/h;->h(JJ)V

    :cond_0
    return-void
.end method

.method public H(Landroid/view/Surface;Ly0/c0;)V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->k:Landroid/util/Pair;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v0, Landroid/view/Surface;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->k:Landroid/util/Pair;

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Ly0/c0;

    invoke-virtual {v0, p2}, Ly0/c0;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-static {p1, p2}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/video/a;->k:Landroid/util/Pair;

    invoke-virtual {p2}, Ly0/c0;->b()I

    move-result v0

    invoke-virtual {p2}, Ly0/c0;->a()I

    move-result p2

    invoke-direct {p0, p1, v0, p2}, Landroidx/media3/exoplayer/video/a;->E(Landroid/view/Surface;II)V

    return-void
.end method

.method public a()Landroidx/media3/exoplayer/video/g;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->c:Landroidx/media3/exoplayer/video/g;

    return-object v0
.end method

.method public b()Landroidx/media3/exoplayer/video/VideoSink;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->b:Landroidx/media3/exoplayer/video/a$h;

    return-object v0
.end method

.method public u(Landroidx/media3/exoplayer/video/a$d;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/video/a;->g:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public v()V
    .locals 3

    sget-object v0, Ly0/c0;->c:Ly0/c0;

    invoke-virtual {v0}, Ly0/c0;->b()I

    move-result v1

    invoke-virtual {v0}, Ly0/c0;->a()I

    move-result v0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v1, v0}, Landroidx/media3/exoplayer/video/a;->E(Landroid/view/Surface;II)V

    iput-object v2, p0, Landroidx/media3/exoplayer/video/a;->k:Landroid/util/Pair;

    return-void
.end method
