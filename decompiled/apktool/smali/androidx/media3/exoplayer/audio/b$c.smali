.class final Landroidx/media3/exoplayer/audio/b$c;
.super Landroid/media/AudioDeviceCallback;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/audio/b;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/audio/b;)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/b$c;->a:Landroidx/media3/exoplayer/audio/b;

    invoke-direct {p0}, Landroid/media/AudioDeviceCallback;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/b;Landroidx/media3/exoplayer/audio/b$a;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/b$c;-><init>(Landroidx/media3/exoplayer/audio/b;)V

    return-void
.end method


# virtual methods
.method public onAudioDevicesAdded([Landroid/media/AudioDeviceInfo;)V
    .locals 3

    iget-object p1, p0, Landroidx/media3/exoplayer/audio/b$c;->a:Landroidx/media3/exoplayer/audio/b;

    invoke-static {p1}, Landroidx/media3/exoplayer/audio/b;->e(Landroidx/media3/exoplayer/audio/b;)Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Landroidx/media3/exoplayer/audio/b$c;->a:Landroidx/media3/exoplayer/audio/b;

    invoke-static {v1}, Landroidx/media3/exoplayer/audio/b;->a(Landroidx/media3/exoplayer/audio/b;)Lv0/b;

    move-result-object v1

    iget-object v2, p0, Landroidx/media3/exoplayer/audio/b$c;->a:Landroidx/media3/exoplayer/audio/b;

    invoke-static {v2}, Landroidx/media3/exoplayer/audio/b;->b(Landroidx/media3/exoplayer/audio/b;)Landroidx/media3/exoplayer/audio/c;

    move-result-object v2

    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/audio/a;->g(Landroid/content/Context;Lv0/b;Landroidx/media3/exoplayer/audio/c;)Landroidx/media3/exoplayer/audio/a;

    move-result-object v0

    invoke-static {p1, v0}, Landroidx/media3/exoplayer/audio/b;->d(Landroidx/media3/exoplayer/audio/b;Landroidx/media3/exoplayer/audio/a;)V

    return-void
.end method

.method public onAudioDevicesRemoved([Landroid/media/AudioDeviceInfo;)V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/b$c;->a:Landroidx/media3/exoplayer/audio/b;

    invoke-static {v0}, Landroidx/media3/exoplayer/audio/b;->b(Landroidx/media3/exoplayer/audio/b;)Landroidx/media3/exoplayer/audio/c;

    move-result-object v0

    invoke-static {p1, v0}, Ly0/n0;->r([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Landroidx/media3/exoplayer/audio/b$c;->a:Landroidx/media3/exoplayer/audio/b;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroidx/media3/exoplayer/audio/b;->c(Landroidx/media3/exoplayer/audio/b;Landroidx/media3/exoplayer/audio/c;)Landroidx/media3/exoplayer/audio/c;

    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/b$c;->a:Landroidx/media3/exoplayer/audio/b;

    invoke-static {p1}, Landroidx/media3/exoplayer/audio/b;->e(Landroidx/media3/exoplayer/audio/b;)Landroid/content/Context;

    move-result-object v0

    iget-object v1, p0, Landroidx/media3/exoplayer/audio/b$c;->a:Landroidx/media3/exoplayer/audio/b;

    invoke-static {v1}, Landroidx/media3/exoplayer/audio/b;->a(Landroidx/media3/exoplayer/audio/b;)Lv0/b;

    move-result-object v1

    iget-object v2, p0, Landroidx/media3/exoplayer/audio/b$c;->a:Landroidx/media3/exoplayer/audio/b;

    invoke-static {v2}, Landroidx/media3/exoplayer/audio/b;->b(Landroidx/media3/exoplayer/audio/b;)Landroidx/media3/exoplayer/audio/c;

    move-result-object v2

    invoke-static {v0, v1, v2}, Landroidx/media3/exoplayer/audio/a;->g(Landroid/content/Context;Lv0/b;Landroidx/media3/exoplayer/audio/c;)Landroidx/media3/exoplayer/audio/a;

    move-result-object v0

    invoke-static {p1, v0}, Landroidx/media3/exoplayer/audio/b;->d(Landroidx/media3/exoplayer/audio/b;Landroidx/media3/exoplayer/audio/a;)V

    return-void
.end method
