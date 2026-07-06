.class public final Landroidx/media3/exoplayer/audio/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/audio/DefaultAudioSink$d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/audio/i$b;,
        Landroidx/media3/exoplayer/audio/i$a;
    }
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private b:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/i;->a:Landroid/content/Context;

    return-void
.end method

.method private b(Landroid/content/Context;)Z
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/i;->b:Ljava/lang/Boolean;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    return p1

    :cond_0
    if-eqz p1, :cond_3

    const-string v0, "audio"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/media/AudioManager;

    if-eqz p1, :cond_2

    const-string v0, "offloadVariableRateSupported"

    invoke-virtual {p1, v0}, Landroid/media/AudioManager;->getParameters(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    const-string v0, "offloadVariableRateSupported=1"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/i;->b:Ljava/lang/Boolean;

    goto :goto_1

    :cond_2
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/i;->b:Ljava/lang/Boolean;

    goto :goto_1

    :cond_3
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/i;->b:Ljava/lang/Boolean;

    :goto_1
    iget-object p1, p0, Landroidx/media3/exoplayer/audio/i;->b:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    return p1
.end method


# virtual methods
.method public a(Landroidx/media3/common/a;Lv0/b;)Landroidx/media3/exoplayer/audio/d;
    .locals 4

    .prologue
    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    sget v0, Ly0/n0;->a:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_5

    iget v1, p1, Landroidx/media3/common/a;->C:I

    const/4 v2, -0x1

    if-ne v1, v2, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p0, Landroidx/media3/exoplayer/audio/i;->a:Landroid/content/Context;

    invoke-direct {p0, v1}, Landroidx/media3/exoplayer/audio/i;->b(Landroid/content/Context;)Z

    move-result v1

    iget-object v2, p1, Landroidx/media3/common/a;->n:Ljava/lang/String;

    invoke-static {v2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    iget-object v3, p1, Landroidx/media3/common/a;->j:Ljava/lang/String;

    invoke-static {v2, v3}, Lv0/u;->d(Ljava/lang/String;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_4

    invoke-static {v2}, Ly0/n0;->J(I)I

    move-result v3

    if-ge v0, v3, :cond_1

    goto :goto_0

    :cond_1
    iget v3, p1, Landroidx/media3/common/a;->B:I

    invoke-static {v3}, Ly0/n0;->L(I)I

    move-result v3

    if-nez v3, :cond_2

    sget-object p1, Landroidx/media3/exoplayer/audio/d;->d:Landroidx/media3/exoplayer/audio/d;

    return-object p1

    :cond_2
    :try_start_0
    iget p1, p1, Landroidx/media3/common/a;->C:I

    invoke-static {p1, v3, v2}, Ly0/n0;->K(III)Landroid/media/AudioFormat;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    const/16 v2, 0x1f

    if-lt v0, v2, :cond_3

    invoke-virtual {p2}, Lv0/b;->a()Lv0/b$d;

    move-result-object p2

    iget-object p2, p2, Lv0/b$d;->a:Landroid/media/AudioAttributes;

    invoke-static {p1, p2, v1}, Landroidx/media3/exoplayer/audio/i$b;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)Landroidx/media3/exoplayer/audio/d;

    move-result-object p1

    return-object p1

    :cond_3
    invoke-virtual {p2}, Lv0/b;->a()Lv0/b$d;

    move-result-object p2

    iget-object p2, p2, Lv0/b$d;->a:Landroid/media/AudioAttributes;

    invoke-static {p1, p2, v1}, Landroidx/media3/exoplayer/audio/i$a;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)Landroidx/media3/exoplayer/audio/d;

    move-result-object p1

    return-object p1

    :catch_0
    sget-object p1, Landroidx/media3/exoplayer/audio/d;->d:Landroidx/media3/exoplayer/audio/d;

    return-object p1

    :cond_4
    :goto_0
    sget-object p1, Landroidx/media3/exoplayer/audio/d;->d:Landroidx/media3/exoplayer/audio/d;

    return-object p1

    :cond_5
    :goto_1
    sget-object p1, Landroidx/media3/exoplayer/audio/d;->d:Landroidx/media3/exoplayer/audio/d;

    return-object p1
.end method
