.class final Landroidx/media3/exoplayer/y0$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lt1/i;
.implements Lu1/a;
.implements Landroidx/media3/exoplayer/n2$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "e"
.end annotation


# instance fields
.field private b:Lt1/i;

.field private c:Lu1/a;

.field private d:Lt1/i;

.field private e:Lu1/a;


# direct methods
.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/y0$a;)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/y0$e;-><init>()V

    return-void
.end method


# virtual methods
.method public a(JJLandroidx/media3/common/a;Landroid/media/MediaFormat;)V
    .locals 8

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0$e;->d:Lt1/i;

    if-eqz v0, :cond_0

    move-wide v1, p1

    move-wide v3, p3

    move-object v5, p5

    move-object v6, p6

    invoke-interface/range {v0 .. v6}, Lt1/i;->a(JJLandroidx/media3/common/a;Landroid/media/MediaFormat;)V

    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/y0$e;->b:Lt1/i;

    if-eqz v1, :cond_1

    move-wide v2, p1

    move-wide v4, p3

    move-object v6, p5

    move-object v7, p6

    invoke-interface/range {v1 .. v7}, Lt1/i;->a(JJLandroidx/media3/common/a;Landroid/media/MediaFormat;)V

    :cond_1
    return-void
.end method

.method public handleMessage(ILjava/lang/Object;)V
    .locals 1

    .prologue
    const/4 v0, 0x7

    if-eq p1, v0, :cond_3

    const/16 v0, 0x8

    if-eq p1, v0, :cond_2

    const/16 v0, 0x2710

    if-eq p1, v0, :cond_0

    goto :goto_0

    :cond_0
    check-cast p2, Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;

    if-nez p2, :cond_1

    const/4 p1, 0x0

    iput-object p1, p0, Landroidx/media3/exoplayer/y0$e;->d:Lt1/i;

    iput-object p1, p0, Landroidx/media3/exoplayer/y0$e;->e:Lu1/a;

    goto :goto_0

    :cond_1
    invoke-virtual {p2}, Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;->getVideoFrameMetadataListener()Lt1/i;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/y0$e;->d:Lt1/i;

    invoke-virtual {p2}, Landroidx/media3/exoplayer/video/spherical/SphericalGLSurfaceView;->getCameraMotionListener()Lu1/a;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/y0$e;->e:Lu1/a;

    goto :goto_0

    :cond_2
    check-cast p2, Lu1/a;

    iput-object p2, p0, Landroidx/media3/exoplayer/y0$e;->c:Lu1/a;

    goto :goto_0

    :cond_3
    check-cast p2, Lt1/i;

    iput-object p2, p0, Landroidx/media3/exoplayer/y0$e;->b:Lt1/i;

    :goto_0
    return-void
.end method

.method public onCameraMotion(J[F)V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0$e;->e:Lu1/a;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1, p2, p3}, Lu1/a;->onCameraMotion(J[F)V

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/y0$e;->c:Lu1/a;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2, p3}, Lu1/a;->onCameraMotion(J[F)V

    :cond_1
    return-void
.end method

.method public onCameraMotionReset()V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/y0$e;->e:Lu1/a;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lu1/a;->onCameraMotionReset()V

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/y0$e;->c:Lu1/a;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lu1/a;->onCameraMotionReset()V

    :cond_1
    return-void
.end method
