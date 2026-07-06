.class final Landroidx/media3/exoplayer/source/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/exoplayer/source/q;
.implements Lv1/t;
.implements Landroidx/media3/exoplayer/upstream/Loader$b;
.implements Landroidx/media3/exoplayer/upstream/Loader$f;
.implements Landroidx/media3/exoplayer/source/e0$d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/a0$c;,
        Landroidx/media3/exoplayer/source/a0$e;,
        Landroidx/media3/exoplayer/source/a0$f;,
        Landroidx/media3/exoplayer/source/a0$d;,
        Landroidx/media3/exoplayer/source/a0$b;
    }
.end annotation


# static fields
.field private static final P:Ljava/util/Map;

.field private static final Q:Landroidx/media3/common/a;


# instance fields
.field private A:Landroidx/media3/exoplayer/source/a0$f;

.field private B:Lv1/m0;

.field private C:J

.field private D:Z

.field private E:I

.field private F:Z

.field private G:Z

.field private H:I

.field private I:Z

.field private J:J

.field private K:J

.field private L:Z

.field private M:I

.field private N:Z

.field private O:Z

.field private final b:Landroid/net/Uri;

.field private final c:Landroidx/media3/datasource/a;

.field private final d:Landroidx/media3/exoplayer/drm/i;

.field private final e:Landroidx/media3/exoplayer/upstream/b;

.field private final f:Landroidx/media3/exoplayer/source/s$a;

.field private final g:Landroidx/media3/exoplayer/drm/h$a;

.field private final h:Landroidx/media3/exoplayer/source/a0$c;

.field private final i:Lr1/b;

.field private final j:Ljava/lang/String;

.field private final k:J

.field private final l:J

.field private final m:Landroidx/media3/exoplayer/upstream/Loader;

.field private final n:Landroidx/media3/exoplayer/source/v;

.field private final o:Ly0/g;

.field private final p:Ljava/lang/Runnable;

.field private final q:Ljava/lang/Runnable;

.field private final r:Landroid/os/Handler;

.field private s:Landroidx/media3/exoplayer/source/q$a;

.field private t:Landroidx/media3/extractor/metadata/icy/IcyHeaders;

.field private u:[Landroidx/media3/exoplayer/source/e0;

.field private v:[Landroidx/media3/exoplayer/source/a0$e;

.field private w:Z

.field private x:Z

.field private y:Z

.field private z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    invoke-static {}, Landroidx/media3/exoplayer/source/a0;->D()Ljava/util/Map;

    move-result-object v0

    sput-object v0, Landroidx/media3/exoplayer/source/a0;->P:Ljava/util/Map;

    new-instance v0, Landroidx/media3/common/a$b;

    invoke-direct {v0}, Landroidx/media3/common/a$b;-><init>()V

    const-string v1, "icy"

    invoke-virtual {v0, v1}, Landroidx/media3/common/a$b;->a0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    const-string v1, "application/x-icy"

    invoke-virtual {v0, v1}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object v0

    sput-object v0, Landroidx/media3/exoplayer/source/a0;->Q:Landroidx/media3/common/a;

    return-void
.end method

.method public constructor <init>(Landroid/net/Uri;Landroidx/media3/datasource/a;Landroidx/media3/exoplayer/source/v;Landroidx/media3/exoplayer/drm/i;Landroidx/media3/exoplayer/drm/h$a;Landroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/source/s$a;Landroidx/media3/exoplayer/source/a0$c;Lr1/b;Ljava/lang/String;IJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a0;->b:Landroid/net/Uri;

    iput-object p2, p0, Landroidx/media3/exoplayer/source/a0;->c:Landroidx/media3/datasource/a;

    iput-object p4, p0, Landroidx/media3/exoplayer/source/a0;->d:Landroidx/media3/exoplayer/drm/i;

    iput-object p5, p0, Landroidx/media3/exoplayer/source/a0;->g:Landroidx/media3/exoplayer/drm/h$a;

    iput-object p6, p0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/exoplayer/upstream/b;

    iput-object p7, p0, Landroidx/media3/exoplayer/source/a0;->f:Landroidx/media3/exoplayer/source/s$a;

    iput-object p8, p0, Landroidx/media3/exoplayer/source/a0;->h:Landroidx/media3/exoplayer/source/a0$c;

    iput-object p9, p0, Landroidx/media3/exoplayer/source/a0;->i:Lr1/b;

    iput-object p10, p0, Landroidx/media3/exoplayer/source/a0;->j:Ljava/lang/String;

    int-to-long p1, p11

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/a0;->k:J

    new-instance p1, Landroidx/media3/exoplayer/upstream/Loader;

    const-string p2, "ProgressiveMediaPeriod"

    invoke-direct {p1, p2}, Landroidx/media3/exoplayer/upstream/Loader;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    iput-object p3, p0, Landroidx/media3/exoplayer/source/a0;->n:Landroidx/media3/exoplayer/source/v;

    iput-wide p12, p0, Landroidx/media3/exoplayer/source/a0;->l:J

    new-instance p1, Ly0/g;

    invoke-direct {p1}, Ly0/g;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a0;->o:Ly0/g;

    new-instance p1, Landroidx/media3/exoplayer/source/x;

    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/source/x;-><init>(Landroidx/media3/exoplayer/source/a0;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a0;->p:Ljava/lang/Runnable;

    new-instance p1, Landroidx/media3/exoplayer/source/y;

    invoke-direct {p1, p0}, Landroidx/media3/exoplayer/source/y;-><init>(Landroidx/media3/exoplayer/source/a0;)V

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a0;->q:Ljava/lang/Runnable;

    invoke-static {}, Ly0/n0;->z()Landroid/os/Handler;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a0;->r:Landroid/os/Handler;

    const/4 p1, 0x0

    new-array p2, p1, [Landroidx/media3/exoplayer/source/a0$e;

    iput-object p2, p0, Landroidx/media3/exoplayer/source/a0;->v:[Landroidx/media3/exoplayer/source/a0$e;

    new-array p1, p1, [Landroidx/media3/exoplayer/source/e0;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/a0;->K:J

    const/4 p1, 0x1

    iput p1, p0, Landroidx/media3/exoplayer/source/a0;->E:I

    return-void
.end method

.method static synthetic A()Landroidx/media3/common/a;
    .locals 1

    sget-object v0, Landroidx/media3/exoplayer/source/a0;->Q:Landroidx/media3/common/a;

    return-object v0
.end method

.method private B()V
    .locals 1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->x:Z

    invoke-static {v0}, Ly0/a;->g(Z)V

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->A:Landroidx/media3/exoplayer/source/a0$f;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->B:Lv1/m0;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method private C(Landroidx/media3/exoplayer/source/a0$b;I)Z
    .locals 6

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->I:Z

    const/4 v1, 0x1

    if-nez v0, :cond_3

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->B:Lv1/m0;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lv1/m0;->k()J

    move-result-wide v2

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v2, v4

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/a0;->x:Z

    const/4 v0, 0x0

    if-eqz p2, :cond_1

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->c0()Z

    move-result p2

    if-nez p2, :cond_1

    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/a0;->L:Z

    return v0

    :cond_1
    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/a0;->x:Z

    iput-boolean p2, p0, Landroidx/media3/exoplayer/source/a0;->G:Z

    const-wide/16 v2, 0x0

    iput-wide v2, p0, Landroidx/media3/exoplayer/source/a0;->J:J

    iput v0, p0, Landroidx/media3/exoplayer/source/a0;->M:I

    iget-object p2, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v4, p2

    :goto_0
    if-ge v0, v4, :cond_2

    aget-object v5, p2, v0

    invoke-virtual {v5}, Landroidx/media3/exoplayer/source/e0;->V()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    invoke-static {p1, v2, v3, v2, v3}, Landroidx/media3/exoplayer/source/a0$b;->g(Landroidx/media3/exoplayer/source/a0$b;JJ)V

    return v1

    :cond_3
    :goto_1
    iput p2, p0, Landroidx/media3/exoplayer/source/a0;->M:I

    return v1
.end method

.method private static D()Ljava/util/Map;
    .locals 3

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "Icy-MetaData"

    const-string v2, "1"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method private E()I
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v4, v0, v2

    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/e0;->H()I

    move-result v4

    add-int/2addr v3, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return v3
.end method

.method private F(Z)J
    .locals 5

    .prologue
    const-wide/high16 v0, -0x8000000000000000L

    const/4 v2, 0x0

    :goto_0
    iget-object v3, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v3, v3

    if-ge v2, v3, :cond_2

    if-nez p1, :cond_0

    iget-object v3, p0, Landroidx/media3/exoplayer/source/a0;->A:Landroidx/media3/exoplayer/source/a0$f;

    invoke-static {v3}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/exoplayer/source/a0$f;

    iget-object v3, v3, Landroidx/media3/exoplayer/source/a0$f;->c:[Z

    aget-boolean v3, v3, v2

    if-eqz v3, :cond_1

    :cond_0
    iget-object v3, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object v3, v3, v2

    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/e0;->A()J

    move-result-wide v3

    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-wide v0
.end method

.method private H()Z
    .locals 4

    .prologue
    iget-wide v0, p0, Landroidx/media3/exoplayer/source/a0;->K:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method private synthetic J()V
    .locals 1

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->O:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->s:Landroidx/media3/exoplayer/source/q$a;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/q$a;

    invoke-interface {v0, p0}, Landroidx/media3/exoplayer/source/f0$a;->e(Landroidx/media3/exoplayer/source/f0;)V

    :cond_0
    return-void
.end method

.method private synthetic K()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->I:Z

    return-void
.end method

.method private synthetic L(Lv1/m0;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/a0;->Z(Lv1/m0;)V

    return-void
.end method

.method private M()V
    .locals 13

    .prologue
    const/4 v0, 0x0

    const/4 v1, 0x1

    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/a0;->O:Z

    if-nez v2, :cond_c

    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/a0;->x:Z

    if-nez v2, :cond_c

    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/a0;->w:Z

    if-eqz v2, :cond_c

    iget-object v2, p0, Landroidx/media3/exoplayer/source/a0;->B:Lv1/m0;

    if-nez v2, :cond_0

    goto/16 :goto_6

    :cond_0
    iget-object v2, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v3, v2

    move v4, v0

    :goto_0
    if-ge v4, v3, :cond_2

    aget-object v5, v2, v4

    invoke-virtual {v5}, Landroidx/media3/exoplayer/source/e0;->G()Landroidx/media3/common/a;

    move-result-object v5

    if-nez v5, :cond_1

    return-void

    :cond_1
    add-int/2addr v4, v1

    goto :goto_0

    :cond_2
    iget-object v2, p0, Landroidx/media3/exoplayer/source/a0;->o:Ly0/g;

    invoke-virtual {v2}, Ly0/g;->c()Z

    iget-object v2, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v2, v2

    new-array v3, v2, [Lv0/c0;

    new-array v4, v2, [Z

    move v5, v0

    :goto_1
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    if-ge v5, v2, :cond_a

    iget-object v8, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object v8, v8, v5

    invoke-virtual {v8}, Landroidx/media3/exoplayer/source/e0;->G()Landroidx/media3/common/a;

    move-result-object v8

    invoke-static {v8}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/media3/common/a;

    iget-object v9, v8, Landroidx/media3/common/a;->n:Ljava/lang/String;

    invoke-static {v9}, Lv0/u;->m(Ljava/lang/String;)Z

    move-result v10

    if-nez v10, :cond_4

    invoke-static {v9}, Lv0/u;->q(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_3

    goto :goto_2

    :cond_3
    move v11, v0

    goto :goto_3

    :cond_4
    :goto_2
    move v11, v1

    :goto_3
    aput-boolean v11, v4, v5

    iget-boolean v12, p0, Landroidx/media3/exoplayer/source/a0;->y:Z

    or-int/2addr v11, v12

    iput-boolean v11, p0, Landroidx/media3/exoplayer/source/a0;->y:Z

    invoke-static {v9}, Lv0/u;->n(Ljava/lang/String;)Z

    move-result v9

    iget-wide v11, p0, Landroidx/media3/exoplayer/source/a0;->l:J

    cmp-long v6, v11, v6

    if-eqz v6, :cond_5

    if-ne v2, v1, :cond_5

    if-eqz v9, :cond_5

    move v6, v1

    goto :goto_4

    :cond_5
    move v6, v0

    :goto_4
    iput-boolean v6, p0, Landroidx/media3/exoplayer/source/a0;->z:Z

    iget-object v6, p0, Landroidx/media3/exoplayer/source/a0;->t:Landroidx/media3/extractor/metadata/icy/IcyHeaders;

    if-eqz v6, :cond_9

    if-nez v10, :cond_6

    iget-object v7, p0, Landroidx/media3/exoplayer/source/a0;->v:[Landroidx/media3/exoplayer/source/a0$e;

    aget-object v7, v7, v5

    iget-boolean v7, v7, Landroidx/media3/exoplayer/source/a0$e;->b:Z

    if-eqz v7, :cond_8

    :cond_6
    iget-object v7, v8, Landroidx/media3/common/a;->k:Landroidx/media3/common/Metadata;

    if-nez v7, :cond_7

    new-instance v7, Landroidx/media3/common/Metadata;

    new-array v9, v1, [Landroidx/media3/common/Metadata$Entry;

    aput-object v6, v9, v0

    invoke-direct {v7, v9}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V

    goto :goto_5

    :cond_7
    new-array v9, v1, [Landroidx/media3/common/Metadata$Entry;

    aput-object v6, v9, v0

    invoke-virtual {v7, v9}, Landroidx/media3/common/Metadata;->a([Landroidx/media3/common/Metadata$Entry;)Landroidx/media3/common/Metadata;

    move-result-object v7

    :goto_5
    invoke-virtual {v8}, Landroidx/media3/common/a;->a()Landroidx/media3/common/a$b;

    move-result-object v8

    invoke-virtual {v8, v7}, Landroidx/media3/common/a$b;->h0(Landroidx/media3/common/Metadata;)Landroidx/media3/common/a$b;

    move-result-object v7

    invoke-virtual {v7}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object v8

    :cond_8
    if-eqz v10, :cond_9

    iget v7, v8, Landroidx/media3/common/a;->g:I

    const/4 v9, -0x1

    if-ne v7, v9, :cond_9

    iget v7, v8, Landroidx/media3/common/a;->h:I

    if-ne v7, v9, :cond_9

    iget v7, v6, Landroidx/media3/extractor/metadata/icy/IcyHeaders;->b:I

    if-eq v7, v9, :cond_9

    invoke-virtual {v8}, Landroidx/media3/common/a;->a()Landroidx/media3/common/a$b;

    move-result-object v7

    iget v6, v6, Landroidx/media3/extractor/metadata/icy/IcyHeaders;->b:I

    invoke-virtual {v7, v6}, Landroidx/media3/common/a$b;->M(I)Landroidx/media3/common/a$b;

    move-result-object v6

    invoke-virtual {v6}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object v8

    :cond_9
    iget-object v6, p0, Landroidx/media3/exoplayer/source/a0;->d:Landroidx/media3/exoplayer/drm/i;

    invoke-interface {v6, v8}, Landroidx/media3/exoplayer/drm/i;->c(Landroidx/media3/common/a;)I

    move-result v6

    invoke-virtual {v8, v6}, Landroidx/media3/common/a;->b(I)Landroidx/media3/common/a;

    move-result-object v6

    new-instance v7, Lv0/c0;

    invoke-static {v5}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v8

    new-array v9, v1, [Landroidx/media3/common/a;

    aput-object v6, v9, v0

    invoke-direct {v7, v8, v9}, Lv0/c0;-><init>(Ljava/lang/String;[Landroidx/media3/common/a;)V

    aput-object v7, v3, v5

    add-int/2addr v5, v1

    goto/16 :goto_1

    :cond_a
    new-instance v0, Landroidx/media3/exoplayer/source/a0$f;

    new-instance v2, Ln1/y;

    invoke-direct {v2, v3}, Ln1/y;-><init>([Lv0/c0;)V

    invoke-direct {v0, v2, v4}, Landroidx/media3/exoplayer/source/a0$f;-><init>(Ln1/y;[Z)V

    iput-object v0, p0, Landroidx/media3/exoplayer/source/a0;->A:Landroidx/media3/exoplayer/source/a0$f;

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->z:Z

    if-eqz v0, :cond_b

    iget-wide v2, p0, Landroidx/media3/exoplayer/source/a0;->C:J

    cmp-long v0, v2, v6

    if-nez v0, :cond_b

    iget-wide v2, p0, Landroidx/media3/exoplayer/source/a0;->l:J

    iput-wide v2, p0, Landroidx/media3/exoplayer/source/a0;->C:J

    new-instance v0, Landroidx/media3/exoplayer/source/a0$a;

    iget-object v2, p0, Landroidx/media3/exoplayer/source/a0;->B:Lv1/m0;

    invoke-direct {v0, p0, v2}, Landroidx/media3/exoplayer/source/a0$a;-><init>(Landroidx/media3/exoplayer/source/a0;Lv1/m0;)V

    iput-object v0, p0, Landroidx/media3/exoplayer/source/a0;->B:Lv1/m0;

    :cond_b
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->h:Landroidx/media3/exoplayer/source/a0$c;

    iget-wide v2, p0, Landroidx/media3/exoplayer/source/a0;->C:J

    iget-object v4, p0, Landroidx/media3/exoplayer/source/a0;->B:Lv1/m0;

    invoke-interface {v4}, Lv1/m0;->h()Z

    move-result v4

    iget-boolean v5, p0, Landroidx/media3/exoplayer/source/a0;->D:Z

    invoke-interface {v0, v2, v3, v4, v5}, Landroidx/media3/exoplayer/source/a0$c;->l(JZZ)V

    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/a0;->x:Z

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->s:Landroidx/media3/exoplayer/source/q$a;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/source/q$a;

    invoke-interface {v0, p0}, Landroidx/media3/exoplayer/source/q$a;->d(Landroidx/media3/exoplayer/source/q;)V

    :cond_c
    :goto_6
    return-void
.end method

.method private N(I)V
    .locals 10

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->B()V

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->A:Landroidx/media3/exoplayer/source/a0$f;

    iget-object v1, v0, Landroidx/media3/exoplayer/source/a0$f;->d:[Z

    aget-boolean v2, v1, p1

    if-nez v2, :cond_0

    iget-object v0, v0, Landroidx/media3/exoplayer/source/a0$f;->a:Ln1/y;

    invoke-virtual {v0, p1}, Ln1/y;->b(I)Lv0/c0;

    move-result-object v0

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lv0/c0;->a(I)Landroidx/media3/common/a;

    move-result-object v5

    iget-object v3, p0, Landroidx/media3/exoplayer/source/a0;->f:Landroidx/media3/exoplayer/source/s$a;

    iget-object v0, v5, Landroidx/media3/common/a;->n:Ljava/lang/String;

    invoke-static {v0}, Lv0/u;->i(Ljava/lang/String;)I

    move-result v4

    const/4 v7, 0x0

    iget-wide v8, p0, Landroidx/media3/exoplayer/source/a0;->J:J

    const/4 v6, 0x0

    invoke-virtual/range {v3 .. v9}, Landroidx/media3/exoplayer/source/s$a;->h(ILandroidx/media3/common/a;ILjava/lang/Object;J)V

    const/4 v0, 0x1

    aput-boolean v0, v1, p1

    :cond_0
    return-void
.end method

.method private O(I)V
    .locals 3

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->B()V

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->A:Landroidx/media3/exoplayer/source/a0$f;

    iget-object v0, v0, Landroidx/media3/exoplayer/source/a0$f;->b:[Z

    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/a0;->L:Z

    if-eqz v1, :cond_2

    aget-boolean v0, v0, p1

    if-eqz v0, :cond_2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object p1, v0, p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/source/e0;->L(Z)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_1

    :cond_0
    const-wide/16 v1, 0x0

    iput-wide v1, p0, Landroidx/media3/exoplayer/source/a0;->K:J

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->L:Z

    const/4 p1, 0x1

    iput-boolean p1, p0, Landroidx/media3/exoplayer/source/a0;->G:Z

    iput-wide v1, p0, Landroidx/media3/exoplayer/source/a0;->J:J

    iput v0, p0, Landroidx/media3/exoplayer/source/a0;->M:I

    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v1, p1

    :goto_0
    if-ge v0, v1, :cond_1

    aget-object v2, p1, v0

    invoke-virtual {v2}, Landroidx/media3/exoplayer/source/e0;->V()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->s:Landroidx/media3/exoplayer/source/q$a;

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/exoplayer/source/q$a;

    invoke-interface {p1, p0}, Landroidx/media3/exoplayer/source/f0$a;->e(Landroidx/media3/exoplayer/source/f0;)V

    :cond_2
    :goto_1
    return-void
.end method

.method private R()V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->r:Landroid/os/Handler;

    new-instance v1, Landroidx/media3/exoplayer/source/w;

    invoke-direct {v1, p0}, Landroidx/media3/exoplayer/source/w;-><init>(Landroidx/media3/exoplayer/source/a0;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private V(Landroidx/media3/exoplayer/source/a0$e;)Lv1/s0;
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v0, v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    iget-object v2, p0, Landroidx/media3/exoplayer/source/a0;->v:[Landroidx/media3/exoplayer/source/a0$e;

    aget-object v2, v2, v1

    invoke-virtual {p1, v2}, Landroidx/media3/exoplayer/source/a0$e;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object p1, p1, v1

    return-object p1

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/a0;->w:Z

    if-eqz v1, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Extractor added new track (id="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, p1, Landroidx/media3/exoplayer/source/a0$e;->a:I

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ") after finishing tracks."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "ProgressiveMediaPeriod"

    invoke-static {v0, p1}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    new-instance p1, Lv1/n;

    invoke-direct {p1}, Lv1/n;-><init>()V

    return-object p1

    :cond_2
    iget-object v1, p0, Landroidx/media3/exoplayer/source/a0;->i:Lr1/b;

    iget-object v2, p0, Landroidx/media3/exoplayer/source/a0;->d:Landroidx/media3/exoplayer/drm/i;

    iget-object v3, p0, Landroidx/media3/exoplayer/source/a0;->g:Landroidx/media3/exoplayer/drm/h$a;

    invoke-static {v1, v2, v3}, Landroidx/media3/exoplayer/source/e0;->k(Lr1/b;Landroidx/media3/exoplayer/drm/i;Landroidx/media3/exoplayer/drm/h$a;)Landroidx/media3/exoplayer/source/e0;

    move-result-object v1

    invoke-virtual {v1, p0}, Landroidx/media3/exoplayer/source/e0;->d0(Landroidx/media3/exoplayer/source/e0$d;)V

    iget-object v2, p0, Landroidx/media3/exoplayer/source/a0;->v:[Landroidx/media3/exoplayer/source/a0$e;

    add-int/lit8 v3, v0, 0x1

    invoke-static {v2, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Landroidx/media3/exoplayer/source/a0$e;

    aput-object p1, v2, v0

    invoke-static {v2}, Ly0/n0;->i([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Landroidx/media3/exoplayer/source/a0$e;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a0;->v:[Landroidx/media3/exoplayer/source/a0$e;

    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    invoke-static {p1, v3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Landroidx/media3/exoplayer/source/e0;

    aput-object v1, p1, v0

    invoke-static {p1}, Ly0/n0;->i([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Landroidx/media3/exoplayer/source/e0;

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    return-object v1
.end method

.method private Y([ZJ)Z
    .locals 5

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v0, v0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_3

    iget-object v3, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object v3, v3, v2

    iget-boolean v4, p0, Landroidx/media3/exoplayer/source/a0;->z:Z

    if-eqz v4, :cond_0

    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/e0;->y()I

    move-result v4

    invoke-virtual {v3, v4}, Landroidx/media3/exoplayer/source/e0;->Y(I)Z

    move-result v3

    goto :goto_1

    :cond_0
    invoke-virtual {v3, p2, p3, v1}, Landroidx/media3/exoplayer/source/e0;->Z(JZ)Z

    move-result v3

    :goto_1
    if-nez v3, :cond_2

    aget-boolean v3, p1, v2

    if-nez v3, :cond_1

    iget-boolean v3, p0, Landroidx/media3/exoplayer/source/a0;->y:Z

    if-nez v3, :cond_2

    :cond_1
    return v1

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    const/4 p1, 0x1

    return p1
.end method

.method private Z(Lv1/m0;)V
    .locals 6

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->t:Landroidx/media3/extractor/metadata/icy/IcyHeaders;

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    if-nez v0, :cond_0

    move-object v0, p1

    goto :goto_0

    :cond_0
    new-instance v0, Lv1/m0$b;

    invoke-direct {v0, v1, v2}, Lv1/m0$b;-><init>(J)V

    :goto_0
    iput-object v0, p0, Landroidx/media3/exoplayer/source/a0;->B:Lv1/m0;

    invoke-interface {p1}, Lv1/m0;->k()J

    move-result-wide v3

    iput-wide v3, p0, Landroidx/media3/exoplayer/source/a0;->C:J

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->I:Z

    const/4 v3, 0x1

    if-nez v0, :cond_1

    invoke-interface {p1}, Lv1/m0;->k()J

    move-result-wide v4

    cmp-long v0, v4, v1

    if-nez v0, :cond_1

    move v0, v3

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->D:Z

    if-eqz v0, :cond_2

    const/4 v3, 0x7

    :cond_2
    iput v3, p0, Landroidx/media3/exoplayer/source/a0;->E:I

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->x:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->h:Landroidx/media3/exoplayer/source/a0$c;

    iget-wide v1, p0, Landroidx/media3/exoplayer/source/a0;->C:J

    invoke-interface {p1}, Lv1/m0;->h()Z

    move-result p1

    iget-boolean v3, p0, Landroidx/media3/exoplayer/source/a0;->D:Z

    invoke-interface {v0, v1, v2, p1, v3}, Landroidx/media3/exoplayer/source/a0$c;->l(JZZ)V

    goto :goto_2

    :cond_3
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->M()V

    :goto_2
    return-void
.end method

.method private b0()V
    .locals 26

    .prologue
    move-object/from16 v7, p0

    new-instance v8, Landroidx/media3/exoplayer/source/a0$b;

    iget-object v2, v7, Landroidx/media3/exoplayer/source/a0;->b:Landroid/net/Uri;

    iget-object v3, v7, Landroidx/media3/exoplayer/source/a0;->c:Landroidx/media3/datasource/a;

    iget-object v4, v7, Landroidx/media3/exoplayer/source/a0;->n:Landroidx/media3/exoplayer/source/v;

    iget-object v6, v7, Landroidx/media3/exoplayer/source/a0;->o:Ly0/g;

    move-object v0, v8

    move-object/from16 v1, p0

    move-object/from16 v5, p0

    invoke-direct/range {v0 .. v6}, Landroidx/media3/exoplayer/source/a0$b;-><init>(Landroidx/media3/exoplayer/source/a0;Landroid/net/Uri;Landroidx/media3/datasource/a;Landroidx/media3/exoplayer/source/v;Lv1/t;Ly0/g;)V

    iget-boolean v0, v7, Landroidx/media3/exoplayer/source/a0;->x:Z

    if-eqz v0, :cond_2

    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/source/a0;->H()Z

    move-result v0

    invoke-static {v0}, Ly0/a;->g(Z)V

    iget-wide v0, v7, Landroidx/media3/exoplayer/source/a0;->C:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v4, v0, v2

    if-eqz v4, :cond_0

    iget-wide v4, v7, Landroidx/media3/exoplayer/source/a0;->K:J

    cmp-long v0, v4, v0

    if-lez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, v7, Landroidx/media3/exoplayer/source/a0;->N:Z

    iput-wide v2, v7, Landroidx/media3/exoplayer/source/a0;->K:J

    return-void

    :cond_0
    iget-object v0, v7, Landroidx/media3/exoplayer/source/a0;->B:Lv1/m0;

    invoke-static {v0}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv1/m0;

    iget-wide v4, v7, Landroidx/media3/exoplayer/source/a0;->K:J

    invoke-interface {v0, v4, v5}, Lv1/m0;->d(J)Lv1/m0$a;

    move-result-object v0

    iget-object v0, v0, Lv1/m0$a;->a:Lv1/n0;

    iget-wide v0, v0, Lv1/n0;->b:J

    iget-wide v4, v7, Landroidx/media3/exoplayer/source/a0;->K:J

    invoke-static {v8, v0, v1, v4, v5}, Landroidx/media3/exoplayer/source/a0$b;->g(Landroidx/media3/exoplayer/source/a0$b;JJ)V

    iget-object v0, v7, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v1, v0

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v1, :cond_1

    aget-object v5, v0, v4

    iget-wide v9, v7, Landroidx/media3/exoplayer/source/a0;->K:J

    invoke-virtual {v5, v9, v10}, Landroidx/media3/exoplayer/source/e0;->b0(J)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    iput-wide v2, v7, Landroidx/media3/exoplayer/source/a0;->K:J

    :cond_2
    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/source/a0;->E()I

    move-result v0

    iput v0, v7, Landroidx/media3/exoplayer/source/a0;->M:I

    iget-object v0, v7, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    iget-object v1, v7, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/exoplayer/upstream/b;

    iget v2, v7, Landroidx/media3/exoplayer/source/a0;->E:I

    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/upstream/b;->b(I)I

    move-result v1

    invoke-virtual {v0, v8, v7, v1}, Landroidx/media3/exoplayer/upstream/Loader;->n(Landroidx/media3/exoplayer/upstream/Loader$e;Landroidx/media3/exoplayer/upstream/Loader$b;I)J

    move-result-wide v13

    invoke-static {v8}, Landroidx/media3/exoplayer/source/a0$b;->e(Landroidx/media3/exoplayer/source/a0$b;)Lb1/h;

    move-result-object v12

    iget-object v15, v7, Landroidx/media3/exoplayer/source/a0;->f:Landroidx/media3/exoplayer/source/s$a;

    new-instance v16, Ln1/i;

    invoke-static {v8}, Landroidx/media3/exoplayer/source/a0$b;->d(Landroidx/media3/exoplayer/source/a0$b;)J

    move-result-wide v10

    move-object/from16 v9, v16

    invoke-direct/range {v9 .. v14}, Ln1/i;-><init>(JLb1/h;J)V

    invoke-static {v8}, Landroidx/media3/exoplayer/source/a0$b;->f(Landroidx/media3/exoplayer/source/a0$b;)J

    move-result-wide v22

    iget-wide v0, v7, Landroidx/media3/exoplayer/source/a0;->C:J

    const/16 v17, 0x1

    const/16 v18, -0x1

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-wide/from16 v24, v0

    invoke-virtual/range {v15 .. v25}, Landroidx/media3/exoplayer/source/s$a;->z(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    return-void
.end method

.method private c0()Z
    .locals 1

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->G:Z

    if-nez v0, :cond_1

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->H()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public static synthetic m(Landroidx/media3/exoplayer/source/a0;Lv1/m0;)V
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/a0;->L(Lv1/m0;)V

    return-void
.end method

.method public static synthetic n(Landroidx/media3/exoplayer/source/a0;)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->M()V

    return-void
.end method

.method public static synthetic o(Landroidx/media3/exoplayer/source/a0;)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->J()V

    return-void
.end method

.method public static synthetic p(Landroidx/media3/exoplayer/source/a0;)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->K()V

    return-void
.end method

.method static synthetic q(Landroidx/media3/exoplayer/source/a0;)J
    .locals 2

    iget-wide v0, p0, Landroidx/media3/exoplayer/source/a0;->k:J

    return-wide v0
.end method

.method static synthetic r(Landroidx/media3/exoplayer/source/a0;)Ljava/lang/Runnable;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/source/a0;->q:Ljava/lang/Runnable;

    return-object p0
.end method

.method static synthetic s(Landroidx/media3/exoplayer/source/a0;)Landroid/os/Handler;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/source/a0;->r:Landroid/os/Handler;

    return-object p0
.end method

.method static synthetic t(Landroidx/media3/exoplayer/source/a0;Z)J
    .locals 0

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/a0;->F(Z)J

    move-result-wide p0

    return-wide p0
.end method

.method static synthetic u()Ljava/util/Map;
    .locals 1

    sget-object v0, Landroidx/media3/exoplayer/source/a0;->P:Ljava/util/Map;

    return-object v0
.end method

.method static synthetic v(Landroidx/media3/exoplayer/source/a0;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/source/a0;->j:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic w(Landroidx/media3/exoplayer/source/a0;)J
    .locals 2

    iget-wide v0, p0, Landroidx/media3/exoplayer/source/a0;->C:J

    return-wide v0
.end method

.method static synthetic x(Landroidx/media3/exoplayer/source/a0;)V
    .locals 0

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->R()V

    return-void
.end method

.method static synthetic y(Landroidx/media3/exoplayer/source/a0;)Landroidx/media3/extractor/metadata/icy/IcyHeaders;
    .locals 0

    iget-object p0, p0, Landroidx/media3/exoplayer/source/a0;->t:Landroidx/media3/extractor/metadata/icy/IcyHeaders;

    return-object p0
.end method

.method static synthetic z(Landroidx/media3/exoplayer/source/a0;Landroidx/media3/extractor/metadata/icy/IcyHeaders;)Landroidx/media3/extractor/metadata/icy/IcyHeaders;
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a0;->t:Landroidx/media3/extractor/metadata/icy/IcyHeaders;

    return-object p1
.end method


# virtual methods
.method G()Lv1/s0;
    .locals 3

    new-instance v0, Landroidx/media3/exoplayer/source/a0$e;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/source/a0$e;-><init>(IZ)V

    invoke-direct {p0, v0}, Landroidx/media3/exoplayer/source/a0;->V(Landroidx/media3/exoplayer/source/a0$e;)Lv1/s0;

    move-result-object v0

    return-object v0
.end method

.method I(I)Z
    .locals 1

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->c0()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object p1, v0, p1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->N:Z

    invoke-virtual {p1, v0}, Landroidx/media3/exoplayer/source/e0;->L(Z)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method P()V
    .locals 3

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/exoplayer/upstream/b;

    iget v2, p0, Landroidx/media3/exoplayer/source/a0;->E:I

    invoke-interface {v1, v2}, Landroidx/media3/exoplayer/upstream/b;->b(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/media3/exoplayer/upstream/Loader;->k(I)V

    return-void
.end method

.method Q(I)V
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object p1, v0, p1

    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/e0;->O()V

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a0;->P()V

    return-void
.end method

.method public S(Landroidx/media3/exoplayer/source/a0$b;JJZ)V
    .locals 15

    .prologue
    move-object v0, p0

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->c(Landroidx/media3/exoplayer/source/a0$b;)Lb1/l;

    move-result-object v1

    new-instance v14, Ln1/i;

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->d(Landroidx/media3/exoplayer/source/a0$b;)J

    move-result-wide v3

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->e(Landroidx/media3/exoplayer/source/a0$b;)Lb1/h;

    move-result-object v5

    invoke-virtual {v1}, Lb1/l;->l()Landroid/net/Uri;

    move-result-object v6

    invoke-virtual {v1}, Lb1/l;->m()Ljava/util/Map;

    move-result-object v7

    invoke-virtual {v1}, Lb1/l;->k()J

    move-result-wide v12

    move-object v2, v14

    move-wide/from16 v8, p2

    move-wide/from16 v10, p4

    invoke-direct/range {v2 .. v13}, Ln1/i;-><init>(JLb1/h;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    iget-object v1, v0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/exoplayer/upstream/b;

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->d(Landroidx/media3/exoplayer/source/a0$b;)J

    move-result-wide v2

    invoke-interface {v1, v2, v3}, Landroidx/media3/exoplayer/upstream/b;->c(J)V

    iget-object v2, v0, Landroidx/media3/exoplayer/source/a0;->f:Landroidx/media3/exoplayer/source/s$a;

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->f(Landroidx/media3/exoplayer/source/a0$b;)J

    move-result-wide v9

    iget-wide v11, v0, Landroidx/media3/exoplayer/source/a0;->C:J

    const/4 v4, 0x1

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v3, v14

    invoke-virtual/range {v2 .. v12}, Landroidx/media3/exoplayer/source/s$a;->q(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    if-nez p6, :cond_1

    iget-object v1, v0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget-object v4, v1, v3

    invoke-virtual {v4}, Landroidx/media3/exoplayer/source/e0;->V()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget v1, v0, Landroidx/media3/exoplayer/source/a0;->H:I

    if-lez v1, :cond_1

    iget-object v1, v0, Landroidx/media3/exoplayer/source/a0;->s:Landroidx/media3/exoplayer/source/q$a;

    invoke-static {v1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/source/q$a;

    invoke-interface {v1, p0}, Landroidx/media3/exoplayer/source/f0$a;->e(Landroidx/media3/exoplayer/source/f0;)V

    :cond_1
    return-void
.end method

.method public T(Landroidx/media3/exoplayer/source/a0$b;JJ)V
    .locals 16

    .prologue
    move-object/from16 v0, p0

    iget-wide v1, v0, Landroidx/media3/exoplayer/source/a0;->C:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v1, v1, v3

    const/4 v2, 0x1

    if-nez v1, :cond_1

    iget-object v1, v0, Landroidx/media3/exoplayer/source/a0;->B:Lv1/m0;

    if-eqz v1, :cond_1

    invoke-interface {v1}, Lv1/m0;->h()Z

    move-result v1

    invoke-direct {v0, v2}, Landroidx/media3/exoplayer/source/a0;->F(Z)J

    move-result-wide v3

    const-wide/high16 v5, -0x8000000000000000L

    cmp-long v5, v3, v5

    if-nez v5, :cond_0

    const-wide/16 v3, 0x0

    goto :goto_0

    :cond_0
    const-wide/16 v5, 0x2710

    add-long/2addr v3, v5

    :goto_0
    iput-wide v3, v0, Landroidx/media3/exoplayer/source/a0;->C:J

    iget-object v5, v0, Landroidx/media3/exoplayer/source/a0;->h:Landroidx/media3/exoplayer/source/a0$c;

    iget-boolean v6, v0, Landroidx/media3/exoplayer/source/a0;->D:Z

    invoke-interface {v5, v3, v4, v1, v6}, Landroidx/media3/exoplayer/source/a0$c;->l(JZZ)V

    :cond_1
    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->c(Landroidx/media3/exoplayer/source/a0$b;)Lb1/l;

    move-result-object v1

    new-instance v15, Ln1/i;

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->d(Landroidx/media3/exoplayer/source/a0$b;)J

    move-result-wide v4

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->e(Landroidx/media3/exoplayer/source/a0$b;)Lb1/h;

    move-result-object v6

    invoke-virtual {v1}, Lb1/l;->l()Landroid/net/Uri;

    move-result-object v7

    invoke-virtual {v1}, Lb1/l;->m()Ljava/util/Map;

    move-result-object v8

    invoke-virtual {v1}, Lb1/l;->k()J

    move-result-wide v13

    move-object v3, v15

    move-wide/from16 v9, p2

    move-wide/from16 v11, p4

    invoke-direct/range {v3 .. v14}, Ln1/i;-><init>(JLb1/h;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    iget-object v1, v0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/exoplayer/upstream/b;

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->d(Landroidx/media3/exoplayer/source/a0$b;)J

    move-result-wide v3

    invoke-interface {v1, v3, v4}, Landroidx/media3/exoplayer/upstream/b;->c(J)V

    iget-object v3, v0, Landroidx/media3/exoplayer/source/a0;->f:Landroidx/media3/exoplayer/source/s$a;

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->f(Landroidx/media3/exoplayer/source/a0$b;)J

    move-result-wide v10

    iget-wide v12, v0, Landroidx/media3/exoplayer/source/a0;->C:J

    const/4 v5, 0x1

    const/4 v6, -0x1

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object v4, v15

    invoke-virtual/range {v3 .. v13}, Landroidx/media3/exoplayer/source/s$a;->t(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    iput-boolean v2, v0, Landroidx/media3/exoplayer/source/a0;->N:Z

    iget-object v1, v0, Landroidx/media3/exoplayer/source/a0;->s:Landroidx/media3/exoplayer/source/q$a;

    invoke-static {v1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/exoplayer/source/q$a;

    invoke-interface {v1, v0}, Landroidx/media3/exoplayer/source/f0$a;->e(Landroidx/media3/exoplayer/source/f0;)V

    return-void
.end method

.method public U(Landroidx/media3/exoplayer/source/a0$b;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 25

    .prologue
    move-object/from16 v0, p0

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->c(Landroidx/media3/exoplayer/source/a0$b;)Lb1/l;

    move-result-object v1

    new-instance v14, Ln1/i;

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->d(Landroidx/media3/exoplayer/source/a0$b;)J

    move-result-wide v3

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->e(Landroidx/media3/exoplayer/source/a0$b;)Lb1/h;

    move-result-object v5

    invoke-virtual {v1}, Lb1/l;->l()Landroid/net/Uri;

    move-result-object v6

    invoke-virtual {v1}, Lb1/l;->m()Ljava/util/Map;

    move-result-object v7

    invoke-virtual {v1}, Lb1/l;->k()J

    move-result-wide v12

    move-object v2, v14

    move-wide/from16 v8, p2

    move-wide/from16 v10, p4

    invoke-direct/range {v2 .. v13}, Ln1/i;-><init>(JLb1/h;Landroid/net/Uri;Ljava/util/Map;JJJ)V

    new-instance v1, Ln1/j;

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->f(Landroidx/media3/exoplayer/source/a0$b;)J

    move-result-wide v2

    invoke-static {v2, v3}, Ly0/n0;->j1(J)J

    move-result-wide v21

    iget-wide v2, v0, Landroidx/media3/exoplayer/source/a0;->C:J

    invoke-static {v2, v3}, Ly0/n0;->j1(J)J

    move-result-wide v23

    const/16 v16, 0x1

    const/16 v17, -0x1

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object v15, v1

    invoke-direct/range {v15 .. v24}, Ln1/j;-><init>(IILandroidx/media3/common/a;ILjava/lang/Object;JJ)V

    iget-object v2, v0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/exoplayer/upstream/b;

    new-instance v3, Landroidx/media3/exoplayer/upstream/b$c;

    move-object/from16 v13, p6

    move/from16 v4, p7

    invoke-direct {v3, v14, v1, v13, v4}, Landroidx/media3/exoplayer/upstream/b$c;-><init>(Ln1/i;Ln1/j;Ljava/io/IOException;I)V

    invoke-interface {v2, v3}, Landroidx/media3/exoplayer/upstream/b;->a(Landroidx/media3/exoplayer/upstream/b$c;)J

    move-result-wide v1

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v3, v1, v3

    if-nez v3, :cond_0

    sget-object v1, Landroidx/media3/exoplayer/upstream/Loader;->g:Landroidx/media3/exoplayer/upstream/Loader$c;

    move-object/from16 v15, p1

    goto :goto_2

    :cond_0
    invoke-direct/range {p0 .. p0}, Landroidx/media3/exoplayer/source/a0;->E()I

    move-result v3

    iget v4, v0, Landroidx/media3/exoplayer/source/a0;->M:I

    if-le v3, v4, :cond_1

    const/4 v4, 0x1

    :goto_0
    move-object/from16 v15, p1

    goto :goto_1

    :cond_1
    const/4 v4, 0x0

    goto :goto_0

    :goto_1
    invoke-direct {v0, v15, v3}, Landroidx/media3/exoplayer/source/a0;->C(Landroidx/media3/exoplayer/source/a0$b;I)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-static {v4, v1, v2}, Landroidx/media3/exoplayer/upstream/Loader;->h(ZJ)Landroidx/media3/exoplayer/upstream/Loader$c;

    move-result-object v1

    goto :goto_2

    :cond_2
    sget-object v1, Landroidx/media3/exoplayer/upstream/Loader;->f:Landroidx/media3/exoplayer/upstream/Loader$c;

    :goto_2
    invoke-virtual {v1}, Landroidx/media3/exoplayer/upstream/Loader$c;->c()Z

    move-result v16

    xor-int/lit8 v17, v16, 0x1

    iget-object v2, v0, Landroidx/media3/exoplayer/source/a0;->f:Landroidx/media3/exoplayer/source/s$a;

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->f(Landroidx/media3/exoplayer/source/a0$b;)J

    move-result-wide v9

    iget-wide v11, v0, Landroidx/media3/exoplayer/source/a0;->C:J

    const/4 v4, 0x1

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v3, v14

    move-object/from16 v13, p6

    move/from16 v14, v17

    invoke-virtual/range {v2 .. v14}, Landroidx/media3/exoplayer/source/s$a;->v(Ln1/i;IILandroidx/media3/common/a;ILjava/lang/Object;JJLjava/io/IOException;Z)V

    if-nez v16, :cond_3

    iget-object v2, v0, Landroidx/media3/exoplayer/source/a0;->e:Landroidx/media3/exoplayer/upstream/b;

    invoke-static/range {p1 .. p1}, Landroidx/media3/exoplayer/source/a0$b;->d(Landroidx/media3/exoplayer/source/a0$b;)J

    move-result-wide v3

    invoke-interface {v2, v3, v4}, Landroidx/media3/exoplayer/upstream/b;->c(J)V

    :cond_3
    return-object v1
.end method

.method W(ILandroidx/media3/exoplayer/n1;Landroidx/media3/decoder/DecoderInputBuffer;I)I
    .locals 3

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->c0()Z

    move-result v0

    const/4 v1, -0x3

    if-eqz v0, :cond_0

    return v1

    :cond_0
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/a0;->N(I)V

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object v0, v0, p1

    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/a0;->N:Z

    invoke-virtual {v0, p2, p3, p4, v2}, Landroidx/media3/exoplayer/source/e0;->S(Landroidx/media3/exoplayer/n1;Landroidx/media3/decoder/DecoderInputBuffer;IZ)I

    move-result p2

    if-ne p2, v1, :cond_1

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/a0;->O(I)V

    :cond_1
    return p2
.end method

.method public X()V
    .locals 4

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->x:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/e0;->R()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0, p0}, Landroidx/media3/exoplayer/upstream/Loader;->m(Landroidx/media3/exoplayer/upstream/Loader$f;)V

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->r:Landroid/os/Handler;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iput-object v1, p0, Landroidx/media3/exoplayer/source/a0;->s:Landroidx/media3/exoplayer/source/q$a;

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->O:Z

    return-void
.end method

.method public a(Landroidx/media3/common/a;)V
    .locals 1

    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->r:Landroid/os/Handler;

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->p:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method a0(IJ)I
    .locals 2

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->c0()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/a0;->N(I)V

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object v0, v0, p1

    iget-boolean v1, p0, Landroidx/media3/exoplayer/source/a0;->N:Z

    invoke-virtual {v0, p2, p3, v1}, Landroidx/media3/exoplayer/source/e0;->F(JZ)I

    move-result p2

    invoke-virtual {v0, p2}, Landroidx/media3/exoplayer/source/e0;->e0(I)V

    if-nez p2, :cond_1

    invoke-direct {p0, p1}, Landroidx/media3/exoplayer/source/a0;->O(I)V

    :cond_1
    return p2
.end method

.method public b(Landroidx/media3/exoplayer/q1;)Z
    .locals 1

    .prologue
    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/a0;->N:Z

    if-nez p1, :cond_2

    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->i()Z

    move-result p1

    if-nez p1, :cond_2

    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/a0;->L:Z

    if-nez p1, :cond_2

    iget-boolean p1, p0, Landroidx/media3/exoplayer/source/a0;->x:Z

    if-eqz p1, :cond_0

    iget p1, p0, Landroidx/media3/exoplayer/source/a0;->H:I

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->o:Ly0/g;

    invoke-virtual {p1}, Ly0/g;->e()Z

    move-result p1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->b0()V

    const/4 p1, 0x1

    :cond_1
    return p1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public c(JLandroidx/media3/exoplayer/v2;)J
    .locals 9

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->B()V

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->B:Lv1/m0;

    invoke-interface {v0}, Lv1/m0;->h()Z

    move-result v0

    if-nez v0, :cond_0

    const-wide/16 p1, 0x0

    return-wide p1

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->B:Lv1/m0;

    invoke-interface {v0, p1, p2}, Lv1/m0;->d(J)Lv1/m0$a;

    move-result-object v0

    iget-object v1, v0, Lv1/m0$a;->a:Lv1/n0;

    iget-wide v5, v1, Lv1/n0;->a:J

    iget-object v0, v0, Lv1/m0$a;->b:Lv1/n0;

    iget-wide v7, v0, Lv1/n0;->a:J

    move-object v2, p3

    move-wide v3, p1

    invoke-virtual/range {v2 .. v8}, Landroidx/media3/exoplayer/v2;->a(JJJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public d(II)Lv1/s0;
    .locals 1

    new-instance p2, Landroidx/media3/exoplayer/source/a0$e;

    const/4 v0, 0x0

    invoke-direct {p2, p1, v0}, Landroidx/media3/exoplayer/source/a0$e;-><init>(IZ)V

    invoke-direct {p0, p2}, Landroidx/media3/exoplayer/source/a0;->V(Landroidx/media3/exoplayer/source/a0$e;)Lv1/s0;

    move-result-object p1

    return-object p1
.end method

.method public discardBuffer(JZ)V
    .locals 5

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->z:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->B()V

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->H()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->A:Landroidx/media3/exoplayer/source/a0$f;

    iget-object v0, v0, Landroidx/media3/exoplayer/source/a0$f;->c:[Z

    iget-object v1, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v1, v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    iget-object v3, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object v3, v3, v2

    aget-boolean v4, v0, v2

    invoke-virtual {v3, p1, p2, p3, v4}, Landroidx/media3/exoplayer/source/e0;->q(JZZ)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public e(Lv1/m0;)V
    .locals 2

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->r:Landroid/os/Handler;

    new-instance v1, Landroidx/media3/exoplayer/source/z;

    invoke-direct {v1, p0, p1}, Landroidx/media3/exoplayer/source/z;-><init>(Landroidx/media3/exoplayer/source/a0;Lv1/m0;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public bridge synthetic f(Landroidx/media3/exoplayer/upstream/Loader$e;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;
    .locals 0

    check-cast p1, Landroidx/media3/exoplayer/source/a0$b;

    invoke-virtual/range {p0 .. p7}, Landroidx/media3/exoplayer/source/a0;->U(Landroidx/media3/exoplayer/source/a0$b;JJLjava/io/IOException;I)Landroidx/media3/exoplayer/upstream/Loader$c;

    move-result-object p1

    return-object p1
.end method

.method public g([Lq1/y;[Z[Ln1/t;[ZJ)J
    .locals 8

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->B()V

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->A:Landroidx/media3/exoplayer/source/a0$f;

    iget-object v1, v0, Landroidx/media3/exoplayer/source/a0$f;->a:Ln1/y;

    iget-object v0, v0, Landroidx/media3/exoplayer/source/a0$f;->c:[Z

    iget v2, p0, Landroidx/media3/exoplayer/source/a0;->H:I

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    array-length v5, p1

    const/4 v6, 0x1

    if-ge v4, v5, :cond_2

    aget-object v5, p3, v4

    if-eqz v5, :cond_1

    aget-object v7, p1, v4

    if-eqz v7, :cond_0

    aget-boolean v7, p2, v4

    if-nez v7, :cond_1

    :cond_0
    check-cast v5, Landroidx/media3/exoplayer/source/a0$d;

    invoke-static {v5}, Landroidx/media3/exoplayer/source/a0$d;->b(Landroidx/media3/exoplayer/source/a0$d;)I

    move-result v5

    aget-boolean v7, v0, v5

    invoke-static {v7}, Ly0/a;->g(Z)V

    iget v7, p0, Landroidx/media3/exoplayer/source/a0;->H:I

    sub-int/2addr v7, v6

    iput v7, p0, Landroidx/media3/exoplayer/source/a0;->H:I

    aput-boolean v3, v0, v5

    const/4 v5, 0x0

    aput-object v5, p3, v4

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/a0;->F:Z

    if-eqz p2, :cond_4

    if-nez v2, :cond_3

    :goto_1
    move p2, v6

    goto :goto_2

    :cond_3
    move p2, v3

    goto :goto_2

    :cond_4
    const-wide/16 v4, 0x0

    cmp-long p2, p5, v4

    if-eqz p2, :cond_3

    iget-boolean p2, p0, Landroidx/media3/exoplayer/source/a0;->z:Z

    if-nez p2, :cond_3

    goto :goto_1

    :goto_2
    move v2, v3

    :goto_3
    array-length v4, p1

    if-ge v2, v4, :cond_9

    aget-object v4, p3, v2

    if-nez v4, :cond_8

    aget-object v4, p1, v2

    if-eqz v4, :cond_8

    invoke-interface {v4}, Lq1/b0;->length()I

    move-result v5

    if-ne v5, v6, :cond_5

    move v5, v6

    goto :goto_4

    :cond_5
    move v5, v3

    :goto_4
    invoke-static {v5}, Ly0/a;->g(Z)V

    invoke-interface {v4, v3}, Lq1/b0;->f(I)I

    move-result v5

    if-nez v5, :cond_6

    move v5, v6

    goto :goto_5

    :cond_6
    move v5, v3

    :goto_5
    invoke-static {v5}, Ly0/a;->g(Z)V

    invoke-interface {v4}, Lq1/b0;->l()Lv0/c0;

    move-result-object v4

    invoke-virtual {v1, v4}, Ln1/y;->d(Lv0/c0;)I

    move-result v4

    aget-boolean v5, v0, v4

    xor-int/2addr v5, v6

    invoke-static {v5}, Ly0/a;->g(Z)V

    iget v5, p0, Landroidx/media3/exoplayer/source/a0;->H:I

    add-int/2addr v5, v6

    iput v5, p0, Landroidx/media3/exoplayer/source/a0;->H:I

    aput-boolean v6, v0, v4

    new-instance v5, Landroidx/media3/exoplayer/source/a0$d;

    invoke-direct {v5, p0, v4}, Landroidx/media3/exoplayer/source/a0$d;-><init>(Landroidx/media3/exoplayer/source/a0;I)V

    aput-object v5, p3, v2

    aput-boolean v6, p4, v2

    if-nez p2, :cond_8

    iget-object p2, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object p2, p2, v4

    invoke-virtual {p2}, Landroidx/media3/exoplayer/source/e0;->D()I

    move-result v4

    if-eqz v4, :cond_7

    invoke-virtual {p2, p5, p6, v6}, Landroidx/media3/exoplayer/source/e0;->Z(JZ)Z

    move-result p2

    if-nez p2, :cond_7

    move p2, v6

    goto :goto_6

    :cond_7
    move p2, v3

    :cond_8
    :goto_6
    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_9
    iget p1, p0, Landroidx/media3/exoplayer/source/a0;->H:I

    if-nez p1, :cond_c

    iput-boolean v3, p0, Landroidx/media3/exoplayer/source/a0;->L:Z

    iput-boolean v3, p0, Landroidx/media3/exoplayer/source/a0;->G:Z

    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result p1

    if-eqz p1, :cond_b

    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length p2, p1

    :goto_7
    if-ge v3, p2, :cond_a

    aget-object p3, p1, v3

    invoke-virtual {p3}, Landroidx/media3/exoplayer/source/e0;->r()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_7

    :cond_a
    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/upstream/Loader;->f()V

    goto :goto_a

    :cond_b
    iput-boolean v3, p0, Landroidx/media3/exoplayer/source/a0;->N:Z

    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length p2, p1

    :goto_8
    if-ge v3, p2, :cond_e

    aget-object p3, p1, v3

    invoke-virtual {p3}, Landroidx/media3/exoplayer/source/e0;->V()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_8

    :cond_c
    if-eqz p2, :cond_e

    invoke-virtual {p0, p5, p6}, Landroidx/media3/exoplayer/source/a0;->seekToUs(J)J

    move-result-wide p5

    :goto_9
    array-length p1, p3

    if-ge v3, p1, :cond_e

    aget-object p1, p3, v3

    if-eqz p1, :cond_d

    aput-boolean v6, p4, v3

    :cond_d
    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    :cond_e
    :goto_a
    iput-boolean v6, p0, Landroidx/media3/exoplayer/source/a0;->F:Z

    return-wide p5
.end method

.method public getBufferedPositionUs()J
    .locals 11

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->B()V

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->N:Z

    const-wide/high16 v1, -0x8000000000000000L

    if-nez v0, :cond_7

    iget v0, p0, Landroidx/media3/exoplayer/source/a0;->H:I

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->H()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-wide v0, p0, Landroidx/media3/exoplayer/source/a0;->K:J

    return-wide v0

    :cond_1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->y:Z

    const/4 v3, 0x0

    const-wide v4, 0x7fffffffffffffffL

    if-eqz v0, :cond_3

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v0, v0

    move v6, v3

    move-wide v7, v4

    :goto_0
    if-ge v6, v0, :cond_4

    iget-object v9, p0, Landroidx/media3/exoplayer/source/a0;->A:Landroidx/media3/exoplayer/source/a0$f;

    iget-object v10, v9, Landroidx/media3/exoplayer/source/a0$f;->b:[Z

    aget-boolean v10, v10, v6

    if-eqz v10, :cond_2

    iget-object v9, v9, Landroidx/media3/exoplayer/source/a0$f;->c:[Z

    aget-boolean v9, v9, v6

    if-eqz v9, :cond_2

    iget-object v9, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object v9, v9, v6

    invoke-virtual {v9}, Landroidx/media3/exoplayer/source/e0;->K()Z

    move-result v9

    if-nez v9, :cond_2

    iget-object v9, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    aget-object v9, v9, v6

    invoke-virtual {v9}, Landroidx/media3/exoplayer/source/e0;->A()J

    move-result-wide v9

    invoke-static {v7, v8, v9, v10}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v7

    :cond_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_3
    move-wide v7, v4

    :cond_4
    cmp-long v0, v7, v4

    if-nez v0, :cond_5

    invoke-direct {p0, v3}, Landroidx/media3/exoplayer/source/a0;->F(Z)J

    move-result-wide v7

    :cond_5
    cmp-long v0, v7, v1

    if-nez v0, :cond_6

    iget-wide v7, p0, Landroidx/media3/exoplayer/source/a0;->J:J

    :cond_6
    return-wide v7

    :cond_7
    :goto_1
    return-wide v1
.end method

.method public getNextLoadPositionUs()J
    .locals 2

    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a0;->getBufferedPositionUs()J

    move-result-wide v0

    return-wide v0
.end method

.method public getTrackGroups()Ln1/y;
    .locals 1

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->B()V

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->A:Landroidx/media3/exoplayer/source/a0$f;

    iget-object v0, v0, Landroidx/media3/exoplayer/source/a0$f;->a:Ln1/y;

    return-object v0
.end method

.method public h()V
    .locals 4

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/e0;->T()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->n:Landroidx/media3/exoplayer/source/v;

    invoke-interface {v0}, Landroidx/media3/exoplayer/source/v;->release()V

    return-void
.end method

.method public i()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->w:Z

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->r:Landroid/os/Handler;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/a0;->p:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public isLoading()Z
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->o:Ly0/g;

    invoke-virtual {v0}, Ly0/g;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public j(Landroidx/media3/exoplayer/source/q$a;J)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/source/a0;->s:Landroidx/media3/exoplayer/source/q$a;

    iget-object p1, p0, Landroidx/media3/exoplayer/source/a0;->o:Ly0/g;

    invoke-virtual {p1}, Ly0/g;->e()Z

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->b0()V

    return-void
.end method

.method public bridge synthetic k(Landroidx/media3/exoplayer/upstream/Loader$e;JJ)V
    .locals 0

    check-cast p1, Landroidx/media3/exoplayer/source/a0$b;

    invoke-virtual/range {p0 .. p5}, Landroidx/media3/exoplayer/source/a0;->T(Landroidx/media3/exoplayer/source/a0$b;JJ)V

    return-void
.end method

.method public bridge synthetic l(Landroidx/media3/exoplayer/upstream/Loader$e;JJZ)V
    .locals 0

    check-cast p1, Landroidx/media3/exoplayer/source/a0$b;

    invoke-virtual/range {p0 .. p6}, Landroidx/media3/exoplayer/source/a0;->S(Landroidx/media3/exoplayer/source/a0$b;JJZ)V

    return-void
.end method

.method public maybeThrowPrepareError()V
    .locals 2

    .prologue
    invoke-virtual {p0}, Landroidx/media3/exoplayer/source/a0;->P()V

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->N:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->x:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "Loading finished before preparation is complete."

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_1
    :goto_0
    return-void
.end method

.method public readDiscontinuity()J
    .locals 2

    .prologue
    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->G:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->N:Z

    if-nez v0, :cond_0

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->E()I

    move-result v0

    iget v1, p0, Landroidx/media3/exoplayer/source/a0;->M:I

    if-le v0, v1, :cond_1

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/media3/exoplayer/source/a0;->G:Z

    iget-wide v0, p0, Landroidx/media3/exoplayer/source/a0;->J:J

    return-wide v0

    :cond_1
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    return-wide v0
.end method

.method public reevaluateBuffer(J)V
    .locals 0

    return-void
.end method

.method public seekToUs(J)J
    .locals 4

    .prologue
    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->B()V

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->A:Landroidx/media3/exoplayer/source/a0$f;

    iget-object v0, v0, Landroidx/media3/exoplayer/source/a0$f;->b:[Z

    iget-object v1, p0, Landroidx/media3/exoplayer/source/a0;->B:Lv1/m0;

    invoke-interface {v1}, Lv1/m0;->h()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const-wide/16 p1, 0x0

    :goto_0
    const/4 v1, 0x0

    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/a0;->G:Z

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/a0;->J:J

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a0;->H()Z

    move-result v2

    if-eqz v2, :cond_1

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/a0;->K:J

    return-wide p1

    :cond_1
    iget v2, p0, Landroidx/media3/exoplayer/source/a0;->E:I

    const/4 v3, 0x7

    if-eq v2, v3, :cond_3

    iget-boolean v2, p0, Landroidx/media3/exoplayer/source/a0;->N:Z

    if-nez v2, :cond_2

    iget-object v2, p0, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v2}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result v2

    if-eqz v2, :cond_3

    :cond_2
    invoke-direct {p0, v0, p1, p2}, Landroidx/media3/exoplayer/source/a0;->Y([ZJ)Z

    move-result v0

    if-eqz v0, :cond_3

    return-wide p1

    :cond_3
    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/a0;->L:Z

    iput-wide p1, p0, Landroidx/media3/exoplayer/source/a0;->K:J

    iput-boolean v1, p0, Landroidx/media3/exoplayer/source/a0;->N:Z

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->j()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v2, v0

    :goto_1
    if-ge v1, v2, :cond_4

    aget-object v3, v0, v1

    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/e0;->r()V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_4
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->f()V

    goto :goto_3

    :cond_5
    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->m:Landroidx/media3/exoplayer/upstream/Loader;

    invoke-virtual {v0}, Landroidx/media3/exoplayer/upstream/Loader;->g()V

    iget-object v0, p0, Landroidx/media3/exoplayer/source/a0;->u:[Landroidx/media3/exoplayer/source/e0;

    array-length v2, v0

    :goto_2
    if-ge v1, v2, :cond_6

    aget-object v3, v0, v1

    invoke-virtual {v3}, Landroidx/media3/exoplayer/source/e0;->V()V

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_6
    :goto_3
    return-wide p1
.end method
