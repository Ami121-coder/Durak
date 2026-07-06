.class public final Lc1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/datasource/cache/b;


# instance fields
.field private final a:J

.field private final b:Ljava/util/TreeSet;

.field private c:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lc1/j;->a:J

    new-instance p1, Ljava/util/TreeSet;

    new-instance p2, Lc1/i;

    invoke-direct {p2}, Lc1/i;-><init>()V

    invoke-direct {p1, p2}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    iput-object p1, p0, Lc1/j;->b:Ljava/util/TreeSet;

    return-void
.end method

.method public static synthetic g(Lc1/d;Lc1/d;)I
    .locals 0

    invoke-static {p0, p1}, Lc1/j;->h(Lc1/d;Lc1/d;)I

    move-result p0

    return p0
.end method

.method private static h(Lc1/d;Lc1/d;)I
    .locals 8

    .prologue
    iget-wide v0, p0, Lc1/d;->g:J

    iget-wide v2, p1, Lc1/d;->g:J

    sub-long v4, v0, v2

    const-wide/16 v6, 0x0

    cmp-long v4, v4, v6

    if-nez v4, :cond_0

    invoke-virtual {p0, p1}, Lc1/d;->a(Lc1/d;)I

    move-result p0

    return p0

    :cond_0
    cmp-long p0, v0, v2

    if-gez p0, :cond_1

    const/4 p0, -0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x1

    :goto_0
    return p0
.end method

.method private i(Landroidx/media3/datasource/cache/Cache;J)V
    .locals 4

    .prologue
    :goto_0
    iget-wide v0, p0, Lc1/j;->c:J

    add-long/2addr v0, p2

    iget-wide v2, p0, Lc1/j;->a:J

    cmp-long v0, v0, v2

    if-lez v0, :cond_0

    iget-object v0, p0, Lc1/j;->b:Ljava/util/TreeSet;

    invoke-virtual {v0}, Ljava/util/TreeSet;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lc1/j;->b:Ljava/util/TreeSet;

    invoke-virtual {v0}, Ljava/util/TreeSet;->first()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc1/d;

    invoke-interface {p1, v0}, Landroidx/media3/datasource/cache/Cache;->b(Lc1/d;)V

    goto :goto_0

    :cond_0
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/datasource/cache/Cache;Lc1/d;)V
    .locals 2

    iget-object p1, p0, Lc1/j;->b:Ljava/util/TreeSet;

    invoke-virtual {p1, p2}, Ljava/util/TreeSet;->remove(Ljava/lang/Object;)Z

    iget-wide v0, p0, Lc1/j;->c:J

    iget-wide p1, p2, Lc1/d;->d:J

    sub-long/2addr v0, p1

    iput-wide v0, p0, Lc1/j;->c:J

    return-void
.end method

.method public b()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public c(Landroidx/media3/datasource/cache/Cache;Ljava/lang/String;JJ)V
    .locals 0

    .prologue
    const-wide/16 p2, -0x1

    cmp-long p2, p5, p2

    if-eqz p2, :cond_0

    invoke-direct {p0, p1, p5, p6}, Lc1/j;->i(Landroidx/media3/datasource/cache/Cache;J)V

    :cond_0
    return-void
.end method

.method public d(Landroidx/media3/datasource/cache/Cache;Lc1/d;)V
    .locals 4

    iget-object v0, p0, Lc1/j;->b:Ljava/util/TreeSet;

    invoke-virtual {v0, p2}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    iget-wide v0, p0, Lc1/j;->c:J

    iget-wide v2, p2, Lc1/d;->d:J

    add-long/2addr v0, v2

    iput-wide v0, p0, Lc1/j;->c:J

    const-wide/16 v0, 0x0

    invoke-direct {p0, p1, v0, v1}, Lc1/j;->i(Landroidx/media3/datasource/cache/Cache;J)V

    return-void
.end method

.method public e()V
    .locals 0

    return-void
.end method

.method public f(Landroidx/media3/datasource/cache/Cache;Lc1/d;Lc1/d;)V
    .locals 0

    invoke-virtual {p0, p1, p2}, Lc1/j;->a(Landroidx/media3/datasource/cache/Cache;Lc1/d;)V

    invoke-virtual {p0, p1, p3}, Lc1/j;->d(Landroidx/media3/datasource/cache/Cache;Lc1/d;)V

    return-void
.end method
