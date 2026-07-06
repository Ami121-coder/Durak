.class public final synthetic Lq1/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq1/n$i$a;


# instance fields
.field public final synthetic a:Lq1/n$e;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lq1/n$e;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lq1/k;->a:Lq1/n$e;

    iput-object p2, p0, Lq1/k;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(ILv0/c0;[I)Ljava/util/List;
    .locals 2

    iget-object v0, p0, Lq1/k;->a:Lq1/n$e;

    iget-object v1, p0, Lq1/k;->b:Ljava/lang/String;

    invoke-static {v0, v1, p1, p2, p3}, Lq1/n;->q(Lq1/n$e;Ljava/lang/String;ILv0/c0;[I)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
