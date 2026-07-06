.class public final Le/e$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private a:Lf/d$d;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lf/d$b;->a:Lf/d$b;

    iput-object v0, p0, Le/e$a;->a:Lf/d$d;

    return-void
.end method


# virtual methods
.method public final a()Le/e;
    .locals 2

    new-instance v0, Le/e;

    invoke-direct {v0}, Le/e;-><init>()V

    iget-object v1, p0, Le/e$a;->a:Lf/d$d;

    invoke-virtual {v0, v1}, Le/e;->b(Lf/d$d;)V

    return-object v0
.end method

.method public final b(Lf/d$d;)Le/e$a;
    .locals 1

    const-string v0, "mediaType"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Le/e$a;->a:Lf/d$d;

    return-object p0
.end method
