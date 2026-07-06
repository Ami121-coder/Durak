.class Landroidx/browser/customtabs/d$a$i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/browser/customtabs/d$a;->c(IIIIILandroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:I

.field final synthetic c:I

.field final synthetic d:I

.field final synthetic e:I

.field final synthetic f:I

.field final synthetic g:Landroid/os/Bundle;

.field final synthetic h:Landroidx/browser/customtabs/d$a;


# direct methods
.method constructor <init>(Landroidx/browser/customtabs/d$a;IIIIILandroid/os/Bundle;)V
    .locals 0

    iput-object p1, p0, Landroidx/browser/customtabs/d$a$i;->h:Landroidx/browser/customtabs/d$a;

    iput p2, p0, Landroidx/browser/customtabs/d$a$i;->b:I

    iput p3, p0, Landroidx/browser/customtabs/d$a$i;->c:I

    iput p4, p0, Landroidx/browser/customtabs/d$a$i;->d:I

    iput p5, p0, Landroidx/browser/customtabs/d$a$i;->e:I

    iput p6, p0, Landroidx/browser/customtabs/d$a$i;->f:I

    iput-object p7, p0, Landroidx/browser/customtabs/d$a$i;->g:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 8

    iget-object v0, p0, Landroidx/browser/customtabs/d$a$i;->h:Landroidx/browser/customtabs/d$a;

    iget-object v1, v0, Landroidx/browser/customtabs/d$a;->c:Landroidx/browser/customtabs/c;

    iget v2, p0, Landroidx/browser/customtabs/d$a$i;->b:I

    iget v3, p0, Landroidx/browser/customtabs/d$a$i;->c:I

    iget v4, p0, Landroidx/browser/customtabs/d$a$i;->d:I

    iget v5, p0, Landroidx/browser/customtabs/d$a$i;->e:I

    iget v6, p0, Landroidx/browser/customtabs/d$a$i;->f:I

    iget-object v7, p0, Landroidx/browser/customtabs/d$a$i;->g:Landroid/os/Bundle;

    invoke-virtual/range {v1 .. v7}, Landroidx/browser/customtabs/c;->onActivityLayout(IIIIILandroid/os/Bundle;)V

    return-void
.end method
