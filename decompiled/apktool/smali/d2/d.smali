.class final Ld2/d;
.super Lv1/c0;
.source "SourceFile"


# instance fields
.field private final b:J


# direct methods
.method public constructor <init>(Lv1/s;J)V
    .locals 2

    .prologue
    invoke-direct {p0, p1}, Lv1/c0;-><init>(Lv1/s;)V

    invoke-interface {p1}, Lv1/s;->getPosition()J

    move-result-wide v0

    cmp-long p1, v0, p2

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ly0/a;->a(Z)V

    iput-wide p2, p0, Ld2/d;->b:J

    return-void
.end method


# virtual methods
.method public e()J
    .locals 4

    invoke-super {p0}, Lv1/c0;->e()J

    move-result-wide v0

    iget-wide v2, p0, Ld2/d;->b:J

    sub-long/2addr v0, v2

    return-wide v0
.end method

.method public getLength()J
    .locals 4

    invoke-super {p0}, Lv1/c0;->getLength()J

    move-result-wide v0

    iget-wide v2, p0, Ld2/d;->b:J

    sub-long/2addr v0, v2

    return-wide v0
.end method

.method public getPosition()J
    .locals 4

    invoke-super {p0}, Lv1/c0;->getPosition()J

    move-result-wide v0

    iget-wide v2, p0, Ld2/d;->b:J

    sub-long/2addr v0, v2

    return-wide v0
.end method
