.class public Lv0/d0$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/d0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field private A:Ljava/util/HashMap;

.field private B:Ljava/util/HashSet;

.field private a:I

.field private b:I

.field private c:I

.field private d:I

.field private e:I

.field private f:I

.field private g:I

.field private h:I

.field private i:I

.field private j:I

.field private k:Z

.field private l:Lcom/google/common/collect/ImmutableList;

.field private m:I

.field private n:Lcom/google/common/collect/ImmutableList;

.field private o:I

.field private p:I

.field private q:I

.field private r:Lcom/google/common/collect/ImmutableList;

.field private s:Lv0/d0$b;

.field private t:Lcom/google/common/collect/ImmutableList;

.field private u:I

.field private v:I

.field private w:Z

.field private x:Z

.field private y:Z

.field private z:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const v0, 0x7fffffff

    iput v0, p0, Lv0/d0$c;->a:I

    iput v0, p0, Lv0/d0$c;->b:I

    iput v0, p0, Lv0/d0$c;->c:I

    iput v0, p0, Lv0/d0$c;->d:I

    iput v0, p0, Lv0/d0$c;->i:I

    iput v0, p0, Lv0/d0$c;->j:I

    const/4 v1, 0x1

    iput-boolean v1, p0, Lv0/d0$c;->k:Z

    invoke-static {}, Lcom/google/common/collect/ImmutableList;->of()Lcom/google/common/collect/ImmutableList;

    move-result-object v1

    iput-object v1, p0, Lv0/d0$c;->l:Lcom/google/common/collect/ImmutableList;

    const/4 v1, 0x0

    iput v1, p0, Lv0/d0$c;->m:I

    invoke-static {}, Lcom/google/common/collect/ImmutableList;->of()Lcom/google/common/collect/ImmutableList;

    move-result-object v2

    iput-object v2, p0, Lv0/d0$c;->n:Lcom/google/common/collect/ImmutableList;

    iput v1, p0, Lv0/d0$c;->o:I

    iput v0, p0, Lv0/d0$c;->p:I

    iput v0, p0, Lv0/d0$c;->q:I

    invoke-static {}, Lcom/google/common/collect/ImmutableList;->of()Lcom/google/common/collect/ImmutableList;

    move-result-object v0

    iput-object v0, p0, Lv0/d0$c;->r:Lcom/google/common/collect/ImmutableList;

    sget-object v0, Lv0/d0$b;->d:Lv0/d0$b;

    iput-object v0, p0, Lv0/d0$c;->s:Lv0/d0$b;

    invoke-static {}, Lcom/google/common/collect/ImmutableList;->of()Lcom/google/common/collect/ImmutableList;

    move-result-object v0

    iput-object v0, p0, Lv0/d0$c;->t:Lcom/google/common/collect/ImmutableList;

    iput v1, p0, Lv0/d0$c;->u:I

    iput v1, p0, Lv0/d0$c;->v:I

    iput-boolean v1, p0, Lv0/d0$c;->w:Z

    iput-boolean v1, p0, Lv0/d0$c;->x:Z

    iput-boolean v1, p0, Lv0/d0$c;->y:Z

    iput-boolean v1, p0, Lv0/d0$c;->z:Z

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lv0/d0$c;->A:Ljava/util/HashMap;

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lv0/d0$c;->B:Ljava/util/HashSet;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0}, Lv0/d0$c;-><init>()V

    invoke-virtual {p0, p1}, Lv0/d0$c;->F(Landroid/content/Context;)Lv0/d0$c;

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lv0/d0$c;->H(Landroid/content/Context;Z)Lv0/d0$c;

    return-void
.end method

.method protected constructor <init>(Lv0/d0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-direct {p0, p1}, Lv0/d0$c;->D(Lv0/d0;)V

    return-void
.end method

.method static synthetic A(Lv0/d0$c;)Ljava/util/HashMap;
    .locals 0

    iget-object p0, p0, Lv0/d0$c;->A:Ljava/util/HashMap;

    return-object p0
.end method

.method static synthetic B(Lv0/d0$c;)Ljava/util/HashSet;
    .locals 0

    iget-object p0, p0, Lv0/d0$c;->B:Ljava/util/HashSet;

    return-object p0
.end method

.method private D(Lv0/d0;)V
    .locals 2

    iget v0, p1, Lv0/d0;->a:I

    iput v0, p0, Lv0/d0$c;->a:I

    iget v0, p1, Lv0/d0;->b:I

    iput v0, p0, Lv0/d0$c;->b:I

    iget v0, p1, Lv0/d0;->c:I

    iput v0, p0, Lv0/d0$c;->c:I

    iget v0, p1, Lv0/d0;->d:I

    iput v0, p0, Lv0/d0$c;->d:I

    iget v0, p1, Lv0/d0;->e:I

    iput v0, p0, Lv0/d0$c;->e:I

    iget v0, p1, Lv0/d0;->f:I

    iput v0, p0, Lv0/d0$c;->f:I

    iget v0, p1, Lv0/d0;->g:I

    iput v0, p0, Lv0/d0$c;->g:I

    iget v0, p1, Lv0/d0;->h:I

    iput v0, p0, Lv0/d0$c;->h:I

    iget v0, p1, Lv0/d0;->i:I

    iput v0, p0, Lv0/d0$c;->i:I

    iget v0, p1, Lv0/d0;->j:I

    iput v0, p0, Lv0/d0$c;->j:I

    iget-boolean v0, p1, Lv0/d0;->k:Z

    iput-boolean v0, p0, Lv0/d0$c;->k:Z

    iget-object v0, p1, Lv0/d0;->l:Lcom/google/common/collect/ImmutableList;

    iput-object v0, p0, Lv0/d0$c;->l:Lcom/google/common/collect/ImmutableList;

    iget v0, p1, Lv0/d0;->m:I

    iput v0, p0, Lv0/d0$c;->m:I

    iget-object v0, p1, Lv0/d0;->n:Lcom/google/common/collect/ImmutableList;

    iput-object v0, p0, Lv0/d0$c;->n:Lcom/google/common/collect/ImmutableList;

    iget v0, p1, Lv0/d0;->o:I

    iput v0, p0, Lv0/d0$c;->o:I

    iget v0, p1, Lv0/d0;->p:I

    iput v0, p0, Lv0/d0$c;->p:I

    iget v0, p1, Lv0/d0;->q:I

    iput v0, p0, Lv0/d0$c;->q:I

    iget-object v0, p1, Lv0/d0;->r:Lcom/google/common/collect/ImmutableList;

    iput-object v0, p0, Lv0/d0$c;->r:Lcom/google/common/collect/ImmutableList;

    iget-object v0, p1, Lv0/d0;->s:Lv0/d0$b;

    iput-object v0, p0, Lv0/d0$c;->s:Lv0/d0$b;

    iget-object v0, p1, Lv0/d0;->t:Lcom/google/common/collect/ImmutableList;

    iput-object v0, p0, Lv0/d0$c;->t:Lcom/google/common/collect/ImmutableList;

    iget v0, p1, Lv0/d0;->u:I

    iput v0, p0, Lv0/d0$c;->u:I

    iget v0, p1, Lv0/d0;->v:I

    iput v0, p0, Lv0/d0$c;->v:I

    iget-boolean v0, p1, Lv0/d0;->w:Z

    iput-boolean v0, p0, Lv0/d0$c;->w:Z

    iget-boolean v0, p1, Lv0/d0;->x:Z

    iput-boolean v0, p0, Lv0/d0$c;->x:Z

    iget-boolean v0, p1, Lv0/d0;->y:Z

    iput-boolean v0, p0, Lv0/d0$c;->y:Z

    iget-boolean v0, p1, Lv0/d0;->z:Z

    iput-boolean v0, p0, Lv0/d0$c;->z:Z

    new-instance v0, Ljava/util/HashSet;

    iget-object v1, p1, Lv0/d0;->B:Lcom/google/common/collect/ImmutableSet;

    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lv0/d0$c;->B:Ljava/util/HashSet;

    new-instance v0, Ljava/util/HashMap;

    iget-object p1, p1, Lv0/d0;->A:Lcom/google/common/collect/ImmutableMap;

    invoke-direct {v0, p1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object v0, p0, Lv0/d0$c;->A:Ljava/util/HashMap;

    return-void
.end method

.method static synthetic a(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->a:I

    return p0
.end method

.method static synthetic b(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->b:I

    return p0
.end method

.method static synthetic c(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->c:I

    return p0
.end method

.method static synthetic d(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->d:I

    return p0
.end method

.method static synthetic e(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->e:I

    return p0
.end method

.method static synthetic f(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->f:I

    return p0
.end method

.method static synthetic g(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->g:I

    return p0
.end method

.method static synthetic h(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->h:I

    return p0
.end method

.method static synthetic i(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->i:I

    return p0
.end method

.method static synthetic j(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->j:I

    return p0
.end method

.method static synthetic k(Lv0/d0$c;)Z
    .locals 0

    iget-boolean p0, p0, Lv0/d0$c;->k:Z

    return p0
.end method

.method static synthetic l(Lv0/d0$c;)Lcom/google/common/collect/ImmutableList;
    .locals 0

    iget-object p0, p0, Lv0/d0$c;->l:Lcom/google/common/collect/ImmutableList;

    return-object p0
.end method

.method static synthetic m(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->m:I

    return p0
.end method

.method static synthetic n(Lv0/d0$c;)Lcom/google/common/collect/ImmutableList;
    .locals 0

    iget-object p0, p0, Lv0/d0$c;->n:Lcom/google/common/collect/ImmutableList;

    return-object p0
.end method

.method static synthetic o(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->o:I

    return p0
.end method

.method static synthetic p(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->p:I

    return p0
.end method

.method static synthetic q(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->q:I

    return p0
.end method

.method static synthetic r(Lv0/d0$c;)Lcom/google/common/collect/ImmutableList;
    .locals 0

    iget-object p0, p0, Lv0/d0$c;->r:Lcom/google/common/collect/ImmutableList;

    return-object p0
.end method

.method static synthetic s(Lv0/d0$c;)Lv0/d0$b;
    .locals 0

    iget-object p0, p0, Lv0/d0$c;->s:Lv0/d0$b;

    return-object p0
.end method

.method static synthetic t(Lv0/d0$c;)Lcom/google/common/collect/ImmutableList;
    .locals 0

    iget-object p0, p0, Lv0/d0$c;->t:Lcom/google/common/collect/ImmutableList;

    return-object p0
.end method

.method static synthetic u(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->u:I

    return p0
.end method

.method static synthetic v(Lv0/d0$c;)I
    .locals 0

    iget p0, p0, Lv0/d0$c;->v:I

    return p0
.end method

.method static synthetic w(Lv0/d0$c;)Z
    .locals 0

    iget-boolean p0, p0, Lv0/d0$c;->w:Z

    return p0
.end method

.method static synthetic x(Lv0/d0$c;)Z
    .locals 0

    iget-boolean p0, p0, Lv0/d0$c;->x:Z

    return p0
.end method

.method static synthetic y(Lv0/d0$c;)Z
    .locals 0

    iget-boolean p0, p0, Lv0/d0$c;->y:Z

    return p0
.end method

.method static synthetic z(Lv0/d0$c;)Z
    .locals 0

    iget-boolean p0, p0, Lv0/d0$c;->z:Z

    return p0
.end method


# virtual methods
.method public C()Lv0/d0;
    .locals 1

    new-instance v0, Lv0/d0;

    invoke-direct {v0, p0}, Lv0/d0;-><init>(Lv0/d0$c;)V

    return-object v0
.end method

.method protected E(Lv0/d0;)Lv0/d0$c;
    .locals 0

    invoke-direct {p0, p1}, Lv0/d0$c;->D(Lv0/d0;)V

    return-object p0
.end method

.method public F(Landroid/content/Context;)Lv0/d0$c;
    .locals 2

    .prologue
    sget v0, Ly0/n0;->a:I

    const/16 v1, 0x17

    if-ge v0, v1, :cond_0

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    if-nez v0, :cond_0

    return-object p0

    :cond_0
    const-string v0, "captioning"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/view/accessibility/CaptioningManager;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/view/accessibility/CaptioningManager;->isEnabled()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/16 v0, 0x440

    iput v0, p0, Lv0/d0$c;->u:I

    invoke-virtual {p1}, Landroid/view/accessibility/CaptioningManager;->getLocale()Ljava/util/Locale;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-static {p1}, Ly0/n0;->X(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/google/common/collect/ImmutableList;->of(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;

    move-result-object p1

    iput-object p1, p0, Lv0/d0$c;->t:Lcom/google/common/collect/ImmutableList;

    :cond_2
    :goto_0
    return-object p0
.end method

.method public G(IIZ)Lv0/d0$c;
    .locals 0

    iput p1, p0, Lv0/d0$c;->i:I

    iput p2, p0, Lv0/d0$c;->j:I

    iput-boolean p3, p0, Lv0/d0$c;->k:Z

    return-object p0
.end method

.method public H(Landroid/content/Context;Z)Lv0/d0$c;
    .locals 1

    invoke-static {p1}, Ly0/n0;->Q(Landroid/content/Context;)Landroid/graphics/Point;

    move-result-object p1

    iget v0, p1, Landroid/graphics/Point;->x:I

    iget p1, p1, Landroid/graphics/Point;->y:I

    invoke-virtual {p0, v0, p1, p2}, Lv0/d0$c;->G(IIZ)Lv0/d0$c;

    move-result-object p1

    return-object p1
.end method
