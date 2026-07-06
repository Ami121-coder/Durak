.class final Landroidx/media3/exoplayer/m1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;
.implements Landroidx/media3/exoplayer/source/q$a;
.implements Lq1/d0$a;
.implements Landroidx/media3/exoplayer/l2$d;
.implements Landroidx/media3/exoplayer/s$a;
.implements Landroidx/media3/exoplayer/n2$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/m1$f;,
        Landroidx/media3/exoplayer/m1$e;,
        Landroidx/media3/exoplayer/m1$h;,
        Landroidx/media3/exoplayer/m1$b;,
        Landroidx/media3/exoplayer/m1$c;,
        Landroidx/media3/exoplayer/m1$d;,
        Landroidx/media3/exoplayer/m1$g;
    }
.end annotation


# static fields
.field private static final Y:J


# instance fields
.field private A:Landroidx/media3/exoplayer/m2;

.field private B:Landroidx/media3/exoplayer/m1$e;

.field private C:Z

.field private D:Z

.field private E:Z

.field private F:Z

.field private G:J

.field private H:Z

.field private I:I

.field private J:Z

.field private K:Z

.field private L:Z

.field private M:Z

.field private N:I

.field private O:Landroidx/media3/exoplayer/m1$h;

.field private P:J

.field private Q:J

.field private R:I

.field private S:Z

.field private T:Landroidx/media3/exoplayer/ExoPlaybackException;

.field private U:J

.field private V:J

.field private W:Landroidx/media3/exoplayer/v$c;

.field private X:Lv0/b0;

.field private final b:[Landroidx/media3/exoplayer/q2;

.field private final c:Ljava/util/Set;

.field private final d:[Landroidx/media3/exoplayer/s2;

.field private final e:Lq1/d0;

.field private final f:Lq1/e0;

.field private final g:Landroidx/media3/exoplayer/p1;

.field private final h:Lr1/e;

.field private final i:Ly0/j;

.field private final j:Landroid/os/HandlerThread;

.field private final k:Landroid/os/Looper;

.field private final l:Lv0/b0$c;

.field private final m:Lv0/b0$b;

.field private final n:J

.field private final o:Z

.field private final p:Landroidx/media3/exoplayer/s;

.field private final q:Ljava/util/ArrayList;

.field private final r:Ly0/d;

.field private final s:Landroidx/media3/exoplayer/m1$f;

.field private final t:Landroidx/media3/exoplayer/w1;

.field private final u:Landroidx/media3/exoplayer/l2;

.field private final v:Landroidx/media3/exoplayer/o1;

.field private final w:J

.field private final x:Le1/s3;

.field private final y:Z

.field private z:Landroidx/media3/exoplayer/v2;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-wide/16 v0, 0x2710

    invoke-static {v0, v1}, Ly0/n0;->j1(J)J

    move-result-wide v0

    sput-wide v0, Landroidx/media3/exoplayer/m1;->Y:J

    return-void
.end method

.method public constructor <init>([Landroidx/media3/exoplayer/q2;Lq1/d0;Lq1/e0;Landroidx/media3/exoplayer/p1;Lr1/e;IZLe1/a;Landroidx/media3/exoplayer/v2;Landroidx/media3/exoplayer/o1;JZZLandroid/os/Looper;Ly0/d;Landroidx/media3/exoplayer/m1$f;Le1/s3;Landroid/os/Looper;Landroidx/media3/exoplayer/v$c;)V
    .locals 14

    .prologue
    move-object v0, p0

    move-object v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p4

    move-object/from16 v4, p5

    move-object/from16 v5, p8

    move-wide/from16 v6, p11

    move-object/from16 v8, p16

    move-object/from16 v9, p18

    move-object/from16 v10, p19

    move-object/from16 v11, p20

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v12, p17

    iput-object v12, v0, Landroidx/media3/exoplayer/m1;->s:Landroidx/media3/exoplayer/m1$f;

    iput-object v1, v0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    iput-object v2, v0, Landroidx/media3/exoplayer/m1;->e:Lq1/d0;

    move-object/from16 v12, p3

    iput-object v12, v0, Landroidx/media3/exoplayer/m1;->f:Lq1/e0;

    iput-object v3, v0, Landroidx/media3/exoplayer/m1;->g:Landroidx/media3/exoplayer/p1;

    iput-object v4, v0, Landroidx/media3/exoplayer/m1;->h:Lr1/e;

    move/from16 v13, p6

    iput v13, v0, Landroidx/media3/exoplayer/m1;->I:I

    move/from16 v13, p7

    iput-boolean v13, v0, Landroidx/media3/exoplayer/m1;->J:Z

    move-object/from16 v13, p9

    iput-object v13, v0, Landroidx/media3/exoplayer/m1;->z:Landroidx/media3/exoplayer/v2;

    move-object/from16 v13, p10

    iput-object v13, v0, Landroidx/media3/exoplayer/m1;->v:Landroidx/media3/exoplayer/o1;

    iput-wide v6, v0, Landroidx/media3/exoplayer/m1;->w:J

    iput-wide v6, v0, Landroidx/media3/exoplayer/m1;->U:J

    move/from16 v6, p13

    iput-boolean v6, v0, Landroidx/media3/exoplayer/m1;->D:Z

    move/from16 v6, p14

    iput-boolean v6, v0, Landroidx/media3/exoplayer/m1;->y:Z

    iput-object v8, v0, Landroidx/media3/exoplayer/m1;->r:Ly0/d;

    iput-object v9, v0, Landroidx/media3/exoplayer/m1;->x:Le1/s3;

    iput-object v11, v0, Landroidx/media3/exoplayer/m1;->W:Landroidx/media3/exoplayer/v$c;

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v6, v0, Landroidx/media3/exoplayer/m1;->V:J

    iput-wide v6, v0, Landroidx/media3/exoplayer/m1;->G:J

    invoke-interface {v3, v9}, Landroidx/media3/exoplayer/p1;->b(Le1/s3;)J

    move-result-wide v6

    iput-wide v6, v0, Landroidx/media3/exoplayer/m1;->n:J

    invoke-interface {v3, v9}, Landroidx/media3/exoplayer/p1;->g(Le1/s3;)Z

    move-result v3

    iput-boolean v3, v0, Landroidx/media3/exoplayer/m1;->o:Z

    sget-object v3, Lv0/b0;->a:Lv0/b0;

    iput-object v3, v0, Landroidx/media3/exoplayer/m1;->X:Lv0/b0;

    invoke-static/range {p3 .. p3}, Landroidx/media3/exoplayer/m2;->k(Lq1/e0;)Landroidx/media3/exoplayer/m2;

    move-result-object v3

    iput-object v3, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    new-instance v6, Landroidx/media3/exoplayer/m1$e;

    invoke-direct {v6, v3}, Landroidx/media3/exoplayer/m1$e;-><init>(Landroidx/media3/exoplayer/m2;)V

    iput-object v6, v0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    array-length v3, v1

    new-array v3, v3, [Landroidx/media3/exoplayer/s2;

    iput-object v3, v0, Landroidx/media3/exoplayer/m1;->d:[Landroidx/media3/exoplayer/s2;

    invoke-virtual/range {p2 .. p2}, Lq1/d0;->c()Landroidx/media3/exoplayer/s2$a;

    move-result-object v3

    const/4 v6, 0x0

    :goto_0
    array-length v7, v1

    if-ge v6, v7, :cond_1

    aget-object v7, v1, v6

    invoke-interface {v7, v6, v9, v8}, Landroidx/media3/exoplayer/q2;->r(ILe1/s3;Ly0/d;)V

    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->d:[Landroidx/media3/exoplayer/s2;

    aget-object v12, v1, v6

    invoke-interface {v12}, Landroidx/media3/exoplayer/q2;->s()Landroidx/media3/exoplayer/s2;

    move-result-object v12

    aput-object v12, v7, v6

    if-eqz v3, :cond_0

    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->d:[Landroidx/media3/exoplayer/s2;

    aget-object v7, v7, v6

    invoke-interface {v7, v3}, Landroidx/media3/exoplayer/s2;->t(Landroidx/media3/exoplayer/s2$a;)V

    :cond_0
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_1
    new-instance v1, Landroidx/media3/exoplayer/s;

    invoke-direct {v1, p0, v8}, Landroidx/media3/exoplayer/s;-><init>(Landroidx/media3/exoplayer/s$a;Ly0/d;)V

    iput-object v1, v0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, v0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-static {}, Lcom/google/common/collect/Sets;->newIdentityHashSet()Ljava/util/Set;

    move-result-object v1

    iput-object v1, v0, Landroidx/media3/exoplayer/m1;->c:Ljava/util/Set;

    new-instance v1, Lv0/b0$c;

    invoke-direct {v1}, Lv0/b0$c;-><init>()V

    iput-object v1, v0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    new-instance v1, Lv0/b0$b;

    invoke-direct {v1}, Lv0/b0$b;-><init>()V

    iput-object v1, v0, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {v2, p0, v4}, Lq1/d0;->d(Lq1/d0$a;Lr1/e;)V

    const/4 v1, 0x1

    iput-boolean v1, v0, Landroidx/media3/exoplayer/m1;->S:Z

    const/4 v1, 0x0

    move-object/from16 v2, p15

    invoke-interface {v8, v2, v1}, Ly0/d;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)Ly0/j;

    move-result-object v2

    new-instance v3, Landroidx/media3/exoplayer/w1;

    new-instance v4, Landroidx/media3/exoplayer/l1;

    invoke-direct {v4, p0}, Landroidx/media3/exoplayer/l1;-><init>(Landroidx/media3/exoplayer/m1;)V

    invoke-direct {v3, v5, v2, v4, v11}, Landroidx/media3/exoplayer/w1;-><init>(Le1/a;Ly0/j;Landroidx/media3/exoplayer/t1$a;Landroidx/media3/exoplayer/v$c;)V

    iput-object v3, v0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    new-instance v3, Landroidx/media3/exoplayer/l2;

    invoke-direct {v3, p0, v5, v2, v9}, Landroidx/media3/exoplayer/l2;-><init>(Landroidx/media3/exoplayer/l2$d;Le1/a;Ly0/j;Le1/s3;)V

    iput-object v3, v0, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    if-eqz v10, :cond_2

    iput-object v1, v0, Landroidx/media3/exoplayer/m1;->j:Landroid/os/HandlerThread;

    iput-object v10, v0, Landroidx/media3/exoplayer/m1;->k:Landroid/os/Looper;

    goto :goto_1

    :cond_2
    new-instance v1, Landroid/os/HandlerThread;

    const-string v2, "ExoPlayer:Playback"

    const/16 v3, -0x10

    invoke-direct {v1, v2, v3}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;I)V

    iput-object v1, v0, Landroidx/media3/exoplayer/m1;->j:Landroid/os/HandlerThread;

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v1

    iput-object v1, v0, Landroidx/media3/exoplayer/m1;->k:Landroid/os/Looper;

    :goto_1
    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->k:Landroid/os/Looper;

    invoke-interface {v8, v1, p0}, Ly0/d;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)Ly0/j;

    move-result-object v1

    iput-object v1, v0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    return-void
.end method

.method private A([Lq1/y;)Lcom/google/common/collect/ImmutableList;
    .locals 7

    .prologue
    new-instance v0, Lcom/google/common/collect/ImmutableList$Builder;

    invoke-direct {v0}, Lcom/google/common/collect/ImmutableList$Builder;-><init>()V

    array-length v1, p1

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_0
    if-ge v3, v1, :cond_2

    aget-object v5, p1, v3

    if-eqz v5, :cond_1

    invoke-interface {v5, v2}, Lq1/b0;->e(I)Landroidx/media3/common/a;

    move-result-object v5

    iget-object v5, v5, Landroidx/media3/common/a;->k:Landroidx/media3/common/Metadata;

    if-nez v5, :cond_0

    new-instance v5, Landroidx/media3/common/Metadata;

    new-array v6, v2, [Landroidx/media3/common/Metadata$Entry;

    invoke-direct {v5, v6}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V

    invoke-virtual {v0, v5}, Lcom/google/common/collect/ImmutableList$Builder;->add(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList$Builder;

    goto :goto_1

    :cond_0
    invoke-virtual {v0, v5}, Lcom/google/common/collect/ImmutableList$Builder;->add(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList$Builder;

    const/4 v4, 0x1

    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    if-eqz v4, :cond_3

    invoke-virtual {v0}, Lcom/google/common/collect/ImmutableList$Builder;->build()Lcom/google/common/collect/ImmutableList;

    move-result-object p1

    goto :goto_2

    :cond_3
    invoke-static {}, Lcom/google/common/collect/ImmutableList;->of()Lcom/google/common/collect/ImmutableList;

    move-result-object p1

    :goto_2
    return-object p1
.end method

.method private A0(J)V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-nez v0, :cond_0

    const-wide v0, 0xe8d4a51000L

    add-long/2addr p1, v0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/t1;->B(J)J

    move-result-wide p1

    :goto_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/m1;->P:J

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/s;->c(J)V

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length p2, p1

    const/4 v0, 0x0

    :goto_1
    if-ge v0, p2, :cond_2

    aget-object v1, p1, v0

    invoke-static {v1}, Landroidx/media3/exoplayer/m1;->V(Landroidx/media3/exoplayer/q2;)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-wide v2, p0, Landroidx/media3/exoplayer/m1;->P:J

    invoke-interface {v1, v2, v3}, Landroidx/media3/exoplayer/q2;->A(J)V

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->l0()V

    return-void
.end method

.method private B()J
    .locals 5

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v2, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v2, v2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-wide v3, v0, Landroidx/media3/exoplayer/m2;->s:J

    invoke-direct {p0, v1, v2, v3, v4}, Landroidx/media3/exoplayer/m1;->D(Lv0/b0;Ljava/lang/Object;J)J

    move-result-wide v0

    return-wide v0
.end method

.method private static B0(Lv0/b0;Landroidx/media3/exoplayer/m1$d;Lv0/b0$c;Lv0/b0$b;)V
    .locals 4

    .prologue
    iget-object v0, p1, Landroidx/media3/exoplayer/m1$d;->e:Ljava/lang/Object;

    invoke-virtual {p0, v0, p3}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v0

    iget v0, v0, Lv0/b0$b;->c:I

    invoke-virtual {p0, v0, p2}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object p2

    iget p2, p2, Lv0/b0$c;->o:I

    const/4 v0, 0x1

    invoke-virtual {p0, p2, p3, v0}, Lv0/b0;->g(ILv0/b0$b;Z)Lv0/b0$b;

    move-result-object p0

    iget-object p0, p0, Lv0/b0$b;->b:Ljava/lang/Object;

    iget-wide v0, p3, Lv0/b0$b;->d:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p3, v0, v2

    if-eqz p3, :cond_0

    const-wide/16 v2, 0x1

    sub-long/2addr v0, v2

    goto :goto_0

    :cond_0
    const-wide v0, 0x7fffffffffffffffL

    :goto_0
    invoke-virtual {p1, p2, v0, v1, p0}, Landroidx/media3/exoplayer/m1$d;->b(IJLjava/lang/Object;)V

    return-void
.end method

.method private static C(Lq1/y;)[Landroidx/media3/common/a;
    .locals 4

    .prologue
    const/4 v0, 0x0

    if-eqz p0, :cond_0

    invoke-interface {p0}, Lq1/b0;->length()I

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v0

    :goto_0
    new-array v2, v1, [Landroidx/media3/common/a;

    :goto_1
    if-ge v0, v1, :cond_1

    invoke-interface {p0, v0}, Lq1/b0;->e(I)Landroidx/media3/common/a;

    move-result-object v3

    aput-object v3, v2, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-object v2
.end method

.method private static C0(Landroidx/media3/exoplayer/m1$d;Lv0/b0;Lv0/b0;IZLv0/b0$c;Lv0/b0$b;)Z
    .locals 15

    .prologue
    move-object v0, p0

    move-object/from16 v8, p1

    move-object/from16 v1, p2

    move-object/from16 v9, p5

    move-object/from16 v10, p6

    iget-object v2, v0, Landroidx/media3/exoplayer/m1$d;->e:Ljava/lang/Object;

    const/4 v11, 0x0

    const/4 v12, 0x1

    const-wide/high16 v13, -0x8000000000000000L

    if-nez v2, :cond_3

    iget-object v1, v0, Landroidx/media3/exoplayer/m1$d;->b:Landroidx/media3/exoplayer/n2;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/n2;->f()J

    move-result-wide v1

    cmp-long v1, v1, v13

    if-nez v1, :cond_0

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    goto :goto_0

    :cond_0
    iget-object v1, v0, Landroidx/media3/exoplayer/m1$d;->b:Landroidx/media3/exoplayer/n2;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/n2;->f()J

    move-result-wide v1

    invoke-static {v1, v2}, Ly0/n0;->G0(J)J

    move-result-wide v1

    :goto_0
    new-instance v3, Landroidx/media3/exoplayer/m1$h;

    iget-object v4, v0, Landroidx/media3/exoplayer/m1$d;->b:Landroidx/media3/exoplayer/n2;

    invoke-virtual {v4}, Landroidx/media3/exoplayer/n2;->h()Lv0/b0;

    move-result-object v4

    iget-object v5, v0, Landroidx/media3/exoplayer/m1$d;->b:Landroidx/media3/exoplayer/n2;

    invoke-virtual {v5}, Landroidx/media3/exoplayer/n2;->d()I

    move-result v5

    invoke-direct {v3, v4, v5, v1, v2}, Landroidx/media3/exoplayer/m1$h;-><init>(Lv0/b0;IJ)V

    const/4 v4, 0x0

    move-object/from16 v1, p1

    move-object v2, v3

    move v3, v4

    move/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    invoke-static/range {v1 .. v7}, Landroidx/media3/exoplayer/m1;->F0(Lv0/b0;Landroidx/media3/exoplayer/m1$h;ZIZLv0/b0$c;Lv0/b0$b;)Landroid/util/Pair;

    move-result-object v1

    if-nez v1, :cond_1

    return v11

    :cond_1
    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {v8, v2}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v2

    iget-object v3, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {p0, v2, v3, v4, v1}, Landroidx/media3/exoplayer/m1$d;->b(IJLjava/lang/Object;)V

    iget-object v1, v0, Landroidx/media3/exoplayer/m1$d;->b:Landroidx/media3/exoplayer/n2;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/n2;->f()J

    move-result-wide v1

    cmp-long v1, v1, v13

    if-nez v1, :cond_2

    invoke-static {v8, p0, v9, v10}, Landroidx/media3/exoplayer/m1;->B0(Lv0/b0;Landroidx/media3/exoplayer/m1$d;Lv0/b0$c;Lv0/b0$b;)V

    :cond_2
    return v12

    :cond_3
    invoke-virtual {v8, v2}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v2

    const/4 v3, -0x1

    if-ne v2, v3, :cond_4

    return v11

    :cond_4
    iget-object v3, v0, Landroidx/media3/exoplayer/m1$d;->b:Landroidx/media3/exoplayer/n2;

    invoke-virtual {v3}, Landroidx/media3/exoplayer/n2;->f()J

    move-result-wide v3

    cmp-long v3, v3, v13

    if-nez v3, :cond_5

    invoke-static {v8, p0, v9, v10}, Landroidx/media3/exoplayer/m1;->B0(Lv0/b0;Landroidx/media3/exoplayer/m1$d;Lv0/b0$c;Lv0/b0$b;)V

    return v12

    :cond_5
    iput v2, v0, Landroidx/media3/exoplayer/m1$d;->c:I

    iget-object v2, v0, Landroidx/media3/exoplayer/m1$d;->e:Ljava/lang/Object;

    invoke-virtual {v1, v2, v10}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget-boolean v2, v10, Lv0/b0$b;->f:Z

    if-eqz v2, :cond_6

    iget v2, v10, Lv0/b0$b;->c:I

    invoke-virtual {v1, v2, v9}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v2

    iget v2, v2, Lv0/b0$c;->n:I

    iget-object v3, v0, Landroidx/media3/exoplayer/m1$d;->e:Ljava/lang/Object;

    invoke-virtual {v1, v3}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v1

    if-ne v2, v1, :cond_6

    iget-wide v1, v0, Landroidx/media3/exoplayer/m1$d;->d:J

    invoke-virtual/range {p6 .. p6}, Lv0/b0$b;->n()J

    move-result-wide v3

    add-long v5, v1, v3

    iget-object v1, v0, Landroidx/media3/exoplayer/m1$d;->e:Ljava/lang/Object;

    invoke-virtual {v8, v1, v10}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v1

    iget v4, v1, Lv0/b0$b;->c:I

    move-object/from16 v1, p1

    move-object/from16 v2, p5

    move-object/from16 v3, p6

    invoke-virtual/range {v1 .. v6}, Lv0/b0;->j(Lv0/b0$c;Lv0/b0$b;IJ)Landroid/util/Pair;

    move-result-object v1

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {v8, v2}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v2

    iget-object v3, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {p0, v2, v3, v4, v1}, Landroidx/media3/exoplayer/m1$d;->b(IJLjava/lang/Object;)V

    :cond_6
    return v12
.end method

.method private D(Lv0/b0;Ljava/lang/Object;J)J
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {p1, p2, v0}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object p2

    iget p2, p2, Lv0/b0$b;->c:I

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    invoke-virtual {p1, p2, v0}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    iget-wide v0, p1, Lv0/b0$c;->f:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p2, v0, v2

    if-eqz p2, :cond_1

    invoke-virtual {p1}, Lv0/b0$c;->f()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    iget-boolean p2, p1, Lv0/b0$c;->i:Z

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lv0/b0$c;->a()J

    move-result-wide p1

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    iget-wide v0, v0, Lv0/b0$c;->f:J

    sub-long/2addr p1, v0

    invoke-static {p1, p2}, Ly0/n0;->G0(J)J

    move-result-wide p1

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {v0}, Lv0/b0$b;->n()J

    move-result-wide v0

    add-long/2addr p3, v0

    sub-long/2addr p1, p3

    return-wide p1

    :cond_1
    :goto_0
    return-wide v2
.end method

.method private D0(Lv0/b0;Lv0/b0;)V
    .locals 9

    .prologue
    invoke-virtual {p1}, Lv0/b0;->q()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Lv0/b0;->q()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    :goto_0
    if-ltz v0, :cond_2

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Landroidx/media3/exoplayer/m1$d;

    iget v5, p0, Landroidx/media3/exoplayer/m1;->I:I

    iget-boolean v6, p0, Landroidx/media3/exoplayer/m1;->J:Z

    iget-object v7, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    iget-object v8, p0, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    move-object v3, p1

    move-object v4, p2

    invoke-static/range {v2 .. v8}, Landroidx/media3/exoplayer/m1;->C0(Landroidx/media3/exoplayer/m1$d;Lv0/b0;Lv0/b0;IZLv0/b0$c;Lv0/b0$b;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/m1$d;

    iget-object v1, v1, Landroidx/media3/exoplayer/m1$d;->b:Landroidx/media3/exoplayer/n2;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/n2;->k(Z)V

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_1
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_2
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-static {p1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    return-void
.end method

.method private E()J
    .locals 9

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-nez v0, :cond_0

    const-wide/16 v0, 0x0

    return-wide v0

    :cond_0
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->m()J

    move-result-wide v1

    iget-boolean v3, v0, Landroidx/media3/exoplayer/t1;->d:Z

    if-nez v3, :cond_1

    return-wide v1

    :cond_1
    const/4 v3, 0x0

    :goto_0
    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v5, v4

    if-ge v3, v5, :cond_5

    aget-object v4, v4, v3

    invoke-static {v4}, Landroidx/media3/exoplayer/m1;->V(Landroidx/media3/exoplayer/q2;)Z

    move-result v4

    if-eqz v4, :cond_4

    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v4, v4, v3

    invoke-interface {v4}, Landroidx/media3/exoplayer/q2;->y()Ln1/t;

    move-result-object v4

    iget-object v5, v0, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    aget-object v5, v5, v3

    if-eq v4, v5, :cond_2

    goto :goto_1

    :cond_2
    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v4, v4, v3

    invoke-interface {v4}, Landroidx/media3/exoplayer/q2;->z()J

    move-result-wide v4

    const-wide/high16 v6, -0x8000000000000000L

    cmp-long v8, v4, v6

    if-nez v8, :cond_3

    return-wide v6

    :cond_3
    invoke-static {v4, v5, v1, v2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v1

    :cond_4
    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_5
    return-wide v1
.end method

.method private static E0(Lv0/b0;Landroidx/media3/exoplayer/m2;Landroidx/media3/exoplayer/m1$h;Landroidx/media3/exoplayer/w1;IZLv0/b0$c;Lv0/b0$b;)Landroidx/media3/exoplayer/m1$g;
    .locals 30

    .prologue
    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p2

    move/from16 v10, p5

    move-object/from16 v11, p7

    invoke-virtual/range {p0 .. p0}, Lv0/b0;->q()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Landroidx/media3/exoplayer/m1$g;

    invoke-static {}, Landroidx/media3/exoplayer/m2;->l()Landroidx/media3/exoplayer/source/r$b;

    move-result-object v2

    const/4 v8, 0x1

    const/4 v9, 0x0

    const-wide/16 v3, 0x0

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v7, 0x0

    move-object v1, v0

    invoke-direct/range {v1 .. v9}, Landroidx/media3/exoplayer/m1$g;-><init>(Landroidx/media3/exoplayer/source/r$b;JJZZZ)V

    return-object v0

    :cond_0
    iget-object v14, v8, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v12, v14, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-static {v8, v11}, Landroidx/media3/exoplayer/m1;->X(Landroidx/media3/exoplayer/m2;Lv0/b0$b;)Z

    move-result v13

    iget-object v0, v8, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v0

    if-nez v0, :cond_2

    if-eqz v13, :cond_1

    goto :goto_1

    :cond_1
    iget-wide v0, v8, Landroidx/media3/exoplayer/m2;->s:J

    :goto_0
    move-wide v15, v0

    goto :goto_2

    :cond_2
    :goto_1
    iget-wide v0, v8, Landroidx/media3/exoplayer/m2;->c:J

    goto :goto_0

    :goto_2
    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    const/16 v19, 0x0

    const/4 v6, -0x1

    const/16 v20, 0x1

    if-eqz v9, :cond_6

    const/4 v2, 0x1

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move/from16 v3, p4

    move/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v21, v14

    move v14, v6

    move-object/from16 v6, p7

    invoke-static/range {v0 .. v6}, Landroidx/media3/exoplayer/m1;->F0(Lv0/b0;Landroidx/media3/exoplayer/m1$h;ZIZLv0/b0$c;Lv0/b0$b;)Landroid/util/Pair;

    move-result-object v0

    if-nez v0, :cond_3

    invoke-virtual {v7, v10}, Lv0/b0;->a(Z)I

    move-result v0

    move v6, v0

    move-wide v0, v15

    move/from16 v2, v19

    move v3, v2

    move/from16 v4, v20

    goto :goto_5

    :cond_3
    iget-wide v1, v9, Landroidx/media3/exoplayer/m1$h;->c:J

    cmp-long v1, v1, v17

    if-nez v1, :cond_4

    iget-object v0, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {v7, v0, v11}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v0

    iget v6, v0, Lv0/b0$b;->c:I

    move-wide v0, v15

    move/from16 v2, v19

    goto :goto_3

    :cond_4
    iget-object v12, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    move v6, v14

    move/from16 v2, v20

    :goto_3
    iget v3, v8, Landroidx/media3/exoplayer/m2;->e:I

    const/4 v4, 0x4

    if-ne v3, v4, :cond_5

    move/from16 v3, v20

    goto :goto_4

    :cond_5
    move/from16 v3, v19

    :goto_4
    move/from16 v4, v19

    :goto_5
    move-object/from16 v9, p6

    move/from16 v29, v2

    move/from16 v27, v3

    move/from16 v28, v4

    move v3, v6

    :goto_6
    move-object/from16 v6, v21

    goto/16 :goto_a

    :cond_6
    move-object/from16 v21, v14

    move v14, v6

    iget-object v0, v8, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {v7, v10}, Lv0/b0;->a(Z)I

    move-result v0

    :goto_7
    move-object/from16 v9, p6

    move v3, v0

    move-wide v0, v15

    move/from16 v27, v19

    move/from16 v28, v27

    move/from16 v29, v28

    goto :goto_6

    :cond_7
    invoke-virtual {v7, v12}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v0

    if-ne v0, v14, :cond_9

    iget-object v5, v8, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    move-object/from16 v0, p6

    move-object/from16 v1, p7

    move/from16 v2, p4

    move/from16 v3, p5

    move-object v4, v12

    move-object/from16 v6, p0

    invoke-static/range {v0 .. v6}, Landroidx/media3/exoplayer/m1;->G0(Lv0/b0$c;Lv0/b0$b;IZLjava/lang/Object;Lv0/b0;Lv0/b0;)I

    move-result v0

    if-ne v0, v14, :cond_8

    invoke-virtual {v7, v10}, Lv0/b0;->a(Z)I

    move-result v0

    move/from16 v4, v20

    goto :goto_8

    :cond_8
    move/from16 v4, v19

    :goto_8
    move-object/from16 v9, p6

    move v3, v0

    move/from16 v28, v4

    move-wide v0, v15

    move/from16 v27, v19

    move/from16 v29, v27

    goto :goto_6

    :cond_9
    cmp-long v0, v15, v17

    if-nez v0, :cond_a

    invoke-virtual {v7, v12, v11}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v0

    iget v0, v0, Lv0/b0$b;->c:I

    goto :goto_7

    :cond_a
    if-eqz v13, :cond_c

    iget-object v0, v8, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    move-object/from16 v6, v21

    iget-object v1, v6, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {v0, v1, v11}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget-object v0, v8, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget v1, v11, Lv0/b0$b;->c:I

    move-object/from16 v9, p6

    invoke-virtual {v0, v1, v9}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v0

    iget v0, v0, Lv0/b0$c;->n:I

    iget-object v1, v8, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v2, v6, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {v1, v2}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v1

    if-ne v0, v1, :cond_b

    invoke-virtual/range {p7 .. p7}, Lv0/b0$b;->n()J

    move-result-wide v0

    add-long v4, v15, v0

    invoke-virtual {v7, v12, v11}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v0

    iget v3, v0, Lv0/b0$b;->c:I

    move-object/from16 v0, p0

    move-object/from16 v1, p6

    move-object/from16 v2, p7

    invoke-virtual/range {v0 .. v5}, Lv0/b0;->j(Lv0/b0$c;Lv0/b0$b;IJ)Landroid/util/Pair;

    move-result-object v0

    iget-object v12, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    goto :goto_9

    :cond_b
    move-wide v0, v15

    :goto_9
    move v3, v14

    move/from16 v27, v19

    move/from16 v28, v27

    move/from16 v29, v20

    goto :goto_a

    :cond_c
    move-object/from16 v9, p6

    move-object/from16 v6, v21

    move v3, v14

    move-wide v0, v15

    move/from16 v27, v19

    move/from16 v28, v27

    move/from16 v29, v28

    :goto_a
    if-eq v3, v14, :cond_d

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    move-object/from16 v0, p0

    move-object/from16 v1, p6

    move-object/from16 v2, p7

    invoke-virtual/range {v0 .. v5}, Lv0/b0;->j(Lv0/b0$c;Lv0/b0$b;IJ)Landroid/util/Pair;

    move-result-object v0

    iget-object v12, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    move-object/from16 v2, p3

    move-wide/from16 v25, v17

    goto :goto_b

    :cond_d
    move-object/from16 v2, p3

    move-wide/from16 v25, v0

    :goto_b
    invoke-virtual {v2, v7, v12, v0, v1}, Landroidx/media3/exoplayer/w1;->L(Lv0/b0;Ljava/lang/Object;J)Landroidx/media3/exoplayer/source/r$b;

    move-result-object v2

    iget v3, v2, Landroidx/media3/exoplayer/source/r$b;->e:I

    if-eq v3, v14, :cond_f

    iget v4, v6, Landroidx/media3/exoplayer/source/r$b;->e:I

    if-eq v4, v14, :cond_e

    if-lt v3, v4, :cond_e

    goto :goto_c

    :cond_e
    move/from16 v3, v19

    goto :goto_d

    :cond_f
    :goto_c
    move/from16 v3, v20

    :goto_d
    iget-object v4, v6, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {v4, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_10

    invoke-virtual {v6}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v4

    if-nez v4, :cond_10

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v4

    if-nez v4, :cond_10

    if-eqz v3, :cond_10

    goto :goto_e

    :cond_10
    move/from16 v20, v19

    :goto_e
    invoke-virtual {v7, v12, v11}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v17

    move v12, v13

    move-object v13, v6

    move-object v3, v6

    move-wide v14, v15

    move-object/from16 v16, v2

    move-wide/from16 v18, v25

    invoke-static/range {v12 .. v19}, Landroidx/media3/exoplayer/m1;->T(ZLandroidx/media3/exoplayer/source/r$b;JLandroidx/media3/exoplayer/source/r$b;Lv0/b0$b;J)Z

    move-result v4

    if-nez v20, :cond_11

    if-eqz v4, :cond_12

    :cond_11
    move-object v2, v3

    :cond_12
    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v4

    if-eqz v4, :cond_13

    invoke-virtual {v2, v3}, Landroidx/media3/exoplayer/source/r$b;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_14

    iget-wide v0, v8, Landroidx/media3/exoplayer/m2;->s:J

    :cond_13
    :goto_f
    move-wide/from16 v23, v0

    goto :goto_10

    :cond_14
    iget-object v0, v2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {v7, v0, v11}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget v0, v2, Landroidx/media3/exoplayer/source/r$b;->c:I

    iget v1, v2, Landroidx/media3/exoplayer/source/r$b;->b:I

    invoke-virtual {v11, v1}, Lv0/b0$b;->k(I)I

    move-result v1

    if-ne v0, v1, :cond_15

    invoke-virtual/range {p7 .. p7}, Lv0/b0$b;->g()J

    move-result-wide v0

    goto :goto_f

    :cond_15
    const-wide/16 v0, 0x0

    goto :goto_f

    :goto_10
    new-instance v0, Landroidx/media3/exoplayer/m1$g;

    move-object/from16 v21, v0

    move-object/from16 v22, v2

    invoke-direct/range {v21 .. v29}, Landroidx/media3/exoplayer/m1$g;-><init>(Landroidx/media3/exoplayer/source/r$b;JJZZZ)V

    return-object v0
.end method

.method private F(Lv0/b0;)Landroid/util/Pair;
    .locals 9

    .prologue
    invoke-virtual {p1}, Lv0/b0;->q()Z

    move-result v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {}, Landroidx/media3/exoplayer/m2;->l()Landroidx/media3/exoplayer/source/r$b;

    move-result-object p1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-static {p1, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p1

    return-object p1

    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/m1;->J:Z

    invoke-virtual {p1, v0}, Lv0/b0;->a(Z)I

    move-result v6

    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    iget-object v5, p0, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    move-object v3, p1

    invoke-virtual/range {v3 .. v8}, Lv0/b0;->j(Lv0/b0$c;Lv0/b0$b;IJ)Landroid/util/Pair;

    move-result-object v0

    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    iget-object v4, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {v3, p1, v4, v1, v2}, Landroidx/media3/exoplayer/w1;->L(Lv0/b0;Ljava/lang/Object;J)Landroidx/media3/exoplayer/source/r$b;

    move-result-object v3

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, v3, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {p1, v0, v4}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget p1, v3, Landroidx/media3/exoplayer/source/r$b;->c:I

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    iget v4, v3, Landroidx/media3/exoplayer/source/r$b;->b:I

    invoke-virtual {v0, v4}, Lv0/b0$b;->k(I)I

    move-result v0

    if-ne p1, v0, :cond_1

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {p1}, Lv0/b0$b;->g()J

    move-result-wide v1

    :cond_1
    move-wide v4, v1

    :cond_2
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-static {v3, p1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p1

    return-object p1
.end method

.method private static F0(Lv0/b0;Landroidx/media3/exoplayer/m1$h;ZIZLv0/b0$c;Lv0/b0$b;)Landroid/util/Pair;
    .locals 13

    .prologue
    move-object v7, p0

    move-object v0, p1

    move-object/from16 v8, p6

    iget-object v1, v0, Landroidx/media3/exoplayer/m1$h;->a:Lv0/b0;

    invoke-virtual {p0}, Lv0/b0;->q()Z

    move-result v2

    const/4 v9, 0x0

    if-eqz v2, :cond_0

    return-object v9

    :cond_0
    invoke-virtual {v1}, Lv0/b0;->q()Z

    move-result v2

    if-eqz v2, :cond_1

    move-object v10, v7

    goto :goto_0

    :cond_1
    move-object v10, v1

    :goto_0
    :try_start_0
    iget v4, v0, Landroidx/media3/exoplayer/m1$h;->b:I

    iget-wide v5, v0, Landroidx/media3/exoplayer/m1$h;->c:J

    move-object v1, v10

    move-object/from16 v2, p5

    move-object/from16 v3, p6

    invoke-virtual/range {v1 .. v6}, Lv0/b0;->j(Lv0/b0$c;Lv0/b0$b;IJ)Landroid/util/Pair;

    move-result-object v1
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {p0, v10}, Lv0/b0;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    return-object v1

    :cond_2
    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {p0, v2}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v2

    const/4 v11, -0x1

    if-eq v2, v11, :cond_4

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {v10, v2, v8}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v2

    iget-boolean v2, v2, Lv0/b0$b;->f:Z

    if-eqz v2, :cond_3

    iget v2, v8, Lv0/b0$b;->c:I

    move-object/from16 v12, p5

    invoke-virtual {v10, v2, v12}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v2

    iget v2, v2, Lv0/b0$c;->n:I

    iget-object v3, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {v10, v3}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v3

    if-ne v2, v3, :cond_3

    iget-object v1, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {p0, v1, v8}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v1

    iget v3, v1, Lv0/b0$b;->c:I

    iget-wide v4, v0, Landroidx/media3/exoplayer/m1$h;->c:J

    move-object v0, p0

    move-object/from16 v1, p5

    move-object/from16 v2, p6

    invoke-virtual/range {v0 .. v5}, Lv0/b0;->j(Lv0/b0$c;Lv0/b0$b;IJ)Landroid/util/Pair;

    move-result-object v1

    :cond_3
    return-object v1

    :cond_4
    move-object/from16 v12, p5

    if-eqz p2, :cond_5

    iget-object v4, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    move-object/from16 v0, p5

    move-object/from16 v1, p6

    move/from16 v2, p3

    move/from16 v3, p4

    move-object v5, v10

    move-object v6, p0

    invoke-static/range {v0 .. v6}, Landroidx/media3/exoplayer/m1;->G0(Lv0/b0$c;Lv0/b0$b;IZLjava/lang/Object;Lv0/b0;Lv0/b0;)I

    move-result v3

    if-eq v3, v11, :cond_5

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    move-object v0, p0

    move-object/from16 v1, p5

    move-object/from16 v2, p6

    invoke-virtual/range {v0 .. v5}, Lv0/b0;->j(Lv0/b0$c;Lv0/b0$b;IJ)Landroid/util/Pair;

    move-result-object v0

    return-object v0

    :catch_0
    :cond_5
    return-object v9
.end method

.method static G0(Lv0/b0$c;Lv0/b0$b;IZLjava/lang/Object;Lv0/b0;Lv0/b0;)I
    .locals 9

    .prologue
    invoke-virtual {p5, p4, p1}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v0

    iget v0, v0, Lv0/b0$b;->c:I

    invoke-virtual {p5, v0, p0}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v0

    iget-object v0, v0, Lv0/b0$c;->a:Ljava/lang/Object;

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    invoke-virtual {p6}, Lv0/b0;->p()I

    move-result v3

    if-ge v2, v3, :cond_1

    invoke-virtual {p6, v2, p0}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v3

    iget-object v3, v3, Lv0/b0$c;->a:Ljava/lang/Object;

    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    return v2

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p5, p4}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result p4

    invoke-virtual {p5}, Lv0/b0;->i()I

    move-result v0

    const/4 v2, -0x1

    move v4, p4

    move p4, v2

    :goto_1
    if-ge v1, v0, :cond_3

    if-ne p4, v2, :cond_3

    move-object v3, p5

    move-object v5, p1

    move-object v6, p0

    move v7, p2

    move v8, p3

    invoke-virtual/range {v3 .. v8}, Lv0/b0;->d(ILv0/b0$b;Lv0/b0$c;IZ)I

    move-result v4

    if-ne v4, v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p5, v4}, Lv0/b0;->m(I)Ljava/lang/Object;

    move-result-object p4

    invoke-virtual {p6, p4}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result p4

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_3
    :goto_2
    if-ne p4, v2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p6, p4, p1}, Lv0/b0;->f(ILv0/b0$b;)Lv0/b0$b;

    move-result-object p0

    iget v2, p0, Lv0/b0$b;->c:I

    :goto_3
    return v2
.end method

.method private H()J
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v0, v0, Landroidx/media3/exoplayer/m2;->q:J

    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/m1;->I(J)J

    move-result-wide v0

    return-wide v0
.end method

.method private H0(J)V
    .locals 10

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v0, v0, Landroidx/media3/exoplayer/m2;->e:I

    const/4 v1, 0x3

    if-ne v0, v1, :cond_1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/m1;->y:Z

    if-nez v0, :cond_0

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->i1()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const-wide/16 v0, 0x3e8

    goto :goto_0

    :cond_1
    sget-wide v0, Landroidx/media3/exoplayer/m1;->Y:J

    :goto_0
    iget-boolean v2, p0, Landroidx/media3/exoplayer/m1;->y:Z

    if-eqz v2, :cond_3

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->i1()Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v3, v2

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v3, :cond_3

    aget-object v5, v2, v4

    invoke-static {v5}, Landroidx/media3/exoplayer/m1;->V(Landroidx/media3/exoplayer/q2;)Z

    move-result v6

    if-eqz v6, :cond_2

    iget-wide v6, p0, Landroidx/media3/exoplayer/m1;->P:J

    iget-wide v8, p0, Landroidx/media3/exoplayer/m1;->Q:J

    invoke-interface {v5, v6, v7, v8, v9}, Landroidx/media3/exoplayer/q2;->p(JJ)J

    move-result-wide v5

    invoke-static {v5, v6}, Ly0/n0;->j1(J)J

    move-result-wide v5

    invoke-static {v0, v1, v5, v6}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_3
    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/4 v3, 0x2

    add-long/2addr p1, v0

    invoke-interface {v2, v3, p1, p2}, Ly0/j;->i(IJ)Z

    return-void
.end method

.method private I(J)J
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->m()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    const-wide/16 v1, 0x0

    if-nez v0, :cond_0

    return-wide v1

    :cond_0
    iget-wide v3, p0, Landroidx/media3/exoplayer/m1;->P:J

    invoke-virtual {v0, v3, v4}, Landroidx/media3/exoplayer/t1;->A(J)J

    move-result-wide v3

    sub-long/2addr p1, v3

    invoke-static {v1, v2, p1, p2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method private I0(Z)V
    .locals 11

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    iget-object v0, v0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v0, v0, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v3, v1, Landroidx/media3/exoplayer/m2;->s:J

    const/4 v5, 0x1

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, v0

    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/m1;->L0(Landroidx/media3/exoplayer/source/r$b;JZZ)J

    move-result-wide v3

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v1, v1, Landroidx/media3/exoplayer/m2;->s:J

    cmp-long v1, v3, v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v5, v1, Landroidx/media3/exoplayer/m2;->c:J

    iget-wide v7, v1, Landroidx/media3/exoplayer/m2;->d:J

    const/4 v10, 0x5

    move-object v1, p0

    move-object v2, v0

    move v9, p1

    invoke-direct/range {v1 .. v10}, Landroidx/media3/exoplayer/m1;->Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    :cond_0
    return-void
.end method

.method private J(Landroidx/media3/exoplayer/source/q;)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/w1;->B(Landroidx/media3/exoplayer/source/q;)Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    iget-wide v0, p0, Landroidx/media3/exoplayer/m1;->P:J

    invoke-virtual {p1, v0, v1}, Landroidx/media3/exoplayer/w1;->F(J)V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->a0()V

    return-void
.end method

.method private J0(Landroidx/media3/exoplayer/m1$h;)V
    .locals 18

    .prologue
    move-object/from16 v11, p0

    move-object/from16 v0, p1

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    const/4 v8, 0x1

    invoke-virtual {v1, v8}, Landroidx/media3/exoplayer/m1$e;->b(I)V

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget v4, v11, Landroidx/media3/exoplayer/m1;->I:I

    iget-boolean v5, v11, Landroidx/media3/exoplayer/m1;->J:Z

    iget-object v6, v11, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    iget-object v7, v11, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    const/4 v3, 0x1

    move-object/from16 v2, p1

    invoke-static/range {v1 .. v7}, Landroidx/media3/exoplayer/m1;->F0(Lv0/b0;Landroidx/media3/exoplayer/m1$h;ZIZLv0/b0$c;Lv0/b0$b;)Landroid/util/Pair;

    move-result-object v1

    const-wide/16 v2, 0x0

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v6, 0x0

    if-nez v1, :cond_0

    iget-object v7, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v7, v7, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-direct {v11, v7}, Landroidx/media3/exoplayer/m1;->F(Lv0/b0;)Landroid/util/Pair;

    move-result-object v7

    iget-object v9, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v9, Landroidx/media3/exoplayer/source/r$b;

    iget-object v7, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v7, Ljava/lang/Long;

    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    move-result-wide v12

    iget-object v7, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v7, v7, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v7}, Lv0/b0;->q()Z

    move-result v7

    xor-int/2addr v7, v8

    move v10, v7

    move-wide/from16 v16, v4

    :goto_0
    move-wide v4, v12

    move-wide/from16 v12, v16

    goto/16 :goto_4

    :cond_0
    iget-object v7, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    iget-object v9, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v9, Ljava/lang/Long;

    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    move-result-wide v12

    iget-wide v9, v0, Landroidx/media3/exoplayer/m1$h;->c:J

    cmp-long v9, v9, v4

    if-nez v9, :cond_1

    move-wide v9, v4

    goto :goto_1

    :cond_1
    move-wide v9, v12

    :goto_1
    iget-object v14, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    iget-object v15, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v15, v15, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v14, v15, v7, v12, v13}, Landroidx/media3/exoplayer/w1;->L(Lv0/b0;Ljava/lang/Object;J)Landroidx/media3/exoplayer/source/r$b;

    move-result-object v7

    invoke-virtual {v7}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v14

    if-eqz v14, :cond_3

    iget-object v4, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v4, v4, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v5, v7, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v12, v11, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {v4, v5, v12}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget-object v4, v11, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    iget v5, v7, Landroidx/media3/exoplayer/source/r$b;->b:I

    invoke-virtual {v4, v5}, Lv0/b0$b;->k(I)I

    move-result v4

    iget v5, v7, Landroidx/media3/exoplayer/source/r$b;->c:I

    if-ne v4, v5, :cond_2

    iget-object v4, v11, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {v4}, Lv0/b0$b;->g()J

    move-result-wide v4

    move-wide v12, v4

    goto :goto_2

    :cond_2
    move-wide v12, v2

    :goto_2
    move-wide v4, v12

    move-wide v12, v9

    move-object v9, v7

    move v10, v8

    goto :goto_4

    :cond_3
    iget-wide v14, v0, Landroidx/media3/exoplayer/m1$h;->c:J

    cmp-long v4, v14, v4

    if-nez v4, :cond_4

    move v4, v8

    goto :goto_3

    :cond_4
    move v4, v6

    :goto_3
    move-wide/from16 v16, v9

    move v10, v4

    move-object v9, v7

    goto :goto_0

    :goto_4
    :try_start_0
    iget-object v7, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v7, v7, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v7}, Lv0/b0;->q()Z

    move-result v7

    if-eqz v7, :cond_5

    iput-object v0, v11, Landroidx/media3/exoplayer/m1;->O:Landroidx/media3/exoplayer/m1$h;

    goto :goto_5

    :catchall_0
    move-exception v0

    move-wide v7, v4

    goto/16 :goto_a

    :cond_5
    const/4 v0, 0x4

    if-nez v1, :cond_7

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v1, v1, Landroidx/media3/exoplayer/m2;->e:I

    if-eq v1, v8, :cond_6

    invoke-direct {v11, v0}, Landroidx/media3/exoplayer/m1;->f1(I)V

    :cond_6
    invoke-direct {v11, v6, v8, v6, v8}, Landroidx/media3/exoplayer/m1;->y0(ZZZZ)V

    :goto_5
    move-wide v7, v4

    goto/16 :goto_9

    :cond_7
    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v9, v1}, Landroidx/media3/exoplayer/source/r$b;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_a

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    if-eqz v1, :cond_8

    iget-boolean v7, v1, Landroidx/media3/exoplayer/t1;->d:Z

    if-eqz v7, :cond_8

    cmp-long v2, v4, v2

    if-eqz v2, :cond_8

    iget-object v1, v1, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    iget-object v2, v11, Landroidx/media3/exoplayer/m1;->z:Landroidx/media3/exoplayer/v2;

    invoke-interface {v1, v4, v5, v2}, Landroidx/media3/exoplayer/source/q;->c(JLandroidx/media3/exoplayer/v2;)J

    move-result-wide v1

    goto :goto_6

    :cond_8
    move-wide v1, v4

    :goto_6
    invoke-static {v1, v2}, Ly0/n0;->j1(J)J

    move-result-wide v14

    iget-object v3, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v6, v3, Landroidx/media3/exoplayer/m2;->s:J

    invoke-static {v6, v7}, Ly0/n0;->j1(J)J

    move-result-wide v6

    cmp-long v3, v14, v6

    if-nez v3, :cond_b

    iget-object v3, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v6, v3, Landroidx/media3/exoplayer/m2;->e:I

    const/4 v7, 0x2

    if-eq v6, v7, :cond_9

    const/4 v7, 0x3

    if-ne v6, v7, :cond_b

    :cond_9
    iget-wide v7, v3, Landroidx/media3/exoplayer/m2;->s:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x2

    move-object/from16 v1, p0

    move-object v2, v9

    move-wide v3, v7

    move-wide v5, v12

    move v9, v10

    move v10, v0

    invoke-direct/range {v1 .. v10}, Landroidx/media3/exoplayer/m1;->Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iput-object v0, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    return-void

    :cond_a
    move-wide v1, v4

    :cond_b
    :try_start_1
    iget-object v3, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v3, v3, Landroidx/media3/exoplayer/m2;->e:I

    if-ne v3, v0, :cond_c

    move v0, v8

    goto :goto_7

    :cond_c
    const/4 v0, 0x0

    :goto_7
    invoke-direct {v11, v9, v1, v2, v0}, Landroidx/media3/exoplayer/m1;->K0(Landroidx/media3/exoplayer/source/r$b;JZ)J

    move-result-wide v14
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    cmp-long v0, v4, v14

    if-eqz v0, :cond_d

    goto :goto_8

    :cond_d
    const/4 v8, 0x0

    :goto_8
    or-int/2addr v10, v8

    :try_start_2
    iget-object v0, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v4, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v5, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    const/4 v8, 0x1

    move-object/from16 v1, p0

    move-object v2, v4

    move-object v3, v9

    move-wide v6, v12

    invoke-direct/range {v1 .. v8}, Landroidx/media3/exoplayer/m1;->u1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;Lv0/b0;Landroidx/media3/exoplayer/source/r$b;JZ)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    move-wide v7, v14

    :goto_9
    const/4 v0, 0x2

    move-object/from16 v1, p0

    move-object v2, v9

    move-wide v3, v7

    move-wide v5, v12

    move v9, v10

    move v10, v0

    invoke-direct/range {v1 .. v10}, Landroidx/media3/exoplayer/m1;->Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iput-object v0, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    return-void

    :catchall_1
    move-exception v0

    move-wide v7, v14

    :goto_a
    const/4 v14, 0x2

    move-object/from16 v1, p0

    move-object v2, v9

    move-wide v3, v7

    move-wide v5, v12

    move v9, v10

    move v10, v14

    invoke-direct/range {v1 .. v10}, Landroidx/media3/exoplayer/m1;->Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;

    move-result-object v1

    iput-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    throw v0
.end method

.method private K(Ljava/io/IOException;I)V
    .locals 1

    .prologue
    invoke-static {p1, p2}, Landroidx/media3/exoplayer/ExoPlaybackException;->d(Ljava/io/IOException;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    iget-object p2, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {p2}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object p2

    if-eqz p2, :cond_0

    iget-object p2, p2, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object p2, p2, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/ExoPlaybackException;->a(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    :cond_0
    const-string p2, "ExoPlayerImplInternal"

    const-string v0, "Playback error"

    invoke-static {p2, v0, p1}, Ly0/n;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p2, 0x0

    invoke-direct {p0, p2, p2}, Landroidx/media3/exoplayer/m1;->n1(ZZ)V

    iget-object p2, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual {p2, p1}, Landroidx/media3/exoplayer/m2;->f(Landroidx/media3/exoplayer/ExoPlaybackException;)Landroidx/media3/exoplayer/m2;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    return-void
.end method

.method private K0(Landroidx/media3/exoplayer/source/r$b;JZ)J
    .locals 7

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    :goto_0
    move v5, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    move-object v1, p0

    move-object v2, p1

    move-wide v3, p2

    move v6, p4

    invoke-direct/range {v1 .. v6}, Landroidx/media3/exoplayer/m1;->L0(Landroidx/media3/exoplayer/source/r$b;JZZ)J

    move-result-wide p1

    return-wide p1
.end method

.method private L(Z)V
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->m()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    goto :goto_0

    :cond_0
    iget-object v1, v0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v1, v1, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v2, v2, Landroidx/media3/exoplayer/m2;->k:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v2, v1}, Landroidx/media3/exoplayer/source/r$b;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual {v3, v1}, Landroidx/media3/exoplayer/m2;->c(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/m2;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    if-nez v0, :cond_2

    iget-wide v3, v1, Landroidx/media3/exoplayer/m2;->s:J

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->j()J

    move-result-wide v3

    :goto_1
    iput-wide v3, v1, Landroidx/media3/exoplayer/m2;->q:J

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->H()J

    move-result-wide v3

    iput-wide v3, v1, Landroidx/media3/exoplayer/m2;->r:J

    if-eqz v2, :cond_3

    if-eqz p1, :cond_4

    :cond_3
    if-eqz v0, :cond_4

    iget-boolean p1, v0, Landroidx/media3/exoplayer/t1;->d:Z

    if-eqz p1, :cond_4

    iget-object p1, v0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object p1, p1, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->o()Ln1/y;

    move-result-object v1

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v0

    invoke-direct {p0, p1, v1, v0}, Landroidx/media3/exoplayer/m1;->q1(Landroidx/media3/exoplayer/source/r$b;Ln1/y;Lq1/e0;)V

    :cond_4
    return-void
.end method

.method private L0(Landroidx/media3/exoplayer/source/r$b;JZZ)J
    .locals 5

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->o1()V

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v1, v0}, Landroidx/media3/exoplayer/m1;->v1(ZZ)V

    const/4 v0, 0x2

    if-nez p5, :cond_0

    iget-object p5, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget p5, p5, Landroidx/media3/exoplayer/m2;->e:I

    const/4 v2, 0x3

    if-ne p5, v2, :cond_1

    :cond_0
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/m1;->f1(I)V

    :cond_1
    iget-object p5, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {p5}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object p5

    move-object v2, p5

    :goto_0
    if-eqz v2, :cond_3

    iget-object v3, v2, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v3, v3, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {p1, v3}, Landroidx/media3/exoplayer/source/r$b;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Landroidx/media3/exoplayer/t1;->k()Landroidx/media3/exoplayer/t1;

    move-result-object v2

    goto :goto_0

    :cond_3
    :goto_1
    if-nez p4, :cond_4

    if-ne p5, v2, :cond_4

    if-eqz v2, :cond_7

    invoke-virtual {v2, p2, p3}, Landroidx/media3/exoplayer/t1;->B(J)J

    move-result-wide p4

    const-wide/16 v3, 0x0

    cmp-long p1, p4, v3

    if-gez p1, :cond_7

    :cond_4
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length p4, p1

    move p5, v1

    :goto_2
    if-ge p5, p4, :cond_5

    aget-object v3, p1, p5

    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/m1;->t(Landroidx/media3/exoplayer/q2;)V

    add-int/lit8 p5, p5, 0x1

    goto :goto_2

    :cond_5
    if-eqz v2, :cond_7

    :goto_3
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object p1

    if-eq p1, v2, :cond_6

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/w1;->b()Landroidx/media3/exoplayer/t1;

    goto :goto_3

    :cond_6
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/w1;->I(Landroidx/media3/exoplayer/t1;)Z

    const-wide p4, 0xe8d4a51000L

    invoke-virtual {v2, p4, p5}, Landroidx/media3/exoplayer/t1;->z(J)V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->w()V

    :cond_7
    if-eqz v2, :cond_a

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/w1;->I(Landroidx/media3/exoplayer/t1;)Z

    iget-boolean p1, v2, Landroidx/media3/exoplayer/t1;->d:Z

    if-nez p1, :cond_8

    iget-object p1, v2, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    invoke-virtual {p1, p2, p3}, Landroidx/media3/exoplayer/u1;->b(J)Landroidx/media3/exoplayer/u1;

    move-result-object p1

    iput-object p1, v2, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    goto :goto_4

    :cond_8
    iget-boolean p1, v2, Landroidx/media3/exoplayer/t1;->e:Z

    if-eqz p1, :cond_9

    iget-object p1, v2, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    invoke-interface {p1, p2, p3}, Landroidx/media3/exoplayer/source/q;->seekToUs(J)J

    move-result-wide p2

    iget-object p1, v2, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    iget-wide p4, p0, Landroidx/media3/exoplayer/m1;->n:J

    sub-long p4, p2, p4

    iget-boolean v2, p0, Landroidx/media3/exoplayer/m1;->o:Z

    invoke-interface {p1, p4, p5, v2}, Landroidx/media3/exoplayer/source/q;->discardBuffer(JZ)V

    :cond_9
    :goto_4
    invoke-direct {p0, p2, p3}, Landroidx/media3/exoplayer/m1;->A0(J)V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->a0()V

    goto :goto_5

    :cond_a
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/w1;->f()V

    invoke-direct {p0, p2, p3}, Landroidx/media3/exoplayer/m1;->A0(J)V

    :goto_5
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->L(Z)V

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    invoke-interface {p1, v0}, Ly0/j;->h(I)Z

    return-wide p2
.end method

.method private M(Lv0/b0;Z)V
    .locals 27

    .prologue
    move-object/from16 v11, p0

    move-object/from16 v12, p1

    iget-object v2, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v3, v11, Landroidx/media3/exoplayer/m1;->O:Landroidx/media3/exoplayer/m1$h;

    iget-object v4, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    iget v5, v11, Landroidx/media3/exoplayer/m1;->I:I

    iget-boolean v6, v11, Landroidx/media3/exoplayer/m1;->J:Z

    iget-object v7, v11, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    iget-object v8, v11, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    move-object/from16 v1, p1

    invoke-static/range {v1 .. v8}, Landroidx/media3/exoplayer/m1;->E0(Lv0/b0;Landroidx/media3/exoplayer/m2;Landroidx/media3/exoplayer/m1$h;Landroidx/media3/exoplayer/w1;IZLv0/b0$c;Lv0/b0$b;)Landroidx/media3/exoplayer/m1$g;

    move-result-object v7

    iget-object v9, v7, Landroidx/media3/exoplayer/m1$g;->a:Landroidx/media3/exoplayer/source/r$b;

    iget-wide v13, v7, Landroidx/media3/exoplayer/m1$g;->c:J

    iget-boolean v0, v7, Landroidx/media3/exoplayer/m1$g;->d:Z

    iget-wide v5, v7, Landroidx/media3/exoplayer/m1$g;->b:J

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v1, v9}, Landroidx/media3/exoplayer/source/r$b;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v10, 0x1

    const/4 v15, 0x0

    if-eqz v1, :cond_1

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v1, v1, Landroidx/media3/exoplayer/m2;->s:J

    cmp-long v1, v5, v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    move/from16 v16, v15

    goto :goto_1

    :cond_1
    :goto_0
    move/from16 v16, v10

    :goto_1
    const/4 v8, 0x2

    const/16 v17, 0x3

    const-wide v18, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v2, 0x4

    :try_start_0
    iget-boolean v1, v7, Landroidx/media3/exoplayer/m1$g;->e:Z

    if-eqz v1, :cond_3

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v1, v1, Landroidx/media3/exoplayer/m2;->e:I

    if-eq v1, v10, :cond_2

    invoke-direct {v11, v2}, Landroidx/media3/exoplayer/m1;->f1(I)V

    goto :goto_2

    :catchall_0
    move-exception v0

    move/from16 v20, v2

    move v4, v8

    const/4 v8, 0x0

    const/4 v10, -0x1

    goto/16 :goto_c

    :cond_2
    :goto_2
    invoke-direct {v11, v15, v15, v15, v10}, Landroidx/media3/exoplayer/m1;->y0(ZZZZ)V

    :cond_3
    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    array-length v2, v1

    move v3, v15

    :goto_3
    if-ge v3, v2, :cond_4

    aget-object v4, v1, v3

    invoke-interface {v4, v12}, Landroidx/media3/exoplayer/q2;->q(Lv0/b0;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    :catchall_1
    move-exception v0

    move v4, v8

    const/4 v8, 0x0

    const/4 v10, -0x1

    const/16 v20, 0x4

    goto/16 :goto_c

    :cond_4
    if-nez v16, :cond_6

    :try_start_2
    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    iget-wide v3, v11, Landroidx/media3/exoplayer/m1;->P:J

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->E()J

    move-result-wide v23
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    const/16 v20, 0x4

    move-object/from16 v2, p1

    const/4 v10, -0x1

    move-wide/from16 v25, v5

    move-wide/from16 v5, v23

    :try_start_3
    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/w1;->R(Lv0/b0;JJ)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-direct {v11, v15}, Landroidx/media3/exoplayer/m1;->I0(Z)V

    :cond_5
    move-wide/from16 v5, v25

    goto :goto_7

    :catchall_2
    move-exception v0

    move v4, v8

    move-wide/from16 v5, v25

    :goto_4
    const/4 v8, 0x0

    goto/16 :goto_c

    :catchall_3
    move-exception v0

    move-wide/from16 v25, v5

    const/4 v10, -0x1

    const/16 v20, 0x4

    :goto_5
    move v4, v8

    goto :goto_4

    :cond_6
    move-wide/from16 v25, v5

    const/4 v10, -0x1

    const/16 v20, 0x4

    invoke-virtual/range {p1 .. p1}, Lv0/b0;->q()Z

    move-result v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-nez v1, :cond_5

    :try_start_4
    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_5

    :goto_6
    if-eqz v1, :cond_8

    :try_start_5
    iget-object v2, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v2, v2, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v2, v9}, Landroidx/media3/exoplayer/source/r$b;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    iget-object v2, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    iget-object v3, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    invoke-virtual {v2, v12, v3}, Landroidx/media3/exoplayer/w1;->v(Lv0/b0;Landroidx/media3/exoplayer/u1;)Landroidx/media3/exoplayer/u1;

    move-result-object v2

    iput-object v2, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/t1;->C()V

    :cond_7
    invoke-virtual {v1}, Landroidx/media3/exoplayer/t1;->k()Landroidx/media3/exoplayer/t1;

    move-result-object v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_6

    :cond_8
    move-wide/from16 v5, v25

    :try_start_6
    invoke-direct {v11, v9, v5, v6, v0}, Landroidx/media3/exoplayer/m1;->K0(Landroidx/media3/exoplayer/source/r$b;JZ)J

    move-result-wide v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    move-wide/from16 v22, v0

    goto :goto_8

    :catchall_4
    move-exception v0

    goto :goto_5

    :catchall_5
    move-exception v0

    move-wide/from16 v5, v25

    goto :goto_5

    :goto_7
    move-wide/from16 v22, v5

    :goto_8
    iget-object v0, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v4, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v5, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-boolean v0, v7, Landroidx/media3/exoplayer/m1$g;->f:Z

    if-eqz v0, :cond_9

    move-wide/from16 v6, v22

    goto :goto_9

    :cond_9
    move-wide/from16 v6, v18

    :goto_9
    const/4 v0, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object v3, v9

    move v8, v0

    invoke-direct/range {v1 .. v8}, Landroidx/media3/exoplayer/m1;->u1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;Lv0/b0;Landroidx/media3/exoplayer/source/r$b;JZ)V

    if-nez v16, :cond_a

    iget-object v0, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v0, v0, Landroidx/media3/exoplayer/m2;->c:J

    cmp-long v0, v13, v0

    if-eqz v0, :cond_d

    :cond_a
    iget-object v0, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v1, v1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    if-eqz v16, :cond_b

    if-eqz p2, :cond_b

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v2

    if-nez v2, :cond_b

    iget-object v2, v11, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {v0, v1, v2}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v0

    iget-boolean v0, v0, Lv0/b0$b;->f:Z

    if-nez v0, :cond_b

    const/16 v21, 0x1

    goto :goto_a

    :cond_b
    move/from16 v21, v15

    :goto_a
    iget-object v0, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v7, v0, Landroidx/media3/exoplayer/m2;->d:J

    invoke-virtual {v12, v1}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v0

    if-ne v0, v10, :cond_c

    move/from16 v10, v20

    goto :goto_b

    :cond_c
    move/from16 v10, v17

    :goto_b
    move-object/from16 v1, p0

    move-object v2, v9

    move-wide/from16 v3, v22

    move-wide v5, v13

    move/from16 v9, v21

    invoke-direct/range {v1 .. v10}, Landroidx/media3/exoplayer/m1;->Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iput-object v0, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    :cond_d
    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->z0()V

    iget-object v0, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-direct {v11, v12, v0}, Landroidx/media3/exoplayer/m1;->D0(Lv0/b0;Lv0/b0;)V

    iget-object v0, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual {v0, v12}, Landroidx/media3/exoplayer/m2;->j(Lv0/b0;)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iput-object v0, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual/range {p1 .. p1}, Lv0/b0;->q()Z

    move-result v0

    if-nez v0, :cond_e

    const/4 v8, 0x0

    iput-object v8, v11, Landroidx/media3/exoplayer/m1;->O:Landroidx/media3/exoplayer/m1$h;

    :cond_e
    invoke-direct {v11, v15}, Landroidx/media3/exoplayer/m1;->L(Z)V

    iget-object v0, v11, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/4 v4, 0x2

    invoke-interface {v0, v4}, Ly0/j;->h(I)Z

    return-void

    :goto_c
    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v3, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v2, v1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-boolean v1, v7, Landroidx/media3/exoplayer/m1$g;->f:Z

    if-eqz v1, :cond_f

    move-wide/from16 v18, v5

    :cond_f
    const/16 v22, 0x0

    move-object/from16 v1, p0

    move-object v7, v2

    move-object/from16 v2, p1

    move-object/from16 v23, v3

    move-object v3, v9

    move-object/from16 v4, v23

    move-wide/from16 v23, v5

    move-object v5, v7

    move-wide/from16 v6, v18

    move-object v15, v8

    move/from16 v8, v22

    invoke-direct/range {v1 .. v8}, Landroidx/media3/exoplayer/m1;->u1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;Lv0/b0;Landroidx/media3/exoplayer/source/r$b;JZ)V

    if-nez v16, :cond_10

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v1, v1, Landroidx/media3/exoplayer/m2;->c:J

    cmp-long v1, v13, v1

    if-eqz v1, :cond_13

    :cond_10
    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v2, v1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v2, v2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    if-eqz v16, :cond_11

    if-eqz p2, :cond_11

    invoke-virtual {v1}, Lv0/b0;->q()Z

    move-result v3

    if-nez v3, :cond_11

    iget-object v3, v11, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {v1, v2, v3}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v1

    iget-boolean v1, v1, Lv0/b0$b;->f:Z

    if-nez v1, :cond_11

    const/16 v21, 0x1

    goto :goto_d

    :cond_11
    const/16 v21, 0x0

    :goto_d
    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v7, v1, Landroidx/media3/exoplayer/m2;->d:J

    invoke-virtual {v12, v2}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v1

    if-ne v1, v10, :cond_12

    move/from16 v10, v20

    goto :goto_e

    :cond_12
    move/from16 v10, v17

    :goto_e
    move-object/from16 v1, p0

    move-object v2, v9

    move-wide/from16 v3, v23

    move-wide v5, v13

    move/from16 v9, v21

    invoke-direct/range {v1 .. v10}, Landroidx/media3/exoplayer/m1;->Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;

    move-result-object v1

    iput-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    :cond_13
    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->z0()V

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-direct {v11, v12, v1}, Landroidx/media3/exoplayer/m1;->D0(Lv0/b0;Lv0/b0;)V

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual {v1, v12}, Landroidx/media3/exoplayer/m2;->j(Lv0/b0;)Landroidx/media3/exoplayer/m2;

    move-result-object v1

    iput-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual/range {p1 .. p1}, Lv0/b0;->q()Z

    move-result v1

    if-nez v1, :cond_14

    iput-object v15, v11, Landroidx/media3/exoplayer/m1;->O:Landroidx/media3/exoplayer/m1$h;

    :cond_14
    const/4 v1, 0x0

    invoke-direct {v11, v1}, Landroidx/media3/exoplayer/m1;->L(Z)V

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/4 v2, 0x2

    invoke-interface {v1, v2}, Ly0/j;->h(I)Z

    throw v0
.end method

.method private M0(Landroidx/media3/exoplayer/n2;)V
    .locals 9

    .prologue
    invoke-virtual {p1}, Landroidx/media3/exoplayer/n2;->f()J

    move-result-wide v0

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->N0(Landroidx/media3/exoplayer/n2;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    new-instance v1, Landroidx/media3/exoplayer/m1$d;

    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/m1$d;-><init>(Landroidx/media3/exoplayer/n2;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance v0, Landroidx/media3/exoplayer/m1$d;

    invoke-direct {v0, p1}, Landroidx/media3/exoplayer/m1$d;-><init>(Landroidx/media3/exoplayer/n2;)V

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v4, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget v5, p0, Landroidx/media3/exoplayer/m1;->I:I

    iget-boolean v6, p0, Landroidx/media3/exoplayer/m1;->J:Z

    iget-object v7, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    iget-object v8, p0, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    move-object v2, v0

    move-object v3, v4

    invoke-static/range {v2 .. v8}, Landroidx/media3/exoplayer/m1;->C0(Landroidx/media3/exoplayer/m1$d;Lv0/b0;Lv0/b0;IZLv0/b0$c;Lv0/b0$b;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-static {p1}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/n2;->k(Z)V

    :goto_0
    return-void
.end method

.method private N(Landroidx/media3/exoplayer/source/q;)V
    .locals 11

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/w1;->B(Landroidx/media3/exoplayer/source/q;)Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/w1;->m()Landroidx/media3/exoplayer/t1;

    move-result-object p1

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/s;->getPlaybackParameters()Lv0/v;

    move-result-object v0

    iget v0, v0, Lv0/v;->a:F

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {p1, v0, v1}, Landroidx/media3/exoplayer/t1;->q(FLv0/b0;)V

    iget-object v0, p1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v0, v0, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/t1;->o()Ln1/y;

    move-result-object v1

    invoke-virtual {p1}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v2

    invoke-direct {p0, v0, v1, v2}, Landroidx/media3/exoplayer/m1;->q1(Landroidx/media3/exoplayer/source/r$b;Ln1/y;Lq1/e0;)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-ne p1, v0, :cond_1

    iget-object v0, p1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v0, v0, Landroidx/media3/exoplayer/u1;->b:J

    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/m1;->A0(J)V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->w()V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v2, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object p1, p1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v7, p1, Landroidx/media3/exoplayer/u1;->b:J

    iget-wide v5, v0, Landroidx/media3/exoplayer/m2;->c:J

    const/4 v9, 0x0

    const/4 v10, 0x5

    move-object v1, p0

    move-wide v3, v7

    invoke-direct/range {v1 .. v10}, Landroidx/media3/exoplayer/m1;->Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->a0()V

    return-void
.end method

.method private N0(Landroidx/media3/exoplayer/n2;)V
    .locals 2

    .prologue
    invoke-virtual {p1}, Landroidx/media3/exoplayer/n2;->c()Landroid/os/Looper;

    move-result-object v0

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->k:Landroid/os/Looper;

    if-ne v0, v1, :cond_1

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->s(Landroidx/media3/exoplayer/n2;)V

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget p1, p1, Landroidx/media3/exoplayer/m2;->e:I

    const/4 v0, 0x3

    const/4 v1, 0x2

    if-eq p1, v0, :cond_0

    if-ne p1, v1, :cond_2

    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    invoke-interface {p1, v1}, Ly0/j;->h(I)Z

    goto :goto_0

    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/16 v1, 0xf

    invoke-interface {v0, v1, p1}, Ly0/j;->c(ILjava/lang/Object;)Ly0/j$a;

    move-result-object p1

    invoke-interface {p1}, Ly0/j$a;->a()V

    :cond_2
    :goto_0
    return-void
.end method

.method private O(Lv0/v;FZZ)V
    .locals 3

    .prologue
    if-eqz p3, :cond_1

    if-eqz p4, :cond_0

    iget-object p3, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    const/4 p4, 0x1

    invoke-virtual {p3, p4}, Landroidx/media3/exoplayer/m1$e;->b(I)V

    :cond_0
    iget-object p3, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual {p3, p1}, Landroidx/media3/exoplayer/m2;->g(Lv0/v;)Landroidx/media3/exoplayer/m2;

    move-result-object p3

    iput-object p3, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    :cond_1
    iget p3, p1, Lv0/v;->a:F

    invoke-direct {p0, p3}, Landroidx/media3/exoplayer/m1;->w1(F)V

    iget-object p3, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length p4, p3

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p4, :cond_3

    aget-object v1, p3, v0

    if-eqz v1, :cond_2

    iget v2, p1, Lv0/v;->a:F

    invoke-interface {v1, p2, v2}, Landroidx/media3/exoplayer/q2;->v(FF)V

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method private O0(Landroidx/media3/exoplayer/n2;)V
    .locals 3

    .prologue
    invoke-virtual {p1}, Landroidx/media3/exoplayer/n2;->c()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Thread;->isAlive()Z

    move-result v1

    if-nez v1, :cond_0

    const-string v0, "TAG"

    const-string v1, "Trying to send message on a dead thread."

    invoke-static {v0, v1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/n2;->k(Z)V

    return-void

    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->r:Ly0/d;

    const/4 v2, 0x0

    invoke-interface {v1, v0, v2}, Ly0/d;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)Ly0/j;

    move-result-object v0

    new-instance v1, Landroidx/media3/exoplayer/k1;

    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/k1;-><init>(Landroidx/media3/exoplayer/m1;Landroidx/media3/exoplayer/n2;)V

    invoke-interface {v0, v1}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private P(Lv0/v;Z)V
    .locals 2

    iget v0, p1, Lv0/v;->a:F

    const/4 v1, 0x1

    invoke-direct {p0, p1, v0, v1, p2}, Landroidx/media3/exoplayer/m1;->O(Lv0/v;FZZ)V

    return-void
.end method

.method private P0(J)V
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    invoke-interface {v3}, Landroidx/media3/exoplayer/q2;->y()Ln1/t;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-direct {p0, v3, p1, p2}, Landroidx/media3/exoplayer/m1;->Q0(Landroidx/media3/exoplayer/q2;J)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method private Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;
    .locals 14

    .prologue
    move-object v0, p0

    move-object v2, p1

    move-wide/from16 v5, p4

    iget-boolean v1, v0, Landroidx/media3/exoplayer/m1;->S:Z

    if-nez v1, :cond_1

    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v3, v1, Landroidx/media3/exoplayer/m2;->s:J

    cmp-long v1, p2, v3

    if-nez v1, :cond_1

    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {p1, v1}, Landroidx/media3/exoplayer/source/r$b;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    iput-boolean v1, v0, Landroidx/media3/exoplayer/m1;->S:Z

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->z0()V

    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v3, v1, Landroidx/media3/exoplayer/m2;->h:Ln1/y;

    iget-object v4, v1, Landroidx/media3/exoplayer/m2;->i:Lq1/e0;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->j:Ljava/util/List;

    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    invoke-virtual {v7}, Landroidx/media3/exoplayer/l2;->t()Z

    move-result v7

    if-eqz v7, :cond_5

    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    if-nez v1, :cond_2

    sget-object v3, Ln1/y;->d:Ln1/y;

    goto :goto_2

    :cond_2
    invoke-virtual {v1}, Landroidx/media3/exoplayer/t1;->o()Ln1/y;

    move-result-object v3

    :goto_2
    if-nez v1, :cond_3

    iget-object v4, v0, Landroidx/media3/exoplayer/m1;->f:Lq1/e0;

    goto :goto_3

    :cond_3
    invoke-virtual {v1}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v4

    :goto_3
    iget-object v7, v4, Lq1/e0;->c:[Lq1/y;

    invoke-direct {p0, v7}, Landroidx/media3/exoplayer/m1;->A([Lq1/y;)Lcom/google/common/collect/ImmutableList;

    move-result-object v7

    if-eqz v1, :cond_4

    iget-object v8, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v9, v8, Landroidx/media3/exoplayer/u1;->c:J

    cmp-long v9, v9, v5

    if-eqz v9, :cond_4

    invoke-virtual {v8, v5, v6}, Landroidx/media3/exoplayer/u1;->a(J)Landroidx/media3/exoplayer/u1;

    move-result-object v8

    iput-object v8, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    :cond_4
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->e0()V

    move-object v11, v3

    move-object v12, v4

    move-object v13, v7

    goto :goto_4

    :cond_5
    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v7, v7, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {p1, v7}, Landroidx/media3/exoplayer/source/r$b;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_6

    sget-object v1, Ln1/y;->d:Ln1/y;

    iget-object v3, v0, Landroidx/media3/exoplayer/m1;->f:Lq1/e0;

    invoke-static {}, Lcom/google/common/collect/ImmutableList;->of()Lcom/google/common/collect/ImmutableList;

    move-result-object v4

    move-object v11, v1

    move-object v12, v3

    move-object v13, v4

    goto :goto_4

    :cond_6
    move-object v13, v1

    move-object v11, v3

    move-object v12, v4

    :goto_4
    if-eqz p8, :cond_7

    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    move/from16 v3, p9

    invoke-virtual {v1, v3}, Landroidx/media3/exoplayer/m1$e;->d(I)V

    :cond_7
    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->H()J

    move-result-wide v9

    move-object v2, p1

    move-wide/from16 v3, p2

    move-wide/from16 v5, p4

    move-wide/from16 v7, p6

    invoke-virtual/range {v1 .. v13}, Landroidx/media3/exoplayer/m2;->d(Landroidx/media3/exoplayer/source/r$b;JJJJLn1/y;Lq1/e0;Ljava/util/List;)Landroidx/media3/exoplayer/m2;

    move-result-object v1

    return-object v1
.end method

.method private Q0(Landroidx/media3/exoplayer/q2;J)V
    .locals 1

    .prologue
    invoke-interface {p1}, Landroidx/media3/exoplayer/q2;->j()V

    instance-of v0, p1, Lp1/i;

    if-eqz v0, :cond_0

    check-cast p1, Lp1/i;

    invoke-virtual {p1, p2, p3}, Lp1/i;->p0(J)V

    :cond_0
    return-void
.end method

.method private R(Landroidx/media3/exoplayer/q2;Landroidx/media3/exoplayer/t1;)Z
    .locals 2

    .prologue
    invoke-virtual {p2}, Landroidx/media3/exoplayer/t1;->k()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    iget-object p2, p2, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-boolean p2, p2, Landroidx/media3/exoplayer/u1;->f:Z

    if-eqz p2, :cond_1

    iget-boolean p2, v0, Landroidx/media3/exoplayer/t1;->d:Z

    if-eqz p2, :cond_1

    instance-of p2, p1, Lp1/i;

    if-nez p2, :cond_0

    instance-of p2, p1, Ll1/c;

    if-nez p2, :cond_0

    invoke-interface {p1}, Landroidx/media3/exoplayer/q2;->z()J

    move-result-wide p1

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->n()J

    move-result-wide v0

    cmp-long p1, p1, v0

    if-ltz p1, :cond_1

    :cond_0
    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method private R0(ZLjava/util/concurrent/atomic/AtomicBoolean;)V
    .locals 4

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/m1;->K:Z

    if-eq v0, p1, :cond_1

    iput-boolean p1, p0, Landroidx/media3/exoplayer/m1;->K:Z

    if-nez p1, :cond_1

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    aget-object v2, p1, v1

    invoke-static {v2}, Landroidx/media3/exoplayer/m1;->V(Landroidx/media3/exoplayer/q2;)Z

    move-result v3

    if-nez v3, :cond_0

    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->c:Ljava/util/Set;

    invoke-interface {v3, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Landroidx/media3/exoplayer/q2;->reset()V

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    if-eqz p2, :cond_2

    monitor-enter p0

    const/4 p1, 0x1

    :try_start_0
    invoke-virtual {p2, p1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    monitor-exit p0

    goto :goto_1

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_2
    :goto_1
    return-void
.end method

.method private S()Z
    .locals 6

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    iget-boolean v1, v0, Landroidx/media3/exoplayer/t1;->d:Z

    const/4 v2, 0x0

    if-nez v1, :cond_0

    return v2

    :cond_0
    move v1, v2

    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v4, v3

    if-ge v1, v4, :cond_3

    aget-object v3, v3, v1

    iget-object v4, v0, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    aget-object v4, v4, v1

    invoke-interface {v3}, Landroidx/media3/exoplayer/q2;->y()Ln1/t;

    move-result-object v5

    if-ne v5, v4, :cond_2

    if-eqz v4, :cond_1

    invoke-interface {v3}, Landroidx/media3/exoplayer/q2;->h()Z

    move-result v4

    if-nez v4, :cond_1

    invoke-direct {p0, v3, v0}, Landroidx/media3/exoplayer/m1;->R(Landroidx/media3/exoplayer/q2;Landroidx/media3/exoplayer/t1;)Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    return v2

    :cond_3
    const/4 v0, 0x1

    return v0
.end method

.method private S0(Lv0/v;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/16 v1, 0x10

    invoke-interface {v0, v1}, Ly0/j;->j(I)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/s;->d(Lv0/v;)V

    return-void
.end method

.method private static T(ZLandroidx/media3/exoplayer/source/r$b;JLandroidx/media3/exoplayer/source/r$b;Lv0/b0$b;J)Z
    .locals 1

    .prologue
    const/4 v0, 0x0

    if-nez p0, :cond_3

    cmp-long p0, p2, p6

    if-nez p0, :cond_3

    iget-object p0, p1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object p2, p4, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {p0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result p0

    const/4 p2, 0x1

    if-eqz p0, :cond_2

    iget p0, p1, Landroidx/media3/exoplayer/source/r$b;->b:I

    invoke-virtual {p5, p0}, Lv0/b0$b;->r(I)Z

    move-result p0

    if-eqz p0, :cond_2

    iget p0, p1, Landroidx/media3/exoplayer/source/r$b;->b:I

    iget p3, p1, Landroidx/media3/exoplayer/source/r$b;->c:I

    invoke-virtual {p5, p0, p3}, Lv0/b0$b;->h(II)I

    move-result p0

    const/4 p3, 0x4

    if-eq p0, p3, :cond_1

    iget p0, p1, Landroidx/media3/exoplayer/source/r$b;->b:I

    iget p1, p1, Landroidx/media3/exoplayer/source/r$b;->c:I

    invoke-virtual {p5, p0, p1}, Lv0/b0$b;->h(II)I

    move-result p0

    const/4 p1, 0x2

    if-eq p0, p1, :cond_1

    move v0, p2

    :cond_1
    return v0

    :cond_2
    invoke-virtual {p4}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result p0

    if-eqz p0, :cond_3

    iget p0, p4, Landroidx/media3/exoplayer/source/r$b;->b:I

    invoke-virtual {p5, p0}, Lv0/b0$b;->r(I)Z

    move-result p0

    if-eqz p0, :cond_3

    move v0, p2

    :cond_3
    :goto_0
    return v0
.end method

.method private T0(Landroidx/media3/exoplayer/m1$b;)V
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/m1$e;->b(I)V

    invoke-static {p1}, Landroidx/media3/exoplayer/m1$b;->a(Landroidx/media3/exoplayer/m1$b;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_0

    new-instance v0, Landroidx/media3/exoplayer/m1$h;

    new-instance v1, Landroidx/media3/exoplayer/o2;

    invoke-static {p1}, Landroidx/media3/exoplayer/m1$b;->b(Landroidx/media3/exoplayer/m1$b;)Ljava/util/List;

    move-result-object v2

    invoke-static {p1}, Landroidx/media3/exoplayer/m1$b;->c(Landroidx/media3/exoplayer/m1$b;)Ln1/u;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Landroidx/media3/exoplayer/o2;-><init>(Ljava/util/Collection;Ln1/u;)V

    invoke-static {p1}, Landroidx/media3/exoplayer/m1$b;->a(Landroidx/media3/exoplayer/m1$b;)I

    move-result v2

    invoke-static {p1}, Landroidx/media3/exoplayer/m1$b;->d(Landroidx/media3/exoplayer/m1$b;)J

    move-result-wide v3

    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/media3/exoplayer/m1$h;-><init>(Lv0/b0;IJ)V

    iput-object v0, p0, Landroidx/media3/exoplayer/m1;->O:Landroidx/media3/exoplayer/m1$h;

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    invoke-static {p1}, Landroidx/media3/exoplayer/m1$b;->b(Landroidx/media3/exoplayer/m1$b;)Ljava/util/List;

    move-result-object v1

    invoke-static {p1}, Landroidx/media3/exoplayer/m1$b;->c(Landroidx/media3/exoplayer/m1$b;)Ln1/u;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroidx/media3/exoplayer/l2;->C(Ljava/util/List;Ln1/u;)Lv0/b0;

    move-result-object p1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/m1;->M(Lv0/b0;Z)V

    return-void
.end method

.method private U()Z
    .locals 6

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->m()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->r()Z

    move-result v2

    if-eqz v2, :cond_1

    return v1

    :cond_1
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->l()J

    move-result-wide v2

    const-wide/high16 v4, -0x8000000000000000L

    cmp-long v0, v2, v4

    if-nez v0, :cond_2

    return v1

    :cond_2
    const/4 v0, 0x1

    return v0
.end method

.method private static V(Landroidx/media3/exoplayer/q2;)Z
    .locals 0

    .prologue
    invoke-interface {p0}, Landroidx/media3/exoplayer/q2;->getState()I

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method private V0(Z)V
    .locals 1

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/m1;->M:Z

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m1;->M:Z

    if-nez p1, :cond_1

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-boolean p1, p1, Landroidx/media3/exoplayer/m2;->p:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/4 v0, 0x2

    invoke-interface {p1, v0}, Ly0/j;->h(I)Z

    :cond_1
    return-void
.end method

.method private W()Z
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    iget-object v1, v0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v1, v1, Landroidx/media3/exoplayer/u1;->e:J

    iget-boolean v0, v0, Landroidx/media3/exoplayer/t1;->d:Z

    if-eqz v0, :cond_1

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v1, v3

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v3, v0, Landroidx/media3/exoplayer/m2;->s:J

    cmp-long v0, v3, v1

    if-ltz v0, :cond_0

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->i1()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private W0(Z)V
    .locals 1

    .prologue
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m1;->D:Z

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->z0()V

    iget-boolean p1, p0, Landroidx/media3/exoplayer/m1;->E:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object p1

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-eq p1, v0, :cond_0

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->I0(Z)V

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->L(Z)V

    :cond_0
    return-void
.end method

.method private static X(Landroidx/media3/exoplayer/m2;Lv0/b0$b;)Z
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object p0, p0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {p0}, Lv0/b0;->q()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v0, v0, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {p0, v0, p1}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object p0

    iget-boolean p0, p0, Lv0/b0$b;->f:Z

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p0, 0x1

    :goto_1
    return p0
.end method

.method private synthetic Y()Ljava/lang/Boolean;
    .locals 1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/m1;->C:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method private Y0(ZIZI)V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    invoke-virtual {v0, p3}, Landroidx/media3/exoplayer/m1$e;->b(I)V

    iget-object p3, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual {p3, p1, p4, p2}, Landroidx/media3/exoplayer/m2;->e(ZII)Landroidx/media3/exoplayer/m2;

    move-result-object p2

    iput-object p2, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    const/4 p2, 0x0

    invoke-direct {p0, p2, p2}, Landroidx/media3/exoplayer/m1;->v1(ZZ)V

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->m0(Z)V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->i1()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->o1()V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->t1()V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget p1, p1, Landroidx/media3/exoplayer/m2;->e:I

    const/4 p2, 0x3

    const/4 p3, 0x2

    if-ne p1, p2, :cond_1

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/s;->f()V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->l1()V

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    invoke-interface {p1, p3}, Ly0/j;->h(I)Z

    goto :goto_0

    :cond_1
    if-ne p1, p3, :cond_2

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    invoke-interface {p1, p3}, Ly0/j;->h(I)Z

    :cond_2
    :goto_0
    return-void
.end method

.method private synthetic Z(Landroidx/media3/exoplayer/n2;)V
    .locals 2

    .prologue
    :try_start_0
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->s(Landroidx/media3/exoplayer/n2;)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, "ExoPlayerImplInternal"

    const-string v1, "Unexpected error delivering message on external thread."

    invoke-static {v0, v1, p1}, Ly0/n;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method private Z0(Lv0/v;)V
    .locals 1

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->S0(Lv0/v;)V

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/s;->getPlaybackParameters()Lv0/v;

    move-result-object p1

    const/4 v0, 0x1

    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/m1;->P(Lv0/v;Z)V

    return-void
.end method

.method private a0()V
    .locals 7

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->h1()Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/m1;->H:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->m()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    iget-wide v2, p0, Landroidx/media3/exoplayer/m1;->P:J

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/s;->getPlaybackParameters()Lv0/v;

    move-result-object v0

    iget v4, v0, Lv0/v;->a:F

    iget-wide v5, p0, Landroidx/media3/exoplayer/m1;->G:J

    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/t1;->e(JFJ)V

    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->p1()V

    return-void
.end method

.method private a1(Landroidx/media3/exoplayer/v$c;)V
    .locals 2

    iput-object p1, p0, Landroidx/media3/exoplayer/m1;->W:Landroidx/media3/exoplayer/v$c;

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0, v1, p1}, Landroidx/media3/exoplayer/w1;->Q(Lv0/b0;Landroidx/media3/exoplayer/v$c;)V

    return-void
.end method

.method private b0()V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/m1$e;->c(Landroidx/media3/exoplayer/m2;)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    invoke-static {v0}, Landroidx/media3/exoplayer/m1$e;->a(Landroidx/media3/exoplayer/m1$e;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->s:Landroidx/media3/exoplayer/m1$f;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/m1$f;->a(Landroidx/media3/exoplayer/m1$e;)V

    new-instance v0, Landroidx/media3/exoplayer/m1$e;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/m1$e;-><init>(Landroidx/media3/exoplayer/m2;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    :cond_0
    return-void
.end method

.method private b1(I)V
    .locals 2

    .prologue
    iput p1, p0, Landroidx/media3/exoplayer/m1;->I:I

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0, v1, p1}, Landroidx/media3/exoplayer/w1;->S(Lv0/b0;I)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->I0(Z)V

    :cond_0
    const/4 p1, 0x0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->L(Z)V

    return-void
.end method

.method private c0(JJ)V
    .locals 8

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_f

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_6

    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/m1;->S:Z

    if-eqz v0, :cond_1

    const-wide/16 v0, 0x1

    sub-long/2addr p1, v0

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/m1;->S:Z

    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v0, v0, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {v1, v0}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v0

    iget v1, p0, Landroidx/media3/exoplayer/m1;->R:I

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    const/4 v2, 0x0

    if-lez v1, :cond_2

    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    add-int/lit8 v4, v1, -0x1

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/exoplayer/m1$d;

    goto :goto_0

    :cond_2
    move-object v3, v2

    :goto_0
    if-eqz v3, :cond_5

    iget v4, v3, Landroidx/media3/exoplayer/m1$d;->c:I

    if-gt v4, v0, :cond_3

    if-ne v4, v0, :cond_5

    iget-wide v3, v3, Landroidx/media3/exoplayer/m1$d;->d:J

    cmp-long v3, v3, p1

    if-lez v3, :cond_5

    :cond_3
    add-int/lit8 v3, v1, -0x1

    if-lez v3, :cond_4

    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    add-int/lit8 v1, v1, -0x2

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/m1$d;

    goto :goto_1

    :cond_4
    move-object v1, v2

    :goto_1
    move v7, v3

    move-object v3, v1

    move v1, v7

    goto :goto_0

    :cond_5
    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v1, v3, :cond_6

    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/exoplayer/m1$d;

    goto :goto_2

    :cond_6
    move-object v3, v2

    :goto_2
    if-eqz v3, :cond_8

    iget-object v4, v3, Landroidx/media3/exoplayer/m1$d;->e:Ljava/lang/Object;

    if-eqz v4, :cond_8

    iget v4, v3, Landroidx/media3/exoplayer/m1$d;->c:I

    if-lt v4, v0, :cond_7

    if-ne v4, v0, :cond_8

    iget-wide v4, v3, Landroidx/media3/exoplayer/m1$d;->d:J

    cmp-long v4, v4, p1

    if-gtz v4, :cond_8

    :cond_7
    add-int/lit8 v1, v1, 0x1

    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v1, v3, :cond_6

    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/exoplayer/m1$d;

    goto :goto_2

    :cond_8
    :goto_3
    if-eqz v3, :cond_e

    iget-object v4, v3, Landroidx/media3/exoplayer/m1$d;->e:Ljava/lang/Object;

    if-eqz v4, :cond_e

    iget v4, v3, Landroidx/media3/exoplayer/m1$d;->c:I

    if-ne v4, v0, :cond_e

    iget-wide v4, v3, Landroidx/media3/exoplayer/m1$d;->d:J

    cmp-long v6, v4, p1

    if-lez v6, :cond_e

    cmp-long v4, v4, p3

    if-gtz v4, :cond_e

    :try_start_0
    iget-object v4, v3, Landroidx/media3/exoplayer/m1$d;->b:Landroidx/media3/exoplayer/n2;

    invoke-direct {p0, v4}, Landroidx/media3/exoplayer/m1;->N0(Landroidx/media3/exoplayer/n2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v4, v3, Landroidx/media3/exoplayer/m1$d;->b:Landroidx/media3/exoplayer/n2;

    invoke-virtual {v4}, Landroidx/media3/exoplayer/n2;->b()Z

    move-result v4

    if-nez v4, :cond_a

    iget-object v3, v3, Landroidx/media3/exoplayer/m1$d;->b:Landroidx/media3/exoplayer/n2;

    invoke-virtual {v3}, Landroidx/media3/exoplayer/n2;->j()Z

    move-result v3

    if-eqz v3, :cond_9

    goto :goto_4

    :cond_9
    add-int/lit8 v1, v1, 0x1

    goto :goto_5

    :cond_a
    :goto_4
    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :goto_5
    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v1, v3, :cond_b

    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/exoplayer/m1$d;

    goto :goto_3

    :cond_b
    move-object v3, v2

    goto :goto_3

    :catchall_0
    move-exception p1

    iget-object p2, v3, Landroidx/media3/exoplayer/m1$d;->b:Landroidx/media3/exoplayer/n2;

    invoke-virtual {p2}, Landroidx/media3/exoplayer/n2;->b()Z

    move-result p2

    if-nez p2, :cond_c

    iget-object p2, v3, Landroidx/media3/exoplayer/m1$d;->b:Landroidx/media3/exoplayer/n2;

    invoke-virtual {p2}, Landroidx/media3/exoplayer/n2;->j()Z

    move-result p2

    if-eqz p2, :cond_d

    :cond_c
    iget-object p2, p0, Landroidx/media3/exoplayer/m1;->q:Ljava/util/ArrayList;

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_d
    throw p1

    :cond_e
    iput v1, p0, Landroidx/media3/exoplayer/m1;->R:I

    :cond_f
    :goto_6
    return-void
.end method

.method private c1(Landroidx/media3/exoplayer/v2;)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/m1;->z:Landroidx/media3/exoplayer/v2;

    return-void
.end method

.method private d0()Z
    .locals 6

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    iget-wide v1, p0, Landroidx/media3/exoplayer/m1;->P:J

    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/w1;->F(J)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->O()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    iget-wide v2, p0, Landroidx/media3/exoplayer/m1;->P:J

    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual {v0, v2, v3, v4}, Landroidx/media3/exoplayer/w1;->s(JLandroidx/media3/exoplayer/m2;)Landroidx/media3/exoplayer/u1;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v2, v0}, Landroidx/media3/exoplayer/w1;->g(Landroidx/media3/exoplayer/u1;)Landroidx/media3/exoplayer/t1;

    move-result-object v2

    iget-object v3, v2, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    iget-wide v4, v0, Landroidx/media3/exoplayer/u1;->b:J

    invoke-interface {v3, p0, v4, v5}, Landroidx/media3/exoplayer/source/q;->j(Landroidx/media3/exoplayer/source/q$a;J)V

    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v3}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v3

    if-ne v3, v2, :cond_0

    iget-wide v2, v0, Landroidx/media3/exoplayer/u1;->b:J

    invoke-direct {p0, v2, v3}, Landroidx/media3/exoplayer/m1;->A0(J)V

    :cond_0
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->L(Z)V

    const/4 v1, 0x1

    :cond_1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/m1;->H:Z

    if-eqz v0, :cond_2

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->U()Z

    move-result v0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/m1;->H:Z

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->p1()V

    goto :goto_0

    :cond_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->a0()V

    :goto_0
    return v1
.end method

.method private d1(Z)V
    .locals 2

    .prologue
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m1;->J:Z

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0, v1, p1}, Landroidx/media3/exoplayer/w1;->T(Lv0/b0;Z)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->I0(Z)V

    :cond_0
    const/4 p1, 0x0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->L(Z)V

    return-void
.end method

.method private e0()V
    .locals 6

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v0

    const/4 v1, 0x0

    move v2, v1

    move v3, v2

    :goto_0
    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v4, v4

    const/4 v5, 0x1

    if-ge v2, v4, :cond_2

    invoke-virtual {v0, v2}, Lq1/e0;->c(I)Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v4, v4, v2

    invoke-interface {v4}, Landroidx/media3/exoplayer/q2;->c()I

    move-result v4

    if-eq v4, v5, :cond_0

    move v0, v1

    goto :goto_1

    :cond_0
    iget-object v4, v0, Lq1/e0;->b:[Landroidx/media3/exoplayer/t2;

    aget-object v4, v4, v2

    iget v4, v4, Landroidx/media3/exoplayer/t2;->a:I

    if-eqz v4, :cond_1

    move v3, v5

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    move v0, v5

    :goto_1
    if-eqz v3, :cond_3

    if-eqz v0, :cond_3

    move v1, v5

    :cond_3
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->V0(Z)V

    :cond_4
    return-void
.end method

.method private e1(Ln1/u;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/m1$e;->b(I)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/l2;->D(Ln1/u;)Lv0/b0;

    move-result-object p1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/m1;->M(Lv0/b0;Z)V

    return-void
.end method

.method private f0()V
    .locals 14

    .prologue
    const/4 v0, 0x0

    move v1, v0

    :goto_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->g1()Z

    move-result v2

    if-eqz v2, :cond_3

    if-eqz v1, :cond_0

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->b0()V

    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->b()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    invoke-static {v1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/t1;

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v2, v2, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v2, v2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v3, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v3, v3, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    iget-object v3, v3, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_1

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v2, v2, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget v4, v2, Landroidx/media3/exoplayer/source/r$b;->b:I

    const/4 v5, -0x1

    if-ne v4, v5, :cond_1

    iget-object v4, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v4, v4, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    iget v6, v4, Landroidx/media3/exoplayer/source/r$b;->b:I

    if-ne v6, v5, :cond_1

    iget v2, v2, Landroidx/media3/exoplayer/source/r$b;->e:I

    iget v4, v4, Landroidx/media3/exoplayer/source/r$b;->e:I

    if-eq v2, v4, :cond_1

    move v2, v3

    goto :goto_1

    :cond_1
    move v2, v0

    :goto_1
    iget-object v1, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v5, v1, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    iget-wide v10, v1, Landroidx/media3/exoplayer/u1;->b:J

    iget-wide v8, v1, Landroidx/media3/exoplayer/u1;->c:J

    xor-int/lit8 v12, v2, 0x1

    const/4 v13, 0x0

    move-object v4, p0

    move-wide v6, v10

    invoke-direct/range {v4 .. v13}, Landroidx/media3/exoplayer/m1;->Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->z0()V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->t1()V

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v1, v1, Landroidx/media3/exoplayer/m2;->e:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_2

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->l1()V

    :cond_2
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->p()V

    move v1, v3

    goto :goto_0

    :cond_3
    return-void
.end method

.method private f1(I)V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v1, v0, Landroidx/media3/exoplayer/m2;->e:I

    if-eq v1, p1, :cond_1

    const/4 v1, 0x2

    if-eq p1, v1, :cond_0

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v1, p0, Landroidx/media3/exoplayer/m1;->V:J

    :cond_0
    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/m2;->h(I)Landroidx/media3/exoplayer/m2;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    :cond_1
    return-void
.end method

.method public static synthetic g(Landroidx/media3/exoplayer/m1;Landroidx/media3/exoplayer/u1;J)Landroidx/media3/exoplayer/t1;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/m1;->r(Landroidx/media3/exoplayer/u1;J)Landroidx/media3/exoplayer/t1;

    move-result-object p0

    return-object p0
.end method

.method private g0(Z)V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->W:Landroidx/media3/exoplayer/v$c;

    iget-wide v0, v0, Landroidx/media3/exoplayer/v$c;->a:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object p1, p1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->X:Lv0/b0;

    invoke-virtual {p1, v0}, Lv0/b0;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object p1, p1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iput-object p1, p0, Landroidx/media3/exoplayer/m1;->X:Lv0/b0;

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/w1;->x(Lv0/b0;)V

    :cond_1
    :goto_0
    return-void
.end method

.method private g1()Z
    .locals 6

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->i1()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/m1;->E:Z

    if-eqz v0, :cond_1

    return v1

    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-nez v0, :cond_2

    return v1

    :cond_2
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->k()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-wide v2, p0, Landroidx/media3/exoplayer/m1;->P:J

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->n()J

    move-result-wide v4

    cmp-long v2, v2, v4

    if-ltz v2, :cond_3

    iget-boolean v0, v0, Landroidx/media3/exoplayer/t1;->g:Z

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    :cond_3
    return v1
.end method

.method public static synthetic h(Landroidx/media3/exoplayer/m1;Landroidx/media3/exoplayer/n2;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->Z(Landroidx/media3/exoplayer/n2;)V

    return-void
.end method

.method private h0()V
    .locals 14

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->k()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v10, 0x0

    if-eqz v1, :cond_a

    iget-boolean v1, p0, Landroidx/media3/exoplayer/m1;->E:Z

    if-eqz v1, :cond_1

    goto/16 :goto_2

    :cond_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->S()Z

    move-result v1

    if-nez v1, :cond_2

    return-void

    :cond_2
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->k()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    iget-boolean v1, v1, Landroidx/media3/exoplayer/t1;->d:Z

    if-nez v1, :cond_3

    iget-wide v1, p0, Landroidx/media3/exoplayer/m1;->P:J

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->k()Landroidx/media3/exoplayer/t1;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/exoplayer/t1;->n()J

    move-result-wide v3

    cmp-long v1, v1, v3

    if-gez v1, :cond_3

    return-void

    :cond_3
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v11

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->c()Landroidx/media3/exoplayer/t1;

    move-result-object v12

    invoke-virtual {v12}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v13

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v3, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v1, v12, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v2, v1, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    iget-object v0, v0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v4, v0, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, v3

    invoke-direct/range {v0 .. v7}, Landroidx/media3/exoplayer/m1;->u1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;Lv0/b0;Landroidx/media3/exoplayer/source/r$b;JZ)V

    iget-boolean v0, v12, Landroidx/media3/exoplayer/t1;->d:Z

    if-eqz v0, :cond_5

    iget-object v0, v12, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->readDiscontinuity()J

    move-result-wide v0

    cmp-long v0, v0, v8

    if-eqz v0, :cond_5

    invoke-virtual {v12}, Landroidx/media3/exoplayer/t1;->n()J

    move-result-wide v0

    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/m1;->P0(J)V

    invoke-virtual {v12}, Landroidx/media3/exoplayer/t1;->s()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0, v12}, Landroidx/media3/exoplayer/w1;->I(Landroidx/media3/exoplayer/t1;)Z

    invoke-direct {p0, v10}, Landroidx/media3/exoplayer/m1;->L(Z)V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->a0()V

    :cond_4
    return-void

    :cond_5
    move v0, v10

    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v1, v1

    if-ge v0, v1, :cond_9

    invoke-virtual {v11, v0}, Lq1/e0;->c(I)Z

    move-result v1

    invoke-virtual {v13, v0}, Lq1/e0;->c(I)Z

    move-result v2

    if-eqz v1, :cond_8

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v1, v1, v0

    invoke-interface {v1}, Landroidx/media3/exoplayer/q2;->n()Z

    move-result v1

    if-nez v1, :cond_8

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->d:[Landroidx/media3/exoplayer/s2;

    aget-object v1, v1, v0

    invoke-interface {v1}, Landroidx/media3/exoplayer/s2;->c()I

    move-result v1

    const/4 v3, -0x2

    if-ne v1, v3, :cond_6

    const/4 v1, 0x1

    goto :goto_1

    :cond_6
    move v1, v10

    :goto_1
    iget-object v3, v11, Lq1/e0;->b:[Landroidx/media3/exoplayer/t2;

    aget-object v3, v3, v0

    iget-object v4, v13, Lq1/e0;->b:[Landroidx/media3/exoplayer/t2;

    aget-object v4, v4, v0

    if-eqz v2, :cond_7

    invoke-virtual {v4, v3}, Landroidx/media3/exoplayer/t2;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    if-eqz v1, :cond_8

    :cond_7
    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v1, v1, v0

    invoke-virtual {v12}, Landroidx/media3/exoplayer/t1;->n()J

    move-result-wide v2

    invoke-direct {p0, v1, v2, v3}, Landroidx/media3/exoplayer/m1;->Q0(Landroidx/media3/exoplayer/q2;J)V

    :cond_8
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_9
    return-void

    :cond_a
    :goto_2
    iget-object v1, v0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-boolean v1, v1, Landroidx/media3/exoplayer/u1;->i:Z

    if-nez v1, :cond_b

    iget-boolean v1, p0, Landroidx/media3/exoplayer/m1;->E:Z

    if-eqz v1, :cond_e

    :cond_b
    :goto_3
    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v2, v1

    if-ge v10, v2, :cond_e

    aget-object v1, v1, v10

    iget-object v2, v0, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    aget-object v2, v2, v10

    if-eqz v2, :cond_d

    invoke-interface {v1}, Landroidx/media3/exoplayer/q2;->y()Ln1/t;

    move-result-object v3

    if-ne v3, v2, :cond_d

    invoke-interface {v1}, Landroidx/media3/exoplayer/q2;->h()Z

    move-result v2

    if-eqz v2, :cond_d

    iget-object v2, v0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v2, v2, Landroidx/media3/exoplayer/u1;->e:J

    cmp-long v4, v2, v8

    if-eqz v4, :cond_c

    const-wide/high16 v4, -0x8000000000000000L

    cmp-long v2, v2, v4

    if-eqz v2, :cond_c

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->m()J

    move-result-wide v2

    iget-object v4, v0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v4, v4, Landroidx/media3/exoplayer/u1;->e:J

    add-long/2addr v2, v4

    goto :goto_4

    :cond_c
    move-wide v2, v8

    :goto_4
    invoke-direct {p0, v1, v2, v3}, Landroidx/media3/exoplayer/m1;->Q0(Landroidx/media3/exoplayer/q2;J)V

    :cond_d
    add-int/lit8 v10, v10, 0x1

    goto :goto_3

    :cond_e
    return-void
.end method

.method private h1()Z
    .locals 18

    .prologue
    move-object/from16 v0, p0

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->U()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    return v2

    :cond_0
    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->m()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/exoplayer/t1;->l()J

    move-result-wide v3

    invoke-direct {v0, v3, v4}, Landroidx/media3/exoplayer/m1;->I(J)J

    move-result-wide v3

    iget-object v5, v0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v5}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v5

    if-ne v1, v5, :cond_1

    iget-wide v5, v0, Landroidx/media3/exoplayer/m1;->P:J

    invoke-virtual {v1, v5, v6}, Landroidx/media3/exoplayer/t1;->A(J)J

    move-result-wide v5

    :goto_0
    move-wide v9, v5

    goto :goto_1

    :cond_1
    iget-wide v5, v0, Landroidx/media3/exoplayer/m1;->P:J

    invoke-virtual {v1, v5, v6}, Landroidx/media3/exoplayer/t1;->A(J)J

    move-result-wide v5

    iget-object v7, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v7, v7, Landroidx/media3/exoplayer/u1;->b:J

    sub-long/2addr v5, v7

    goto :goto_0

    :goto_1
    iget-object v5, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v5, v5, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v6, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v6, v6, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    invoke-direct {v0, v5, v6}, Landroidx/media3/exoplayer/m1;->k1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;)Z

    move-result v5

    if-eqz v5, :cond_2

    iget-object v5, v0, Landroidx/media3/exoplayer/m1;->v:Landroidx/media3/exoplayer/o1;

    invoke-interface {v5}, Landroidx/media3/exoplayer/o1;->b()J

    move-result-wide v5

    :goto_2
    move-wide/from16 v16, v5

    goto :goto_3

    :cond_2
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    goto :goto_2

    :goto_3
    new-instance v15, Landroidx/media3/exoplayer/p1$a;

    iget-object v6, v0, Landroidx/media3/exoplayer/m1;->x:Le1/s3;

    iget-object v5, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v7, v5, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v1, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v8, v1, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/s;->getPlaybackParameters()Lv0/v;

    move-result-object v1

    iget v13, v1, Lv0/v;->a:F

    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-boolean v14, v1, Landroidx/media3/exoplayer/m2;->l:Z

    iget-boolean v1, v0, Landroidx/media3/exoplayer/m1;->F:Z

    move-object v5, v15

    move-wide v11, v3

    move-object v2, v15

    move v15, v1

    invoke-direct/range {v5 .. v17}, Landroidx/media3/exoplayer/p1$a;-><init>(Le1/s3;Lv0/b0;Landroidx/media3/exoplayer/source/r$b;JJFZZJ)V

    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->g:Landroidx/media3/exoplayer/p1;

    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/p1;->f(Landroidx/media3/exoplayer/p1$a;)Z

    move-result v1

    iget-object v5, v0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v5}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v5

    if-nez v1, :cond_4

    iget-boolean v6, v5, Landroidx/media3/exoplayer/t1;->d:Z

    if-eqz v6, :cond_4

    const-wide/32 v6, 0x7a120

    cmp-long v3, v3, v6

    if-gez v3, :cond_4

    iget-wide v3, v0, Landroidx/media3/exoplayer/m1;->n:J

    const-wide/16 v6, 0x0

    cmp-long v3, v3, v6

    if-gtz v3, :cond_3

    iget-boolean v3, v0, Landroidx/media3/exoplayer/m1;->o:Z

    if-eqz v3, :cond_4

    :cond_3
    iget-object v1, v5, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    iget-object v3, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v3, v3, Landroidx/media3/exoplayer/m2;->s:J

    const/4 v5, 0x0

    invoke-interface {v1, v3, v4, v5}, Landroidx/media3/exoplayer/source/q;->discardBuffer(JZ)V

    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->g:Landroidx/media3/exoplayer/p1;

    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/p1;->f(Landroidx/media3/exoplayer/p1$a;)Z

    move-result v1

    :cond_4
    return v1
.end method

.method public static synthetic i(Landroidx/media3/exoplayer/m1;)Ljava/lang/Boolean;
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->Y()Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method private i0()V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    if-eq v1, v0, :cond_1

    iget-boolean v0, v0, Landroidx/media3/exoplayer/t1;->g:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->v0()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->w()V

    :cond_1
    :goto_0
    return-void
.end method

.method private i1()Z
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-boolean v1, v0, Landroidx/media3/exoplayer/m2;->l:Z

    if-eqz v1, :cond_0

    iget v0, v0, Landroidx/media3/exoplayer/m2;->n:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private j0()V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/l2;->i()Lv0/b0;

    move-result-object v0

    const/4 v1, 0x1

    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/m1;->M(Lv0/b0;Z)V

    return-void
.end method

.method private j1(Z)Z
    .locals 19

    .prologue
    move-object/from16 v0, p0

    iget v1, v0, Landroidx/media3/exoplayer/m1;->N:I

    if-nez v1, :cond_0

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->W()Z

    move-result v1

    return v1

    :cond_0
    const/4 v1, 0x0

    if-nez p1, :cond_1

    return v1

    :cond_1
    iget-object v2, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-boolean v2, v2, Landroidx/media3/exoplayer/m2;->g:Z

    const/4 v3, 0x1

    if-nez v2, :cond_2

    return v3

    :cond_2
    iget-object v2, v0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v2

    iget-object v4, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v4, v4, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v5, v2, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v5, v5, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    invoke-direct {v0, v4, v5}, Landroidx/media3/exoplayer/m1;->k1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;)Z

    move-result v4

    if-eqz v4, :cond_3

    iget-object v4, v0, Landroidx/media3/exoplayer/m1;->v:Landroidx/media3/exoplayer/o1;

    invoke-interface {v4}, Landroidx/media3/exoplayer/o1;->b()J

    move-result-wide v4

    :goto_0
    move-wide/from16 v17, v4

    goto :goto_1

    :cond_3
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    goto :goto_0

    :goto_1
    iget-object v4, v0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v4}, Landroidx/media3/exoplayer/w1;->m()Landroidx/media3/exoplayer/t1;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/media3/exoplayer/t1;->s()Z

    move-result v5

    if-eqz v5, :cond_4

    iget-object v5, v4, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-boolean v5, v5, Landroidx/media3/exoplayer/u1;->i:Z

    if-eqz v5, :cond_4

    move v5, v3

    goto :goto_2

    :cond_4
    move v5, v1

    :goto_2
    iget-object v6, v4, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v6, v6, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v6}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v6

    if-eqz v6, :cond_5

    iget-boolean v4, v4, Landroidx/media3/exoplayer/t1;->d:Z

    if-nez v4, :cond_5

    move v4, v3

    goto :goto_3

    :cond_5
    move v4, v1

    :goto_3
    if-nez v5, :cond_6

    if-nez v4, :cond_6

    iget-object v4, v0, Landroidx/media3/exoplayer/m1;->g:Landroidx/media3/exoplayer/p1;

    new-instance v5, Landroidx/media3/exoplayer/p1$a;

    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->x:Le1/s3;

    iget-object v6, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v8, v6, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v6, v2, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v9, v6, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    iget-wide v10, v0, Landroidx/media3/exoplayer/m1;->P:J

    invoke-virtual {v2, v10, v11}, Landroidx/media3/exoplayer/t1;->A(J)J

    move-result-wide v10

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->H()J

    move-result-wide v12

    iget-object v2, v0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/s;->getPlaybackParameters()Lv0/v;

    move-result-object v2

    iget v14, v2, Lv0/v;->a:F

    iget-object v2, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-boolean v15, v2, Landroidx/media3/exoplayer/m2;->l:Z

    iget-boolean v2, v0, Landroidx/media3/exoplayer/m1;->F:Z

    move-object v6, v5

    move/from16 v16, v2

    invoke-direct/range {v6 .. v18}, Landroidx/media3/exoplayer/p1$a;-><init>(Le1/s3;Lv0/b0;Landroidx/media3/exoplayer/source/r$b;JJFZZJ)V

    invoke-interface {v4, v5}, Landroidx/media3/exoplayer/p1;->a(Landroidx/media3/exoplayer/p1$a;)Z

    move-result v2

    if-eqz v2, :cond_7

    :cond_6
    move v1, v3

    :cond_7
    return v1
.end method

.method static synthetic k(Landroidx/media3/exoplayer/m1;Z)Z
    .locals 0

    iput-boolean p1, p0, Landroidx/media3/exoplayer/m1;->L:Z

    return p1
.end method

.method private k0(Landroidx/media3/exoplayer/m1$c;)V
    .locals 1

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/m1$e;->b(I)V

    const/4 p1, 0x0

    throw p1
.end method

.method private k1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;)Z
    .locals 4

    .prologue
    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Lv0/b0;->q()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object p2, p2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {p1, p2, v0}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object p2

    iget p2, p2, Lv0/b0$b;->c:I

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    invoke-virtual {p1, p2, v0}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    invoke-virtual {p1}, Lv0/b0$c;->f()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    iget-boolean p2, p1, Lv0/b0$c;->i:Z

    if-eqz p2, :cond_1

    iget-wide p1, p1, Lv0/b0$c;->f:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, p1, v2

    if-eqz p1, :cond_1

    const/4 v1, 0x1

    :cond_1
    :goto_0
    return v1
.end method

.method static synthetic l(Landroidx/media3/exoplayer/m1;)Z
    .locals 0

    iget-boolean p0, p0, Landroidx/media3/exoplayer/m1;->y:Z

    return p0
.end method

.method private l0()V
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v1

    iget-object v1, v1, Lq1/e0;->c:[Lq1/y;

    array-length v2, v1

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_1

    aget-object v4, v1, v3

    if-eqz v4, :cond_0

    invoke-interface {v4}, Lq1/y;->j()V

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->k()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    goto :goto_0

    :cond_2
    return-void
.end method

.method private l1()V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v2, v2

    if-ge v1, v2, :cond_2

    invoke-virtual {v0, v1}, Lq1/e0;->c(I)Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v2, v2, v1

    invoke-interface {v2}, Landroidx/media3/exoplayer/q2;->getState()I

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_1

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v2, v2, v1

    invoke-interface {v2}, Landroidx/media3/exoplayer/q2;->start()V

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method static synthetic m(Landroidx/media3/exoplayer/m1;)Z
    .locals 0

    iget-boolean p0, p0, Landroidx/media3/exoplayer/m1;->M:Z

    return p0
.end method

.method private m0(Z)V
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v1

    iget-object v1, v1, Lq1/e0;->c:[Lq1/y;

    array-length v2, v1

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_1

    aget-object v4, v1, v3

    if-eqz v4, :cond_0

    invoke-interface {v4, p1}, Lq1/y;->m(Z)V

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->k()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    goto :goto_0

    :cond_2
    return-void
.end method

.method static synthetic n(Landroidx/media3/exoplayer/m1;)Ly0/j;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    return-object p0
.end method

.method private n0()V
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v1

    iget-object v1, v1, Lq1/e0;->c:[Lq1/y;

    array-length v2, v1

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_1

    aget-object v4, v1, v3

    if-eqz v4, :cond_0

    invoke-interface {v4}, Lq1/y;->t()V

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->k()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    goto :goto_0

    :cond_2
    return-void
.end method

.method private n1(ZZ)V
    .locals 2

    .prologue
    const/4 v0, 0x1

    const/4 v1, 0x0

    if-nez p1, :cond_1

    iget-boolean p1, p0, Landroidx/media3/exoplayer/m1;->K:Z

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    move p1, v1

    goto :goto_1

    :cond_1
    :goto_0
    move p1, v0

    :goto_1
    invoke-direct {p0, p1, v1, v0, v1}, Landroidx/media3/exoplayer/m1;->y0(ZZZZ)V

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    invoke-virtual {p1, p2}, Landroidx/media3/exoplayer/m1$e;->b(I)V

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->g:Landroidx/media3/exoplayer/p1;

    iget-object p2, p0, Landroidx/media3/exoplayer/m1;->x:Le1/s3;

    invoke-interface {p1, p2}, Landroidx/media3/exoplayer/p1;->i(Le1/s3;)V

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/m1;->f1(I)V

    return-void
.end method

.method private o(Landroidx/media3/exoplayer/m1$b;I)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/m1$e;->b(I)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    const/4 v1, -0x1

    if-ne p2, v1, :cond_0

    invoke-virtual {v0}, Landroidx/media3/exoplayer/l2;->r()I

    move-result p2

    :cond_0
    invoke-static {p1}, Landroidx/media3/exoplayer/m1$b;->b(Landroidx/media3/exoplayer/m1$b;)Ljava/util/List;

    move-result-object v1

    invoke-static {p1}, Landroidx/media3/exoplayer/m1$b;->c(Landroidx/media3/exoplayer/m1$b;)Ln1/u;

    move-result-object p1

    invoke-virtual {v0, p2, v1, p1}, Landroidx/media3/exoplayer/l2;->f(ILjava/util/List;Ln1/u;)Lv0/b0;

    move-result-object p1

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/m1;->M(Lv0/b0;Z)V

    return-void
.end method

.method private o1()V
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/s;->g()V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    invoke-static {v3}, Landroidx/media3/exoplayer/m1;->V(Landroidx/media3/exoplayer/q2;)Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/m1;->y(Landroidx/media3/exoplayer/q2;)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method private p()V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v2, v2

    if-ge v1, v2, :cond_1

    invoke-virtual {v0, v1}, Lq1/e0;->c(I)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v2, v2, v1

    invoke-interface {v2}, Landroidx/media3/exoplayer/q2;->b()V

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method private p1()V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->m()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    iget-boolean v1, p0, Landroidx/media3/exoplayer/m1;->H:Z

    if-nez v1, :cond_1

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/q;->isLoading()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-boolean v2, v1, Landroidx/media3/exoplayer/m2;->g:Z

    if-eq v0, v2, :cond_2

    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/m2;->b(Z)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    :cond_2
    return-void
.end method

.method private q()V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->x0()V

    return-void
.end method

.method private q0()V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/m1$e;->b(I)V

    const/4 v0, 0x0

    invoke-direct {p0, v0, v0, v0, v1}, Landroidx/media3/exoplayer/m1;->y0(ZZZZ)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->g:Landroidx/media3/exoplayer/p1;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->x:Le1/s3;

    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/p1;->h(Le1/s3;)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/m1;->f1(I)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->h:Lr1/e;

    invoke-interface {v2}, Lr1/e;->b()Lb1/n;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/l2;->w(Lb1/n;)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    invoke-interface {v0, v1}, Ly0/j;->h(I)Z

    return-void
.end method

.method private q1(Landroidx/media3/exoplayer/source/r$b;Ln1/y;Lq1/e0;)V
    .locals 7

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->g:Landroidx/media3/exoplayer/p1;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->x:Le1/s3;

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v2, v2, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    iget-object v6, p3, Lq1/e0;->c:[Lq1/y;

    move-object v3, p1

    move-object v5, p2

    invoke-interface/range {v0 .. v6}, Landroidx/media3/exoplayer/p1;->e(Le1/s3;Lv0/b0;Landroidx/media3/exoplayer/source/r$b;[Landroidx/media3/exoplayer/q2;Ln1/y;[Lq1/y;)V

    return-void
.end method

.method private r(Landroidx/media3/exoplayer/u1;J)Landroidx/media3/exoplayer/t1;
    .locals 10

    new-instance v9, Landroidx/media3/exoplayer/t1;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->d:[Landroidx/media3/exoplayer/s2;

    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->e:Lq1/d0;

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->g:Landroidx/media3/exoplayer/p1;

    invoke-interface {v0}, Landroidx/media3/exoplayer/p1;->d()Lr1/b;

    move-result-object v5

    iget-object v6, p0, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    iget-object v8, p0, Landroidx/media3/exoplayer/m1;->f:Lq1/e0;

    move-object v0, v9

    move-wide v2, p2

    move-object v7, p1

    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/t1;-><init>([Landroidx/media3/exoplayer/s2;JLq1/d0;Lr1/b;Landroidx/media3/exoplayer/l2;Landroidx/media3/exoplayer/u1;Lq1/e0;)V

    return-object v9
.end method

.method private r1(IILjava/util/List;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/m1$e;->b(I)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/l2;->E(IILjava/util/List;)Lv0/b0;

    move-result-object p1

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/m1;->M(Lv0/b0;Z)V

    return-void
.end method

.method private s(Landroidx/media3/exoplayer/n2;)V
    .locals 4

    .prologue
    invoke-virtual {p1}, Landroidx/media3/exoplayer/n2;->j()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    :try_start_0
    invoke-virtual {p1}, Landroidx/media3/exoplayer/n2;->g()Landroidx/media3/exoplayer/n2$b;

    move-result-object v1

    invoke-virtual {p1}, Landroidx/media3/exoplayer/n2;->i()I

    move-result v2

    invoke-virtual {p1}, Landroidx/media3/exoplayer/n2;->e()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v1, v2, v3}, Landroidx/media3/exoplayer/n2$b;->handleMessage(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/n2;->k(Z)V

    return-void

    :catchall_0
    move-exception v1

    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/n2;->k(Z)V

    throw v1
.end method

.method private s0()V
    .locals 3

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    :try_start_0
    invoke-direct {p0, v1, v0, v1, v0}, Landroidx/media3/exoplayer/m1;->y0(ZZZZ)V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->t0()V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->g:Landroidx/media3/exoplayer/p1;

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->x:Le1/s3;

    invoke-interface {v0, v2}, Landroidx/media3/exoplayer/p1;->c(Le1/s3;)V

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->f1(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->j:Landroid/os/HandlerThread;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    :cond_0
    monitor-enter p0

    :try_start_1
    iput-boolean v1, p0, Landroidx/media3/exoplayer/m1;->C:Z

    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :catchall_1
    move-exception v0

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->j:Landroid/os/HandlerThread;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Landroid/os/HandlerThread;->quit()Z

    :cond_1
    monitor-enter p0

    :try_start_2
    iput-boolean v1, p0, Landroidx/media3/exoplayer/m1;->C:Z

    invoke-virtual {p0}, Ljava/lang/Object;->notifyAll()V

    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    throw v0

    :catchall_2
    move-exception v0

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    throw v0
.end method

.method private s1()V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/l2;->t()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->d0()Z

    move-result v0

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->h0()V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->i0()V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->f0()V

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/m1;->g0(Z)V

    :cond_1
    :goto_0
    return-void
.end method

.method private t(Landroidx/media3/exoplayer/q2;)V
    .locals 1

    .prologue
    invoke-static {p1}, Landroidx/media3/exoplayer/m1;->V(Landroidx/media3/exoplayer/q2;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/s;->a(Landroidx/media3/exoplayer/q2;)V

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->y(Landroidx/media3/exoplayer/q2;)V

    invoke-interface {p1}, Landroidx/media3/exoplayer/q2;->disable()V

    iget p1, p0, Landroidx/media3/exoplayer/m1;->N:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, Landroidx/media3/exoplayer/m1;->N:I

    return-void
.end method

.method private t0()V
    .locals 2

    .prologue
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v1, v1

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->d:[Landroidx/media3/exoplayer/s2;

    aget-object v1, v1, v0

    invoke-interface {v1}, Landroidx/media3/exoplayer/s2;->g()V

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v1, v1, v0

    invoke-interface {v1}, Landroidx/media3/exoplayer/q2;->release()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method private t1()V
    .locals 11

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-boolean v1, v0, Landroidx/media3/exoplayer/t1;->d:Z

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    if-eqz v1, :cond_1

    iget-object v1, v0, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v1}, Landroidx/media3/exoplayer/source/q;->readDiscontinuity()J

    move-result-wide v4

    move-wide v6, v4

    goto :goto_0

    :cond_1
    move-wide v6, v2

    :goto_0
    cmp-long v1, v6, v2

    const/4 v10, 0x0

    if-eqz v1, :cond_3

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->s()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1, v0}, Landroidx/media3/exoplayer/w1;->I(Landroidx/media3/exoplayer/t1;)Z

    invoke-direct {p0, v10}, Landroidx/media3/exoplayer/m1;->L(Z)V

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->a0()V

    :cond_2
    invoke-direct {p0, v6, v7}, Landroidx/media3/exoplayer/m1;->A0(J)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v0, v0, Landroidx/media3/exoplayer/m2;->s:J

    cmp-long v0, v6, v0

    if-eqz v0, :cond_6

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-wide v4, v0, Landroidx/media3/exoplayer/m2;->c:J

    const/4 v8, 0x1

    const/4 v9, 0x5

    move-object v0, p0

    move-wide v2, v6

    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/m1;->Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    goto :goto_2

    :cond_3
    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    iget-object v2, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v2

    const/4 v3, 0x1

    if-eq v0, v2, :cond_4

    move v2, v3

    goto :goto_1

    :cond_4
    move v2, v10

    :goto_1
    invoke-virtual {v1, v2}, Landroidx/media3/exoplayer/s;->h(Z)J

    move-result-wide v1

    iput-wide v1, p0, Landroidx/media3/exoplayer/m1;->P:J

    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/t1;->A(J)J

    move-result-wide v6

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v0, v0, Landroidx/media3/exoplayer/m2;->s:J

    invoke-direct {p0, v0, v1, v6, v7}, Landroidx/media3/exoplayer/m1;->c0(JJ)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/s;->k()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    iget-boolean v0, v0, Landroidx/media3/exoplayer/m1$e;->d:Z

    xor-int/lit8 v8, v0, 0x1

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-wide v4, v0, Landroidx/media3/exoplayer/m2;->c:J

    const/4 v9, 0x6

    move-object v0, p0

    move-wide v2, v6

    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/m1;->Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    goto :goto_2

    :cond_5
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual {v0, v6, v7}, Landroidx/media3/exoplayer/m2;->o(J)V

    :cond_6
    :goto_2
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->m()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->j()J

    move-result-wide v2

    iput-wide v2, v1, Landroidx/media3/exoplayer/m2;->q:J

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->H()J

    move-result-wide v1

    iput-wide v1, v0, Landroidx/media3/exoplayer/m2;->r:J

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-boolean v1, v0, Landroidx/media3/exoplayer/m2;->l:Z

    if-eqz v1, :cond_7

    iget v1, v0, Landroidx/media3/exoplayer/m2;->e:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_7

    iget-object v1, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-direct {p0, v1, v0}, Landroidx/media3/exoplayer/m1;->k1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;)Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->o:Lv0/v;

    iget v0, v0, Lv0/v;->a:F

    const/high16 v1, 0x3f800000    # 1.0f

    cmpl-float v0, v0, v1

    if-nez v0, :cond_7

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->v:Landroidx/media3/exoplayer/o1;

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->B()J

    move-result-wide v1

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->H()J

    move-result-wide v3

    invoke-interface {v0, v1, v2, v3, v4}, Landroidx/media3/exoplayer/o1;->a(JJ)F

    move-result v0

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/s;->getPlaybackParameters()Lv0/v;

    move-result-object v1

    iget v1, v1, Lv0/v;->a:F

    cmpl-float v1, v1, v0

    if-eqz v1, :cond_7

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->o:Lv0/v;

    invoke-virtual {v1, v0}, Lv0/v;->b(F)Lv0/v;

    move-result-object v0

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/m1;->S0(Lv0/v;)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->o:Lv0/v;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/s;->getPlaybackParameters()Lv0/v;

    move-result-object v1

    iget v1, v1, Lv0/v;->a:F

    invoke-direct {p0, v0, v1, v10, v10}, Landroidx/media3/exoplayer/m1;->O(Lv0/v;FZZ)V

    :cond_7
    return-void
.end method

.method private u()V
    .locals 16

    .prologue
    move-object/from16 v0, p0

    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->r:Ly0/d;

    invoke-interface {v1}, Ly0/d;->uptimeMillis()J

    move-result-wide v1

    iget-object v3, v0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/4 v4, 0x2

    invoke-interface {v3, v4}, Ly0/j;->j(I)V

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->s1()V

    iget-object v3, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v3, v3, Landroidx/media3/exoplayer/m2;->e:I

    const/4 v5, 0x1

    if-eq v3, v5, :cond_20

    const/4 v6, 0x4

    if-ne v3, v6, :cond_0

    goto/16 :goto_f

    :cond_0
    iget-object v3, v0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v3}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v3

    if-nez v3, :cond_1

    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/m1;->H0(J)V

    return-void

    :cond_1
    const-string v7, "doSomeWork"

    invoke-static {v7}, Ly0/h0;->a(Ljava/lang/String;)V

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->t1()V

    iget-boolean v7, v3, Landroidx/media3/exoplayer/t1;->d:Z

    const/4 v8, 0x0

    if-eqz v7, :cond_a

    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->r:Ly0/d;

    invoke-interface {v7}, Ly0/d;->elapsedRealtime()J

    move-result-wide v9

    invoke-static {v9, v10}, Ly0/n0;->G0(J)J

    move-result-wide v9

    iput-wide v9, v0, Landroidx/media3/exoplayer/m1;->Q:J

    iget-object v7, v3, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    iget-object v9, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v9, v9, Landroidx/media3/exoplayer/m2;->s:J

    iget-wide v11, v0, Landroidx/media3/exoplayer/m1;->n:J

    sub-long/2addr v9, v11

    iget-boolean v11, v0, Landroidx/media3/exoplayer/m1;->o:Z

    invoke-interface {v7, v9, v10, v11}, Landroidx/media3/exoplayer/source/q;->discardBuffer(JZ)V

    move v9, v5

    move v10, v9

    move v7, v8

    :goto_0
    iget-object v11, v0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v12, v11

    if-ge v7, v12, :cond_b

    aget-object v11, v11, v7

    invoke-static {v11}, Landroidx/media3/exoplayer/m1;->V(Landroidx/media3/exoplayer/q2;)Z

    move-result v12

    if-nez v12, :cond_2

    goto :goto_7

    :cond_2
    iget-wide v12, v0, Landroidx/media3/exoplayer/m1;->P:J

    iget-wide v14, v0, Landroidx/media3/exoplayer/m1;->Q:J

    invoke-interface {v11, v12, v13, v14, v15}, Landroidx/media3/exoplayer/q2;->e(JJ)V

    if-eqz v9, :cond_3

    invoke-interface {v11}, Landroidx/media3/exoplayer/q2;->isEnded()Z

    move-result v9

    if-eqz v9, :cond_3

    move v9, v5

    goto :goto_1

    :cond_3
    move v9, v8

    :goto_1
    iget-object v12, v3, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    aget-object v12, v12, v7

    invoke-interface {v11}, Landroidx/media3/exoplayer/q2;->y()Ln1/t;

    move-result-object v13

    if-eq v12, v13, :cond_4

    move v12, v5

    goto :goto_2

    :cond_4
    move v12, v8

    :goto_2
    if-nez v12, :cond_5

    invoke-interface {v11}, Landroidx/media3/exoplayer/q2;->h()Z

    move-result v13

    if-eqz v13, :cond_5

    move v13, v5

    goto :goto_3

    :cond_5
    move v13, v8

    :goto_3
    if-nez v12, :cond_7

    if-nez v13, :cond_7

    invoke-interface {v11}, Landroidx/media3/exoplayer/q2;->isReady()Z

    move-result v12

    if-nez v12, :cond_7

    invoke-interface {v11}, Landroidx/media3/exoplayer/q2;->isEnded()Z

    move-result v12

    if-eqz v12, :cond_6

    goto :goto_4

    :cond_6
    move v12, v8

    goto :goto_5

    :cond_7
    :goto_4
    move v12, v5

    :goto_5
    if-eqz v10, :cond_8

    if-eqz v12, :cond_8

    move v10, v5

    goto :goto_6

    :cond_8
    move v10, v8

    :goto_6
    if-nez v12, :cond_9

    invoke-interface {v11}, Landroidx/media3/exoplayer/q2;->l()V

    :cond_9
    :goto_7
    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_a
    iget-object v7, v3, Landroidx/media3/exoplayer/t1;->a:Landroidx/media3/exoplayer/source/q;

    invoke-interface {v7}, Landroidx/media3/exoplayer/source/q;->maybeThrowPrepareError()V

    move v9, v5

    move v10, v9

    :cond_b
    iget-object v7, v3, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v11, v7, Landroidx/media3/exoplayer/u1;->e:J

    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    if-eqz v9, :cond_d

    iget-boolean v7, v3, Landroidx/media3/exoplayer/t1;->d:Z

    if-eqz v7, :cond_d

    cmp-long v7, v11, v13

    if-eqz v7, :cond_c

    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v13, v7, Landroidx/media3/exoplayer/m2;->s:J

    cmp-long v7, v11, v13

    if-gtz v7, :cond_d

    :cond_c
    move v7, v5

    goto :goto_8

    :cond_d
    move v7, v8

    :goto_8
    if-eqz v7, :cond_e

    iget-boolean v9, v0, Landroidx/media3/exoplayer/m1;->E:Z

    if-eqz v9, :cond_e

    iput-boolean v8, v0, Landroidx/media3/exoplayer/m1;->E:Z

    iget-object v9, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v9, v9, Landroidx/media3/exoplayer/m2;->n:I

    const/4 v11, 0x5

    invoke-direct {v0, v8, v9, v8, v11}, Landroidx/media3/exoplayer/m1;->Y0(ZIZI)V

    :cond_e
    const/4 v9, 0x3

    if-eqz v7, :cond_f

    iget-object v7, v3, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-boolean v7, v7, Landroidx/media3/exoplayer/u1;->i:Z

    if-eqz v7, :cond_f

    invoke-direct {v0, v6}, Landroidx/media3/exoplayer/m1;->f1(I)V

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->o1()V

    goto :goto_9

    :cond_f
    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v7, v7, Landroidx/media3/exoplayer/m2;->e:I

    if-ne v7, v4, :cond_10

    invoke-direct {v0, v10}, Landroidx/media3/exoplayer/m1;->j1(Z)Z

    move-result v7

    if-eqz v7, :cond_10

    invoke-direct {v0, v9}, Landroidx/media3/exoplayer/m1;->f1(I)V

    const/4 v7, 0x0

    iput-object v7, v0, Landroidx/media3/exoplayer/m1;->T:Landroidx/media3/exoplayer/ExoPlaybackException;

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->i1()Z

    move-result v7

    if-eqz v7, :cond_14

    invoke-direct {v0, v8, v8}, Landroidx/media3/exoplayer/m1;->v1(ZZ)V

    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v7}, Landroidx/media3/exoplayer/s;->f()V

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->l1()V

    goto :goto_9

    :cond_10
    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v7, v7, Landroidx/media3/exoplayer/m2;->e:I

    if-ne v7, v9, :cond_14

    iget v7, v0, Landroidx/media3/exoplayer/m1;->N:I

    if-nez v7, :cond_11

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->W()Z

    move-result v7

    if-eqz v7, :cond_12

    goto :goto_9

    :cond_11
    if-nez v10, :cond_14

    :cond_12
    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->i1()Z

    move-result v7

    invoke-direct {v0, v7, v8}, Landroidx/media3/exoplayer/m1;->v1(ZZ)V

    invoke-direct {v0, v4}, Landroidx/media3/exoplayer/m1;->f1(I)V

    iget-boolean v7, v0, Landroidx/media3/exoplayer/m1;->F:Z

    if-eqz v7, :cond_13

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->n0()V

    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->v:Landroidx/media3/exoplayer/o1;

    invoke-interface {v7}, Landroidx/media3/exoplayer/o1;->c()V

    :cond_13
    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->o1()V

    :cond_14
    :goto_9
    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v7, v7, Landroidx/media3/exoplayer/m2;->e:I

    if-ne v7, v4, :cond_19

    move v7, v8

    :goto_a
    iget-object v10, v0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v11, v10

    if-ge v7, v11, :cond_16

    aget-object v10, v10, v7

    invoke-static {v10}, Landroidx/media3/exoplayer/m1;->V(Landroidx/media3/exoplayer/q2;)Z

    move-result v10

    if-eqz v10, :cond_15

    iget-object v10, v0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v10, v10, v7

    invoke-interface {v10}, Landroidx/media3/exoplayer/q2;->y()Ln1/t;

    move-result-object v10

    iget-object v11, v3, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    aget-object v11, v11, v7

    if-ne v10, v11, :cond_15

    iget-object v10, v0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v10, v10, v7

    invoke-interface {v10}, Landroidx/media3/exoplayer/q2;->l()V

    :cond_15
    add-int/lit8 v7, v7, 0x1

    goto :goto_a

    :cond_16
    iget-object v3, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-boolean v7, v3, Landroidx/media3/exoplayer/m2;->g:Z

    if-nez v7, :cond_19

    iget-wide v10, v3, Landroidx/media3/exoplayer/m2;->r:J

    const-wide/32 v12, 0x7a120

    cmp-long v3, v10, v12

    if-gez v3, :cond_19

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->U()Z

    move-result v3

    if-eqz v3, :cond_19

    iget-wide v10, v0, Landroidx/media3/exoplayer/m1;->V:J

    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v3, v10, v12

    if-nez v3, :cond_17

    iget-object v3, v0, Landroidx/media3/exoplayer/m1;->r:Ly0/d;

    invoke-interface {v3}, Ly0/d;->elapsedRealtime()J

    move-result-wide v10

    iput-wide v10, v0, Landroidx/media3/exoplayer/m1;->V:J

    goto :goto_b

    :cond_17
    iget-object v3, v0, Landroidx/media3/exoplayer/m1;->r:Ly0/d;

    invoke-interface {v3}, Ly0/d;->elapsedRealtime()J

    move-result-wide v10

    iget-wide v12, v0, Landroidx/media3/exoplayer/m1;->V:J

    sub-long/2addr v10, v12

    const-wide/16 v12, 0xfa0

    cmp-long v3, v10, v12

    if-gez v3, :cond_18

    goto :goto_b

    :cond_18
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "Playback stuck buffering and not loading"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_19
    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v10, v0, Landroidx/media3/exoplayer/m1;->V:J

    :goto_b
    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->i1()Z

    move-result v3

    if-eqz v3, :cond_1a

    iget-object v3, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v3, v3, Landroidx/media3/exoplayer/m2;->e:I

    if-ne v3, v9, :cond_1a

    move v3, v5

    goto :goto_c

    :cond_1a
    move v3, v8

    :goto_c
    iget-boolean v7, v0, Landroidx/media3/exoplayer/m1;->M:Z

    if-eqz v7, :cond_1b

    iget-boolean v7, v0, Landroidx/media3/exoplayer/m1;->L:Z

    if-eqz v7, :cond_1b

    if-eqz v3, :cond_1b

    goto :goto_d

    :cond_1b
    move v5, v8

    :goto_d
    iget-object v7, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-boolean v10, v7, Landroidx/media3/exoplayer/m2;->p:Z

    if-eq v10, v5, :cond_1c

    invoke-virtual {v7, v5}, Landroidx/media3/exoplayer/m2;->i(Z)Landroidx/media3/exoplayer/m2;

    move-result-object v7

    iput-object v7, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    :cond_1c
    iput-boolean v8, v0, Landroidx/media3/exoplayer/m1;->L:Z

    if-nez v5, :cond_1f

    iget-object v5, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v5, v5, Landroidx/media3/exoplayer/m2;->e:I

    if-ne v5, v6, :cond_1d

    goto :goto_e

    :cond_1d
    if-nez v3, :cond_1e

    if-eq v5, v4, :cond_1e

    if-ne v5, v9, :cond_1f

    iget v3, v0, Landroidx/media3/exoplayer/m1;->N:I

    if-eqz v3, :cond_1f

    :cond_1e
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/m1;->H0(J)V

    :cond_1f
    :goto_e
    invoke-static {}, Ly0/h0;->b()V

    :cond_20
    :goto_f
    return-void
.end method

.method private u0(IILn1/u;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->B:Landroidx/media3/exoplayer/m1$e;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/m1$e;->b(I)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/l2;->A(IILn1/u;)Lv0/b0;

    move-result-object p1

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/m1;->M(Lv0/b0;Z)V

    return-void
.end method

.method private u1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;Lv0/b0;Landroidx/media3/exoplayer/source/r$b;JZ)V
    .locals 3

    .prologue
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/m1;->k1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lv0/v;->d:Lv0/v;

    goto :goto_0

    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object p1, p1, Landroidx/media3/exoplayer/m2;->o:Lv0/v;

    :goto_0
    iget-object p2, p0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {p2}, Landroidx/media3/exoplayer/s;->getPlaybackParameters()Lv0/v;

    move-result-object p2

    invoke-virtual {p2, p1}, Lv0/v;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/m1;->S0(Lv0/v;)V

    iget-object p2, p0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object p2, p2, Landroidx/media3/exoplayer/m2;->o:Lv0/v;

    iget p1, p1, Lv0/v;->a:F

    const/4 p3, 0x0

    invoke-direct {p0, p2, p1, p3, p3}, Landroidx/media3/exoplayer/m1;->O(Lv0/v;FZZ)V

    :cond_1
    return-void

    :cond_2
    iget-object v0, p2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {p1, v0, v1}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v0

    iget v0, v0, Lv0/b0$b;->c:I

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    invoke-virtual {p1, v0, v1}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->v:Landroidx/media3/exoplayer/o1;

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    iget-object v1, v1, Lv0/b0$c;->j:Lv0/r$g;

    invoke-static {v1}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/r$g;

    invoke-interface {v0, v1}, Landroidx/media3/exoplayer/o1;->e(Lv0/r$g;)V

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, p5, v0

    if-eqz v2, :cond_3

    iget-object p3, p0, Landroidx/media3/exoplayer/m1;->v:Landroidx/media3/exoplayer/o1;

    iget-object p2, p2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-direct {p0, p1, p2, p5, p6}, Landroidx/media3/exoplayer/m1;->D(Lv0/b0;Ljava/lang/Object;J)J

    move-result-wide p1

    invoke-interface {p3, p1, p2}, Landroidx/media3/exoplayer/o1;->d(J)V

    goto :goto_2

    :cond_3
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    iget-object p1, p1, Lv0/b0$c;->a:Ljava/lang/Object;

    invoke-virtual {p3}, Lv0/b0;->q()Z

    move-result p2

    if-nez p2, :cond_4

    iget-object p2, p4, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object p4, p0, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {p3, p2, p4}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object p2

    iget p2, p2, Lv0/b0$b;->c:I

    iget-object p4, p0, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    invoke-virtual {p3, p2, p4}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object p2

    iget-object p2, p2, Lv0/b0$c;->a:Ljava/lang/Object;

    goto :goto_1

    :cond_4
    const/4 p2, 0x0

    :goto_1
    invoke-static {p2, p1}, Ly0/n0;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    if-eqz p7, :cond_6

    :cond_5
    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->v:Landroidx/media3/exoplayer/o1;

    invoke-interface {p1, v0, v1}, Landroidx/media3/exoplayer/o1;->d(J)V

    :cond_6
    :goto_2
    return-void
.end method

.method private v(IZJ)V
    .locals 17

    .prologue
    move-object/from16 v0, p0

    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v1, v1, p1

    invoke-static {v1}, Landroidx/media3/exoplayer/m1;->V(Landroidx/media3/exoplayer/q2;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-void

    :cond_0
    iget-object v2, v0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v2

    iget-object v3, v0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v3}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-ne v2, v3, :cond_1

    move v15, v5

    goto :goto_0

    :cond_1
    move v15, v4

    :goto_0
    invoke-virtual {v2}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v3

    iget-object v6, v3, Lq1/e0;->b:[Landroidx/media3/exoplayer/t2;

    aget-object v6, v6, p1

    iget-object v3, v3, Lq1/e0;->c:[Lq1/y;

    aget-object v3, v3, p1

    invoke-static {v3}, Landroidx/media3/exoplayer/m1;->C(Lq1/y;)[Landroidx/media3/common/a;

    move-result-object v7

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->i1()Z

    move-result v3

    if-eqz v3, :cond_2

    iget-object v3, v0, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v3, v3, Landroidx/media3/exoplayer/m2;->e:I

    const/4 v8, 0x3

    if-ne v3, v8, :cond_2

    move/from16 v16, v5

    goto :goto_1

    :cond_2
    move/from16 v16, v4

    :goto_1
    if-nez p2, :cond_3

    if-eqz v16, :cond_3

    move v8, v5

    goto :goto_2

    :cond_3
    move v8, v4

    :goto_2
    iget v3, v0, Landroidx/media3/exoplayer/m1;->N:I

    add-int/2addr v3, v5

    iput v3, v0, Landroidx/media3/exoplayer/m1;->N:I

    iget-object v3, v0, Landroidx/media3/exoplayer/m1;->c:Ljava/util/Set;

    invoke-interface {v3, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iget-object v3, v2, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    aget-object v5, v3, p1

    iget-wide v9, v0, Landroidx/media3/exoplayer/m1;->P:J

    invoke-virtual {v2}, Landroidx/media3/exoplayer/t1;->m()J

    move-result-wide v12

    iget-object v2, v2, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v14, v2, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    move-object v2, v1

    move-object v3, v6

    move-object v4, v7

    move-wide v6, v9

    move v9, v15

    move-wide/from16 v10, p3

    invoke-interface/range {v2 .. v14}, Landroidx/media3/exoplayer/q2;->i(Landroidx/media3/exoplayer/t2;[Landroidx/media3/common/a;Ln1/t;JZZJJLandroidx/media3/exoplayer/source/r$b;)V

    new-instance v2, Landroidx/media3/exoplayer/m1$a;

    invoke-direct {v2, v0}, Landroidx/media3/exoplayer/m1$a;-><init>(Landroidx/media3/exoplayer/m1;)V

    const/16 v3, 0xb

    invoke-interface {v1, v3, v2}, Landroidx/media3/exoplayer/n2$b;->handleMessage(ILjava/lang/Object;)V

    iget-object v2, v0, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v2, v1}, Landroidx/media3/exoplayer/s;->b(Landroidx/media3/exoplayer/q2;)V

    if-eqz v16, :cond_4

    if-eqz v15, :cond_4

    invoke-interface {v1}, Landroidx/media3/exoplayer/q2;->start()V

    :cond_4
    return-void
.end method

.method private v0()Z
    .locals 17

    .prologue
    move-object/from16 v0, p0

    iget-object v1, v0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v2

    const/4 v3, 0x0

    move v4, v3

    move v5, v4

    :goto_0
    iget-object v6, v0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v7, v6

    const/4 v8, 0x1

    if-ge v4, v7, :cond_6

    aget-object v9, v6, v4

    invoke-static {v9}, Landroidx/media3/exoplayer/m1;->V(Landroidx/media3/exoplayer/q2;)Z

    move-result v6

    if-nez v6, :cond_0

    goto :goto_2

    :cond_0
    invoke-interface {v9}, Landroidx/media3/exoplayer/q2;->y()Ln1/t;

    move-result-object v6

    iget-object v7, v1, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    aget-object v7, v7, v4

    if-eq v6, v7, :cond_1

    move v6, v8

    goto :goto_1

    :cond_1
    move v6, v3

    :goto_1
    invoke-virtual {v2, v4}, Lq1/e0;->c(I)Z

    move-result v7

    if-eqz v7, :cond_2

    if-nez v6, :cond_2

    goto :goto_2

    :cond_2
    invoke-interface {v9}, Landroidx/media3/exoplayer/q2;->n()Z

    move-result v6

    if-nez v6, :cond_3

    iget-object v6, v2, Lq1/e0;->c:[Lq1/y;

    aget-object v6, v6, v4

    invoke-static {v6}, Landroidx/media3/exoplayer/m1;->C(Lq1/y;)[Landroidx/media3/common/a;

    move-result-object v10

    iget-object v6, v1, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    aget-object v11, v6, v4

    invoke-virtual {v1}, Landroidx/media3/exoplayer/t1;->n()J

    move-result-wide v12

    invoke-virtual {v1}, Landroidx/media3/exoplayer/t1;->m()J

    move-result-wide v14

    iget-object v6, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v6, v6, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    move-object/from16 v16, v6

    invoke-interface/range {v9 .. v16}, Landroidx/media3/exoplayer/q2;->f([Landroidx/media3/common/a;Ln1/t;JJLandroidx/media3/exoplayer/source/r$b;)V

    iget-boolean v6, v0, Landroidx/media3/exoplayer/m1;->M:Z

    if-eqz v6, :cond_5

    invoke-direct {v0, v3}, Landroidx/media3/exoplayer/m1;->V0(Z)V

    goto :goto_2

    :cond_3
    invoke-interface {v9}, Landroidx/media3/exoplayer/q2;->isEnded()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-direct {v0, v9}, Landroidx/media3/exoplayer/m1;->t(Landroidx/media3/exoplayer/q2;)V

    goto :goto_2

    :cond_4
    move v5, v8

    :cond_5
    :goto_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_6
    xor-int/lit8 v1, v5, 0x1

    return v1
.end method

.method private v1(ZZ)V
    .locals 0

    .prologue
    iput-boolean p1, p0, Landroidx/media3/exoplayer/m1;->F:Z

    if-eqz p1, :cond_0

    if-nez p2, :cond_0

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->r:Ly0/d;

    invoke-interface {p1}, Ly0/d;->elapsedRealtime()J

    move-result-wide p1

    goto :goto_0

    :cond_0
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    :goto_0
    iput-wide p1, p0, Landroidx/media3/exoplayer/m1;->G:J

    return-void
.end method

.method private w()V
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v0, v0

    new-array v0, v0, [Z

    iget-object v1, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/exoplayer/t1;->n()J

    move-result-wide v1

    invoke-direct {p0, v0, v1, v2}, Landroidx/media3/exoplayer/m1;->x([ZJ)V

    return-void
.end method

.method private w0()V
    .locals 18

    .prologue
    move-object/from16 v10, p0

    iget-object v0, v10, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/s;->getPlaybackParameters()Lv0/v;

    move-result-object v0

    iget v0, v0, Lv0/v;->a:F

    iget-object v1, v10, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    iget-object v2, v10, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    :goto_0
    if-eqz v1, :cond_c

    iget-boolean v5, v1, Landroidx/media3/exoplayer/t1;->d:Z

    if-nez v5, :cond_0

    goto/16 :goto_6

    :cond_0
    iget-object v5, v10, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v5, v5, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v1, v0, v5}, Landroidx/media3/exoplayer/t1;->x(FLv0/b0;)Lq1/e0;

    move-result-object v5

    iget-object v6, v10, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v6}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v6

    if-ne v1, v6, :cond_1

    move-object v3, v5

    :cond_1
    invoke-virtual {v1}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v6

    invoke-virtual {v5, v6}, Lq1/e0;->a(Lq1/e0;)Z

    move-result v6

    if-nez v6, :cond_a

    const/4 v13, 0x4

    if-eqz v4, :cond_8

    iget-object v0, v10, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v14

    iget-object v0, v10, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0, v14}, Landroidx/media3/exoplayer/w1;->I(Landroidx/media3/exoplayer/t1;)Z

    move-result v8

    iget-object v0, v10, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v0, v0

    new-array v15, v0, [Z

    invoke-static {v3}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, Lq1/e0;

    iget-object v0, v10, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v6, v0, Landroidx/media3/exoplayer/m2;->s:J

    move-object v4, v14

    move-object v9, v15

    invoke-virtual/range {v4 .. v9}, Landroidx/media3/exoplayer/t1;->b(Lq1/e0;JZ[Z)J

    move-result-wide v8

    iget-object v0, v10, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v1, v0, Landroidx/media3/exoplayer/m2;->e:I

    if-eq v1, v13, :cond_2

    iget-wide v0, v0, Landroidx/media3/exoplayer/m2;->s:J

    cmp-long v0, v8, v0

    if-eqz v0, :cond_2

    const/16 v16, 0x1

    goto :goto_1

    :cond_2
    const/16 v16, 0x0

    :goto_1
    iget-object v0, v10, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v1, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-wide v4, v0, Landroidx/media3/exoplayer/m2;->c:J

    iget-wide v6, v0, Landroidx/media3/exoplayer/m2;->d:J

    const/16 v17, 0x5

    move-object/from16 v0, p0

    move-wide v2, v8

    move-wide v11, v8

    move/from16 v8, v16

    move/from16 v9, v17

    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/m1;->Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iput-object v0, v10, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    if-eqz v16, :cond_3

    invoke-direct {v10, v11, v12}, Landroidx/media3/exoplayer/m1;->A0(J)V

    :cond_3
    iget-object v0, v10, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v0, v0

    new-array v0, v0, [Z

    const/4 v12, 0x0

    :goto_2
    iget-object v1, v10, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v2, v1

    if-ge v12, v2, :cond_6

    aget-object v1, v1, v12

    invoke-static {v1}, Landroidx/media3/exoplayer/m1;->V(Landroidx/media3/exoplayer/q2;)Z

    move-result v2

    aput-boolean v2, v0, v12

    iget-object v3, v14, Landroidx/media3/exoplayer/t1;->c:[Ln1/t;

    aget-object v3, v3, v12

    if-eqz v2, :cond_5

    invoke-interface {v1}, Landroidx/media3/exoplayer/q2;->y()Ln1/t;

    move-result-object v2

    if-eq v3, v2, :cond_4

    invoke-direct {v10, v1}, Landroidx/media3/exoplayer/m1;->t(Landroidx/media3/exoplayer/q2;)V

    goto :goto_3

    :cond_4
    aget-boolean v2, v15, v12

    if-eqz v2, :cond_5

    iget-wide v2, v10, Landroidx/media3/exoplayer/m1;->P:J

    invoke-interface {v1, v2, v3}, Landroidx/media3/exoplayer/q2;->A(J)V

    :cond_5
    :goto_3
    add-int/lit8 v12, v12, 0x1

    goto :goto_2

    :cond_6
    iget-wide v1, v10, Landroidx/media3/exoplayer/m1;->P:J

    invoke-direct {v10, v0, v1, v2}, Landroidx/media3/exoplayer/m1;->x([ZJ)V

    :cond_7
    :goto_4
    const/4 v5, 0x1

    goto :goto_5

    :cond_8
    iget-object v0, v10, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/w1;->I(Landroidx/media3/exoplayer/t1;)Z

    iget-boolean v0, v1, Landroidx/media3/exoplayer/t1;->d:Z

    if-eqz v0, :cond_7

    iget-object v0, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-wide v2, v0, Landroidx/media3/exoplayer/u1;->b:J

    iget-wide v6, v10, Landroidx/media3/exoplayer/m1;->P:J

    invoke-virtual {v1, v6, v7}, Landroidx/media3/exoplayer/t1;->A(J)J

    move-result-wide v6

    invoke-static {v2, v3, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    const/4 v6, 0x0

    invoke-virtual {v1, v5, v2, v3, v6}, Landroidx/media3/exoplayer/t1;->a(Lq1/e0;JZ)J

    goto :goto_4

    :goto_5
    invoke-direct {v10, v5}, Landroidx/media3/exoplayer/m1;->L(Z)V

    iget-object v0, v10, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v0, v0, Landroidx/media3/exoplayer/m2;->e:I

    if-eq v0, v13, :cond_9

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->a0()V

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/m1;->t1()V

    iget-object v0, v10, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/4 v1, 0x2

    invoke-interface {v0, v1}, Ly0/j;->h(I)Z

    :cond_9
    return-void

    :cond_a
    const/4 v5, 0x1

    const/4 v6, 0x0

    if-ne v1, v2, :cond_b

    move v4, v6

    :cond_b
    invoke-virtual {v1}, Landroidx/media3/exoplayer/t1;->k()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    goto/16 :goto_0

    :cond_c
    :goto_6
    return-void
.end method

.method private w1(F)V
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v1

    iget-object v1, v1, Lq1/e0;->c:[Lq1/y;

    array-length v2, v1

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v2, :cond_1

    aget-object v4, v1, v3

    if-eqz v4, :cond_0

    invoke-interface {v4, p1}, Lq1/y;->h(F)V

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->k()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    goto :goto_0

    :cond_2
    return-void
.end method

.method private x([ZJ)V
    .locals 6

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/exoplayer/t1;->p()Lq1/e0;

    move-result-object v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v4, v4

    if-ge v3, v4, :cond_1

    invoke-virtual {v1, v3}, Lq1/e0;->c(I)Z

    move-result v4

    if-nez v4, :cond_0

    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->c:Ljava/util/Set;

    iget-object v5, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v5, v5, v3

    invoke-interface {v4, v5}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    iget-object v4, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    aget-object v4, v4, v3

    invoke-interface {v4}, Landroidx/media3/exoplayer/q2;->reset()V

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    :goto_1
    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v3, v3

    if-ge v2, v3, :cond_3

    invoke-virtual {v1, v2}, Lq1/e0;->c(I)Z

    move-result v3

    if-eqz v3, :cond_2

    aget-boolean v3, p1, v2

    invoke-direct {p0, v2, v3, p2, p3}, Landroidx/media3/exoplayer/m1;->v(IZJ)V

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_3
    const/4 p1, 0x1

    iput-boolean p1, v0, Landroidx/media3/exoplayer/t1;->g:Z

    return-void
.end method

.method private x0()V
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->w0()V

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/m1;->I0(Z)V

    return-void
.end method

.method private declared-synchronized x1(Lcom/google/common/base/Supplier;J)V
    .locals 5

    .prologue
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->r:Ly0/d;

    invoke-interface {v0}, Ly0/d;->elapsedRealtime()J

    move-result-wide v0

    add-long/2addr v0, p2

    const/4 v2, 0x0

    :goto_0
    invoke-interface {p1}, Lcom/google/common/base/Supplier;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v3, :cond_0

    const-wide/16 v3, 0x0

    cmp-long v3, p2, v3

    if-lez v3, :cond_0

    :try_start_1
    iget-object v3, p0, Landroidx/media3/exoplayer/m1;->r:Ly0/d;

    invoke-interface {v3}, Ly0/d;->b()V

    invoke-virtual {p0, p2, p3}, Ljava/lang/Object;->wait(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :catch_0
    const/4 p2, 0x1

    move v2, p2

    :goto_1
    :try_start_2
    iget-object p2, p0, Landroidx/media3/exoplayer/m1;->r:Ly0/d;

    invoke-interface {p2}, Ly0/d;->elapsedRealtime()J

    move-result-wide p2

    sub-long p2, v0, p2

    goto :goto_0

    :cond_0
    if-eqz v2, :cond_1

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Thread;->interrupt()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_1
    monitor-exit p0

    return-void

    :goto_2
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw p1
.end method

.method private y(Landroidx/media3/exoplayer/q2;)V
    .locals 2

    .prologue
    invoke-interface {p1}, Landroidx/media3/exoplayer/q2;->getState()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    invoke-interface {p1}, Landroidx/media3/exoplayer/q2;->stop()V

    :cond_0
    return-void
.end method

.method private y0(ZZZZ)V
    .locals 33

    .prologue
    move-object/from16 v1, p0

    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/4 v2, 0x2

    invoke-interface {v0, v2}, Ly0/j;->j(I)V

    const/4 v2, 0x0

    iput-object v2, v1, Landroidx/media3/exoplayer/m1;->T:Landroidx/media3/exoplayer/ExoPlaybackException;

    const/4 v3, 0x0

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, Landroidx/media3/exoplayer/m1;->v1(ZZ)V

    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->p:Landroidx/media3/exoplayer/s;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/s;->g()V

    const-wide v5, 0xe8d4a51000L

    iput-wide v5, v1, Landroidx/media3/exoplayer/m1;->P:J

    iget-object v5, v1, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v6, v5

    move v7, v3

    :goto_0
    const-string v8, "ExoPlayerImplInternal"

    if-ge v7, v6, :cond_0

    aget-object v0, v5, v7

    :try_start_0
    invoke-direct {v1, v0}, Landroidx/media3/exoplayer/m1;->t(Landroidx/media3/exoplayer/q2;)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v0

    :goto_1
    const-string v9, "Disable failed."

    invoke-static {v8, v9, v0}, Ly0/n;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_2

    iget-object v5, v1, Landroidx/media3/exoplayer/m1;->b:[Landroidx/media3/exoplayer/q2;

    array-length v6, v5

    move v7, v3

    :goto_3
    if-ge v7, v6, :cond_2

    aget-object v0, v5, v7

    iget-object v9, v1, Landroidx/media3/exoplayer/m1;->c:Ljava/util/Set;

    invoke-interface {v9, v0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1

    :try_start_1
    invoke-interface {v0}, Landroidx/media3/exoplayer/q2;->reset()V
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_2

    goto :goto_4

    :catch_2
    move-exception v0

    move-object v9, v0

    const-string v0, "Reset failed."

    invoke-static {v8, v0, v9}, Ly0/n;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    :goto_4
    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    :cond_2
    iput v3, v1, Landroidx/media3/exoplayer/m1;->N:I

    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v5, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-wide v6, v0, Landroidx/media3/exoplayer/m2;->s:J

    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v8, v1, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-static {v0, v8}, Landroidx/media3/exoplayer/m1;->X(Landroidx/media3/exoplayer/m2;Lv0/b0$b;)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_5

    :cond_3
    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v8, v0, Landroidx/media3/exoplayer/m2;->s:J

    goto :goto_6

    :cond_4
    :goto_5
    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-wide v8, v0, Landroidx/media3/exoplayer/m2;->c:J

    :goto_6
    if-eqz p2, :cond_5

    iput-object v2, v1, Landroidx/media3/exoplayer/m1;->O:Landroidx/media3/exoplayer/m1$h;

    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-direct {v1, v0}, Landroidx/media3/exoplayer/m1;->F(Lv0/b0;)Landroid/util/Pair;

    move-result-object v0

    iget-object v5, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v5, Landroidx/media3/exoplayer/source/r$b;

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v5, v0}, Landroidx/media3/exoplayer/source/r$b;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    if-nez v0, :cond_5

    :goto_7
    move-wide/from16 v28, v6

    move-wide v9, v8

    goto :goto_8

    :cond_5
    move v4, v3

    goto :goto_7

    :goto_8
    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->f()V

    iput-boolean v3, v1, Landroidx/media3/exoplayer/m1;->H:Z

    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    if-eqz p3, :cond_6

    instance-of v3, v0, Landroidx/media3/exoplayer/o2;

    if-eqz v3, :cond_6

    check-cast v0, Landroidx/media3/exoplayer/o2;

    iget-object v3, v1, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    invoke-virtual {v3}, Landroidx/media3/exoplayer/l2;->q()Ln1/u;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/o2;->E(Ln1/u;)Landroidx/media3/exoplayer/o2;

    move-result-object v0

    iget v3, v5, Landroidx/media3/exoplayer/source/r$b;->b:I

    const/4 v6, -0x1

    if-eq v3, v6, :cond_6

    iget-object v3, v5, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v6, v1, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    invoke-virtual {v0, v3, v6}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget-object v3, v1, Landroidx/media3/exoplayer/m1;->m:Lv0/b0$b;

    iget v3, v3, Lv0/b0$b;->c:I

    iget-object v6, v1, Landroidx/media3/exoplayer/m1;->l:Lv0/b0$c;

    invoke-virtual {v0, v3, v6}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v3

    invoke-virtual {v3}, Lv0/b0$c;->f()Z

    move-result v3

    if-eqz v3, :cond_6

    new-instance v3, Landroidx/media3/exoplayer/source/r$b;

    iget-object v6, v5, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-wide v7, v5, Landroidx/media3/exoplayer/source/r$b;->d:J

    invoke-direct {v3, v6, v7, v8}, Landroidx/media3/exoplayer/source/r$b;-><init>(Ljava/lang/Object;J)V

    move-object v7, v0

    move-object/from16 v19, v3

    goto :goto_9

    :cond_6
    move-object v7, v0

    move-object/from16 v19, v5

    :goto_9
    new-instance v0, Landroidx/media3/exoplayer/m2;

    iget-object v3, v1, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget v13, v3, Landroidx/media3/exoplayer/m2;->e:I

    if-eqz p4, :cond_7

    :goto_a
    move-object v14, v2

    goto :goto_b

    :cond_7
    iget-object v2, v3, Landroidx/media3/exoplayer/m2;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    goto :goto_a

    :goto_b
    if-eqz v4, :cond_8

    sget-object v2, Ln1/y;->d:Ln1/y;

    :goto_c
    move-object/from16 v16, v2

    goto :goto_d

    :cond_8
    iget-object v2, v3, Landroidx/media3/exoplayer/m2;->h:Ln1/y;

    goto :goto_c

    :goto_d
    if-eqz v4, :cond_9

    iget-object v2, v1, Landroidx/media3/exoplayer/m1;->f:Lq1/e0;

    :goto_e
    move-object/from16 v17, v2

    goto :goto_f

    :cond_9
    iget-object v2, v3, Landroidx/media3/exoplayer/m2;->i:Lq1/e0;

    goto :goto_e

    :goto_f
    if-eqz v4, :cond_a

    invoke-static {}, Lcom/google/common/collect/ImmutableList;->of()Lcom/google/common/collect/ImmutableList;

    move-result-object v2

    :goto_10
    move-object/from16 v18, v2

    goto :goto_11

    :cond_a
    iget-object v2, v3, Landroidx/media3/exoplayer/m2;->j:Ljava/util/List;

    goto :goto_10

    :goto_11
    iget-object v2, v1, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    iget-boolean v3, v2, Landroidx/media3/exoplayer/m2;->l:Z

    move/from16 v20, v3

    iget v3, v2, Landroidx/media3/exoplayer/m2;->m:I

    move/from16 v21, v3

    iget v3, v2, Landroidx/media3/exoplayer/m2;->n:I

    move/from16 v22, v3

    iget-object v2, v2, Landroidx/media3/exoplayer/m2;->o:Lv0/v;

    move-object/from16 v23, v2

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const/4 v15, 0x0

    const-wide/16 v26, 0x0

    move-object v6, v0

    move-object/from16 v8, v19

    move-wide/from16 v11, v28

    move-wide/from16 v24, v28

    invoke-direct/range {v6 .. v32}, Landroidx/media3/exoplayer/m2;-><init>(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;JJILandroidx/media3/exoplayer/ExoPlaybackException;ZLn1/y;Lq1/e0;Ljava/util/List;Landroidx/media3/exoplayer/source/r$b;ZIILv0/v;JJJJZ)V

    iput-object v0, v1, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    if-eqz p3, :cond_b

    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->H()V

    iget-object v0, v1, Landroidx/media3/exoplayer/m1;->u:Landroidx/media3/exoplayer/l2;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/l2;->y()V

    :cond_b
    return-void
.end method

.method private z0()V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-boolean v0, v0, Landroidx/media3/exoplayer/u1;->h:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Landroidx/media3/exoplayer/m1;->D:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Landroidx/media3/exoplayer/m1;->E:Z

    return-void
.end method


# virtual methods
.method public G()Landroid/os/Looper;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->k:Landroid/os/Looper;

    return-object v0
.end method

.method public U0(Ljava/util/List;IJLn1/u;)V
    .locals 9

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    new-instance v8, Landroidx/media3/exoplayer/m1$b;

    const/4 v7, 0x0

    move-object v1, v8

    move-object v2, p1

    move-object v3, p5

    move v4, p2

    move-wide v5, p3

    invoke-direct/range {v1 .. v7}, Landroidx/media3/exoplayer/m1$b;-><init>(Ljava/util/List;Ln1/u;IJLandroidx/media3/exoplayer/m1$a;)V

    const/16 p1, 0x11

    invoke-interface {v0, p1, v8}, Ly0/j;->c(ILjava/lang/Object;)Ly0/j$a;

    move-result-object p1

    invoke-interface {p1}, Ly0/j$a;->a()V

    return-void
.end method

.method public X0(ZII)V
    .locals 1

    shl-int/lit8 p3, p3, 0x4

    or-int/2addr p2, p3

    iget-object p3, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/4 v0, 0x1

    invoke-interface {p3, v0, p1, p2}, Ly0/j;->e(III)Ly0/j$a;

    move-result-object p1

    invoke-interface {p1}, Ly0/j$a;->a()V

    return-void
.end method

.method public a(Landroidx/media3/exoplayer/q2;)V
    .locals 1

    iget-object p1, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/16 v0, 0x1a

    invoke-interface {p1, v0}, Ly0/j;->h(I)Z

    return-void
.end method

.method public b()V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/16 v1, 0xa

    invoke-interface {v0, v1}, Ly0/j;->h(I)Z

    return-void
.end method

.method public c()V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/4 v1, 0x2

    invoke-interface {v0, v1}, Ly0/j;->j(I)V

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/16 v1, 0x16

    invoke-interface {v0, v1}, Ly0/j;->h(I)Z

    return-void
.end method

.method public d(Landroidx/media3/exoplayer/source/q;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/16 v1, 0x8

    invoke-interface {v0, v1, p1}, Ly0/j;->c(ILjava/lang/Object;)Ly0/j$a;

    move-result-object p1

    invoke-interface {p1}, Ly0/j$a;->a()V

    return-void
.end method

.method public bridge synthetic e(Landroidx/media3/exoplayer/source/f0;)V
    .locals 0

    check-cast p1, Landroidx/media3/exoplayer/source/q;

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/m1;->o0(Landroidx/media3/exoplayer/source/q;)V

    return-void
.end method

.method public declared-synchronized f(Landroidx/media3/exoplayer/n2;)V
    .locals 2

    .prologue
    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/m1;->C:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->k:Landroid/os/Looper;

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/16 v1, 0xe

    invoke-interface {v0, v1, p1}, Ly0/j;->c(ILjava/lang/Object;)Ly0/j$a;

    move-result-object p1

    invoke-interface {p1}, Ly0/j$a;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    :try_start_1
    const-string v0, "ExoPlayerImplInternal"

    const-string v1, "Ignoring messages sent after release."

    invoke-static {v0, v1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/n2;->k(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 15

    .prologue
    move-object v11, p0

    move-object/from16 v1, p1

    const-string v2, "Playback error"

    const-string v3, "ExoPlayerImplInternal"

    const/16 v4, 0x3e8

    const/4 v12, 0x0

    const/4 v13, 0x1

    :try_start_0
    iget v5, v1, Landroid/os/Message;->what:I

    packed-switch v5, :pswitch_data_0

    :pswitch_0
    return v12

    :pswitch_1
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->q0()V

    goto/16 :goto_f

    :catch_0
    move-exception v0

    move-object v1, v0

    goto/16 :goto_4

    :catch_1
    move-exception v0

    move-object v1, v0

    goto/16 :goto_5

    :catch_2
    move-exception v0

    move-object v1, v0

    goto/16 :goto_6

    :catch_3
    move-exception v0

    move-object v1, v0

    goto/16 :goto_7

    :catch_4
    move-exception v0

    move-object v1, v0

    goto/16 :goto_8

    :catch_5
    move-exception v0

    move-object v1, v0

    goto/16 :goto_b

    :catch_6
    move-exception v0

    move-object v1, v0

    goto/16 :goto_c

    :pswitch_2
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/exoplayer/v$c;

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->a1(Landroidx/media3/exoplayer/v$c;)V

    goto/16 :goto_f

    :pswitch_3
    iget v5, v1, Landroid/os/Message;->arg1:I

    iget v6, v1, Landroid/os/Message;->arg2:I

    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    invoke-direct {p0, v5, v6, v1}, Landroidx/media3/exoplayer/m1;->r1(IILjava/util/List;)V

    goto/16 :goto_f

    :pswitch_4
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->x0()V

    goto/16 :goto_f

    :pswitch_5
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->q()V

    goto/16 :goto_f

    :pswitch_6
    iget v1, v1, Landroid/os/Message;->arg1:I

    if-eqz v1, :cond_0

    move v1, v13

    goto :goto_0

    :cond_0
    move v1, v12

    :goto_0
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->W0(Z)V

    goto/16 :goto_f

    :pswitch_7
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->j0()V

    goto/16 :goto_f

    :pswitch_8
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Ln1/u;

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->e1(Ln1/u;)V

    goto/16 :goto_f

    :pswitch_9
    iget v5, v1, Landroid/os/Message;->arg1:I

    iget v6, v1, Landroid/os/Message;->arg2:I

    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Ln1/u;

    invoke-direct {p0, v5, v6, v1}, Landroidx/media3/exoplayer/m1;->u0(IILn1/u;)V

    goto/16 :goto_f

    :pswitch_a
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    invoke-static {v1}, Landroidx/appcompat/app/b0;->a(Ljava/lang/Object;)V

    const/4 v1, 0x0

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->k0(Landroidx/media3/exoplayer/m1$c;)V

    goto/16 :goto_f

    :pswitch_b
    iget-object v5, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v5, Landroidx/media3/exoplayer/m1$b;

    iget v1, v1, Landroid/os/Message;->arg1:I

    invoke-direct {p0, v5, v1}, Landroidx/media3/exoplayer/m1;->o(Landroidx/media3/exoplayer/m1$b;I)V

    goto/16 :goto_f

    :pswitch_c
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/exoplayer/m1$b;

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->T0(Landroidx/media3/exoplayer/m1$b;)V

    goto/16 :goto_f

    :pswitch_d
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Lv0/v;

    invoke-direct {p0, v1, v12}, Landroidx/media3/exoplayer/m1;->P(Lv0/v;Z)V

    goto/16 :goto_f

    :pswitch_e
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/exoplayer/n2;

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->O0(Landroidx/media3/exoplayer/n2;)V

    goto/16 :goto_f

    :pswitch_f
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/exoplayer/n2;

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->M0(Landroidx/media3/exoplayer/n2;)V

    goto/16 :goto_f

    :pswitch_10
    iget v5, v1, Landroid/os/Message;->arg1:I

    if-eqz v5, :cond_1

    move v5, v13

    goto :goto_1

    :cond_1
    move v5, v12

    :goto_1
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p0, v5, v1}, Landroidx/media3/exoplayer/m1;->R0(ZLjava/util/concurrent/atomic/AtomicBoolean;)V

    goto/16 :goto_f

    :pswitch_11
    iget v1, v1, Landroid/os/Message;->arg1:I

    if-eqz v1, :cond_2

    move v1, v13

    goto :goto_2

    :cond_2
    move v1, v12

    :goto_2
    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->d1(Z)V

    goto/16 :goto_f

    :pswitch_12
    iget v1, v1, Landroid/os/Message;->arg1:I

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->b1(I)V

    goto/16 :goto_f

    :pswitch_13
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->w0()V

    goto/16 :goto_f

    :pswitch_14
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/exoplayer/source/q;

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->J(Landroidx/media3/exoplayer/source/q;)V

    goto/16 :goto_f

    :pswitch_15
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/exoplayer/source/q;

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->N(Landroidx/media3/exoplayer/source/q;)V

    goto/16 :goto_f

    :pswitch_16
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->s0()V

    return v13

    :pswitch_17
    invoke-direct {p0, v12, v13}, Landroidx/media3/exoplayer/m1;->n1(ZZ)V

    goto/16 :goto_f

    :pswitch_18
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/exoplayer/v2;

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->c1(Landroidx/media3/exoplayer/v2;)V

    goto/16 :goto_f

    :pswitch_19
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Lv0/v;

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->Z0(Lv0/v;)V

    goto/16 :goto_f

    :pswitch_1a
    iget-object v1, v1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/exoplayer/m1$h;

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/m1;->J0(Landroidx/media3/exoplayer/m1$h;)V

    goto/16 :goto_f

    :pswitch_1b
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->u()V

    goto/16 :goto_f

    :pswitch_1c
    iget v5, v1, Landroid/os/Message;->arg1:I

    if-eqz v5, :cond_3

    move v5, v13

    goto :goto_3

    :cond_3
    move v5, v12

    :goto_3
    iget v1, v1, Landroid/os/Message;->arg2:I

    shr-int/lit8 v6, v1, 0x4

    and-int/lit8 v1, v1, 0xf

    invoke-direct {p0, v5, v6, v13, v1}, Landroidx/media3/exoplayer/m1;->Y0(ZIZI)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Landroidx/media3/common/ParserException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Landroidx/media3/datasource/DataSourceException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Landroidx/media3/exoplayer/source/BehindLiveWindowException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_f

    :goto_4
    instance-of v5, v1, Ljava/lang/IllegalStateException;

    if-nez v5, :cond_4

    instance-of v5, v1, Ljava/lang/IllegalArgumentException;

    if-eqz v5, :cond_5

    :cond_4
    const/16 v4, 0x3ec

    :cond_5
    invoke-static {v1, v4}, Landroidx/media3/exoplayer/ExoPlaybackException;->e(Ljava/lang/RuntimeException;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v1

    invoke-static {v3, v2, v1}, Ly0/n;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-direct {p0, v13, v12}, Landroidx/media3/exoplayer/m1;->n1(ZZ)V

    iget-object v2, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual {v2, v1}, Landroidx/media3/exoplayer/m2;->f(Landroidx/media3/exoplayer/ExoPlaybackException;)Landroidx/media3/exoplayer/m2;

    move-result-object v1

    iput-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    goto/16 :goto_f

    :goto_5
    const/16 v2, 0x7d0

    invoke-direct {p0, v1, v2}, Landroidx/media3/exoplayer/m1;->K(Ljava/io/IOException;I)V

    goto/16 :goto_f

    :goto_6
    const/16 v2, 0x3ea

    invoke-direct {p0, v1, v2}, Landroidx/media3/exoplayer/m1;->K(Ljava/io/IOException;I)V

    goto/16 :goto_f

    :goto_7
    iget v2, v1, Landroidx/media3/datasource/DataSourceException;->reason:I

    invoke-direct {p0, v1, v2}, Landroidx/media3/exoplayer/m1;->K(Ljava/io/IOException;I)V

    goto/16 :goto_f

    :goto_8
    iget v2, v1, Landroidx/media3/common/ParserException;->dataType:I

    if-ne v2, v13, :cond_7

    iget-boolean v2, v1, Landroidx/media3/common/ParserException;->contentIsMalformed:Z

    if-eqz v2, :cond_6

    const/16 v2, 0xbb9

    :goto_9
    move v4, v2

    goto :goto_a

    :cond_6
    const/16 v2, 0xbbb

    goto :goto_9

    :cond_7
    const/4 v3, 0x4

    if-ne v2, v3, :cond_9

    iget-boolean v2, v1, Landroidx/media3/common/ParserException;->contentIsMalformed:Z

    if-eqz v2, :cond_8

    const/16 v2, 0xbba

    goto :goto_9

    :cond_8
    const/16 v2, 0xbbc

    goto :goto_9

    :cond_9
    :goto_a
    invoke-direct {p0, v1, v4}, Landroidx/media3/exoplayer/m1;->K(Ljava/io/IOException;I)V

    goto/16 :goto_f

    :goto_b
    iget v2, v1, Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;->errorCode:I

    invoke-direct {p0, v1, v2}, Landroidx/media3/exoplayer/m1;->K(Ljava/io/IOException;I)V

    goto/16 :goto_f

    :goto_c
    iget v4, v1, Landroidx/media3/exoplayer/ExoPlaybackException;->type:I

    if-ne v4, v13, :cond_a

    iget-object v4, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v4}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v4

    if-eqz v4, :cond_a

    iget-object v4, v4, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v4, v4, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v1, v4}, Landroidx/media3/exoplayer/ExoPlaybackException;->a(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v1

    :cond_a
    iget-boolean v4, v1, Landroidx/media3/exoplayer/ExoPlaybackException;->isRecoverable:Z

    if-eqz v4, :cond_d

    iget-object v4, v11, Landroidx/media3/exoplayer/m1;->T:Landroidx/media3/exoplayer/ExoPlaybackException;

    if-eqz v4, :cond_b

    iget v4, v1, Landroidx/media3/common/PlaybackException;->errorCode:I

    const/16 v5, 0x138c

    if-eq v4, v5, :cond_b

    const/16 v5, 0x138b

    if-ne v4, v5, :cond_d

    :cond_b
    const-string v2, "Recoverable renderer error"

    invoke-static {v3, v2, v1}, Ly0/n;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v2, v11, Landroidx/media3/exoplayer/m1;->T:Landroidx/media3/exoplayer/ExoPlaybackException;

    if-eqz v2, :cond_c

    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->T:Landroidx/media3/exoplayer/ExoPlaybackException;

    goto :goto_d

    :cond_c
    iput-object v1, v11, Landroidx/media3/exoplayer/m1;->T:Landroidx/media3/exoplayer/ExoPlaybackException;

    :goto_d
    iget-object v2, v11, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/16 v3, 0x19

    invoke-interface {v2, v3, v1}, Ly0/j;->c(ILjava/lang/Object;)Ly0/j$a;

    move-result-object v1

    invoke-interface {v2, v1}, Ly0/j;->g(Ly0/j$a;)Z

    goto :goto_f

    :cond_d
    iget-object v4, v11, Landroidx/media3/exoplayer/m1;->T:Landroidx/media3/exoplayer/ExoPlaybackException;

    if-eqz v4, :cond_e

    invoke-virtual {v4, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->T:Landroidx/media3/exoplayer/ExoPlaybackException;

    :cond_e
    move-object v14, v1

    invoke-static {v3, v2, v14}, Ly0/n;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iget v1, v14, Landroidx/media3/exoplayer/ExoPlaybackException;->type:I

    if-ne v1, v13, :cond_10

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    iget-object v2, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v2

    if-eq v1, v2, :cond_10

    :goto_e
    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    iget-object v2, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/w1;->u()Landroidx/media3/exoplayer/t1;

    move-result-object v2

    if-eq v1, v2, :cond_f

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->b()Landroidx/media3/exoplayer/t1;

    goto :goto_e

    :cond_f
    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->t:Landroidx/media3/exoplayer/w1;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/w1;->t()Landroidx/media3/exoplayer/t1;

    move-result-object v1

    invoke-static {v1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/t1;

    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->b0()V

    iget-object v1, v1, Landroidx/media3/exoplayer/t1;->f:Landroidx/media3/exoplayer/u1;

    iget-object v2, v1, Landroidx/media3/exoplayer/u1;->a:Landroidx/media3/exoplayer/source/r$b;

    iget-wide v7, v1, Landroidx/media3/exoplayer/u1;->b:J

    iget-wide v5, v1, Landroidx/media3/exoplayer/u1;->c:J

    const/4 v9, 0x1

    const/4 v10, 0x0

    move-object v1, p0

    move-wide v3, v7

    invoke-direct/range {v1 .. v10}, Landroidx/media3/exoplayer/m1;->Q(Landroidx/media3/exoplayer/source/r$b;JJJZI)Landroidx/media3/exoplayer/m2;

    move-result-object v1

    iput-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    :cond_10
    invoke-direct {p0, v13, v12}, Landroidx/media3/exoplayer/m1;->n1(ZZ)V

    iget-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    invoke-virtual {v1, v14}, Landroidx/media3/exoplayer/m2;->f(Landroidx/media3/exoplayer/ExoPlaybackException;)Landroidx/media3/exoplayer/m2;

    move-result-object v1

    iput-object v1, v11, Landroidx/media3/exoplayer/m1;->A:Landroidx/media3/exoplayer/m2;

    :goto_f
    invoke-direct {p0}, Landroidx/media3/exoplayer/m1;->b0()V

    return v13

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public j(Lv0/v;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/16 v1, 0x10

    invoke-interface {v0, v1, p1}, Ly0/j;->c(ILjava/lang/Object;)Ly0/j$a;

    move-result-object p1

    invoke-interface {p1}, Ly0/j$a;->a()V

    return-void
.end method

.method public m1()V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/4 v1, 0x6

    invoke-interface {v0, v1}, Ly0/j;->a(I)Ly0/j$a;

    move-result-object v0

    invoke-interface {v0}, Ly0/j$a;->a()V

    return-void
.end method

.method public o0(Landroidx/media3/exoplayer/source/q;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/16 v1, 0x9

    invoke-interface {v0, v1, p1}, Ly0/j;->c(ILjava/lang/Object;)Ly0/j$a;

    move-result-object p1

    invoke-interface {p1}, Ly0/j$a;->a()V

    return-void
.end method

.method public p0()V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/16 v1, 0x1d

    invoke-interface {v0, v1}, Ly0/j;->a(I)Ly0/j$a;

    move-result-object v0

    invoke-interface {v0}, Ly0/j$a;->a()V

    return-void
.end method

.method public declared-synchronized r0()Z
    .locals 3

    .prologue
    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Landroidx/media3/exoplayer/m1;->C:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->k:Landroid/os/Looper;

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->isAlive()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/m1;->i:Ly0/j;

    const/4 v1, 0x7

    invoke-interface {v0, v1}, Ly0/j;->h(I)Z

    new-instance v0, Landroidx/media3/exoplayer/j1;

    invoke-direct {v0, p0}, Landroidx/media3/exoplayer/j1;-><init>(Landroidx/media3/exoplayer/m1;)V

    iget-wide v1, p0, Landroidx/media3/exoplayer/m1;->w:J

    invoke-direct {p0, v0, v1, v2}, Landroidx/media3/exoplayer/m1;->x1(Lcom/google/common/base/Supplier;J)V

    iget-boolean v0, p0, Landroidx/media3/exoplayer/m1;->C:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    monitor-exit p0

    const/4 v0, 0x1

    return v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public z(J)V
    .locals 0

    iput-wide p1, p0, Landroidx/media3/exoplayer/m1;->U:J

    return-void
.end method
