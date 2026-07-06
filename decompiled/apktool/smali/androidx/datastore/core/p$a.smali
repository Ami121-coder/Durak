.class public final Landroidx/datastore/core/p$a;
.super Landroidx/datastore/core/p;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/datastore/core/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Ll7/p;

.field private final b:Lkotlinx/coroutines/x;

.field private final c:Landroidx/datastore/core/t;

.field private final d:Lkotlin/coroutines/d;


# direct methods
.method public constructor <init>(Ll7/p;Lkotlinx/coroutines/x;Landroidx/datastore/core/t;Lkotlin/coroutines/d;)V
    .locals 1

    const-string v0, "transform"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "ack"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callerContext"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Landroidx/datastore/core/p;-><init>(Lkotlin/jvm/internal/i;)V

    iput-object p1, p0, Landroidx/datastore/core/p$a;->a:Ll7/p;

    iput-object p2, p0, Landroidx/datastore/core/p$a;->b:Lkotlinx/coroutines/x;

    iput-object p3, p0, Landroidx/datastore/core/p$a;->c:Landroidx/datastore/core/t;

    iput-object p4, p0, Landroidx/datastore/core/p$a;->d:Lkotlin/coroutines/d;

    return-void
.end method


# virtual methods
.method public final a()Lkotlinx/coroutines/x;
    .locals 1

    iget-object v0, p0, Landroidx/datastore/core/p$a;->b:Lkotlinx/coroutines/x;

    return-object v0
.end method

.method public final b()Lkotlin/coroutines/d;
    .locals 1

    iget-object v0, p0, Landroidx/datastore/core/p$a;->d:Lkotlin/coroutines/d;

    return-object v0
.end method

.method public c()Landroidx/datastore/core/t;
    .locals 1

    iget-object v0, p0, Landroidx/datastore/core/p$a;->c:Landroidx/datastore/core/t;

    return-object v0
.end method

.method public final d()Ll7/p;
    .locals 1

    iget-object v0, p0, Landroidx/datastore/core/p$a;->a:Ll7/p;

    return-object v0
.end method
