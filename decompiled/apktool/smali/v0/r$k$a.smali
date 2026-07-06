.class public final Lv0/r$k$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/r$k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Landroid/net/Uri;

.field private b:Ljava/lang/String;

.field private c:Ljava/lang/String;

.field private d:I

.field private e:I

.field private f:Ljava/lang/String;

.field private g:Ljava/lang/String;


# direct methods
.method private constructor <init>(Lv0/r$k;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, Lv0/r$k;->a:Landroid/net/Uri;

    iput-object v0, p0, Lv0/r$k$a;->a:Landroid/net/Uri;

    iget-object v0, p1, Lv0/r$k;->b:Ljava/lang/String;

    iput-object v0, p0, Lv0/r$k$a;->b:Ljava/lang/String;

    iget-object v0, p1, Lv0/r$k;->c:Ljava/lang/String;

    iput-object v0, p0, Lv0/r$k$a;->c:Ljava/lang/String;

    iget v0, p1, Lv0/r$k;->d:I

    iput v0, p0, Lv0/r$k$a;->d:I

    iget v0, p1, Lv0/r$k;->e:I

    iput v0, p0, Lv0/r$k$a;->e:I

    iget-object v0, p1, Lv0/r$k;->f:Ljava/lang/String;

    iput-object v0, p0, Lv0/r$k$a;->f:Ljava/lang/String;

    iget-object p1, p1, Lv0/r$k;->g:Ljava/lang/String;

    iput-object p1, p0, Lv0/r$k$a;->g:Ljava/lang/String;

    return-void
.end method

.method synthetic constructor <init>(Lv0/r$k;Lv0/r$a;)V
    .locals 0

    invoke-direct {p0, p1}, Lv0/r$k$a;-><init>(Lv0/r$k;)V

    return-void
.end method

.method static synthetic a(Lv0/r$k$a;)Lv0/r$j;
    .locals 0

    invoke-direct {p0}, Lv0/r$k$a;->i()Lv0/r$j;

    move-result-object p0

    return-object p0
.end method

.method static synthetic b(Lv0/r$k$a;)Landroid/net/Uri;
    .locals 0

    iget-object p0, p0, Lv0/r$k$a;->a:Landroid/net/Uri;

    return-object p0
.end method

.method static synthetic c(Lv0/r$k$a;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lv0/r$k$a;->b:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic d(Lv0/r$k$a;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lv0/r$k$a;->c:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic e(Lv0/r$k$a;)I
    .locals 0

    iget p0, p0, Lv0/r$k$a;->d:I

    return p0
.end method

.method static synthetic f(Lv0/r$k$a;)I
    .locals 0

    iget p0, p0, Lv0/r$k$a;->e:I

    return p0
.end method

.method static synthetic g(Lv0/r$k$a;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lv0/r$k$a;->f:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic h(Lv0/r$k$a;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lv0/r$k$a;->g:Ljava/lang/String;

    return-object p0
.end method

.method private i()Lv0/r$j;
    .locals 2

    new-instance v0, Lv0/r$j;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lv0/r$j;-><init>(Lv0/r$k$a;Lv0/r$a;)V

    return-object v0
.end method
