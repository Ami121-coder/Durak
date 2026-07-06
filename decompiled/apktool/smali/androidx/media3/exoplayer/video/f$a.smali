.class Landroidx/media3/exoplayer/video/f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/video/VideoSink$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/media3/exoplayer/video/f;->N(ZZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Landroidx/media3/exoplayer/video/f;


# direct methods
.method constructor <init>(Landroidx/media3/exoplayer/video/f;)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/video/f$a;->b:Landroidx/media3/exoplayer/video/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/video/VideoSink;)V
    .locals 0

    iget-object p1, p0, Landroidx/media3/exoplayer/video/f$a;->b:Landroidx/media3/exoplayer/video/f;

    invoke-static {p1}, Landroidx/media3/exoplayer/video/f;->J1(Landroidx/media3/exoplayer/video/f;)Landroid/view/Surface;

    move-result-object p1

    invoke-static {p1}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Landroidx/media3/exoplayer/video/f$a;->b:Landroidx/media3/exoplayer/video/f;

    invoke-static {p1}, Landroidx/media3/exoplayer/video/f;->K1(Landroidx/media3/exoplayer/video/f;)V

    return-void
.end method

.method public b(Landroidx/media3/exoplayer/video/VideoSink;Lv0/h0;)V
    .locals 0

    return-void
.end method

.method public c(Landroidx/media3/exoplayer/video/VideoSink;)V
    .locals 2

    iget-object p1, p0, Landroidx/media3/exoplayer/video/f$a;->b:Landroidx/media3/exoplayer/video/f;

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroidx/media3/exoplayer/video/f;->G2(II)V

    return-void
.end method
