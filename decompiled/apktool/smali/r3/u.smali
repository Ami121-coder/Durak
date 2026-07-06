.class public Lr3/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/chromium/support_lib_boundary/WebMessageListenerBoundaryInterface;


# instance fields
.field private final b:Lq3/i$a;


# direct methods
.method public constructor <init>(Lq3/i$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr3/u;->b:Lq3/i$a;

    return-void
.end method


# virtual methods
.method public getSupportedFeatures()[Ljava/lang/String;
    .locals 2

    const-string v0, "WEB_MESSAGE_LISTENER"

    const-string v1, "WEB_MESSAGE_ARRAY_BUFFER"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public onPostMessage(Landroid/webkit/WebView;Ljava/lang/reflect/InvocationHandler;Landroid/net/Uri;ZLjava/lang/reflect/InvocationHandler;)V
    .locals 6

    .prologue
    const-class v0, Lorg/chromium/support_lib_boundary/WebMessageBoundaryInterface;

    invoke-static {v0, p2}, Lr8/a;->a(Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lorg/chromium/support_lib_boundary/WebMessageBoundaryInterface;

    invoke-static {p2}, Lr3/t;->b(Lorg/chromium/support_lib_boundary/WebMessageBoundaryInterface;)Lq3/f;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-static {p5}, Lr3/n;->b(Ljava/lang/reflect/InvocationHandler;)Lr3/n;

    move-result-object v5

    iget-object v0, p0, Lr3/u;->b:Lq3/i$a;

    move-object v1, p1

    move-object v3, p3

    move v4, p4

    invoke-interface/range {v0 .. v5}, Lq3/i$a;->onPostMessage(Landroid/webkit/WebView;Lq3/f;Landroid/net/Uri;ZLq3/a;)V

    :cond_0
    return-void
.end method
