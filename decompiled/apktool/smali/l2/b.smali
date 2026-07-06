.class final Ll2/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ll2/g;


# instance fields
.field private final a:J

.field private final b:Ly0/o;

.field private final c:Ly0/o;

.field private final d:I

.field private e:J


# direct methods
.method public constructor <init>(JJJ)V
    .locals 11

    .prologue
    move-object v0, p0

    move-wide v5, p1

    move-wide v1, p3

    move-wide/from16 v3, p5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide v5, v0, Ll2/b;->e:J

    iput-wide v3, v0, Ll2/b;->a:J

    new-instance v7, Ly0/o;

    invoke-direct {v7}, Ly0/o;-><init>()V

    iput-object v7, v0, Ll2/b;->b:Ly0/o;

    new-instance v8, Ly0/o;

    invoke-direct {v8}, Ly0/o;-><init>()V

    iput-object v8, v0, Ll2/b;->c:Ly0/o;

    const-wide/16 v9, 0x0

    invoke-virtual {v7, v9, v10}, Ly0/o;->a(J)V

    invoke-virtual {v8, p3, p4}, Ly0/o;->a(J)V

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v7, v5, v7

    const v8, -0x7fffffff

    if-eqz v7, :cond_1

    sub-long/2addr v1, v3

    const-wide/16 v3, 0x8

    sget-object v7, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    move-wide v5, p1

    invoke-static/range {v1 .. v7}, Ly0/n0;->U0(JJJLjava/math/RoundingMode;)J

    move-result-wide v1

    cmp-long v3, v1, v9

    if-lez v3, :cond_0

    const-wide/32 v3, 0x7fffffff

    cmp-long v3, v1, v3

    if-gtz v3, :cond_0

    long-to-int v8, v1

    :cond_0
    iput v8, v0, Ll2/b;->d:I

    goto :goto_0

    :cond_1
    iput v8, v0, Ll2/b;->d:I

    :goto_0
    return-void
.end method


# virtual methods
.method public a(J)J
    .locals 2

    iget-object v0, p0, Ll2/b;->c:Ly0/o;

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1, v1}, Ly0/n0;->e(Ly0/o;JZZ)I

    move-result p1

    iget-object p2, p0, Ll2/b;->b:Ly0/o;

    invoke-virtual {p2, p1}, Ly0/o;->b(I)J

    move-result-wide p1

    return-wide p1
.end method

.method public b(J)Z
    .locals 3

    .prologue
    iget-object v0, p0, Ll2/b;->b:Ly0/o;

    invoke-virtual {v0}, Ly0/o;->c()I

    move-result v1

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    invoke-virtual {v0, v1}, Ly0/o;->b(I)J

    move-result-wide v0

    sub-long/2addr p1, v0

    const-wide/32 v0, 0x186a0

    cmp-long p1, p1, v0

    if-gez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    return v2
.end method

.method public c(JJ)V
    .locals 1

    .prologue
    invoke-virtual {p0, p1, p2}, Ll2/b;->b(J)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Ll2/b;->b:Ly0/o;

    invoke-virtual {v0, p1, p2}, Ly0/o;->a(J)V

    iget-object p1, p0, Ll2/b;->c:Ly0/o;

    invoke-virtual {p1, p3, p4}, Ly0/o;->a(J)V

    return-void
.end method

.method public d(J)Lv1/m0$a;
    .locals 7

    .prologue
    iget-object v0, p0, Ll2/b;->b:Ly0/o;

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1, v1}, Ly0/n0;->e(Ly0/o;JZZ)I

    move-result v0

    new-instance v2, Lv1/n0;

    iget-object v3, p0, Ll2/b;->b:Ly0/o;

    invoke-virtual {v3, v0}, Ly0/o;->b(I)J

    move-result-wide v3

    iget-object v5, p0, Ll2/b;->c:Ly0/o;

    invoke-virtual {v5, v0}, Ly0/o;->b(I)J

    move-result-wide v5

    invoke-direct {v2, v3, v4, v5, v6}, Lv1/n0;-><init>(JJ)V

    iget-wide v3, v2, Lv1/n0;->a:J

    cmp-long p1, v3, p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Ll2/b;->b:Ly0/o;

    invoke-virtual {p1}, Ly0/o;->c()I

    move-result p1

    sub-int/2addr p1, v1

    if-ne v0, p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Lv1/n0;

    iget-object p2, p0, Ll2/b;->b:Ly0/o;

    add-int/2addr v0, v1

    invoke-virtual {p2, v0}, Ly0/o;->b(I)J

    move-result-wide v3

    iget-object p2, p0, Ll2/b;->c:Ly0/o;

    invoke-virtual {p2, v0}, Ly0/o;->b(I)J

    move-result-wide v0

    invoke-direct {p1, v3, v4, v0, v1}, Lv1/n0;-><init>(JJ)V

    new-instance p2, Lv1/m0$a;

    invoke-direct {p2, v2, p1}, Lv1/m0$a;-><init>(Lv1/n0;Lv1/n0;)V

    return-object p2

    :cond_1
    :goto_0
    new-instance p1, Lv1/m0$a;

    invoke-direct {p1, v2}, Lv1/m0$a;-><init>(Lv1/n0;)V

    return-object p1
.end method

.method e(J)V
    .locals 0

    iput-wide p1, p0, Ll2/b;->e:J

    return-void
.end method

.method public g()J
    .locals 2

    iget-wide v0, p0, Ll2/b;->a:J

    return-wide v0
.end method

.method public h()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public j()I
    .locals 1

    iget v0, p0, Ll2/b;->d:I

    return v0
.end method

.method public k()J
    .locals 2

    iget-wide v0, p0, Ll2/b;->e:J

    return-wide v0
.end method
