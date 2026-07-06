.class public abstract Landroidx/lifecycle/i0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Landroidx/lifecycle/k0;)Lu0/a;
    .locals 1

    .prologue
    const-string v0, "owner"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p0, Landroidx/lifecycle/g;

    if-eqz v0, :cond_0

    check-cast p0, Landroidx/lifecycle/g;

    invoke-interface {p0}, Landroidx/lifecycle/g;->getDefaultViewModelCreationExtras()Lu0/a;

    move-result-object p0

    goto :goto_0

    :cond_0
    sget-object p0, Lu0/a$a;->b:Lu0/a$a;

    :goto_0
    return-object p0
.end method
