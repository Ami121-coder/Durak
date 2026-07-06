.class Lx3/c$a;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lx3/c;


# direct methods
.method constructor <init>(Lx3/c;)V
    .locals 0

    iput-object p1, p0, Lx3/c$a;->a:Lx3/c;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .prologue
    if-eqz p2, :cond_0

    iget-object v0, p0, Lx3/c$a;->a:Lx3/c;

    invoke-virtual {v0, p1, p2}, Lx3/c;->h(Landroid/content/Context;Landroid/content/Intent;)V

    :cond_0
    return-void
.end method
