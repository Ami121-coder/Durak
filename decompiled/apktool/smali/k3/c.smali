.class public final Lk3/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj3/c$c;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lj3/c$b;)Lj3/c;
    .locals 4

    new-instance v0, Lk3/b;

    iget-object v1, p1, Lj3/c$b;->a:Landroid/content/Context;

    iget-object v2, p1, Lj3/c$b;->b:Ljava/lang/String;

    iget-object v3, p1, Lj3/c$b;->c:Lj3/c$a;

    iget-boolean p1, p1, Lj3/c$b;->d:Z

    invoke-direct {v0, v1, v2, v3, p1}, Lk3/b;-><init>(Landroid/content/Context;Ljava/lang/String;Lj3/c$a;Z)V

    return-object v0
.end method
