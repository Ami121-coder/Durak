.class final Landroidx/media3/exoplayer/audio/l$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/audio/AudioSink$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/audio/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field final synthetic a:Landroidx/media3/exoplayer/audio/l;


# direct methods
.method private constructor <init>(Landroidx/media3/exoplayer/audio/l;)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/l$c;->a:Landroidx/media3/exoplayer/audio/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/exoplayer/audio/l;Landroidx/media3/exoplayer/audio/l$a;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/audio/l$c;-><init>(Landroidx/media3/exoplayer/audio/l;)V

    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/l$c;->a:Landroidx/media3/exoplayer/audio/l;

    invoke-static {v0}, Landroidx/media3/exoplayer/audio/l;->K1(Landroidx/media3/exoplayer/audio/l;)Landroidx/media3/exoplayer/audio/e$a;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/e$a;->o(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    return-void
.end method

.method public b(Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/l$c;->a:Landroidx/media3/exoplayer/audio/l;

    invoke-static {v0}, Landroidx/media3/exoplayer/audio/l;->K1(Landroidx/media3/exoplayer/audio/l;)Landroidx/media3/exoplayer/audio/e$a;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/e$a;->p(Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    return-void
.end method

.method public c(Ljava/lang/Exception;)V
    .locals 2

    const-string v0, "MediaCodecAudioRenderer"

    const-string v1, "Audio sink error"

    invoke-static {v0, v1, p1}, Ly0/n;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/l$c;->a:Landroidx/media3/exoplayer/audio/l;

    invoke-static {v0}, Landroidx/media3/exoplayer/audio/l;->K1(Landroidx/media3/exoplayer/audio/l;)Landroidx/media3/exoplayer/audio/e$a;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/e$a;->n(Ljava/lang/Exception;)V

    return-void
.end method

.method public d(J)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/l$c;->a:Landroidx/media3/exoplayer/audio/l;

    invoke-static {v0}, Landroidx/media3/exoplayer/audio/l;->K1(Landroidx/media3/exoplayer/audio/l;)Landroidx/media3/exoplayer/audio/e$a;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Landroidx/media3/exoplayer/audio/e$a;->H(J)V

    return-void
.end method

.method public e()V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/l$c;->a:Landroidx/media3/exoplayer/audio/l;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Landroidx/media3/exoplayer/audio/l;->J1(Landroidx/media3/exoplayer/audio/l;Z)Z

    return-void
.end method

.method public f()V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/l$c;->a:Landroidx/media3/exoplayer/audio/l;

    invoke-static {v0}, Landroidx/media3/exoplayer/audio/l;->M1(Landroidx/media3/exoplayer/audio/l;)Landroidx/media3/exoplayer/q2$a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroidx/media3/exoplayer/q2$a;->a()V

    :cond_0
    return-void
.end method

.method public g(IJJ)V
    .locals 7

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/l$c;->a:Landroidx/media3/exoplayer/audio/l;

    invoke-static {v0}, Landroidx/media3/exoplayer/audio/l;->K1(Landroidx/media3/exoplayer/audio/l;)Landroidx/media3/exoplayer/audio/e$a;

    move-result-object v1

    move v2, p1

    move-wide v3, p2

    move-wide v5, p4

    invoke-virtual/range {v1 .. v6}, Landroidx/media3/exoplayer/audio/e$a;->J(IJJ)V

    return-void
.end method

.method public h()V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/l$c;->a:Landroidx/media3/exoplayer/audio/l;

    invoke-static {v0}, Landroidx/media3/exoplayer/audio/l;->N1(Landroidx/media3/exoplayer/audio/l;)V

    return-void
.end method

.method public i()V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/l$c;->a:Landroidx/media3/exoplayer/audio/l;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/audio/l;->W1()V

    return-void
.end method

.method public j()V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/l$c;->a:Landroidx/media3/exoplayer/audio/l;

    invoke-static {v0}, Landroidx/media3/exoplayer/audio/l;->L1(Landroidx/media3/exoplayer/audio/l;)Landroidx/media3/exoplayer/q2$a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Landroidx/media3/exoplayer/q2$a;->b()V

    :cond_0
    return-void
.end method

.method public onSkipSilenceEnabledChanged(Z)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/l$c;->a:Landroidx/media3/exoplayer/audio/l;

    invoke-static {v0}, Landroidx/media3/exoplayer/audio/l;->K1(Landroidx/media3/exoplayer/audio/l;)Landroidx/media3/exoplayer/audio/e$a;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroidx/media3/exoplayer/audio/e$a;->I(Z)V

    return-void
.end method
