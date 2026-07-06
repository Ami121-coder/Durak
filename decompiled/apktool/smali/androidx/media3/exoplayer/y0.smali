.class final Landroidx/media3/exoplayer/y0;
.super Lv0/f;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/v;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/y0$d;,
        Landroidx/media3/exoplayer/y0$e;,
        Landroidx/media3/exoplayer/y0$c;,
        Landroidx/media3/exoplayer/y0$g;,
        Landroidx/media3/exoplayer/y0$b;,
        Landroidx/media3/exoplayer/y0$f;
    }
.end annotation


# instance fields
.field private final A:Landroidx/media3/exoplayer/b;

.field private final B:Landroidx/media3/exoplayer/m;

.field private final C:Landroidx/media3/exoplayer/y2;

.field private final D:Landroidx/media3/exoplayer/a3;

.field private final E:Landroidx/media3/exoplayer/b3;

.field private final F:J

.field private G:Landroid/media/AudioManager;

.field private final H:Z

.field private I:I

.field private J:Z

.field private K:I

.field private L:I

.field private M:Z

.field private N:Landroidx/media3/exoplayer/v2;

.field private O:Ln1/u;

.field private P:Landroidx/media3/exoplayer/v$c;

.field private Q:Z

.field private R:Lv0/w$b;

.field private S:Landroidx/media3/common/b;

.field private T:Landroidx/media3/common/b;

.field private U:Landroidx/media3/common/a;

.field private V:Landroidx/media3/common/a;

.field private W:Landroid/media/AudioTrack;

.field private X:Ljava/lang/Object;

.field private Y:Landroid/view/Surface;

.field private Z:Landroid/view/SurfaceHolder;

.field private a0:Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;

.field final b:Lq1/e0;

.field private b0:Z

.field final c:Lv0/w$b;

.field private c0:Landroid/view/TextureView;

.field private final d:Ly0/g;

.field private d0:I

.field private final e:Landroid/content/Context;

.field private e0:I

.field private final f:Lv0/w;

.field private f0:Ly0/c0;

.field private final g:[Landroidx/media3/exoplayer/q2;

.field private g0:Landroidx/media3/exoplayer/o;

.field private final h:Lq1/d0;

.field private h0:Landroidx/media3/exoplayer/o;

.field private final i:Ly0/j;

.field private i0:I

.field private final j:Landroidx/media3/exoplayer/m1$f;

.field private j0:Lv0/b;

.field private final k:Landroidx/media3/exoplayer/m1;

.field private k0:F

.field private final l:Ly0/m;

.field private l0:Z

.field private final m:Ljava/util/concurrent/CopyOnWriteArraySet;

.field private m0:Lx0/b;

.field private final n:Lv0/b0$b;

.field private n0:Z

.field private final o:Ljava/util/List;

.field private o0:Z

.field private final p:Z

.field private p0:I

.field private final q:Landroidx/media3/exoplayer/source/r$a;

.field private q0:Z

.field private final r:Le1/a;

.field private r0:Z

.field private final s:Landroid/os/Looper;

.field private s0:Lv0/l;

.field private final t:Lr1/e;

.field private t0:Lv0/h0;

.field private final u:J

.field private u0:Landroidx/media3/common/b;

.field private final v:J

.field private v0:Landroidx/media3/exoplayer/m2;

.field private final w:J

.field private w0:I

.field private final x:Ly0/d;

.field private x0:I

.field private final y:Landroidx/media3/exoplayer/y0$d;

.field private y0:J

.field private final z:Landroidx/media3/exoplayer/y0$e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "media3.exoplayer"

    invoke-static {v0}, Lv0/s;->a(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/exoplayer/v$b;Lv0/w;)V
    .locals 42

    .prologue
    move-object/from16 v1, p0

    move-object/from16 v0, p1

    invoke-direct/range {p0 .. p0}, Lv0/f;-><init>()V

    new-instance v9, Ly0/g;

    invoke-direct {v9}, Ly0/g;-><init>()V

    iput-object v9, v1, Landroidx/media3/exoplayer/y0;->d:Ly0/g;

    :try_start_0
    const-string v10, "ExoPlayerImpl"

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "Init "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static/range {p0 .. p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v12

    invoke-static {v12}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v12, " ["

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v12, "AndroidXMedia3/1.4.1"

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v12, "] ["

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v12, Ly0/n0;->e:Ljava/lang/String;

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v12, "]"

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-static {v10, v11}, Ly0/n;->f(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v10, v0, Landroidx/media3/exoplayer/v$b;->a:Landroid/content/Context;

    invoke-virtual {v10}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v10

    iput-object v10, v1, Landroidx/media3/exoplayer/y0;->e:Landroid/content/Context;

    iget-object v11, v0, Landroidx/media3/exoplayer/v$b;->i:Lcom/google/common/base/Function;

    iget-object v12, v0, Landroidx/media3/exoplayer/v$b;->b:Ly0/d;

    invoke-interface {v11, v12}, Lcom/google/common/base/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Le1/a;

    iput-object v11, v1, Landroidx/media3/exoplayer/y0;->r:Le1/a;

    iget v12, v0, Landroidx/media3/exoplayer/v$b;->k:I

    iput v12, v1, Landroidx/media3/exoplayer/y0;->p0:I

    iget-object v12, v0, Landroidx/media3/exoplayer/v$b;->l:Lv0/b;

    iput-object v12, v1, Landroidx/media3/exoplayer/y0;->j0:Lv0/b;

    iget v12, v0, Landroidx/media3/exoplayer/v$b;->r:I

    iput v12, v1, Landroidx/media3/exoplayer/y0;->d0:I

    iget v12, v0, Landroidx/media3/exoplayer/v$b;->s:I

    iput v12, v1, Landroidx/media3/exoplayer/y0;->e0:I

    iget-boolean v12, v0, Landroidx/media3/exoplayer/v$b;->p:Z

    iput-boolean v12, v1, Landroidx/media3/exoplayer/y0;->l0:Z

    iget-wide v12, v0, Landroidx/media3/exoplayer/v$b;->A:J

    iput-wide v12, v1, Landroidx/media3/exoplayer/y0;->F:J

    new-instance v13, Landroidx/media3/exoplayer/y0$d;

    const/4 v12, 0x0

    invoke-direct {v13, v1, v12}, Landroidx/media3/exoplayer/y0$d;-><init>(Landroidx/media3/exoplayer/y0;Landroidx/media3/exoplayer/y0$a;)V

    iput-object v13, v1, Landroidx/media3/exoplayer/y0;->y:Landroidx/media3/exoplayer/y0$d;

    new-instance v15, Landroidx/media3/exoplayer/y0$e;

    invoke-direct {v15, v12}, Landroidx/media3/exoplayer/y0$e;-><init>(Landroidx/media3/exoplayer/y0$a;)V

    iput-object v15, v1, Landroidx/media3/exoplayer/y0;->z:Landroidx/media3/exoplayer/y0$e;

    new-instance v14, Landroid/os/Handler;

    iget-object v5, v0, Landroidx/media3/exoplayer/v$b;->j:Landroid/os/Looper;

    invoke-direct {v14, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iget-object v5, v0, Landroidx/media3/exoplayer/v$b;->d:Lcom/google/common/base/Supplier;

    invoke-interface {v5}, Lcom/google/common/base/Supplier;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/media3/exoplayer/u2;

    move-object/from16 v33, v14

    move-object v14, v5

    move-object v5, v15

    move-object/from16 v15, v33

    move-object/from16 v16, v13

    move-object/from16 v17, v13

    move-object/from16 v18, v13

    move-object/from16 v19, v13

    invoke-interface/range {v14 .. v19}, Landroidx/media3/exoplayer/u2;->a(Landroid/os/Handler;Landroidx/media3/exoplayer/video/i;Landroidx/media3/exoplayer/audio/e;Lp1/h;Ll1/b;)[Landroidx/media3/exoplayer/q2;

    move-result-object v14

    iput-object v14, v1, Landroidx/media3/exoplayer/y0;->g:[Landroidx/media3/exoplayer/q2;

    array-length v15, v14

    const/4 v6, 0x0

    if-lez v15, :cond_0

    const/4 v15, 0x1

    goto :goto_0

    :cond_0
    move v15, v6

    :goto_0
    invoke-static {v15}, Ly0/a;->g(Z)V

    iget-object v15, v0, Landroidx/media3/exoplayer/v$b;->f:Lcom/google/common/base/Supplier;

    invoke-interface {v15}, Lcom/google/common/base/Supplier;->get()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lq1/d0;

    iput-object v15, v1, Landroidx/media3/exoplayer/y0;->h:Lq1/d0;

    iget-object v7, v0, Landroidx/media3/exoplayer/v$b;->e:Lcom/google/common/base/Supplier;

    invoke-interface {v7}, Lcom/google/common/base/Supplier;->get()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroidx/media3/exoplayer/source/r$a;

    iput-object v7, v1, Landroidx/media3/exoplayer/y0;->q:Landroidx/media3/exoplayer/source/r$a;

    iget-object v7, v0, Landroidx/media3/exoplayer/v$b;->h:Lcom/google/common/base/Supplier;

    invoke-interface {v7}, Lcom/google/common/base/Supplier;->get()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lr1/e;

    iput-object v7, v1, Landroidx/media3/exoplayer/y0;->t:Lr1/e;

    iget-boolean v8, v0, Landroidx/media3/exoplayer/v$b;->t:Z

    iput-boolean v8, v1, Landroidx/media3/exoplayer/y0;->p:Z

    iget-object v8, v0, Landroidx/media3/exoplayer/v$b;->u:Landroidx/media3/exoplayer/v2;

    iput-object v8, v1, Landroidx/media3/exoplayer/y0;->N:Landroidx/media3/exoplayer/v2;

    move-object/from16 v34, v5

    iget-wide v4, v0, Landroidx/media3/exoplayer/v$b;->v:J

    iput-wide v4, v1, Landroidx/media3/exoplayer/y0;->u:J

    iget-wide v4, v0, Landroidx/media3/exoplayer/v$b;->w:J

    iput-wide v4, v1, Landroidx/media3/exoplayer/y0;->v:J

    iget-wide v4, v0, Landroidx/media3/exoplayer/v$b;->x:J

    iput-wide v4, v1, Landroidx/media3/exoplayer/y0;->w:J

    iget-boolean v4, v0, Landroidx/media3/exoplayer/v$b;->B:Z

    iput-boolean v4, v1, Landroidx/media3/exoplayer/y0;->Q:Z

    iget-object v4, v0, Landroidx/media3/exoplayer/v$b;->j:Landroid/os/Looper;

    iput-object v4, v1, Landroidx/media3/exoplayer/y0;->s:Landroid/os/Looper;

    iget-object v5, v0, Landroidx/media3/exoplayer/v$b;->b:Ly0/d;

    iput-object v5, v1, Landroidx/media3/exoplayer/y0;->x:Ly0/d;

    if-nez p2, :cond_1

    move-object v8, v1

    goto :goto_1

    :cond_1
    move-object/from16 v8, p2

    :goto_1
    iput-object v8, v1, Landroidx/media3/exoplayer/y0;->f:Lv0/w;

    iget-boolean v2, v0, Landroidx/media3/exoplayer/v$b;->F:Z

    iput-boolean v2, v1, Landroidx/media3/exoplayer/y0;->H:Z

    new-instance v3, Ly0/m;

    new-instance v12, Landroidx/media3/exoplayer/l0;

    invoke-direct {v12, v1}, Landroidx/media3/exoplayer/l0;-><init>(Landroidx/media3/exoplayer/y0;)V

    invoke-direct {v3, v4, v5, v12}, Ly0/m;-><init>(Landroid/os/Looper;Ly0/d;Ly0/m$b;)V

    iput-object v3, v1, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v3, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {v3}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    iput-object v3, v1, Landroidx/media3/exoplayer/y0;->m:Ljava/util/concurrent/CopyOnWriteArraySet;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, v1, Landroidx/media3/exoplayer/y0;->o:Ljava/util/List;

    new-instance v3, Ln1/u$a;

    invoke-direct {v3, v6}, Ln1/u$a;-><init>(I)V

    iput-object v3, v1, Landroidx/media3/exoplayer/y0;->O:Ln1/u;

    sget-object v3, Landroidx/media3/exoplayer/v$c;->b:Landroidx/media3/exoplayer/v$c;

    iput-object v3, v1, Landroidx/media3/exoplayer/y0;->P:Landroidx/media3/exoplayer/v$c;

    new-instance v3, Lq1/e0;

    array-length v12, v14

    new-array v12, v12, [Landroidx/media3/exoplayer/t2;

    array-length v6, v14

    new-array v6, v6, [Lq1/y;

    move-object/from16 v19, v13

    sget-object v13, Lv0/e0;->b:Lv0/e0;

    move-object/from16 v35, v9

    const/4 v9, 0x0

    invoke-direct {v3, v12, v6, v13, v9}, Lq1/e0;-><init>([Landroidx/media3/exoplayer/t2;[Lq1/y;Lv0/e0;Ljava/lang/Object;)V

    iput-object v3, v1, Landroidx/media3/exoplayer/y0;->b:Lq1/e0;

    new-instance v6, Lv0/b0$b;

    invoke-direct {v6}, Lv0/b0$b;-><init>()V

    iput-object v6, v1, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    new-instance v6, Lv0/w$b$a;

    invoke-direct {v6}, Lv0/w$b$a;-><init>()V

    const/16 v9, 0x14

    new-array v9, v9, [I

    fill-array-data v9, :array_0

    invoke-virtual {v6, v9}, Lv0/w$b$a;->c([I)Lv0/w$b$a;

    move-result-object v6

    invoke-virtual {v15}, Lq1/d0;->g()Z

    move-result v9

    const/16 v12, 0x1d

    invoke-virtual {v6, v12, v9}, Lv0/w$b$a;->d(IZ)Lv0/w$b$a;

    move-result-object v6

    iget-boolean v9, v0, Landroidx/media3/exoplayer/v$b;->q:Z

    const/16 v13, 0x17

    invoke-virtual {v6, v13, v9}, Lv0/w$b$a;->d(IZ)Lv0/w$b$a;

    move-result-object v6

    iget-boolean v9, v0, Landroidx/media3/exoplayer/v$b;->q:Z

    const/16 v12, 0x19

    invoke-virtual {v6, v12, v9}, Lv0/w$b$a;->d(IZ)Lv0/w$b$a;

    move-result-object v6

    iget-boolean v9, v0, Landroidx/media3/exoplayer/v$b;->q:Z

    const/16 v12, 0x21

    invoke-virtual {v6, v12, v9}, Lv0/w$b$a;->d(IZ)Lv0/w$b$a;

    move-result-object v6

    iget-boolean v9, v0, Landroidx/media3/exoplayer/v$b;->q:Z

    const/16 v12, 0x1a

    invoke-virtual {v6, v12, v9}, Lv0/w$b$a;->d(IZ)Lv0/w$b$a;

    move-result-object v6

    iget-boolean v9, v0, Landroidx/media3/exoplayer/v$b;->q:Z

    const/16 v12, 0x22

    invoke-virtual {v6, v12, v9}, Lv0/w$b$a;->d(IZ)Lv0/w$b$a;

    move-result-object v6

    invoke-virtual {v6}, Lv0/w$b$a;->e()Lv0/w$b;

    move-result-object v6

    iput-object v6, v1, Landroidx/media3/exoplayer/y0;->c:Lv0/w$b;

    new-instance v9, Lv0/w$b$a;

    invoke-direct {v9}, Lv0/w$b$a;-><init>()V

    invoke-virtual {v9, v6}, Lv0/w$b$a;->b(Lv0/w$b;)Lv0/w$b$a;

    move-result-object v6

    const/4 v9, 0x4

    invoke-virtual {v6, v9}, Lv0/w$b$a;->a(I)Lv0/w$b$a;

    move-result-object v6

    const/16 v12, 0xa

    invoke-virtual {v6, v12}, Lv0/w$b$a;->a(I)Lv0/w$b$a;

    move-result-object v6

    invoke-virtual {v6}, Lv0/w$b$a;->e()Lv0/w$b;

    move-result-object v6

    iput-object v6, v1, Landroidx/media3/exoplayer/y0;->R:Lv0/w$b;

    const/4 v6, 0x0

    invoke-interface {v5, v4, v6}, Ly0/d;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)Ly0/j;

    move-result-object v12

    iput-object v12, v1, Landroidx/media3/exoplayer/y0;->i:Ly0/j;

    new-instance v12, Landroidx/media3/exoplayer/m0;

    invoke-direct {v12, v1}, Landroidx/media3/exoplayer/m0;-><init>(Landroidx/media3/exoplayer/y0;)V

    iput-object v12, v1, Landroidx/media3/exoplayer/y0;->j:Landroidx/media3/exoplayer/m1$f;

    invoke-static {v3}, Landroidx/media3/exoplayer/m2;->k(Lq1/e0;)Landroidx/media3/exoplayer/m2;

    move-result-object v6

    iput-object v6, v1, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    invoke-interface {v11, v8, v4}, Le1/a;->U(Lv0/w;Landroid/os/Looper;)V

    sget v6, Ly0/n0;->a:I

    const/16 v8, 0x1f

    if-ge v6, v8, :cond_2

    new-instance v8, Le1/s3;

    iget-object v13, v0, Landroidx/media3/exoplayer/v$b;->G:Ljava/lang/String;

    invoke-direct {v8, v13}, Le1/s3;-><init>(Ljava/lang/String;)V

    :goto_2
    move-object/from16 v30, v8

    goto :goto_3

    :catchall_0
    move-exception v0

    goto/16 :goto_a

    :cond_2
    iget-boolean v8, v0, Landroidx/media3/exoplayer/v$b;->C:Z

    iget-object v13, v0, Landroidx/media3/exoplayer/v$b;->G:Ljava/lang/String;

    invoke-static {v10, v1, v8, v13}, Landroidx/media3/exoplayer/y0$c;->a(Landroid/content/Context;Landroidx/media3/exoplayer/y0;ZLjava/lang/String;)Le1/s3;

    move-result-object v8

    goto :goto_2

    :goto_3
    new-instance v8, Landroidx/media3/exoplayer/m1;

    iget-object v13, v0, Landroidx/media3/exoplayer/v$b;->g:Lcom/google/common/base/Supplier;

    invoke-interface {v13}, Lcom/google/common/base/Supplier;->get()Ljava/lang/Object;

    move-result-object v13

    move-object/from16 v17, v13

    check-cast v17, Landroidx/media3/exoplayer/p1;

    iget v13, v1, Landroidx/media3/exoplayer/y0;->I:I

    iget-boolean v9, v1, Landroidx/media3/exoplayer/y0;->J:Z

    move/from16 v36, v2

    iget-object v2, v1, Landroidx/media3/exoplayer/y0;->N:Landroidx/media3/exoplayer/v2;

    move-object/from16 v37, v10

    iget-object v10, v0, Landroidx/media3/exoplayer/v$b;->y:Landroidx/media3/exoplayer/o1;

    move-object/from16 v28, v5

    move/from16 v38, v6

    iget-wide v5, v0, Landroidx/media3/exoplayer/v$b;->z:J

    move-object/from16 v39, v4

    iget-boolean v4, v1, Landroidx/media3/exoplayer/y0;->Q:Z

    move/from16 v25, v4

    iget-boolean v4, v0, Landroidx/media3/exoplayer/v$b;->H:Z

    move/from16 v26, v4

    iget-object v4, v0, Landroidx/media3/exoplayer/v$b;->D:Landroid/os/Looper;

    iget-object v0, v1, Landroidx/media3/exoplayer/y0;->P:Landroidx/media3/exoplayer/v$c;

    move-object/from16 v29, v12

    move-object v12, v8

    move/from16 v18, v13

    move-object/from16 v40, v19

    move-object v13, v14

    move-object v14, v15

    move-object/from16 v41, v15

    move-object v15, v3

    move-object/from16 v16, v17

    move-object/from16 v17, v7

    move/from16 v19, v9

    move-object/from16 v20, v11

    move-object/from16 v21, v2

    move-object/from16 v22, v10

    move-wide/from16 v23, v5

    move-object/from16 v27, v39

    move-object/from16 v31, v4

    move-object/from16 v32, v0

    invoke-direct/range {v12 .. v32}, Landroidx/media3/exoplayer/m1;-><init>([Landroidx/media3/exoplayer/q2;Lq1/d0;Lq1/e0;Landroidx/media3/exoplayer/p1;Lr1/e;IZLe1/a;Landroidx/media3/exoplayer/v2;Landroidx/media3/exoplayer/o1;JZZLandroid/os/Looper;Ly0/d;Landroidx/media3/exoplayer/m1$f;Le1/s3;Landroid/os/Looper;Landroidx/media3/exoplayer/v$c;)V

    iput-object v8, v1, Landroidx/media3/exoplayer/y0;->k:Landroidx/media3/exoplayer/m1;

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, v1, Landroidx/media3/exoplayer/y0;->k0:F

    const/4 v0, 0x0

    iput v0, v1, Landroidx/media3/exoplayer/y0;->I:I

    sget-object v0, Landroidx/media3/common/b;->H:Landroidx/media3/common/b;

    iput-object v0, v1, Landroidx/media3/exoplayer/y0;->S:Landroidx/media3/common/b;

    iput-object v0, v1, Landroidx/media3/exoplayer/y0;->T:Landroidx/media3/common/b;

    iput-object v0, v1, Landroidx/media3/exoplayer/y0;->u0:Landroidx/media3/common/b;

    const/4 v0, -0x1

    iput v0, v1, Landroidx/media3/exoplayer/y0;->w0:I

    move/from16 v0, v38

    const/16 v2, 0x15

    if-ge v0, v2, :cond_3

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Landroidx/media3/exoplayer/y0;->X0(I)I

    move-result v3

    iput v3, v1, Landroidx/media3/exoplayer/y0;->i0:I

    goto :goto_4

    :cond_3
    const/4 v2, 0x0

    invoke-static/range {v37 .. v37}, Ly0/n0;->I(Landroid/content/Context;)I

    move-result v3

    iput v3, v1, Landroidx/media3/exoplayer/y0;->i0:I

    :goto_4
    sget-object v3, Lx0/b;->c:Lx0/b;

    iput-object v3, v1, Landroidx/media3/exoplayer/y0;->m0:Lx0/b;

    const/4 v3, 0x1

    iput-boolean v3, v1, Landroidx/media3/exoplayer/y0;->n0:Z

    invoke-virtual {v1, v11}, Landroidx/media3/exoplayer/y0;->w(Lv0/w$d;)V

    new-instance v3, Landroid/os/Handler;

    move-object/from16 v4, v39

    invoke-direct {v3, v4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-interface {v7, v3, v11}, Lr1/e;->e(Landroid/os/Handler;Lr1/e$a;)V

    move-object/from16 v3, v40

    invoke-virtual {v1, v3}, Landroidx/media3/exoplayer/y0;->D0(Landroidx/media3/exoplayer/v$a;)V

    move-object/from16 v5, p1

    iget-wide v6, v5, Landroidx/media3/exoplayer/v$b;->c:J

    const-wide/16 v9, 0x0

    cmp-long v9, v6, v9

    if-lez v9, :cond_4

    invoke-virtual {v8, v6, v7}, Landroidx/media3/exoplayer/m1;->z(J)V

    :cond_4
    new-instance v6, Landroidx/media3/exoplayer/b;

    iget-object v7, v5, Landroidx/media3/exoplayer/v$b;->a:Landroid/content/Context;

    move-object/from16 v8, v33

    invoke-direct {v6, v7, v8, v3}, Landroidx/media3/exoplayer/b;-><init>(Landroid/content/Context;Landroid/os/Handler;Landroidx/media3/exoplayer/b$b;)V

    iput-object v6, v1, Landroidx/media3/exoplayer/y0;->A:Landroidx/media3/exoplayer/b;

    iget-boolean v7, v5, Landroidx/media3/exoplayer/v$b;->o:Z

    invoke-virtual {v6, v7}, Landroidx/media3/exoplayer/b;->b(Z)V

    new-instance v6, Landroidx/media3/exoplayer/m;

    iget-object v7, v5, Landroidx/media3/exoplayer/v$b;->a:Landroid/content/Context;

    invoke-direct {v6, v7, v8, v3}, Landroidx/media3/exoplayer/m;-><init>(Landroid/content/Context;Landroid/os/Handler;Landroidx/media3/exoplayer/m$b;)V

    iput-object v6, v1, Landroidx/media3/exoplayer/y0;->B:Landroidx/media3/exoplayer/m;

    iget-boolean v7, v5, Landroidx/media3/exoplayer/v$b;->m:Z

    if-eqz v7, :cond_5

    iget-object v12, v1, Landroidx/media3/exoplayer/y0;->j0:Lv0/b;

    goto :goto_5

    :cond_5
    const/4 v12, 0x0

    :goto_5
    invoke-virtual {v6, v12}, Landroidx/media3/exoplayer/m;->m(Lv0/b;)V

    if-eqz v36, :cond_6

    const/16 v6, 0x17

    if-lt v0, v6, :cond_6

    const-string v0, "audio"

    move-object/from16 v6, v37

    invoke-virtual {v6, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioManager;

    iput-object v0, v1, Landroidx/media3/exoplayer/y0;->G:Landroid/media/AudioManager;

    new-instance v6, Landroidx/media3/exoplayer/y0$g;

    const/4 v7, 0x0

    invoke-direct {v6, v1, v7}, Landroidx/media3/exoplayer/y0$g;-><init>(Landroidx/media3/exoplayer/y0;Landroidx/media3/exoplayer/y0$a;)V

    new-instance v9, Landroid/os/Handler;

    invoke-direct {v9, v4}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-static {v0, v6, v9}, Landroidx/media3/exoplayer/y0$b;->b(Landroid/media/AudioManager;Landroid/media/AudioDeviceCallback;Landroid/os/Handler;)V

    goto :goto_6

    :cond_6
    const/4 v7, 0x0

    :goto_6
    iget-boolean v0, v5, Landroidx/media3/exoplayer/v$b;->q:Z

    if-eqz v0, :cond_7

    new-instance v0, Landroidx/media3/exoplayer/y2;

    iget-object v4, v5, Landroidx/media3/exoplayer/v$b;->a:Landroid/content/Context;

    invoke-direct {v0, v4, v8, v3}, Landroidx/media3/exoplayer/y2;-><init>(Landroid/content/Context;Landroid/os/Handler;Landroidx/media3/exoplayer/y2$b;)V

    iput-object v0, v1, Landroidx/media3/exoplayer/y0;->C:Landroidx/media3/exoplayer/y2;

    iget-object v3, v1, Landroidx/media3/exoplayer/y0;->j0:Lv0/b;

    iget v3, v3, Lv0/b;->c:I

    invoke-static {v3}, Ly0/n0;->i0(I)I

    move-result v3

    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/y2;->h(I)V

    goto :goto_7

    :cond_7
    iput-object v7, v1, Landroidx/media3/exoplayer/y0;->C:Landroidx/media3/exoplayer/y2;

    :goto_7
    new-instance v0, Landroidx/media3/exoplayer/a3;

    iget-object v3, v5, Landroidx/media3/exoplayer/v$b;->a:Landroid/content/Context;

    invoke-direct {v0, v3}, Landroidx/media3/exoplayer/a3;-><init>(Landroid/content/Context;)V

    iput-object v0, v1, Landroidx/media3/exoplayer/y0;->D:Landroidx/media3/exoplayer/a3;

    iget v3, v5, Landroidx/media3/exoplayer/v$b;->n:I

    if-eqz v3, :cond_8

    const/4 v3, 0x1

    goto :goto_8

    :cond_8
    move v3, v2

    :goto_8
    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/a3;->a(Z)V

    new-instance v0, Landroidx/media3/exoplayer/b3;

    iget-object v3, v5, Landroidx/media3/exoplayer/v$b;->a:Landroid/content/Context;

    invoke-direct {v0, v3}, Landroidx/media3/exoplayer/b3;-><init>(Landroid/content/Context;)V

    iput-object v0, v1, Landroidx/media3/exoplayer/y0;->E:Landroidx/media3/exoplayer/b3;

    iget v3, v5, Landroidx/media3/exoplayer/v$b;->n:I

    const/4 v4, 0x2

    if-ne v3, v4, :cond_9

    const/4 v6, 0x1

    goto :goto_9

    :cond_9
    move v6, v2

    :goto_9
    invoke-virtual {v0, v6}, Landroidx/media3/exoplayer/b3;->a(Z)V

    iget-object v0, v1, Landroidx/media3/exoplayer/y0;->C:Landroidx/media3/exoplayer/y2;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->I0(Landroidx/media3/exoplayer/y2;)Lv0/l;

    move-result-object v0

    iput-object v0, v1, Landroidx/media3/exoplayer/y0;->s0:Lv0/l;

    sget-object v0, Lv0/h0;->e:Lv0/h0;

    iput-object v0, v1, Landroidx/media3/exoplayer/y0;->t0:Lv0/h0;

    sget-object v0, Ly0/c0;->c:Ly0/c0;

    iput-object v0, v1, Landroidx/media3/exoplayer/y0;->f0:Ly0/c0;

    iget-object v0, v1, Landroidx/media3/exoplayer/y0;->j0:Lv0/b;

    move-object/from16 v15, v41

    invoke-virtual {v15, v0}, Lq1/d0;->k(Lv0/b;)V

    iget v0, v1, Landroidx/media3/exoplayer/y0;->i0:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v2, 0xa

    const/4 v3, 0x1

    invoke-direct {v1, v3, v2, v0}, Landroidx/media3/exoplayer/y0;->A1(IILjava/lang/Object;)V

    iget v0, v1, Landroidx/media3/exoplayer/y0;->i0:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v4, 0x2

    invoke-direct {v1, v4, v2, v0}, Landroidx/media3/exoplayer/y0;->A1(IILjava/lang/Object;)V

    iget-object v0, v1, Landroidx/media3/exoplayer/y0;->j0:Lv0/b;

    const/4 v2, 0x3

    invoke-direct {v1, v3, v2, v0}, Landroidx/media3/exoplayer/y0;->A1(IILjava/lang/Object;)V

    iget v0, v1, Landroidx/media3/exoplayer/y0;->d0:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v2, 0x4

    invoke-direct {v1, v4, v2, v0}, Landroidx/media3/exoplayer/y0;->A1(IILjava/lang/Object;)V

    iget v0, v1, Landroidx/media3/exoplayer/y0;->e0:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/4 v2, 0x5

    invoke-direct {v1, v4, v2, v0}, Landroidx/media3/exoplayer/y0;->A1(IILjava/lang/Object;)V

    iget-boolean v0, v1, Landroidx/media3/exoplayer/y0;->l0:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const/16 v2, 0x9

    const/4 v3, 0x1

    invoke-direct {v1, v3, v2, v0}, Landroidx/media3/exoplayer/y0;->A1(IILjava/lang/Object;)V

    const/4 v0, 0x7

    move-object/from16 v2, v34

    invoke-direct {v1, v4, v0, v2}, Landroidx/media3/exoplayer/y0;->A1(IILjava/lang/Object;)V

    const/4 v0, 0x6

    const/16 v3, 0x8

    invoke-direct {v1, v0, v3, v2}, Landroidx/media3/exoplayer/y0;->A1(IILjava/lang/Object;)V

    iget v0, v1, Landroidx/media3/exoplayer/y0;->p0:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v2, 0x10

    invoke-direct {v1, v2, v0}, Landroidx/media3/exoplayer/y0;->B1(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual/range {v35 .. v35}, Ly0/g;->e()Z

    return-void

    :goto_a
    iget-object v2, v1, Landroidx/media3/exoplayer/y0;->d:Ly0/g;

    invoke-virtual {v2}, Ly0/g;->e()Z

    throw v0

    :array_0
    .array-data 4
        0x1
        0x2
        0x3
        0xd
        0xe
        0xf
        0x10
        0x11
        0x12
        0x13
        0x1f
        0x14
        0x1e
        0x15
        0x23
        0x16
        0x18
        0x1b
        0x1c
        0x20
    .end array-data
.end method

.method static synthetic A0(Landroidx/media3/exoplayer/y0;)Ly0/m;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    return-object p0
.end method

.method private A1(IILjava/lang/Object;)V
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->g:[Landroidx/media3/exoplayer/q2;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    aget-object v3, v0, v2

    const/4 v4, -0x1

    if-eq p1, v4, :cond_0

    invoke-interface {v3}, Landroidx/media3/exoplayer/q2;->c()I

    move-result v4

    if-ne v4, p1, :cond_1

    :cond_0
    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/y0;->K0(Landroidx/media3/exoplayer/n2$b;)Landroidx/media3/exoplayer/n2;

    move-result-object v3

    invoke-virtual {v3, p2}, Landroidx/media3/exoplayer/n2;->n(I)Landroidx/media3/exoplayer/n2;

    move-result-object v3

    invoke-virtual {v3, p3}, Landroidx/media3/exoplayer/n2;->m(Ljava/lang/Object;)Landroidx/media3/exoplayer/n2;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/exoplayer/n2;->l()Landroidx/media3/exoplayer/n2;

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method static synthetic B0(Landroidx/media3/exoplayer/y0;)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/y0;->X:Ljava/lang/Object;

    return-object p0
.end method

.method private B1(ILjava/lang/Object;)V
    .locals 1

    const/4 v0, -0x1

    invoke-direct {p0, v0, p1, p2}, Landroidx/media3/exoplayer/y0;->A1(IILjava/lang/Object;)V

    return-void
.end method

.method public static synthetic C(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0;->p1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V

    return-void
.end method

.method private C1()V
    .locals 3

    iget v0, p0, Landroidx/media3/exoplayer/y0;->k0:F

    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->B:Landroidx/media3/exoplayer/m;

    invoke-virtual {v1}, Landroidx/media3/exoplayer/m;->g()F

    move-result v1

    mul-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x2

    invoke-direct {p0, v1, v2, v0}, Landroidx/media3/exoplayer/y0;->A1(IILjava/lang/Object;)V

    return-void
.end method

.method public static synthetic D(Landroidx/media3/exoplayer/y0;Lv0/w$d;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/y0;->f1(Lv0/w$d;)V

    return-void
.end method

.method public static synthetic E(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0;->t1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V

    return-void
.end method

.method private E0(ILjava/util/List;)Ljava/util/List;
    .locals 7

    .prologue
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_0

    new-instance v2, Landroidx/media3/exoplayer/l2$c;

    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/exoplayer/source/r;

    iget-boolean v4, p0, Landroidx/media3/exoplayer/y0;->p:Z

    invoke-direct {v2, v3, v4}, Landroidx/media3/exoplayer/l2$c;-><init>(Landroidx/media3/exoplayer/source/r;Z)V

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v3, p0, Landroidx/media3/exoplayer/y0;->o:Ljava/util/List;

    add-int v4, v1, p1

    new-instance v5, Landroidx/media3/exoplayer/y0$f;

    iget-object v6, v2, Landroidx/media3/exoplayer/l2$c;->b:Ljava/lang/Object;

    iget-object v2, v2, Landroidx/media3/exoplayer/l2$c;->a:Landroidx/media3/exoplayer/source/p;

    invoke-direct {v5, v6, v2}, Landroidx/media3/exoplayer/y0$f;-><init>(Ljava/lang/Object;Landroidx/media3/exoplayer/source/p;)V

    invoke-interface {v3, v4, v5}, Ljava/util/List;->add(ILjava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    iget-object p2, p0, Landroidx/media3/exoplayer/y0;->O:Ln1/u;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface {p2, p1, v1}, Ln1/u;->g(II)Ln1/u;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->O:Ln1/u;

    return-object v0
.end method

.method public static synthetic F(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0;->r1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V

    return-void
.end method

.method private F0()Landroidx/media3/common/b;
    .locals 3

    .prologue
    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->j()Lv0/b0;

    move-result-object v0

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->u0:Landroidx/media3/common/b;

    return-object v0

    :cond_0
    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->t()I

    move-result v1

    iget-object v2, p0, Lv0/f;->a:Lv0/b0$c;

    invoke-virtual {v0, v1, v2}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v0

    iget-object v0, v0, Lv0/b0$c;->c:Lv0/r;

    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->u0:Landroidx/media3/common/b;

    invoke-virtual {v1}, Landroidx/media3/common/b;->a()Landroidx/media3/common/b$b;

    move-result-object v1

    iget-object v0, v0, Lv0/r;->e:Landroidx/media3/common/b;

    invoke-virtual {v1, v0}, Landroidx/media3/common/b$b;->K(Landroidx/media3/common/b;)Landroidx/media3/common/b$b;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/b$b;->I()Landroidx/media3/common/b;

    move-result-object v0

    return-object v0
.end method

.method private F1(Ljava/util/List;IJZ)V
    .locals 16

    .prologue
    move-object/from16 v9, p0

    move/from16 v0, p2

    iget-object v1, v9, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    invoke-direct {v9, v1}, Landroidx/media3/exoplayer/y0;->P0(Landroidx/media3/exoplayer/m2;)I

    move-result v1

    invoke-virtual/range {p0 .. p0}, Landroidx/media3/exoplayer/y0;->getCurrentPosition()J

    move-result-wide v2

    iget v4, v9, Landroidx/media3/exoplayer/y0;->K:I

    const/4 v5, 0x1

    add-int/2addr v4, v5

    iput v4, v9, Landroidx/media3/exoplayer/y0;->K:I

    iget-object v4, v9, Landroidx/media3/exoplayer/y0;->o:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v4

    const/4 v6, 0x0

    if-nez v4, :cond_0

    iget-object v4, v9, Landroidx/media3/exoplayer/y0;->o:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    invoke-direct {v9, v6, v4}, Landroidx/media3/exoplayer/y0;->y1(II)V

    :cond_0
    move-object/from16 v4, p1

    invoke-direct {v9, v6, v4}, Landroidx/media3/exoplayer/y0;->E0(ILjava/util/List;)Ljava/util/List;

    move-result-object v11

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/y0;->J0()Lv0/b0;

    move-result-object v4

    invoke-virtual {v4}, Lv0/b0;->q()Z

    move-result v7

    if-nez v7, :cond_1

    invoke-virtual {v4}, Lv0/b0;->p()I

    move-result v7

    if-ge v0, v7, :cond_2

    :cond_1
    move-wide/from16 v7, p3

    goto :goto_0

    :cond_2
    new-instance v1, Landroidx/media3/common/IllegalSeekPositionException;

    move-wide/from16 v7, p3

    invoke-direct {v1, v4, v0, v7, v8}, Landroidx/media3/common/IllegalSeekPositionException;-><init>(Lv0/b0;IJ)V

    throw v1

    :goto_0
    const/4 v10, -0x1

    if-eqz p5, :cond_3

    iget-boolean v0, v9, Landroidx/media3/exoplayer/y0;->J:Z

    invoke-virtual {v4, v0}, Lv0/b0;->a(Z)I

    move-result v0

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    move v12, v0

    goto :goto_1

    :cond_3
    if-ne v0, v10, :cond_4

    move v12, v1

    move-wide v1, v2

    goto :goto_1

    :cond_4
    move v12, v0

    move-wide v1, v7

    :goto_1
    iget-object v0, v9, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    invoke-direct {v9, v4, v12, v1, v2}, Landroidx/media3/exoplayer/y0;->v1(Lv0/b0;IJ)Landroid/util/Pair;

    move-result-object v3

    invoke-direct {v9, v0, v4, v3}, Landroidx/media3/exoplayer/y0;->u1(Landroidx/media3/exoplayer/m2;Lv0/b0;Landroid/util/Pair;)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iget v3, v0, Landroidx/media3/exoplayer/m2;->e:I

    if-eq v12, v10, :cond_7

    if-eq v3, v5, :cond_7

    invoke-virtual {v4}, Lv0/b0;->q()Z

    move-result v3

    if-nez v3, :cond_6

    invoke-virtual {v4}, Lv0/b0;->p()I

    move-result v3

    if-lt v12, v3, :cond_5

    goto :goto_2

    :cond_5
    const/4 v3, 0x2

    goto :goto_3

    :cond_6
    :goto_2
    const/4 v3, 0x4

    :cond_7
    :goto_3
    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/m2;->h(I)Landroidx/media3/exoplayer/m2;

    move-result-object v3

    iget-object v10, v9, Landroidx/media3/exoplayer/y0;->k:Landroidx/media3/exoplayer/m1;

    invoke-static {v1, v2}, Ly0/n0;->G0(J)J

    move-result-wide v13

    iget-object v15, v9, Landroidx/media3/exoplayer/y0;->O:Ln1/u;

    invoke-virtual/range {v10 .. v15}, Landroidx/media3/exoplayer/m1;->U0(Ljava/util/List;IJLn1/u;)V

    iget-object v0, v9, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v0, v0, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v1, v3, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v1, v1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    iget-object v0, v9, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v0

    if-nez v0, :cond_8

    goto :goto_4

    :cond_8
    move v5, v6

    :goto_4
    invoke-direct {v9, v3}, Landroidx/media3/exoplayer/y0;->O0(Landroidx/media3/exoplayer/m2;)J

    move-result-wide v6

    const/4 v8, -0x1

    const/4 v10, 0x0

    const/4 v2, 0x0

    const/4 v4, 0x4

    move-object/from16 v0, p0

    move-object v1, v3

    move v3, v5

    move-wide v5, v6

    move v7, v8

    move v8, v10

    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/y0;->L1(Landroidx/media3/exoplayer/m2;IZIJIZ)V

    return-void
.end method

.method public static synthetic G(ILv0/w$e;Lv0/w$e;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Landroidx/media3/exoplayer/y0;->h1(ILv0/w$e;Lv0/w$e;Lv0/w$d;)V

    return-void
.end method

.method private G1(Landroid/graphics/SurfaceTexture;)V
    .locals 1

    new-instance v0, Landroid/view/Surface;

    invoke-direct {v0, p1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/y0;->H1(Ljava/lang/Object;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/y0;->Y:Landroid/view/Surface;

    return-void
.end method

.method public static synthetic H(Landroidx/media3/exoplayer/y0;Lv0/w$d;Lv0/o;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/y0;->a1(Lv0/w$d;Lv0/o;)V

    return-void
.end method

.method private H0(ZI)I
    .locals 1

    .prologue
    if-nez p2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    iget-boolean p2, p0, Landroidx/media3/exoplayer/y0;->H:Z

    if-eqz p2, :cond_2

    const/4 p2, 0x3

    if-eqz p1, :cond_1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->W0()Z

    move-result v0

    if-nez v0, :cond_1

    return p2

    :cond_1
    if-nez p1, :cond_2

    iget-object p1, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget p1, p1, Landroidx/media3/exoplayer/m2;->n:I

    if-ne p1, p2, :cond_2

    return p2

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method private H1(Ljava/lang/Object;)V
    .locals 9

    .prologue
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->g:[Landroidx/media3/exoplayer/q2;

    array-length v2, v1

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    const/4 v5, 0x1

    if-ge v4, v2, :cond_1

    aget-object v6, v1, v4

    invoke-interface {v6}, Landroidx/media3/exoplayer/q2;->c()I

    move-result v7

    const/4 v8, 0x2

    if-ne v7, v8, :cond_0

    invoke-direct {p0, v6}, Landroidx/media3/exoplayer/y0;->K0(Landroidx/media3/exoplayer/n2$b;)Landroidx/media3/exoplayer/n2;

    move-result-object v6

    invoke-virtual {v6, v5}, Landroidx/media3/exoplayer/n2;->n(I)Landroidx/media3/exoplayer/n2;

    move-result-object v5

    invoke-virtual {v5, p1}, Landroidx/media3/exoplayer/n2;->m(Ljava/lang/Object;)Landroidx/media3/exoplayer/n2;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/media3/exoplayer/n2;->l()Landroidx/media3/exoplayer/n2;

    move-result-object v5

    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->X:Ljava/lang/Object;

    if-eqz v1, :cond_3

    if-eq v1, p1, :cond_3

    :try_start_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/n2;

    iget-wide v6, p0, Landroidx/media3/exoplayer/y0;->F:J

    invoke-virtual {v1, v6, v7}, Landroidx/media3/exoplayer/n2;->a(J)Z
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move v3, v5

    goto :goto_2

    :catch_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_2
    :goto_2
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->X:Ljava/lang/Object;

    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->Y:Landroid/view/Surface;

    if-ne v0, v1, :cond_3

    invoke-virtual {v1}, Landroid/view/Surface;->release()V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/media3/exoplayer/y0;->Y:Landroid/view/Surface;

    :cond_3
    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->X:Ljava/lang/Object;

    if-eqz v3, :cond_4

    new-instance p1, Landroidx/media3/exoplayer/ExoTimeoutException;

    const/4 v0, 0x3

    invoke-direct {p1, v0}, Landroidx/media3/exoplayer/ExoTimeoutException;-><init>(I)V

    const/16 v0, 0x3eb

    invoke-static {p1, v0}, Landroidx/media3/exoplayer/ExoPlaybackException;->e(Ljava/lang/RuntimeException;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/y0;->I1(Landroidx/media3/exoplayer/ExoPlaybackException;)V

    :cond_4
    return-void
.end method

.method public static synthetic I(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0;->k1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V

    return-void
.end method

.method private static I0(Landroidx/media3/exoplayer/y2;)Lv0/l;
    .locals 3

    .prologue
    new-instance v0, Lv0/l$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lv0/l$b;-><init>(I)V

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y2;->d()I

    move-result v2

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    invoke-virtual {v0, v2}, Lv0/l$b;->g(I)Lv0/l$b;

    move-result-object v0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y2;->c()I

    move-result v1

    :cond_1
    invoke-virtual {v0, v1}, Lv0/l$b;->f(I)Lv0/l$b;

    move-result-object p0

    invoke-virtual {p0}, Lv0/l$b;->e()Lv0/l;

    move-result-object p0

    return-object p0
.end method

.method private I1(Landroidx/media3/exoplayer/ExoPlaybackException;)V
    .locals 11

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v1, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/m2;->c(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iget-wide v1, v0, Landroidx/media3/exoplayer/m2;->s:J

    iput-wide v1, v0, Landroidx/media3/exoplayer/m2;->q:J

    const-wide/16 v1, 0x0

    iput-wide v1, v0, Landroidx/media3/exoplayer/m2;->r:J

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/m2;->h(I)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    if-eqz p1, :cond_0

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/m2;->f(Landroidx/media3/exoplayer/ExoPlaybackException;)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    :cond_0
    move-object v3, v0

    iget p1, p0, Landroidx/media3/exoplayer/y0;->K:I

    add-int/2addr p1, v1

    iput p1, p0, Landroidx/media3/exoplayer/y0;->K:I

    iget-object p1, p0, Landroidx/media3/exoplayer/y0;->k:Landroidx/media3/exoplayer/m1;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/m1;->m1()V

    const/4 v9, -0x1

    const/4 v10, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x5

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    move-object v2, p0

    invoke-direct/range {v2 .. v10}, Landroidx/media3/exoplayer/y0;->L1(Landroidx/media3/exoplayer/m2;IZIJIZ)V

    return-void
.end method

.method public static synthetic J(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0;->j1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V

    return-void
.end method

.method private J0()Lv0/b0;
    .locals 3

    new-instance v0, Landroidx/media3/exoplayer/o2;

    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->o:Ljava/util/List;

    iget-object v2, p0, Landroidx/media3/exoplayer/y0;->O:Ln1/u;

    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/o2;-><init>(Ljava/util/Collection;Ln1/u;)V

    return-object v0
.end method

.method private J1()V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->R:Lv0/w$b;

    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->f:Lv0/w;

    iget-object v2, p0, Landroidx/media3/exoplayer/y0;->c:Lv0/w$b;

    invoke-static {v1, v2}, Ly0/n0;->M(Lv0/w;Lv0/w$b;)Lv0/w$b;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/exoplayer/y0;->R:Lv0/w$b;

    invoke-virtual {v1, v0}, Lv0/w$b;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/p0;

    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/p0;-><init>(Landroidx/media3/exoplayer/y0;)V

    const/16 v2, 0xd

    invoke-virtual {v0, v2, v1}, Ly0/m;->i(ILy0/m$a;)V

    :cond_0
    return-void
.end method

.method public static synthetic K(FLv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0;->e1(FLv0/w$d;)V

    return-void
.end method

.method private K0(Landroidx/media3/exoplayer/n2$b;)Landroidx/media3/exoplayer/n2;
    .locals 9

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/y0;->P0(Landroidx/media3/exoplayer/m2;)I

    move-result v0

    new-instance v8, Landroidx/media3/exoplayer/n2;

    iget-object v2, p0, Landroidx/media3/exoplayer/y0;->k:Landroidx/media3/exoplayer/m1;

    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v4, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    :cond_0
    move v5, v0

    iget-object v6, p0, Landroidx/media3/exoplayer/y0;->x:Ly0/d;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/m1;->G()Landroid/os/Looper;

    move-result-object v7

    move-object v1, v8

    move-object v3, p1

    invoke-direct/range {v1 .. v7}, Landroidx/media3/exoplayer/n2;-><init>(Landroidx/media3/exoplayer/n2$a;Landroidx/media3/exoplayer/n2$b;Lv0/b0;ILy0/d;Landroid/os/Looper;)V

    return-object v8
.end method

.method private K1(ZII)V
    .locals 2

    .prologue
    if-eqz p1, :cond_0

    const/4 p1, -0x1

    if-eq p2, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/y0;->H0(ZI)I

    move-result p2

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-boolean v1, v0, Landroidx/media3/exoplayer/m2;->l:Z

    if-ne v1, p1, :cond_1

    iget v1, v0, Landroidx/media3/exoplayer/m2;->n:I

    if-ne v1, p2, :cond_1

    iget v0, v0, Landroidx/media3/exoplayer/m2;->m:I

    if-ne v0, p3, :cond_1

    return-void

    :cond_1
    invoke-direct {p0, p1, p3, p2}, Landroidx/media3/exoplayer/y0;->M1(ZII)V

    return-void
.end method

.method public static synthetic L(IILv0/w$d;)V
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/media3/exoplayer/y0;->Z0(IILv0/w$d;)V

    return-void
.end method

.method private L0(Landroidx/media3/exoplayer/m2;Landroidx/media3/exoplayer/m2;ZIZZ)Landroid/util/Pair;
    .locals 6

    .prologue
    iget-object v0, p2, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v1, p1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v1}, Lv0/b0;->q()Z

    move-result v2

    const/4 v3, -0x1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance p1, Landroid/util/Pair;

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {p1, p2, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :cond_0
    invoke-virtual {v1}, Lv0/b0;->q()Z

    move-result v2

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v4

    const/4 v5, 0x3

    if-eq v2, v4, :cond_1

    new-instance p1, Landroid/util/Pair;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-direct {p1, p2, p3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :cond_1
    iget-object v2, p2, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v2, v2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v4, p0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {v0, v2, v4}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v2

    iget v2, v2, Lv0/b0$b;->c:I

    iget-object v4, p0, Lv0/f;->a:Lv0/b0$c;

    invoke-virtual {v0, v2, v4}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v0

    iget-object v0, v0, Lv0/b0$c;->a:Ljava/lang/Object;

    iget-object v2, p1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v2, v2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v4, p0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {v1, v2, v4}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v2

    iget v2, v2, Lv0/b0$b;->c:I

    iget-object v4, p0, Lv0/f;->a:Lv0/b0$c;

    invoke-virtual {v1, v2, v4}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v1

    iget-object v1, v1, Lv0/b0$c;->a:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-nez v0, :cond_5

    if-eqz p3, :cond_2

    if-nez p4, :cond_2

    move v5, v2

    goto :goto_0

    :cond_2
    if-eqz p3, :cond_3

    if-ne p4, v2, :cond_3

    move v5, v1

    goto :goto_0

    :cond_3
    if-eqz p5, :cond_4

    :goto_0
    new-instance p1, Landroid/util/Pair;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-direct {p1, p2, p3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :cond_5
    if-eqz p3, :cond_6

    if-nez p4, :cond_6

    iget-object p2, p2, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-wide v4, p2, Landroidx/media3/exoplayer/source/r$b;->d:J

    iget-object p1, p1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-wide p1, p1, Landroidx/media3/exoplayer/source/r$b;->d:J

    cmp-long p1, v4, p1

    if-gez p1, :cond_6

    new-instance p1, Landroid/util/Pair;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 p3, 0x0

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-direct {p1, p2, p3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :cond_6
    if-eqz p3, :cond_7

    if-ne p4, v2, :cond_7

    if-eqz p6, :cond_7

    new-instance p1, Landroid/util/Pair;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-direct {p1, p2, p3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :cond_7
    new-instance p1, Landroid/util/Pair;

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {p1, p2, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1
.end method

.method private L1(Landroidx/media3/exoplayer/m2;IZIJIZ)V
    .locals 16

    .prologue
    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move/from16 v9, p4

    iget-object v10, v7, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iput-object v8, v7, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v0, v10, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v1, v8, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0, v1}, Lv0/b0;->equals(Ljava/lang/Object;)Z

    move-result v11

    xor-int/lit8 v5, v11, 0x1

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object v2, v10

    move/from16 v3, p3

    move/from16 v4, p4

    move/from16 v6, p8

    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/y0;->L0(Landroidx/media3/exoplayer/m2;Landroidx/media3/exoplayer/m2;ZIZZ)Landroid/util/Pair;

    move-result-object v0

    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iget-object v3, v8, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v3}, Lv0/b0;->q()Z

    move-result v3

    if-nez v3, :cond_0

    iget-object v2, v8, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v3, v8, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v3, v3, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v4, v7, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {v2, v3, v4}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v2

    iget v2, v2, Lv0/b0$b;->c:I

    iget-object v3, v8, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v4, v7, Lv0/f;->a:Lv0/b0$c;

    invoke-virtual {v3, v2, v4}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v2

    iget-object v2, v2, Lv0/b0$c;->c:Lv0/r;

    :cond_0
    sget-object v3, Landroidx/media3/common/b;->H:Landroidx/media3/common/b;

    iput-object v3, v7, Landroidx/media3/exoplayer/y0;->u0:Landroidx/media3/common/b;

    :cond_1
    if-nez v1, :cond_2

    iget-object v3, v10, Landroidx/media3/exoplayer/m2;->j:Ljava/util/List;

    iget-object v4, v8, Landroidx/media3/exoplayer/m2;->j:Ljava/util/List;

    invoke-interface {v3, v4}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_3

    :cond_2
    iget-object v3, v7, Landroidx/media3/exoplayer/y0;->u0:Landroidx/media3/common/b;

    invoke-virtual {v3}, Landroidx/media3/common/b;->a()Landroidx/media3/common/b$b;

    move-result-object v3

    iget-object v4, v8, Landroidx/media3/exoplayer/m2;->j:Ljava/util/List;

    invoke-virtual {v3, v4}, Landroidx/media3/common/b$b;->M(Ljava/util/List;)Landroidx/media3/common/b$b;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/common/b$b;->I()Landroidx/media3/common/b;

    move-result-object v3

    iput-object v3, v7, Landroidx/media3/exoplayer/y0;->u0:Landroidx/media3/common/b;

    :cond_3
    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/y0;->F0()Landroidx/media3/common/b;

    move-result-object v3

    iget-object v4, v7, Landroidx/media3/exoplayer/y0;->S:Landroidx/media3/common/b;

    invoke-virtual {v3, v4}, Landroidx/media3/common/b;->equals(Ljava/lang/Object;)Z

    move-result v4

    iput-object v3, v7, Landroidx/media3/exoplayer/y0;->S:Landroidx/media3/common/b;

    iget-boolean v3, v10, Landroidx/media3/exoplayer/m2;->l:Z

    iget-boolean v5, v8, Landroidx/media3/exoplayer/m2;->l:Z

    const/4 v6, 0x0

    const/4 v12, 0x1

    if-eq v3, v5, :cond_4

    move v3, v12

    goto :goto_0

    :cond_4
    move v3, v6

    :goto_0
    iget v5, v10, Landroidx/media3/exoplayer/m2;->e:I

    iget v13, v8, Landroidx/media3/exoplayer/m2;->e:I

    if-eq v5, v13, :cond_5

    move v5, v12

    goto :goto_1

    :cond_5
    move v5, v6

    :goto_1
    if-nez v5, :cond_6

    if-eqz v3, :cond_7

    :cond_6
    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/y0;->O1()V

    :cond_7
    iget-boolean v13, v10, Landroidx/media3/exoplayer/m2;->g:Z

    iget-boolean v14, v8, Landroidx/media3/exoplayer/m2;->g:Z

    if-eq v13, v14, :cond_8

    move v13, v12

    goto :goto_2

    :cond_8
    move v13, v6

    :goto_2
    if-eqz v13, :cond_9

    invoke-direct {v7, v14}, Landroidx/media3/exoplayer/y0;->N1(Z)V

    :cond_9
    if-nez v11, :cond_a

    iget-object v11, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v14, Landroidx/media3/exoplayer/d0;

    move/from16 v15, p2

    invoke-direct {v14, v8, v15}, Landroidx/media3/exoplayer/d0;-><init>(Landroidx/media3/exoplayer/m2;I)V

    invoke-virtual {v11, v6, v14}, Ly0/m;->i(ILy0/m$a;)V

    :cond_a
    if-eqz p3, :cond_b

    move/from16 v6, p7

    invoke-direct {v7, v9, v10, v6}, Landroidx/media3/exoplayer/y0;->T0(ILandroidx/media3/exoplayer/m2;I)Lv0/w$e;

    move-result-object v6

    move-wide/from16 v14, p5

    invoke-direct {v7, v14, v15}, Landroidx/media3/exoplayer/y0;->S0(J)Lv0/w$e;

    move-result-object v11

    iget-object v14, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v15, Landroidx/media3/exoplayer/t0;

    invoke-direct {v15, v9, v6, v11}, Landroidx/media3/exoplayer/t0;-><init>(ILv0/w$e;Lv0/w$e;)V

    const/16 v6, 0xb

    invoke-virtual {v14, v6, v15}, Ly0/m;->i(ILy0/m$a;)V

    :cond_b
    if-eqz v1, :cond_c

    iget-object v1, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v6, Landroidx/media3/exoplayer/u0;

    invoke-direct {v6, v2, v0}, Landroidx/media3/exoplayer/u0;-><init>(Lv0/r;I)V

    invoke-virtual {v1, v12, v6}, Ly0/m;->i(ILy0/m$a;)V

    :cond_c
    iget-object v0, v10, Landroidx/media3/exoplayer/m2;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    iget-object v1, v8, Landroidx/media3/exoplayer/m2;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    if-eq v0, v1, :cond_d

    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/v0;

    invoke-direct {v1, v8}, Landroidx/media3/exoplayer/v0;-><init>(Landroidx/media3/exoplayer/m2;)V

    const/16 v2, 0xa

    invoke-virtual {v0, v2, v1}, Ly0/m;->i(ILy0/m$a;)V

    iget-object v0, v8, Landroidx/media3/exoplayer/m2;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    if-eqz v0, :cond_d

    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/w0;

    invoke-direct {v1, v8}, Landroidx/media3/exoplayer/w0;-><init>(Landroidx/media3/exoplayer/m2;)V

    invoke-virtual {v0, v2, v1}, Ly0/m;->i(ILy0/m$a;)V

    :cond_d
    iget-object v0, v10, Landroidx/media3/exoplayer/m2;->i:Lq1/e0;

    iget-object v1, v8, Landroidx/media3/exoplayer/m2;->i:Lq1/e0;

    if-eq v0, v1, :cond_e

    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->h:Lq1/d0;

    iget-object v1, v1, Lq1/e0;->e:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Lq1/d0;->h(Ljava/lang/Object;)V

    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/x0;

    invoke-direct {v1, v8}, Landroidx/media3/exoplayer/x0;-><init>(Landroidx/media3/exoplayer/m2;)V

    const/4 v2, 0x2

    invoke-virtual {v0, v2, v1}, Ly0/m;->i(ILy0/m$a;)V

    :cond_e
    if-nez v4, :cond_f

    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->S:Landroidx/media3/common/b;

    iget-object v1, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v2, Landroidx/media3/exoplayer/e0;

    invoke-direct {v2, v0}, Landroidx/media3/exoplayer/e0;-><init>(Landroidx/media3/common/b;)V

    const/16 v0, 0xe

    invoke-virtual {v1, v0, v2}, Ly0/m;->i(ILy0/m$a;)V

    :cond_f
    if-eqz v13, :cond_10

    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/f0;

    invoke-direct {v1, v8}, Landroidx/media3/exoplayer/f0;-><init>(Landroidx/media3/exoplayer/m2;)V

    const/4 v2, 0x3

    invoke-virtual {v0, v2, v1}, Ly0/m;->i(ILy0/m$a;)V

    :cond_10
    if-nez v5, :cond_11

    if-eqz v3, :cond_12

    :cond_11
    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/g0;

    invoke-direct {v1, v8}, Landroidx/media3/exoplayer/g0;-><init>(Landroidx/media3/exoplayer/m2;)V

    const/4 v2, -0x1

    invoke-virtual {v0, v2, v1}, Ly0/m;->i(ILy0/m$a;)V

    :cond_12
    if-eqz v5, :cond_13

    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/h0;

    invoke-direct {v1, v8}, Landroidx/media3/exoplayer/h0;-><init>(Landroidx/media3/exoplayer/m2;)V

    const/4 v2, 0x4

    invoke-virtual {v0, v2, v1}, Ly0/m;->i(ILy0/m$a;)V

    :cond_13
    if-nez v3, :cond_14

    iget v0, v10, Landroidx/media3/exoplayer/m2;->m:I

    iget v1, v8, Landroidx/media3/exoplayer/m2;->m:I

    if-eq v0, v1, :cond_15

    :cond_14
    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/o0;

    invoke-direct {v1, v8}, Landroidx/media3/exoplayer/o0;-><init>(Landroidx/media3/exoplayer/m2;)V

    const/4 v2, 0x5

    invoke-virtual {v0, v2, v1}, Ly0/m;->i(ILy0/m$a;)V

    :cond_15
    iget v0, v10, Landroidx/media3/exoplayer/m2;->n:I

    iget v1, v8, Landroidx/media3/exoplayer/m2;->n:I

    if-eq v0, v1, :cond_16

    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/q0;

    invoke-direct {v1, v8}, Landroidx/media3/exoplayer/q0;-><init>(Landroidx/media3/exoplayer/m2;)V

    const/4 v2, 0x6

    invoke-virtual {v0, v2, v1}, Ly0/m;->i(ILy0/m$a;)V

    :cond_16
    invoke-virtual {v10}, Landroidx/media3/exoplayer/m2;->n()Z

    move-result v0

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/exoplayer/m2;->n()Z

    move-result v1

    if-eq v0, v1, :cond_17

    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/r0;

    invoke-direct {v1, v8}, Landroidx/media3/exoplayer/r0;-><init>(Landroidx/media3/exoplayer/m2;)V

    const/4 v2, 0x7

    invoke-virtual {v0, v2, v1}, Ly0/m;->i(ILy0/m$a;)V

    :cond_17
    iget-object v0, v10, Landroidx/media3/exoplayer/m2;->o:Lv0/v;

    iget-object v1, v8, Landroidx/media3/exoplayer/m2;->o:Lv0/v;

    invoke-virtual {v0, v1}, Lv0/v;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_18

    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/s0;

    invoke-direct {v1, v8}, Landroidx/media3/exoplayer/s0;-><init>(Landroidx/media3/exoplayer/m2;)V

    const/16 v2, 0xc

    invoke-virtual {v0, v2, v1}, Ly0/m;->i(ILy0/m$a;)V

    :cond_18
    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/y0;->J1()V

    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    invoke-virtual {v0}, Ly0/m;->f()V

    iget-boolean v0, v10, Landroidx/media3/exoplayer/m2;->p:Z

    iget-boolean v1, v8, Landroidx/media3/exoplayer/m2;->p:Z

    if-eq v0, v1, :cond_19

    iget-object v0, v7, Landroidx/media3/exoplayer/y0;->m:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_19

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/v$a;

    iget-boolean v2, v8, Landroidx/media3/exoplayer/m2;->p:Z

    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/v$a;->C(Z)V

    goto :goto_3

    :cond_19
    return-void
.end method

.method public static synthetic M(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0;->q1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V

    return-void
.end method

.method private M1(ZII)V
    .locals 10

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/y0;->K:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Landroidx/media3/exoplayer/y0;->K:I

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-boolean v1, v0, Landroidx/media3/exoplayer/m2;->p:Z

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Landroidx/media3/exoplayer/m2;->a()Landroidx/media3/exoplayer/m2;

    move-result-object v0

    :cond_0
    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/m2;->e(ZII)Landroidx/media3/exoplayer/m2;

    move-result-object v2

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->k:Landroidx/media3/exoplayer/m1;

    invoke-virtual {v0, p1, p2, p3}, Landroidx/media3/exoplayer/m1;->X0(ZII)V

    const/4 v8, -0x1

    const/4 v9, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x5

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    move-object v1, p0

    invoke-direct/range {v1 .. v9}, Landroidx/media3/exoplayer/y0;->L1(Landroidx/media3/exoplayer/m2;IZIJIZ)V

    return-void
.end method

.method public static synthetic N(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0;->n1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V

    return-void
.end method

.method private N0(Landroidx/media3/exoplayer/m2;)J
    .locals 4

    .prologue
    iget-object v0, p1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v1, p1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v1, v1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v2, p0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {v0, v1, v2}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget-wide v0, p1, Landroidx/media3/exoplayer/m2;->c:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iget-object v0, p1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/y0;->P0(Landroidx/media3/exoplayer/m2;)I

    move-result p1

    iget-object v1, p0, Lv0/f;->a:Lv0/b0$c;

    invoke-virtual {v0, p1, v1}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object p1

    invoke-virtual {p1}, Lv0/b0$c;->b()J

    move-result-wide v0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {v0}, Lv0/b0$b;->m()J

    move-result-wide v0

    iget-wide v2, p1, Landroidx/media3/exoplayer/m2;->c:J

    invoke-static {v2, v3}, Ly0/n0;->j1(J)J

    move-result-wide v2

    add-long/2addr v0, v2

    :goto_0
    return-wide v0

    :cond_1
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/y0;->O0(Landroidx/media3/exoplayer/m2;)J

    move-result-wide v0

    invoke-static {v0, v1}, Ly0/n0;->j1(J)J

    move-result-wide v0

    return-wide v0
.end method

.method private N1(Z)V
    .locals 0

    return-void
.end method

.method public static synthetic O(Lv0/r;ILv0/w$d;)V
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/media3/exoplayer/y0;->i1(Lv0/r;ILv0/w$d;)V

    return-void
.end method

.method private O0(Landroidx/media3/exoplayer/m2;)J
    .locals 3

    .prologue
    iget-object v0, p1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-wide v0, p0, Landroidx/media3/exoplayer/y0;->y0:J

    invoke-static {v0, v1}, Ly0/n0;->G0(J)J

    move-result-wide v0

    return-wide v0

    :cond_0
    iget-boolean v0, p1, Landroidx/media3/exoplayer/m2;->p:Z

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroidx/media3/exoplayer/m2;->m()J

    move-result-wide v0

    goto :goto_0

    :cond_1
    iget-wide v0, p1, Landroidx/media3/exoplayer/m2;->s:J

    :goto_0
    iget-object v2, p1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v2

    if-eqz v2, :cond_2

    return-wide v0

    :cond_2
    iget-object v2, p1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object p1, p1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-direct {p0, v2, p1, v0, v1}, Landroidx/media3/exoplayer/y0;->x1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;J)J

    move-result-wide v0

    return-wide v0
.end method

.method private O1()V
    .locals 5

    .prologue
    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->s()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_3

    const/4 v3, 0x2

    if-eq v0, v3, :cond_1

    const/4 v3, 0x3

    if-eq v0, v3, :cond_1

    const/4 v1, 0x4

    if-ne v0, v1, :cond_0

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->Y0()Z

    move-result v0

    iget-object v3, p0, Landroidx/media3/exoplayer/y0;->D:Landroidx/media3/exoplayer/a3;

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->l()Z

    move-result v4

    if-eqz v4, :cond_2

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    move v1, v2

    :goto_0
    invoke-virtual {v3, v1}, Landroidx/media3/exoplayer/a3;->b(Z)V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->E:Landroidx/media3/exoplayer/b3;

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->l()Z

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/b3;->b(Z)V

    goto :goto_2

    :cond_3
    :goto_1
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->D:Landroidx/media3/exoplayer/a3;

    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/a3;->b(Z)V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->E:Landroidx/media3/exoplayer/b3;

    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/b3;->b(Z)V

    :goto_2
    return-void
.end method

.method public static synthetic P(Landroidx/media3/common/b;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0;->m1(Landroidx/media3/common/b;Lv0/w$d;)V

    return-void
.end method

.method private P0(Landroidx/media3/exoplayer/m2;)I
    .locals 2

    .prologue
    iget-object v0, p1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v0

    if-eqz v0, :cond_0

    iget p1, p0, Landroidx/media3/exoplayer/y0;->w0:I

    return p1

    :cond_0
    iget-object v0, p1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object p1, p1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object p1, p1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {v0, p1, v1}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object p1

    iget p1, p1, Lv0/b0$b;->c:I

    return p1
.end method

.method private P1()V
    .locals 5

    .prologue
    const/4 v0, 0x1

    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->d:Ly0/g;

    invoke-virtual {v1}, Ly0/g;->b()V

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->M0()Landroid/os/Looper;

    move-result-object v2

    invoke-virtual {v2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v2

    if-eq v1, v2, :cond_2

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->M0()Landroid/os/Looper;

    move-result-object v2

    invoke-virtual {v2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x2

    new-array v3, v3, [Ljava/lang/Object;

    const/4 v4, 0x0

    aput-object v1, v3, v4

    aput-object v2, v3, v0

    const-string v1, "Player is accessed on the wrong thread.\nCurrent thread: \'%s\'\nExpected thread: \'%s\'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread"

    invoke-static {v1, v3}, Ly0/n0;->F(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, p0, Landroidx/media3/exoplayer/y0;->n0:Z

    if-nez v2, :cond_1

    iget-boolean v2, p0, Landroidx/media3/exoplayer/y0;->o0:Z

    if-eqz v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-direct {v2}, Ljava/lang/IllegalStateException;-><init>()V

    :goto_0
    const-string v3, "ExoPlayerImpl"

    invoke-static {v3, v1, v2}, Ly0/n;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-boolean v0, p0, Landroidx/media3/exoplayer/y0;->o0:Z

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    :goto_1
    return-void
.end method

.method public static synthetic Q(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0;->s1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V

    return-void
.end method

.method private static Q0(I)I
    .locals 1

    .prologue
    const/4 v0, -0x1

    if-ne p0, v0, :cond_0

    const/4 p0, 0x2

    goto :goto_0

    :cond_0
    const/4 p0, 0x1

    :goto_0
    return p0
.end method

.method public static synthetic R(Landroidx/media3/exoplayer/y0;Landroidx/media3/exoplayer/m1$e;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/y0;->b1(Landroidx/media3/exoplayer/m1$e;)V

    return-void
.end method

.method public static synthetic S(Landroidx/media3/exoplayer/m2;ILv0/w$d;)V
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/media3/exoplayer/y0;->g1(Landroidx/media3/exoplayer/m2;ILv0/w$d;)V

    return-void
.end method

.method private S0(J)Lv0/w$e;
    .locals 13

    .prologue
    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->t()I

    move-result v2

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v1, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v1, v1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v3, p0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {v0, v1, v3}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0, v1}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v0

    iget-object v3, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v3, v3, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v4, p0, Lv0/f;->a:Lv0/b0$c;

    invoke-virtual {v3, v2, v4}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v3

    iget-object v3, v3, Lv0/b0$c;->a:Ljava/lang/Object;

    iget-object v4, p0, Lv0/f;->a:Lv0/b0$c;

    iget-object v4, v4, Lv0/b0$c;->c:Lv0/r;

    move v5, v0

    move-object v12, v4

    move-object v4, v1

    move-object v1, v3

    move-object v3, v12

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    const/4 v1, -0x1

    move-object v3, v0

    move-object v4, v3

    move v5, v1

    move-object v1, v4

    :goto_0
    invoke-static {p1, p2}, Ly0/n0;->j1(J)J

    move-result-wide v6

    new-instance p1, Lv0/w$e;

    iget-object p2, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object p2, p2, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p2, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    invoke-static {p2}, Landroidx/media3/exoplayer/y0;->U0(Landroidx/media3/exoplayer/m2;)J

    move-result-wide v8

    invoke-static {v8, v9}, Ly0/n0;->j1(J)J

    move-result-wide v8

    goto :goto_1

    :cond_1
    move-wide v8, v6

    :goto_1
    iget-object p2, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object p2, p2, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget v10, p2, Landroidx/media3/exoplayer/source/r$b;->b:I

    iget v11, p2, Landroidx/media3/exoplayer/source/r$b;->c:I

    move-object v0, p1

    invoke-direct/range {v0 .. v11}, Lv0/w$e;-><init>(Ljava/lang/Object;ILv0/r;Ljava/lang/Object;IJJII)V

    return-object p1
.end method

.method public static synthetic T(Landroidx/media3/exoplayer/y0;Landroidx/media3/exoplayer/m1$e;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/y0;->c1(Landroidx/media3/exoplayer/m1$e;)V

    return-void
.end method

.method private T0(ILandroidx/media3/exoplayer/m2;I)Lv0/w$e;
    .locals 18

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p2

    new-instance v2, Lv0/b0$b;

    invoke-direct {v2}, Lv0/b0$b;-><init>()V

    iget-object v3, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v3}, Lv0/b0;->q()Z

    move-result v3

    const/4 v4, -0x1

    if-nez v3, :cond_0

    iget-object v3, v1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v3, v3, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v5, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v5, v3, v2}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget v5, v2, Lv0/b0$b;->c:I

    iget-object v6, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v6, v3}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v6

    iget-object v7, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v8, v0, Lv0/f;->a:Lv0/b0$c;

    invoke-virtual {v7, v5, v8}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v7

    iget-object v7, v7, Lv0/b0$c;->a:Ljava/lang/Object;

    iget-object v8, v0, Lv0/f;->a:Lv0/b0$c;

    iget-object v8, v8, Lv0/b0$c;->c:Lv0/r;

    move-object v9, v3

    move v10, v6

    move-object v6, v7

    move v7, v5

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    move/from16 v7, p3

    move-object v6, v3

    move-object v8, v6

    move-object v9, v8

    move v10, v4

    :goto_0
    if-nez p1, :cond_3

    iget-object v3, v1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v3

    if-eqz v3, :cond_1

    iget-object v3, v1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget v4, v3, Landroidx/media3/exoplayer/source/r$b;->b:I

    iget v3, v3, Landroidx/media3/exoplayer/source/r$b;->c:I

    invoke-virtual {v2, v4, v3}, Lv0/b0$b;->b(II)J

    move-result-wide v2

    invoke-static/range {p2 .. p2}, Landroidx/media3/exoplayer/y0;->U0(Landroidx/media3/exoplayer/m2;)J

    move-result-wide v4

    goto :goto_2

    :cond_1
    iget-object v3, v1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget v3, v3, Landroidx/media3/exoplayer/source/r$b;->e:I

    if-eq v3, v4, :cond_2

    iget-object v2, v0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    invoke-static {v2}, Landroidx/media3/exoplayer/y0;->U0(Landroidx/media3/exoplayer/m2;)J

    move-result-wide v2

    :goto_1
    move-wide v4, v2

    goto :goto_2

    :cond_2
    iget-wide v3, v2, Lv0/b0$b;->e:J

    iget-wide v11, v2, Lv0/b0$b;->d:J

    add-long v2, v3, v11

    goto :goto_1

    :cond_3
    iget-object v3, v1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v3

    if-eqz v3, :cond_4

    iget-wide v2, v1, Landroidx/media3/exoplayer/m2;->s:J

    invoke-static/range {p2 .. p2}, Landroidx/media3/exoplayer/y0;->U0(Landroidx/media3/exoplayer/m2;)J

    move-result-wide v4

    goto :goto_2

    :cond_4
    iget-wide v2, v2, Lv0/b0$b;->e:J

    iget-wide v4, v1, Landroidx/media3/exoplayer/m2;->s:J

    add-long/2addr v2, v4

    goto :goto_1

    :goto_2
    new-instance v17, Lv0/w$e;

    invoke-static {v2, v3}, Ly0/n0;->j1(J)J

    move-result-wide v11

    invoke-static {v4, v5}, Ly0/n0;->j1(J)J

    move-result-wide v13

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget v15, v1, Landroidx/media3/exoplayer/source/r$b;->b:I

    iget v1, v1, Landroidx/media3/exoplayer/source/r$b;->c:I

    move-object/from16 v5, v17

    move/from16 v16, v1

    invoke-direct/range {v5 .. v16}, Lv0/w$e;-><init>(Ljava/lang/Object;ILv0/r;Ljava/lang/Object;IJJII)V

    return-object v17
.end method

.method public static synthetic U(Lv0/w$d;)V
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/y0;->d1(Lv0/w$d;)V

    return-void
.end method

.method private static U0(Landroidx/media3/exoplayer/m2;)J
    .locals 6

    .prologue
    new-instance v0, Lv0/b0$c;

    invoke-direct {v0}, Lv0/b0$c;-><init>()V

    new-instance v1, Lv0/b0$b;

    invoke-direct {v1}, Lv0/b0$b;-><init>()V

    iget-object v2, p0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v3, p0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v3, v3, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {v2, v3, v1}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget-wide v2, p0, Landroidx/media3/exoplayer/m2;->c:J

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v2, v4

    if-nez v2, :cond_0

    iget-object p0, p0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget v1, v1, Lv0/b0$b;->c:I

    invoke-virtual {p0, v1, v0}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object p0

    invoke-virtual {p0}, Lv0/b0$c;->c()J

    move-result-wide v0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lv0/b0$b;->n()J

    move-result-wide v0

    iget-wide v2, p0, Landroidx/media3/exoplayer/m2;->c:J

    add-long/2addr v0, v2

    :goto_0
    return-wide v0
.end method

.method public static synthetic V(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0;->o1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V

    return-void
.end method

.method private V0(Landroidx/media3/exoplayer/m1$e;)V
    .locals 11

    .prologue
    iget v1, p0, Landroidx/media3/exoplayer/y0;->K:I

    iget v2, p1, Landroidx/media3/exoplayer/m1$e;->c:I

    sub-int/2addr v1, v2

    iput v1, p0, Landroidx/media3/exoplayer/y0;->K:I

    iget-boolean v2, p1, Landroidx/media3/exoplayer/m1$e;->d:Z

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    iget v2, p1, Landroidx/media3/exoplayer/m1$e;->e:I

    iput v2, p0, Landroidx/media3/exoplayer/y0;->L:I

    iput-boolean v3, p0, Landroidx/media3/exoplayer/y0;->M:Z

    :cond_0
    if-nez v1, :cond_a

    iget-object v1, p1, Landroidx/media3/exoplayer/m1$e;->b:Landroidx/media3/exoplayer/m2;

    iget-object v1, v1, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v2, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v2, v2, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v2}, Lv0/b0;->q()Z

    move-result v2

    const/4 v4, 0x0

    if-nez v2, :cond_1

    invoke-virtual {v1}, Lv0/b0;->q()Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, -0x1

    iput v2, p0, Landroidx/media3/exoplayer/y0;->w0:I

    const-wide/16 v5, 0x0

    iput-wide v5, p0, Landroidx/media3/exoplayer/y0;->y0:J

    iput v4, p0, Landroidx/media3/exoplayer/y0;->x0:I

    :cond_1
    invoke-virtual {v1}, Lv0/b0;->q()Z

    move-result v2

    if-nez v2, :cond_3

    move-object v2, v1

    check-cast v2, Landroidx/media3/exoplayer/o2;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/o2;->F()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v5

    iget-object v6, p0, Landroidx/media3/exoplayer/y0;->o:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    if-ne v5, v6, :cond_2

    move v5, v3

    goto :goto_0

    :cond_2
    move v5, v4

    :goto_0
    invoke-static {v5}, Ly0/a;->g(Z)V

    move v5, v4

    :goto_1
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v6

    if-ge v5, v6, :cond_3

    iget-object v6, p0, Landroidx/media3/exoplayer/y0;->o:Ljava/util/List;

    invoke-interface {v6, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/media3/exoplayer/y0$f;

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lv0/b0;

    invoke-virtual {v6, v7}, Landroidx/media3/exoplayer/y0$f;->b(Lv0/b0;)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_3
    iget-boolean v2, p0, Landroidx/media3/exoplayer/y0;->M:Z

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    if-eqz v2, :cond_8

    iget-object v2, p1, Landroidx/media3/exoplayer/m1$e;->b:Landroidx/media3/exoplayer/m2;

    iget-object v2, v2, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v7, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v7, v7, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v2, v7}, Landroidx/media3/exoplayer/source/r$b;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    iget-object v2, p1, Landroidx/media3/exoplayer/m1$e;->b:Landroidx/media3/exoplayer/m2;

    iget-wide v7, v2, Landroidx/media3/exoplayer/m2;->d:J

    iget-object v2, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-wide v9, v2, Landroidx/media3/exoplayer/m2;->s:J

    cmp-long v2, v7, v9

    if-eqz v2, :cond_4

    goto :goto_2

    :cond_4
    move v3, v4

    :cond_5
    :goto_2
    if-eqz v3, :cond_9

    invoke-virtual {v1}, Lv0/b0;->q()Z

    move-result v2

    if-nez v2, :cond_7

    iget-object v2, p1, Landroidx/media3/exoplayer/m1$e;->b:Landroidx/media3/exoplayer/m2;

    iget-object v2, v2, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v2

    if-eqz v2, :cond_6

    goto :goto_3

    :cond_6
    iget-object v2, p1, Landroidx/media3/exoplayer/m1$e;->b:Landroidx/media3/exoplayer/m2;

    iget-object v5, v2, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-wide v6, v2, Landroidx/media3/exoplayer/m2;->d:J

    invoke-direct {p0, v1, v5, v6, v7}, Landroidx/media3/exoplayer/y0;->x1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;J)J

    move-result-wide v1

    goto :goto_4

    :cond_7
    :goto_3
    iget-object v1, p1, Landroidx/media3/exoplayer/m1$e;->b:Landroidx/media3/exoplayer/m2;

    iget-wide v1, v1, Landroidx/media3/exoplayer/m2;->d:J

    :goto_4
    move-wide v5, v1

    goto :goto_5

    :cond_8
    move v3, v4

    :cond_9
    :goto_5
    iput-boolean v4, p0, Landroidx/media3/exoplayer/y0;->M:Z

    iget-object v1, p1, Landroidx/media3/exoplayer/m1$e;->b:Landroidx/media3/exoplayer/m2;

    iget v4, p0, Landroidx/media3/exoplayer/y0;->L:I

    const/4 v7, -0x1

    const/4 v8, 0x0

    const/4 v2, 0x1

    move-object v0, p0

    invoke-direct/range {v0 .. v8}, Landroidx/media3/exoplayer/y0;->L1(Landroidx/media3/exoplayer/m2;IZIJIZ)V

    :cond_a
    return-void
.end method

.method public static synthetic W(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0;->l1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V

    return-void
.end method

.method private W0()Z
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->G:Landroid/media/AudioManager;

    if-eqz v0, :cond_1

    sget v1, Ly0/n0;->a:I

    const/16 v2, 0x17

    if-ge v1, v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->e:Landroid/content/Context;

    const/4 v2, 0x2

    invoke-virtual {v0, v2}, Landroid/media/AudioManager;->getDevices(I)[Landroid/media/AudioDeviceInfo;

    move-result-object v0

    invoke-static {v1, v0}, Landroidx/media3/exoplayer/y0$b;->a(Landroid/content/Context;[Landroid/media/AudioDeviceInfo;)Z

    move-result v0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method static synthetic X(Landroidx/media3/exoplayer/y0;Landroidx/media3/exoplayer/o;)Landroidx/media3/exoplayer/o;
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->h0:Landroidx/media3/exoplayer/o;

    return-object p1
.end method

.method private X0(I)I
    .locals 9

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->W:Landroid/media/AudioTrack;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/media/AudioTrack;->getAudioSessionId()I

    move-result v0

    if-eq v0, p1, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->W:Landroid/media/AudioTrack;

    invoke-virtual {v0}, Landroid/media/AudioTrack;->release()V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/media3/exoplayer/y0;->W:Landroid/media/AudioTrack;

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->W:Landroid/media/AudioTrack;

    if-nez v0, :cond_1

    new-instance v0, Landroid/media/AudioTrack;

    const/4 v2, 0x3

    const/4 v7, 0x0

    const/16 v3, 0xfa0

    const/4 v4, 0x4

    const/4 v5, 0x2

    const/4 v6, 0x2

    move-object v1, v0

    move v8, p1

    invoke-direct/range {v1 .. v8}, Landroid/media/AudioTrack;-><init>(IIIIIII)V

    iput-object v0, p0, Landroidx/media3/exoplayer/y0;->W:Landroid/media/AudioTrack;

    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/y0;->W:Landroid/media/AudioTrack;

    invoke-virtual {p1}, Landroid/media/AudioTrack;->getAudioSessionId()I

    move-result p1

    return p1
.end method

.method static synthetic Y(Landroidx/media3/exoplayer/y0;Landroidx/media3/common/a;)Landroidx/media3/common/a;
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->V:Landroidx/media3/common/a;

    return-object p1
.end method

.method static synthetic Z(Landroidx/media3/exoplayer/y0;)Z
    .locals 0

    iget-boolean p0, p0, Landroidx/media3/exoplayer/y0;->l0:Z

    return p0
.end method

.method private static synthetic Z0(IILv0/w$d;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Lv0/w$d;->onSurfaceSizeChanged(II)V

    return-void
.end method

.method static synthetic a0(Landroidx/media3/exoplayer/y0;Z)Z
    .locals 0

    iput-boolean p1, p0, Landroidx/media3/exoplayer/y0;->l0:Z

    return p1
.end method

.method private synthetic a1(Lv0/w$d;Lv0/o;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->f:Lv0/w;

    new-instance v1, Lv0/w$c;

    invoke-direct {v1, p2}, Lv0/w$c;-><init>(Lv0/o;)V

    invoke-interface {p1, v0, v1}, Lv0/w$d;->H(Lv0/w;Lv0/w$c;)V

    return-void
.end method

.method static synthetic b0(Landroidx/media3/exoplayer/y0;Lx0/b;)Lx0/b;
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->m0:Lx0/b;

    return-object p1
.end method

.method private synthetic b1(Landroidx/media3/exoplayer/m1$e;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/y0;->V0(Landroidx/media3/exoplayer/m1$e;)V

    return-void
.end method

.method static synthetic c0(Landroidx/media3/exoplayer/y0;)Landroidx/media3/common/b;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/y0;->u0:Landroidx/media3/common/b;

    return-object p0
.end method

.method private synthetic c1(Landroidx/media3/exoplayer/m1$e;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->i:Ly0/j;

    new-instance v1, Landroidx/media3/exoplayer/n0;

    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/n0;-><init>(Landroidx/media3/exoplayer/y0;Landroidx/media3/exoplayer/m1$e;)V

    invoke-interface {v0, v1}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    return-void
.end method

.method static synthetic d0(Landroidx/media3/exoplayer/y0;Landroidx/media3/common/b;)Landroidx/media3/common/b;
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->u0:Landroidx/media3/common/b;

    return-object p1
.end method

.method private static synthetic d1(Lv0/w$d;)V
    .locals 2

    new-instance v0, Landroidx/media3/exoplayer/ExoTimeoutException;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Landroidx/media3/exoplayer/ExoTimeoutException;-><init>(I)V

    const/16 v1, 0x3eb

    invoke-static {v0, v1}, Landroidx/media3/exoplayer/ExoPlaybackException;->e(Ljava/lang/RuntimeException;I)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    invoke-interface {p0, v0}, Lv0/w$d;->onPlayerError(Landroidx/media3/common/PlaybackException;)V

    return-void
.end method

.method static synthetic e0(Landroidx/media3/exoplayer/y0;)Landroidx/media3/common/b;
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->F0()Landroidx/media3/common/b;

    move-result-object p0

    return-object p0
.end method

.method private static synthetic e1(FLv0/w$d;)V
    .locals 0

    invoke-interface {p1, p0}, Lv0/w$d;->onVolumeChanged(F)V

    return-void
.end method

.method static synthetic f0(Landroidx/media3/exoplayer/y0;)Landroidx/media3/common/b;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/y0;->S:Landroidx/media3/common/b;

    return-object p0
.end method

.method private synthetic f1(Lv0/w$d;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->R:Lv0/w$b;

    invoke-interface {p1, v0}, Lv0/w$d;->Z(Lv0/w$b;)V

    return-void
.end method

.method static synthetic g0(Landroidx/media3/exoplayer/y0;Landroidx/media3/common/b;)Landroidx/media3/common/b;
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->S:Landroidx/media3/common/b;

    return-object p1
.end method

.method private static synthetic g1(Landroidx/media3/exoplayer/m2;ILv0/w$d;)V
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-interface {p2, p0, p1}, Lv0/w$d;->I(Lv0/b0;I)V

    return-void
.end method

.method static synthetic h0(Landroidx/media3/exoplayer/y0;)Z
    .locals 0

    iget-boolean p0, p0, Landroidx/media3/exoplayer/y0;->b0:Z

    return p0
.end method

.method private static synthetic h1(ILv0/w$e;Lv0/w$e;Lv0/w$d;)V
    .locals 0

    invoke-interface {p3, p0}, Lv0/w$d;->P(I)V

    invoke-interface {p3, p1, p2, p0}, Lv0/w$d;->X(Lv0/w$e;Lv0/w$e;I)V

    return-void
.end method

.method static synthetic i0(Landroidx/media3/exoplayer/y0;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/y0;->H1(Ljava/lang/Object;)V

    return-void
.end method

.method private static synthetic i1(Lv0/r;ILv0/w$d;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Lv0/w$d;->Y(Lv0/r;I)V

    return-void
.end method

.method static synthetic j0(Landroidx/media3/exoplayer/y0;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroidx/media3/exoplayer/y0;->w1(II)V

    return-void
.end method

.method private static synthetic j1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/m2;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    invoke-interface {p1, p0}, Lv0/w$d;->V(Landroidx/media3/common/PlaybackException;)V

    return-void
.end method

.method static synthetic k0(Landroidx/media3/exoplayer/y0;Landroid/graphics/SurfaceTexture;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/y0;->G1(Landroid/graphics/SurfaceTexture;)V

    return-void
.end method

.method private static synthetic k1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/m2;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    invoke-interface {p1, p0}, Lv0/w$d;->onPlayerError(Landroidx/media3/common/PlaybackException;)V

    return-void
.end method

.method static synthetic l0(Landroidx/media3/exoplayer/y0;)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->C1()V

    return-void
.end method

.method private static synthetic l1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/m2;->i:Lq1/e0;

    iget-object p0, p0, Lq1/e0;->d:Lv0/e0;

    invoke-interface {p1, p0}, Lv0/w$d;->D(Lv0/e0;)V

    return-void
.end method

.method static synthetic m0(I)I
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/y0;->Q0(I)I

    move-result p0

    return p0
.end method

.method private static synthetic m1(Landroidx/media3/common/b;Lv0/w$d;)V
    .locals 0

    invoke-interface {p1, p0}, Lv0/w$d;->F(Landroidx/media3/common/b;)V

    return-void
.end method

.method static synthetic n0(Landroidx/media3/exoplayer/y0;ZII)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/y0;->K1(ZII)V

    return-void
.end method

.method private static synthetic n1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/m2;->g:Z

    invoke-interface {p1, v0}, Lv0/w$d;->x(Z)V

    iget-boolean p0, p0, Landroidx/media3/exoplayer/m2;->g:Z

    invoke-interface {p1, p0}, Lv0/w$d;->onIsLoadingChanged(Z)V

    return-void
.end method

.method static synthetic o0(Landroidx/media3/exoplayer/y0;)Landroidx/media3/exoplayer/y2;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/y0;->C:Landroidx/media3/exoplayer/y2;

    return-object p0
.end method

.method private static synthetic o1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/m2;->l:Z

    iget p0, p0, Landroidx/media3/exoplayer/m2;->e:I

    invoke-interface {p1, v0, p0}, Lv0/w$d;->onPlayerStateChanged(ZI)V

    return-void
.end method

.method static synthetic p0(Landroidx/media3/exoplayer/y2;)Lv0/l;
    .locals 0

    invoke-static {p0}, Landroidx/media3/exoplayer/y0;->I0(Landroidx/media3/exoplayer/y2;)Lv0/l;

    move-result-object p0

    return-object p0
.end method

.method private static synthetic p1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    iget p0, p0, Landroidx/media3/exoplayer/m2;->e:I

    invoke-interface {p1, p0}, Lv0/w$d;->onPlaybackStateChanged(I)V

    return-void
.end method

.method static synthetic q0(Landroidx/media3/exoplayer/y0;)Lv0/l;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/y0;->s0:Lv0/l;

    return-object p0
.end method

.method private static synthetic q1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/m2;->l:Z

    iget p0, p0, Landroidx/media3/exoplayer/m2;->m:I

    invoke-interface {p1, v0, p0}, Lv0/w$d;->onPlayWhenReadyChanged(ZI)V

    return-void
.end method

.method static synthetic r0(Landroidx/media3/exoplayer/y0;Lv0/l;)Lv0/l;
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->s0:Lv0/l;

    return-object p1
.end method

.method private static synthetic r1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    iget p0, p0, Landroidx/media3/exoplayer/m2;->n:I

    invoke-interface {p1, p0}, Lv0/w$d;->onPlaybackSuppressionReasonChanged(I)V

    return-void
.end method

.method static synthetic s0(Landroidx/media3/exoplayer/y0;)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->O1()V

    return-void
.end method

.method private static synthetic s1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/m2;->n()Z

    move-result p0

    invoke-interface {p1, p0}, Lv0/w$d;->onIsPlayingChanged(Z)V

    return-void
.end method

.method static synthetic t0(Landroidx/media3/exoplayer/y0;)Z
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->W0()Z

    move-result p0

    return p0
.end method

.method private static synthetic t1(Landroidx/media3/exoplayer/m2;Lv0/w$d;)V
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/m2;->o:Lv0/v;

    invoke-interface {p1, p0}, Lv0/w$d;->j(Lv0/v;)V

    return-void
.end method

.method static synthetic u0(Landroidx/media3/exoplayer/y0;)Landroidx/media3/exoplayer/m2;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    return-object p0
.end method

.method private u1(Landroidx/media3/exoplayer/m2;Lv0/b0;Landroid/util/Pair;)Landroidx/media3/exoplayer/m2;
    .locals 21

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    invoke-virtual/range {p2 .. p2}, Lv0/b0;->q()Z

    move-result v3

    const/4 v4, 0x1

    if-nez v3, :cond_1

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    move v3, v4

    :goto_1
    invoke-static {v3}, Ly0/a;->a(Z)V

    move-object/from16 v3, p1

    iget-object v5, v3, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-direct/range {p0 .. p1}, Landroidx/media3/exoplayer/y0;->N0(Landroidx/media3/exoplayer/m2;)J

    move-result-wide v6

    invoke-virtual/range {p1 .. p2}, Landroidx/media3/exoplayer/m2;->j(Lv0/b0;)Landroidx/media3/exoplayer/m2;

    move-result-object v8

    invoke-virtual/range {p2 .. p2}, Lv0/b0;->q()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-static {}, Landroidx/media3/exoplayer/m2;->l()Landroidx/media3/exoplayer/source/r$b;

    move-result-object v1

    iget-wide v2, v0, Landroidx/media3/exoplayer/y0;->y0:J

    invoke-static {v2, v3}, Ly0/n0;->G0(J)J

    move-result-wide v14

    sget-object v18, Ln1/y;->d:Ln1/y;

    iget-object v2, v0, Landroidx/media3/exoplayer/y0;->b:Lq1/e0;

    invoke-static {}, Lcom/google/common/collect/ImmutableList;->of()Lcom/google/common/collect/ImmutableList;

    move-result-object v20

    const-wide/16 v16, 0x0

    move-object v9, v1

    move-wide v10, v14

    move-wide v12, v14

    move-object/from16 v19, v2

    invoke-virtual/range {v8 .. v20}, Landroidx/media3/exoplayer/m2;->d(Landroidx/media3/exoplayer/source/r$b;JJJJLn1/y;Lq1/e0;Ljava/util/List;)Landroidx/media3/exoplayer/m2;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroidx/media3/exoplayer/m2;->c(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/m2;

    move-result-object v1

    iget-wide v2, v1, Landroidx/media3/exoplayer/m2;->s:J

    iput-wide v2, v1, Landroidx/media3/exoplayer/m2;->q:J

    return-object v1

    :cond_2
    iget-object v3, v8, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v3, v3, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-static/range {p3 .. p3}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroid/util/Pair;

    iget-object v9, v9, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-virtual {v3, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_3

    new-instance v10, Landroidx/media3/exoplayer/source/r$b;

    iget-object v11, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    invoke-direct {v10, v11}, Landroidx/media3/exoplayer/source/r$b;-><init>(Ljava/lang/Object;)V

    :goto_2
    move-object v14, v10

    goto :goto_3

    :cond_3
    iget-object v10, v8, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    goto :goto_2

    :goto_3
    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v12

    invoke-static {v6, v7}, Ly0/n0;->G0(J)J

    move-result-wide v6

    invoke-virtual {v5}, Lv0/b0;->q()Z

    move-result v2

    if-nez v2, :cond_4

    iget-object v2, v0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {v5, v3, v2}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v2

    invoke-virtual {v2}, Lv0/b0$b;->n()J

    move-result-wide v2

    sub-long/2addr v6, v2

    :cond_4
    if-eqz v9, :cond_5

    cmp-long v2, v12, v6

    if-gez v2, :cond_6

    :cond_5
    move-wide v6, v12

    move-object v0, v14

    goto/16 :goto_6

    :cond_6
    if-nez v2, :cond_a

    iget-object v2, v8, Landroidx/media3/exoplayer/m2;->k:Landroidx/media3/exoplayer/source/r$b;

    iget-object v2, v2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {v1, v2}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v2

    const/4 v3, -0x1

    if-eq v2, v3, :cond_7

    iget-object v3, v0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {v1, v2, v3}, Lv0/b0;->f(ILv0/b0$b;)Lv0/b0$b;

    move-result-object v2

    iget v2, v2, Lv0/b0$b;->c:I

    iget-object v3, v14, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v4, v0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {v1, v3, v4}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v3

    iget v3, v3, Lv0/b0$b;->c:I

    if-eq v2, v3, :cond_9

    :cond_7
    iget-object v2, v14, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v3, v0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {v1, v2, v3}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    invoke-virtual {v14}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v1

    if-eqz v1, :cond_8

    iget-object v1, v0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    iget v2, v14, Landroidx/media3/exoplayer/source/r$b;->b:I

    iget v3, v14, Landroidx/media3/exoplayer/source/r$b;->c:I

    invoke-virtual {v1, v2, v3}, Lv0/b0$b;->b(II)J

    move-result-wide v1

    goto :goto_4

    :cond_8
    iget-object v1, v0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    iget-wide v1, v1, Lv0/b0$b;->d:J

    :goto_4
    iget-wide v10, v8, Landroidx/media3/exoplayer/m2;->s:J

    iget-wide v12, v8, Landroidx/media3/exoplayer/m2;->s:J

    iget-wide v3, v8, Landroidx/media3/exoplayer/m2;->d:J

    iget-wide v5, v8, Landroidx/media3/exoplayer/m2;->s:J

    sub-long v16, v1, v5

    iget-object v5, v8, Landroidx/media3/exoplayer/m2;->h:Ln1/y;

    iget-object v6, v8, Landroidx/media3/exoplayer/m2;->i:Lq1/e0;

    iget-object v7, v8, Landroidx/media3/exoplayer/m2;->j:Ljava/util/List;

    move-object v9, v14

    move-object v0, v14

    move-wide v14, v3

    move-object/from16 v18, v5

    move-object/from16 v19, v6

    move-object/from16 v20, v7

    invoke-virtual/range {v8 .. v20}, Landroidx/media3/exoplayer/m2;->d(Landroidx/media3/exoplayer/source/r$b;JJJJLn1/y;Lq1/e0;Ljava/util/List;)Landroidx/media3/exoplayer/m2;

    move-result-object v3

    invoke-virtual {v3, v0}, Landroidx/media3/exoplayer/m2;->c(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/m2;

    move-result-object v8

    iput-wide v1, v8, Landroidx/media3/exoplayer/m2;->q:J

    :cond_9
    :goto_5
    move-object/from16 v0, p0

    goto/16 :goto_d

    :cond_a
    move-object v0, v14

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v1

    xor-int/2addr v1, v4

    invoke-static {v1}, Ly0/a;->g(Z)V

    iget-wide v1, v8, Landroidx/media3/exoplayer/m2;->r:J

    sub-long v3, v12, v6

    sub-long/2addr v1, v3

    const-wide/16 v3, 0x0

    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v16

    iget-wide v1, v8, Landroidx/media3/exoplayer/m2;->q:J

    iget-object v3, v8, Landroidx/media3/exoplayer/m2;->k:Landroidx/media3/exoplayer/source/r$b;

    iget-object v4, v8, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v3, v4}, Landroidx/media3/exoplayer/source/r$b;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    add-long v1, v12, v16

    :cond_b
    iget-object v3, v8, Landroidx/media3/exoplayer/m2;->h:Ln1/y;

    iget-object v4, v8, Landroidx/media3/exoplayer/m2;->i:Lq1/e0;

    iget-object v5, v8, Landroidx/media3/exoplayer/m2;->j:Ljava/util/List;

    move-object v9, v0

    move-wide v10, v12

    move-wide v6, v12

    move-wide v14, v6

    move-object/from16 v18, v3

    move-object/from16 v19, v4

    move-object/from16 v20, v5

    invoke-virtual/range {v8 .. v20}, Landroidx/media3/exoplayer/m2;->d(Landroidx/media3/exoplayer/source/r$b;JJJJLn1/y;Lq1/e0;Ljava/util/List;)Landroidx/media3/exoplayer/m2;

    move-result-object v8

    iput-wide v1, v8, Landroidx/media3/exoplayer/m2;->q:J

    goto :goto_5

    :goto_6
    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v1

    xor-int/2addr v1, v4

    invoke-static {v1}, Ly0/a;->g(Z)V

    if-nez v9, :cond_c

    sget-object v1, Ln1/y;->d:Ln1/y;

    :goto_7
    move-object/from16 v18, v1

    goto :goto_8

    :cond_c
    iget-object v1, v8, Landroidx/media3/exoplayer/m2;->h:Ln1/y;

    goto :goto_7

    :goto_8
    move-object v1, v0

    move-object/from16 v0, p0

    if-nez v9, :cond_d

    iget-object v2, v0, Landroidx/media3/exoplayer/y0;->b:Lq1/e0;

    :goto_9
    move-object/from16 v19, v2

    goto :goto_a

    :cond_d
    iget-object v2, v8, Landroidx/media3/exoplayer/m2;->i:Lq1/e0;

    goto :goto_9

    :goto_a
    if-nez v9, :cond_e

    invoke-static {}, Lcom/google/common/collect/ImmutableList;->of()Lcom/google/common/collect/ImmutableList;

    move-result-object v2

    :goto_b
    move-object/from16 v20, v2

    goto :goto_c

    :cond_e
    iget-object v2, v8, Landroidx/media3/exoplayer/m2;->j:Ljava/util/List;

    goto :goto_b

    :goto_c
    const-wide/16 v16, 0x0

    move-object v9, v1

    move-wide v10, v6

    move-wide v12, v6

    move-wide v14, v6

    invoke-virtual/range {v8 .. v20}, Landroidx/media3/exoplayer/m2;->d(Landroidx/media3/exoplayer/source/r$b;JJJJLn1/y;Lq1/e0;Ljava/util/List;)Landroidx/media3/exoplayer/m2;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroidx/media3/exoplayer/m2;->c(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/m2;

    move-result-object v8

    iput-wide v6, v8, Landroidx/media3/exoplayer/m2;->q:J

    :goto_d
    return-object v8
.end method

.method static synthetic v0(Landroidx/media3/exoplayer/y0;ZII)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/y0;->M1(ZII)V

    return-void
.end method

.method private v1(Lv0/b0;IJ)Landroid/util/Pair;
    .locals 6

    .prologue
    invoke-virtual {p1}, Lv0/b0;->q()Z

    move-result v0

    if-eqz v0, :cond_1

    iput p2, p0, Landroidx/media3/exoplayer/y0;->w0:I

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, p3, p1

    if-nez p1, :cond_0

    const-wide/16 p3, 0x0

    :cond_0
    iput-wide p3, p0, Landroidx/media3/exoplayer/y0;->y0:J

    const/4 p1, 0x0

    iput p1, p0, Landroidx/media3/exoplayer/y0;->x0:I

    const/4 p1, 0x0

    return-object p1

    :cond_1
    const/4 v0, -0x1

    if-eq p2, v0, :cond_3

    invoke-virtual {p1}, Lv0/b0;->p()I

    move-result v0

    if-lt p2, v0, :cond_2

    goto :goto_1

    :cond_2
    :goto_0
    move v3, p2

    goto :goto_2

    :cond_3
    :goto_1
    iget-boolean p2, p0, Landroidx/media3/exoplayer/y0;->J:Z

    invoke-virtual {p1, p2}, Lv0/b0;->a(Z)I

    move-result p2

    iget-object p3, p0, Lv0/f;->a:Lv0/b0$c;

    invoke-virtual {p1, p2, p3}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object p3

    invoke-virtual {p3}, Lv0/b0$c;->b()J

    move-result-wide p3

    goto :goto_0

    :goto_2
    iget-object v1, p0, Lv0/f;->a:Lv0/b0$c;

    iget-object v2, p0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-static {p3, p4}, Ly0/n0;->G0(J)J

    move-result-wide v4

    move-object v0, p1

    invoke-virtual/range {v0 .. v5}, Lv0/b0;->j(Lv0/b0$c;Lv0/b0$b;IJ)Landroid/util/Pair;

    move-result-object p1

    return-object p1
.end method

.method static synthetic w0(Landroidx/media3/exoplayer/y0;Landroidx/media3/exoplayer/o;)Landroidx/media3/exoplayer/o;
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->g0:Landroidx/media3/exoplayer/o;

    return-object p1
.end method

.method private w1(II)V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->f0:Ly0/c0;

    invoke-virtual {v0}, Ly0/c0;->b()I

    move-result v0

    if-ne p1, v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->f0:Ly0/c0;

    invoke-virtual {v0}, Ly0/c0;->a()I

    move-result v0

    if-eq p2, v0, :cond_1

    :cond_0
    new-instance v0, Ly0/c0;

    invoke-direct {v0, p1, p2}, Ly0/c0;-><init>(II)V

    iput-object v0, p0, Landroidx/media3/exoplayer/y0;->f0:Ly0/c0;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/j0;

    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/j0;-><init>(II)V

    const/16 v2, 0x18

    invoke-virtual {v0, v2, v1}, Ly0/m;->l(ILy0/m$a;)V

    new-instance v0, Ly0/c0;

    invoke-direct {v0, p1, p2}, Ly0/c0;-><init>(II)V

    const/4 p1, 0x2

    const/16 p2, 0xe

    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/exoplayer/y0;->A1(IILjava/lang/Object;)V

    :cond_1
    return-void
.end method

.method static synthetic x0(Landroidx/media3/exoplayer/y0;)Le1/a;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/y0;->r:Le1/a;

    return-object p0
.end method

.method private x1(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;J)J
    .locals 1

    iget-object p2, p2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {p1, p2, v0}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget-object p1, p0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {p1}, Lv0/b0$b;->n()J

    move-result-wide p1

    add-long/2addr p3, p1

    return-wide p3
.end method

.method static synthetic y0(Landroidx/media3/exoplayer/y0;Landroidx/media3/common/a;)Landroidx/media3/common/a;
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->U:Landroidx/media3/common/a;

    return-object p1
.end method

.method private y1(II)V
    .locals 2

    .prologue
    add-int/lit8 v0, p2, -0x1

    :goto_0
    if-lt v0, p1, :cond_0

    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->o:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->O:Ln1/u;

    invoke-interface {v0, p1, p2}, Ln1/u;->a(II)Ln1/u;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->O:Ln1/u;

    return-void
.end method

.method static synthetic z0(Landroidx/media3/exoplayer/y0;Lv0/h0;)Lv0/h0;
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->t0:Lv0/h0;

    return-object p1
.end method

.method private z1()V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->a0:Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->z:Landroidx/media3/exoplayer/y0$e;

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/y0;->K0(Landroidx/media3/exoplayer/n2$b;)Landroidx/media3/exoplayer/n2;

    move-result-object v0

    const/16 v2, 0x2710

    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/n2;->n(I)Landroidx/media3/exoplayer/n2;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/n2;->m(Ljava/lang/Object;)Landroidx/media3/exoplayer/n2;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/exoplayer/n2;->l()Landroidx/media3/exoplayer/n2;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->a0:Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;

    iget-object v2, p0, Landroidx/media3/exoplayer/y0;->y:Landroidx/media3/exoplayer/y0$d;

    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;->h(Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView$b;)V

    iput-object v1, p0, Landroidx/media3/exoplayer/y0;->a0:Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->c0:Landroid/view/TextureView;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    move-result-object v0

    iget-object v2, p0, Landroidx/media3/exoplayer/y0;->y:Landroidx/media3/exoplayer/y0$d;

    if-eq v0, v2, :cond_1

    const-string v0, "ExoPlayerImpl"

    const-string v2, "SurfaceTextureListener already unset or replaced."

    invoke-static {v0, v2}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->c0:Landroid/view/TextureView;

    invoke-virtual {v0, v1}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    :goto_0
    iput-object v1, p0, Landroidx/media3/exoplayer/y0;->c0:Landroid/view/TextureView;

    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->Z:Landroid/view/SurfaceHolder;

    if-eqz v0, :cond_3

    iget-object v2, p0, Landroidx/media3/exoplayer/y0;->y:Landroidx/media3/exoplayer/y0$d;

    invoke-interface {v0, v2}, Landroid/view/SurfaceHolder;->removeCallback(Landroid/view/SurfaceHolder$Callback;)V

    iput-object v1, p0, Landroidx/media3/exoplayer/y0;->Z:Landroid/view/SurfaceHolder;

    :cond_3
    return-void
.end method


# virtual methods
.method public C0(Le1/c;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->r:Le1/a;

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Le1/c;

    invoke-interface {v0, p1}, Le1/a;->S(Le1/c;)V

    return-void
.end method

.method public D0(Landroidx/media3/exoplayer/v$a;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->m:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public D1(Ljava/util/List;)V
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Landroidx/media3/exoplayer/y0;->E1(Ljava/util/List;Z)V

    return-void
.end method

.method public E1(Ljava/util/List;Z)V
    .locals 6

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    const/4 v2, -0x1

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    move-object v0, p0

    move-object v1, p1

    move v5, p2

    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/y0;->F1(Ljava/util/List;IJZ)V

    return-void
.end method

.method public G0()V
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->z1()V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/y0;->H1(Ljava/lang/Object;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0, v0}, Landroidx/media3/exoplayer/y0;->w1(II)V

    return-void
.end method

.method public M0()Landroid/os/Looper;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->s:Landroid/os/Looper;

    return-object v0
.end method

.method public R0()Landroidx/media3/exoplayer/ExoPlaybackException;
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->f:Landroidx/media3/exoplayer/ExoPlaybackException;

    return-object v0
.end method

.method public Y0()Z
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-boolean v0, v0, Landroidx/media3/exoplayer/m2;->p:Z

    return v0
.end method

.method public a()J
    .locals 2

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-wide v0, v0, Landroidx/media3/exoplayer/m2;->r:J

    invoke-static {v0, v1}, Ly0/n0;->j1(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public b(Lv0/w$d;)V
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lv0/w$d;

    invoke-virtual {v0, p1}, Ly0/m;->k(Ljava/lang/Object;)V

    return-void
.end method

.method public bridge synthetic c()Landroidx/media3/common/PlaybackException;
    .locals 1

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->R0()Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    return-object v0
.end method

.method public d(Z)V
    .locals 2

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->B:Landroidx/media3/exoplayer/m;

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->s()I

    move-result v1

    invoke-virtual {v0, p1, v1}, Landroidx/media3/exoplayer/m;->p(ZI)I

    move-result v0

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->Q0(I)I

    move-result v1

    invoke-direct {p0, p1, v0, v1}, Landroidx/media3/exoplayer/y0;->K1(ZII)V

    return-void
.end method

.method public e()Lv0/e0;
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->i:Lq1/e0;

    iget-object v0, v0, Lq1/e0;->d:Lv0/e0;

    return-object v0
.end method

.method public g()I
    .locals 1

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->isPlayingAd()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget v0, v0, Landroidx/media3/exoplayer/source/r$b;->b:I

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    :goto_0
    return v0
.end method

.method public getCurrentPosition()J
    .locals 2

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/y0;->O0(Landroidx/media3/exoplayer/m2;)J

    move-result-wide v0

    invoke-static {v0, v1}, Ly0/n0;->j1(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public getDuration()J
    .locals 4

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->isPlayingAd()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v1, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v2, v1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v3, p0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    invoke-virtual {v0, v2, v3}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->n:Lv0/b0$b;

    iget v2, v1, Landroidx/media3/exoplayer/source/r$b;->b:I

    iget v1, v1, Landroidx/media3/exoplayer/source/r$b;->c:I

    invoke-virtual {v0, v2, v1}, Lv0/b0$b;->b(II)J

    move-result-wide v0

    invoke-static {v0, v1}, Ly0/n0;->j1(J)J

    move-result-wide v0

    return-wide v0

    :cond_0
    invoke-virtual {p0}, Lv0/f;->y()J

    move-result-wide v0

    return-wide v0
.end method

.method public getVolume()F
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget v0, p0, Landroidx/media3/exoplayer/y0;->k0:F

    return v0
.end method

.method public i()I
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget v0, v0, Landroidx/media3/exoplayer/m2;->n:I

    return v0
.end method

.method public isPlayingAd()Z
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v0

    return v0
.end method

.method public j()Lv0/b0;
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    return-object v0
.end method

.method public k(Landroid/view/TextureView;)V
    .locals 2

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    if-nez p1, :cond_0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->G0()V

    goto :goto_1

    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->z1()V

    iput-object p1, p0, Landroidx/media3/exoplayer/y0;->c0:Landroid/view/TextureView;

    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTextureListener()Landroid/view/TextureView$SurfaceTextureListener;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v0, "ExoPlayerImpl"

    const-string v1, "Replacing existing SurfaceTextureListener."

    invoke-static {v0, v1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->y:Landroidx/media3/exoplayer/y0$d;

    invoke-virtual {p1, v0}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    invoke-virtual {p1}, Landroid/view/TextureView;->isAvailable()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Landroid/view/TextureView;->getSurfaceTexture()Landroid/graphics/SurfaceTexture;

    move-result-object v0

    goto :goto_0

    :cond_2
    move-object v0, v1

    :goto_0
    if-nez v0, :cond_3

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/y0;->H1(Ljava/lang/Object;)V

    const/4 p1, 0x0

    invoke-direct {p0, p1, p1}, Landroidx/media3/exoplayer/y0;->w1(II)V

    goto :goto_1

    :cond_3
    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/y0;->G1(Landroid/graphics/SurfaceTexture;)V

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    invoke-direct {p0, v0, p1}, Landroidx/media3/exoplayer/y0;->w1(II)V

    :goto_1
    return-void
.end method

.method public l()Z
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-boolean v0, v0, Landroidx/media3/exoplayer/m2;->l:Z

    return v0
.end method

.method public m()I
    .locals 2

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v0}, Lv0/b0;->q()Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Landroidx/media3/exoplayer/y0;->x0:I

    return v0

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v1, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget-object v0, v0, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {v1, v0}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public o()I
    .locals 1

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->isPlayingAd()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v0, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    iget v0, v0, Landroidx/media3/exoplayer/source/r$b;->c:I

    goto :goto_0

    :cond_0
    const/4 v0, -0x1

    :goto_0
    return v0
.end method

.method public p()J
    .locals 2

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/y0;->N0(Landroidx/media3/exoplayer/m2;)J

    move-result-wide v0

    return-wide v0
.end method

.method public prepare()V
    .locals 13

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->l()Z

    move-result v0

    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->B:Landroidx/media3/exoplayer/m;

    const/4 v2, 0x2

    invoke-virtual {v1, v0, v2}, Landroidx/media3/exoplayer/m;->p(ZI)I

    move-result v1

    invoke-static {v1}, Landroidx/media3/exoplayer/y0;->Q0(I)I

    move-result v3

    invoke-direct {p0, v0, v1, v3}, Landroidx/media3/exoplayer/y0;->K1(ZII)V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget v1, v0, Landroidx/media3/exoplayer/m2;->e:I

    const/4 v3, 0x1

    if-eq v1, v3, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/m2;->f(Landroidx/media3/exoplayer/ExoPlaybackException;)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iget-object v1, v0, Landroidx/media3/exoplayer/m2;->a:Lv0/b0;

    invoke-virtual {v1}, Lv0/b0;->q()Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v2, 0x4

    :cond_1
    invoke-virtual {v0, v2}, Landroidx/media3/exoplayer/m2;->h(I)Landroidx/media3/exoplayer/m2;

    move-result-object v5

    iget v0, p0, Landroidx/media3/exoplayer/y0;->K:I

    add-int/2addr v0, v3

    iput v0, p0, Landroidx/media3/exoplayer/y0;->K:I

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->k:Landroidx/media3/exoplayer/m1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/m1;->p0()V

    const/4 v11, -0x1

    const/4 v12, 0x0

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/4 v8, 0x5

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    move-object v4, p0

    invoke-direct/range {v4 .. v12}, Landroidx/media3/exoplayer/y0;->L1(Landroidx/media3/exoplayer/m2;IZIJIZ)V

    return-void
.end method

.method public r(Landroidx/media3/exoplayer/source/r;)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    invoke-static {p1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/y0;->D1(Ljava/util/List;)V

    return-void
.end method

.method public release()V
    .locals 5

    .prologue
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Release "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " ["

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "AndroidXMedia3/1.4.1"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "] ["

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v2, Ly0/n0;->e:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Lv0/s;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "ExoPlayerImpl"

    invoke-static {v1, v0}, Ly0/n;->f(Ljava/lang/String;Ljava/lang/String;)V

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    sget v0, Ly0/n0;->a:I

    const/16 v1, 0x15

    const/4 v2, 0x0

    if-ge v0, v1, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->W:Landroid/media/AudioTrack;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/media/AudioTrack;->release()V

    iput-object v2, p0, Landroidx/media3/exoplayer/y0;->W:Landroid/media/AudioTrack;

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->A:Landroidx/media3/exoplayer/b;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/b;->b(Z)V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->C:Landroidx/media3/exoplayer/y2;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/media3/exoplayer/y2;->g()V

    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->D:Landroidx/media3/exoplayer/a3;

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/a3;->b(Z)V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->E:Landroidx/media3/exoplayer/b3;

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/b3;->b(Z)V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->B:Landroidx/media3/exoplayer/m;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/m;->i()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->k:Landroidx/media3/exoplayer/m1;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/m1;->r0()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/k0;

    invoke-direct {v1}, Landroidx/media3/exoplayer/k0;-><init>()V

    const/16 v3, 0xa

    invoke-virtual {v0, v3, v1}, Ly0/m;->l(ILy0/m$a;)V

    :cond_2
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    invoke-virtual {v0}, Ly0/m;->j()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->i:Ly0/j;

    invoke-interface {v0, v2}, Ly0/j;->d(Ljava/lang/Object;)V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->t:Lr1/e;

    iget-object v1, p0, Landroidx/media3/exoplayer/y0;->r:Le1/a;

    invoke-interface {v0, v1}, Lr1/e;->i(Lr1/e$a;)V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-boolean v1, v0, Landroidx/media3/exoplayer/m2;->p:Z

    if-eqz v1, :cond_3

    invoke-virtual {v0}, Landroidx/media3/exoplayer/m2;->a()Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    :cond_3
    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/m2;->h(I)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-object v3, v0, Landroidx/media3/exoplayer/m2;->b:Landroidx/media3/exoplayer/source/r$b;

    invoke-virtual {v0, v3}, Landroidx/media3/exoplayer/m2;->c(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/m2;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-wide v3, v0, Landroidx/media3/exoplayer/m2;->s:J

    iput-wide v3, v0, Landroidx/media3/exoplayer/m2;->q:J

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    const-wide/16 v3, 0x0

    iput-wide v3, v0, Landroidx/media3/exoplayer/m2;->r:J

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->r:Le1/a;

    invoke-interface {v0}, Le1/a;->release()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->h:Lq1/d0;

    invoke-virtual {v0}, Lq1/d0;->i()V

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->z1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->Y:Landroid/view/Surface;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/view/Surface;->release()V

    iput-object v2, p0, Landroidx/media3/exoplayer/y0;->Y:Landroid/view/Surface;

    :cond_4
    iget-boolean v0, p0, Landroidx/media3/exoplayer/y0;->q0:Z

    if-nez v0, :cond_5

    sget-object v0, Lx0/b;->c:Lx0/b;

    iput-object v0, p0, Landroidx/media3/exoplayer/y0;->m0:Lx0/b;

    iput-boolean v1, p0, Landroidx/media3/exoplayer/y0;->r0:Z

    return-void

    :cond_5
    invoke-static {v2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Landroidx/appcompat/app/b0;->a(Ljava/lang/Object;)V

    throw v2
.end method

.method public s()I
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget v0, v0, Landroidx/media3/exoplayer/m2;->e:I

    return v0
.end method

.method public setVolume(F)V
    .locals 2

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    const/4 v0, 0x0

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {p1, v0, v1}, Ly0/n0;->n(FFF)F

    move-result p1

    iget v0, p0, Landroidx/media3/exoplayer/y0;->k0:F

    cmpl-float v0, v0, p1

    if-nez v0, :cond_0

    return-void

    :cond_0
    iput p1, p0, Landroidx/media3/exoplayer/y0;->k0:F

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->C1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    new-instance v1, Landroidx/media3/exoplayer/i0;

    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/i0;-><init>(F)V

    const/16 p1, 0x16

    invoke-virtual {v0, p1, v1}, Ly0/m;->l(ILy0/m$a;)V

    return-void
.end method

.method public stop()V
    .locals 4

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->B:Landroidx/media3/exoplayer/m;

    invoke-virtual {p0}, Landroidx/media3/exoplayer/y0;->l()Z

    move-result v1

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroidx/media3/exoplayer/m;->p(ZI)I

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/y0;->I1(Landroidx/media3/exoplayer/ExoPlaybackException;)V

    new-instance v0, Lx0/b;

    invoke-static {}, Lcom/google/common/collect/ImmutableList;->of()Lcom/google/common/collect/ImmutableList;

    move-result-object v1

    iget-object v2, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    iget-wide v2, v2, Landroidx/media3/exoplayer/m2;->s:J

    invoke-direct {v0, v1, v2, v3}, Lx0/b;-><init>(Ljava/util/List;J)V

    iput-object v0, p0, Landroidx/media3/exoplayer/y0;->m0:Lx0/b;

    return-void
.end method

.method public t()I
    .locals 2

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->v0:Landroidx/media3/exoplayer/m2;

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/y0;->P0(Landroidx/media3/exoplayer/m2;)I

    move-result v0

    const/4 v1, -0x1

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    :cond_0
    return v0
.end method

.method public u()I
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget v0, p0, Landroidx/media3/exoplayer/y0;->I:I

    return v0
.end method

.method public v()Z
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0;->P1()V

    iget-boolean v0, p0, Landroidx/media3/exoplayer/y0;->J:Z

    return v0
.end method

.method public w(Lv0/w$d;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0;->l:Ly0/m;

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lv0/w$d;

    invoke-virtual {v0, p1}, Ly0/m;->c(Ljava/lang/Object;)V

    return-void
.end method
