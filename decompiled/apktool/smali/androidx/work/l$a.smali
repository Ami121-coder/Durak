.class public final Landroidx/work/l$a;
.super Landroidx/work/s$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/work/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 1

    invoke-direct {p0, p1}, Landroidx/work/s$a;-><init>(Ljava/lang/Class;)V

    iget-object p1, p0, Landroidx/work/s$a;->c:Lz3/p;

    const-class v0, Landroidx/work/OverwritingInputMerger;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lz3/p;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method bridge synthetic c()Landroidx/work/s;
    .locals 1

    invoke-virtual {p0}, Landroidx/work/l$a;->g()Landroidx/work/l;

    move-result-object v0

    return-object v0
.end method

.method bridge synthetic d()Landroidx/work/s$a;
    .locals 1

    invoke-virtual {p0}, Landroidx/work/l$a;->h()Landroidx/work/l$a;

    move-result-object v0

    return-object v0
.end method

.method g()Landroidx/work/l;
    .locals 2

    .prologue
    iget-boolean v0, p0, Landroidx/work/s$a;->a:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroidx/work/s$a;->c:Lz3/p;

    iget-object v0, v0, Lz3/p;->j:Landroidx/work/b;

    invoke-virtual {v0}, Landroidx/work/b;->h()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Cannot set backoff criteria on an idle mode job"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    new-instance v0, Landroidx/work/l;

    invoke-direct {v0, p0}, Landroidx/work/l;-><init>(Landroidx/work/l$a;)V

    return-object v0
.end method

.method h()Landroidx/work/l$a;
    .locals 0

    return-object p0
.end method
