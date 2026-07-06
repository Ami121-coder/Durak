.class Landroidx/fragment/app/u$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/g0$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public synthetic a(Ljava/lang/Class;Lu0/a;)Landroidx/lifecycle/f0;
    .locals 0

    invoke-static {p0, p1, p2}, Landroidx/lifecycle/h0;->b(Landroidx/lifecycle/g0$b;Ljava/lang/Class;Lu0/a;)Landroidx/lifecycle/f0;

    move-result-object p1

    return-object p1
.end method

.method public b(Ljava/lang/Class;)Landroidx/lifecycle/f0;
    .locals 1

    new-instance p1, Landroidx/fragment/app/u;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Landroidx/fragment/app/u;-><init>(Z)V

    return-object p1
.end method
