.class final Landroidx/media3/exoplayer/y0$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/video/i;
.implements Landroidx/media3/exoplayer/audio/e;
.implements Lp1/h;
.implements Ll1/b;
.implements Landroid/view/SurfaceHolder$Callback;
.implements Landroid/view/TextureView$SurfaceTextureListener;
.implements Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView$b;
.implements Landroidx/media3/exoplayer/m$b;
.implements Landroidx/media3/exoplayer/b$b;
.implements Landroidx/media3/exoplayer/y2$b;
.implements Landroidx/media3/exoplayer/v$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
.end annotation


# instance fields
.field final synthetic b:Landroidx/media3/exoplayer/y0;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/y0;)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/y0;Landroidx/media3/exoplayer/y0$a;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/y0$d;-><init>(Landroidx/media3/exoplayer/y0;)V

    return-void
.end method

.method public static synthetic F(IZLv0/w$d;)V
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/media3/exoplayer/y0$d;->T(IZLv0/w$d;)V

    return-void
.end method

.method public static synthetic G(Ljava/util/List;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0$d;->N(Ljava/util/List;Lv0/w$d;)V

    return-void
.end method

.method public static synthetic H(Landroidx/media3/common/Metadata;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0$d;->Q(Landroidx/media3/common/Metadata;Lv0/w$d;)V

    return-void
.end method

.method public static synthetic I(Lx0/b;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0$d;->O(Lx0/b;Lv0/w$d;)V

    return-void
.end method

.method public static synthetic J(Lv0/h0;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0$d;->U(Lv0/h0;Lv0/w$d;)V

    return-void
.end method

.method public static synthetic K(Lv0/l;Lv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0$d;->S(Lv0/l;Lv0/w$d;)V

    return-void
.end method

.method public static synthetic L(ZLv0/w$d;)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/y0$d;->R(ZLv0/w$d;)V

    return-void
.end method

.method public static synthetic M(Landroidx/media3/exoplayer/y0$d;Lv0/w$d;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/y0$d;->P(Lv0/w$d;)V

    return-void
.end method

.method private static synthetic N(Ljava/util/List;Lv0/w$d;)V
    .locals 0

    invoke-interface {p1, p0}, Lv0/w$d;->onCues(Ljava/util/List;)V

    return-void
.end method

.method private static synthetic O(Lx0/b;Lv0/w$d;)V
    .locals 0

    invoke-interface {p1, p0}, Lv0/w$d;->u(Lx0/b;)V

    return-void
.end method

.method private synthetic P(Lv0/w$d;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->f0(Landroidx/media3/exoplayer/y0;)Landroidx/media3/common/b;

    move-result-object v0

    invoke-interface {p1, v0}, Lv0/w$d;->F(Landroidx/media3/common/b;)V

    return-void
.end method

.method private static synthetic Q(Landroidx/media3/common/Metadata;Lv0/w$d;)V
    .locals 0

    invoke-interface {p1, p0}, Lv0/w$d;->q(Landroidx/media3/common/Metadata;)V

    return-void
.end method

.method private static synthetic R(ZLv0/w$d;)V
    .locals 0

    invoke-interface {p1, p0}, Lv0/w$d;->onSkipSilenceEnabledChanged(Z)V

    return-void
.end method

.method private static synthetic S(Lv0/l;Lv0/w$d;)V
    .locals 0

    invoke-interface {p1, p0}, Lv0/w$d;->T(Lv0/l;)V

    return-void
.end method

.method private static synthetic T(IZLv0/w$d;)V
    .locals 0

    invoke-interface {p2, p0, p1}, Lv0/w$d;->E(IZ)V

    return-void
.end method

.method private static synthetic U(Lv0/h0;Lv0/w$d;)V
    .locals 0

    invoke-interface {p1, p0}, Lv0/w$d;->onVideoSizeChanged(Lv0/h0;)V

    return-void
.end method


# virtual methods
.method public A(Landroid/view/Surface;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/y0;->i0(Landroidx/media3/exoplayer/y0;Ljava/lang/Object;)V

    return-void
.end method

.method public B(IZ)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->A0(Landroidx/media3/exoplayer/y0;)Ly0/m;

    move-result-object v0

    new-instance v1, Landroidx/media3/exoplayer/f1;

    invoke-direct {v1, p1, p2}, Landroidx/media3/exoplayer/f1;-><init>(IZ)V

    const/16 p1, 0x1e

    invoke-virtual {v0, p1, v1}, Ly0/m;->l(ILy0/m$a;)V

    return-void
.end method

.method public C(Z)V
    .locals 0

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p1}, Landroidx/media3/exoplayer/y0;->s0(Landroidx/media3/exoplayer/y0;)V

    return-void
.end method

.method public D(F)V
    .locals 0

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p1}, Landroidx/media3/exoplayer/y0;->l0(Landroidx/media3/exoplayer/y0;)V

    return-void
.end method

.method public E(I)V
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/y0;->l()Z

    move-result v0

    iget-object v1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p1}, Landroidx/media3/exoplayer/y0;->m0(I)I

    move-result v2

    invoke-static {v1, v0, p1, v2}, Landroidx/media3/exoplayer/y0;->n0(Landroidx/media3/exoplayer/y0;ZII)V

    return-void
.end method

.method public a(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1}, Le1/a;->a(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    return-void
.end method

.method public b(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1}, Le1/a;->b(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    return-void
.end method

.method public c(Ljava/lang/Exception;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1}, Le1/a;->c(Ljava/lang/Exception;)V

    return-void
.end method

.method public d(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1}, Le1/a;->d(Ljava/lang/String;)V

    return-void
.end method

.method public e(Ljava/lang/String;JJ)V
    .locals 7

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v1

    move-object v2, p1

    move-wide v3, p2

    move-wide v5, p4

    invoke-interface/range {v1 .. v6}, Le1/a;->e(Ljava/lang/String;JJ)V

    return-void
.end method

.method public f(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1}, Le1/a;->f(Ljava/lang/String;)V

    return-void
.end method

.method public g(Ljava/lang/String;JJ)V
    .locals 7

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v1

    move-object v2, p1

    move-wide v3, p2

    move-wide v5, p4

    invoke-interface/range {v1 .. v6}, Le1/a;->g(Ljava/lang/String;JJ)V

    return-void
.end method

.method public h(Landroidx/media3/exoplayer/o;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/y0;->X(Landroidx/media3/exoplayer/y0;Landroidx/media3/exoplayer/o;)Landroidx/media3/exoplayer/o;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1}, Le1/a;->h(Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method public i(Landroidx/media3/exoplayer/o;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/y0;->w0(Landroidx/media3/exoplayer/y0;Landroidx/media3/exoplayer/o;)Landroidx/media3/exoplayer/o;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1}, Le1/a;->i(Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method public j(I)V
    .locals 2

    .prologue
    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p1}, Landroidx/media3/exoplayer/y0;->o0(Landroidx/media3/exoplayer/y0;)Landroidx/media3/exoplayer/y2;

    move-result-object p1

    invoke-static {p1}, Landroidx/media3/exoplayer/y0;->p0(Landroidx/media3/exoplayer/y2;)Lv0/l;

    move-result-object p1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->q0(Landroidx/media3/exoplayer/y0;)Lv0/l;

    move-result-object v0

    invoke-virtual {p1, v0}, Lv0/l;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/y0;->r0(Landroidx/media3/exoplayer/y0;Lv0/l;)Lv0/l;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->A0(Landroidx/media3/exoplayer/y0;)Ly0/m;

    move-result-object v0

    new-instance v1, Landroidx/media3/exoplayer/e1;

    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/e1;-><init>(Lv0/l;)V

    const/16 p1, 0x1d

    invoke-virtual {v0, p1, v1}, Ly0/m;->l(ILy0/m$a;)V

    :cond_0
    return-void
.end method

.method public k(J)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Le1/a;->k(J)V

    return-void
.end method

.method public l(Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/y0;->Y(Landroidx/media3/exoplayer/y0;Landroidx/media3/common/a;)Landroidx/media3/common/a;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Le1/a;->l(Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V

    return-void
.end method

.method public m(Ljava/lang/Exception;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1}, Le1/a;->m(Ljava/lang/Exception;)V

    return-void
.end method

.method public n(Landroidx/media3/exoplayer/o;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1}, Le1/a;->n(Landroidx/media3/exoplayer/o;)V

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroidx/media3/exoplayer/y0;->Y(Landroidx/media3/exoplayer/y0;Landroidx/media3/common/a;)Landroidx/media3/common/a;

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p1, v0}, Landroidx/media3/exoplayer/y0;->X(Landroidx/media3/exoplayer/y0;Landroidx/media3/exoplayer/o;)Landroidx/media3/exoplayer/o;

    return-void
.end method

.method public o(IJ)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1, p2, p3}, Le1/a;->o(IJ)V

    return-void
.end method

.method public onCues(Ljava/util/List;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->A0(Landroidx/media3/exoplayer/y0;)Ly0/m;

    move-result-object v0

    new-instance v1, Landroidx/media3/exoplayer/d1;

    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/d1;-><init>(Ljava/util/List;)V

    const/16 p1, 0x1b

    invoke-virtual {v0, p1, v1}, Ly0/m;->l(ILy0/m$a;)V

    return-void
.end method

.method public onSkipSilenceEnabledChanged(Z)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->Z(Landroidx/media3/exoplayer/y0;)Z

    move-result v0

    if-ne v0, p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/y0;->a0(Landroidx/media3/exoplayer/y0;Z)Z

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->A0(Landroidx/media3/exoplayer/y0;)Ly0/m;

    move-result-object v0

    new-instance v1, Landroidx/media3/exoplayer/i1;

    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/i1;-><init>(Z)V

    const/16 p1, 0x17

    invoke-virtual {v0, p1, v1}, Ly0/m;->l(ILy0/m$a;)V

    return-void
.end method

.method public onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/y0;->k0(Landroidx/media3/exoplayer/y0;Landroid/graphics/SurfaceTexture;)V

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p1, p2, p3}, Landroidx/media3/exoplayer/y0;->j0(Landroidx/media3/exoplayer/y0;II)V

    return-void
.end method

.method public onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z
    .locals 1

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroidx/media3/exoplayer/y0;->i0(Landroidx/media3/exoplayer/y0;Ljava/lang/Object;)V

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    const/4 v0, 0x0

    invoke-static {p1, v0, v0}, Landroidx/media3/exoplayer/y0;->j0(Landroidx/media3/exoplayer/y0;II)V

    const/4 p1, 0x1

    return p1
.end method

.method public onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V
    .locals 0

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p1, p2, p3}, Landroidx/media3/exoplayer/y0;->j0(Landroidx/media3/exoplayer/y0;II)V

    return-void
.end method

.method public onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V
    .locals 0

    return-void
.end method

.method public onVideoSizeChanged(Lv0/h0;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/y0;->z0(Landroidx/media3/exoplayer/y0;Lv0/h0;)Lv0/h0;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->A0(Landroidx/media3/exoplayer/y0;)Ly0/m;

    move-result-object v0

    new-instance v1, Landroidx/media3/exoplayer/g1;

    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/g1;-><init>(Lv0/h0;)V

    const/16 p1, 0x19

    invoke-virtual {v0, p1, v1}, Ly0/m;->l(ILy0/m$a;)V

    return-void
.end method

.method public p(Ljava/lang/Object;J)V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1, p2, p3}, Le1/a;->p(Ljava/lang/Object;J)V

    iget-object p2, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p2}, Landroidx/media3/exoplayer/y0;->B0(Landroidx/media3/exoplayer/y0;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, p1, :cond_0

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p1}, Landroidx/media3/exoplayer/y0;->A0(Landroidx/media3/exoplayer/y0;)Ly0/m;

    move-result-object p1

    new-instance p2, Landroidx/media3/exoplayer/h1;

    invoke-direct {p2}, Landroidx/media3/exoplayer/h1;-><init>()V

    const/16 p3, 0x1a

    invoke-virtual {p1, p3, p2}, Ly0/m;->l(ILy0/m$a;)V

    :cond_0
    return-void
.end method

.method public q(Landroidx/media3/common/Metadata;)V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->c0(Landroidx/media3/exoplayer/y0;)Landroidx/media3/common/b;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/b;->a()Landroidx/media3/common/b$b;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroidx/media3/common/b$b;->L(Landroidx/media3/common/Metadata;)Landroidx/media3/common/b$b;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/b$b;->I()Landroidx/media3/common/b;

    move-result-object v1

    invoke-static {v0, v1}, Landroidx/media3/exoplayer/y0;->d0(Landroidx/media3/exoplayer/y0;Landroidx/media3/common/b;)Landroidx/media3/common/b;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->e0(Landroidx/media3/exoplayer/y0;)Landroidx/media3/common/b;

    move-result-object v0

    iget-object v1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v1}, Landroidx/media3/exoplayer/y0;->f0(Landroidx/media3/exoplayer/y0;)Landroidx/media3/common/b;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/media3/common/b;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    iget-object v1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v1, v0}, Landroidx/media3/exoplayer/y0;->g0(Landroidx/media3/exoplayer/y0;Landroidx/media3/common/b;)Landroidx/media3/common/b;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->A0(Landroidx/media3/exoplayer/y0;)Ly0/m;

    move-result-object v0

    new-instance v1, Landroidx/media3/exoplayer/b1;

    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/b1;-><init>(Landroidx/media3/exoplayer/y0$d;)V

    const/16 v2, 0xe

    invoke-virtual {v0, v2, v1}, Ly0/m;->i(ILy0/m$a;)V

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->A0(Landroidx/media3/exoplayer/y0;)Ly0/m;

    move-result-object v0

    new-instance v1, Landroidx/media3/exoplayer/c1;

    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/c1;-><init>(Landroidx/media3/common/Metadata;)V

    const/16 p1, 0x1c

    invoke-virtual {v0, p1, v1}, Ly0/m;->i(ILy0/m$a;)V

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p1}, Landroidx/media3/exoplayer/y0;->A0(Landroidx/media3/exoplayer/y0;)Ly0/m;

    move-result-object p1

    invoke-virtual {p1}, Ly0/m;->f()V

    return-void
.end method

.method public r(Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/y0;->y0(Landroidx/media3/exoplayer/y0;Landroidx/media3/common/a;)Landroidx/media3/common/a;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Le1/a;->r(Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V

    return-void
.end method

.method public s(Landroidx/media3/exoplayer/o;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1}, Le1/a;->s(Landroidx/media3/exoplayer/o;)V

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroidx/media3/exoplayer/y0;->y0(Landroidx/media3/exoplayer/y0;Landroidx/media3/common/a;)Landroidx/media3/common/a;

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p1, v0}, Landroidx/media3/exoplayer/y0;->w0(Landroidx/media3/exoplayer/y0;Landroidx/media3/exoplayer/o;)Landroidx/media3/exoplayer/o;

    return-void
.end method

.method public surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 0

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p1, p3, p4}, Landroidx/media3/exoplayer/y0;->j0(Landroidx/media3/exoplayer/y0;II)V

    return-void
.end method

.method public surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->h0(Landroidx/media3/exoplayer/y0;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object p1

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/y0;->i0(Landroidx/media3/exoplayer/y0;Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 1

    .prologue
    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {p1}, Landroidx/media3/exoplayer/y0;->h0(Landroidx/media3/exoplayer/y0;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroidx/media3/exoplayer/y0;->i0(Landroidx/media3/exoplayer/y0;Ljava/lang/Object;)V

    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    const/4 v0, 0x0

    invoke-static {p1, v0, v0}, Landroidx/media3/exoplayer/y0;->j0(Landroidx/media3/exoplayer/y0;II)V

    return-void
.end method

.method public t(Ljava/lang/Exception;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1}, Le1/a;->t(Ljava/lang/Exception;)V

    return-void
.end method

.method public u(Lx0/b;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0, p1}, Landroidx/media3/exoplayer/y0;->b0(Landroidx/media3/exoplayer/y0;Lx0/b;)Lx0/b;

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->A0(Landroidx/media3/exoplayer/y0;)Ly0/m;

    move-result-object v0

    new-instance v1, Landroidx/media3/exoplayer/a1;

    invoke-direct {v1, p1}, Landroidx/media3/exoplayer/a1;-><init>(Lx0/b;)V

    const/16 p1, 0x1b

    invoke-virtual {v0, p1, v1}, Ly0/m;->l(ILy0/m$a;)V

    return-void
.end method

.method public v(IJJ)V
    .locals 7

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v1

    move v2, p1

    move-wide v3, p2

    move-wide v5, p4

    invoke-interface/range {v1 .. v6}, Le1/a;->v(IJJ)V

    return-void
.end method

.method public w(JI)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    invoke-static {v0}, Landroidx/media3/exoplayer/y0;->x0(Landroidx/media3/exoplayer/y0;)Le1/a;

    move-result-object v0

    invoke-interface {v0, p1, p2, p3}, Le1/a;->w(JI)V

    return-void
.end method

.method public x()V
    .locals 4

    iget-object v0, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    const/4 v1, -0x1

    const/4 v2, 0x3

    const/4 v3, 0x0

    invoke-static {v0, v3, v1, v2}, Landroidx/media3/exoplayer/y0;->n0(Landroidx/media3/exoplayer/y0;ZII)V

    return-void
.end method

.method public y(Landroid/view/Surface;)V
    .locals 1

    iget-object p1, p0, Landroidx/media3/exoplayer/y0$d;->b:Landroidx/media3/exoplayer/y0;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroidx/media3/exoplayer/y0;->i0(Landroidx/media3/exoplayer/y0;Ljava/lang/Object;)V

    return-void
.end method

.method public synthetic z(Z)V
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/u;->a(Landroidx/media3/exoplayer/v$a;Z)V

    return-void
.end method
