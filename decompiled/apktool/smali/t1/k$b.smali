.class final Lt1/k$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/hardware/display/DisplayManager$DisplayListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt1/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation


# instance fields
.field private final b:Landroid/hardware/display/DisplayManager;

.field final synthetic c:Lt1/k;


# direct methods
.method public constructor <init>(Lt1/k;Landroid/hardware/display/DisplayManager;)V
    .locals 0

    iput-object p1, p0, Lt1/k$b;->c:Lt1/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lt1/k$b;->b:Landroid/hardware/display/DisplayManager;

    return-void
.end method

.method private a()Landroid/view/Display;
    .locals 2

    iget-object v0, p0, Lt1/k$b;->b:Landroid/hardware/display/DisplayManager;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/hardware/display/DisplayManager;->getDisplay(I)Landroid/view/Display;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public b()V
    .locals 2

    iget-object v0, p0, Lt1/k$b;->b:Landroid/hardware/display/DisplayManager;

    invoke-static {}, Ly0/n0;->z()Landroid/os/Handler;

    move-result-object v1

    invoke-virtual {v0, p0, v1}, Landroid/hardware/display/DisplayManager;->registerDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;Landroid/os/Handler;)V

    iget-object v0, p0, Lt1/k$b;->c:Lt1/k;

    invoke-direct {p0}, Lt1/k$b;->a()Landroid/view/Display;

    move-result-object v1

    invoke-static {v0, v1}, Lt1/k;->a(Lt1/k;Landroid/view/Display;)V

    return-void
.end method

.method public c()V
    .locals 1

    iget-object v0, p0, Lt1/k$b;->b:Landroid/hardware/display/DisplayManager;

    invoke-virtual {v0, p0}, Landroid/hardware/display/DisplayManager;->unregisterDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;)V

    return-void
.end method

.method public onDisplayAdded(I)V
    .locals 0

    return-void
.end method

.method public onDisplayChanged(I)V
    .locals 1

    .prologue
    if-nez p1, :cond_0

    iget-object p1, p0, Lt1/k$b;->c:Lt1/k;

    invoke-direct {p0}, Lt1/k$b;->a()Landroid/view/Display;

    move-result-object v0

    invoke-static {p1, v0}, Lt1/k;->a(Lt1/k;Landroid/view/Display;)V

    :cond_0
    return-void
.end method

.method public onDisplayRemoved(I)V
    .locals 0

    return-void
.end method
