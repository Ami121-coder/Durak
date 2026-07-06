.class public abstract La4/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private final b:Ls3/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ls3/c;

    invoke-direct {v0}, Ls3/c;-><init>()V

    iput-object v0, p0, La4/a;->b:Ls3/c;

    return-void
.end method

.method public static b(Ljava/util/UUID;Ls3/j;)La4/a;
    .locals 1

    new-instance v0, La4/a$a;

    invoke-direct {v0, p1, p0}, La4/a$a;-><init>(Ls3/j;Ljava/util/UUID;)V

    return-object v0
.end method

.method public static c(Ljava/lang/String;Ls3/j;Z)La4/a;
    .locals 1

    new-instance v0, La4/a$c;

    invoke-direct {v0, p1, p0, p2}, La4/a$c;-><init>(Ls3/j;Ljava/lang/String;Z)V

    return-object v0
.end method

.method public static d(Ljava/lang/String;Ls3/j;)La4/a;
    .locals 1

    new-instance v0, La4/a$b;

    invoke-direct {v0, p1, p0}, La4/a$b;-><init>(Ls3/j;Ljava/lang/String;)V

    return-object v0
.end method

.method private f(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V
    .locals 4

    .prologue
    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->B()Lz3/q;

    move-result-object v0

    invoke-virtual {p1}, Landroidx/work/impl/WorkDatabase;->t()Lz3/b;

    move-result-object p1

    new-instance v1, Ljava/util/LinkedList;

    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    invoke-virtual {v1, p2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    :goto_0
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_1

    invoke-virtual {v1}, Ljava/util/LinkedList;->remove()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    invoke-interface {v0, p2}, Lz3/q;->f(Ljava/lang/String;)Landroidx/work/WorkInfo$State;

    move-result-object v2

    sget-object v3, Landroidx/work/WorkInfo$State;->d:Landroidx/work/WorkInfo$State;

    if-eq v2, v3, :cond_0

    sget-object v3, Landroidx/work/WorkInfo$State;->e:Landroidx/work/WorkInfo$State;

    if-eq v2, v3, :cond_0

    sget-object v2, Landroidx/work/WorkInfo$State;->g:Landroidx/work/WorkInfo$State;

    filled-new-array {p2}, [Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v2, v3}, Lz3/q;->b(Landroidx/work/WorkInfo$State;[Ljava/lang/String;)I

    :cond_0
    invoke-interface {p1, p2}, Lz3/b;->a(Ljava/lang/String;)Ljava/util/List;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/util/LinkedList;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_1
    return-void
.end method


# virtual methods
.method a(Ls3/j;Ljava/lang/String;)V
    .locals 1

    .prologue
    invoke-virtual {p1}, Ls3/j;->o()Landroidx/work/impl/WorkDatabase;

    move-result-object v0

    invoke-direct {p0, v0, p2}, La4/a;->f(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V

    invoke-virtual {p1}, Ls3/j;->m()Ls3/d;

    move-result-object v0

    invoke-virtual {v0, p2}, Ls3/d;->l(Ljava/lang/String;)Z

    invoke-virtual {p1}, Ls3/j;->n()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ls3/e;

    invoke-interface {v0, p2}, Ls3/e;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public e()Landroidx/work/m;
    .locals 1

    iget-object v0, p0, La4/a;->b:Ls3/c;

    return-object v0
.end method

.method g(Ls3/j;)V
    .locals 2

    invoke-virtual {p1}, Ls3/j;->i()Landroidx/work/a;

    move-result-object v0

    invoke-virtual {p1}, Ls3/j;->o()Landroidx/work/impl/WorkDatabase;

    move-result-object v1

    invoke-virtual {p1}, Ls3/j;->n()Ljava/util/List;

    move-result-object p1

    invoke-static {v0, v1, p1}, Ls3/f;->b(Landroidx/work/a;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    return-void
.end method

.method abstract h()V
.end method

.method public run()V
    .locals 3

    .prologue
    :try_start_0
    invoke-virtual {p0}, La4/a;->h()V

    iget-object v0, p0, La4/a;->b:Ls3/c;

    sget-object v1, Landroidx/work/m;->a:Landroidx/work/m$b$c;

    invoke-virtual {v0, v1}, Ls3/c;->a(Landroidx/work/m$b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    iget-object v1, p0, La4/a;->b:Ls3/c;

    new-instance v2, Landroidx/work/m$b$a;

    invoke-direct {v2, v0}, Landroidx/work/m$b$a;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v1, v2}, Ls3/c;->a(Landroidx/work/m$b;)V

    :goto_0
    return-void
.end method
