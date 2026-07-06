.class final Landroidx/datastore/core/DataStoreImpl$incrementCollector$2$1$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlinx/coroutines/flow/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/datastore/core/DataStoreImpl$incrementCollector$2$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation


# instance fields
.field final synthetic b:Landroidx/datastore/core/DataStoreImpl;


# direct methods
.method constructor <init>(Landroidx/datastore/core/DataStoreImpl;)V
    .locals 0

    iput-object p1, p0, Landroidx/datastore/core/DataStoreImpl$incrementCollector$2$1$a;->b:Landroidx/datastore/core/DataStoreImpl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final c(Lz6/q;Le7/c;)Ljava/lang/Object;
    .locals 1

    .prologue
    iget-object p1, p0, Landroidx/datastore/core/DataStoreImpl$incrementCollector$2$1$a;->b:Landroidx/datastore/core/DataStoreImpl;

    invoke-static {p1}, Landroidx/datastore/core/DataStoreImpl;->d(Landroidx/datastore/core/DataStoreImpl;)Landroidx/datastore/core/i;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/datastore/core/i;->a()Landroidx/datastore/core/t;

    move-result-object p1

    instance-of p1, p1, Landroidx/datastore/core/k;

    if-nez p1, :cond_1

    iget-object p1, p0, Landroidx/datastore/core/DataStoreImpl$incrementCollector$2$1$a;->b:Landroidx/datastore/core/DataStoreImpl;

    const/4 v0, 0x1

    invoke-static {p1, v0, p2}, Landroidx/datastore/core/DataStoreImpl;->l(Landroidx/datastore/core/DataStoreImpl;ZLe7/c;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->f()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lz6/q;->a:Lz6/q;

    return-object p1

    :cond_1
    sget-object p1, Lz6/q;->a:Lz6/q;

    return-object p1
.end method

.method public bridge synthetic emit(Ljava/lang/Object;Le7/c;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lz6/q;

    invoke-virtual {p0, p1, p2}, Landroidx/datastore/core/DataStoreImpl$incrementCollector$2$1$a;->c(Lz6/q;Le7/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
