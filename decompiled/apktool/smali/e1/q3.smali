.class public final Le1/q3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le1/c;
.implements Le1/r3$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le1/q3$b;,
        Le1/q3$a;
    }
.end annotation


# instance fields
.field private A:Z

.field private final a:Landroid/content/Context;

.field private final b:Le1/r3;

.field private final c:Landroid/media/metrics/PlaybackSession;

.field private final d:J

.field private final e:Lv0/b0$c;

.field private final f:Lv0/b0$b;

.field private final g:Ljava/util/HashMap;

.field private final h:Ljava/util/HashMap;

.field private i:Ljava/lang/String;

.field private j:Landroid/media/metrics/PlaybackMetrics$Builder;

.field private k:I

.field private l:I

.field private m:I

.field private n:Landroidx/media3/common/PlaybackException;

.field private o:Le1/q3$b;

.field private p:Le1/q3$b;

.field private q:Le1/q3$b;

.field private r:Landroidx/media3/common/a;

.field private s:Landroidx/media3/common/a;

.field private t:Landroidx/media3/common/a;

.field private u:Z

.field private v:I

.field private w:Z

.field private x:I

.field private y:I

.field private z:I


# direct methods
.method private constructor <init>(Landroid/content/Context;Landroid/media/metrics/PlaybackSession;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Le1/q3;->a:Landroid/content/Context;

    iput-object p2, p0, Le1/q3;->c:Landroid/media/metrics/PlaybackSession;

    new-instance p1, Lv0/b0$c;

    invoke-direct {p1}, Lv0/b0$c;-><init>()V

    iput-object p1, p0, Le1/q3;->e:Lv0/b0$c;

    new-instance p1, Lv0/b0$b;

    invoke-direct {p1}, Lv0/b0$b;-><init>()V

    iput-object p1, p0, Le1/q3;->f:Lv0/b0$b;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Le1/q3;->h:Ljava/util/HashMap;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Le1/q3;->g:Ljava/util/HashMap;

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide p1

    iput-wide p1, p0, Le1/q3;->d:J

    const/4 p1, 0x0

    iput p1, p0, Le1/q3;->l:I

    iput p1, p0, Le1/q3;->m:I

    new-instance p1, Le1/o1;

    invoke-direct {p1}, Le1/o1;-><init>()V

    iput-object p1, p0, Le1/q3;->b:Le1/r3;

    invoke-interface {p1, p0}, Le1/r3;->b(Le1/r3$a;)V

    return-void
.end method

.method private static A0(Landroid/content/Context;)I
    .locals 0

    .prologue
    invoke-static {p0}, Ly0/s;->d(Landroid/content/Context;)Ly0/s;

    move-result-object p0

    invoke-virtual {p0}, Ly0/s;->f()I

    move-result p0

    packed-switch p0, :pswitch_data_0

    :pswitch_0
    const/4 p0, 0x1

    return p0

    :pswitch_1
    const/4 p0, 0x7

    return p0

    :pswitch_2
    const/16 p0, 0x8

    return p0

    :pswitch_3
    const/4 p0, 0x3

    return p0

    :pswitch_4
    const/4 p0, 0x6

    return p0

    :pswitch_5
    const/4 p0, 0x5

    return p0

    :pswitch_6
    const/4 p0, 0x4

    return p0

    :pswitch_7
    const/4 p0, 0x2

    return p0

    :pswitch_8
    const/16 p0, 0x9

    return p0

    :pswitch_9
    const/4 p0, 0x0

    return p0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method private static B0(Lv0/r;)I
    .locals 2

    .prologue
    iget-object p0, p0, Lv0/r;->b:Lv0/r$h;

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return p0

    :cond_0
    iget-object v0, p0, Lv0/r$h;->a:Landroid/net/Uri;

    iget-object p0, p0, Lv0/r$h;->b:Ljava/lang/String;

    invoke-static {v0, p0}, Ly0/n0;->r0(Landroid/net/Uri;Ljava/lang/String;)I

    move-result p0

    if-eqz p0, :cond_3

    const/4 v0, 0x1

    if-eq p0, v0, :cond_2

    const/4 v1, 0x2

    if-eq p0, v1, :cond_1

    return v0

    :cond_1
    const/4 p0, 0x4

    return p0

    :cond_2
    const/4 p0, 0x5

    return p0

    :cond_3
    const/4 p0, 0x3

    return p0
.end method

.method private static C0(I)I
    .locals 3

    .prologue
    const/4 v0, 0x2

    const/4 v1, 0x1

    if-eq p0, v1, :cond_2

    const/4 v2, 0x3

    if-eq p0, v0, :cond_1

    if-eq p0, v2, :cond_0

    return v1

    :cond_0
    const/4 p0, 0x4

    return p0

    :cond_1
    return v2

    :cond_2
    return v0
.end method

.method private D0(Le1/c$b;)V
    .locals 4

    .prologue
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p1}, Le1/c$b;->d()I

    move-result v1

    if-ge v0, v1, :cond_2

    invoke-virtual {p1, v0}, Le1/c$b;->b(I)I

    move-result v1

    invoke-virtual {p1, v1}, Le1/c$b;->c(I)Le1/c$a;

    move-result-object v2

    if-nez v1, :cond_0

    iget-object v1, p0, Le1/q3;->b:Le1/r3;

    invoke-interface {v1, v2}, Le1/r3;->c(Le1/c$a;)V

    goto :goto_1

    :cond_0
    const/16 v3, 0xb

    if-ne v1, v3, :cond_1

    iget-object v1, p0, Le1/q3;->b:Le1/r3;

    iget v3, p0, Le1/q3;->k:I

    invoke-interface {v1, v2, v3}, Le1/r3;->e(Le1/c$a;I)V

    goto :goto_1

    :cond_1
    iget-object v1, p0, Le1/q3;->b:Le1/r3;

    invoke-interface {v1, v2}, Le1/r3;->f(Le1/c$a;)V

    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method private E0(J)V
    .locals 4

    .prologue
    iget-object v0, p0, Le1/q3;->a:Landroid/content/Context;

    invoke-static {v0}, Le1/q3;->A0(Landroid/content/Context;)I

    move-result v0

    iget v1, p0, Le1/q3;->m:I

    if-eq v0, v1, :cond_0

    iput v0, p0, Le1/q3;->m:I

    iget-object v1, p0, Le1/q3;->c:Landroid/media/metrics/PlaybackSession;

    invoke-static {}, Le1/a2;->a()Landroid/media/metrics/NetworkEvent$Builder;

    move-result-object v2

    invoke-static {v2, v0}, Le1/e2;->a(Landroid/media/metrics/NetworkEvent$Builder;I)Landroid/media/metrics/NetworkEvent$Builder;

    move-result-object v0

    iget-wide v2, p0, Le1/q3;->d:J

    sub-long/2addr p1, v2

    invoke-static {v0, p1, p2}, Le1/f2;->a(Landroid/media/metrics/NetworkEvent$Builder;J)Landroid/media/metrics/NetworkEvent$Builder;

    move-result-object p1

    invoke-static {p1}, Le1/g2;->a(Landroid/media/metrics/NetworkEvent$Builder;)Landroid/media/metrics/NetworkEvent;

    move-result-object p1

    invoke-static {v1, p1}, Le1/h2;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/NetworkEvent;)V

    :cond_0
    return-void
.end method

.method private F0(J)V
    .locals 7

    .prologue
    iget-object v0, p0, Le1/q3;->n:Landroidx/media3/common/PlaybackException;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Le1/q3;->a:Landroid/content/Context;

    iget v2, p0, Le1/q3;->v:I

    const/4 v3, 0x4

    const/4 v4, 0x1

    if-ne v2, v3, :cond_1

    move v2, v4

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    invoke-static {v0, v1, v2}, Le1/q3;->x0(Landroidx/media3/common/PlaybackException;Landroid/content/Context;Z)Le1/q3$a;

    move-result-object v1

    iget-object v2, p0, Le1/q3;->c:Landroid/media/metrics/PlaybackSession;

    invoke-static {}, Le1/w2;->a()Landroid/media/metrics/PlaybackErrorEvent$Builder;

    move-result-object v3

    iget-wide v5, p0, Le1/q3;->d:J

    sub-long/2addr p1, v5

    invoke-static {v3, p1, p2}, Le1/n2;->a(Landroid/media/metrics/PlaybackErrorEvent$Builder;J)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    move-result-object p1

    iget p2, v1, Le1/q3$a;->a:I

    invoke-static {p1, p2}, Le1/o2;->a(Landroid/media/metrics/PlaybackErrorEvent$Builder;I)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    move-result-object p1

    iget p2, v1, Le1/q3$a;->b:I

    invoke-static {p1, p2}, Le1/p2;->a(Landroid/media/metrics/PlaybackErrorEvent$Builder;I)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    move-result-object p1

    invoke-static {p1, v0}, Le1/q2;->a(Landroid/media/metrics/PlaybackErrorEvent$Builder;Ljava/lang/Exception;)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    move-result-object p1

    invoke-static {p1}, Le1/r2;->a(Landroid/media/metrics/PlaybackErrorEvent$Builder;)Landroid/media/metrics/PlaybackErrorEvent;

    move-result-object p1

    invoke-static {v2, p1}, Le1/s2;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackErrorEvent;)V

    iput-boolean v4, p0, Le1/q3;->A:Z

    const/4 p1, 0x0

    iput-object p1, p0, Le1/q3;->n:Landroidx/media3/common/PlaybackException;

    return-void
.end method

.method private G0(Lv0/w;Le1/c$b;J)V
    .locals 3

    .prologue
    invoke-interface {p1}, Lv0/w;->s()I

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x0

    if-eq v0, v1, :cond_0

    iput-boolean v2, p0, Le1/q3;->u:Z

    :cond_0
    invoke-interface {p1}, Lv0/w;->c()Landroidx/media3/common/PlaybackException;

    move-result-object v0

    const/4 v1, 0x1

    if-nez v0, :cond_1

    iput-boolean v2, p0, Le1/q3;->w:Z

    goto :goto_0

    :cond_1
    const/16 v0, 0xa

    invoke-virtual {p2, v0}, Le1/c$b;->a(I)Z

    move-result p2

    if-eqz p2, :cond_2

    iput-boolean v1, p0, Le1/q3;->w:Z

    :cond_2
    :goto_0
    invoke-direct {p0, p1}, Le1/q3;->O0(Lv0/w;)I

    move-result p1

    iget p2, p0, Le1/q3;->l:I

    if-eq p2, p1, :cond_3

    iput p1, p0, Le1/q3;->l:I

    iput-boolean v1, p0, Le1/q3;->A:Z

    iget-object p1, p0, Le1/q3;->c:Landroid/media/metrics/PlaybackSession;

    invoke-static {}, Le1/h3;->a()Landroid/media/metrics/PlaybackStateEvent$Builder;

    move-result-object p2

    iget v0, p0, Le1/q3;->l:I

    invoke-static {p2, v0}, Le1/c3;->a(Landroid/media/metrics/PlaybackStateEvent$Builder;I)Landroid/media/metrics/PlaybackStateEvent$Builder;

    move-result-object p2

    iget-wide v0, p0, Le1/q3;->d:J

    sub-long/2addr p3, v0

    invoke-static {p2, p3, p4}, Le1/d3;->a(Landroid/media/metrics/PlaybackStateEvent$Builder;J)Landroid/media/metrics/PlaybackStateEvent$Builder;

    move-result-object p2

    invoke-static {p2}, Le1/e3;->a(Landroid/media/metrics/PlaybackStateEvent$Builder;)Landroid/media/metrics/PlaybackStateEvent;

    move-result-object p2

    invoke-static {p1, p2}, Le1/f3;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackStateEvent;)V

    :cond_3
    return-void
.end method

.method private H0(Lv0/w;Le1/c$b;J)V
    .locals 3

    .prologue
    const/4 v0, 0x2

    invoke-virtual {p2, v0}, Le1/c$b;->a(I)Z

    move-result p2

    const/4 v1, 0x0

    if-eqz p2, :cond_3

    invoke-interface {p1}, Lv0/w;->e()Lv0/e0;

    move-result-object p1

    invoke-virtual {p1, v0}, Lv0/e0;->b(I)Z

    move-result p2

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lv0/e0;->b(I)Z

    move-result v0

    const/4 v2, 0x3

    invoke-virtual {p1, v2}, Lv0/e0;->b(I)Z

    move-result p1

    if-nez p2, :cond_0

    if-nez v0, :cond_0

    if-eqz p1, :cond_3

    :cond_0
    const/4 v2, 0x0

    if-nez p2, :cond_1

    invoke-direct {p0, p3, p4, v1, v2}, Le1/q3;->M0(JLandroidx/media3/common/a;I)V

    :cond_1
    if-nez v0, :cond_2

    invoke-direct {p0, p3, p4, v1, v2}, Le1/q3;->I0(JLandroidx/media3/common/a;I)V

    :cond_2
    if-nez p1, :cond_3

    invoke-direct {p0, p3, p4, v1, v2}, Le1/q3;->K0(JLandroidx/media3/common/a;I)V

    :cond_3
    iget-object p1, p0, Le1/q3;->o:Le1/q3$b;

    invoke-direct {p0, p1}, Le1/q3;->r0(Le1/q3$b;)Z

    move-result p1

    if-eqz p1, :cond_4

    iget-object p1, p0, Le1/q3;->o:Le1/q3$b;

    iget-object p2, p1, Le1/q3$b;->a:Landroidx/media3/common/a;

    iget v0, p2, Landroidx/media3/common/a;->u:I

    const/4 v2, -0x1

    if-eq v0, v2, :cond_4

    iget p1, p1, Le1/q3$b;->b:I

    invoke-direct {p0, p3, p4, p2, p1}, Le1/q3;->M0(JLandroidx/media3/common/a;I)V

    iput-object v1, p0, Le1/q3;->o:Le1/q3$b;

    :cond_4
    iget-object p1, p0, Le1/q3;->p:Le1/q3$b;

    invoke-direct {p0, p1}, Le1/q3;->r0(Le1/q3$b;)Z

    move-result p1

    if-eqz p1, :cond_5

    iget-object p1, p0, Le1/q3;->p:Le1/q3$b;

    iget-object p2, p1, Le1/q3$b;->a:Landroidx/media3/common/a;

    iget p1, p1, Le1/q3$b;->b:I

    invoke-direct {p0, p3, p4, p2, p1}, Le1/q3;->I0(JLandroidx/media3/common/a;I)V

    iput-object v1, p0, Le1/q3;->p:Le1/q3$b;

    :cond_5
    iget-object p1, p0, Le1/q3;->q:Le1/q3$b;

    invoke-direct {p0, p1}, Le1/q3;->r0(Le1/q3$b;)Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, p0, Le1/q3;->q:Le1/q3$b;

    iget-object p2, p1, Le1/q3$b;->a:Landroidx/media3/common/a;

    iget p1, p1, Le1/q3$b;->b:I

    invoke-direct {p0, p3, p4, p2, p1}, Le1/q3;->K0(JLandroidx/media3/common/a;I)V

    iput-object v1, p0, Le1/q3;->q:Le1/q3$b;

    :cond_6
    return-void
.end method

.method private I0(JLandroidx/media3/common/a;I)V
    .locals 6

    .prologue
    iget-object v0, p0, Le1/q3;->s:Landroidx/media3/common/a;

    invoke-static {v0, p3}, Ly0/n0;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Le1/q3;->s:Landroidx/media3/common/a;

    if-nez v0, :cond_1

    if-nez p4, :cond_1

    const/4 p4, 0x1

    :cond_1
    move v5, p4

    iput-object p3, p0, Le1/q3;->s:Landroidx/media3/common/a;

    const/4 v1, 0x0

    move-object v0, p0

    move-wide v2, p1

    move-object v4, p3

    invoke-direct/range {v0 .. v5}, Le1/q3;->N0(IJLandroidx/media3/common/a;I)V

    return-void
.end method

.method private J0(Lv0/w;Le1/c$b;)V
    .locals 2

    .prologue
    const/4 v0, 0x0

    invoke-virtual {p2, v0}, Le1/c$b;->a(I)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p2, v0}, Le1/c$b;->c(I)Le1/c$a;

    move-result-object v0

    iget-object v1, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    if-eqz v1, :cond_0

    iget-object v1, v0, Le1/c$a;->b:Lv0/b0;

    iget-object v0, v0, Le1/c$a;->d:Landroidx/media3/exoplayer/source/r$b;

    invoke-direct {p0, v1, v0}, Le1/q3;->L0(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;)V

    :cond_0
    const/4 v0, 0x2

    invoke-virtual {p2, v0}, Le1/c$b;->a(I)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    if-eqz v0, :cond_1

    invoke-interface {p1}, Lv0/w;->e()Lv0/e0;

    move-result-object p1

    invoke-virtual {p1}, Lv0/e0;->a()Lcom/google/common/collect/ImmutableList;

    move-result-object p1

    invoke-static {p1}, Le1/q3;->v0(Lcom/google/common/collect/ImmutableList;)Landroidx/media3/common/DrmInitData;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object v0, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    invoke-static {v0}, Ly0/n0;->h(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Le1/i2;->a(Ljava/lang/Object;)Landroid/media/metrics/PlaybackMetrics$Builder;

    move-result-object v0

    invoke-static {p1}, Le1/q3;->w0(Landroidx/media3/common/DrmInitData;)I

    move-result p1

    invoke-static {v0, p1}, Le1/j2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    :cond_1
    const/16 p1, 0x3f3

    invoke-virtual {p2, p1}, Le1/c$b;->a(I)Z

    move-result p1

    if-eqz p1, :cond_2

    iget p1, p0, Le1/q3;->z:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Le1/q3;->z:I

    :cond_2
    return-void
.end method

.method private K0(JLandroidx/media3/common/a;I)V
    .locals 6

    .prologue
    iget-object v0, p0, Le1/q3;->t:Landroidx/media3/common/a;

    invoke-static {v0, p3}, Ly0/n0;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Le1/q3;->t:Landroidx/media3/common/a;

    if-nez v0, :cond_1

    if-nez p4, :cond_1

    const/4 p4, 0x1

    :cond_1
    move v5, p4

    iput-object p3, p0, Le1/q3;->t:Landroidx/media3/common/a;

    const/4 v1, 0x2

    move-object v0, p0

    move-wide v2, p1

    move-object v4, p3

    invoke-direct/range {v0 .. v5}, Le1/q3;->N0(IJLandroidx/media3/common/a;I)V

    return-void
.end method

.method private L0(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;)V
    .locals 5

    .prologue
    iget-object v0, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    if-nez p2, :cond_0

    return-void

    :cond_0
    iget-object p2, p2, Landroidx/media3/exoplayer/source/r$b;->a:Ljava/lang/Object;

    invoke-virtual {p1, p2}, Lv0/b0;->b(Ljava/lang/Object;)I

    move-result p2

    const/4 v1, -0x1

    if-ne p2, v1, :cond_1

    return-void

    :cond_1
    iget-object v1, p0, Le1/q3;->f:Lv0/b0$b;

    invoke-virtual {p1, p2, v1}, Lv0/b0;->f(ILv0/b0$b;)Lv0/b0$b;

    iget-object p2, p0, Le1/q3;->f:Lv0/b0$b;

    iget p2, p2, Lv0/b0$b;->c:I

    iget-object v1, p0, Le1/q3;->e:Lv0/b0$c;

    invoke-virtual {p1, p2, v1}, Lv0/b0;->n(ILv0/b0$c;)Lv0/b0$c;

    iget-object p1, p0, Le1/q3;->e:Lv0/b0$c;

    iget-object p1, p1, Lv0/b0$c;->c:Lv0/r;

    invoke-static {p1}, Le1/q3;->B0(Lv0/r;)I

    move-result p1

    invoke-static {v0, p1}, Le1/i3;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    iget-object p1, p0, Le1/q3;->e:Lv0/b0$c;

    iget-wide v1, p1, Lv0/b0$c;->m:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p2, v1, v3

    if-eqz p2, :cond_2

    iget-boolean p2, p1, Lv0/b0$c;->k:Z

    if-nez p2, :cond_2

    iget-boolean p2, p1, Lv0/b0$c;->i:Z

    if-nez p2, :cond_2

    invoke-virtual {p1}, Lv0/b0$c;->f()Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, Le1/q3;->e:Lv0/b0$c;

    invoke-virtual {p1}, Lv0/b0$c;->d()J

    move-result-wide p1

    invoke-static {v0, p1, p2}, Le1/j3;->a(Landroid/media/metrics/PlaybackMetrics$Builder;J)Landroid/media/metrics/PlaybackMetrics$Builder;

    :cond_2
    iget-object p1, p0, Le1/q3;->e:Lv0/b0$c;

    invoke-virtual {p1}, Lv0/b0$c;->f()Z

    move-result p1

    const/4 p2, 0x1

    if-eqz p1, :cond_3

    const/4 p1, 0x2

    goto :goto_0

    :cond_3
    move p1, p2

    :goto_0
    invoke-static {v0, p1}, Le1/k3;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    iput-boolean p2, p0, Le1/q3;->A:Z

    return-void
.end method

.method private M0(JLandroidx/media3/common/a;I)V
    .locals 6

    .prologue
    iget-object v0, p0, Le1/q3;->r:Landroidx/media3/common/a;

    invoke-static {v0, p3}, Ly0/n0;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Le1/q3;->r:Landroidx/media3/common/a;

    if-nez v0, :cond_1

    if-nez p4, :cond_1

    const/4 p4, 0x1

    :cond_1
    move v5, p4

    iput-object p3, p0, Le1/q3;->r:Landroidx/media3/common/a;

    const/4 v1, 0x1

    move-object v0, p0

    move-wide v2, p1

    move-object v4, p3

    invoke-direct/range {v0 .. v5}, Le1/q3;->N0(IJLandroidx/media3/common/a;I)V

    return-void
.end method

.method private N0(IJLandroidx/media3/common/a;I)V
    .locals 2

    .prologue
    invoke-static {p1}, Le1/p1;->a(I)Landroid/media/metrics/TrackChangeEvent$Builder;

    move-result-object p1

    iget-wide v0, p0, Le1/q3;->d:J

    sub-long/2addr p2, v0

    invoke-static {p1, p2, p3}, Le1/n3;->a(Landroid/media/metrics/TrackChangeEvent$Builder;J)Landroid/media/metrics/TrackChangeEvent$Builder;

    move-result-object p1

    const/4 p2, 0x1

    if-eqz p4, :cond_9

    invoke-static {p1, p2}, Le1/s1;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    invoke-static {p5}, Le1/q3;->C0(I)I

    move-result p3

    invoke-static {p1, p3}, Le1/v1;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    iget-object p3, p4, Landroidx/media3/common/a;->m:Ljava/lang/String;

    if-eqz p3, :cond_0

    invoke-static {p1, p3}, Le1/w1;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)Landroid/media/metrics/TrackChangeEvent$Builder;

    :cond_0
    iget-object p3, p4, Landroidx/media3/common/a;->n:Ljava/lang/String;

    if-eqz p3, :cond_1

    invoke-static {p1, p3}, Le1/x1;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)Landroid/media/metrics/TrackChangeEvent$Builder;

    :cond_1
    iget-object p3, p4, Landroidx/media3/common/a;->j:Ljava/lang/String;

    if-eqz p3, :cond_2

    invoke-static {p1, p3}, Le1/y1;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)Landroid/media/metrics/TrackChangeEvent$Builder;

    :cond_2
    iget p3, p4, Landroidx/media3/common/a;->i:I

    const/4 p5, -0x1

    if-eq p3, p5, :cond_3

    invoke-static {p1, p3}, Le1/z1;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    :cond_3
    iget p3, p4, Landroidx/media3/common/a;->t:I

    if-eq p3, p5, :cond_4

    invoke-static {p1, p3}, Le1/b2;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    :cond_4
    iget p3, p4, Landroidx/media3/common/a;->u:I

    if-eq p3, p5, :cond_5

    invoke-static {p1, p3}, Le1/c2;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    :cond_5
    iget p3, p4, Landroidx/media3/common/a;->B:I

    if-eq p3, p5, :cond_6

    invoke-static {p1, p3}, Le1/d2;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    :cond_6
    iget p3, p4, Landroidx/media3/common/a;->C:I

    if-eq p3, p5, :cond_7

    invoke-static {p1, p3}, Le1/o3;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    :cond_7
    iget-object p3, p4, Landroidx/media3/common/a;->d:Ljava/lang/String;

    if-eqz p3, :cond_8

    invoke-static {p3}, Le1/q3;->y0(Ljava/lang/String;)Landroid/util/Pair;

    move-result-object p3

    iget-object p5, p3, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast p5, Ljava/lang/String;

    invoke-static {p1, p5}, Le1/p3;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)Landroid/media/metrics/TrackChangeEvent$Builder;

    iget-object p3, p3, Landroid/util/Pair;->second:Ljava/lang/Object;

    if-eqz p3, :cond_8

    check-cast p3, Ljava/lang/String;

    invoke-static {p1, p3}, Le1/q1;->a(Landroid/media/metrics/TrackChangeEvent$Builder;Ljava/lang/String;)Landroid/media/metrics/TrackChangeEvent$Builder;

    :cond_8
    iget p3, p4, Landroidx/media3/common/a;->v:F

    const/high16 p4, -0x40800000    # -1.0f

    cmpl-float p4, p3, p4

    if-eqz p4, :cond_a

    invoke-static {p1, p3}, Le1/r1;->a(Landroid/media/metrics/TrackChangeEvent$Builder;F)Landroid/media/metrics/TrackChangeEvent$Builder;

    goto :goto_0

    :cond_9
    const/4 p3, 0x0

    invoke-static {p1, p3}, Le1/s1;->a(Landroid/media/metrics/TrackChangeEvent$Builder;I)Landroid/media/metrics/TrackChangeEvent$Builder;

    :cond_a
    :goto_0
    iput-boolean p2, p0, Le1/q3;->A:Z

    iget-object p2, p0, Le1/q3;->c:Landroid/media/metrics/PlaybackSession;

    invoke-static {p1}, Le1/t1;->a(Landroid/media/metrics/TrackChangeEvent$Builder;)Landroid/media/metrics/TrackChangeEvent;

    move-result-object p1

    invoke-static {p2, p1}, Le1/u1;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/TrackChangeEvent;)V

    return-void
.end method

.method private O0(Lv0/w;)I
    .locals 4

    .prologue
    invoke-interface {p1}, Lv0/w;->s()I

    move-result v0

    iget-boolean v1, p0, Le1/q3;->u:Z

    if-eqz v1, :cond_0

    const/4 p1, 0x5

    return p1

    :cond_0
    iget-boolean v1, p0, Le1/q3;->w:Z

    if-eqz v1, :cond_1

    const/16 p1, 0xd

    return p1

    :cond_1
    const/4 v1, 0x4

    if-ne v0, v1, :cond_2

    const/16 p1, 0xb

    return p1

    :cond_2
    const/16 v2, 0xc

    const/4 v3, 0x2

    if-ne v0, v3, :cond_7

    iget v0, p0, Le1/q3;->l:I

    if-eqz v0, :cond_6

    if-eq v0, v3, :cond_6

    if-ne v0, v2, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {p1}, Lv0/w;->l()Z

    move-result v0

    if-nez v0, :cond_4

    const/4 p1, 0x7

    return p1

    :cond_4
    invoke-interface {p1}, Lv0/w;->i()I

    move-result p1

    if-eqz p1, :cond_5

    const/16 p1, 0xa

    goto :goto_0

    :cond_5
    const/4 p1, 0x6

    :goto_0
    return p1

    :cond_6
    :goto_1
    return v3

    :cond_7
    const/4 v3, 0x3

    if-ne v0, v3, :cond_a

    invoke-interface {p1}, Lv0/w;->l()Z

    move-result v0

    if-nez v0, :cond_8

    return v1

    :cond_8
    invoke-interface {p1}, Lv0/w;->i()I

    move-result p1

    if-eqz p1, :cond_9

    const/16 v3, 0x9

    :cond_9
    return v3

    :cond_a
    const/4 p1, 0x1

    if-ne v0, p1, :cond_b

    iget p1, p0, Le1/q3;->l:I

    if-eqz p1, :cond_b

    return v2

    :cond_b
    iget p1, p0, Le1/q3;->l:I

    return p1
.end method

.method private r0(Le1/q3$b;)Z
    .locals 1

    .prologue
    if-eqz p1, :cond_0

    iget-object p1, p1, Le1/q3$b;->c:Ljava/lang/String;

    iget-object v0, p0, Le1/q3;->b:Le1/r3;

    invoke-interface {v0}, Le1/r3;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public static s0(Landroid/content/Context;)Le1/q3;
    .locals 2

    .prologue
    const-string v0, "media_metrics"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Le1/l3;->a(Ljava/lang/Object;)Landroid/media/metrics/MediaMetricsManager;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    :cond_0
    new-instance v1, Le1/q3;

    invoke-static {v0}, Le1/m3;->a(Landroid/media/metrics/MediaMetricsManager;)Landroid/media/metrics/PlaybackSession;

    move-result-object v0

    invoke-direct {v1, p0, v0}, Le1/q3;-><init>(Landroid/content/Context;Landroid/media/metrics/PlaybackSession;)V

    move-object p0, v1

    :goto_0
    return-object p0
.end method

.method private t0()V
    .locals 7

    .prologue
    iget-object v0, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    iget-boolean v2, p0, Le1/q3;->A:Z

    if-eqz v2, :cond_3

    iget v2, p0, Le1/q3;->z:I

    invoke-static {v0, v2}, Le1/t2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    iget-object v0, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    iget v2, p0, Le1/q3;->x:I

    invoke-static {v0, v2}, Le1/u2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    iget-object v0, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    iget v2, p0, Le1/q3;->y:I

    invoke-static {v0, v2}, Le1/v2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    iget-object v0, p0, Le1/q3;->g:Ljava/util/HashMap;

    iget-object v2, p0, Le1/q3;->i:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    iget-object v2, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    const-wide/16 v3, 0x0

    if-nez v0, :cond_0

    move-wide v5, v3

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    :goto_0
    invoke-static {v2, v5, v6}, Le1/x2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;J)Landroid/media/metrics/PlaybackMetrics$Builder;

    iget-object v0, p0, Le1/q3;->h:Ljava/util/HashMap;

    iget-object v2, p0, Le1/q3;->i:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    iget-object v2, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    if-nez v0, :cond_1

    move-wide v5, v3

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    :goto_1
    invoke-static {v2, v5, v6}, Le1/y2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;J)Landroid/media/metrics/PlaybackMetrics$Builder;

    iget-object v2, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    cmp-long v0, v5, v3

    if-lez v0, :cond_2

    const/4 v0, 0x1

    goto :goto_2

    :cond_2
    move v0, v1

    :goto_2
    invoke-static {v2, v0}, Le1/z2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;I)Landroid/media/metrics/PlaybackMetrics$Builder;

    iget-object v0, p0, Le1/q3;->c:Landroid/media/metrics/PlaybackSession;

    iget-object v2, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    invoke-static {v2}, Le1/a3;->a(Landroid/media/metrics/PlaybackMetrics$Builder;)Landroid/media/metrics/PlaybackMetrics;

    move-result-object v2

    invoke-static {v0, v2}, Le1/b3;->a(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackMetrics;)V

    :cond_3
    const/4 v0, 0x0

    iput-object v0, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    iput-object v0, p0, Le1/q3;->i:Ljava/lang/String;

    iput v1, p0, Le1/q3;->z:I

    iput v1, p0, Le1/q3;->x:I

    iput v1, p0, Le1/q3;->y:I

    iput-object v0, p0, Le1/q3;->r:Landroidx/media3/common/a;

    iput-object v0, p0, Le1/q3;->s:Landroidx/media3/common/a;

    iput-object v0, p0, Le1/q3;->t:Landroidx/media3/common/a;

    iput-boolean v1, p0, Le1/q3;->A:Z

    return-void
.end method

.method private static u0(I)I
    .locals 0

    .prologue
    invoke-static {p0}, Ly0/n0;->U(I)I

    move-result p0

    packed-switch p0, :pswitch_data_0

    const/16 p0, 0x1b

    return p0

    :pswitch_0
    const/16 p0, 0x1a

    return p0

    :pswitch_1
    const/16 p0, 0x19

    return p0

    :pswitch_2
    const/16 p0, 0x1c

    return p0

    :pswitch_3
    const/16 p0, 0x18

    return p0

    :pswitch_data_0
    .packed-switch 0x1772
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static v0(Lcom/google/common/collect/ImmutableList;)Landroidx/media3/common/DrmInitData;
    .locals 3

    .prologue
    invoke-virtual {p0}, Lcom/google/common/collect/ImmutableList;->iterator()Lcom/google/common/collect/UnmodifiableIterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv0/e0$a;

    const/4 v1, 0x0

    :goto_0
    iget v2, v0, Lv0/e0$a;->a:I

    if-ge v1, v2, :cond_0

    invoke-virtual {v0, v1}, Lv0/e0$a;->d(I)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0, v1}, Lv0/e0$a;->a(I)Landroidx/media3/common/a;

    move-result-object v2

    iget-object v2, v2, Landroidx/media3/common/a;->r:Landroidx/media3/common/DrmInitData;

    if-eqz v2, :cond_1

    return-object v2

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method

.method private static w0(Landroidx/media3/common/DrmInitData;)I
    .locals 3

    .prologue
    const/4 v0, 0x0

    :goto_0
    iget v1, p0, Landroidx/media3/common/DrmInitData;->e:I

    if-ge v0, v1, :cond_3

    invoke-virtual {p0, v0}, Landroidx/media3/common/DrmInitData;->e(I)Landroidx/media3/common/DrmInitData$SchemeData;

    move-result-object v1

    iget-object v1, v1, Landroidx/media3/common/DrmInitData$SchemeData;->c:Ljava/util/UUID;

    sget-object v2, Lv0/g;->d:Ljava/util/UUID;

    invoke-virtual {v1, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 p0, 0x3

    return p0

    :cond_0
    sget-object v2, Lv0/g;->e:Ljava/util/UUID;

    invoke-virtual {v1, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 p0, 0x2

    return p0

    :cond_1
    sget-object v2, Lv0/g;->c:Ljava/util/UUID;

    invoke-virtual {v1, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 p0, 0x6

    return p0

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    const/4 p0, 0x1

    return p0
.end method

.method private static x0(Landroidx/media3/common/PlaybackException;Landroid/content/Context;Z)Le1/q3$a;
    .locals 8

    .prologue
    iget v0, p0, Landroidx/media3/common/PlaybackException;->errorCode:I

    const/16 v1, 0x3e9

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    new-instance p0, Le1/q3$a;

    const/16 p1, 0x14

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_0
    instance-of v0, p0, Landroidx/media3/exoplayer/ExoPlaybackException;

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    move-object v0, p0

    check-cast v0, Landroidx/media3/exoplayer/ExoPlaybackException;

    iget v3, v0, Landroidx/media3/exoplayer/ExoPlaybackException;->type:I

    if-ne v3, v1, :cond_1

    move v3, v1

    goto :goto_0

    :cond_1
    move v3, v2

    :goto_0
    iget v0, v0, Landroidx/media3/exoplayer/ExoPlaybackException;->rendererFormatSupport:I

    goto :goto_1

    :cond_2
    move v0, v2

    move v3, v0

    :goto_1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v4

    invoke-static {v4}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Throwable;

    instance-of v5, v4, Ljava/io/IOException;

    const/4 v6, 0x3

    const/16 v7, 0x17

    if-eqz v5, :cond_17

    instance-of v0, v4, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    if-eqz v0, :cond_3

    check-cast v4, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    iget p0, v4, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->responseCode:I

    new-instance p1, Le1/q3$a;

    const/4 p2, 0x5

    invoke-direct {p1, p2, p0}, Le1/q3$a;-><init>(II)V

    return-object p1

    :cond_3
    instance-of v0, v4, Landroidx/media3/datasource/HttpDataSource$InvalidContentTypeException;

    if-nez v0, :cond_15

    instance-of v0, v4, Landroidx/media3/common/ParserException;

    if-eqz v0, :cond_4

    goto/16 :goto_3

    :cond_4
    instance-of p2, v4, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    if-nez p2, :cond_10

    instance-of v0, v4, Landroidx/media3/datasource/UdpDataSource$UdpDataSourceException;

    if-eqz v0, :cond_5

    goto/16 :goto_2

    :cond_5
    iget p0, p0, Landroidx/media3/common/PlaybackException;->errorCode:I

    const/16 p1, 0x3ea

    const/16 p2, 0x15

    if-ne p0, p1, :cond_6

    new-instance p0, Le1/q3$a;

    invoke-direct {p0, p2, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_6
    instance-of p0, v4, Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    if-eqz p0, :cond_d

    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    invoke-static {p0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Throwable;

    sget p1, Ly0/n0;->a:I

    if-lt p1, p2, :cond_7

    instance-of p2, p0, Landroid/media/MediaDrm$MediaDrmStateException;

    if-eqz p2, :cond_7

    check-cast p0, Landroid/media/MediaDrm$MediaDrmStateException;

    invoke-virtual {p0}, Landroid/media/MediaDrm$MediaDrmStateException;->getDiagnosticInfo()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ly0/n0;->V(Ljava/lang/String;)I

    move-result p0

    invoke-static {p0}, Le1/q3;->u0(I)I

    move-result p1

    new-instance p2, Le1/q3$a;

    invoke-direct {p2, p1, p0}, Le1/q3$a;-><init>(II)V

    return-object p2

    :cond_7
    if-lt p1, v7, :cond_8

    instance-of p1, p0, Landroid/media/MediaDrmResetException;

    if-eqz p1, :cond_8

    new-instance p0, Le1/q3$a;

    const/16 p1, 0x1b

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_8
    instance-of p1, p0, Landroid/media/NotProvisionedException;

    if-eqz p1, :cond_9

    new-instance p0, Le1/q3$a;

    const/16 p1, 0x18

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_9
    instance-of p1, p0, Landroid/media/DeniedByServerException;

    if-eqz p1, :cond_a

    new-instance p0, Le1/q3$a;

    const/16 p1, 0x1d

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_a
    instance-of p1, p0, Landroidx/media3/exoplayer/drm/UnsupportedDrmException;

    if-eqz p1, :cond_b

    new-instance p0, Le1/q3$a;

    invoke-direct {p0, v7, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_b
    instance-of p0, p0, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$MissingSchemeDataException;

    if-eqz p0, :cond_c

    new-instance p0, Le1/q3$a;

    const/16 p1, 0x1c

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_c
    new-instance p0, Le1/q3$a;

    const/16 p1, 0x1e

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_d
    instance-of p0, v4, Landroidx/media3/datasource/FileDataSource$FileDataSourceException;

    if-eqz p0, :cond_f

    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    instance-of p0, p0, Ljava/io/FileNotFoundException;

    if-eqz p0, :cond_f

    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    invoke-static {p0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Throwable;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    sget p1, Ly0/n0;->a:I

    if-lt p1, p2, :cond_e

    instance-of p1, p0, Landroid/system/ErrnoException;

    if-eqz p1, :cond_e

    check-cast p0, Landroid/system/ErrnoException;

    iget p0, p0, Landroid/system/ErrnoException;->errno:I

    sget p1, Landroid/system/OsConstants;->EACCES:I

    if-ne p0, p1, :cond_e

    new-instance p0, Le1/q3$a;

    const/16 p1, 0x20

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_e
    new-instance p0, Le1/q3$a;

    const/16 p1, 0x1f

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_f
    new-instance p0, Le1/q3$a;

    const/16 p1, 0x9

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_10
    :goto_2
    invoke-static {p1}, Ly0/s;->d(Landroid/content/Context;)Ly0/s;

    move-result-object p0

    invoke-virtual {p0}, Ly0/s;->f()I

    move-result p0

    if-ne p0, v1, :cond_11

    new-instance p0, Le1/q3$a;

    invoke-direct {p0, v6, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_11
    invoke-virtual {v4}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    instance-of p1, p0, Ljava/net/UnknownHostException;

    if-eqz p1, :cond_12

    new-instance p0, Le1/q3$a;

    const/4 p1, 0x6

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_12
    instance-of p0, p0, Ljava/net/SocketTimeoutException;

    if-eqz p0, :cond_13

    new-instance p0, Le1/q3$a;

    const/4 p1, 0x7

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_13
    if-eqz p2, :cond_14

    check-cast v4, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    iget p0, v4, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;->type:I

    if-ne p0, v1, :cond_14

    new-instance p0, Le1/q3$a;

    const/4 p1, 0x4

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_14
    new-instance p0, Le1/q3$a;

    const/16 p1, 0x8

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_15
    :goto_3
    new-instance p0, Le1/q3$a;

    if-eqz p2, :cond_16

    const/16 p1, 0xa

    goto :goto_4

    :cond_16
    const/16 p1, 0xb

    :goto_4
    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_17
    if-eqz v3, :cond_19

    if-eqz v0, :cond_18

    if-ne v0, v1, :cond_19

    :cond_18
    new-instance p0, Le1/q3$a;

    const/16 p1, 0x23

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_19
    if-eqz v3, :cond_1a

    if-ne v0, v6, :cond_1a

    new-instance p0, Le1/q3$a;

    const/16 p1, 0xf

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_1a
    if-eqz v3, :cond_1b

    const/4 p0, 0x2

    if-ne v0, p0, :cond_1b

    new-instance p0, Le1/q3$a;

    invoke-direct {p0, v7, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_1b
    instance-of p0, v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    if-eqz p0, :cond_1c

    check-cast v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    iget-object p0, v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;->diagnosticInfo:Ljava/lang/String;

    invoke-static {p0}, Ly0/n0;->V(Ljava/lang/String;)I

    move-result p0

    new-instance p1, Le1/q3$a;

    const/16 p2, 0xd

    invoke-direct {p1, p2, p0}, Le1/q3$a;-><init>(II)V

    return-object p1

    :cond_1c
    instance-of p0, v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;

    const/16 p1, 0xe

    if-eqz p0, :cond_1d

    check-cast v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;

    iget p0, v4, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;->errorCode:I

    new-instance p2, Le1/q3$a;

    invoke-direct {p2, p1, p0}, Le1/q3$a;-><init>(II)V

    return-object p2

    :cond_1d
    instance-of p0, v4, Ljava/lang/OutOfMemoryError;

    if-eqz p0, :cond_1e

    new-instance p0, Le1/q3$a;

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0

    :cond_1e
    instance-of p0, v4, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;

    if-eqz p0, :cond_1f

    check-cast v4, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;

    iget p0, v4, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;->audioTrackState:I

    new-instance p1, Le1/q3$a;

    const/16 p2, 0x11

    invoke-direct {p1, p2, p0}, Le1/q3$a;-><init>(II)V

    return-object p1

    :cond_1f
    instance-of p0, v4, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;

    if-eqz p0, :cond_20

    check-cast v4, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;

    iget p0, v4, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->errorCode:I

    new-instance p1, Le1/q3$a;

    const/16 p2, 0x12

    invoke-direct {p1, p2, p0}, Le1/q3$a;-><init>(II)V

    return-object p1

    :cond_20
    instance-of p0, v4, Landroid/media/MediaCodec$CryptoException;

    if-eqz p0, :cond_21

    check-cast v4, Landroid/media/MediaCodec$CryptoException;

    invoke-virtual {v4}, Landroid/media/MediaCodec$CryptoException;->getErrorCode()I

    move-result p0

    invoke-static {p0}, Le1/q3;->u0(I)I

    move-result p1

    new-instance p2, Le1/q3$a;

    invoke-direct {p2, p1, p0}, Le1/q3$a;-><init>(II)V

    return-object p2

    :cond_21
    new-instance p0, Le1/q3$a;

    const/16 p1, 0x16

    invoke-direct {p0, p1, v2}, Le1/q3$a;-><init>(II)V

    return-object p0
.end method

.method private static y0(Ljava/lang/String;)Landroid/util/Pair;
    .locals 3

    .prologue
    const-string v0, "-"

    invoke-static {p0, v0}, Ly0/n0;->Z0(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    const/4 v0, 0x0

    aget-object v0, p0, v0

    array-length v1, p0

    const/4 v2, 0x2

    if-lt v1, v2, :cond_0

    const/4 v1, 0x1

    aget-object p0, p0, v1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    invoke-static {v0, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public synthetic A(Le1/c$a;IJ)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Le1/b;->y(Le1/c;Le1/c$a;IJ)V

    return-void
.end method

.method public synthetic B(Le1/c$a;Landroidx/media3/common/Metadata;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->H(Le1/c;Le1/c$a;Landroidx/media3/common/Metadata;)V

    return-void
.end method

.method public synthetic C(Le1/c$a;Lx0/b;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->o(Le1/c;Le1/c$a;Lx0/b;)V

    return-void
.end method

.method public synthetic D(Le1/c$a;Lv0/w$b;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->m(Le1/c;Le1/c$a;Lv0/w$b;)V

    return-void
.end method

.method public synthetic E(Le1/c$a;Z)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->A(Le1/c;Le1/c$a;Z)V

    return-void
.end method

.method public synthetic F(Le1/c$a;IZ)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/b;->q(Le1/c;Le1/c$a;IZ)V

    return-void
.end method

.method public G(Le1/c$a;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public H(Le1/c$a;IJJ)V
    .locals 5

    .prologue
    iget-object p5, p1, Le1/c$a;->d:Landroidx/media3/exoplayer/source/r$b;

    if-eqz p5, :cond_2

    iget-object p6, p0, Le1/q3;->b:Le1/r3;

    iget-object p1, p1, Le1/c$a;->b:Lv0/b0;

    invoke-static {p5}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {p6, p1, p5}, Le1/r3;->d(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;)Ljava/lang/String;

    move-result-object p1

    iget-object p5, p0, Le1/q3;->h:Ljava/util/HashMap;

    invoke-virtual {p5, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Ljava/lang/Long;

    iget-object p6, p0, Le1/q3;->g:Ljava/util/HashMap;

    invoke-virtual {p6, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p6

    check-cast p6, Ljava/lang/Long;

    iget-object v0, p0, Le1/q3;->h:Ljava/util/HashMap;

    const-wide/16 v1, 0x0

    if-nez p5, :cond_0

    move-wide v3, v1

    goto :goto_0

    :cond_0
    invoke-virtual {p5}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    :goto_0
    add-long/2addr v3, p3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p3

    invoke-virtual {v0, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p3, p0, Le1/q3;->g:Ljava/util/HashMap;

    if-nez p6, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p6}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    :goto_1
    int-to-long p4, p2

    add-long/2addr v1, p4

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-virtual {p3, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    return-void
.end method

.method public synthetic I(Le1/c$a;Lv0/l;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->p(Le1/c;Le1/c$a;Lv0/l;)V

    return-void
.end method

.method public synthetic J(Le1/c$a;)V
    .locals 0

    invoke-static {p0, p1}, Le1/b;->t(Le1/c;Le1/c$a;)V

    return-void
.end method

.method public synthetic K(Le1/c$a;I)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->P(Le1/c;Le1/c$a;I)V

    return-void
.end method

.method public synthetic L(Le1/c$a;Ljava/lang/String;J)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Le1/b;->b(Le1/c;Le1/c$a;Ljava/lang/String;J)V

    return-void
.end method

.method public synthetic M(Le1/c$a;Z)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->z(Le1/c;Le1/c$a;Z)V

    return-void
.end method

.method public synthetic N(Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/b;->g(Le1/c;Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V

    return-void
.end method

.method public O(Le1/c$a;Ljava/lang/String;)V
    .locals 1

    .prologue
    iget-object v0, p1, Le1/c$a;->d:Landroidx/media3/exoplayer/source/r$b;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Le1/q3;->t0()V

    iput-object p2, p0, Le1/q3;->i:Ljava/lang/String;

    invoke-static {}, Le1/l2;->a()Landroid/media/metrics/PlaybackMetrics$Builder;

    move-result-object p2

    const-string v0, "AndroidXMedia3"

    invoke-static {p2, v0}, Le1/k2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;Ljava/lang/String;)Landroid/media/metrics/PlaybackMetrics$Builder;

    move-result-object p2

    const-string v0, "1.4.1"

    invoke-static {p2, v0}, Le1/m2;->a(Landroid/media/metrics/PlaybackMetrics$Builder;Ljava/lang/String;)Landroid/media/metrics/PlaybackMetrics$Builder;

    move-result-object p2

    iput-object p2, p0, Le1/q3;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    iget-object p2, p1, Le1/c$a;->b:Lv0/b0;

    iget-object p1, p1, Le1/c$a;->d:Landroidx/media3/exoplayer/source/r$b;

    invoke-direct {p0, p2, p1}, Le1/q3;->L0(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;)V

    return-void
.end method

.method public synthetic P(Le1/c$a;ZI)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/b;->O(Le1/c;Le1/c$a;ZI)V

    return-void
.end method

.method public Q(Le1/c$a;Landroidx/media3/common/PlaybackException;)V
    .locals 0

    iput-object p2, p0, Le1/q3;->n:Landroidx/media3/common/PlaybackException;

    return-void
.end method

.method public synthetic R(Le1/c$a;)V
    .locals 0

    invoke-static {p0, p1}, Le1/b;->u(Le1/c;Le1/c$a;)V

    return-void
.end method

.method public synthetic S(Le1/c$a;JI)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Le1/b;->b0(Le1/c;Le1/c$a;JI)V

    return-void
.end method

.method public synthetic T(Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/b;->c0(Le1/c;Le1/c$a;Landroidx/media3/common/a;Landroidx/media3/exoplayer/p;)V

    return-void
.end method

.method public synthetic U(Le1/c$a;Ln1/i;Ln1/j;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/b;->C(Le1/c;Le1/c$a;Ln1/i;Ln1/j;)V

    return-void
.end method

.method public synthetic V(Le1/c$a;Ljava/util/List;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->n(Le1/c;Le1/c$a;Ljava/util/List;)V

    return-void
.end method

.method public synthetic W(Le1/c$a;Z)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->R(Le1/c;Le1/c$a;Z)V

    return-void
.end method

.method public synthetic X(Le1/c$a;Lv0/v;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->J(Le1/c;Le1/c$a;Lv0/v;)V

    return-void
.end method

.method public synthetic Y(Le1/c$a;IIIF)V
    .locals 0

    invoke-static/range {p0 .. p5}, Le1/b;->d0(Le1/c;Le1/c$a;IIIF)V

    return-void
.end method

.method public synthetic Z(Le1/c$a;Landroidx/media3/exoplayer/o;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->a0(Le1/c;Le1/c$a;Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method public synthetic a(Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->j(Le1/c;Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    return-void
.end method

.method public synthetic a0(Le1/c$a;J)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/b;->h(Le1/c;Le1/c$a;J)V

    return-void
.end method

.method public synthetic b(Le1/c$a;)V
    .locals 0

    invoke-static {p0, p1}, Le1/b;->x(Le1/c;Le1/c$a;)V

    return-void
.end method

.method public synthetic b0(Le1/c$a;I)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->T(Le1/c;Le1/c$a;I)V

    return-void
.end method

.method public synthetic c(Le1/c$a;I)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->L(Le1/c;Le1/c$a;I)V

    return-void
.end method

.method public c0(Le1/c$a;Ln1/j;)V
    .locals 5

    .prologue
    iget-object v0, p1, Le1/c$a;->d:Landroidx/media3/exoplayer/source/r$b;

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Le1/q3$b;

    iget-object v1, p2, Ln1/j;->c:Landroidx/media3/common/a;

    invoke-static {v1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/common/a;

    iget v2, p2, Ln1/j;->d:I

    iget-object v3, p0, Le1/q3;->b:Le1/r3;

    iget-object v4, p1, Le1/c$a;->b:Lv0/b0;

    iget-object p1, p1, Le1/c$a;->d:Landroidx/media3/exoplayer/source/r$b;

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/exoplayer/source/r$b;

    invoke-interface {v3, v4, p1}, Le1/r3;->d(Lv0/b0;Landroidx/media3/exoplayer/source/r$b;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, v1, v2, p1}, Le1/q3$b;-><init>(Landroidx/media3/common/a;ILjava/lang/String;)V

    iget p1, p2, Ln1/j;->b:I

    if-eqz p1, :cond_3

    const/4 p2, 0x1

    if-eq p1, p2, :cond_2

    const/4 p2, 0x2

    if-eq p1, p2, :cond_3

    const/4 p2, 0x3

    if-eq p1, p2, :cond_1

    goto :goto_0

    :cond_1
    iput-object v0, p0, Le1/q3;->q:Le1/q3$b;

    goto :goto_0

    :cond_2
    iput-object v0, p0, Le1/q3;->p:Le1/q3$b;

    goto :goto_0

    :cond_3
    iput-object v0, p0, Le1/q3;->o:Le1/q3$b;

    :goto_0
    return-void
.end method

.method public synthetic d(Le1/c$a;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->Z(Le1/c;Le1/c$a;Ljava/lang/String;)V

    return-void
.end method

.method public synthetic d0(Le1/c$a;Ljava/lang/String;JJ)V
    .locals 0

    invoke-static/range {p0 .. p6}, Le1/b;->c(Le1/c;Le1/c$a;Ljava/lang/String;JJ)V

    return-void
.end method

.method public synthetic e(Le1/c$a;Ljava/lang/String;JJ)V
    .locals 0

    invoke-static/range {p0 .. p6}, Le1/b;->Y(Le1/c;Le1/c$a;Ljava/lang/String;JJ)V

    return-void
.end method

.method public e0(Lv0/w;Le1/c$b;)V
    .locals 2

    .prologue
    invoke-virtual {p2}, Le1/c$b;->d()I

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0, p2}, Le1/q3;->D0(Le1/c$b;)V

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    invoke-direct {p0, p1, p2}, Le1/q3;->J0(Lv0/w;Le1/c$b;)V

    invoke-direct {p0, v0, v1}, Le1/q3;->F0(J)V

    invoke-direct {p0, p1, p2, v0, v1}, Le1/q3;->H0(Lv0/w;Le1/c$b;J)V

    invoke-direct {p0, v0, v1}, Le1/q3;->E0(J)V

    invoke-direct {p0, p1, p2, v0, v1}, Le1/q3;->G0(Lv0/w;Le1/c$b;J)V

    const/16 p1, 0x404

    invoke-virtual {p2, p1}, Le1/c$b;->a(I)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Le1/q3;->b:Le1/r3;

    invoke-virtual {p2, p1}, Le1/c$b;->c(I)Le1/c$a;

    move-result-object p1

    invoke-interface {v0, p1}, Le1/r3;->g(Le1/c$a;)V

    :cond_1
    return-void
.end method

.method public synthetic f(Le1/c$a;)V
    .locals 0

    invoke-static {p0, p1}, Le1/b;->N(Le1/c;Le1/c$a;)V

    return-void
.end method

.method public synthetic f0(Le1/c$a;Ljava/lang/String;J)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Le1/b;->X(Le1/c;Le1/c$a;Ljava/lang/String;J)V

    return-void
.end method

.method public synthetic g(Le1/c$a;Ljava/lang/Object;J)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Le1/b;->Q(Le1/c;Le1/c$a;Ljava/lang/Object;J)V

    return-void
.end method

.method public g0(Le1/c$a;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    return-void
.end method

.method public synthetic h(Le1/c$a;I)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->v(Le1/c;Le1/c$a;I)V

    return-void
.end method

.method public synthetic h0(Le1/c$a;F)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->e0(Le1/c;Le1/c$a;F)V

    return-void
.end method

.method public synthetic i(Le1/c$a;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->d(Le1/c;Le1/c$a;Ljava/lang/String;)V

    return-void
.end method

.method public synthetic i0(Le1/c$a;Landroidx/media3/exoplayer/o;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->e(Le1/c;Le1/c$a;Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method public j(Le1/c$a;Lv0/w$e;Lv0/w$e;I)V
    .locals 0

    .prologue
    const/4 p1, 0x1

    if-ne p4, p1, :cond_0

    iput-boolean p1, p0, Le1/q3;->u:Z

    :cond_0
    iput p4, p0, Le1/q3;->k:I

    return-void
.end method

.method public synthetic j0(Le1/c$a;Ljava/lang/Exception;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->W(Le1/c;Le1/c$a;Ljava/lang/Exception;)V

    return-void
.end method

.method public synthetic k(Le1/c$a;)V
    .locals 0

    invoke-static {p0, p1}, Le1/b;->r(Le1/c;Le1/c$a;)V

    return-void
.end method

.method public synthetic k0(Le1/c$a;I)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->K(Le1/c;Le1/c$a;I)V

    return-void
.end method

.method public synthetic l(Le1/c$a;Lv0/e0;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->U(Le1/c;Le1/c$a;Lv0/e0;)V

    return-void
.end method

.method public synthetic l0(Le1/c$a;)V
    .locals 0

    invoke-static {p0, p1}, Le1/b;->s(Le1/c;Le1/c$a;)V

    return-void
.end method

.method public synthetic m(Le1/c$a;Ln1/i;Ln1/j;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/b;->D(Le1/c;Le1/c$a;Ln1/i;Ln1/j;)V

    return-void
.end method

.method public m0(Le1/c$a;Lv0/h0;)V
    .locals 3

    .prologue
    iget-object p1, p0, Le1/q3;->o:Le1/q3$b;

    if-eqz p1, :cond_0

    iget-object v0, p1, Le1/q3$b;->a:Landroidx/media3/common/a;

    iget v1, v0, Landroidx/media3/common/a;->u:I

    const/4 v2, -0x1

    if-ne v1, v2, :cond_0

    invoke-virtual {v0}, Landroidx/media3/common/a;->a()Landroidx/media3/common/a$b;

    move-result-object v0

    iget v1, p2, Lv0/h0;->a:I

    invoke-virtual {v0, v1}, Landroidx/media3/common/a$b;->v0(I)Landroidx/media3/common/a$b;

    move-result-object v0

    iget p2, p2, Lv0/h0;->b:I

    invoke-virtual {v0, p2}, Landroidx/media3/common/a$b;->Y(I)Landroidx/media3/common/a$b;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object p2

    new-instance v0, Le1/q3$b;

    iget v1, p1, Le1/q3$b;->b:I

    iget-object p1, p1, Le1/q3$b;->c:Ljava/lang/String;

    invoke-direct {v0, p2, v1, p1}, Le1/q3$b;-><init>(Landroidx/media3/common/a;ILjava/lang/String;)V

    iput-object v0, p0, Le1/q3;->o:Le1/q3$b;

    :cond_0
    return-void
.end method

.method public synthetic n(Le1/c$a;Ljava/lang/Exception;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->w(Le1/c;Le1/c$a;Ljava/lang/Exception;)V

    return-void
.end method

.method public synthetic n0(Le1/c$a;Ljava/lang/Exception;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->i(Le1/c;Le1/c$a;Ljava/lang/Exception;)V

    return-void
.end method

.method public synthetic o(Le1/c$a;Lv0/r;I)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/b;->F(Le1/c;Le1/c$a;Lv0/r;I)V

    return-void
.end method

.method public o0(Le1/c$a;Ln1/i;Ln1/j;Ljava/io/IOException;Z)V
    .locals 0

    iget p1, p3, Ln1/j;->a:I

    iput p1, p0, Le1/q3;->v:I

    return-void
.end method

.method public synthetic p(Le1/c$a;Landroidx/media3/exoplayer/o;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->f(Le1/c;Le1/c$a;Landroidx/media3/exoplayer/o;)V

    return-void
.end method

.method public synthetic p0(Le1/c$a;Ln1/i;Ln1/j;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/b;->B(Le1/c;Le1/c$a;Ln1/i;Ln1/j;)V

    return-void
.end method

.method public synthetic q(Le1/c$a;II)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/b;->S(Le1/c;Le1/c$a;II)V

    return-void
.end method

.method public synthetic q0(Le1/c$a;Landroidx/media3/common/b;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->G(Le1/c;Le1/c$a;Landroidx/media3/common/b;)V

    return-void
.end method

.method public synthetic r(Le1/c$a;Z)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->E(Le1/c;Le1/c$a;Z)V

    return-void
.end method

.method public synthetic s(Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->k(Le1/c;Le1/c$a;Landroidx/media3/exoplayer/audio/AudioSink$a;)V

    return-void
.end method

.method public synthetic t(Le1/c$a;IJJ)V
    .locals 0

    invoke-static/range {p0 .. p6}, Le1/b;->l(Le1/c;Le1/c$a;IJJ)V

    return-void
.end method

.method public u(Le1/c$a;Ljava/lang/String;Z)V
    .locals 0

    .prologue
    iget-object p1, p1, Le1/c$a;->d:Landroidx/media3/exoplayer/source/r$b;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/r$b;->b()Z

    move-result p1

    if-nez p1, :cond_2

    :cond_0
    iget-object p1, p0, Le1/q3;->i:Ljava/lang/String;

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-direct {p0}, Le1/q3;->t0()V

    :cond_2
    :goto_0
    iget-object p1, p0, Le1/q3;->g:Ljava/util/HashMap;

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Le1/q3;->h:Ljava/util/HashMap;

    invoke-virtual {p1, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public synthetic v(Le1/c$a;Ln1/j;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->V(Le1/c;Le1/c$a;Ln1/j;)V

    return-void
.end method

.method public synthetic w(Le1/c$a;ZI)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Le1/b;->I(Le1/c;Le1/c$a;ZI)V

    return-void
.end method

.method public synthetic x(Le1/c$a;Ljava/lang/Exception;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->a(Le1/c;Le1/c$a;Ljava/lang/Exception;)V

    return-void
.end method

.method public synthetic y(Le1/c$a;Landroidx/media3/common/PlaybackException;)V
    .locals 0

    invoke-static {p0, p1, p2}, Le1/b;->M(Le1/c;Le1/c$a;Landroidx/media3/common/PlaybackException;)V

    return-void
.end method

.method public z(Le1/c$a;Landroidx/media3/exoplayer/o;)V
    .locals 1

    iget p1, p0, Le1/q3;->x:I

    iget v0, p2, Landroidx/media3/exoplayer/o;->g:I

    add-int/2addr p1, v0

    iput p1, p0, Le1/q3;->x:I

    iget p1, p0, Le1/q3;->y:I

    iget p2, p2, Landroidx/media3/exoplayer/o;->e:I

    add-int/2addr p1, p2

    iput p1, p0, Le1/q3;->y:I

    return-void
.end method

.method public z0()Landroid/media/metrics/LogSessionId;
    .locals 1

    iget-object v0, p0, Le1/q3;->c:Landroid/media/metrics/PlaybackSession;

    invoke-static {v0}, Le1/g3;->a(Landroid/media/metrics/PlaybackSession;)Landroid/media/metrics/LogSessionId;

    move-result-object v0

    return-object v0
.end method
