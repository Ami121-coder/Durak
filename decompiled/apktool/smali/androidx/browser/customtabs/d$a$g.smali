.class Landroidx/browser/customtabs/d$a$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/browser/customtabs/d$a;->B(IILandroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:I

.field final synthetic c:I

.field final synthetic d:Landroid/os/Bundle;

.field final synthetic e:Landroidx/browser/customtabs/d$a;


# direct methods
.method constructor <init>(Landroidx/browser/customtabs/d$a;IILandroid/os/Bundle;)V
    .locals 0

    iput-object p1, p0, Landroidx/browser/customtabs/d$a$g;->e:Landroidx/browser/customtabs/d$a;

    iput p2, p0, Landroidx/browser/customtabs/d$a$g;->b:I

    iput p3, p0, Landroidx/browser/customtabs/d$a$g;->c:I

    iput-object p4, p0, Landroidx/browser/customtabs/d$a$g;->d:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    iget-object v0, p0, Landroidx/browser/customtabs/d$a$g;->e:Landroidx/browser/customtabs/d$a;

    iget-object v0, v0, Landroidx/browser/customtabs/d$a;->c:Landroidx/browser/customtabs/c;

    iget v1, p0, Landroidx/browser/customtabs/d$a$g;->b:I

    iget v2, p0, Landroidx/browser/customtabs/d$a$g;->c:I

    iget-object v3, p0, Landroidx/browser/customtabs/d$a$g;->d:Landroid/os/Bundle;

    invoke-virtual {v0, v1, v2, v3}, Landroidx/browser/customtabs/c;->onActivityResized(IILandroid/os/Bundle;)V

    return-void
.end method
