.class final Ln2/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln2/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln2/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation


# instance fields
.field private a:Lv1/b0;

.field private b:Lv1/b0$a;

.field private c:J

.field private d:J


# direct methods
.method public constructor <init>(Lv1/b0;Lv1/b0$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln2/b$a;->a:Lv1/b0;

    iput-object p2, p0, Ln2/b$a;->b:Lv1/b0$a;

    const-wide/16 p1, -0x1

    iput-wide p1, p0, Ln2/b$a;->c:J

    iput-wide p1, p0, Ln2/b$a;->d:J

    return-void
.end method


# virtual methods
.method public a(Lv1/s;)J
    .locals 6

    .prologue
    iget-wide v0, p0, Ln2/b$a;->d:J

    const-wide/16 v2, 0x0

    cmp-long p1, v0, v2

    const-wide/16 v2, -0x1

    if-ltz p1, :cond_0

    const-wide/16 v4, 0x2

    add-long/2addr v0, v4

    neg-long v0, v0

    iput-wide v2, p0, Ln2/b$a;->d:J

    return-wide v0

    :cond_0
    return-wide v2
.end method

.method public b()Lv1/m0;
    .locals 4

    .prologue
    iget-wide v0, p0, Ln2/b$a;->c:J

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->g(Z)V

    new-instance v0, Lv1/a0;

    iget-object v1, p0, Ln2/b$a;->a:Lv1/b0;

    iget-wide v2, p0, Ln2/b$a;->c:J

    invoke-direct {v0, v1, v2, v3}, Lv1/a0;-><init>(Lv1/b0;J)V

    return-object v0
.end method

.method public c(J)V
    .locals 2

    iget-object v0, p0, Ln2/b$a;->b:Lv1/b0$a;

    iget-object v0, v0, Lv1/b0$a;->a:[J

    const/4 v1, 0x1

    invoke-static {v0, p1, p2, v1, v1}, Ly0/n0;->g([JJZZ)I

    move-result p1

    aget-wide p1, v0, p1

    iput-wide p1, p0, Ln2/b$a;->d:J

    return-void
.end method

.method public d(J)V
    .locals 0

    iput-wide p1, p0, Ln2/b$a;->c:J

    return-void
.end method
