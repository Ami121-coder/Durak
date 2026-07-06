.class public final Lh0/f;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lh0/f$a;,
        Lh0/f$c;,
        Lh0/f$b;
    }
.end annotation


# instance fields
.field private final a:Lh0/f$c;


# direct methods
.method public constructor <init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V
    .locals 2

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x19

    if-lt v0, v1, :cond_0

    new-instance v0, Lh0/f$a;

    invoke-direct {v0, p1, p2, p3}, Lh0/f$a;-><init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V

    iput-object v0, p0, Lh0/f;->a:Lh0/f$c;

    goto :goto_0

    :cond_0
    new-instance v0, Lh0/f$b;

    invoke-direct {v0, p1, p2, p3}, Lh0/f$b;-><init>(Landroid/net/Uri;Landroid/content/ClipDescription;Landroid/net/Uri;)V

    iput-object v0, p0, Lh0/f;->a:Lh0/f$c;

    :goto_0
    return-void
.end method

.method private constructor <init>(Lh0/f$c;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/f;->a:Lh0/f$c;

    return-void
.end method

.method public static f(Ljava/lang/Object;)Lh0/f;
    .locals 3

    .prologue
    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x19

    if-ge v1, v2, :cond_1

    return-object v0

    :cond_1
    new-instance v0, Lh0/f;

    new-instance v1, Lh0/f$a;

    invoke-direct {v1, p0}, Lh0/f$a;-><init>(Ljava/lang/Object;)V

    invoke-direct {v0, v1}, Lh0/f;-><init>(Lh0/f$c;)V

    return-object v0
.end method


# virtual methods
.method public a()Landroid/net/Uri;
    .locals 1

    iget-object v0, p0, Lh0/f;->a:Lh0/f$c;

    invoke-interface {v0}, Lh0/f$c;->b()Landroid/net/Uri;

    move-result-object v0

    return-object v0
.end method

.method public b()Landroid/content/ClipDescription;
    .locals 1

    iget-object v0, p0, Lh0/f;->a:Lh0/f$c;

    invoke-interface {v0}, Lh0/f$c;->getDescription()Landroid/content/ClipDescription;

    move-result-object v0

    return-object v0
.end method

.method public c()Landroid/net/Uri;
    .locals 1

    iget-object v0, p0, Lh0/f;->a:Lh0/f$c;

    invoke-interface {v0}, Lh0/f$c;->d()Landroid/net/Uri;

    move-result-object v0

    return-object v0
.end method

.method public d()V
    .locals 1

    iget-object v0, p0, Lh0/f;->a:Lh0/f$c;

    invoke-interface {v0}, Lh0/f$c;->c()V

    return-void
.end method

.method public e()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lh0/f;->a:Lh0/f$c;

    invoke-interface {v0}, Lh0/f$c;->a()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
