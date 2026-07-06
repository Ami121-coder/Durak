.class Landroidx/browser/customtabs/d$a$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/browser/customtabs/d$a;->K(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Landroid/os/Bundle;

.field final synthetic c:Landroidx/browser/customtabs/d$a;


# direct methods
.method constructor <init>(Landroidx/browser/customtabs/d$a;Landroid/os/Bundle;)V
    .locals 0

    iput-object p1, p0, Landroidx/browser/customtabs/d$a$d;->c:Landroidx/browser/customtabs/d$a;

    iput-object p2, p0, Landroidx/browser/customtabs/d$a$d;->b:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Landroidx/browser/customtabs/d$a$d;->c:Landroidx/browser/customtabs/d$a;

    iget-object v0, v0, Landroidx/browser/customtabs/d$a;->c:Landroidx/browser/customtabs/c;

    iget-object v1, p0, Landroidx/browser/customtabs/d$a$d;->b:Landroid/os/Bundle;

    invoke-virtual {v0, v1}, Landroidx/browser/customtabs/c;->onMessageChannelReady(Landroid/os/Bundle;)V

    return-void
.end method
