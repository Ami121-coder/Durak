.class final Lq2/e$b;
.super Lp2/o;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq2/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation


# instance fields
.field private l:J


# direct methods
.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lp2/o;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lq2/e$a;)V
    .locals 0

    invoke-direct {p0}, Lq2/e$b;-><init>()V

    return-void
.end method

.method static synthetic u(Lq2/e$b;J)J
    .locals 0

    iput-wide p1, p0, Lq2/e$b;->l:J

    return-wide p1
.end method


# virtual methods
.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Lq2/e$b;

    invoke-virtual {p0, p1}, Lq2/e$b;->v(Lq2/e$b;)I

    move-result p1

    return p1
.end method

.method public v(Lq2/e$b;)I
    .locals 8

    .prologue
    invoke-virtual {p0}, Ld1/a;->j()Z

    move-result v0

    invoke-virtual {p1}, Ld1/a;->j()Z

    move-result v1

    const/4 v2, -0x1

    const/4 v3, 0x1

    if-eq v0, v1, :cond_1

    invoke-virtual {p0}, Ld1/a;->j()Z

    move-result p1

    if-eqz p1, :cond_0

    move v2, v3

    :cond_0
    return v2

    :cond_1
    iget-wide v0, p0, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    iget-wide v4, p1, Landroidx/media3/decoder/DecoderInputBuffer;->g:J

    sub-long/2addr v0, v4

    const-wide/16 v4, 0x0

    cmp-long v6, v0, v4

    if-nez v6, :cond_2

    iget-wide v0, p0, Lq2/e$b;->l:J

    iget-wide v6, p1, Lq2/e$b;->l:J

    sub-long/2addr v0, v6

    cmp-long p1, v0, v4

    if-nez p1, :cond_2

    const/4 p1, 0x0

    return p1

    :cond_2
    cmp-long p1, v0, v4

    if-lez p1, :cond_3

    move v2, v3

    :cond_3
    return v2
.end method
