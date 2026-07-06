.class public final Landroidx/media3/exoplayer/v$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field A:J

.field B:Z

.field C:Z

.field D:Landroid/os/Looper;

.field E:Z

.field F:Z

.field G:Ljava/lang/String;

.field H:Z

.field final a:Landroid/content/Context;

.field b:Ly0/d;

.field c:J

.field d:Lcom/google/common/base/Supplier;

.field e:Lcom/google/common/base/Supplier;

.field f:Lcom/google/common/base/Supplier;

.field g:Lcom/google/common/base/Supplier;

.field h:Lcom/google/common/base/Supplier;

.field i:Lcom/google/common/base/Function;

.field j:Landroid/os/Looper;

.field k:I

.field l:Lv0/b;

.field m:Z

.field n:I

.field o:Z

.field p:Z

.field q:Z

.field r:I

.field s:I

.field t:Z

.field u:Landroidx/media3/exoplayer/v2;

.field v:J

.field w:J

.field x:J

.field y:Landroidx/media3/exoplayer/o1;

.field z:J


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    new-instance v0, Landroidx/media3/exoplayer/w;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/w;-><init>(Landroid/content/Context;)V

    new-instance v1, Landroidx/media3/exoplayer/x;

    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/x;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, p1, v0, v1}, Landroidx/media3/exoplayer/v$b;-><init>(Landroid/content/Context;Lcom/google/common/base/Supplier;Lcom/google/common/base/Supplier;)V

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Lcom/google/common/base/Supplier;Lcom/google/common/base/Supplier;)V
    .locals 8

    new-instance v4, Landroidx/media3/exoplayer/z;

    invoke-direct {v4, p1}, Landroidx/media3/exoplayer/z;-><init>(Landroid/content/Context;)V

    new-instance v5, Landroidx/media3/exoplayer/a0;

    invoke-direct {v5}, Landroidx/media3/exoplayer/a0;-><init>()V

    new-instance v6, Landroidx/media3/exoplayer/b0;

    invoke-direct {v6, p1}, Landroidx/media3/exoplayer/b0;-><init>(Landroid/content/Context;)V

    new-instance v7, Landroidx/media3/exoplayer/c0;

    invoke-direct {v7}, Landroidx/media3/exoplayer/c0;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/v$b;-><init>(Landroid/content/Context;Lcom/google/common/base/Supplier;Lcom/google/common/base/Supplier;Lcom/google/common/base/Supplier;Lcom/google/common/base/Supplier;Lcom/google/common/base/Supplier;Lcom/google/common/base/Function;)V

    return-void
.end method

.method private constructor <init>(Landroid/content/Context;Lcom/google/common/base/Supplier;Lcom/google/common/base/Supplier;Lcom/google/common/base/Supplier;Lcom/google/common/base/Supplier;Lcom/google/common/base/Supplier;Lcom/google/common/base/Function;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    iput-object p1, p0, Landroidx/media3/exoplayer/v$b;->a:Landroid/content/Context;

    iput-object p2, p0, Landroidx/media3/exoplayer/v$b;->d:Lcom/google/common/base/Supplier;

    iput-object p3, p0, Landroidx/media3/exoplayer/v$b;->e:Lcom/google/common/base/Supplier;

    iput-object p4, p0, Landroidx/media3/exoplayer/v$b;->f:Lcom/google/common/base/Supplier;

    iput-object p5, p0, Landroidx/media3/exoplayer/v$b;->g:Lcom/google/common/base/Supplier;

    iput-object p6, p0, Landroidx/media3/exoplayer/v$b;->h:Lcom/google/common/base/Supplier;

    iput-object p7, p0, Landroidx/media3/exoplayer/v$b;->i:Lcom/google/common/base/Function;

    invoke-static {}, Ly0/n0;->S()Landroid/os/Looper;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/v$b;->j:Landroid/os/Looper;

    sget-object p1, Lv0/b;->g:Lv0/b;

    iput-object p1, p0, Landroidx/media3/exoplayer/v$b;->l:Lv0/b;

    const/4 p1, 0x0

    iput p1, p0, Landroidx/media3/exoplayer/v$b;->n:I

    const/4 p2, 0x1

    iput p2, p0, Landroidx/media3/exoplayer/v$b;->r:I

    iput p1, p0, Landroidx/media3/exoplayer/v$b;->s:I

    iput-boolean p2, p0, Landroidx/media3/exoplayer/v$b;->t:Z

    sget-object p1, Landroidx/media3/exoplayer/v2;->g:Landroidx/media3/exoplayer/v2;

    iput-object p1, p0, Landroidx/media3/exoplayer/v$b;->u:Landroidx/media3/exoplayer/v2;

    const-wide/16 p3, 0x1388

    iput-wide p3, p0, Landroidx/media3/exoplayer/v$b;->v:J

    const-wide/16 p3, 0x3a98

    iput-wide p3, p0, Landroidx/media3/exoplayer/v$b;->w:J

    const-wide/16 p3, 0xbb8

    iput-wide p3, p0, Landroidx/media3/exoplayer/v$b;->x:J

    new-instance p1, Landroidx/media3/exoplayer/q$b;

    invoke-direct {p1}, Landroidx/media3/exoplayer/q$b;-><init>()V

    invoke-virtual {p1}, Landroidx/media3/exoplayer/q$b;->a()Landroidx/media3/exoplayer/q;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/v$b;->y:Landroidx/media3/exoplayer/o1;

    sget-object p1, Ly0/d;->a:Ly0/d;

    iput-object p1, p0, Landroidx/media3/exoplayer/v$b;->b:Ly0/d;

    const-wide/16 p3, 0x1f4

    iput-wide p3, p0, Landroidx/media3/exoplayer/v$b;->z:J

    const-wide/16 p3, 0x7d0

    iput-wide p3, p0, Landroidx/media3/exoplayer/v$b;->A:J

    iput-boolean p2, p0, Landroidx/media3/exoplayer/v$b;->C:Z

    const-string p1, ""

    iput-object p1, p0, Landroidx/media3/exoplayer/v$b;->G:Ljava/lang/String;

    const/16 p1, -0x3e8

    iput p1, p0, Landroidx/media3/exoplayer/v$b;->k:I

    return-void
.end method

.method public static synthetic a(Landroidx/media3/exoplayer/u2;)Landroidx/media3/exoplayer/u2;
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/v$b;->k(Landroidx/media3/exoplayer/u2;)Landroidx/media3/exoplayer/u2;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic b(Landroid/content/Context;)Landroidx/media3/exoplayer/u2;
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/v$b;->g(Landroid/content/Context;)Landroidx/media3/exoplayer/u2;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic c(Landroid/content/Context;)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/v$b;->h(Landroid/content/Context;)Landroidx/media3/exoplayer/source/r$a;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic d(Landroid/content/Context;)Lr1/e;
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/v$b;->j(Landroid/content/Context;)Lr1/e;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic e(Landroid/content/Context;)Lq1/d0;
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/v$b;->i(Landroid/content/Context;)Lq1/d0;

    move-result-object p0

    return-object p0
.end method

.method private static synthetic g(Landroid/content/Context;)Landroidx/media3/exoplayer/u2;
    .locals 1

    new-instance v0, Landroidx/media3/exoplayer/t;

    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/t;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method private static synthetic h(Landroid/content/Context;)Landroidx/media3/exoplayer/source/r$a;
    .locals 2

    new-instance v0, Landroidx/media3/exoplayer/source/i;

    new-instance v1, Lv1/m;

    invoke-direct {v1}, Lv1/m;-><init>()V

    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/source/i;-><init>(Landroid/content/Context;Lv1/x;)V

    return-object v0
.end method

.method private static synthetic i(Landroid/content/Context;)Lq1/d0;
    .locals 1

    new-instance v0, Lq1/n;

    invoke-direct {v0, p0}, Lq1/n;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

.method private static synthetic j(Landroid/content/Context;)Lr1/e;
    .locals 0

    invoke-static {p0}, Lr1/j;->n(Landroid/content/Context;)Lr1/j;

    move-result-object p0

    return-object p0
.end method

.method private static synthetic k(Landroidx/media3/exoplayer/u2;)Landroidx/media3/exoplayer/u2;
    .locals 0

    return-object p0
.end method


# virtual methods
.method public f()Landroidx/media3/exoplayer/v;
    .locals 2

    iget-boolean v0, p0, Landroidx/media3/exoplayer/v$b;->E:Z

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    invoke-static {v0}, Ly0/a;->g(Z)V

    iput-boolean v1, p0, Landroidx/media3/exoplayer/v$b;->E:Z

    new-instance v0, Landroidx/media3/exoplayer/y0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Landroidx/media3/exoplayer/y0;-><init>(Landroidx/media3/exoplayer/v$b;Lv0/w;)V

    return-object v0
.end method

.method public l(Landroidx/media3/exoplayer/u2;)Landroidx/media3/exoplayer/v$b;
    .locals 1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/v$b;->E:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ly0/a;->g(Z)V

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Landroidx/media3/exoplayer/y;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/y;-><init>(Landroidx/media3/exoplayer/u2;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/v$b;->d:Lcom/google/common/base/Supplier;

    return-object p0
.end method
