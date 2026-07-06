.class public final Lu0/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/lang/Class;

.field private final b:Ll7/l;


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ll7/l;)V
    .locals 1

    const-string v0, "clazz"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "initializer"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lu0/f;->a:Ljava/lang/Class;

    iput-object p2, p0, Lu0/f;->b:Ll7/l;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Class;
    .locals 1

    iget-object v0, p0, Lu0/f;->a:Ljava/lang/Class;

    return-object v0
.end method

.method public final b()Ll7/l;
    .locals 1

    iget-object v0, p0, Lu0/f;->b:Ll7/l;

    return-object v0
.end method
