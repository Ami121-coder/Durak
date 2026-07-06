.class public final Lq1/n$e$a;
.super Lv0/d0$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq1/n$e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private C:Z

.field private D:Z

.field private E:Z

.field private F:Z

.field private G:Z

.field private H:Z

.field private I:Z

.field private J:Z

.field private K:Z

.field private L:Z

.field private M:Z

.field private N:Z

.field private O:Z

.field private P:Z

.field private Q:Z

.field private final R:Landroid/util/SparseArray;

.field private final S:Landroid/util/SparseBooleanArray;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lv0/d0$c;-><init>()V

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Lq1/n$e$a;->R:Landroid/util/SparseArray;

    new-instance v0, Landroid/util/SparseBooleanArray;

    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    iput-object v0, p0, Lq1/n$e$a;->S:Landroid/util/SparseBooleanArray;

    invoke-direct {p0}, Lq1/n$e$a;->b0()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0, p1}, Lv0/d0$c;-><init>(Landroid/content/Context;)V

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lq1/n$e$a;->R:Landroid/util/SparseArray;

    new-instance p1, Landroid/util/SparseBooleanArray;

    invoke-direct {p1}, Landroid/util/SparseBooleanArray;-><init>()V

    iput-object p1, p0, Lq1/n$e$a;->S:Landroid/util/SparseBooleanArray;

    invoke-direct {p0}, Lq1/n$e$a;->b0()V

    return-void
.end method

.method private constructor <init>(Lq1/n$e;)V
    .locals 1

    invoke-direct {p0, p1}, Lv0/d0$c;-><init>(Lv0/d0;)V

    iget-boolean v0, p1, Lq1/n$e;->j0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->C:Z

    iget-boolean v0, p1, Lq1/n$e;->k0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->D:Z

    iget-boolean v0, p1, Lq1/n$e;->l0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->E:Z

    iget-boolean v0, p1, Lq1/n$e;->m0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->F:Z

    iget-boolean v0, p1, Lq1/n$e;->n0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->G:Z

    iget-boolean v0, p1, Lq1/n$e;->o0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->H:Z

    iget-boolean v0, p1, Lq1/n$e;->p0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->I:Z

    iget-boolean v0, p1, Lq1/n$e;->q0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->J:Z

    iget-boolean v0, p1, Lq1/n$e;->r0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->K:Z

    iget-boolean v0, p1, Lq1/n$e;->s0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->L:Z

    iget-boolean v0, p1, Lq1/n$e;->t0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->M:Z

    iget-boolean v0, p1, Lq1/n$e;->u0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->N:Z

    iget-boolean v0, p1, Lq1/n$e;->v0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->O:Z

    iget-boolean v0, p1, Lq1/n$e;->w0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->P:Z

    iget-boolean v0, p1, Lq1/n$e;->x0:Z

    iput-boolean v0, p0, Lq1/n$e$a;->Q:Z

    invoke-static {p1}, Lq1/n$e;->a(Lq1/n$e;)Landroid/util/SparseArray;

    move-result-object v0

    invoke-static {v0}, Lq1/n$e$a;->a0(Landroid/util/SparseArray;)Landroid/util/SparseArray;

    move-result-object v0

    iput-object v0, p0, Lq1/n$e$a;->R:Landroid/util/SparseArray;

    invoke-static {p1}, Lq1/n$e;->b(Lq1/n$e;)Landroid/util/SparseBooleanArray;

    move-result-object p1

    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clone()Landroid/util/SparseBooleanArray;

    move-result-object p1

    iput-object p1, p0, Lq1/n$e$a;->S:Landroid/util/SparseBooleanArray;

    return-void
.end method

.method synthetic constructor <init>(Lq1/n$e;Lq1/n$a;)V
    .locals 0

    invoke-direct {p0, p1}, Lq1/n$e$a;-><init>(Lq1/n$e;)V

    return-void
.end method

.method static synthetic I(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->C:Z

    return p0
.end method

.method static synthetic J(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->D:Z

    return p0
.end method

.method static synthetic K(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->E:Z

    return p0
.end method

.method static synthetic L(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->F:Z

    return p0
.end method

.method static synthetic M(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->G:Z

    return p0
.end method

.method static synthetic N(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->H:Z

    return p0
.end method

.method static synthetic O(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->I:Z

    return p0
.end method

.method static synthetic P(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->J:Z

    return p0
.end method

.method static synthetic Q(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->K:Z

    return p0
.end method

.method static synthetic R(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->L:Z

    return p0
.end method

.method static synthetic S(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->M:Z

    return p0
.end method

.method static synthetic T(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->N:Z

    return p0
.end method

.method static synthetic U(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->O:Z

    return p0
.end method

.method static synthetic V(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->P:Z

    return p0
.end method

.method static synthetic W(Lq1/n$e$a;)Z
    .locals 0

    iget-boolean p0, p0, Lq1/n$e$a;->Q:Z

    return p0
.end method

.method static synthetic X(Lq1/n$e$a;)Landroid/util/SparseArray;
    .locals 0

    iget-object p0, p0, Lq1/n$e$a;->R:Landroid/util/SparseArray;

    return-object p0
.end method

.method static synthetic Y(Lq1/n$e$a;)Landroid/util/SparseBooleanArray;
    .locals 0

    iget-object p0, p0, Lq1/n$e$a;->S:Landroid/util/SparseBooleanArray;

    return-object p0
.end method

.method private static a0(Landroid/util/SparseArray;)Landroid/util/SparseArray;
    .locals 5

    .prologue
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p0}, Landroid/util/SparseArray;->size()I

    move-result v2

    if-ge v1, v2, :cond_0

    invoke-virtual {p0, v1}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v2

    new-instance v3, Ljava/util/HashMap;

    invoke-virtual {p0, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map;

    invoke-direct {v3, v4}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    invoke-virtual {v0, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method private b0()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Lq1/n$e$a;->C:Z

    const/4 v1, 0x0

    iput-boolean v1, p0, Lq1/n$e$a;->D:Z

    iput-boolean v0, p0, Lq1/n$e$a;->E:Z

    iput-boolean v1, p0, Lq1/n$e$a;->F:Z

    iput-boolean v0, p0, Lq1/n$e$a;->G:Z

    iput-boolean v1, p0, Lq1/n$e$a;->H:Z

    iput-boolean v1, p0, Lq1/n$e$a;->I:Z

    iput-boolean v1, p0, Lq1/n$e$a;->J:Z

    iput-boolean v1, p0, Lq1/n$e$a;->K:Z

    iput-boolean v0, p0, Lq1/n$e$a;->L:Z

    iput-boolean v0, p0, Lq1/n$e$a;->M:Z

    iput-boolean v0, p0, Lq1/n$e$a;->N:Z

    iput-boolean v1, p0, Lq1/n$e$a;->O:Z

    iput-boolean v0, p0, Lq1/n$e$a;->P:Z

    iput-boolean v1, p0, Lq1/n$e$a;->Q:Z

    return-void
.end method


# virtual methods
.method public bridge synthetic C()Lv0/d0;
    .locals 1

    invoke-virtual {p0}, Lq1/n$e$a;->Z()Lq1/n$e;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic F(Landroid/content/Context;)Lv0/d0$c;
    .locals 0

    invoke-virtual {p0, p1}, Lq1/n$e$a;->d0(Landroid/content/Context;)Lq1/n$e$a;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic G(IIZ)Lv0/d0$c;
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, Lq1/n$e$a;->e0(IIZ)Lq1/n$e$a;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic H(Landroid/content/Context;Z)Lv0/d0$c;
    .locals 0

    invoke-virtual {p0, p1, p2}, Lq1/n$e$a;->f0(Landroid/content/Context;Z)Lq1/n$e$a;

    move-result-object p1

    return-object p1
.end method

.method public Z()Lq1/n$e;
    .locals 2

    new-instance v0, Lq1/n$e;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lq1/n$e;-><init>(Lq1/n$e$a;Lq1/n$a;)V

    return-object v0
.end method

.method protected c0(Lv0/d0;)Lq1/n$e$a;
    .locals 0

    invoke-super {p0, p1}, Lv0/d0$c;->E(Lv0/d0;)Lv0/d0$c;

    return-object p0
.end method

.method public d0(Landroid/content/Context;)Lq1/n$e$a;
    .locals 0

    invoke-super {p0, p1}, Lv0/d0$c;->F(Landroid/content/Context;)Lv0/d0$c;

    return-object p0
.end method

.method public e0(IIZ)Lq1/n$e$a;
    .locals 0

    invoke-super {p0, p1, p2, p3}, Lv0/d0$c;->G(IIZ)Lv0/d0$c;

    return-object p0
.end method

.method public f0(Landroid/content/Context;Z)Lq1/n$e$a;
    .locals 0

    invoke-super {p0, p1, p2}, Lv0/d0$c;->H(Landroid/content/Context;Z)Lv0/d0$c;

    return-object p0
.end method
