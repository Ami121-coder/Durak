.class public final Lm0/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/datastore/core/d;


# instance fields
.field private final a:Ll7/l;


# direct methods
.method public constructor <init>(Ll7/l;)V
    .locals 1

    const-string v0, "produceNewData"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lm0/b;->a:Ll7/l;

    return-void
.end method


# virtual methods
.method public a(Landroidx/datastore/core/CorruptionException;Le7/c;)Ljava/lang/Object;
    .locals 0

    iget-object p2, p0, Lm0/b;->a:Ll7/l;

    invoke-interface {p2, p1}, Ll7/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
