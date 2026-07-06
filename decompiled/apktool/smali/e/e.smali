.class public final Le/e;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Le/e$a;
    }
.end annotation


# instance fields
.field private a:Lf/d$d;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Lf/d$b;->a:Lf/d$b;

    iput-object v0, p0, Le/e;->a:Lf/d$d;

    return-void
.end method


# virtual methods
.method public final a()Lf/d$d;
    .locals 1

    iget-object v0, p0, Le/e;->a:Lf/d$d;

    return-object v0
.end method

.method public final b(Lf/d$d;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->i(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Le/e;->a:Lf/d$d;

    return-void
.end method
