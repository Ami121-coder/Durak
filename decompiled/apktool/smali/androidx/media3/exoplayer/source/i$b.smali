.class final Landroidx/media3/exoplayer/source/i$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/r;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private final a:Landroidx/media3/common/a;


# direct methods
.method public constructor <init>(Landroidx/media3/common/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/i$b;->a:Landroidx/media3/common/a;

    return-void
.end method


# virtual methods
.method public b(Lv1/t;)V
    .locals 4

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-interface {p1, v0, v1}, Lv1/t;->d(II)Lv1/s0;

    move-result-object v0

    new-instance v1, Lv1/m0$b;

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct {v1, v2, v3}, Lv1/m0$b;-><init>(J)V

    invoke-interface {p1, v1}, Lv1/t;->e(Lv1/m0;)V

    invoke-interface {p1}, Lv1/t;->i()V

    iget-object p1, p0, Landroidx/media3/exoplayer/source/i$b;->a:Landroidx/media3/common/a;

    invoke-virtual {p1}, Landroidx/media3/common/a;->a()Landroidx/media3/common/a$b;

    move-result-object p1

    const-string v1, "text/x-unknown"

    invoke-virtual {p1, v1}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object p1

    iget-object v1, p0, Landroidx/media3/exoplayer/source/i$b;->a:Landroidx/media3/common/a;

    iget-object v1, v1, Landroidx/media3/common/a;->n:Ljava/lang/String;

    invoke-virtual {p1, v1}, Landroidx/media3/common/a$b;->O(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object p1

    invoke-interface {v0, p1}, Lv1/s0;->b(Landroidx/media3/common/a;)V

    return-void
.end method

.method public c(Lv1/s;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public e(Lv1/s;Lv1/l0;)I
    .locals 0

    .prologue
    const p2, 0x7fffffff

    invoke-interface {p1, p2}, Lv1/s;->a(I)I

    move-result p1

    const/4 p2, -0x1

    if-ne p1, p2, :cond_0

    return p2

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public synthetic f()Lv1/r;
    .locals 1

    invoke-static {p0}, Lv1/q;->b(Lv1/r;)Lv1/r;

    move-result-object v0

    return-object v0
.end method

.method public synthetic i()Ljava/util/List;
    .locals 1

    invoke-static {p0}, Lv1/q;->a(Lv1/r;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public release()V
    .locals 0

    return-void
.end method

.method public seek(JJ)V
    .locals 0

    return-void
.end method
