.class public Lv1/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/m0;


# instance fields
.field private final a:J

.field private final b:J

.field private final c:I

.field private final d:J

.field private final e:I

.field private final f:J

.field private final g:Z


# direct methods
.method public constructor <init>(JJIIZ)V
    .locals 1

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lv1/i;->a:J

    iput-wide p3, p0, Lv1/i;->b:J

    const/4 v0, -0x1

    if-ne p6, v0, :cond_0

    const/4 p6, 0x1

    :cond_0
    iput p6, p0, Lv1/i;->c:I

    iput p5, p0, Lv1/i;->e:I

    iput-boolean p7, p0, Lv1/i;->g:Z

    const-wide/16 p6, -0x1

    cmp-long v0, p1, p6

    if-nez v0, :cond_1

    iput-wide p6, p0, Lv1/i;->d:J

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Lv1/i;->f:J

    goto :goto_0

    :cond_1
    sub-long p6, p1, p3

    iput-wide p6, p0, Lv1/i;->d:J

    invoke-static {p1, p2, p3, p4, p5}, Lv1/i;->e(JJI)J

    move-result-wide p1

    iput-wide p1, p0, Lv1/i;->f:J

    :goto_0
    return-void
.end method

.method private b(J)J
    .locals 5

    .prologue
    iget v0, p0, Lv1/i;->e:I

    int-to-long v0, v0

    mul-long/2addr p1, v0

    const-wide/32 v0, 0x7a1200

    div-long/2addr p1, v0

    iget v0, p0, Lv1/i;->c:I

    int-to-long v1, v0

    div-long/2addr p1, v1

    int-to-long v1, v0

    mul-long/2addr p1, v1

    iget-wide v1, p0, Lv1/i;->d:J

    const-wide/16 v3, -0x1

    cmp-long v3, v1, v3

    if-eqz v3, :cond_0

    int-to-long v3, v0

    sub-long/2addr v1, v3

    invoke-static {p1, p2, v1, v2}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p1

    :cond_0
    const-wide/16 v0, 0x0

    invoke-static {p1, p2, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p1

    iget-wide v0, p0, Lv1/i;->b:J

    add-long/2addr v0, p1

    return-wide v0
.end method

.method private static e(JJI)J
    .locals 2

    const-wide/16 v0, 0x0

    sub-long/2addr p0, p2

    invoke-static {v0, v1, p0, p1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p0

    const-wide/32 p2, 0x7a1200

    mul-long/2addr p0, p2

    int-to-long p2, p4

    div-long/2addr p0, p2

    return-wide p0
.end method


# virtual methods
.method public c(J)J
    .locals 3

    iget-wide v0, p0, Lv1/i;->b:J

    iget v2, p0, Lv1/i;->e:I

    invoke-static {p1, p2, v0, v1, v2}, Lv1/i;->e(JJI)J

    move-result-wide p1

    return-wide p1
.end method

.method public d(J)Lv1/m0$a;
    .locals 9

    .prologue
    iget-wide v0, p0, Lv1/i;->d:J

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lv1/i;->g:Z

    if-nez v0, :cond_0

    new-instance p1, Lv1/m0$a;

    new-instance p2, Lv1/n0;

    const-wide/16 v0, 0x0

    iget-wide v2, p0, Lv1/i;->b:J

    invoke-direct {p2, v0, v1, v2, v3}, Lv1/n0;-><init>(JJ)V

    invoke-direct {p1, p2}, Lv1/m0$a;-><init>(Lv1/n0;)V

    return-object p1

    :cond_0
    invoke-direct {p0, p1, p2}, Lv1/i;->b(J)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lv1/i;->c(J)J

    move-result-wide v4

    new-instance v6, Lv1/n0;

    invoke-direct {v6, v4, v5, v0, v1}, Lv1/n0;-><init>(JJ)V

    iget-wide v7, p0, Lv1/i;->d:J

    cmp-long v2, v7, v2

    if-eqz v2, :cond_2

    cmp-long p1, v4, p1

    if-gez p1, :cond_2

    iget p1, p0, Lv1/i;->c:I

    int-to-long v2, p1

    add-long/2addr v2, v0

    iget-wide v4, p0, Lv1/i;->a:J

    cmp-long p2, v2, v4

    if-ltz p2, :cond_1

    goto :goto_0

    :cond_1
    int-to-long p1, p1

    add-long/2addr v0, p1

    invoke-virtual {p0, v0, v1}, Lv1/i;->c(J)J

    move-result-wide p1

    new-instance v2, Lv1/n0;

    invoke-direct {v2, p1, p2, v0, v1}, Lv1/n0;-><init>(JJ)V

    new-instance p1, Lv1/m0$a;

    invoke-direct {p1, v6, v2}, Lv1/m0$a;-><init>(Lv1/n0;Lv1/n0;)V

    return-object p1

    :cond_2
    :goto_0
    new-instance p1, Lv1/m0$a;

    invoke-direct {p1, v6}, Lv1/m0$a;-><init>(Lv1/n0;)V

    return-object p1
.end method

.method public h()Z
    .locals 4

    .prologue
    iget-wide v0, p0, Lv1/i;->d:J

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lv1/i;->g:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public k()J
    .locals 2

    iget-wide v0, p0, Lv1/i;->f:J

    return-wide v0
.end method
