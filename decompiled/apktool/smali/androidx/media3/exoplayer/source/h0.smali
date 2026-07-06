.class public final Landroidx/media3/exoplayer/source/h0;
.super Landroidx/media3/exoplayer/source/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/source/h0$b;
    }
.end annotation


# instance fields
.field private final h:Lb1/h;

.field private final i:Landroidx/media3/datasource/a$a;

.field private final j:Landroidx/media3/common/a;

.field private final k:J

.field private final l:Landroidx/media3/exoplayer/upstream/b;

.field private final m:Z

.field private final n:Lv0/b0;

.field private final o:Lv0/r;

.field private p:Lb1/n;


# direct methods
.method private constructor <init>(Ljava/lang/String;Lv0/r$k;Landroidx/media3/datasource/a$a;JLandroidx/media3/exoplayer/upstream/b;ZLjava/lang/Object;)V
    .locals 10

    .prologue
    move-object v0, p0

    move-object v1, p2

    invoke-direct {p0}, Landroidx/media3/exoplayer/source/a;-><init>()V

    move-object v2, p3

    iput-object v2, v0, Landroidx/media3/exoplayer/source/h0;->i:Landroidx/media3/datasource/a$a;

    move-wide v2, p4

    iput-wide v2, v0, Landroidx/media3/exoplayer/source/h0;->k:J

    move-object/from16 v4, p6

    iput-object v4, v0, Landroidx/media3/exoplayer/source/h0;->l:Landroidx/media3/exoplayer/upstream/b;

    move/from16 v4, p7

    iput-boolean v4, v0, Landroidx/media3/exoplayer/source/h0;->m:Z

    new-instance v4, Lv0/r$c;

    invoke-direct {v4}, Lv0/r$c;-><init>()V

    sget-object v5, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    invoke-virtual {v4, v5}, Lv0/r$c;->f(Landroid/net/Uri;)Lv0/r$c;

    move-result-object v4

    iget-object v5, v1, Lv0/r$k;->a:Landroid/net/Uri;

    invoke-virtual {v5}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Lv0/r$c;->c(Ljava/lang/String;)Lv0/r$c;

    move-result-object v4

    invoke-static {p2}, Lcom/google/common/collect/ImmutableList;->of(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object v5

    invoke-virtual {v4, v5}, Lv0/r$c;->d(Ljava/util/List;)Lv0/r$c;

    move-result-object v4

    move-object/from16 v5, p8

    invoke-virtual {v4, v5}, Lv0/r$c;->e(Ljava/lang/Object;)Lv0/r$c;

    move-result-object v4

    invoke-virtual {v4}, Lv0/r$c;->a()Lv0/r;

    move-result-object v8

    iput-object v8, v0, Landroidx/media3/exoplayer/source/h0;->o:Lv0/r;

    new-instance v4, Landroidx/media3/common/a$b;

    invoke-direct {v4}, Landroidx/media3/common/a$b;-><init>()V

    iget-object v5, v1, Lv0/r$k;->b:Ljava/lang/String;

    const-string v6, "text/x-unknown"

    invoke-static {v5, v6}, Lcom/google/common/base/MoreObjects;->firstNonNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v4, v5}, Landroidx/media3/common/a$b;->o0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v4

    iget-object v5, v1, Lv0/r$k;->c:Ljava/lang/String;

    invoke-virtual {v4, v5}, Landroidx/media3/common/a$b;->e0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v4

    iget v5, v1, Lv0/r$k;->d:I

    invoke-virtual {v4, v5}, Landroidx/media3/common/a$b;->q0(I)Landroidx/media3/common/a$b;

    move-result-object v4

    iget v5, v1, Lv0/r$k;->e:I

    invoke-virtual {v4, v5}, Landroidx/media3/common/a$b;->m0(I)Landroidx/media3/common/a$b;

    move-result-object v4

    iget-object v5, v1, Lv0/r$k;->f:Ljava/lang/String;

    invoke-virtual {v4, v5}, Landroidx/media3/common/a$b;->c0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v4

    iget-object v5, v1, Lv0/r$k;->g:Ljava/lang/String;

    if-eqz v5, :cond_0

    goto :goto_0

    :cond_0
    move-object v5, p1

    :goto_0
    invoke-virtual {v4, v5}, Landroidx/media3/common/a$b;->a0(Ljava/lang/String;)Landroidx/media3/common/a$b;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/media3/common/a$b;->K()Landroidx/media3/common/a;

    move-result-object v4

    iput-object v4, v0, Landroidx/media3/exoplayer/source/h0;->j:Landroidx/media3/common/a;

    new-instance v4, Lb1/h$b;

    invoke-direct {v4}, Lb1/h$b;-><init>()V

    iget-object v1, v1, Lv0/r$k;->a:Landroid/net/Uri;

    invoke-virtual {v4, v1}, Lb1/h$b;->i(Landroid/net/Uri;)Lb1/h$b;

    move-result-object v1

    const/4 v4, 0x1

    invoke-virtual {v1, v4}, Lb1/h$b;->b(I)Lb1/h$b;

    move-result-object v1

    invoke-virtual {v1}, Lb1/h$b;->a()Lb1/h;

    move-result-object v1

    iput-object v1, v0, Landroidx/media3/exoplayer/source/h0;->h:Lb1/h;

    new-instance v9, Ln1/v;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v1, v9

    move-wide v2, p4

    invoke-direct/range {v1 .. v8}, Ln1/v;-><init>(JZZZLjava/lang/Object;Lv0/r;)V

    iput-object v9, v0, Landroidx/media3/exoplayer/source/h0;->n:Lv0/b0;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;Lv0/r$k;Landroidx/media3/datasource/a$a;JLandroidx/media3/exoplayer/upstream/b;ZLjava/lang/Object;Landroidx/media3/exoplayer/source/h0$a;)V
    .locals 0

    invoke-direct/range {p0 .. p8}, Landroidx/media3/exoplayer/source/h0;-><init>(Ljava/lang/String;Lv0/r$k;Landroidx/media3/datasource/a$a;JLandroidx/media3/exoplayer/upstream/b;ZLjava/lang/Object;)V

    return-void
.end method


# virtual methods
.method protected A()V
    .locals 0

    return-void
.end method

.method public d(Landroidx/media3/exoplayer/source/r$b;Lr1/b;J)Landroidx/media3/exoplayer/source/q;
    .locals 10

    new-instance p2, Landroidx/media3/exoplayer/source/g0;

    iget-object v1, p0, Landroidx/media3/exoplayer/source/h0;->h:Lb1/h;

    iget-object v2, p0, Landroidx/media3/exoplayer/source/h0;->i:Landroidx/media3/datasource/a$a;

    iget-object v3, p0, Landroidx/media3/exoplayer/source/h0;->p:Lb1/n;

    iget-object v4, p0, Landroidx/media3/exoplayer/source/h0;->j:Landroidx/media3/common/a;

    iget-wide v5, p0, Landroidx/media3/exoplayer/source/h0;->k:J

    iget-object v7, p0, Landroidx/media3/exoplayer/source/h0;->l:Landroidx/media3/exoplayer/upstream/b;

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->t(Landroidx/media3/exoplayer/source/r$b;)Landroidx/media3/exoplayer/source/s$a;

    move-result-object v8

    iget-boolean v9, p0, Landroidx/media3/exoplayer/source/h0;->m:Z

    move-object v0, p2

    invoke-direct/range {v0 .. v9}, Landroidx/media3/exoplayer/source/g0;-><init>(Lb1/h;Landroidx/media3/datasource/a$a;Lb1/n;Landroidx/media3/common/a;JLandroidx/media3/exoplayer/upstream/b;Landroidx/media3/exoplayer/source/s$a;Z)V

    return-object p2
.end method

.method public e()Lv0/r;
    .locals 1

    iget-object v0, p0, Landroidx/media3/exoplayer/source/h0;->o:Lv0/r;

    return-object v0
.end method

.method public h(Landroidx/media3/exoplayer/source/q;)V
    .locals 0

    check-cast p1, Landroidx/media3/exoplayer/source/g0;

    invoke-virtual {p1}, Landroidx/media3/exoplayer/source/g0;->i()V

    return-void
.end method

.method public m()V
    .locals 0

    return-void
.end method

.method protected y(Lb1/n;)V
    .locals 0

    iput-object p1, p0, Landroidx/media3/exoplayer/source/h0;->p:Lb1/n;

    iget-object p1, p0, Landroidx/media3/exoplayer/source/h0;->n:Lv0/b0;

    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/source/a;->z(Lv0/b0;)V

    return-void
.end method
