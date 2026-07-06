.class public final Landroidx/media3/exoplayer/source/b0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/source/r$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Landroidx/media3/datasource/a$a;

.field private b:Landroidx/media3/exoplayer/source/v$a;

.field private c:Li1/o;

.field private d:Landroidx/media3/exoplayer/upstream/b;

.field private e:I


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/a$a;Landroidx/media3/exoplayer/source/v$a;)V
    .locals 6

    new-instance v3, Landroidx/media3/exoplayer/drm/g;

    invoke-direct {v3}, Landroidx/media3/exoplayer/drm/g;-><init>()V

    new-instance v4, Landroidx/media3/exoplayer/upstream/a;

    invoke-direct {v4}, Landroidx/media3/exoplayer/upstream/a;-><init>()V

    const/high16 v5, 0x100000

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/source/b0$b;-><init>(Landroidx/media3/datasource/a$a;Landroidx/media3/exoplayer/source/v$a;Li1/o;Landroidx/media3/exoplayer/upstream/b;I)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/a$a;Landroidx/media3/exoplayer/source/v$a;Li1/o;Landroidx/media3/exoplayer/upstream/b;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/b0$b;->a:Landroidx/media3/datasource/a$a;

    iput-object p2, p0, Landroidx/media3/exoplayer/source/b0$b;->b:Landroidx/media3/exoplayer/source/v$a;

    iput-object p3, p0, Landroidx/media3/exoplayer/source/b0$b;->c:Li1/o;

    iput-object p4, p0, Landroidx/media3/exoplayer/source/b0$b;->d:Landroidx/media3/exoplayer/upstream/b;

    iput p5, p0, Landroidx/media3/exoplayer/source/b0$b;->e:I

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/a$a;Lv1/x;)V
    .locals 1

    new-instance v0, Ln1/s;

    invoke-direct {v0, p2}, Ln1/s;-><init>(Lv1/x;)V

    invoke-direct {p0, p1, v0}, Landroidx/media3/exoplayer/source/b0$b;-><init>(Landroidx/media3/datasource/a$a;Landroidx/media3/exoplayer/source/v$a;)V

    return-void
.end method

.method public static synthetic f(Lv1/x;Le1/s3;)Landroidx/media3/exoplayer/source/v;
    .locals 0

    invoke-static {p0, p1}, Landroidx/media3/exoplayer/source/b0$b;->h(Lv1/x;Le1/s3;)Landroidx/media3/exoplayer/source/v;

    move-result-object p0

    return-object p0
.end method

.method private static synthetic h(Lv1/x;Le1/s3;)Landroidx/media3/exoplayer/source/v;
    .locals 0

    new-instance p1, Ln1/b;

    invoke-direct {p1, p0}, Ln1/b;-><init>(Lv1/x;)V

    return-object p1
.end method


# virtual methods
.method public synthetic a(Lp2/s$a;)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    invoke-static {p0, p1}, Ln1/l;->b(Landroidx/media3/exoplayer/source/r$a;Lp2/s$a;)Landroidx/media3/exoplayer/source/r$a;

    move-result-object p1

    return-object p1
.end method

.method public synthetic b(Z)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    invoke-static {p0, p1}, Ln1/l;->a(Landroidx/media3/exoplayer/source/r$a;Z)Landroidx/media3/exoplayer/source/r$a;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic c(Landroidx/media3/exoplayer/upstream/b;)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/b0$b;->j(Landroidx/media3/exoplayer/upstream/b;)Landroidx/media3/exoplayer/source/b0$b;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Lv0/r;)Landroidx/media3/exoplayer/source/r;
    .locals 0

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/b0$b;->g(Lv0/r;)Landroidx/media3/exoplayer/source/b0;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic e(Li1/o;)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/b0$b;->i(Li1/o;)Landroidx/media3/exoplayer/source/b0$b;

    move-result-object p1

    return-object p1
.end method

.method public g(Lv0/r;)Landroidx/media3/exoplayer/source/b0;
    .locals 9

    iget-object v0, p1, Lv0/r;->b:Lv0/r$h;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Landroidx/media3/exoplayer/source/b0;

    iget-object v3, p0, Landroidx/media3/exoplayer/source/b0$b;->a:Landroidx/media3/datasource/a$a;

    iget-object v4, p0, Landroidx/media3/exoplayer/source/b0$b;->b:Landroidx/media3/exoplayer/source/v$a;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/b0$b;->c:Li1/o;

    invoke-interface {v1, p1}, Li1/o;->a(Lv0/r;)Landroidx/media3/exoplayer/drm/i;

    move-result-object v5

    iget-object v6, p0, Landroidx/media3/exoplayer/source/b0$b;->d:Landroidx/media3/exoplayer/upstream/b;

    iget v7, p0, Landroidx/media3/exoplayer/source/b0$b;->e:I

    const/4 v8, 0x0

    move-object v1, v0

    move-object v2, p1

    invoke-direct/range {v1 .. v8}, Landroidx/media3/exoplayer/source/b0;-><init>(Lv0/r;Landroidx/media3/datasource/a$a;Landroidx/media3/exoplayer/source/v$a;Landroidx/media3/exoplayer/drm/i;Landroidx/media3/exoplayer/upstream/b;ILandroidx/media3/exoplayer/source/b0$a;)V

    return-object v0
.end method

.method public i(Li1/o;)Landroidx/media3/exoplayer/source/b0$b;
    .locals 1

    const-string v0, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior."

    invoke-static {p1, v0}, Ly0/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Li1/o;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/b0$b;->c:Li1/o;

    return-object p0
.end method

.method public j(Landroidx/media3/exoplayer/upstream/b;)Landroidx/media3/exoplayer/source/b0$b;
    .locals 1

    const-string v0, "MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior."

    invoke-static {p1, v0}, Ly0/a;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/exoplayer/upstream/b;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/b0$b;->d:Landroidx/media3/exoplayer/upstream/b;

    return-object p0
.end method
