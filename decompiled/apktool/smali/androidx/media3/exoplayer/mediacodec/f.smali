.class final Landroidx/media3/exoplayer/mediacodec/f;
.super Landroidx/media3/decoder/DecoderInputBuffer;
.source "SourceFile"


# instance fields
.field private k:J

.field private l:I

.field private m:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x2

    invoke-direct {p0, v0}, Landroidx/media3/decoder/DecoderInputBuffer;-><init>(I)V

    const/16 v0, 0x20

    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->m:I

    return-void
.end method

.method private v(Landroidx/media3/decoder/DecoderInputBuffer;)Z
    .locals 4

    .prologue
    invoke-virtual {p0}, Landroidx/media3/exoplayer/mediacodec/f;->z()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->l:I

    iget v2, p0, Landroidx/media3/exoplayer/mediacodec/f;->m:I

    const/4 v3, 0x0

    if-lt v0, v2, :cond_1

    return v3

    :cond_1
    iget-object p1, p1, Landroidx/media3/decoder/DecoderInputBuffer;->e:Ljava/nio/ByteBuffer;

    if-eqz p1, :cond_2

    iget-object v0, p0, Landroidx/media3/decoder/DecoderInputBuffer;->e:Ljava/nio/ByteBuffer;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v0

    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result p1

    add-int/2addr v0, p1

    const p1, 0x2ee000

    if-le v0, p1, :cond_2

    return v3

    :cond_2
    return v1
.end method


# virtual methods
.method public A(I)V
    .locals 1

    .prologue
    if-lez p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->a(Z)V

    iput p1, p0, Landroidx/media3/exoplayer/mediacodec/f;->m:I

    return-void
.end method

.method public g()V
    .locals 1

    invoke-super {p0}, Landroidx/media3/decoder/DecoderInputBuffer;->g()V

    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->l:I

    return-void
.end method

.method public u(Landroidx/media3/decoder/DecoderInputBuffer;)Z
    .locals 4

    .prologue
    invoke-virtual {p1}, Landroidx/media3/decoder/DecoderInputBuffer;->r()Z

    move-result v0

    const/4 v1, 0x1

    xor-int/2addr v0, v1

    invoke-static {v0}, Ly0/a;->a(Z)V

    invoke-virtual {p1}, Ld1/a;->i()Z

    move-result v0

    xor-int/2addr v0, v1

    invoke-static {v0}, Ly0/a;->a(Z)V

    invoke-virtual {p1}, Ld1/a;->j()Z

    move-result v0

    xor-int/2addr v0, v1

    invoke-static {v0}, Ly0/a;->a(Z)V

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/mediacodec/f;->v(Landroidx/media3/decoder/DecoderInputBuffer;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->l:I

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Landroidx/media3/exoplayer/mediacodec/f;->l:I

    if-nez v0, :cond_1

    iget-wide v2, p1, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    iput-wide v2, p0, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    invoke-virtual {p1}, Ld1/a;->l()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0, v1}, Ld1/a;->n(I)V

    :cond_1
    iget-object v0, p1, Landroidx/media3/decoder/DecoderInputBuffer;->e:Ljava/nio/ByteBuffer;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    move-result v2

    invoke-virtual {p0, v2}, Landroidx/media3/decoder/DecoderInputBuffer;->p(I)V

    iget-object v2, p0, Landroidx/media3/decoder/DecoderInputBuffer;->e:Ljava/nio/ByteBuffer;

    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    :cond_2
    iget-wide v2, p1, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    iput-wide v2, p0, Landroidx/media3/exoplayer/mediacodec/f;->k:J

    return v1
.end method

.method public w()J
    .locals 2

    iget-wide v0, p0, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    return-wide v0
.end method

.method public x()J
    .locals 2

    iget-wide v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->k:J

    return-wide v0
.end method

.method public y()I
    .locals 1

    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->l:I

    return v0
.end method

.method public z()Z
    .locals 1

    .prologue
    iget v0, p0, Landroidx/media3/exoplayer/mediacodec/f;->l:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method
