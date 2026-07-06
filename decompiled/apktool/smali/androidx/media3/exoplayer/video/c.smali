.class public final synthetic Landroidx/media3/exoplayer/video/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroidx/media3/exoplayer/video/a$h;

.field public final synthetic c:Landroidx/media3/exoplayer/video/VideoSink$a;

.field public final synthetic d:Lv0/h0;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/video/a$h;Landroidx/media3/exoplayer/video/VideoSink$a;Lv0/h0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/video/c;->b:Landroidx/media3/exoplayer/video/a$h;

    iput-object p2, p0, Landroidx/media3/exoplayer/video/c;->c:Landroidx/media3/exoplayer/video/VideoSink$a;

    iput-object p3, p0, Landroidx/media3/exoplayer/video/c;->d:Lv0/h0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/video/c;->b:Landroidx/media3/exoplayer/video/a$h;

    iget-object v1, p0, Landroidx/media3/exoplayer/video/c;->c:Landroidx/media3/exoplayer/video/VideoSink$a;

    iget-object v2, p0, Landroidx/media3/exoplayer/video/c;->d:Lv0/h0;

    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/video/a$h;->y(Landroidx/media3/exoplayer/video/a$h;Landroidx/media3/exoplayer/video/VideoSink$a;Lv0/h0;)V

    return-void
.end method
