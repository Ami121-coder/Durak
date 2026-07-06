.class public Le1/m1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le1/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le1/m1$a;
    }
.end annotation


# instance fields
.field private final a:Ly0/d;

.field private final b:Lv0/b0$b;

.field private final c:Lv0/b0$c;

.field private final d:Le1/m1$a;

.field private final e:Landroid/util/SparseArray;

.field private f:Ly0/m;

.field private g:Lv0/w;

.field private h:Ly0/j;

.field private i:Z


# direct methods
.method public constructor <init>(Ly0/d;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly0/d;

    iput-object v0, p0, Le1/m1;->a:Ly0/d;

    new-instance v0, Ly0/m;

    invoke-static {}, Ly0/n0;->S()Landroid/os/Looper;

    move-result-object v1

    new-instance v2, Le1/v;

    invoke-direct {v2}, Le1/v;-><init>()V

    invoke-direct {v0, v1, p1, v2}, Ly0/m;-><init>(Landroid/os/Looper;Ly0/d;Ly0/m$b;)V

    iput-object v0, p0, Le1/m1;->f:Ly0/m;

    new-instance p1, Lv0/b0$b;

    invoke-direct {p1}, Lv0/b0$b;-><init>()V

    iput-object p1, p0, Le1/m1;->b:Lv0/b0$b;

    new-instance v0, Lv0/b0$c;

    invoke-direct {v0}, Lv0/b0$c;-><init>()V

    iput-object v0, p0, Le1/m1;->c:Lv0/b0$c;

    new-instance v0, Le1/m1$a;

    invoke-direct {v0, p1}, Le1/m1$a;-><init>(Lv0/b0$b;)V

    iput-object v0, p0, Le1/m1;->d:Le1/m1$a;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Le1/m1;->e:Landroid/util/SparseArray;

    return-void
.end method

.method public static synthetic A0(Le1/m1;Lv0/w;Le1/c;Lv0/o;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Le1/m1;->y2(Lv0/w;Le1/c;Lv0/o;)V

    return-void
.end method

.method private static synthetic A1(Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->a(Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    return-void
.end method

.method public static synthetic B0(Le1/c$a;Le1/c;)V
    .locals 0

    invoke-static {p0, p1}, Le1/m1;->M1(Le1/c$a;Le1/c;)V

    return-void
.end method

.method private static synthetic B1(Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->s(Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    return-void
.end method

.method public static synthetic C0(Le1/c$a;Ljava/lang/Exception;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->o2(Le1/c$a;Ljava/lang/Exception;Le1/c;)V

    return-void
.end method

.method private static synthetic C1(Le1/c$a;IJJLe1/c;)V
    .locals 7

    move-object v0, p6

    move-object v1, p0

    move v2, p1

    move-wide v3, p2

    move-wide v5, p4

    invoke-interface/range {v0 .. v6}, Le1/c;->t(Le1/c$a;IJJ)V

    return-void
.end method

.method public static synthetic D0(Le1/c$a;ZLe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->R1(Le1/c$a;ZLe1/c;)V

    return-void
.end method

.method private static synthetic D1(Le1/c$a;Lv0/w$b;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->D(Le1/c$a;Lv0/w$b;)V

    return-void
.end method

.method public static synthetic E0(Le1/c$a;Ljava/lang/Exception;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->O1(Le1/c$a;Ljava/lang/Exception;Le1/c;)V

    return-void
.end method

.method private static synthetic E1(Le1/c$a;IJJLe1/c;)V
    .locals 7

    move-object v0, p6

    move-object v1, p0

    move v2, p1

    move-wide v3, p2

    move-wide v5, p4

    invoke-interface/range {v0 .. v6}, Le1/c;->H(Le1/c$a;IJJ)V

    return-void
.end method

.method public static synthetic F0(Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->A1(Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;Le1/c;)V

    return-void
.end method

.method private static synthetic F1(Le1/c$a;Ljava/util/List;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->V(Le1/c$a;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic G0(Le1/c$a;ZILe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/m1;->a2(Le1/c$a;ZILe1/c;)V

    return-void
.end method

.method private static synthetic G1(Le1/c$a;Lx0/b;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->C(Le1/c$a;Lx0/b;)V

    return-void
.end method

.method public static synthetic H0(Le1/c$a;IJJLe1/c;)V
    .locals 0

    invoke-static/range {p0 .. p6}, Le1/m1;->E1(Le1/c$a;IJJLe1/c;)V

    return-void
.end method

.method private static synthetic H1(Le1/c$a;Lv0/l;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->I(Le1/c$a;Lv0/l;)V

    return-void
.end method

.method public static synthetic I0(Le1/c$a;JILe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Le1/m1;->t2(Le1/c$a;JILe1/c;)V

    return-void
.end method

.method private static synthetic I1(Le1/c$a;IZLe1/c;)V
    .locals 0

    invoke-interface {p3, p0, p1, p2}, Le1/c;->F(Le1/c$a;IZ)V

    return-void
.end method

.method public static synthetic J0(Le1/m1;)V
    .locals 0

    invoke-direct {p0}, Le1/m1;->z2()V

    return-void
.end method

.method private static synthetic J1(Le1/c$a;Ln1/j;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->c0(Le1/c$a;Ln1/j;)V

    return-void
.end method

.method public static synthetic K0(Le1/c$a;Le1/c;)V
    .locals 0

    invoke-static {p0, p1}, Le1/m1;->x2(Le1/c$a;Le1/c;)V

    return-void
.end method

.method private static synthetic K1(Le1/c$a;Le1/c;)V
    .locals 0

    invoke-interface {p1, p0}, Le1/c;->k(Le1/c$a;)V

    return-void
.end method

.method public static synthetic L0(Le1/c$a;ZLe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->S1(Le1/c$a;ZLe1/c;)V

    return-void
.end method

.method private static synthetic L1(Le1/c$a;Le1/c;)V
    .locals 0

    invoke-interface {p1, p0}, Le1/c;->l0(Le1/c$a;)V

    return-void
.end method

.method public static synthetic M0(Le1/c$a;Ln1/i;Ln1/j;Ljava/io/IOException;ZLe1/c;)V
    .locals 0

    invoke-static/range {p0 .. p5}, Le1/m1;->V1(Le1/c$a;Ln1/i;Ln1/j;Ljava/io/IOException;ZLe1/c;)V

    return-void
.end method

.method private static synthetic M1(Le1/c$a;Le1/c;)V
    .locals 0

    invoke-interface {p1, p0}, Le1/c;->J(Le1/c$a;)V

    return-void
.end method

.method public static synthetic N0(Le1/c$a;Lv0/v;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->b2(Le1/c$a;Lv0/v;Le1/c;)V

    return-void
.end method

.method private static synthetic N1(Le1/c$a;ILe1/c;)V
    .locals 0

    invoke-interface {p2, p0}, Le1/c;->R(Le1/c$a;)V

    invoke-interface {p2, p0, p1}, Le1/c;->h(Le1/c$a;I)V

    return-void
.end method

.method public static synthetic O0(Le1/c$a;Ln1/j;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->J1(Le1/c$a;Ln1/j;Le1/c;)V

    return-void
.end method

.method private static synthetic O1(Le1/c$a;Ljava/lang/Exception;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->n(Le1/c$a;Ljava/lang/Exception;)V

    return-void
.end method

.method public static synthetic P0(Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->B1(Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;Le1/c;)V

    return-void
.end method

.method private static synthetic P1(Le1/c$a;Le1/c;)V
    .locals 0

    invoke-interface {p1, p0}, Le1/c;->b(Le1/c$a;)V

    return-void
.end method

.method public static synthetic Q0(Le1/c$a;Landroidx/media3/exoplayer/o;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->v1(Le1/c$a;Landroidx/media3/exoplayer/o;Le1/c;)V

    return-void
.end method

.method private static synthetic Q1(Le1/c$a;IJLe1/c;)V
    .locals 0

    invoke-interface {p4, p0, p1, p2, p3}, Le1/c;->A(Le1/c$a;IJ)V

    return-void
.end method

.method public static synthetic R0(Le1/c$a;Ljava/util/List;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->F1(Le1/c$a;Ljava/util/List;Le1/c;)V

    return-void
.end method

.method private static synthetic R1(Le1/c$a;ZLe1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->r(Le1/c$a;Z)V

    invoke-interface {p2, p0, p1}, Le1/c;->M(Le1/c$a;Z)V

    return-void
.end method

.method public static synthetic S0(Le1/c$a;Ljava/lang/String;JJLe1/c;)V
    .locals 0

    invoke-static/range {p0 .. p6}, Le1/m1;->t1(Le1/c$a;Ljava/lang/String;JJLe1/c;)V

    return-void
.end method

.method private static synthetic S1(Le1/c$a;ZLe1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->E(Le1/c$a;Z)V

    return-void
.end method

.method public static synthetic T0(Le1/c$a;IILe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/m1;->k2(Le1/c$a;IILe1/c;)V

    return-void
.end method

.method private static synthetic T1(Le1/c$a;Ln1/i;Ln1/j;Le1/c;)V
    .locals 0

    invoke-interface {p3, p0, p1, p2}, Le1/c;->p0(Le1/c$a;Ln1/i;Ln1/j;)V

    return-void
.end method

.method public static synthetic U0(Le1/c$a;Lv0/l;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->H1(Le1/c$a;Lv0/l;Le1/c;)V

    return-void
.end method

.method private static synthetic U1(Le1/c$a;Ln1/i;Ln1/j;Le1/c;)V
    .locals 0

    invoke-interface {p3, p0, p1, p2}, Le1/c;->U(Le1/c$a;Ln1/i;Ln1/j;)V

    return-void
.end method

.method public static synthetic V0(Le1/c$a;IJJLe1/c;)V
    .locals 0

    invoke-static/range {p0 .. p6}, Le1/m1;->C1(Le1/c$a;IJJLe1/c;)V

    return-void
.end method

.method private static synthetic V1(Le1/c$a;Ln1/i;Ln1/j;Ljava/io/IOException;ZLe1/c;)V
    .locals 6

    move-object v0, p5

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-interface/range {v0 .. v5}, Le1/c;->o0(Le1/c$a;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V

    return-void
.end method

.method public static synthetic W0(Le1/c$a;Landroidx/media3/common/Metadata;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->Z1(Le1/c$a;Landroidx/media3/common/Metadata;Le1/c;)V

    return-void
.end method

.method private static synthetic W1(Le1/c$a;Ln1/i;Ln1/j;Le1/c;)V
    .locals 0

    invoke-interface {p3, p0, p1, p2}, Le1/c;->m(Le1/c$a;Ln1/i;Ln1/j;)V

    return-void
.end method

.method public static synthetic X0(Le1/c$a;Landroidx/media3/common/b;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->Y1(Le1/c$a;Landroidx/media3/common/b;Le1/c;)V

    return-void
.end method

.method private static synthetic X1(Le1/c$a;Lv0/r;ILe1/c;)V
    .locals 0

    invoke-interface {p3, p0, p1, p2}, Le1/c;->o(Le1/c$a;Lv0/r;I)V

    return-void
.end method

.method public static synthetic Y0(Le1/c$a;JLe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/m1;->y1(Le1/c$a;JLe1/c;)V

    return-void
.end method

.method private static synthetic Y1(Le1/c$a;Landroidx/media3/common/b;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->q0(Le1/c$a;Landroidx/media3/common/b;)V

    return-void
.end method

.method public static synthetic Z0(Le1/c$a;Lv0/e0;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->m2(Le1/c$a;Lv0/e0;Le1/c;)V

    return-void
.end method

.method private static synthetic Z1(Le1/c$a;Landroidx/media3/common/Metadata;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->B(Le1/c$a;Landroidx/media3/common/Metadata;)V

    return-void
.end method

.method public static synthetic a0(Le1/c$a;Le1/c;)V
    .locals 0

    invoke-static {p0, p1}, Le1/m1;->K1(Le1/c$a;Le1/c;)V

    return-void
.end method

.method public static synthetic a1(Le1/c$a;Le1/c;)V
    .locals 0

    invoke-static {p0, p1}, Le1/m1;->P1(Le1/c$a;Le1/c;)V

    return-void
.end method

.method private static synthetic a2(Le1/c$a;ZILe1/c;)V
    .locals 0

    invoke-interface {p3, p0, p1, p2}, Le1/c;->w(Le1/c$a;ZI)V

    return-void
.end method

.method public static synthetic b0(Le1/c$a;Ln1/j;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->n2(Le1/c$a;Ln1/j;Le1/c;)V

    return-void
.end method

.method public static synthetic b1(Le1/c$a;Lv0/w$b;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->D1(Le1/c$a;Lv0/w$b;Le1/c;)V

    return-void
.end method

.method private static synthetic b2(Le1/c$a;Lv0/v;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->X(Le1/c$a;Lv0/v;)V

    return-void
.end method

.method public static synthetic c0(Le1/c$a;Ljava/lang/Exception;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->z1(Le1/c$a;Ljava/lang/Exception;Le1/c;)V

    return-void
.end method

.method public static synthetic c1(Le1/c$a;Landroidx/media3/common/PlaybackException;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->e2(Le1/c$a;Landroidx/media3/common/PlaybackException;Le1/c;)V

    return-void
.end method

.method private static synthetic c2(Le1/c$a;ILe1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->k0(Le1/c$a;I)V

    return-void
.end method

.method public static synthetic d0(Le1/c$a;Lv0/h0;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->v2(Le1/c$a;Lv0/h0;Le1/c;)V

    return-void
.end method

.method public static synthetic d1(Le1/c$a;ILe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->N1(Le1/c$a;ILe1/c;)V

    return-void
.end method

.method private static synthetic d2(Le1/c$a;ILe1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->c(Le1/c$a;I)V

    return-void
.end method

.method public static synthetic e0(Le1/c$a;Ljava/lang/String;JJLe1/c;)V
    .locals 0

    invoke-static/range {p0 .. p6}, Le1/m1;->p2(Le1/c$a;Ljava/lang/String;JJLe1/c;)V

    return-void
.end method

.method public static synthetic e1(Le1/c;Lv0/o;)V
    .locals 0

    invoke-static {p0, p1}, Le1/m1;->r1(Le1/c;Lv0/o;)V

    return-void
.end method

.method private static synthetic e2(Le1/c$a;Landroidx/media3/common/PlaybackException;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->Q(Le1/c$a;Landroidx/media3/common/PlaybackException;)V

    return-void
.end method

.method public static synthetic f0(Le1/c$a;ILv0/w$e;Lv0/w$e;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Le1/m1;->h2(Le1/c$a;ILv0/w$e;Lv0/w$e;Le1/c;)V

    return-void
.end method

.method public static synthetic f1(Le1/c$a;Ln1/i;Ln1/j;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/m1;->T1(Le1/c$a;Ln1/i;Ln1/j;Le1/c;)V

    return-void
.end method

.method private static synthetic f2(Le1/c$a;Landroidx/media3/common/PlaybackException;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->y(Le1/c$a;Landroidx/media3/common/PlaybackException;)V

    return-void
.end method

.method public static synthetic g0(Le1/c$a;Landroidx/media3/common/PlaybackException;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->f2(Le1/c$a;Landroidx/media3/common/PlaybackException;Le1/c;)V

    return-void
.end method

.method public static synthetic g1(Le1/c$a;Ljava/lang/String;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->q2(Le1/c$a;Ljava/lang/String;Le1/c;)V

    return-void
.end method

.method private static synthetic g2(Le1/c$a;ZILe1/c;)V
    .locals 0

    invoke-interface {p3, p0, p1, p2}, Le1/c;->P(Le1/c$a;ZI)V

    return-void
.end method

.method public static synthetic h0(Le1/c$a;ZLe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->j2(Le1/c$a;ZLe1/c;)V

    return-void
.end method

.method public static synthetic h1(Le1/c$a;ILe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->c2(Le1/c$a;ILe1/c;)V

    return-void
.end method

.method private static synthetic h2(Le1/c$a;ILv0/w$e;Lv0/w$e;Le1/c;)V
    .locals 0

    invoke-interface {p4, p0, p1}, Le1/c;->K(Le1/c$a;I)V

    invoke-interface {p4, p0, p2, p3, p1}, Le1/c;->j(Le1/c$a;Lv0/w$e;Lv0/w$e;I)V

    return-void
.end method

.method public static synthetic i0(Le1/c$a;ILe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->d2(Le1/c$a;ILe1/c;)V

    return-void
.end method

.method public static synthetic i1(Le1/c$a;Ljava/lang/Exception;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->s1(Le1/c$a;Ljava/lang/Exception;Le1/c;)V

    return-void
.end method

.method private static synthetic i2(Le1/c$a;Ljava/lang/Object;JLe1/c;)V
    .locals 0

    invoke-interface {p4, p0, p1, p2, p3}, Le1/c;->g(Le1/c$a;Ljava/lang/Object;J)V

    return-void
.end method

.method public static synthetic j0(Le1/c$a;Landroidx/media3/exoplayer/o;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->s2(Le1/c$a;Landroidx/media3/exoplayer/o;Le1/c;)V

    return-void
.end method

.method private static synthetic j2(Le1/c$a;ZLe1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->W(Le1/c$a;Z)V

    return-void
.end method

.method public static synthetic k0(Le1/c$a;Landroidx/media3/exoplayer/o;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->r2(Le1/c$a;Landroidx/media3/exoplayer/o;Le1/c;)V

    return-void
.end method

.method private k1(Landroidx/media3/exoplayer/source/r$b;)Le1/c$a;
    .locals 3

    .prologue
    iget-object v0, p0, Le1/m1;->g:Lv0/w;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    if-nez p1, :cond_0

    move-object v1, v0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Le1/m1;->d:Le1/m1$a;

    invoke-virtual {v1, p1}, Le1/m1$a;->f(Landroidx/media3/exoplayer/source/r$b;)Lv0/b0;

    move-result-object v1

    :goto_0
    if-eqz p1, :cond_2

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, p1, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    iget-object v2, p0, Le1/m1;->b:Lv0/b0$b;

    invoke-virtual {v1, v0, v2}, Lv0/b0;->h(Ljava/lang/Object;Lv0/b0$b;)Lv0/b0$b;

    move-result-object v0

    iget v0, v0, Lv0/b0$b;->c:I

    invoke-virtual {p0, v1, v0, p1}, Le1/m1;->l1(Lv0/b0;ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    return-object p1

    :cond_2
    :goto_1
    iget-object p1, p0, Le1/m1;->g:Lv0/w;

    invoke-interface {p1}, Lv0/w;->t()I

    move-result p1

    iget-object v1, p0, Le1/m1;->g:Lv0/w;

    invoke-interface {v1}, Lv0/w;->j()Lv0/b0;

    move-result-object v1

    invoke-virtual {v1}, Lv0/b0;->p()I

    move-result v2

    if-ge p1, v2, :cond_3

    goto :goto_2

    :cond_3
    sget-object v1, Lv0/b0;->a:Lv0/b0;

    :goto_2
    invoke-virtual {p0, v1, p1, v0}, Le1/m1;->l1(Lv0/b0;ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    return-object p1
.end method

.method private static synthetic k2(Le1/c$a;IILe1/c;)V
    .locals 0

    invoke-interface {p3, p0, p1, p2}, Le1/c;->q(Le1/c$a;II)V

    return-void
.end method

.method public static synthetic l0(Le1/c$a;ILe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->l2(Le1/c$a;ILe1/c;)V

    return-void
.end method

.method private static synthetic l2(Le1/c$a;ILe1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->b0(Le1/c$a;I)V

    return-void
.end method

.method public static synthetic m0(Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/m1;->x1(Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;Le1/c;)V

    return-void
.end method

.method private m1()Le1/c$a;
    .locals 1

    iget-object v0, p0, Le1/m1;->d:Le1/m1$a;

    invoke-virtual {v0}, Le1/m1$a;->e()Landroidx/media3/exoplayer/source/r$b;

    move-result-object v0

    invoke-direct {p0, v0}, Le1/m1;->k1(Landroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object v0

    return-object v0
.end method

.method private static synthetic m2(Le1/c$a;Lv0/e0;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->l(Le1/c$a;Lv0/e0;)V

    return-void
.end method

.method public static synthetic n0(Le1/c$a;Ln1/i;Ln1/j;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/m1;->U1(Le1/c$a;Ln1/i;Ln1/j;Le1/c;)V

    return-void
.end method

.method private n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;
    .locals 1

    .prologue
    iget-object v0, p0, Le1/m1;->g:Lv0/w;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p2, :cond_1

    iget-object v0, p0, Le1/m1;->d:Le1/m1$a;

    invoke-virtual {v0, p2}, Le1/m1$a;->f(Landroidx/media3/exoplayer/source/r$b;)Lv0/b0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-direct {p0, p2}, Le1/m1;->k1(Landroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    goto :goto_0

    :cond_0
    sget-object v0, Lv0/b0;->a:Lv0/b0;

    invoke-virtual {p0, v0, p1, p2}, Le1/m1;->l1(Lv0/b0;ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    :goto_0
    return-object p1

    :cond_1
    iget-object p2, p0, Le1/m1;->g:Lv0/w;

    invoke-interface {p2}, Lv0/w;->j()Lv0/b0;

    move-result-object p2

    invoke-virtual {p2}, Lv0/b0;->p()I

    move-result v0

    if-ge p1, v0, :cond_2

    goto :goto_1

    :cond_2
    sget-object p2, Lv0/b0;->a:Lv0/b0;

    :goto_1
    const/4 v0, 0x0

    invoke-virtual {p0, p2, p1, v0}, Le1/m1;->l1(Lv0/b0;ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    return-object p1
.end method

.method private static synthetic n2(Le1/c$a;Ln1/j;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->v(Le1/c$a;Ln1/j;)V

    return-void
.end method

.method public static synthetic o0(Le1/c$a;Ljava/lang/String;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->u1(Le1/c$a;Ljava/lang/String;Le1/c;)V

    return-void
.end method

.method private o1()Le1/c$a;
    .locals 1

    iget-object v0, p0, Le1/m1;->d:Le1/m1$a;

    invoke-virtual {v0}, Le1/m1$a;->g()Landroidx/media3/exoplayer/source/r$b;

    move-result-object v0

    invoke-direct {p0, v0}, Le1/m1;->k1(Landroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object v0

    return-object v0
.end method

.method private static synthetic o2(Le1/c$a;Ljava/lang/Exception;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->j0(Le1/c$a;Ljava/lang/Exception;)V

    return-void
.end method

.method public static synthetic p0(Le1/c$a;Ln1/i;Ln1/j;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/m1;->W1(Le1/c$a;Ln1/i;Ln1/j;Le1/c;)V

    return-void
.end method

.method private p1()Le1/c$a;
    .locals 1

    iget-object v0, p0, Le1/m1;->d:Le1/m1$a;

    invoke-virtual {v0}, Le1/m1$a;->h()Landroidx/media3/exoplayer/source/r$b;

    move-result-object v0

    invoke-direct {p0, v0}, Le1/m1;->k1(Landroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object v0

    return-object v0
.end method

.method private static synthetic p2(Le1/c$a;Ljava/lang/String;JJLe1/c;)V
    .locals 7

    invoke-interface {p6, p0, p1, p2, p3}, Le1/c;->f0(Le1/c$a;Ljava/lang/String;J)V

    move-object v0, p6

    move-object v1, p0

    move-object v2, p1

    move-wide v3, p4

    move-wide v5, p2

    invoke-interface/range {v0 .. v6}, Le1/c;->e(Le1/c$a;Ljava/lang/String;JJ)V

    return-void
.end method

.method public static synthetic q0(Le1/c$a;Ljava/lang/Object;JLe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Le1/m1;->i2(Le1/c$a;Ljava/lang/Object;JLe1/c;)V

    return-void
.end method

.method private q1(Landroidx/media3/common/PlaybackException;)Le1/c$a;
    .locals 1

    .prologue
    instance-of v0, p1, Landroidx/media3/exoplayer/ExoPlaybackException;

    if-eqz v0, :cond_0

    check-cast p1, Landroidx/media3/exoplayer/ExoPlaybackException;

    iget-object p1, p1, Landroidx/media3/exoplayer/ExoPlaybackException;->mediaPeriodId:Landroidx/media3/exoplayer/source/r$b;

    if-eqz p1, :cond_0

    invoke-direct {p0, p1}, Le1/m1;->k1(Landroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object p1

    return-object p1
.end method

.method private static synthetic q2(Le1/c$a;Ljava/lang/String;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->d(Le1/c$a;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic r0(Le1/c$a;IZLe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/m1;->I1(Le1/c$a;IZLe1/c;)V

    return-void
.end method

.method private static synthetic r1(Le1/c;Lv0/o;)V
    .locals 0

    return-void
.end method

.method private static synthetic r2(Le1/c$a;Landroidx/media3/exoplayer/o;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->z(Le1/c$a;Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method public static synthetic s0(Le1/c$a;IJLe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Le1/m1;->Q1(Le1/c$a;IJLe1/c;)V

    return-void
.end method

.method private static synthetic s1(Le1/c$a;Ljava/lang/Exception;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->x(Le1/c$a;Ljava/lang/Exception;)V

    return-void
.end method

.method private static synthetic s2(Le1/c$a;Landroidx/media3/exoplayer/o;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->Z(Le1/c$a;Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method public static synthetic t0(Le1/c$a;Landroidx/media3/exoplayer/o;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->w1(Le1/c$a;Landroidx/media3/exoplayer/o;Le1/c;)V

    return-void
.end method

.method private static synthetic t1(Le1/c$a;Ljava/lang/String;JJLe1/c;)V
    .locals 7

    invoke-interface {p6, p0, p1, p2, p3}, Le1/c;->L(Le1/c$a;Ljava/lang/String;J)V

    move-object v0, p6

    move-object v1, p0

    move-object v2, p1

    move-wide v3, p4

    move-wide v5, p2

    invoke-interface/range {v0 .. v6}, Le1/c;->d0(Le1/c$a;Ljava/lang/String;JJ)V

    return-void
.end method

.method private static synthetic t2(Le1/c$a;JILe1/c;)V
    .locals 0

    invoke-interface {p4, p0, p1, p2, p3}, Le1/c;->S(Le1/c$a;JI)V

    return-void
.end method

.method public static synthetic u0(Le1/c$a;Le1/c;)V
    .locals 0

    invoke-static {p0, p1}, Le1/m1;->L1(Le1/c$a;Le1/c;)V

    return-void
.end method

.method private static synthetic u1(Le1/c$a;Ljava/lang/String;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->i(Le1/c$a;Ljava/lang/String;)V

    return-void
.end method

.method private static synthetic u2(Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;Le1/c;)V
    .locals 0

    invoke-interface {p3, p0, p1, p2}, Le1/c;->T(Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V

    return-void
.end method

.method public static synthetic v0(Le1/c$a;Lv0/r;ILe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/m1;->X1(Le1/c$a;Lv0/r;ILe1/c;)V

    return-void
.end method

.method private static synthetic v1(Le1/c$a;Landroidx/media3/exoplayer/o;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->i0(Le1/c$a;Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method private static synthetic v2(Le1/c$a;Lv0/h0;Le1/c;)V
    .locals 6

    invoke-interface {p2, p0, p1}, Le1/c;->m0(Le1/c$a;Lv0/h0;)V

    iget v2, p1, Lv0/h0;->a:I

    iget v3, p1, Lv0/h0;->b:I

    iget v4, p1, Lv0/h0;->c:I

    iget v5, p1, Lv0/h0;->d:F

    move-object v0, p2

    move-object v1, p0

    invoke-interface/range {v0 .. v5}, Le1/c;->Y(Le1/c$a;IIIF)V

    return-void
.end method

.method public static synthetic w0(Le1/c$a;Lx0/b;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->G1(Le1/c$a;Lx0/b;Le1/c;)V

    return-void
.end method

.method private static synthetic w1(Le1/c$a;Landroidx/media3/exoplayer/o;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->p(Le1/c$a;Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method private static synthetic w2(Le1/c$a;FLe1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->h0(Le1/c$a;F)V

    return-void
.end method

.method public static synthetic x0(Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;Le1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/m1;->u2(Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;Le1/c;)V

    return-void
.end method

.method private static synthetic x1(Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;Le1/c;)V
    .locals 0

    invoke-interface {p3, p0, p1, p2}, Le1/c;->N(Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V

    return-void
.end method

.method private static synthetic x2(Le1/c$a;Le1/c;)V
    .locals 0

    invoke-interface {p1, p0}, Le1/c;->f(Le1/c$a;)V

    return-void
.end method

.method public static synthetic y0(Le1/c$a;FLe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/m1;->w2(Le1/c$a;FLe1/c;)V

    return-void
.end method

.method private static synthetic y1(Le1/c$a;JLe1/c;)V
    .locals 0

    invoke-interface {p3, p0, p1, p2}, Le1/c;->a0(Le1/c$a;J)V

    return-void
.end method

.method private synthetic y2(Lv0/w;Le1/c;Lv0/o;)V
    .locals 2

    new-instance v0, Le1/c$b;

    iget-object v1, p0, Le1/m1;->e:Landroid/util/SparseArray;

    invoke-direct {v0, p3, v1}, Le1/c$b;-><init>(Lv0/o;Landroid/util/SparseArray;)V

    invoke-interface {p2, p1, v0}, Le1/c;->e0(Lv0/w;Le1/c$b;)V

    return-void
.end method

.method public static synthetic z0(Le1/c$a;ZILe1/c;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/m1;->g2(Le1/c$a;ZILe1/c;)V

    return-void
.end method

.method private static synthetic z1(Le1/c$a;Ljava/lang/Exception;Le1/c;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Le1/c;->n0(Le1/c$a;Ljava/lang/Exception;)V

    return-void
.end method

.method private z2()V
    .locals 3

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/n0;

    invoke-direct {v1, v0}, Le1/n0;-><init>(Le1/c$a;)V

    const/16 v2, 0x404

    invoke-virtual {p0, v0, v2, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    iget-object v0, p0, Le1/m1;->f:Ly0/m;

    invoke-virtual {v0}, Ly0/m;->j()V

    return-void
.end method


# virtual methods
.method public final A(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V
    .locals 6

    invoke-direct {p0, p1, p2}, Le1/m1;->n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    new-instance p2, Le1/q0;

    move-object v0, p2

    move-object v1, p1

    move-object v2, p3

    move-object v3, p4

    move-object v4, p5

    move v5, p6

    invoke-direct/range {v0 .. v5}, Le1/q0;-><init>(Le1/c$a;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V

    const/16 p3, 0x3eb

    invoke-virtual {p0, p1, p3, p2}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method protected final A2(Le1/c$a;ILy0/m$a;)V
    .locals 1

    iget-object v0, p0, Le1/m1;->e:Landroid/util/SparseArray;

    invoke-virtual {v0, p2, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    iget-object p1, p0, Le1/m1;->f:Ly0/m;

    invoke-virtual {p1, p2, p3}, Ly0/m;->l(ILy0/m$a;)V

    return-void
.end method

.method public final B(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Le1/m1;->n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    new-instance p2, Le1/r0;

    invoke-direct {p2, p1, p3, p4}, Le1/r0;-><init>(Le1/c$a;Ln1/i;Ln1/j;)V

    const/16 p3, 0x3ea

    invoke-virtual {p0, p1, p3, p2}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final C(IJJ)V
    .locals 9

    invoke-direct {p0}, Le1/m1;->m1()Le1/c$a;

    move-result-object v7

    new-instance v8, Le1/z0;

    move-object v0, v8

    move-object v1, v7

    move v2, p1

    move-wide v3, p2

    move-wide v5, p4

    invoke-direct/range {v0 .. v6}, Le1/z0;-><init>(Le1/c$a;IJJ)V

    const/16 p1, 0x3ee

    invoke-virtual {p0, v7, p1, v8}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public D(Lv0/e0;)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/o;

    invoke-direct {v1, v0, p1}, Le1/o;-><init>(Le1/c$a;Lv0/e0;)V

    const/4 p1, 0x2

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public E(IZ)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/s;

    invoke-direct {v1, v0, p1, p2}, Le1/s;-><init>(Le1/c$a;IZ)V

    const/16 p1, 0x1e

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public F(Landroidx/media3/common/b;)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/v0;

    invoke-direct {v1, v0, p1}, Le1/v0;-><init>(Le1/c$a;Landroidx/media3/common/b;)V

    const/16 p1, 0xe

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final G(ILandroidx/media3/exoplayer/source/r$b;)V
    .locals 1

    invoke-direct {p0, p1, p2}, Le1/m1;->n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    new-instance p2, Le1/f1;

    invoke-direct {p2, p1}, Le1/f1;-><init>(Le1/c$a;)V

    const/16 v0, 0x3ff

    invoke-virtual {p0, p1, v0, p2}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public H(Lv0/w;Lv0/w$c;)V
    .locals 0

    return-void
.end method

.method public final I(Lv0/b0;I)V
    .locals 1

    iget-object p1, p0, Le1/m1;->d:Le1/m1$a;

    iget-object v0, p0, Le1/m1;->g:Lv0/w;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv0/w;

    invoke-virtual {p1, v0}, Le1/m1$a;->l(Lv0/w;)V

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object p1

    new-instance v0, Le1/l1;

    invoke-direct {v0, p1, p2}, Le1/l1;-><init>(Le1/c$a;I)V

    const/4 p2, 0x0

    invoke-virtual {p0, p1, p2, v0}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final J(ILandroidx/media3/exoplayer/source/r$b;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Le1/m1;->n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    new-instance p2, Le1/s0;

    invoke-direct {p2, p1, p3}, Le1/s0;-><init>(Le1/c$a;I)V

    const/16 p3, 0x3fe

    invoke-virtual {p0, p1, p3, p2}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public synthetic K(ILandroidx/media3/exoplayer/source/r$b;)V
    .locals 0

    invoke-static {p0, p1, p2}, Li1/e;->a(Landroidx/media3/exoplayer/drm/h;ILandroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method public final L(ILandroidx/media3/exoplayer/source/r$b;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Le1/m1;->n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    new-instance p2, Le1/m0;

    invoke-direct {p2, p1, p3}, Le1/m0;-><init>(Le1/c$a;Ln1/j;)V

    const/16 p3, 0x3ec

    invoke-virtual {p0, p1, p3, p2}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final M(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Le1/m1;->n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    new-instance p2, Le1/o0;

    invoke-direct {p2, p1, p3, p4}, Le1/o0;-><init>(Le1/c$a;Ln1/i;Ln1/j;)V

    const/16 p3, 0x3e8

    invoke-virtual {p0, p1, p3, p2}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final N(ILandroidx/media3/exoplayer/source/r$b;)V
    .locals 1

    invoke-direct {p0, p1, p2}, Le1/m1;->n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    new-instance p2, Le1/b1;

    invoke-direct {p2, p1}, Le1/b1;-><init>(Le1/c$a;)V

    const/16 v0, 0x402

    invoke-virtual {p0, p1, v0, p2}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final O(ILandroidx/media3/exoplayer/source/r$b;Ljava/lang/Exception;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Le1/m1;->n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    new-instance p2, Le1/t0;

    invoke-direct {p2, p1, p3}, Le1/t0;-><init>(Le1/c$a;Ljava/lang/Exception;)V

    const/16 p3, 0x400

    invoke-virtual {p0, p1, p3, p2}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public P(I)V
    .locals 0

    return-void
.end method

.method public final Q(ILandroidx/media3/exoplayer/source/r$b;)V
    .locals 1

    invoke-direct {p0, p1, p2}, Le1/m1;->n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    new-instance p2, Le1/d1;

    invoke-direct {p2, p1}, Le1/d1;-><init>(Le1/c$a;)V

    const/16 v0, 0x401

    invoke-virtual {p0, p1, v0, p2}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final R(ILandroidx/media3/exoplayer/source/r$b;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Le1/m1;->n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    new-instance p2, Le1/e1;

    invoke-direct {p2, p1, p3}, Le1/e1;-><init>(Le1/c$a;Ln1/j;)V

    const/16 p3, 0x3ed

    invoke-virtual {p0, p1, p3, p2}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public S(Le1/c;)V
    .locals 1

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Le1/m1;->f:Ly0/m;

    invoke-virtual {v0, p1}, Ly0/m;->c(Ljava/lang/Object;)V

    return-void
.end method

.method public T(Lv0/l;)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/b0;

    invoke-direct {v1, v0, p1}, Le1/b0;-><init>(Le1/c$a;Lv0/l;)V

    const/16 p1, 0x1d

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public U(Lv0/w;Landroid/os/Looper;)V
    .locals 2

    .prologue
    iget-object v0, p0, Le1/m1;->g:Lv0/w;

    if-eqz v0, :cond_1

    iget-object v0, p0, Le1/m1;->d:Le1/m1$a;

    invoke-static {v0}, Le1/m1$a;->a(Le1/m1$a;)Lcom/google/common/collect/ImmutableList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->isEmpty()Z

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
    invoke-static {v0}, Ly0/a;->g(Z)V

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv0/w;

    iput-object v0, p0, Le1/m1;->g:Lv0/w;

    iget-object v0, p0, Le1/m1;->a:Ly0/d;

    const/4 v1, 0x0

    invoke-interface {v0, p2, v1}, Ly0/d;->a(Landroid/os/Looper;Landroid/os/Handler$Callback;)Ly0/j;

    move-result-object v0

    iput-object v0, p0, Le1/m1;->h:Ly0/j;

    iget-object v0, p0, Le1/m1;->f:Ly0/m;

    new-instance v1, Le1/h;

    invoke-direct {v1, p0, p1}, Le1/h;-><init>(Le1/m1;Lv0/w;)V

    invoke-virtual {v0, p2, v1}, Ly0/m;->e(Landroid/os/Looper;Ly0/m$b;)Ly0/m;

    move-result-object p1

    iput-object p1, p0, Le1/m1;->f:Ly0/m;

    return-void
.end method

.method public V(Landroidx/media3/common/PlaybackException;)V
    .locals 2

    invoke-direct {p0, p1}, Le1/m1;->q1(Landroidx/media3/common/PlaybackException;)Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/r;

    invoke-direct {v1, v0, p1}, Le1/r;-><init>(Le1/c$a;Landroidx/media3/common/PlaybackException;)V

    const/16 p1, 0xa

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final W(ILandroidx/media3/exoplayer/source/r$b;)V
    .locals 1

    invoke-direct {p0, p1, p2}, Le1/m1;->n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    new-instance p2, Le1/y0;

    invoke-direct {p2, p1}, Le1/y0;-><init>(Le1/c$a;)V

    const/16 v0, 0x403

    invoke-virtual {p0, p1, v0, p2}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final X(Lv0/w$e;Lv0/w$e;I)V
    .locals 2

    .prologue
    const/4 v0, 0x1

    if-ne p3, v0, :cond_0

    const/4 v0, 0x0

    iput-boolean v0, p0, Le1/m1;->i:Z

    :cond_0
    iget-object v0, p0, Le1/m1;->d:Le1/m1$a;

    iget-object v1, p0, Le1/m1;->g:Lv0/w;

    invoke-static {v1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/w;

    invoke-virtual {v0, v1}, Le1/m1$a;->j(Lv0/w;)V

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/e0;

    invoke-direct {v1, v0, p3, p1, p2}, Le1/e0;-><init>(Le1/c$a;ILv0/w$e;Lv0/w$e;)V

    const/16 p1, 0xb

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final Y(Lv0/r;I)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/e;

    invoke-direct {v1, v0, p1, p2}, Le1/e;-><init>(Le1/c$a;Lv0/r;I)V

    const/4 p1, 0x1

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public Z(Lv0/w$b;)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/k1;

    invoke-direct {v1, v0, p1}, Le1/k1;-><init>(Le1/c$a;Lv0/w$b;)V

    const/16 p1, 0xd

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public a(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/c1;

    invoke-direct {v1, v0, p1}, Le1/c1;-><init>(Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    const/16 p1, 0x407

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public b(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/h1;

    invoke-direct {v1, v0, p1}, Le1/h1;-><init>(Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    const/16 p1, 0x408

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final c(Ljava/lang/Exception;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/j0;

    invoke-direct {v1, v0, p1}, Le1/j0;-><init>(Le1/c$a;Ljava/lang/Exception;)V

    const/16 p1, 0x3f6

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final d(Ljava/lang/String;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/p;

    invoke-direct {v1, v0, p1}, Le1/p;-><init>(Le1/c$a;Ljava/lang/String;)V

    const/16 p1, 0x3fb

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final e(Ljava/lang/String;JJ)V
    .locals 9

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v7

    new-instance v8, Le1/i0;

    move-object v0, v8

    move-object v1, v7

    move-object v2, p1

    move-wide v3, p4

    move-wide v5, p2

    invoke-direct/range {v0 .. v6}, Le1/i0;-><init>(Le1/c$a;Ljava/lang/String;JJ)V

    const/16 p1, 0x3f8

    invoke-virtual {p0, v7, p1, v8}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final f(Ljava/lang/String;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/j1;

    invoke-direct {v1, v0, p1}, Le1/j1;-><init>(Le1/c$a;Ljava/lang/String;)V

    const/16 p1, 0x3f4

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final g(Ljava/lang/String;JJ)V
    .locals 9

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v7

    new-instance v8, Le1/m;

    move-object v0, v8

    move-object v1, v7

    move-object v2, p1

    move-wide v3, p4

    move-wide v5, p2

    invoke-direct/range {v0 .. v6}, Le1/m;-><init>(Le1/c$a;Ljava/lang/String;JJ)V

    const/16 p1, 0x3f0

    invoke-virtual {p0, v7, p1, v8}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final h(Landroidx/media3/exoplayer/o;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/g1;

    invoke-direct {v1, v0, p1}, Le1/g1;-><init>(Le1/c$a;Landroidx/media3/exoplayer/o;)V

    const/16 p1, 0x3ef

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final i(Landroidx/media3/exoplayer/o;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/f0;

    invoke-direct {v1, v0, p1}, Le1/f0;-><init>(Le1/c$a;Landroidx/media3/exoplayer/o;)V

    const/16 p1, 0x3f7

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final j(Lv0/v;)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/d;

    invoke-direct {v1, v0, p1}, Le1/d;-><init>(Le1/c$a;Lv0/v;)V

    const/16 p1, 0xc

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method protected final j1()Le1/c$a;
    .locals 1

    iget-object v0, p0, Le1/m1;->d:Le1/m1$a;

    invoke-virtual {v0}, Le1/m1$a;->d()Landroidx/media3/exoplayer/source/r$b;

    move-result-object v0

    invoke-direct {p0, v0}, Le1/m1;->k1(Landroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object v0

    return-object v0
.end method

.method public final k(J)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/k;

    invoke-direct {v1, v0, p1, p2}, Le1/k;-><init>(Le1/c$a;J)V

    const/16 p1, 0x3f2

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final l(Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/d0;

    invoke-direct {v1, v0, p1, p2}, Le1/d0;-><init>(Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V

    const/16 p1, 0x3f1

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method protected final l1(Lv0/b0;ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;
    .locals 17

    .prologue
    move-object/from16 v0, p0

    move-object/from16 v4, p1

    move/from16 v5, p2

    invoke-virtual/range {p1 .. p1}, Lv0/b0;->q()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    move-object v6, v1

    goto :goto_0

    :cond_0
    move-object/from16 v6, p3

    :goto_0
    iget-object v1, v0, Le1/m1;->a:Ly0/d;

    invoke-interface {v1}, Ly0/d;->elapsedRealtime()J

    move-result-wide v2

    iget-object v1, v0, Le1/m1;->g:Lv0/w;

    invoke-interface {v1}, Lv0/w;->j()Lv0/b0;

    move-result-object v1

    invoke-virtual {v4, v1}, Lv0/b0;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, v0, Le1/m1;->g:Lv0/w;

    invoke-interface {v1}, Lv0/w;->t()I

    move-result v1

    if-ne v5, v1, :cond_1

    const/4 v1, 0x1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    const-wide/16 v7, 0x0

    if-eqz v6, :cond_2

    invoke-virtual {v6}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v9

    if-eqz v9, :cond_2

    if-eqz v1, :cond_5

    iget-object v1, v0, Le1/m1;->g:Lv0/w;

    invoke-interface {v1}, Lv0/w;->g()I

    move-result v1

    iget v9, v6, Landroidx/media3/exoplayer/source/r$b;->b:I

    if-ne v1, v9, :cond_5

    iget-object v1, v0, Le1/m1;->g:Lv0/w;

    invoke-interface {v1}, Lv0/w;->o()I

    move-result v1

    iget v9, v6, Landroidx/media3/exoplayer/source/r$b;->c:I

    if-ne v1, v9, :cond_5

    iget-object v1, v0, Le1/m1;->g:Lv0/w;

    invoke-interface {v1}, Lv0/w;->getCurrentPosition()J

    move-result-wide v7

    goto :goto_2

    :cond_2
    if-eqz v1, :cond_3

    iget-object v1, v0, Le1/m1;->g:Lv0/w;

    invoke-interface {v1}, Lv0/w;->p()J

    move-result-wide v7

    goto :goto_2

    :cond_3
    invoke-virtual/range {p1 .. p1}, Lv0/b0;->q()Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_2

    :cond_4
    iget-object v1, v0, Le1/m1;->c:Lv0/b0$c;

    invoke-virtual {v4, v5, v1}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    move-result-object v1

    invoke-virtual {v1}, Lv0/b0$c;->b()J

    move-result-wide v7

    :cond_5
    :goto_2
    iget-object v1, v0, Le1/m1;->d:Le1/m1$a;

    invoke-virtual {v1}, Le1/m1$a;->d()Landroidx/media3/exoplayer/source/r$b;

    move-result-object v11

    new-instance v16, Le1/c$a;

    iget-object v1, v0, Le1/m1;->g:Lv0/w;

    invoke-interface {v1}, Lv0/w;->j()Lv0/b0;

    move-result-object v9

    iget-object v1, v0, Le1/m1;->g:Lv0/w;

    invoke-interface {v1}, Lv0/w;->t()I

    move-result v10

    iget-object v1, v0, Le1/m1;->g:Lv0/w;

    invoke-interface {v1}, Lv0/w;->getCurrentPosition()J

    move-result-wide v12

    iget-object v1, v0, Le1/m1;->g:Lv0/w;

    invoke-interface {v1}, Lv0/w;->a()J

    move-result-wide v14

    move-object/from16 v1, v16

    move-object/from16 v4, p1

    move/from16 v5, p2

    invoke-direct/range {v1 .. v15}, Le1/c$a;-><init>(JLv0/b0;ILandroidx/media3/exoplayer/source/r$b;JLv0/b0;ILandroidx/media3/exoplayer/source/r$b;JJ)V

    return-object v16
.end method

.method public final m(Ljava/lang/Exception;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/g;

    invoke-direct {v1, v0, p1}, Le1/g;-><init>(Le1/c$a;Ljava/lang/Exception;)V

    const/16 p1, 0x406

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final n(Landroidx/media3/exoplayer/o;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->o1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/y;

    invoke-direct {v1, v0, p1}, Le1/y;-><init>(Le1/c$a;Landroidx/media3/exoplayer/o;)V

    const/16 p1, 0x3f5

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final o(IJ)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->o1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/q;

    invoke-direct {v1, v0, p1, p2, p3}, Le1/q;-><init>(Le1/c$a;IJ)V

    const/16 p1, 0x3fa

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public onCues(Ljava/util/List;)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/u;

    invoke-direct {v1, v0, p1}, Le1/u;-><init>(Le1/c$a;Ljava/util/List;)V

    const/16 p1, 0x1b

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final onIsLoadingChanged(Z)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/i1;

    invoke-direct {v1, v0, p1}, Le1/i1;-><init>(Le1/c$a;Z)V

    const/4 p1, 0x3

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public onIsPlayingChanged(Z)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/l;

    invoke-direct {v1, v0, p1}, Le1/l;-><init>(Le1/c$a;Z)V

    const/4 p1, 0x7

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final onPlayWhenReadyChanged(ZI)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/t;

    invoke-direct {v1, v0, p1, p2}, Le1/t;-><init>(Le1/c$a;ZI)V

    const/4 p1, 0x5

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final onPlaybackStateChanged(I)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/a0;

    invoke-direct {v1, v0, p1}, Le1/a0;-><init>(Le1/c$a;I)V

    const/4 p1, 0x4

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final onPlaybackSuppressionReasonChanged(I)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/n;

    invoke-direct {v1, v0, p1}, Le1/n;-><init>(Le1/c$a;I)V

    const/4 p1, 0x6

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final onPlayerError(Landroidx/media3/common/PlaybackException;)V
    .locals 2

    invoke-direct {p0, p1}, Le1/m1;->q1(Landroidx/media3/common/PlaybackException;)Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/x;

    invoke-direct {v1, v0, p1}, Le1/x;-><init>(Le1/c$a;Landroidx/media3/common/PlaybackException;)V

    const/16 p1, 0xa

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final onPlayerStateChanged(ZI)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/i;

    invoke-direct {v1, v0, p1, p2}, Le1/i;-><init>(Le1/c$a;ZI)V

    const/4 p1, -0x1

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public onRenderedFirstFrame()V
    .locals 0

    return-void
.end method

.method public final onSkipSilenceEnabledChanged(Z)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/a1;

    invoke-direct {v1, v0, p1}, Le1/a1;-><init>(Le1/c$a;Z)V

    const/16 p1, 0x17

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final onSurfaceSizeChanged(II)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/l0;

    invoke-direct {v1, v0, p1, p2}, Le1/l0;-><init>(Le1/c$a;II)V

    const/16 p1, 0x18

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final onVideoSizeChanged(Lv0/h0;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/w0;

    invoke-direct {v1, v0, p1}, Le1/w0;-><init>(Le1/c$a;Lv0/h0;)V

    const/16 p1, 0x19

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final onVolumeChanged(F)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/f;

    invoke-direct {v1, v0, p1}, Le1/f;-><init>(Le1/c$a;F)V

    const/16 p1, 0x16

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final p(Ljava/lang/Object;J)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/x0;

    invoke-direct {v1, v0, p1, p2, p3}, Le1/x0;-><init>(Le1/c$a;Ljava/lang/Object;J)V

    const/16 p1, 0x1a

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final q(Landroidx/media3/common/Metadata;)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/j;

    invoke-direct {v1, v0, p1}, Le1/j;-><init>(Le1/c$a;Landroidx/media3/common/Metadata;)V

    const/16 p1, 0x1c

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final r(Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/c0;

    invoke-direct {v1, v0, p1, p2}, Le1/c0;-><init>(Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V

    const/16 p1, 0x3f9

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public release()V
    .locals 2

    iget-object v0, p0, Le1/m1;->h:Ly0/j;

    invoke-static {v0}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly0/j;

    new-instance v1, Le1/g0;

    invoke-direct {v1, p0}, Le1/g0;-><init>(Le1/m1;)V

    invoke-interface {v0, v1}, Ly0/j;->f(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final s(Landroidx/media3/exoplayer/o;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->o1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/z;

    invoke-direct {v1, v0, p1}, Le1/z;-><init>(Le1/c$a;Landroidx/media3/exoplayer/o;)V

    const/16 p1, 0x3fc

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final t(Ljava/lang/Exception;)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/h0;

    invoke-direct {v1, v0, p1}, Le1/h0;-><init>(Le1/c$a;Ljava/lang/Exception;)V

    const/16 p1, 0x405

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public u(Lx0/b;)V
    .locals 2

    invoke-virtual {p0}, Le1/m1;->j1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/k0;

    invoke-direct {v1, v0, p1}, Le1/k0;-><init>(Le1/c$a;Lx0/b;)V

    const/16 p1, 0x1b

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final v(IJJ)V
    .locals 9

    invoke-direct {p0}, Le1/m1;->p1()Le1/c$a;

    move-result-object v7

    new-instance v8, Le1/p0;

    move-object v0, v8

    move-object v1, v7

    move v2, p1

    move-wide v3, p2

    move-wide v5, p4

    invoke-direct/range {v0 .. v6}, Le1/p0;-><init>(Le1/c$a;IJJ)V

    const/16 p1, 0x3f3

    invoke-virtual {p0, v7, p1, v8}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final w(JI)V
    .locals 2

    invoke-direct {p0}, Le1/m1;->o1()Le1/c$a;

    move-result-object v0

    new-instance v1, Le1/w;

    invoke-direct {v1, v0, p1, p2, p3}, Le1/w;-><init>(Le1/c$a;JI)V

    const/16 p1, 0x3fd

    invoke-virtual {p0, v0, p1, v1}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public x(Z)V
    .locals 0

    return-void
.end method

.method public final y(ILandroidx/media3/exoplayer/source/r$b;Ln1/i;Ln1/j;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Le1/m1;->n1(ILandroidx/media3/exoplayer/source/r$b;)Le1/c$a;

    move-result-object p1

    new-instance p2, Le1/u0;

    invoke-direct {p2, p1, p3, p4}, Le1/u0;-><init>(Le1/c$a;Ln1/i;Ln1/j;)V

    const/16 p3, 0x3e9

    invoke-virtual {p0, p1, p3, p2}, Le1/m1;->A2(Le1/c$a;ILy0/m$a;)V

    return-void
.end method

.method public final z(Ljava/util/List;Landroidx/media3/exoplayer/source/r$b;)V
    .locals 2

    iget-object v0, p0, Le1/m1;->d:Le1/m1$a;

    iget-object v1, p0, Le1/m1;->g:Lv0/w;

    invoke-static {v1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lv0/w;

    invoke-virtual {v0, p1, p2, v1}, Le1/m1$a;->k(Ljava/util/List;Landroidx/media3/exoplayer/source/r$b;Lv0/w;)V

    return-void
.end method
