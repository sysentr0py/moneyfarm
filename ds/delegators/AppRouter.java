package com.moneyfarm.ds.delegators;

import android.content.Context;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;

/* compiled from: AppRouter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J$\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH&J\u001c\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\b\u001a\u00020\tH&J0\u0010\r\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\tH&¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/delegators/AppRouter;", "", "navigateTo", "", "context", "Landroid/content/Context;", "routeTo", "Lcom/moneyfarm/ds/delegators/Route;", "fromExternalIntent", "", "canHandleDeepLink", "url", "", "handleUri", "Landroidx/fragment/app/FragmentActivity;", "uri", "Landroid/net/Uri;", "fallbackOnExternalBrowser", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface AppRouter {
    boolean canHandleDeepLink(String url, boolean fromExternalIntent);

    boolean handleUri(FragmentActivity context, Uri uri, boolean fallbackOnExternalBrowser, boolean fromExternalIntent);

    void navigateTo(Context context, Route routeTo, boolean fromExternalIntent);

    /* compiled from: AppRouter.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
    }

    static /* synthetic */ void navigateTo$default(AppRouter appRouter, Context context, Route route, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateTo");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        appRouter.navigateTo(context, route, z);
    }

    static /* synthetic */ boolean canHandleDeepLink$default(AppRouter appRouter, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: canHandleDeepLink");
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return appRouter.canHandleDeepLink(str, z);
    }

    static /* synthetic */ boolean handleUri$default(AppRouter appRouter, FragmentActivity fragmentActivity, Uri uri, boolean z, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: handleUri");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return appRouter.handleUri(fragmentActivity, uri, z, z2);
    }
}
