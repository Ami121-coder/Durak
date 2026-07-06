.class public final Lv0/l$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv0/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:I

.field private b:I

.field private c:I

.field private d:Ljava/lang/String;


# direct methods
.method public constructor <init>(I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lv0/l$b;->a:I

    return-void
.end method

.method static synthetic a(Lv0/l$b;)I
    .locals 0

    iget p0, p0, Lv0/l$b;->a:I

    return p0
.end method

.method static synthetic b(Lv0/l$b;)I
    .locals 0

    iget p0, p0, Lv0/l$b;->b:I

    return p0
.end method

.method static synthetic c(Lv0/l$b;)I
    .locals 0

    iget p0, p0, Lv0/l$b;->c:I

    return p0
.end method

.method static synthetic d(Lv0/l$b;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lv0/l$b;->d:Ljava/lang/String;

    return-object p0
.end method


# virtual methods
.method public e()Lv0/l;
    .locals 2

    .prologue
    iget v0, p0, Lv0/l$b;->b:I

    iget v1, p0, Lv0/l$b;->c:I

    if-gt v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ly0/a;->a(Z)V

    new-instance v0, Lv0/l;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lv0/l;-><init>(Lv0/l$b;Lv0/l$a;)V

    return-object v0
.end method

.method public f(I)Lv0/l$b;
    .locals 0

    iput p1, p0, Lv0/l$b;->c:I

    return-object p0
.end method

.method public g(I)Lv0/l$b;
    .locals 0

    iput p1, p0, Lv0/l$b;->b:I

    return-object p0
.end method
