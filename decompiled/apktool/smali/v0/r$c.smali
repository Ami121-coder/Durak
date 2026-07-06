.class public final Lv0/r$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private a:Ljava/lang/String;

.field private b:Landroid/net/Uri;

.field private c:Ljava/lang/String;

.field private d:Lv0/r$d$a;

.field private e:Lv0/r$f$a;

.field private f:Ljava/util/List;

.field private g:Ljava/lang/String;

.field private h:Lcom/google/common/collect/ImmutableList;

.field private i:Ljava/lang/Object;

.field private j:J

.field private k:Landroidx/media3/common/b;

.field private l:Lv0/r$g$a;

.field private m:Lv0/r$i;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lv0/r$d$a;

    invoke-direct {v0}, Lv0/r$d$a;-><init>()V

    iput-object v0, p0, Lv0/r$c;->d:Lv0/r$d$a;

    new-instance v0, Lv0/r$f$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lv0/r$f$a;-><init>(Lv0/r$a;)V

    iput-object v0, p0, Lv0/r$c;->e:Lv0/r$f$a;

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lv0/r$c;->f:Ljava/util/List;

    invoke-static {}, Lcom/google/common/collect/ImmutableList;->of()Lcom/google/common/collect/ImmutableList;

    move-result-object v0

    iput-object v0, p0, Lv0/r$c;->h:Lcom/google/common/collect/ImmutableList;

    new-instance v0, Lv0/r$g$a;

    invoke-direct {v0}, Lv0/r$g$a;-><init>()V

    iput-object v0, p0, Lv0/r$c;->l:Lv0/r$g$a;

    sget-object v0, Lv0/r$i;->d:Lv0/r$i;

    iput-object v0, p0, Lv0/r$c;->m:Lv0/r$i;

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Lv0/r$c;->j:J

    return-void
.end method

.method private constructor <init>(Lv0/r;)V
    .locals 2

    .prologue
    invoke-direct {p0}, Lv0/r$c;-><init>()V

    iget-object v0, p1, Lv0/r;->f:Lv0/r$d;

    invoke-virtual {v0}, Lv0/r$d;->a()Lv0/r$d$a;

    move-result-object v0

    iput-object v0, p0, Lv0/r$c;->d:Lv0/r$d$a;

    iget-object v0, p1, Lv0/r;->a:Ljava/lang/String;

    iput-object v0, p0, Lv0/r$c;->a:Ljava/lang/String;

    iget-object v0, p1, Lv0/r;->e:Landroidx/media3/common/b;

    iput-object v0, p0, Lv0/r$c;->k:Landroidx/media3/common/b;

    iget-object v0, p1, Lv0/r;->d:Lv0/r$g;

    invoke-virtual {v0}, Lv0/r$g;->a()Lv0/r$g$a;

    move-result-object v0

    iput-object v0, p0, Lv0/r$c;->l:Lv0/r$g$a;

    iget-object v0, p1, Lv0/r;->h:Lv0/r$i;

    iput-object v0, p0, Lv0/r$c;->m:Lv0/r$i;

    iget-object p1, p1, Lv0/r;->b:Lv0/r$h;

    if-eqz p1, :cond_1

    iget-object v0, p1, Lv0/r$h;->e:Ljava/lang/String;

    iput-object v0, p0, Lv0/r$c;->g:Ljava/lang/String;

    iget-object v0, p1, Lv0/r$h;->b:Ljava/lang/String;

    iput-object v0, p0, Lv0/r$c;->c:Ljava/lang/String;

    iget-object v0, p1, Lv0/r$h;->a:Landroid/net/Uri;

    iput-object v0, p0, Lv0/r$c;->b:Landroid/net/Uri;

    iget-object v0, p1, Lv0/r$h;->d:Ljava/util/List;

    iput-object v0, p0, Lv0/r$c;->f:Ljava/util/List;

    iget-object v0, p1, Lv0/r$h;->f:Lcom/google/common/collect/ImmutableList;

    iput-object v0, p0, Lv0/r$c;->h:Lcom/google/common/collect/ImmutableList;

    iget-object v0, p1, Lv0/r$h;->h:Ljava/lang/Object;

    iput-object v0, p0, Lv0/r$c;->i:Ljava/lang/Object;

    iget-object v0, p1, Lv0/r$h;->c:Lv0/r$f;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lv0/r$f;->b()Lv0/r$f$a;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v0, Lv0/r$f$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lv0/r$f$a;-><init>(Lv0/r$a;)V

    :goto_0
    iput-object v0, p0, Lv0/r$c;->e:Lv0/r$f$a;

    iget-wide v0, p1, Lv0/r$h;->i:J

    iput-wide v0, p0, Lv0/r$c;->j:J

    :cond_1
    return-void
.end method

.method synthetic constructor <init>(Lv0/r;Lv0/r$a;)V
    .locals 0

    invoke-direct {p0, p1}, Lv0/r$c;-><init>(Lv0/r;)V

    return-void
.end method


# virtual methods
.method public a()Lv0/r;
    .locals 23

    .prologue
    move-object/from16 v0, p0

    iget-object v1, v0, Lv0/r$c;->e:Lv0/r$f$a;

    invoke-static {v1}, Lv0/r$f$a;->e(Lv0/r$f$a;)Landroid/net/Uri;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v1, v0, Lv0/r$c;->e:Lv0/r$f$a;

    invoke-static {v1}, Lv0/r$f$a;->f(Lv0/r$f$a;)Ljava/util/UUID;

    move-result-object v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    invoke-static {v1}, Ly0/a;->g(Z)V

    iget-object v3, v0, Lv0/r$c;->b:Landroid/net/Uri;

    const/4 v1, 0x0

    if-eqz v3, :cond_3

    new-instance v14, Lv0/r$h;

    iget-object v4, v0, Lv0/r$c;->c:Ljava/lang/String;

    iget-object v2, v0, Lv0/r$c;->e:Lv0/r$f$a;

    invoke-static {v2}, Lv0/r$f$a;->f(Lv0/r$f$a;)Ljava/util/UUID;

    move-result-object v2

    if-eqz v2, :cond_2

    iget-object v1, v0, Lv0/r$c;->e:Lv0/r$f$a;

    invoke-virtual {v1}, Lv0/r$f$a;->i()Lv0/r$f;

    move-result-object v1

    :cond_2
    move-object v5, v1

    iget-object v7, v0, Lv0/r$c;->f:Ljava/util/List;

    iget-object v8, v0, Lv0/r$c;->g:Ljava/lang/String;

    iget-object v9, v0, Lv0/r$c;->h:Lcom/google/common/collect/ImmutableList;

    iget-object v10, v0, Lv0/r$c;->i:Ljava/lang/Object;

    iget-wide v11, v0, Lv0/r$c;->j:J

    const/4 v13, 0x0

    const/4 v6, 0x0

    move-object v2, v14

    invoke-direct/range {v2 .. v13}, Lv0/r$h;-><init>(Landroid/net/Uri;Ljava/lang/String;Lv0/r$f;Lv0/r$b;Ljava/util/List;Ljava/lang/String;Lcom/google/common/collect/ImmutableList;Ljava/lang/Object;JLv0/r$a;)V

    move-object/from16 v18, v14

    goto :goto_2

    :cond_3
    move-object/from16 v18, v1

    :goto_2
    new-instance v1, Lv0/r;

    iget-object v2, v0, Lv0/r$c;->a:Ljava/lang/String;

    if-eqz v2, :cond_4

    :goto_3
    move-object/from16 v16, v2

    goto :goto_4

    :cond_4
    const-string v2, ""

    goto :goto_3

    :goto_4
    iget-object v2, v0, Lv0/r$c;->d:Lv0/r$d$a;

    invoke-virtual {v2}, Lv0/r$d$a;->g()Lv0/r$e;

    move-result-object v17

    iget-object v2, v0, Lv0/r$c;->l:Lv0/r$g$a;

    invoke-virtual {v2}, Lv0/r$g$a;->f()Lv0/r$g;

    move-result-object v19

    iget-object v2, v0, Lv0/r$c;->k:Landroidx/media3/common/b;

    if-eqz v2, :cond_5

    :goto_5
    move-object/from16 v20, v2

    goto :goto_6

    :cond_5
    sget-object v2, Landroidx/media3/common/b;->H:Landroidx/media3/common/b;

    goto :goto_5

    :goto_6
    iget-object v2, v0, Lv0/r$c;->m:Lv0/r$i;

    const/16 v22, 0x0

    move-object v15, v1

    move-object/from16 v21, v2

    invoke-direct/range {v15 .. v22}, Lv0/r;-><init>(Ljava/lang/String;Lv0/r$e;Lv0/r$h;Lv0/r$g;Landroidx/media3/common/b;Lv0/r$i;Lv0/r$a;)V

    return-object v1
.end method

.method public b(Lv0/r$g;)Lv0/r$c;
    .locals 0

    invoke-virtual {p1}, Lv0/r$g;->a()Lv0/r$g$a;

    move-result-object p1

    iput-object p1, p0, Lv0/r$c;->l:Lv0/r$g$a;

    return-object p0
.end method

.method public c(Ljava/lang/String;)Lv0/r$c;
    .locals 0

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, Lv0/r$c;->a:Ljava/lang/String;

    return-object p0
.end method

.method public d(Ljava/util/List;)Lv0/r$c;
    .locals 0

    invoke-static {p1}, Lcom/google/common/collect/ImmutableList;->copyOf(Ljava/util/Collection;)Lcom/google/common/collect/ImmutableList;

    move-result-object p1

    iput-object p1, p0, Lv0/r$c;->h:Lcom/google/common/collect/ImmutableList;

    return-object p0
.end method

.method public e(Ljava/lang/Object;)Lv0/r$c;
    .locals 0

    iput-object p1, p0, Lv0/r$c;->i:Ljava/lang/Object;

    return-object p0
.end method

.method public f(Landroid/net/Uri;)Lv0/r$c;
    .locals 0

    iput-object p1, p0, Lv0/r$c;->b:Landroid/net/Uri;

    return-object p0
.end method

.method public g(Ljava/lang/String;)Lv0/r$c;
    .locals 0

    .prologue
    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    :goto_0
    invoke-virtual {p0, p1}, Lv0/r$c;->f(Landroid/net/Uri;)Lv0/r$c;

    move-result-object p1

    return-object p1
.end method
