.class public final Landroidx/media3/extractor/metadata/scte35/a;
.super Le2/c;
.source "SourceFile"


# instance fields
.field private final a:Ly0/b0;

.field private final b:Ly0/a0;

.field private c:Ly0/g0;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Le2/c;-><init>()V

    new-instance v0, Ly0/b0;

    invoke-direct {v0}, Ly0/b0;-><init>()V

    iput-object v0, p0, Landroidx/media3/extractor/metadata/scte35/a;->a:Ly0/b0;

    new-instance v0, Ly0/a0;

    invoke-direct {v0}, Ly0/a0;-><init>()V

    iput-object v0, p0, Landroidx/media3/extractor/metadata/scte35/a;->b:Ly0/a0;

    return-void
.end method


# virtual methods
.method protected b(Le2/b;Ljava/nio/ByteBuffer;)Landroidx/media3/common/Metadata;
    .locals 7

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    iget-object v2, p0, Landroidx/media3/extractor/metadata/scte35/a;->c:Ly0/g0;

    if-eqz v2, :cond_0

    iget-wide v3, p1, Le2/b;->k:J

    invoke-virtual {v2}, Ly0/g0;->f()J

    move-result-wide v5

    cmp-long v2, v3, v5

    if-eqz v2, :cond_1

    :cond_0
    new-instance v2, Ly0/g0;

    iget-wide v3, p1, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    invoke-direct {v2, v3, v4}, Ly0/g0;-><init>(J)V

    iput-object v2, p0, Landroidx/media3/extractor/metadata/scte35/a;->c:Ly0/g0;

    iget-wide v3, p1, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    iget-wide v5, p1, Le2/b;->k:J

    sub-long/2addr v3, v5

    invoke-virtual {v2, v3, v4}, Ly0/g0;->a(J)J

    :cond_1
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object p1

    invoke-virtual {p2}, Ljava/nio/Buffer;->limit()I

    move-result p2

    iget-object v2, p0, Landroidx/media3/extractor/metadata/scte35/a;->a:Ly0/b0;

    invoke-virtual {v2, p1, p2}, Ly0/b0;->S([BI)V

    iget-object v2, p0, Landroidx/media3/extractor/metadata/scte35/a;->b:Ly0/a0;

    invoke-virtual {v2, p1, p2}, Ly0/a0;->o([BI)V

    iget-object p1, p0, Landroidx/media3/extractor/metadata/scte35/a;->b:Ly0/a0;

    const/16 p2, 0x27

    invoke-virtual {p1, p2}, Ly0/a0;->r(I)V

    iget-object p1, p0, Landroidx/media3/extractor/metadata/scte35/a;->b:Ly0/a0;

    invoke-virtual {p1, v1}, Ly0/a0;->h(I)I

    move-result p1

    int-to-long p1, p1

    const/16 v2, 0x20

    shl-long/2addr p1, v2

    iget-object v3, p0, Landroidx/media3/extractor/metadata/scte35/a;->b:Ly0/a0;

    invoke-virtual {v3, v2}, Ly0/a0;->h(I)I

    move-result v2

    int-to-long v2, v2

    or-long/2addr p1, v2

    iget-object v2, p0, Landroidx/media3/extractor/metadata/scte35/a;->b:Ly0/a0;

    const/16 v3, 0x14

    invoke-virtual {v2, v3}, Ly0/a0;->r(I)V

    iget-object v2, p0, Landroidx/media3/extractor/metadata/scte35/a;->b:Ly0/a0;

    const/16 v3, 0xc

    invoke-virtual {v2, v3}, Ly0/a0;->h(I)I

    move-result v2

    iget-object v3, p0, Landroidx/media3/extractor/metadata/scte35/a;->b:Ly0/a0;

    const/16 v4, 0x8

    invoke-virtual {v3, v4}, Ly0/a0;->h(I)I

    move-result v3

    iget-object v4, p0, Landroidx/media3/extractor/metadata/scte35/a;->a:Ly0/b0;

    const/16 v5, 0xe

    invoke-virtual {v4, v5}, Ly0/b0;->V(I)V

    if-eqz v3, :cond_6

    const/16 v4, 0xff

    if-eq v3, v4, :cond_5

    const/4 v2, 0x4

    if-eq v3, v2, :cond_4

    const/4 v2, 0x5

    if-eq v3, v2, :cond_3

    const/4 v2, 0x6

    if-eq v3, v2, :cond_2

    const/4 p1, 0x0

    goto :goto_0

    :cond_2
    iget-object v2, p0, Landroidx/media3/extractor/metadata/scte35/a;->a:Ly0/b0;

    iget-object v3, p0, Landroidx/media3/extractor/metadata/scte35/a;->c:Ly0/g0;

    invoke-static {v2, p1, p2, v3}, Landroidx/media3/extractor/metadata/scte35/TimeSignalCommand;->a(Ly0/b0;JLy0/g0;)Landroidx/media3/extractor/metadata/scte35/TimeSignalCommand;

    move-result-object p1

    goto :goto_0

    :cond_3
    iget-object v2, p0, Landroidx/media3/extractor/metadata/scte35/a;->a:Ly0/b0;

    iget-object v3, p0, Landroidx/media3/extractor/metadata/scte35/a;->c:Ly0/g0;

    invoke-static {v2, p1, p2, v3}, Landroidx/media3/extractor/metadata/scte35/SpliceInsertCommand;->a(Ly0/b0;JLy0/g0;)Landroidx/media3/extractor/metadata/scte35/SpliceInsertCommand;

    move-result-object p1

    goto :goto_0

    :cond_4
    iget-object p1, p0, Landroidx/media3/extractor/metadata/scte35/a;->a:Ly0/b0;

    invoke-static {p1}, Landroidx/media3/extractor/metadata/scte35/SpliceScheduleCommand;->a(Ly0/b0;)Landroidx/media3/extractor/metadata/scte35/SpliceScheduleCommand;

    move-result-object p1

    goto :goto_0

    :cond_5
    iget-object v3, p0, Landroidx/media3/extractor/metadata/scte35/a;->a:Ly0/b0;

    invoke-static {v3, v2, p1, p2}, Landroidx/media3/extractor/metadata/scte35/PrivateCommand;->a(Ly0/b0;IJ)Landroidx/media3/extractor/metadata/scte35/PrivateCommand;

    move-result-object p1

    goto :goto_0

    :cond_6
    new-instance p1, Landroidx/media3/extractor/metadata/scte35/SpliceNullCommand;

    invoke-direct {p1}, Landroidx/media3/extractor/metadata/scte35/SpliceNullCommand;-><init>()V

    :goto_0
    if-nez p1, :cond_7

    new-instance p1, Landroidx/media3/common/Metadata;

    new-array p2, v0, [Landroidx/media3/common/Metadata$Entry;

    invoke-direct {p1, p2}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V

    goto :goto_1

    :cond_7
    new-instance p2, Landroidx/media3/common/Metadata;

    new-array v1, v1, [Landroidx/media3/common/Metadata$Entry;

    aput-object p1, v1, v0

    invoke-direct {p2, v1}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V

    move-object p1, p2

    :goto_1
    return-object p1
.end method
