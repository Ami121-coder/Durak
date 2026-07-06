.class public final Lv0/l;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lv0/l$b;
    }
.end annotation


# static fields
.field public static final e:Lv0/l;

.field private static final f:Ljava/lang/String;

.field private static final g:Ljava/lang/String;

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/lang/String;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lv0/l$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lv0/l$b;-><init>(I)V

    invoke-virtual {v0}, Lv0/l$b;->e()Lv0/l;

    move-result-object v0

    sput-object v0, Lv0/l;->e:Lv0/l;

    invoke-static {v1}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/l;->f:Ljava/lang/String;

    const/4 v0, 0x1

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/l;->g:Ljava/lang/String;

    const/4 v0, 0x2

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/l;->h:Ljava/lang/String;

    const/4 v0, 0x3

    invoke-static {v0}, Ly0/n0;->t0(I)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lv0/l;->i:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Lv0/l$b;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lv0/l$b;->a(Lv0/l$b;)I

    move-result v0

    iput v0, p0, Lv0/l;->a:I

    invoke-static {p1}, Lv0/l$b;->b(Lv0/l$b;)I

    move-result v0

    iput v0, p0, Lv0/l;->b:I

    invoke-static {p1}, Lv0/l$b;->c(Lv0/l$b;)I

    move-result v0

    iput v0, p0, Lv0/l;->c:I

    invoke-static {p1}, Lv0/l$b;->d(Lv0/l$b;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lv0/l;->d:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Lv0/l$b;Lv0/l$a;)V
    .locals 0

    invoke-direct {p0, p1}, Lv0/l;-><init>(Lv0/l$b;)V

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lv0/l;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lv0/l;

    iget v1, p0, Lv0/l;->a:I

    iget v3, p1, Lv0/l;->a:I

    if-ne v1, v3, :cond_2

    iget v1, p0, Lv0/l;->b:I

    iget v3, p1, Lv0/l;->b:I

    if-ne v1, v3, :cond_2

    iget v1, p0, Lv0/l;->c:I

    iget v3, p1, Lv0/l;->c:I

    if-ne v1, v3, :cond_2

    iget-object v1, p0, Lv0/l;->d:Ljava/lang/String;

    iget-object p1, p1, Lv0/l;->d:Ljava/lang/String;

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
    const/16 v0, 0x20f

    iget v1, p0, Lv0/l;->a:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lv0/l;->b:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lv0/l;->c:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lv0/l;->d:Ljava/lang/String;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method
