.class public final Lo1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv1/t;
.implements Lo1/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo1/d$a;,
        Lo1/d$b;
    }
.end annotation


# static fields
.field public static final k:Lo1/d$b;

.field private static final l:Lv1/l0;


# instance fields
.field private final b:Lv1/r;

.field private final c:I

.field private final d:Landroidx/media3/common/a;

.field private final e:Landroid/util/SparseArray;

.field private f:Z

.field private g:Lo1/f$b;

.field private h:J

.field private i:Lv1/m0;

.field private j:[Landroidx/media3/common/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lo1/d$b;

    invoke-direct {v0}, Lo1/d$b;-><init>()V

    sput-object v0, Lo1/d;->k:Lo1/d$b;

    new-instance v0, Lv1/l0;

    invoke-direct {v0}, Lv1/l0;-><init>()V

    sput-object v0, Lo1/d;->l:Lv1/l0;

    return-void
.end method

.method public constructor <init>(Lv1/r;ILandroidx/media3/common/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/d;->b:Lv1/r;

    iput p2, p0, Lo1/d;->c:I

    iput-object p3, p0, Lo1/d;->d:Landroidx/media3/common/a;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lo1/d;->e:Landroid/util/SparseArray;

    return-void
.end method


# virtual methods
.method public a(Lv1/s;)Z
    .locals 3

    .prologue
    iget-object v0, p0, Lo1/d;->b:Lv1/r;

    sget-object v1, Lo1/d;->l:Lv1/l0;

    invoke-interface {v0, p1, v1}, Lv1/r;->e(Lv1/s;Lv1/l0;)I

    move-result p1

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eq p1, v1, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    invoke-static {v2}, Ly0/a;->g(Z)V

    if-nez p1, :cond_1

    move v0, v1

    :cond_1
    return v0
.end method

.method public b()Lv1/h;
    .locals 2

    .prologue
    iget-object v0, p0, Lo1/d;->i:Lv1/m0;

    instance-of v1, v0, Lv1/h;

    if-eqz v1, :cond_0

    check-cast v0, Lv1/h;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public c()[Landroidx/media3/common/a;
    .locals 1

    iget-object v0, p0, Lo1/d;->j:[Landroidx/media3/common/a;

    return-object v0
.end method

.method public d(II)Lv1/s0;
    .locals 3

    .prologue
    iget-object v0, p0, Lo1/d;->e:Landroid/util/SparseArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo1/d$a;

    if-nez v0, :cond_2

    iget-object v0, p0, Lo1/d;->j:[Landroidx/media3/common/a;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->g(Z)V

    new-instance v0, Lo1/d$a;

    iget v1, p0, Lo1/d;->c:I

    if-ne p2, v1, :cond_1

    iget-object v1, p0, Lo1/d;->d:Landroidx/media3/common/a;

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    invoke-direct {v0, p1, p2, v1}, Lo1/d$a;-><init>(IILandroidx/media3/common/a;)V

    iget-object p2, p0, Lo1/d;->g:Lo1/f$b;

    iget-wide v1, p0, Lo1/d;->h:J

    invoke-virtual {v0, p2, v1, v2}, Lo1/d$a;->g(Lo1/f$b;J)V

    iget-object p2, p0, Lo1/d;->e:Landroid/util/SparseArray;

    invoke-virtual {p2, p1, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_2
    return-object v0
.end method

.method public e(Lv1/m0;)V
    .locals 0

    iput-object p1, p0, Lo1/d;->i:Lv1/m0;

    return-void
.end method

.method public f(Lo1/f$b;JJ)V
    .locals 5

    .prologue
    iput-object p1, p0, Lo1/d;->g:Lo1/f$b;

    iput-wide p4, p0, Lo1/d;->h:J

    iget-boolean v0, p0, Lo1/d;->f:Z

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    const-wide/16 v3, 0x0

    if-nez v0, :cond_1

    iget-object p1, p0, Lo1/d;->b:Lv1/r;

    invoke-interface {p1, p0}, Lv1/r;->b(Lv1/t;)V

    cmp-long p1, p2, v1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lo1/d;->b:Lv1/r;

    invoke-interface {p1, v3, v4, p2, p3}, Lv1/r;->seek(JJ)V

    :cond_0
    const/4 p1, 0x1

    iput-boolean p1, p0, Lo1/d;->f:Z

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lo1/d;->b:Lv1/r;

    cmp-long v1, p2, v1

    if-nez v1, :cond_2

    move-wide p2, v3

    :cond_2
    invoke-interface {v0, v3, v4, p2, p3}, Lv1/r;->seek(JJ)V

    const/4 p2, 0x0

    :goto_0
    iget-object p3, p0, Lo1/d;->e:Landroid/util/SparseArray;

    invoke-virtual {p3}, Landroid/util/SparseArray;->size()I

    move-result p3

    if-ge p2, p3, :cond_3

    iget-object p3, p0, Lo1/d;->e:Landroid/util/SparseArray;

    invoke-virtual {p3, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lo1/d$a;

    invoke-virtual {p3, p1, p4, p5}, Lo1/d$a;->g(Lo1/f$b;J)V

    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    return-void
.end method

.method public i()V
    .locals 3

    .prologue
    iget-object v0, p0, Lo1/d;->e:Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroid/util/SparseArray;->size()I

    move-result v0

    new-array v0, v0, [Landroidx/media3/common/a;

    const/4 v1, 0x0

    :goto_0
    iget-object v2, p0, Lo1/d;->e:Landroid/util/SparseArray;

    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    move-result v2

    if-ge v1, v2, :cond_0

    iget-object v2, p0, Lo1/d;->e:Landroid/util/SparseArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo1/d$a;

    iget-object v2, v2, Lo1/d$a;->e:Landroidx/media3/common/a;

    invoke-static {v2}, Ly0/a;->i(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/common/a;

    aput-object v2, v0, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    iput-object v0, p0, Lo1/d;->j:[Landroidx/media3/common/a;

    return-void
.end method

.method public release()V
    .locals 1

    iget-object v0, p0, Lo1/d;->b:Lv1/r;

    invoke-interface {v0}, Lv1/r;->release()V

    return-void
.end method
