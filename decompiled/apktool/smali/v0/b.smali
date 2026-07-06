.class public final Lv0/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv0/b$d;,
        Lv0/b$e;,
        Lv0/b$c;,
        Lv0/b$b;
    }
.end annotation


# static fields
.field public static final g:Lv0/b;

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/lang/String;

.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;

.field private static final l:Ljava/lang/String;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field private f:Lv0/b$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lv0/b$e;

    invoke-direct {v0}, Lv0/b$e;-><init>()V

    invoke-virtual {v0}, Lv0/b$e;->a()Lv0/b;

    move-result-object v0

    sput-object v0, Lv0/b;->g:Lv0/b;

    const/4 v0, 0x0

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/b;->h:Ljava/lang/String;

    const/4 v0, 0x1

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/b;->i:Ljava/lang/String;

    const/4 v0, 0x2

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/b;->j:Ljava/lang/String;

    const/4 v0, 0x3

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/b;->k:Ljava/lang/String;

    const/4 v0, 0x4

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/b;->l:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(IIIII)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lv0/b;->a:I

    iput p2, p0, Lv0/b;->b:I

    iput p3, p0, Lv0/b;->c:I

    iput p4, p0, Lv0/b;->d:I

    iput p5, p0, Lv0/b;->e:I

    return-void
.end method

.method synthetic constructor <init>(IIIIILv0/b$a;)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Lv0/b;-><init>(IIIII)V

    return-void
.end method


# virtual methods
.method public a()Lv0/b$d;
    .locals 2

    .prologue
    iget-object v0, p0, Lv0/b;->f:Lv0/b$d;

    if-nez v0, :cond_0

    new-instance v0, Lv0/b$d;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lv0/b$d;-><init>(Lv0/b;Lv0/b$a;)V

    iput-object v0, p0, Lv0/b;->f:Lv0/b$d;

    :cond_0
    iget-object v0, p0, Lv0/b;->f:Lv0/b$d;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    const-class v3, Lv0/b;

    if-eq v3, v2, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, Lv0/b;

    iget v2, p0, Lv0/b;->a:I

    iget v3, p1, Lv0/b;->a:I

    if-ne v2, v3, :cond_2

    iget v2, p0, Lv0/b;->b:I

    iget v3, p1, Lv0/b;->b:I

    if-ne v2, v3, :cond_2

    iget v2, p0, Lv0/b;->c:I

    iget v3, p1, Lv0/b;->c:I

    if-ne v2, v3, :cond_2

    iget v2, p0, Lv0/b;->d:I

    iget v3, p1, Lv0/b;->d:I

    if-ne v2, v3, :cond_2

    iget v2, p0, Lv0/b;->e:I

    iget p1, p1, Lv0/b;->e:I

    if-ne v2, p1, :cond_2

    goto :goto_0

    :cond_2
    move v0, v1

    :goto_0
    return v0

    :cond_3
    :goto_1
    return v1
.end method

.method public hashCode()I
    .locals 2

    const/16 v0, 0x20f

    iget v1, p0, Lv0/b;->a:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lv0/b;->b:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lv0/b;->c:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lv0/b;->d:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lv0/b;->e:I

    add-int/2addr v0, v1

    return v0
.end method
