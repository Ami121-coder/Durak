.class public Landroidx/collection/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Cloneable;


# static fields
.field private static final f:Ljava/lang/Object;


# instance fields
.field private b:Z

.field private c:[J

.field private d:[Ljava/lang/Object;

.field private e:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroidx/collection/f;->f:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/16 v0, 0xa

    invoke-direct {p0, v0}, Landroidx/collection/f;-><init>(I)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/collection/f;->b:Z

    if-nez p1, :cond_0

    sget-object p1, Landroidx/collection/d;->b:[J

    iput-object p1, p0, Landroidx/collection/f;->c:[J

    sget-object p1, Landroidx/collection/d;->c:[Ljava/lang/Object;

    iput-object p1, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    goto :goto_0

    :cond_0
    invoke-static {p1}, Landroidx/collection/d;->f(I)I

    move-result p1

    new-array v0, p1, [J

    iput-object v0, p0, Landroidx/collection/f;->c:[J

    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    :goto_0
    return-void
.end method

.method private e()V
    .locals 9

    .prologue
    iget v0, p0, Landroidx/collection/f;->e:I

    iget-object v1, p0, Landroidx/collection/f;->c:[J

    iget-object v2, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    const/4 v3, 0x0

    move v4, v3

    move v5, v4

    :goto_0
    if-ge v4, v0, :cond_2

    aget-object v6, v2, v4

    sget-object v7, Landroidx/collection/f;->f:Ljava/lang/Object;

    if-eq v6, v7, :cond_1

    if-eq v4, v5, :cond_0

    aget-wide v7, v1, v4

    aput-wide v7, v1, v5

    aput-object v6, v2, v5

    const/4 v6, 0x0

    aput-object v6, v2, v4

    :cond_0
    add-int/lit8 v5, v5, 0x1

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    iput-boolean v3, p0, Landroidx/collection/f;->b:Z

    iput v5, p0, Landroidx/collection/f;->e:I

    return-void
.end method


# virtual methods
.method public b(JLjava/lang/Object;)V
    .locals 6

    .prologue
    iget v0, p0, Landroidx/collection/f;->e:I

    if-eqz v0, :cond_0

    iget-object v1, p0, Landroidx/collection/f;->c:[J

    add-int/lit8 v2, v0, -0x1

    aget-wide v2, v1, v2

    cmp-long v1, p1, v2

    if-gtz v1, :cond_0

    invoke-virtual {p0, p1, p2, p3}, Landroidx/collection/f;->j(JLjava/lang/Object;)V

    return-void

    :cond_0
    iget-boolean v1, p0, Landroidx/collection/f;->b:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, Landroidx/collection/f;->c:[J

    array-length v1, v1

    if-lt v0, v1, :cond_1

    invoke-direct {p0}, Landroidx/collection/f;->e()V

    :cond_1
    iget v0, p0, Landroidx/collection/f;->e:I

    iget-object v1, p0, Landroidx/collection/f;->c:[J

    array-length v1, v1

    if-lt v0, v1, :cond_2

    add-int/lit8 v1, v0, 0x1

    invoke-static {v1}, Landroidx/collection/d;->f(I)I

    move-result v1

    new-array v2, v1, [J

    new-array v1, v1, [Ljava/lang/Object;

    iget-object v3, p0, Landroidx/collection/f;->c:[J

    array-length v4, v3

    const/4 v5, 0x0

    invoke-static {v3, v5, v2, v5, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v3, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    array-length v4, v3

    invoke-static {v3, v5, v1, v5, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput-object v2, p0, Landroidx/collection/f;->c:[J

    iput-object v1, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    :cond_2
    iget-object v1, p0, Landroidx/collection/f;->c:[J

    aput-wide p1, v1, v0

    iget-object p1, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    aput-object p3, p1, v0

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Landroidx/collection/f;->e:I

    return-void
.end method

.method public c()V
    .locals 5

    .prologue
    iget v0, p0, Landroidx/collection/f;->e:I

    iget-object v1, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v0, :cond_0

    const/4 v4, 0x0

    aput-object v4, v1, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iput v2, p0, Landroidx/collection/f;->e:I

    iput-boolean v2, p0, Landroidx/collection/f;->b:Z

    return-void
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Landroidx/collection/f;->d()Landroidx/collection/f;

    move-result-object v0

    return-object v0
.end method

.method public d()Landroidx/collection/f;
    .locals 2

    .prologue
    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/collection/f;

    iget-object v1, p0, Landroidx/collection/f;->c:[J

    invoke-virtual {v1}, [J->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [J

    iput-object v1, v0, Landroidx/collection/f;->c:[J

    iget-object v1, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    invoke-virtual {v1}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [Ljava/lang/Object;

    iput-object v1, v0, Landroidx/collection/f;->d:[Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/AssertionError;

    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v1
.end method

.method public f(J)Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0}, Landroidx/collection/f;->g(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public g(JLjava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/collection/f;->c:[J

    iget v1, p0, Landroidx/collection/f;->e:I

    invoke-static {v0, v1, p1, p2}, Landroidx/collection/d;->b([JIJ)I

    move-result p1

    if-ltz p1, :cond_1

    iget-object p2, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    aget-object p1, p2, p1

    sget-object p2, Landroidx/collection/f;->f:Ljava/lang/Object;

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    return-object p1

    :cond_1
    :goto_0
    return-object p3
.end method

.method public h(J)I
    .locals 2

    .prologue
    iget-boolean v0, p0, Landroidx/collection/f;->b:Z

    if-eqz v0, :cond_0

    invoke-direct {p0}, Landroidx/collection/f;->e()V

    :cond_0
    iget-object v0, p0, Landroidx/collection/f;->c:[J

    iget v1, p0, Landroidx/collection/f;->e:I

    invoke-static {v0, v1, p1, p2}, Landroidx/collection/d;->b([JIJ)I

    move-result p1

    return p1
.end method

.method public i(I)J
    .locals 3

    .prologue
    iget-boolean v0, p0, Landroidx/collection/f;->b:Z

    if-eqz v0, :cond_0

    invoke-direct {p0}, Landroidx/collection/f;->e()V

    :cond_0
    iget-object v0, p0, Landroidx/collection/f;->c:[J

    aget-wide v1, v0, p1

    return-wide v1
.end method

.method public j(JLjava/lang/Object;)V
    .locals 6

    .prologue
    iget-object v0, p0, Landroidx/collection/f;->c:[J

    iget v1, p0, Landroidx/collection/f;->e:I

    invoke-static {v0, v1, p1, p2}, Landroidx/collection/d;->b([JIJ)I

    move-result v0

    if-ltz v0, :cond_0

    iget-object p1, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    aput-object p3, p1, v0

    goto :goto_0

    :cond_0
    not-int v0, v0

    iget v1, p0, Landroidx/collection/f;->e:I

    if-ge v0, v1, :cond_1

    iget-object v2, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    aget-object v3, v2, v0

    sget-object v4, Landroidx/collection/f;->f:Ljava/lang/Object;

    if-ne v3, v4, :cond_1

    iget-object v1, p0, Landroidx/collection/f;->c:[J

    aput-wide p1, v1, v0

    aput-object p3, v2, v0

    return-void

    :cond_1
    iget-boolean v2, p0, Landroidx/collection/f;->b:Z

    if-eqz v2, :cond_2

    iget-object v2, p0, Landroidx/collection/f;->c:[J

    array-length v2, v2

    if-lt v1, v2, :cond_2

    invoke-direct {p0}, Landroidx/collection/f;->e()V

    iget-object v0, p0, Landroidx/collection/f;->c:[J

    iget v1, p0, Landroidx/collection/f;->e:I

    invoke-static {v0, v1, p1, p2}, Landroidx/collection/d;->b([JIJ)I

    move-result v0

    not-int v0, v0

    :cond_2
    iget v1, p0, Landroidx/collection/f;->e:I

    iget-object v2, p0, Landroidx/collection/f;->c:[J

    array-length v2, v2

    if-lt v1, v2, :cond_3

    add-int/lit8 v1, v1, 0x1

    invoke-static {v1}, Landroidx/collection/d;->f(I)I

    move-result v1

    new-array v2, v1, [J

    new-array v1, v1, [Ljava/lang/Object;

    iget-object v3, p0, Landroidx/collection/f;->c:[J

    array-length v4, v3

    const/4 v5, 0x0

    invoke-static {v3, v5, v2, v5, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v3, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    array-length v4, v3

    invoke-static {v3, v5, v1, v5, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput-object v2, p0, Landroidx/collection/f;->c:[J

    iput-object v1, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    :cond_3
    iget v1, p0, Landroidx/collection/f;->e:I

    sub-int v2, v1, v0

    if-eqz v2, :cond_4

    iget-object v2, p0, Landroidx/collection/f;->c:[J

    add-int/lit8 v3, v0, 0x1

    sub-int/2addr v1, v0

    invoke-static {v2, v0, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v1, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    iget v2, p0, Landroidx/collection/f;->e:I

    sub-int/2addr v2, v0

    invoke-static {v1, v0, v1, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_4
    iget-object v1, p0, Landroidx/collection/f;->c:[J

    aput-wide p1, v1, v0

    iget-object p1, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    aput-object p3, p1, v0

    iget p1, p0, Landroidx/collection/f;->e:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Landroidx/collection/f;->e:I

    :goto_0
    return-void
.end method

.method public k(J)V
    .locals 2

    .prologue
    iget-object v0, p0, Landroidx/collection/f;->c:[J

    iget v1, p0, Landroidx/collection/f;->e:I

    invoke-static {v0, v1, p1, p2}, Landroidx/collection/d;->b([JIJ)I

    move-result p1

    if-ltz p1, :cond_0

    iget-object p2, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    aget-object v0, p2, p1

    sget-object v1, Landroidx/collection/f;->f:Ljava/lang/Object;

    if-eq v0, v1, :cond_0

    aput-object v1, p2, p1

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/collection/f;->b:Z

    :cond_0
    return-void
.end method

.method public l(I)V
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    aget-object v1, v0, p1

    sget-object v2, Landroidx/collection/f;->f:Ljava/lang/Object;

    if-eq v1, v2, :cond_0

    aput-object v2, v0, p1

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/collection/f;->b:Z

    :cond_0
    return-void
.end method

.method public m()I
    .locals 1

    .prologue
    iget-boolean v0, p0, Landroidx/collection/f;->b:Z

    if-eqz v0, :cond_0

    invoke-direct {p0}, Landroidx/collection/f;->e()V

    :cond_0
    iget v0, p0, Landroidx/collection/f;->e:I

    return v0
.end method

.method public n(I)Ljava/lang/Object;
    .locals 1

    .prologue
    iget-boolean v0, p0, Landroidx/collection/f;->b:Z

    if-eqz v0, :cond_0

    invoke-direct {p0}, Landroidx/collection/f;->e()V

    :cond_0
    iget-object v0, p0, Landroidx/collection/f;->d:[Ljava/lang/Object;

    aget-object p1, v0, p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .prologue
    invoke-virtual {p0}, Landroidx/collection/f;->m()I

    move-result v0

    if-gtz v0, :cond_0

    const-string v0, "{}"

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    iget v1, p0, Landroidx/collection/f;->e:I

    mul-int/lit8 v1, v1, 0x1c

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/16 v1, 0x7b

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v1, 0x0

    :goto_0
    iget v2, p0, Landroidx/collection/f;->e:I

    if-ge v1, v2, :cond_3

    if-lez v1, :cond_1

    const-string v2, ", "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    invoke-virtual {p0, v1}, Landroidx/collection/f;->i(I)J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const/16 v2, 0x3d

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v1}, Landroidx/collection/f;->n(I)Ljava/lang/Object;

    move-result-object v2

    if-eq v2, p0, :cond_2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_2
    const-string v2, "(this Map)"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_3
    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
