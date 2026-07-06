.class public final Landroidx/datastore/core/SimpleActor;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lkotlinx/coroutines/n0;

.field private final b:Ll7/p;

.field private final c:Lkotlinx/coroutines/channels/d;

.field private final d:Landroidx/datastore/core/b;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/n0;Ll7/l;Ll7/p;Ll7/p;)V
    .locals 2

    .prologue
    const-string v0, "scope"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onComplete"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onUndeliveredElement"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "consumeMessage"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/datastore/core/SimpleActor;->a:Lkotlinx/coroutines/n0;

    iput-object p4, p0, Landroidx/datastore/core/SimpleActor;->b:Ll7/p;

    const/4 p4, 0x0

    const/4 v0, 0x6

    const v1, 0x7fffffff

    invoke-static {v1, p4, p4, v0, p4}, Lkotlinx/coroutines/channels/g;->b(ILkotlinx/coroutines/channels/BufferOverflow;Ll7/l;ILjava/lang/Object;)Lkotlinx/coroutines/channels/d;

    move-result-object p4

    iput-object p4, p0, Landroidx/datastore/core/SimpleActor;->c:Lkotlinx/coroutines/channels/d;

    new-instance p4, Landroidx/datastore/core/b;

    const/4 v0, 0x0

    invoke-direct {p4, v0}, Landroidx/datastore/core/b;-><init>(I)V

    iput-object p4, p0, Landroidx/datastore/core/SimpleActor;->d:Landroidx/datastore/core/b;

    invoke-interface {p1}, Lkotlinx/coroutines/n0;->getCoroutineContext()Lkotlin/coroutines/d;

    move-result-object p1

    sget-object p4, Lkotlinx/coroutines/w1;->Q6:Lkotlinx/coroutines/w1$b;

    invoke-interface {p1, p4}, Lkotlin/coroutines/d;->get(Lkotlin/coroutines/d$c;)Lkotlin/coroutines/d$b;

    move-result-object p1

    check-cast p1, Lkotlinx/coroutines/w1;

    if-eqz p1, :cond_0

    new-instance p4, Landroidx/datastore/core/SimpleActor$1;

    invoke-direct {p4, p2, p0, p3}, Landroidx/datastore/core/SimpleActor$1;-><init>(Ll7/l;Landroidx/datastore/core/SimpleActor;Ll7/p;)V

    invoke-interface {p1, p4}, Lkotlinx/coroutines/w1;->j(Ll7/l;)Lkotlinx/coroutines/c1;

    :cond_0
    return-void
.end method

.method public static final synthetic a(Landroidx/datastore/core/SimpleActor;)Ll7/p;
    .locals 0

    iget-object p0, p0, Landroidx/datastore/core/SimpleActor;->b:Ll7/p;

    return-object p0
.end method

.method public static final synthetic b(Landroidx/datastore/core/SimpleActor;)Lkotlinx/coroutines/channels/d;
    .locals 0

    iget-object p0, p0, Landroidx/datastore/core/SimpleActor;->c:Lkotlinx/coroutines/channels/d;

    return-object p0
.end method

.method public static final synthetic c(Landroidx/datastore/core/SimpleActor;)Landroidx/datastore/core/b;
    .locals 0

    iget-object p0, p0, Landroidx/datastore/core/SimpleActor;->d:Landroidx/datastore/core/b;

    return-object p0
.end method

.method public static final synthetic d(Landroidx/datastore/core/SimpleActor;)Lkotlinx/coroutines/n0;
    .locals 0

    iget-object p0, p0, Landroidx/datastore/core/SimpleActor;->a:Lkotlinx/coroutines/n0;

    return-object p0
.end method


# virtual methods
.method public final e(Ljava/lang/Object;)V
    .locals 6

    .prologue
    iget-object v0, p0, Landroidx/datastore/core/SimpleActor;->c:Lkotlinx/coroutines/channels/d;

    invoke-interface {v0, p1}, Lkotlinx/coroutines/channels/r;->o(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Lkotlinx/coroutines/channels/h$a;

    if-eqz v0, :cond_1

    invoke-static {p1}, Lkotlinx/coroutines/channels/h;->e(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    if-nez p1, :cond_0

    new-instance p1, Lkotlinx/coroutines/channels/ClosedSendChannelException;

    const-string v0, "Channel was closed normally"

    invoke-direct {p1, v0}, Lkotlinx/coroutines/channels/ClosedSendChannelException;-><init>(Ljava/lang/String;)V

    :cond_0
    throw p1

    :cond_1
    invoke-static {p1}, Lkotlinx/coroutines/channels/h;->i(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, Landroidx/datastore/core/SimpleActor;->d:Landroidx/datastore/core/b;

    invoke-virtual {p1}, Landroidx/datastore/core/b;->c()I

    move-result p1

    if-nez p1, :cond_2

    iget-object v0, p0, Landroidx/datastore/core/SimpleActor;->a:Lkotlinx/coroutines/n0;

    new-instance v3, Landroidx/datastore/core/SimpleActor$offer$2;

    const/4 p1, 0x0

    invoke-direct {v3, p0, p1}, Landroidx/datastore/core/SimpleActor$offer$2;-><init>(Landroidx/datastore/core/SimpleActor;Le7/c;)V

    const/4 v4, 0x3

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->d(Lkotlinx/coroutines/n0;Lkotlin/coroutines/d;Lkotlinx/coroutines/CoroutineStart;Ll7/p;ILjava/lang/Object;)Lkotlinx/coroutines/w1;

    :cond_2
    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Check failed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
