.class public final Ln1/y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final d:Ln1/y;

.field private static final e:Ljava/lang/String;


# instance fields
.field public final a:I

.field private final b:Lcom/google/common/collect/ImmutableList;

.field private c:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ln1/y;

    const/4 v1, 0x0

    new-array v2, v1, [Lv0/c0;

    invoke-direct {v0, v2}, Ln1/y;-><init>([Lv0/c0;)V

    sput-object v0, Ln1/y;->d:Ln1/y;

    invoke-static {v1}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Ln1/y;->e:Ljava/lang/String;

    return-void
.end method

.method public varargs constructor <init>([Lv0/c0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lcom/google/common/collect/ImmutableList;->copyOf([Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object v0

    iput-object v0, p0, Ln1/y;->b:Lcom/google/common/collect/ImmutableList;

    array-length p1, p1

    iput p1, p0, Ln1/y;->a:I

    invoke-direct {p0}, Ln1/y;->f()V

    return-void
.end method

.method public static synthetic a(Lv0/c0;)Ljava/lang/Integer;
    .locals 0

    invoke-static {p0}, Ln1/y;->e(Lv0/c0;)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method private static synthetic e(Lv0/c0;)Ljava/lang/Integer;
    .locals 0

    iget p0, p0, Lv0/c0;->c:I

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0
.end method

.method private f()V
    .locals 6

    .prologue
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Ln1/y;->b:Lcom/google/common/collect/ImmutableList;

    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    move-result v1

    if-ge v0, v1, :cond_2

    add-int/lit8 v1, v0, 0x1

    move v2, v1

    :goto_1
    iget-object v3, p0, Ln1/y;->b:Lcom/google/common/collect/ImmutableList;

    invoke-virtual {v3}, Ljava/util/AbstractCollection;->size()I

    move-result v3

    if-ge v2, v3, :cond_1

    iget-object v3, p0, Ln1/y;->b:Lcom/google/common/collect/ImmutableList;

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lv0/c0;

    iget-object v4, p0, Ln1/y;->b:Lcom/google/common/collect/ImmutableList;

    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3, v4}, Lv0/c0;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    new-instance v3, Ljava/lang/IllegalArgumentException;

    const-string v4, "Multiple identical TrackGroups added to one TrackGroupArray."

    invoke-direct {v3, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    const-string v4, "TrackGroupArray"

    const-string v5, ""

    invoke-static {v4, v5, v3}, Ly0/n;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    move v0, v1

    goto :goto_0

    :cond_2
    return-void
.end method


# virtual methods
.method public b(I)Lv0/c0;
    .locals 1

    iget-object v0, p0, Ln1/y;->b:Lcom/google/common/collect/ImmutableList;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lv0/c0;

    return-object p1
.end method

.method public c()Lcom/google/common/collect/ImmutableList;
    .locals 2

    iget-object v0, p0, Ln1/y;->b:Lcom/google/common/collect/ImmutableList;

    new-instance v1, Ln1/x;

    invoke-direct {v1}, Ln1/x;-><init>()V

    invoke-static {v0, v1}, Lcom/google/common/collect/Lists;->transform(Ljava/util/List;Lcom/google/common/base/Function;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lcom/google/common/collect/ImmutableList;->copyOf(Ljava/util/Collection;)Lcom/google/common/collect/ImmutableList;

    move-result-object v0

    return-object v0
.end method

.method public d(Lv0/c0;)I
    .locals 1

    .prologue
    iget-object v0, p0, Ln1/y;->b:Lcom/google/common/collect/ImmutableList;

    invoke-virtual {v0, p1}, Lcom/google/common/collect/ImmutableList;->indexOf(Ljava/lang/Object;)I

    move-result p1

    if-ltz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, -0x1

    :goto_0
    return p1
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

    const-class v3, Ln1/y;

    if-eq v3, v2, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, Ln1/y;

    iget v2, p0, Ln1/y;->a:I

    iget v3, p1, Ln1/y;->a:I

    if-ne v2, v3, :cond_2

    iget-object v2, p0, Ln1/y;->b:Lcom/google/common/collect/ImmutableList;

    iget-object p1, p1, Ln1/y;->b:Lcom/google/common/collect/ImmutableList;

    invoke-virtual {v2, p1}, Lcom/google/common/collect/ImmutableList;->equals(Ljava/lang/Object;)Z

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

.method public hashCode()I
    .locals 1

    .prologue
    iget v0, p0, Ln1/y;->c:I

    if-nez v0, :cond_0

    iget-object v0, p0, Ln1/y;->b:Lcom/google/common/collect/ImmutableList;

    invoke-virtual {v0}, Lcom/google/common/collect/ImmutableList;->hashCode()I

    move-result v0

    iput v0, p0, Ln1/y;->c:I

    :cond_0
    iget v0, p0, Ln1/y;->c:I

    return v0
.end method
