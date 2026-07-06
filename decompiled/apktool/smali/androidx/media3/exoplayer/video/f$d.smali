.class final Landroidx/media3/exoplayer/video/f$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/mediacodec/h$d;
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/video/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
.end annotation


# instance fields
.field private final b:Landroid/os/Handler;

.field final synthetic c:Landroidx/media3/exoplayer/video/f;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/video/f;Landroidx/media3/exoplayer/mediacodec/h;)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/video/f$d;->c:Landroidx/media3/exoplayer/video/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p0}, Ly0/n0;->A(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/video/f$d;->b:Landroid/os/Handler;

    invoke-interface {p2, p0, p1}, Landroidx/media3/exoplayer/mediacodec/h;->e(Landroidx/media3/exoplayer/mediacodec/h$d;Landroid/os/Handler;)V

    return-void
.end method

.method private b(J)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f$d;->c:Landroidx/media3/exoplayer/video/f;

    iget-object v1, v0, Landroidx/media3/exoplayer/video/f;->n1:Landroidx/media3/exoplayer/video/f$d;

    if-ne p0, v1, :cond_2

    invoke-static {v0}, Landroidx/media3/exoplayer/video/f;->L1(Landroidx/media3/exoplayer/video/f;)Landroidx/media3/exoplayer/mediacodec/h;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const-wide v0, 0x7fffffffffffffffL

    cmp-long v0, p1, v0

    if-nez v0, :cond_1

    iget-object p1, p0, Landroidx/media3/exoplayer/video/f$d;->c:Landroidx/media3/exoplayer/video/f;

    invoke-static {p1}, Landroidx/media3/exoplayer/video/f;->M1(Landroidx/media3/exoplayer/video/f;)V

    goto :goto_0

    :cond_1
    :try_start_0
    iget-object v0, p0, Landroidx/media3/exoplayer/video/f$d;->c:Landroidx/media3/exoplayer/video/f;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/video/f;->o2(J)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    iget-object p2, p0, Landroidx/media3/exoplayer/video/f$d;->c:Landroidx/media3/exoplayer/video/f;

    invoke-static {p2, p1}, Landroidx/media3/exoplayer/video/f;->N1(Landroidx/media3/exoplayer/video/f;Landroidx/media3/exoplayer/ExoPlaybackException;)V

    :cond_2
    :goto_0
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/mediacodec/h;JJ)V
    .locals 0

    .prologue
    sget p1, Ly0/n0;->a:I

    const/16 p4, 0x1e

    if-ge p1, p4, :cond_0

    iget-object p1, p0, Landroidx/media3/exoplayer/video/f$d;->b:Landroid/os/Handler;

    const/16 p4, 0x20

    shr-long p4, p2, p4

    long-to-int p4, p4

    long-to-int p2, p2

    const/4 p3, 0x0

    invoke-static {p1, p3, p4, p2}, Landroid/os/Message;->obtain(Landroid/os/Handler;III)Landroid/os/Message;

    move-result-object p1

    iget-object p2, p0, Landroidx/media3/exoplayer/video/f$d;->b:Landroid/os/Handler;

    invoke-virtual {p2, p1}, Landroid/os/Handler;->sendMessageAtFrontOfQueue(Landroid/os/Message;)Z

    goto :goto_0

    :cond_0
    invoke-direct {p0, p2, p3}, Landroidx/media3/exoplayer/video/f$d;->b(J)V

    :goto_0
    return-void
.end method

.method public handleMessage(Landroid/os/Message;)Z
    .locals 2

    .prologue
    iget v0, p1, Landroid/os/Message;->what:I

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget v0, p1, Landroid/os/Message;->arg1:I

    iget p1, p1, Landroid/os/Message;->arg2:I

    invoke-static {v0, p1}, Ly0/n0;->g1(II)J

    move-result-wide v0

    invoke-direct {p0, v0, v1}, Landroidx/media3/exoplayer/video/f$d;->b(J)V

    const/4 p1, 0x1

    return p1
.end method
