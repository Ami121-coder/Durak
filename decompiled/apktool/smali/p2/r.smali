.class public abstract synthetic Lp2/r;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lp2/s;[BII)Lp2/k;
    .locals 7

    invoke-static {}, Lcom/google/common/collect/ImmutableList;->builder()Lcom/google/common/collect/ImmutableList$Builder;

    move-result-object v0

    invoke-static {}, Lp2/s$b;->a()Lp2/s$b;

    move-result-object v5

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v6, Lp2/q;

    invoke-direct {v6, v0}, Lp2/q;-><init>(Lcom/google/common/collect/ImmutableList$Builder;)V

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move v4, p3

    invoke-interface/range {v1 .. v6}, Lp2/s;->a([BIILp2/s$b;Ly0/h;)V

    new-instance p0, Lp2/g;

    invoke-virtual {v0}, Lcom/google/common/collect/ImmutableList$Builder;->build()Lcom/google/common/collect/ImmutableList;

    move-result-object p1

    invoke-direct {p0, p1}, Lp2/g;-><init>(Ljava/util/List;)V

    return-object p0
.end method

.method public static b(Lp2/s;)V
    .locals 0

    return-void
.end method
