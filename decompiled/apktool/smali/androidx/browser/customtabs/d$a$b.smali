.class Landroidx/browser/customtabs/d$a$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/browser/customtabs/d$a;->I(ILandroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:I

.field final synthetic c:Landroid/os/Bundle;

.field final synthetic d:Landroidx/browser/customtabs/d$a;


# direct methods
.method constructor <init>(Landroidx/browser/customtabs/d$a;ILandroid/os/Bundle;)V
    .locals 0

    iput-object p1, p0, Landroidx/browser/customtabs/d$a$b;->d:Landroidx/browser/customtabs/d$a;

    iput p2, p0, Landroidx/browser/customtabs/d$a$b;->b:I

    iput-object p3, p0, Landroidx/browser/customtabs/d$a$b;->c:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Landroidx/browser/customtabs/d$a$b;->d:Landroidx/browser/customtabs/d$a;

    iget-object v0, v0, Landroidx/browser/customtabs/d$a;->c:Landroidx/browser/customtabs/c;

    iget v1, p0, Landroidx/browser/customtabs/d$a$b;->b:I

    iget-object v2, p0, Landroidx/browser/customtabs/d$a$b;->c:Landroid/os/Bundle;

    invoke-virtual {v0, v1, v2}, Landroidx/browser/customtabs/c;->onNavigationEvent(ILandroid/os/Bundle;)V

    return-void
.end method
