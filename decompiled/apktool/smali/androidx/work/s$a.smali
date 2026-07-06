.class public abstract Landroidx/work/s$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/work/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
.end annotation


# instance fields
.field a:Z

.field b:Ljava/util/UUID;

.field c:Lz3/p;

.field d:Ljava/util/Set;

.field e:Ljava/lang/Class;


# direct methods
.method constructor <init>(Ljava/lang/Class;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroidx/work/s$a;->a:Z

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Landroidx/work/s$a;->d:Ljava/util/Set;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    iput-object v0, p0, Landroidx/work/s$a;->b:Ljava/util/UUID;

    iput-object p1, p0, Landroidx/work/s$a;->e:Ljava/lang/Class;

    new-instance v0, Lz3/p;

    iget-object v1, p0, Landroidx/work/s$a;->b:Ljava/util/UUID;

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lz3/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v0, p0, Landroidx/work/s$a;->c:Lz3/p;

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroidx/work/s$a;->a(Ljava/lang/String;)Landroidx/work/s$a;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Landroidx/work/s$a;
    .locals 1

    iget-object v0, p0, Landroidx/work/s$a;->d:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Landroidx/work/s$a;->d()Landroidx/work/s$a;

    move-result-object p1

    return-object p1
.end method

.method public final b()Landroidx/work/s;
    .locals 4

    .prologue
    invoke-virtual {p0}, Landroidx/work/s$a;->c()Landroidx/work/s;

    move-result-object v0

    iget-object v1, p0, Landroidx/work/s$a;->c:Lz3/p;

    iget-object v1, v1, Lz3/p;->j:Landroidx/work/b;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x18

    if-lt v2, v3, :cond_0

    invoke-virtual {v1}, Landroidx/work/b;->e()Z

    move-result v2

    if-nez v2, :cond_2

    :cond_0
    invoke-virtual {v1}, Landroidx/work/b;->f()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v1}, Landroidx/work/b;->g()Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v1}, Landroidx/work/b;->h()Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v1, 0x1

    :goto_1
    iget-object v2, p0, Landroidx/work/s$a;->c:Lz3/p;

    iget-boolean v2, v2, Lz3/p;->q:Z

    if-eqz v2, :cond_4

    if-nez v1, :cond_3

    goto :goto_2

    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Expedited jobs only support network and storage constraints"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    :goto_2
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    iput-object v1, p0, Landroidx/work/s$a;->b:Ljava/util/UUID;

    new-instance v1, Lz3/p;

    iget-object v2, p0, Landroidx/work/s$a;->c:Lz3/p;

    invoke-direct {v1, v2}, Lz3/p;-><init>(Lz3/p;)V

    iput-object v1, p0, Landroidx/work/s$a;->c:Lz3/p;

    iget-object v2, p0, Landroidx/work/s$a;->b:Ljava/util/UUID;

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, Lz3/p;->a:Ljava/lang/String;

    return-object v0
.end method

.method abstract c()Landroidx/work/s;
.end method

.method abstract d()Landroidx/work/s$a;
.end method

.method public final e(Landroidx/work/b;)Landroidx/work/s$a;
    .locals 1

    iget-object v0, p0, Landroidx/work/s$a;->c:Lz3/p;

    iput-object p1, v0, Lz3/p;->j:Landroidx/work/b;

    invoke-virtual {p0}, Landroidx/work/s$a;->d()Landroidx/work/s$a;

    move-result-object p1

    return-object p1
.end method

.method public final f(Landroidx/work/d;)Landroidx/work/s$a;
    .locals 1

    iget-object v0, p0, Landroidx/work/s$a;->c:Lz3/p;

    iput-object p1, v0, Lz3/p;->e:Landroidx/work/d;

    invoke-virtual {p0}, Landroidx/work/s$a;->d()Landroidx/work/s$a;

    move-result-object p1

    return-object p1
.end method
