.class public final Ly0/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:I

.field private b:I

.field private c:I

.field private d:[J

.field private e:I


# direct methods
.method public constructor <init>()V
    .locals 1

    const/16 v0, 0x10

    invoke-direct {p0, v0}, Ly0/p;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 3

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-ltz p1, :cond_0

    const/high16 v2, 0x40000000    # 2.0f

    if-gt p1, v2, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    invoke-static {v2}, Ly0/a;->a(Z)V

    if-nez p1, :cond_1

    move p1, v1

    :cond_1
    invoke-static {p1}, Ljava/lang/Integer;->bitCount(I)I

    move-result v2

    if-eq v2, v1, :cond_2

    add-int/lit8 p1, p1, -0x1

    invoke-static {p1}, Ljava/lang/Integer;->highestOneBit(I)I

    move-result p1

    shl-int/2addr p1, v1

    :cond_2
    iput v0, p0, Ly0/p;->a:I

    const/4 v2, -0x1

    iput v2, p0, Ly0/p;->b:I

    iput v0, p0, Ly0/p;->c:I

    new-array p1, p1, [J

    iput-object p1, p0, Ly0/p;->d:[J

    array-length p1, p1

    sub-int/2addr p1, v1

    iput p1, p0, Ly0/p;->e:I

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, Ly0/p;->a:I

    const/4 v1, -0x1

    iput v1, p0, Ly0/p;->b:I

    iput v0, p0, Ly0/p;->c:I

    return-void
.end method

.method public b()J
    .locals 3

    .prologue
    iget v0, p0, Ly0/p;->c:I

    if-eqz v0, :cond_0

    iget-object v0, p0, Ly0/p;->d:[J

    iget v1, p0, Ly0/p;->a:I

    aget-wide v1, v0, v1

    return-wide v1

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public c()Z
    .locals 1

    .prologue
    iget v0, p0, Ly0/p;->c:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public d()J
    .locals 5

    .prologue
    iget v0, p0, Ly0/p;->c:I

    if-eqz v0, :cond_0

    iget-object v1, p0, Ly0/p;->d:[J

    iget v2, p0, Ly0/p;->a:I

    aget-wide v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    iget v1, p0, Ly0/p;->e:I

    and-int/2addr v1, v2

    iput v1, p0, Ly0/p;->a:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Ly0/p;->c:I

    return-wide v3

    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method
