package com.moneyfarm.sections.instrument.trading.etnForm;

import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: EtnFormScreen.kt */
@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"com/moneyfarm/sections/instrument/trading/etnForm/EtnFormScreenKt$EtnFormLayout$1$1$1$2$1$3$onCreateWindow$newWebView$1$1", "Landroid/webkit/WebViewClient;", "shouldOverrideUrlLoading", "", "view", "Landroid/webkit/WebView;", "request", "Landroid/webkit/WebResourceRequest;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class EtnFormScreenKt$EtnFormLayout$1$1$1$2$1$3$onCreateWindow$newWebView$1$1 extends WebViewClient {
    final /* synthetic */ Function0<Unit> $onClose;
    final /* synthetic */ WebView $wView;

    /* JADX INFO: Access modifiers changed from: package-private */
    public EtnFormScreenKt$EtnFormLayout$1$1$1$2$1$3$onCreateWindow$newWebView$1$1(WebView webView, Function0<Unit> function0) {
        this.$wView = webView;
        this.$onClose = function0;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (StringsKt.contains$default((CharSequence) String.valueOf(request != null ? request.getUrl() : null), (CharSequence) "app.moneyfarm", false, 2, (Object) null)) {
            WebView webView = this.$wView;
            final Function0<Unit> function0 = this.$onClose;
            webView.post(new Runnable() { // from class: com.moneyfarm.sections.instrument.trading.etnForm.EtnFormScreenKt$EtnFormLayout$1$1$1$2$1$3$onCreateWindow$newWebView$1$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    Function0.this.invoke();
                }
            });
        }
        return false;
    }
}
