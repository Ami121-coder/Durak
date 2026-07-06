.class public final Lv0/r;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv0/r$e;,
        Lv0/r$h;,
        Lv0/r$g;,
        Lv0/r$i;,
        Lv0/r$c;,
        Lv0/r$d;,
        Lv0/r$j;,
        Lv0/r$k;,
        Lv0/r$b;,
        Lv0/r$f;
    }
.end annotation


# static fields
.field public static final i:Lv0/r;

.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;

.field private static final l:Ljava/lang/String;

.field private static final m:Ljava/lang/String;

.field private static final n:Ljava/lang/String;

.field private static final o:Ljava/lang/String;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Lv0/r$h;

.field public final c:Lv0/r$h;

.field public final d:Lv0/r$g;

.field public final e:Landroidx/media3/common/b;

.field public final f:Lv0/r$d;

.field public final g:Lv0/r$e;

.field public final h:Lv0/r$i;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lv0/r$c;

    invoke-direct {v0}, Lv0/r$c;-><init>()V

    invoke-virtual {v0}, Lv0/r$c;->a()Lv0/r;

    move-result-object v0

    sput-object v0, Lv0/r;->i:Lv0/r;

    const/4 v0, 0x0

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r;->j:Ljava/lang/String;

    const/4 v0, 0x1

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r;->k:Ljava/lang/String;

    const/4 v0, 0x2

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r;->l:Ljava/lang/String;

    const/4 v0, 0x3

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r;->m:Ljava/lang/String;

    const/4 v0, 0x4

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r;->n:Ljava/lang/String;

    const/4 v0, 0x5

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/r;->o:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;Lv0/r$e;Lv0/r$h;Lv0/r$g;Landroidx/media3/common/b;Lv0/r$i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/r;->a:Ljava/lang/String;

    iput-object p3, p0, Lv0/r;->b:Lv0/r$h;

    iput-object p3, p0, Lv0/r;->c:Lv0/r$h;

    iput-object p4, p0, Lv0/r;->d:Lv0/r$g;

    iput-object p5, p0, Lv0/r;->e:Landroidx/media3/common/b;

    iput-object p2, p0, Lv0/r;->f:Lv0/r$d;

    iput-object p2, p0, Lv0/r;->g:Lv0/r$e;

    iput-object p6, p0, Lv0/r;->h:Lv0/r$i;

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/String;Lv0/r$e;Lv0/r$h;Lv0/r$g;Landroidx/media3/common/b;Lv0/r$i;Lv0/r$a;)V
    .locals 0

    invoke-direct/range {p0 .. p6}, Lv0/r;-><init>(Ljava/lang/String;Lv0/r$e;Lv0/r$h;Lv0/r$g;Landroidx/media3/common/b;Lv0/r$i;)V

    return-void
.end method

.method public static b(Ljava/lang/String;)Lv0/r;
    .locals 1

    new-instance v0, Lv0/r$c;

    invoke-direct {v0}, Lv0/r$c;-><init>()V

    invoke-virtual {v0, p0}, Lv0/r$c;->g(Ljava/lang/String;)Lv0/r$c;

    move-result-object p0

    invoke-virtual {p0}, Lv0/r$c;->a()Lv0/r;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public a()Lv0/r$c;
    .locals 2

    new-instance v0, Lv0/r$c;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lv0/r$c;-><init>(Lv0/r;Lv0/r$a;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lv0/r;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lv0/r;

    iget-object v1, p0, Lv0/r;->a:Ljava/lang/String;

    iget-object v3, p1, Lv0/r;->a:Ljava/lang/String;

    invoke-static {v1, v3}, Ly0/n0;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lv0/r;->f:Lv0/r$d;

    iget-object v3, p1, Lv0/r;->f:Lv0/r$d;

    invoke-virtual {v1, v3}, Lv0/r$d;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lv0/r;->b:Lv0/r$h;

    iget-object v3, p1, Lv0/r;->b:Lv0/r$h;

    invoke-static {v1, v3}, Ly0/n0;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lv0/r;->d:Lv0/r$g;

    iget-object v3, p1, Lv0/r;->d:Lv0/r$g;

    invoke-static {v1, v3}, Ly0/n0;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lv0/r;->e:Landroidx/media3/common/b;

    iget-object v3, p1, Lv0/r;->e:Landroidx/media3/common/b;

    invoke-static {v1, v3}, Ly0/n0;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lv0/r;->h:Lv0/r$i;

    iget-object p1, p1, Lv0/r;->h:Lv0/r$i;

    invoke-static {v1, p1}, Ly0/n0;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    move v0, v2

    :goto_0
    return v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    iget-object v0, p0, Lv0/r;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lv0/r;->b:Lv0/r$h;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lv0/r$h;->hashCode()I

    move-result v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lv0/r;->d:Lv0/r$g;

    invoke-virtual {v1}, Lv0/r$g;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lv0/r;->f:Lv0/r$d;

    invoke-virtual {v1}, Lv0/r$d;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lv0/r;->e:Landroidx/media3/common/b;

    invoke-virtual {v1}, Landroidx/media3/common/b;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lv0/r;->h:Lv0/r$i;

    invoke-virtual {v1}, Lv0/r$i;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method
