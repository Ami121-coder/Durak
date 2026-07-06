.class public final synthetic Le1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly0/m$b;


# instance fields
.field public final synthetic a:Le1/m1;

.field public final synthetic b:Lv0/w;


# direct methods
.method public synthetic constructor <init>(Le1/m1;Lv0/w;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le1/h;->a:Le1/m1;

    iput-object p2, p0, Le1/h;->b:Lv0/w;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Lv0/o;)V
    .locals 2

    iget-object v0, p0, Le1/h;->a:Le1/m1;

    iget-object v1, p0, Le1/h;->b:Lv0/w;

    check-cast p1, Le1/c;

    invoke-static {v0, v1, p1, p2}, Le1/m1;->A0(Le1/m1;Lv0/w;Le1/c;Lv0/o;)V

    return-void
.end method
