.class public abstract Lp2/j;
.super Ld1/i;
.source "SourceFile"

# interfaces
.implements Lp2/l;


# instance fields
.field private final o:Ljava/lang/String;


# direct methods
.method protected constructor <init>(Ljava/lang/String;)V
    .locals 2

    const/4 v0, 0x2

    new-array v1, v0, [Lp2/o;

    new-array v0, v0, [Lp2/p;

    invoke-direct {p0, v1, v0}, Ld1/i;-><init>([Landroidx/media3/decoder/DecoderInputBuffer;[Ld1/h;)V

    iput-object p1, p0, Lp2/j;->o:Ljava/lang/String;

    const/16 p1, 0x400

    invoke-virtual {p0, p1}, Ld1/i;->w(I)V

    return-void
.end method

.method static synthetic x(Lp2/j;Ld1/h;)V
    .locals 0

    invoke-virtual {p0, p1}, Ld1/i;->t(Ld1/h;)V

    return-void
.end method


# virtual methods
.method protected final A(Ljava/lang/Throwable;)Landroidx/media3/extractor/text/SubtitleDecoderException;
    .locals 2

    new-instance v0, Landroidx/media3/extractor/text/SubtitleDecoderException;

    const-string v1, "Unexpected decode error"

    invoke-direct {v0, v1, p1}, Landroidx/media3/extractor/text/SubtitleDecoderException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0
.end method

.method protected final B(Lp2/o;Lp2/p;Z)Landroidx/media3/extractor/text/SubtitleDecoderException;
    .locals 8

    .prologue
    :try_start_0
    iget-object v0, p1, Landroidx/media3/decoder/DecoderInputBuffer;->e:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v1

    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    move-result v0

    invoke-virtual {p0, v1, v0, p3}, Lp2/j;->C([BIZ)Lp2/k;

    move-result-object v5

    iget-wide v3, p1, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    iget-wide v6, p1, Lp2/o;->k:J

    move-object v2, p2

    invoke-virtual/range {v2 .. v7}, Lp2/p;->p(JLp2/k;J)V

    const/4 p1, 0x0

    iput-boolean p1, p2, Ld1/h;->e:Z
    :try_end_0
    .catch Landroidx/media3/extractor/text/SubtitleDecoderException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p1, 0x0

    return-object p1

    :catch_0
    move-exception p1

    return-object p1
.end method

.method protected abstract C([BIZ)Lp2/k;
.end method

.method public b(J)V
    .locals 0

    return-void
.end method

.method protected bridge synthetic i()Landroidx/media3/decoder/DecoderInputBuffer;
    .locals 1

    invoke-virtual {p0}, Lp2/j;->y()Lp2/o;

    move-result-object v0

    return-object v0
.end method

.method protected bridge synthetic j()Ld1/h;
    .locals 1

    invoke-virtual {p0}, Lp2/j;->z()Lp2/p;

    move-result-object v0

    return-object v0
.end method

.method protected bridge synthetic k(Ljava/lang/Throwable;)Landroidx/media3/decoder/DecoderException;
    .locals 0

    invoke-virtual {p0, p1}, Lp2/j;->A(Ljava/lang/Throwable;)Landroidx/media3/extractor/text/SubtitleDecoderException;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic l(Landroidx/media3/decoder/DecoderInputBuffer;Ld1/h;Z)Landroidx/media3/decoder/DecoderException;
    .locals 0

    check-cast p1, Lp2/o;

    check-cast p2, Lp2/p;

    invoke-virtual {p0, p1, p2, p3}, Lp2/j;->B(Lp2/o;Lp2/p;Z)Landroidx/media3/extractor/text/SubtitleDecoderException;

    move-result-object p1

    return-object p1
.end method

.method protected final y()Lp2/o;
    .locals 1

    new-instance v0, Lp2/o;

    invoke-direct {v0}, Lp2/o;-><init>()V

    return-object v0
.end method

.method protected final z()Lp2/p;
    .locals 1

    new-instance v0, Lp2/j$a;

    invoke-direct {v0, p0}, Lp2/j$a;-><init>(Lp2/j;)V

    return-object v0
.end method
