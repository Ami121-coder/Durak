.class public final Lq1/e0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:[Landroidx/media3/exoplayer/t2;

.field public final c:[Lq1/y;

.field public final d:Lv0/e0;

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>([Landroidx/media3/exoplayer/t2;[Lq1/y;Lv0/e0;Ljava/lang/Object;)V
    .locals 2

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    array-length v0, p1

    array-length v1, p2

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->a(Z)V

    iput-object p1, p0, Lq1/e0;->b:[Landroidx/media3/exoplayer/t2;

    invoke-virtual {p2}, [Lq1/y;->clone()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Lq1/y;

    iput-object p2, p0, Lq1/e0;->c:[Lq1/y;

    iput-object p3, p0, Lq1/e0;->d:Lv0/e0;

    iput-object p4, p0, Lq1/e0;->e:Ljava/lang/Object;

    array-length p1, p1

    iput p1, p0, Lq1/e0;->a:I

    return-void
.end method


# virtual methods
.method public a(Lq1/e0;)Z
    .locals 3

    .prologue
    const/4 v0, 0x0

    if-eqz p1, :cond_3

    iget-object v1, p1, Lq1/e0;->c:[Lq1/y;

    array-length v1, v1

    iget-object v2, p0, Lq1/e0;->c:[Lq1/y;

    array-length v2, v2

    if-eq v1, v2, :cond_0

    goto :goto_1

    :cond_0
    move v1, v0

    :goto_0
    iget-object v2, p0, Lq1/e0;->c:[Lq1/y;

    array-length v2, v2

    if-ge v1, v2, :cond_2

    invoke-virtual {p0, p1, v1}, Lq1/e0;->b(Lq1/e0;I)Z

    move-result v2

    if-nez v2, :cond_1

    return v0

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    const/4 p1, 0x1

    return p1

    :cond_3
    :goto_1
    return v0
.end method

.method public b(Lq1/e0;I)Z
    .locals 3

    .prologue
    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    iget-object v1, p0, Lq1/e0;->b:[Landroidx/media3/exoplayer/t2;

    aget-object v1, v1, p2

    iget-object v2, p1, Lq1/e0;->b:[Landroidx/media3/exoplayer/t2;

    aget-object v2, v2, p2

    invoke-static {v1, v2}, Ly0/n0;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lq1/e0;->c:[Lq1/y;

    aget-object v1, v1, p2

    iget-object p1, p1, Lq1/e0;->c:[Lq1/y;

    aget-object p1, p1, p2

    invoke-static {v1, p1}, Ly0/n0;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 v0, 0x1

    :cond_1
    return v0
.end method

.method public c(I)Z
    .locals 1

    .prologue
    iget-object v0, p0, Lq1/e0;->b:[Landroidx/media3/exoplayer/t2;

    aget-object p1, v0, p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method
