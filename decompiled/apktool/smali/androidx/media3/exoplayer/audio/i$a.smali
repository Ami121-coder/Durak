.class abstract Landroidx/media3/exoplayer/audio/i$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# direct methods
.method public static a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)Landroidx/media3/exoplayer/audio/d;
    .locals 0

    .prologue
    invoke-static {p0, p1}, Lf1/u;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;)Z

    move-result p0

    if-nez p0, :cond_0

    sget-object p0, Landroidx/media3/exoplayer/audio/d;->d:Landroidx/media3/exoplayer/audio/d;

    return-object p0

    :cond_0
    new-instance p0, Landroidx/media3/exoplayer/audio/d$b;

    invoke-direct {p0}, Landroidx/media3/exoplayer/audio/d$b;-><init>()V

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/audio/d$b;->e(Z)Landroidx/media3/exoplayer/audio/d$b;

    move-result-object p0

    invoke-virtual {p0, p2}, Landroidx/media3/exoplayer/audio/d$b;->g(Z)Landroidx/media3/exoplayer/audio/d$b;

    move-result-object p0

    invoke-virtual {p0}, Landroidx/media3/exoplayer/audio/d$b;->d()Landroidx/media3/exoplayer/audio/d;

    move-result-object p0

    return-object p0
.end method
