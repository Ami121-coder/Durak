.class final Landroidx/media3/exoplayer/source/j0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln1/t;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/j0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private final b:Ln1/t;

.field private final c:J


# direct methods
.method public constructor <init>(Ln1/t;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/j0$a;->b:Ln1/t;

    iput-wide p2, p0, Landroidx/media3/exoplayer/source/j0$a;->c:J

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0$a;->b:Ln1/t;

    invoke-interface {v0}, Ln1/t;->a()V

    return-void
.end method

.method public b()Ln1/t;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0$a;->b:Ln1/t;

    return-object v0
.end method

.method public d(J)I
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0$a;->b:Ln1/t;

    iget-wide v1, p0, Landroidx/media3/exoplayer/source/j0$a;->c:J

    sub-long/2addr p1, v1

    invoke-interface {v0, p1, p2}, Ln1/t;->d(J)I

    move-result p1

    return p1
.end method

.method public e(Landroidx/media3/exoplayer/n1;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0$a;->b:Ln1/t;

    invoke-interface {v0, p1, p2, p3}, Ln1/t;->e(Landroidx/media3/exoplayer/n1;Landroidx/media3/decoder/DecoderInputBuffer;I)I

    move-result p1

    const/4 p3, -0x4

    if-ne p1, p3, :cond_0

    iget-wide v0, p2, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    iget-wide v2, p0, Landroidx/media3/exoplayer/source/j0$a;->c:J

    add-long/2addr v0, v2

    iput-wide v0, p2, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    :cond_0
    return p1
.end method

.method public isReady()Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/j0$a;->b:Ln1/t;

    invoke-interface {v0}, Ln1/t;->isReady()Z

    move-result v0

    return v0
.end method
