.class Lc0/g$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc0/g;->d(Landroid/content/Context;Lc0/f;ILjava/util/concurrent/Executor;Lc0/a;)Landroid/graphics/Typeface;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/String;

.field final synthetic b:Landroid/content/Context;

.field final synthetic c:Lc0/f;

.field final synthetic d:I


# direct methods
.method constructor <init>(Ljava/lang/String;Landroid/content/Context;Lc0/f;I)V
    .locals 0

    iput-object p1, p0, Lc0/g$c;->a:Ljava/lang/String;

    iput-object p2, p0, Lc0/g$c;->b:Landroid/content/Context;

    iput-object p3, p0, Lc0/g$c;->c:Lc0/f;

    iput p4, p0, Lc0/g$c;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lc0/g$e;
    .locals 4

    .prologue
    :try_start_0
    iget-object v0, p0, Lc0/g$c;->a:Ljava/lang/String;

    iget-object v1, p0, Lc0/g$c;->b:Landroid/content/Context;

    iget-object v2, p0, Lc0/g$c;->c:Lc0/f;

    iget v3, p0, Lc0/g$c;->d:I

    invoke-static {v0, v1, v2, v3}, Lc0/g;->c(Ljava/lang/String;Landroid/content/Context;Lc0/f;I)Lc0/g$e;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    new-instance v0, Lc0/g$e;

    const/4 v1, -0x3

    invoke-direct {v0, v1}, Lc0/g$e;-><init>(I)V

    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lc0/g$c;->a()Lc0/g$e;

    move-result-object v0

    return-object v0
.end method
