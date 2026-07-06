.class abstract Landroidx/media3/exoplayer/y0$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# direct methods
.method public static a(Landroid/content/Context;Landroidx/media3/exoplayer/y0;ZLjava/lang/String;)Le1/s3;
    .locals 0

    .prologue
    invoke-static {p0}, Le1/q3;->s0(Landroid/content/Context;)Le1/q3;

    move-result-object p0

    if-nez p0, :cond_0

    const-string p0, "ExoPlayerImpl"

    const-string p1, "MediaMetricsService unavailable."

    invoke-static {p0, p1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p0, Le1/s3;

    invoke-static {}, Landroidx/media3/exoplayer/z0;->a()Landroid/media/metrics/LogSessionId;

    move-result-object p1

    invoke-direct {p0, p1, p3}, Le1/s3;-><init>(Landroid/media/metrics/LogSessionId;Ljava/lang/String;)V

    return-object p0

    :cond_0
    if-eqz p2, :cond_1

    invoke-virtual {p1, p0}, Landroidx/media3/exoplayer/y0;->C0(Le1/c;)V

    :cond_1
    new-instance p1, Le1/s3;

    invoke-virtual {p0}, Le1/q3;->z0()Landroid/media/metrics/LogSessionId;

    move-result-object p0

    invoke-direct {p1, p0, p3}, Le1/s3;-><init>(Landroid/media/metrics/LogSessionId;Ljava/lang/String;)V

    return-object p1
.end method
