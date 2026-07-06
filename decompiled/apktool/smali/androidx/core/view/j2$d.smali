.class Landroidx/core/view/j2$d;
.super Landroidx/core/view/j2$e;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/j2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "d"
.end annotation


# instance fields
.field final a:Landroidx/core/view/j2;

.field final b:Landroid/view/WindowInsetsController;

.field final c:Landroidx/core/view/m0;

.field private final d:Landroidx/collection/h;

.field protected e:Landroid/view/Window;


# direct methods
.method constructor <init>(Landroid/view/Window;Landroidx/core/view/j2;Landroidx/core/view/m0;)V
    .locals 1

    invoke-static {p1}, Landroidx/core/view/k2;->a(Landroid/view/Window;)Landroid/view/WindowInsetsController;

    move-result-object v0

    invoke-direct {p0, v0, p2, p3}, Landroidx/core/view/j2$d;-><init>(Landroid/view/WindowInsetsController;Landroidx/core/view/j2;Landroidx/core/view/m0;)V

    iput-object p1, p0, Landroidx/core/view/j2$d;->e:Landroid/view/Window;

    return-void
.end method

.method constructor <init>(Landroid/view/WindowInsetsController;Landroidx/core/view/j2;Landroidx/core/view/m0;)V
    .locals 1

    invoke-direct {p0}, Landroidx/core/view/j2$e;-><init>()V

    new-instance v0, Landroidx/collection/h;

    invoke-direct {v0}, Landroidx/collection/h;-><init>()V

    iput-object v0, p0, Landroidx/core/view/j2$d;->d:Landroidx/collection/h;

    iput-object p1, p0, Landroidx/core/view/j2$d;->b:Landroid/view/WindowInsetsController;

    iput-object p2, p0, Landroidx/core/view/j2$d;->a:Landroidx/core/view/j2;

    iput-object p3, p0, Landroidx/core/view/j2$d;->c:Landroidx/core/view/m0;

    return-void
.end method


# virtual methods
.method a(I)V
    .locals 1

    .prologue
    and-int/lit8 v0, p1, 0x8

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroidx/core/view/j2$d;->c:Landroidx/core/view/m0;

    invoke-virtual {v0}, Landroidx/core/view/m0;->a()V

    :cond_0
    iget-object v0, p0, Landroidx/core/view/j2$d;->b:Landroid/view/WindowInsetsController;

    and-int/lit8 p1, p1, -0x9

    invoke-static {v0, p1}, Landroidx/core/view/r0;->a(Landroid/view/WindowInsetsController;I)V

    return-void
.end method

.method b(I)V
    .locals 1

    iget-object v0, p0, Landroidx/core/view/j2$d;->b:Landroid/view/WindowInsetsController;

    invoke-static {v0, p1}, Landroidx/core/view/l2;->a(Landroid/view/WindowInsetsController;I)V

    return-void
.end method
