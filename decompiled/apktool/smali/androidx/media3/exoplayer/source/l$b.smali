.class public final Landroidx/media3/exoplayer/source/l$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/source/r$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:J


# direct methods
.method public constructor <init>(JLandroidx/media3/exoplayer/source/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/l$b;->a:J

    return-void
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

.method public c(Landroidx/media3/exoplayer/upstream/b;)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    return-object p0
.end method

.method public bridge synthetic d(Lv0/r;)Landroidx/media3/exoplayer/source/r;
    .locals 0

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/l$b;->f(Lv0/r;)Landroidx/media3/exoplayer/source/l;

    move-result-object p1

    return-object p1
.end method

.method public e(Li1/o;)Landroidx/media3/exoplayer/source/r$a;
    .locals 0

    return-object p0
.end method

.method public f(Lv0/r;)Landroidx/media3/exoplayer/source/l;
    .locals 7

    new-instance v6, Landroidx/media3/exoplayer/source/l;

    iget-wide v2, p0, Landroidx/media3/exoplayer/source/l$b;->a:J

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, v6

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Landroidx/media3/exoplayer/source/l;-><init>(Lv0/r;JLandroidx/media3/exoplayer/source/j;Landroidx/media3/exoplayer/source/l$a;)V

    return-object v6
.end method
