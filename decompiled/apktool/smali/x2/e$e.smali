.class final Lx2/e$e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx2/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "e"
.end annotation


# instance fields
.field public a:J

.field public b:J

.field public c:Ljava/lang/CharSequence;

.field public d:I

.field public e:F

.field public f:I

.field public g:I

.field public h:F

.field public i:I

.field public j:F

.field public k:I


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lx2/e$e;->a:J

    iput-wide v0, p0, Lx2/e$e;->b:J

    const/4 v0, 0x2

    iput v0, p0, Lx2/e$e;->d:I

    const v0, -0x800001

    iput v0, p0, Lx2/e$e;->e:F

    const/4 v1, 0x1

    iput v1, p0, Lx2/e$e;->f:I

    const/4 v1, 0x0

    iput v1, p0, Lx2/e$e;->g:I

    iput v0, p0, Lx2/e$e;->h:F

    const/high16 v0, -0x80000000

    iput v0, p0, Lx2/e$e;->i:I

    const/high16 v1, 0x3f800000    # 1.0f

    iput v1, p0, Lx2/e$e;->j:F

    iput v0, p0, Lx2/e$e;->k:I

    return-void
.end method

.method private static b(FI)F
    .locals 4

    .prologue
    const v0, -0x800001

    cmpl-float v1, p0, v0

    const/high16 v2, 0x3f800000    # 1.0f

    if-eqz v1, :cond_1

    if-nez p1, :cond_1

    const/4 v3, 0x0

    cmpg-float v3, p0, v3

    if-ltz v3, :cond_0

    cmpl-float v3, p0, v2

    if-lez v3, :cond_1

    :cond_0
    return v2

    :cond_1
    if-eqz v1, :cond_2

    return p0

    :cond_2
    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method private static c(I)Landroid/text/Layout$Alignment;
    .locals 2

    .prologue
    const/4 v0, 0x1

    if-eq p0, v0, :cond_2

    const/4 v0, 0x2

    if-eq p0, v0, :cond_1

    const/4 v0, 0x3

    if-eq p0, v0, :cond_0

    const/4 v0, 0x4

    if-eq p0, v0, :cond_2

    const/4 v0, 0x5

    if-eq p0, v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unknown textAlignment: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v0, "WebvttCueParser"

    invoke-static {v0, p0}, Ly0/n;->h(Ljava/lang/String;Ljava/lang/String;)V

    const/4 p0, 0x0

    return-object p0

    :cond_0
    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    return-object p0

    :cond_1
    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    return-object p0

    :cond_2
    sget-object p0, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    return-object p0
.end method

.method private static d(IF)F
    .locals 2

    .prologue
    const/high16 v0, 0x3f800000    # 1.0f

    if-eqz p0, :cond_3

    const/4 v1, 0x1

    if-eq p0, v1, :cond_1

    const/4 v0, 0x2

    if-ne p0, v0, :cond_0

    return p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    const/high16 p0, 0x3f000000    # 0.5f

    cmpg-float p0, p1, p0

    const/high16 v1, 0x40000000    # 2.0f

    if-gtz p0, :cond_2

    mul-float/2addr p1, v1

    return p1

    :cond_2
    sub-float/2addr v0, p1

    mul-float/2addr v0, v1

    return v0

    :cond_3
    sub-float/2addr v0, p1

    return v0
.end method

.method private static e(I)F
    .locals 1

    .prologue
    const/4 v0, 0x4

    if-eq p0, v0, :cond_1

    const/4 v0, 0x5

    if-eq p0, v0, :cond_0

    const/high16 p0, 0x3f000000    # 0.5f

    return p0

    :cond_0
    const/high16 p0, 0x3f800000    # 1.0f

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method

.method private static f(I)I
    .locals 2

    .prologue
    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v1, 0x3

    if-eq p0, v1, :cond_0

    const/4 v1, 0x4

    if-eq p0, v1, :cond_1

    const/4 v1, 0x5

    if-eq p0, v1, :cond_0

    return v0

    :cond_0
    const/4 p0, 0x2

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public a()Lx2/d;
    .locals 7

    new-instance v6, Lx2/d;

    invoke-virtual {p0}, Lx2/e$e;->g()Lx0/a$b;

    move-result-object v0

    invoke-virtual {v0}, Lx0/a$b;->a()Lx0/a;

    move-result-object v1

    iget-wide v2, p0, Lx2/e$e;->a:J

    iget-wide v4, p0, Lx2/e$e;->b:J

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, Lx2/d;-><init>(Lx0/a;JJ)V

    return-object v6
.end method

.method public g()Lx0/a$b;
    .locals 5

    .prologue
    iget v0, p0, Lx2/e$e;->h:F

    const v1, -0x800001

    cmpl-float v1, v0, v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget v0, p0, Lx2/e$e;->d:I

    invoke-static {v0}, Lx2/e$e;->e(I)F

    move-result v0

    :goto_0
    iget v1, p0, Lx2/e$e;->i:I

    const/high16 v2, -0x80000000

    if-eq v1, v2, :cond_1

    goto :goto_1

    :cond_1
    iget v1, p0, Lx2/e$e;->d:I

    invoke-static {v1}, Lx2/e$e;->f(I)I

    move-result v1

    :goto_1
    new-instance v2, Lx0/a$b;

    invoke-direct {v2}, Lx0/a$b;-><init>()V

    iget v3, p0, Lx2/e$e;->d:I

    invoke-static {v3}, Lx2/e$e;->c(I)Landroid/text/Layout$Alignment;

    move-result-object v3

    invoke-virtual {v2, v3}, Lx0/a$b;->p(Landroid/text/Layout$Alignment;)Lx0/a$b;

    move-result-object v2

    iget v3, p0, Lx2/e$e;->e:F

    iget v4, p0, Lx2/e$e;->f:I

    invoke-static {v3, v4}, Lx2/e$e;->b(FI)F

    move-result v3

    iget v4, p0, Lx2/e$e;->f:I

    invoke-virtual {v2, v3, v4}, Lx0/a$b;->h(FI)Lx0/a$b;

    move-result-object v2

    iget v3, p0, Lx2/e$e;->g:I

    invoke-virtual {v2, v3}, Lx0/a$b;->i(I)Lx0/a$b;

    move-result-object v2

    invoke-virtual {v2, v0}, Lx0/a$b;->k(F)Lx0/a$b;

    move-result-object v2

    invoke-virtual {v2, v1}, Lx0/a$b;->l(I)Lx0/a$b;

    move-result-object v2

    iget v3, p0, Lx2/e$e;->j:F

    invoke-static {v1, v0}, Lx2/e$e;->d(IF)F

    move-result v0

    invoke-static {v3, v0}, Ljava/lang/Math;->min(FF)F

    move-result v0

    invoke-virtual {v2, v0}, Lx0/a$b;->n(F)Lx0/a$b;

    move-result-object v0

    iget v1, p0, Lx2/e$e;->k:I

    invoke-virtual {v0, v1}, Lx0/a$b;->r(I)Lx0/a$b;

    move-result-object v0

    iget-object v1, p0, Lx2/e$e;->c:Ljava/lang/CharSequence;

    if-eqz v1, :cond_2

    invoke-virtual {v0, v1}, Lx0/a$b;->o(Ljava/lang/CharSequence;)Lx0/a$b;

    :cond_2
    return-object v0
.end method
