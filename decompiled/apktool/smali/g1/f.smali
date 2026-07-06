.class public abstract Lg1/f;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lh1/j;Ljava/lang/String;Lh1/i;ILjava/util/Map;)Lb1/h;
    .locals 2

    new-instance v0, Lb1/h$b;

    invoke-direct {v0}, Lb1/h$b;-><init>()V

    invoke-virtual {p2, p1}, Lh1/i;->b(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {v0, p1}, Lb1/h$b;->i(Landroid/net/Uri;)Lb1/h$b;

    move-result-object p1

    iget-wide v0, p2, Lh1/i;->a:J

    invoke-virtual {p1, v0, v1}, Lb1/h$b;->h(J)Lb1/h$b;

    move-result-object p1

    iget-wide v0, p2, Lh1/i;->b:J

    invoke-virtual {p1, v0, v1}, Lb1/h$b;->g(J)Lb1/h$b;

    move-result-object p1

    invoke-static {p0, p2}, Lg1/f;->b(Lh1/j;Lh1/i;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Lb1/h$b;->f(Ljava/lang/String;)Lb1/h$b;

    move-result-object p0

    invoke-virtual {p0, p3}, Lb1/h$b;->b(I)Lb1/h$b;

    move-result-object p0

    invoke-virtual {p0, p4}, Lb1/h$b;->e(Ljava/util/Map;)Lb1/h$b;

    move-result-object p0

    invoke-virtual {p0}, Lb1/h$b;->a()Lb1/h;

    move-result-object p0

    return-object p0
.end method

.method public static b(Lh1/j;Lh1/i;)Ljava/lang/String;
    .locals 1

    .prologue
    invoke-virtual {p0}, Lh1/j;->k()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object p0, p0, Lh1/j;->c:Lcom/google/common/collect/ImmutableList;

    const/4 v0, 0x0

    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lh1/b;

    iget-object p0, p0, Lh1/b;->a:Ljava/lang/String;

    invoke-virtual {p1, p0}, Lh1/i;->b(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p0

    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_0
    return-object v0
.end method
