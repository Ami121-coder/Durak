.class Landroidx/fragment/app/c0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/g;
.implements Li3/d;
.implements Landroidx/lifecycle/k0;


# instance fields
.field private final b:Landroidx/fragment/app/Fragment;

.field private final c:Landroidx/lifecycle/j0;

.field private d:Landroidx/lifecycle/p;

.field private e:Li3/c;


# direct methods
.method constructor <init>(Landroidx/fragment/app/Fragment;Landroidx/lifecycle/j0;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Landroidx/fragment/app/c0;->d:Landroidx/lifecycle/p;

    iput-object v0, p0, Landroidx/fragment/app/c0;->e:Li3/c;

    iput-object p1, p0, Landroidx/fragment/app/c0;->b:Landroidx/fragment/app/Fragment;

    iput-object p2, p0, Landroidx/fragment/app/c0;->c:Landroidx/lifecycle/j0;

    return-void
.end method


# virtual methods
.method a(Landroidx/lifecycle/Lifecycle$Event;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/c0;->d:Landroidx/lifecycle/p;

    invoke-virtual {v0, p1}, Landroidx/lifecycle/p;->e(Landroidx/lifecycle/Lifecycle$Event;)V

    return-void
.end method

.method b()V
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/fragment/app/c0;->d:Landroidx/lifecycle/p;

    if-nez v0, :cond_0

    new-instance v0, Landroidx/lifecycle/p;

    invoke-direct {v0, p0}, Landroidx/lifecycle/p;-><init>(Landroidx/lifecycle/n;)V

    iput-object v0, p0, Landroidx/fragment/app/c0;->d:Landroidx/lifecycle/p;

    invoke-static {p0}, Li3/c;->a(Li3/d;)Li3/c;

    move-result-object v0

    iput-object v0, p0, Landroidx/fragment/app/c0;->e:Li3/c;

    invoke-virtual {v0}, Li3/c;->c()V

    :cond_0
    return-void
.end method

.method c()Z
    .locals 1

    .prologue
    iget-object v0, p0, Landroidx/fragment/app/c0;->d:Landroidx/lifecycle/p;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method d(Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/c0;->e:Li3/c;

    invoke-virtual {v0, p1}, Li3/c;->d(Landroid/os/Bundle;)V

    return-void
.end method

.method e(Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/c0;->e:Li3/c;

    invoke-virtual {v0, p1}, Li3/c;->e(Landroid/os/Bundle;)V

    return-void
.end method

.method f(Landroidx/lifecycle/Lifecycle$State;)V
    .locals 1

    iget-object v0, p0, Landroidx/fragment/app/c0;->d:Landroidx/lifecycle/p;

    invoke-virtual {v0, p1}, Landroidx/lifecycle/p;->j(Landroidx/lifecycle/Lifecycle$State;)V

    return-void
.end method

.method public getDefaultViewModelCreationExtras()Lu0/a;
    .locals 3

    .prologue
    iget-object v0, p0, Landroidx/fragment/app/c0;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->requireContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    if-eqz v1, :cond_1

    instance-of v1, v0, Landroid/app/Application;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/app/Application;

    goto :goto_1

    :cond_0
    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_1
    new-instance v1, Lu0/d;

    invoke-direct {v1}, Lu0/d;-><init>()V

    if-eqz v0, :cond_2

    sget-object v2, Landroidx/lifecycle/g0$a;->g:Lu0/a$b;

    invoke-virtual {v1, v2, v0}, Lu0/d;->c(Lu0/a$b;Ljava/lang/Object;)V

    :cond_2
    sget-object v0, Landroidx/lifecycle/SavedStateHandleSupport;->a:Lu0/a$b;

    iget-object v2, p0, Landroidx/fragment/app/c0;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v1, v0, v2}, Lu0/d;->c(Lu0/a$b;Ljava/lang/Object;)V

    sget-object v0, Landroidx/lifecycle/SavedStateHandleSupport;->b:Lu0/a$b;

    invoke-virtual {v1, v0, p0}, Lu0/d;->c(Lu0/a$b;Ljava/lang/Object;)V

    iget-object v0, p0, Landroidx/fragment/app/c0;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v0}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_3

    sget-object v0, Landroidx/lifecycle/SavedStateHandleSupport;->c:Lu0/a$b;

    iget-object v2, p0, Landroidx/fragment/app/c0;->b:Landroidx/fragment/app/Fragment;

    invoke-virtual {v2}, Landroidx/fragment/app/Fragment;->getArguments()Landroid/os/Bundle;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Lu0/d;->c(Lu0/a$b;Ljava/lang/Object;)V

    :cond_3
    return-object v1
.end method

.method public getLifecycle()Landroidx/lifecycle/Lifecycle;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/c0;->b()V

    iget-object v0, p0, Landroidx/fragment/app/c0;->d:Landroidx/lifecycle/p;

    return-object v0
.end method

.method public getSavedStateRegistry()Landroidx/savedstate/a;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/c0;->b()V

    iget-object v0, p0, Landroidx/fragment/app/c0;->e:Li3/c;

    invoke-virtual {v0}, Li3/c;->b()Landroidx/savedstate/a;

    move-result-object v0

    return-object v0
.end method

.method public getViewModelStore()Landroidx/lifecycle/j0;
    .locals 1

    invoke-virtual {p0}, Landroidx/fragment/app/c0;->b()V

    iget-object v0, p0, Landroidx/fragment/app/c0;->c:Landroidx/lifecycle/j0;

    return-object v0
.end method
