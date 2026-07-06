.class final Ln2/b;
.super Ln2/i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln2/b$a;
    }
.end annotation


# instance fields
.field private n:Lv1/b0;

.field private o:Ln2/b$a;


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ln2/i;-><init>()V

    return-void
.end method

.method private n(Ly0/b0;)I
    .locals 3

    .prologue
    invoke-virtual {p1}, Ly0/b0;->e()[B

    move-result-object v0

    const/4 v1, 0x2

    aget-byte v0, v0, v1

    and-int/lit16 v0, v0, 0xff

    const/4 v1, 0x4

    shr-int/2addr v0, v1

    const/4 v2, 0x6

    if-eq v0, v2, :cond_0

    const/4 v2, 0x7

    if-ne v0, v2, :cond_1

    :cond_0
    invoke-virtual {p1, v1}, Ly0/b0;->V(I)V

    invoke-virtual {p1}, Ly0/b0;->O()J

    :cond_1
    invoke-static {p1, v0}, Lv1/y;->j(Ly0/b0;I)I

    move-result v0

    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Ly0/b0;->U(I)V

    return v0
.end method

.method private static o([B)Z
    .locals 2

    .prologue
    const/4 v0, 0x0

    aget-byte p0, p0, v0

    const/4 v1, -0x1

    if-ne p0, v1, :cond_0

    const/4 v0, 0x1

    :cond_0
    return v0
.end method

.method public static p(Ly0/b0;)Z
    .locals 4

    .prologue
    invoke-virtual {p0}, Ly0/b0;->a()I

    move-result v0

    const/4 v1, 0x5

    if-lt v0, v1, :cond_0

    invoke-virtual {p0}, Ly0/b0;->H()I

    move-result v0

    const/16 v1, 0x7f

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Ly0/b0;->J()J

    move-result-wide v0

    const-wide/32 v2, 0x464c4143

    cmp-long p0, v0, v2

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method


# virtual methods
.method protected f(Ly0/b0;)J
    .locals 2

    .prologue
    invoke-virtual {p1}, Ly0/b0;->e()[B

    move-result-object v0

    invoke-static {v0}, Ln2/b;->o([B)Z

    move-result v0

    if-nez v0, :cond_0

    const-wide/16 v0, -0x1

    return-wide v0

    :cond_0
    invoke-direct {p0, p1}, Ln2/b;->n(Ly0/b0;)I

    move-result p1

    int-to-long v0, p1

    return-wide v0
.end method

.method protected i(Ly0/b0;JLn2/i$b;)Z
    .locals 6

    .prologue
    invoke-virtual {p1}, Ly0/b0;->e()[B

    move-result-object v0

    iget-object v1, p0, Ln2/b;->n:Lv1/b0;

    const/4 v2, 0x1

    if-nez v1, :cond_0

    new-instance p2, Lv1/b0;

    const/16 p3, 0x11

    invoke-direct {p2, v0, p3}, Lv1/b0;-><init>([BI)V

    iput-object p2, p0, Ln2/b;->n:Lv1/b0;

    const/16 p3, 0x9

    invoke-virtual {p1}, Ly0/b0;->g()I

    move-result p1

    invoke-static {v0, p3, p1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object p1

    const/4 p3, 0x0

    invoke-virtual {p2, p1, p3}, Lv1/b0;->g([BLandroidx/media3/common/Metadata;)Landroidx/media3/common/a;

    move-result-object p1

    iput-object p1, p4, Ln2/i$b;->a:Landroidx/media3/common/a;

    return v2

    :cond_0
    const/4 v3, 0x0

    aget-byte v4, v0, v3

    and-int/lit8 v4, v4, 0x7f

    const/4 v5, 0x3

    if-ne v4, v5, :cond_1

    invoke-static {p1}, Lv1/z;->g(Ly0/b0;)Lv1/b0$a;

    move-result-object p1

    invoke-virtual {v1, p1}, Lv1/b0;->b(Lv1/b0$a;)Lv1/b0;

    move-result-object p2

    iput-object p2, p0, Ln2/b;->n:Lv1/b0;

    new-instance p3, Ln2/b$a;

    invoke-direct {p3, p2, p1}, Ln2/b$a;-><init>(Lv1/b0;Lv1/b0$a;)V

    iput-object p3, p0, Ln2/b;->o:Ln2/b$a;

    return v2

    :cond_1
    invoke-static {v0}, Ln2/b;->o([B)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Ln2/b;->o:Ln2/b$a;

    if-eqz p1, :cond_2

    invoke-virtual {p1, p2, p3}, Ln2/b$a;->d(J)V

    iget-object p1, p0, Ln2/b;->o:Ln2/b$a;

    iput-object p1, p4, Ln2/i$b;->b:Ln2/g;

    :cond_2
    iget-object p1, p4, Ln2/i$b;->a:Landroidx/media3/common/a;

    invoke-static {p1}, Ly0/a;->e(Ljava/lang/Object;)Ljava/lang/Object;

    return v3

    :cond_3
    return v2
.end method

.method protected l(Z)V
    .locals 0

    .prologue
    invoke-super {p0, p1}, Ln2/i;->l(Z)V

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, Ln2/b;->n:Lv1/b0;

    iput-object p1, p0, Ln2/b;->o:Ln2/b$a;

    :cond_0
    return-void
.end method
