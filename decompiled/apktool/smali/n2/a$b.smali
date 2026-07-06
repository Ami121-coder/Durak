.class final Ln2/a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/m0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln2/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field final synthetic a:Ln2/a;


# direct methods
.method private constructor <init>(Ln2/a;)V
    .locals 0

    iput-object p1, p0, Ln2/a$b;->a:Ln2/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Ln2/a;Ln2/a$a;)V
    .locals 0

    invoke-direct {p0, p1}, Ln2/a$b;-><init>(Ln2/a;)V

    return-void
.end method


# virtual methods
.method public d(J)Lv1/m0$a;
    .locals 10

    iget-object v0, p0, Ln2/a$b;->a:Ln2/a;

    invoke-static {v0}, Ln2/a;->d(Ln2/a;)Ln2/i;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Ln2/i;->c(J)J

    move-result-wide v0

    iget-object v2, p0, Ln2/a$b;->a:Ln2/a;

    invoke-static {v2}, Ln2/a;->e(Ln2/a;)J

    move-result-wide v2

    invoke-static {v0, v1}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    move-result-object v0

    iget-object v1, p0, Ln2/a$b;->a:Ln2/a;

    invoke-static {v1}, Ln2/a;->g(Ln2/a;)J

    move-result-wide v4

    iget-object v1, p0, Ln2/a$b;->a:Ln2/a;

    invoke-static {v1}, Ln2/a;->e(Ln2/a;)J

    move-result-wide v6

    sub-long/2addr v4, v6

    invoke-static {v4, v5}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/math/BigInteger;->multiply(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v0

    iget-object v1, p0, Ln2/a$b;->a:Ln2/a;

    invoke-static {v1}, Ln2/a;->f(Ln2/a;)J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/math/BigInteger;->divide(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v0

    invoke-virtual {v0}, Ljava/math/BigInteger;->longValue()J

    move-result-wide v0

    add-long/2addr v2, v0

    const-wide/16 v0, 0x7530

    sub-long v4, v2, v0

    iget-object v0, p0, Ln2/a$b;->a:Ln2/a;

    invoke-static {v0}, Ln2/a;->e(Ln2/a;)J

    move-result-wide v6

    iget-object v0, p0, Ln2/a$b;->a:Ln2/a;

    invoke-static {v0}, Ln2/a;->g(Ln2/a;)J

    move-result-wide v0

    const-wide/16 v2, 0x1

    sub-long v8, v0, v2

    invoke-static/range {v4 .. v9}, Ly0/n0;->p(JJJ)J

    move-result-wide v0

    new-instance v2, Lv1/m0$a;

    new-instance v3, Lv1/n0;

    invoke-direct {v3, p1, p2, v0, v1}, Lv1/n0;-><init>(JJ)V

    invoke-direct {v2, v3}, Lv1/m0$a;-><init>(Lv1/n0;)V

    return-object v2
.end method

.method public h()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public k()J
    .locals 3

    iget-object v0, p0, Ln2/a$b;->a:Ln2/a;

    invoke-static {v0}, Ln2/a;->d(Ln2/a;)Ln2/i;

    move-result-object v0

    iget-object v1, p0, Ln2/a$b;->a:Ln2/a;

    invoke-static {v1}, Ln2/a;->f(Ln2/a;)J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Ln2/i;->b(J)J

    move-result-wide v0

    return-wide v0
.end method
