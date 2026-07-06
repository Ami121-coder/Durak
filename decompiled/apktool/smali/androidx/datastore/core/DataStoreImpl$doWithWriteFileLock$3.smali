.class final Landroidx/datastore/core/DataStoreImpl$doWithWriteFileLock$3;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "SourceFile"

# interfaces
.implements Ll7/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/datastore/core/DataStoreImpl;->q(ZLl7/l;Le7/c;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Ll7/l;"
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/d;
    c = ";"
    f = "-"
    l = {
        0x1a0
    }
    m = "%"
.end annotation


# instance fields
.field final synthetic $block:Ll7/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ll7/l;"
        }
    .end annotation
.end field

.field label:I


# direct methods
.method constructor <init>(Ll7/l;Le7/c;)V
    .locals 0

    iput-object p1, p0, Landroidx/datastore/core/DataStoreImpl$doWithWriteFileLock$3;->$block:Ll7/l;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILe7/c;)V

    return-void
.end method


# virtual methods
.method public final create(Le7/c;)Le7/c;
    .locals 2

    new-instance v0, Landroidx/datastore/core/DataStoreImpl$doWithWriteFileLock$3;

    iget-object v1, p0, Landroidx/datastore/core/DataStoreImpl$doWithWriteFileLock$3;->$block:Ll7/l;

    invoke-direct {v0, v1, p1}, Landroidx/datastore/core/DataStoreImpl$doWithWriteFileLock$3;-><init>(Ll7/l;Le7/c;)V

    return-object v0
.end method

.method public final invoke(Le7/c;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0, p1}, Landroidx/datastore/core/DataStoreImpl$doWithWriteFileLock$3;->create(Le7/c;)Le7/c;

    move-result-object p1

    check-cast p1, Landroidx/datastore/core/DataStoreImpl$doWithWriteFileLock$3;

    sget-object v0, Lz6/q;->a:Lz6/q;

    invoke-virtual {p1, v0}, Landroidx/datastore/core/DataStoreImpl$doWithWriteFileLock$3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Le7/c;

    invoke-virtual {p0, p1}, Landroidx/datastore/core/DataStoreImpl$doWithWriteFileLock$3;->invoke(Le7/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->f()Ljava/lang/Object;

    move-result-object v0

    iget v1, p0, Landroidx/datastore/core/DataStoreImpl$doWithWriteFileLock$3;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lkotlin/g;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lkotlin/g;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Landroidx/datastore/core/DataStoreImpl$doWithWriteFileLock$3;->$block:Ll7/l;

    iput v2, p0, Landroidx/datastore/core/DataStoreImpl$doWithWriteFileLock$3;->label:I

    invoke-interface {p1, p0}, Ll7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    return-object p1
.end method
