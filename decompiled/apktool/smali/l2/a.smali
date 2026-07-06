.class final Ll2/a;
.super Lv1/i;
.source "SourceFile"

# interfaces
.implements Ll2/g;


# instance fields
.field private final h:I

.field private final i:J


# direct methods
.method public constructor <init>(JJIIZ)V
    .locals 0

    .prologue
    invoke-direct/range {p0 .. p7}, Lv1/i;-><init>(JJIIZ)V

    iput p5, p0, Ll2/a;->h:I

    const-wide/16 p3, -0x1

    cmp-long p5, p1, p3

    if-eqz p5, :cond_0

    goto :goto_0

    :cond_0
    move-wide p1, p3

    :goto_0
    iput-wide p1, p0, Ll2/a;->i:J

    return-void
.end method

.method public constructor <init>(JJLv1/i0$a;Z)V
    .locals 8

    iget v5, p5, Lv1/i0$a;->f:I

    iget v6, p5, Lv1/i0$a;->c:I

    move-object v0, p0

    move-wide v1, p1

    move-wide v3, p3

    move v7, p6

    invoke-direct/range {v0 .. v7}, Ll2/a;-><init>(JJIIZ)V

    return-void
.end method


# virtual methods
.method public a(J)J
    .locals 0

    invoke-virtual {p0, p1, p2}, Lv1/i;->c(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public g()J
    .locals 2

    iget-wide v0, p0, Ll2/a;->i:J

    return-wide v0
.end method

.method public j()I
    .locals 1

    iget v0, p0, Ll2/a;->h:I

    return v0
.end method
