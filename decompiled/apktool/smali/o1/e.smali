.class public abstract Lo1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/upstream/Loader$e;


# instance fields
.field public final a:J

.field public final b:Lb1/h;

.field public final c:I

.field public final d:Landroidx/media3/common/a;

.field public final e:I

.field public final f:Ljava/lang/Object;

.field public final g:J

.field public final h:J

.field protected final i:Lb1/l;


# direct methods
.method public constructor <init>(Landroidx/media3/datasource/a;Lb1/h;ILandroidx/media3/common/a;ILjava/lang/Object;JJ)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lb1/l;

    invoke-direct {v0, p1}, Lb1/l;-><init>(Landroidx/media3/datasource/a;)V

    iput-object v0, p0, Lo1/e;->i:Lb1/l;

    invoke-static {p2}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lb1/h;

    iput-object p1, p0, Lo1/e;->b:Lb1/h;

    iput p3, p0, Lo1/e;->c:I

    iput-object p4, p0, Lo1/e;->d:Landroidx/media3/common/a;

    iput p5, p0, Lo1/e;->e:I

    iput-object p6, p0, Lo1/e;->f:Ljava/lang/Object;

    iput-wide p7, p0, Lo1/e;->g:J

    iput-wide p9, p0, Lo1/e;->h:J

    invoke-static {}, Ln1/i;->a()J

    move-result-wide p1

    iput-wide p1, p0, Lo1/e;->a:J

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    iget-object v0, p0, Lo1/e;->i:Lb1/l;

    invoke-virtual {v0}, Lb1/l;->k()J

    move-result-wide v0

    return-wide v0
.end method

.method public final c()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lo1/e;->i:Lb1/l;

    invoke-virtual {v0}, Lb1/l;->m()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final d()Landroid/net/Uri;
    .locals 1

    iget-object v0, p0, Lo1/e;->i:Lb1/l;

    invoke-virtual {v0}, Lb1/l;->l()Landroid/net/Uri;

    move-result-object v0

    return-object v0
.end method
