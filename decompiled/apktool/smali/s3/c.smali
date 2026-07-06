.class public Ls3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/work/m;


# instance fields
.field private final c:Landroidx/lifecycle/s;

.field private final d:Landroidx/work/impl/utils/futures/a;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/lifecycle/s;

    invoke-direct {v0}, Landroidx/lifecycle/s;-><init>()V

    iput-object v0, p0, Ls3/c;->c:Landroidx/lifecycle/s;

    invoke-static {}, Landroidx/work/impl/utils/futures/a;->s()Landroidx/work/impl/utils/futures/a;

    move-result-object v0

    iput-object v0, p0, Ls3/c;->d:Landroidx/work/impl/utils/futures/a;

    sget-object v0, Landroidx/work/m;->b:Landroidx/work/m$b$b;

    invoke-virtual {p0, v0}, Ls3/c;->a(Landroidx/work/m$b;)V

    return-void
.end method


# virtual methods
.method public a(Landroidx/work/m$b;)V
    .locals 1

    .prologue
    iget-object v0, p0, Ls3/c;->c:Landroidx/lifecycle/s;

    invoke-virtual {v0, p1}, Landroidx/lifecycle/s;->l(Ljava/lang/Object;)V

    instance-of v0, p1, Landroidx/work/m$b$c;

    if-eqz v0, :cond_0

    iget-object v0, p0, Ls3/c;->d:Landroidx/work/impl/utils/futures/a;

    check-cast p1, Landroidx/work/m$b$c;

    invoke-virtual {v0, p1}, Landroidx/work/impl/utils/futures/a;->o(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    instance-of v0, p1, Landroidx/work/m$b$a;

    if-eqz v0, :cond_1

    check-cast p1, Landroidx/work/m$b$a;

    iget-object v0, p0, Ls3/c;->d:Landroidx/work/impl/utils/futures/a;

    invoke-virtual {p1}, Landroidx/work/m$b$a;->a()Ljava/lang/Throwable;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/work/impl/utils/futures/a;->p(Ljava/lang/Throwable;)Z

    :cond_1
    :goto_0
    return-void
.end method
