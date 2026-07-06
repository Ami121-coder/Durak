.class Lc0/i$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc0/i$b;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Ld0/a;

.field final synthetic c:Ljava/lang/Object;

.field final synthetic d:Lc0/i$b;


# direct methods
.method constructor <init>(Lc0/i$b;Ld0/a;Ljava/lang/Object;)V
    .locals 0

    iput-object p1, p0, Lc0/i$b$a;->d:Lc0/i$b;

    iput-object p2, p0, Lc0/i$b$a;->b:Ld0/a;

    iput-object p3, p0, Lc0/i$b$a;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lc0/i$b$a;->b:Ld0/a;

    iget-object v1, p0, Lc0/i$b$a;->c:Ljava/lang/Object;

    invoke-interface {v0, v1}, Ld0/a;->accept(Ljava/lang/Object;)V

    return-void
.end method
