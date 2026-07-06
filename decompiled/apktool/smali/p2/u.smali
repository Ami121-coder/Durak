.class public final Lp2/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/t;


# instance fields
.field private final b:Lv1/t;

.field private final c:Lp2/s$a;

.field private final d:Landroid/util/SparseArray;


# direct methods
.method public constructor <init>(Lv1/t;Lp2/s$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp2/u;->b:Lv1/t;

    iput-object p2, p0, Lp2/u;->c:Lp2/s$a;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lp2/u;->d:Landroid/util/SparseArray;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .prologue
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lp2/u;->d:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v1

    if-ge v0, v1, :cond_0

    iget-object v1, p0, Lp2/u;->d:Landroid/util/SparseArray;

    invoke-virtual {v1, v0}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp2/w;

    invoke-virtual {v1}, Lp2/w;->k()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public d(II)Lv1/s0;
    .locals 2

    .prologue
    const/4 v0, 0x3

    if-eq p2, v0, :cond_0

    iget-object v0, p0, Lp2/u;->b:Lv1/t;

    invoke-interface {v0, p1, p2}, Lv1/t;->d(II)Lv1/s0;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, Lp2/u;->d:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp2/w;

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    new-instance v0, Lp2/w;

    iget-object v1, p0, Lp2/u;->b:Lv1/t;

    invoke-interface {v1, p1, p2}, Lv1/t;->d(II)Lv1/s0;

    move-result-object p2

    iget-object v1, p0, Lp2/u;->c:Lp2/s$a;

    invoke-direct {v0, p2, v1}, Lp2/w;-><init>(Lv1/s0;Lp2/s$a;)V

    iget-object p2, p0, Lp2/u;->d:Landroid/util/SparseArray;

    invoke-virtual {p2, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    return-object v0
.end method

.method public e(Lv1/m0;)V
    .locals 1

    iget-object v0, p0, Lp2/u;->b:Lv1/t;

    invoke-interface {v0, p1}, Lv1/t;->e(Lv1/m0;)V

    return-void
.end method

.method public i()V
    .locals 1

    iget-object v0, p0, Lp2/u;->b:Lv1/t;

    invoke-interface {v0}, Lv1/t;->i()V

    return-void
.end method
