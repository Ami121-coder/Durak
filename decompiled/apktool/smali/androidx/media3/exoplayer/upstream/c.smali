.class public final Landroidx/media3/exoplayer/upstream/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/upstream/Loader$e;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/upstream/c$a;
    }
.end annotation


# instance fields
.field public final a:J

.field public final b:Lb1/h;

.field public final c:I

.field private final d:Lb1/l;

.field private final e:Landroidx/media3/exoplayer/upstream/c$a;

.field private volatile f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/a;Landroid/net/Uri;ILandroidx/media3/exoplayer/upstream/c$a;)V
    .locals 1

    new-instance v0, Lb1/h$b;

    invoke-direct {v0}, Lb1/h$b;-><init>()V

    invoke-virtual {v0, p2}, Lb1/h$b;->i(Landroid/net/Uri;)Lb1/h$b;

    move-result-object p2

    const/4 v0, 0x1

    invoke-virtual {p2, v0}, Lb1/h$b;->b(I)Lb1/h$b;

    move-result-object p2

    invoke-virtual {p2}, Lb1/h$b;->a()Lb1/h;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/media3/exoplayer/upstream/c;-><init>(Landroidx/media3/datasource/a;Lb1/h;ILandroidx/media3/exoplayer/upstream/c$a;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/datasource/a;Lb1/h;ILandroidx/media3/exoplayer/upstream/c$a;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lb1/l;

    invoke-direct {v0, p1}, Lb1/l;-><init>(Landroidx/media3/datasource/a;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/upstream/c;->d:Lb1/l;

    iput-object p2, p0, Landroidx/media3/exoplayer/upstream/c;->b:Lb1/h;

    iput p3, p0, Landroidx/media3/exoplayer/upstream/c;->c:I

    iput-object p4, p0, Landroidx/media3/exoplayer/upstream/c;->e:Landroidx/media3/exoplayer/upstream/c$a;

    invoke-static {}, Ln1/i;->a()J

    move-result-wide p1

    iput-wide p1, p0, Landroidx/media3/exoplayer/upstream/c;->a:J

    return-void
.end method


# virtual methods
.method public a()J
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/c;->d:Lb1/l;

    invoke-virtual {v0}, Lb1/l;->k()J

    move-result-wide v0

    return-wide v0
.end method

.method public final b()V
    .locals 0

    return-void
.end method

.method public c()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/c;->d:Lb1/l;

    invoke-virtual {v0}, Lb1/l;->m()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final d()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/c;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public e()Landroid/net/Uri;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/c;->d:Lb1/l;

    invoke-virtual {v0}, Lb1/l;->l()Landroid/net/Uri;

    move-result-object v0

    return-object v0
.end method

.method public final load()V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/upstream/c;->d:Lb1/l;

    invoke-virtual {v0}, Lb1/l;->n()V

    new-instance v0, Lb1/f;

    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/c;->d:Lb1/l;

    iget-object v2, p0, Landroidx/media3/exoplayer/upstream/c;->b:Lb1/h;

    invoke-direct {v0, v1, v2}, Lb1/f;-><init>(Landroidx/media3/datasource/a;Lb1/h;)V

    :try_start_0
    invoke-virtual {v0}, Lb1/f;->b()V

    iget-object v1, p0, Landroidx/media3/exoplayer/upstream/c;->d:Lb1/l;

    invoke-virtual {v1}, Lb1/l;->getUri()Landroid/net/Uri;

    move-result-object v1

    invoke-static {v1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/Uri;

    iget-object v2, p0, Landroidx/media3/exoplayer/upstream/c;->e:Landroidx/media3/exoplayer/upstream/c$a;

    invoke-interface {v2, v1, v0}, Landroidx/media3/exoplayer/upstream/c$a;->a(Landroid/net/Uri;Ljava/io/InputStream;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, p0, Landroidx/media3/exoplayer/upstream/c;->f:Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v0}, Ly0/n0;->l(Ljava/io/Closeable;)V

    return-void

    :catchall_0
    move-exception v1

    invoke-static {v0}, Ly0/n0;->l(Ljava/io/Closeable;)V

    throw v1
.end method
