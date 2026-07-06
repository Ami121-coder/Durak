.class final Landroidx/media3/datasource/cache/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/datasource/cache/e$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:Ljava/lang/String;

.field private final c:Ljava/util/TreeSet;

.field private final d:Ljava/util/ArrayList;

.field private e:Lc1/h;


# direct methods
.method public constructor <init>(ILjava/lang/String;)V
    .locals 1

    sget-object v0, Lc1/h;->c:Lc1/h;

    invoke-direct {p0, p1, p2, v0}, Landroidx/media3/datasource/cache/e;-><init>(ILjava/lang/String;Lc1/h;)V

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Lc1/h;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/media3/datasource/cache/e;->a:I

    iput-object p2, p0, Landroidx/media3/datasource/cache/e;->b:Ljava/lang/String;

    iput-object p3, p0, Landroidx/media3/datasource/cache/e;->e:Lc1/h;

    new-instance p1, Ljava/util/TreeSet;

    invoke-direct {p1}, Ljava/util/TreeSet;-><init>()V

    iput-object p1, p0, Landroidx/media3/datasource/cache/e;->c:Ljava/util/TreeSet;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Landroidx/media3/datasource/cache/e;->d:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/cache/i;)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/datasource/cache/e;->c:Ljava/util/TreeSet;

    invoke-virtual {v0, p1}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public b(Lc1/g;)Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/datasource/cache/e;->e:Lc1/h;

    invoke-virtual {v0, p1}, Lc1/h;->e(Lc1/g;)Lc1/h;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/datasource/cache/e;->e:Lc1/h;

    invoke-virtual {p1, v0}, Lc1/h;->equals(Ljava/lang/Object;)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public c()Lc1/h;
    .locals 1

    iget-object v0, p0, Landroidx/media3/datasource/cache/e;->e:Lc1/h;

    return-object v0
.end method

.method public d(JJ)Landroidx/media3/datasource/cache/i;
    .locals 6

    .prologue
    iget-object v0, p0, Landroidx/media3/datasource/cache/e;->b:Ljava/lang/String;

    invoke-static {v0, p1, p2}, Landroidx/media3/datasource/cache/i;->i(Ljava/lang/String;J)Landroidx/media3/datasource/cache/i;

    move-result-object v0

    iget-object v1, p0, Landroidx/media3/datasource/cache/e;->c:Ljava/util/TreeSet;

    invoke-virtual {v1, v0}, Ljava/util/TreeSet;->floor(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/datasource/cache/i;

    if-eqz v1, :cond_0

    iget-wide v2, v1, Lc1/d;->c:J

    iget-wide v4, v1, Lc1/d;->d:J

    add-long/2addr v2, v4

    cmp-long v2, v2, p1

    if-lez v2, :cond_0

    return-object v1

    :cond_0
    iget-object v1, p0, Landroidx/media3/datasource/cache/e;->c:Ljava/util/TreeSet;

    invoke-virtual {v1, v0}, Ljava/util/TreeSet;->ceiling(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/datasource/cache/i;

    if-eqz v0, :cond_2

    iget-wide v0, v0, Lc1/d;->c:J

    sub-long/2addr v0, p1

    const-wide/16 v2, -0x1

    cmp-long v2, p3, v2

    if-nez v2, :cond_1

    move-wide p3, v0

    goto :goto_0

    :cond_1
    invoke-static {v0, v1, p3, p4}, Ljava/lang/Math;->min(JJ)J

    move-result-wide p3

    :cond_2
    :goto_0
    iget-object v0, p0, Landroidx/media3/datasource/cache/e;->b:Ljava/lang/String;

    invoke-static {v0, p1, p2, p3, p4}, Landroidx/media3/datasource/cache/i;->h(Ljava/lang/String;JJ)Landroidx/media3/datasource/cache/i;

    move-result-object p1

    return-object p1
.end method

.method public e()Ljava/util/TreeSet;
    .locals 1

    iget-object v0, p0, Landroidx/media3/datasource/cache/e;->c:Ljava/util/TreeSet;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-class v3, Landroidx/media3/datasource/cache/e;

    if-eq v3, v2, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, Landroidx/media3/datasource/cache/e;

    iget v2, p0, Landroidx/media3/datasource/cache/e;->a:I

    iget v3, p1, Landroidx/media3/datasource/cache/e;->a:I

    if-ne v2, v3, :cond_2

    iget-object v2, p0, Landroidx/media3/datasource/cache/e;->b:Ljava/lang/String;

    iget-object v3, p1, Landroidx/media3/datasource/cache/e;->b:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Landroidx/media3/datasource/cache/e;->c:Ljava/util/TreeSet;

    iget-object v3, p1, Landroidx/media3/datasource/cache/e;->c:Ljava/util/TreeSet;

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Landroidx/media3/datasource/cache/e;->e:Lc1/h;

    iget-object p1, p1, Landroidx/media3/datasource/cache/e;->e:Lc1/h;

    invoke-virtual {v2, p1}, Lc1/h;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    move v0, v1

    :goto_0
    return v0

    :cond_3
    :goto_1
    return v1
.end method

.method public f()Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/datasource/cache/e;->c:Ljava/util/TreeSet;

    invoke-virtual {v0}, Ljava/util/TreeSet;->isEmpty()Z

    move-result v0

    return v0
.end method

.method public g(JJ)Z
    .locals 3

    .prologue
    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget-object v2, p0, Landroidx/media3/datasource/cache/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    iget-object v2, p0, Landroidx/media3/datasource/cache/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/datasource/cache/e$a;

    invoke-virtual {v2, p1, p2, p3, p4}, Landroidx/media3/datasource/cache/e$a;->a(JJ)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return v0
.end method

.method public h()Z
    .locals 1

    iget-object v0, p0, Landroidx/media3/datasource/cache/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    return v0
.end method

.method public hashCode()I
    .locals 2

    iget v0, p0, Landroidx/media3/datasource/cache/e;->a:I

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Landroidx/media3/datasource/cache/e;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Landroidx/media3/datasource/cache/e;->e:Lc1/h;

    invoke-virtual {v1}, Lc1/h;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public i(JJ)Z
    .locals 3

    .prologue
    const/4 v0, 0x0

    move v1, v0

    :goto_0
    iget-object v2, p0, Landroidx/media3/datasource/cache/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    iget-object v2, p0, Landroidx/media3/datasource/cache/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/datasource/cache/e$a;

    invoke-virtual {v2, p1, p2, p3, p4}, Landroidx/media3/datasource/cache/e$a;->b(JJ)Z

    move-result v2

    if-eqz v2, :cond_0

    return v0

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Landroidx/media3/datasource/cache/e;->d:Ljava/util/ArrayList;

    new-instance v1, Landroidx/media3/datasource/cache/e$a;

    invoke-direct {v1, p1, p2, p3, p4}, Landroidx/media3/datasource/cache/e$a;-><init>(JJ)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 p1, 0x1

    return p1
.end method

.method public j(Lc1/d;)Z
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/datasource/cache/e;->c:Ljava/util/TreeSet;

    invoke-virtual {v0, p1}, Ljava/util/TreeSet;->remove(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p1, p1, Lc1/d;->f:Ljava/io/File;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    :cond_0
    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public k(Landroidx/media3/datasource/cache/i;JZ)Landroidx/media3/datasource/cache/i;
    .locals 7

    .prologue
    iget-object v0, p0, Landroidx/media3/datasource/cache/e;->c:Ljava/util/TreeSet;

    invoke-virtual {v0, p1}, Ljava/util/TreeSet;->remove(Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Ly0/a;->g(Z)V

    iget-object v0, p1, Lc1/d;->f:Ljava/io/File;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/File;

    if-eqz p4, :cond_1

    invoke-virtual {v0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object p4

    invoke-static {p4}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    move-object v1, p4

    check-cast v1, Ljava/io/File;

    iget-wide v3, p1, Lc1/d;->c:J

    iget v2, p0, Landroidx/media3/datasource/cache/e;->a:I

    move-wide v5, p2

    invoke-static/range {v1 .. v6}, Landroidx/media3/datasource/cache/i;->j(Ljava/io/File;IJJ)Ljava/io/File;

    move-result-object p4

    invoke-virtual {v0, p4}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v1

    if-eqz v1, :cond_0

    move-object v0, p4

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Failed to rename "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " to "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    const-string v1, "CachedContent"

    invoke-static {v1, p4}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    :goto_0
    invoke-virtual {p1, v0, p2, p3}, Landroidx/media3/datasource/cache/i;->e(Ljava/io/File;J)Landroidx/media3/datasource/cache/i;

    move-result-object p1

    iget-object p2, p0, Landroidx/media3/datasource/cache/e;->c:Ljava/util/TreeSet;

    invoke-virtual {p2, p1}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    return-object p1
.end method

.method public l(J)V
    .locals 3

    .prologue
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Landroidx/media3/datasource/cache/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    iget-object v1, p0, Landroidx/media3/datasource/cache/e;->d:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/datasource/cache/e$a;

    iget-wide v1, v1, Landroidx/media3/datasource/cache/e$a;->a:J

    cmp-long v1, v1, p1

    if-nez v1, :cond_0

    iget-object p1, p0, Landroidx/media3/datasource/cache/e;->d:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    return-void

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1
.end method
