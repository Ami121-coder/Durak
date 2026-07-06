.class final Ly0/s$d;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly0/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "d"
.end annotation


# instance fields
.field final synthetic a:Ly0/s;


# direct methods
.method private constructor <init>(Ly0/s;)V
    .locals 0

    iput-object p1, p0, Ly0/s$d;->a:Ly0/s;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Ly0/s;Ly0/s$a;)V
    .locals 0

    invoke-direct {p0, p1}, Ly0/s$d;-><init>(Ly0/s;)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 2

    .prologue
    invoke-static {p1}, Ly0/s;->b(Landroid/content/Context;)I

    move-result p2

    sget v0, Ly0/n0;->a:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    const/4 v0, 0x5

    if-ne p2, v0, :cond_0

    iget-object p2, p0, Ly0/s$d;->a:Ly0/s;

    invoke-static {p1, p2}, Ly0/s$b;->a(Landroid/content/Context;Ly0/s;)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Ly0/s$d;->a:Ly0/s;

    invoke-static {p1, p2}, Ly0/s;->c(Ly0/s;I)V

    :goto_0
    return-void
.end method
