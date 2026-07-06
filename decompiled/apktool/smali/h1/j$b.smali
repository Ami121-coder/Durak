.class public Lh1/j$b;
.super Lh1/j;
.source "SourceFile"

# interfaces
.implements Lg1/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lh1/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field final i:Lh1/k$a;


# direct methods
.method public constructor <init>(JLandroidx/media3/common/a;Ljava/util/List;Lh1/k$a;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V
    .locals 10

    const/4 v9, 0x0

    move-object v0, p0

    move-wide v1, p1

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    invoke-direct/range {v0 .. v9}, Lh1/j;-><init>(JLandroidx/media3/common/a;Ljava/util/List;Lh1/k;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lh1/j$a;)V

    move-object v1, p5

    iput-object v1, v0, Lh1/j$b;->i:Lh1/k$a;

    return-void
.end method


# virtual methods
.method public a(J)J
    .locals 1

    iget-object v0, p0, Lh1/j$b;->i:Lh1/k$a;

    invoke-virtual {v0, p1, p2}, Lh1/k$a;->j(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public b(JJ)J
    .locals 1

    iget-object v0, p0, Lh1/j$b;->i:Lh1/k$a;

    invoke-virtual {v0, p1, p2, p3, p4}, Lh1/k$a;->h(JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public c(JJ)J
    .locals 1

    iget-object v0, p0, Lh1/j$b;->i:Lh1/k$a;

    invoke-virtual {v0, p1, p2, p3, p4}, Lh1/k$a;->d(JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public d(JJ)J
    .locals 1

    iget-object v0, p0, Lh1/j$b;->i:Lh1/k$a;

    invoke-virtual {v0, p1, p2, p3, p4}, Lh1/k$a;->f(JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public e(J)Lh1/i;
    .locals 1

    iget-object v0, p0, Lh1/j$b;->i:Lh1/k$a;

    invoke-virtual {v0, p0, p1, p2}, Lh1/k$a;->k(Lh1/j;J)Lh1/i;

    move-result-object p1

    return-object p1
.end method

.method public f(JJ)J
    .locals 1

    iget-object v0, p0, Lh1/j$b;->i:Lh1/k$a;

    invoke-virtual {v0, p1, p2, p3, p4}, Lh1/k$a;->i(JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public g(J)J
    .locals 1

    iget-object v0, p0, Lh1/j$b;->i:Lh1/k$a;

    invoke-virtual {v0, p1, p2}, Lh1/k$a;->g(J)J

    move-result-wide p1

    return-wide p1
.end method

.method public h()Z
    .locals 1

    iget-object v0, p0, Lh1/j$b;->i:Lh1/k$a;

    invoke-virtual {v0}, Lh1/k$a;->l()Z

    move-result v0

    return v0
.end method

.method public i()J
    .locals 2

    iget-object v0, p0, Lh1/j$b;->i:Lh1/k$a;

    invoke-virtual {v0}, Lh1/k$a;->e()J

    move-result-wide v0

    return-wide v0
.end method

.method public j(JJ)J
    .locals 1

    iget-object v0, p0, Lh1/j$b;->i:Lh1/k$a;

    invoke-virtual {v0, p1, p2, p3, p4}, Lh1/k$a;->c(JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public k()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public l()Lg1/e;
    .locals 0

    return-object p0
.end method

.method public m()Lh1/i;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
