package com.moneyfarm.sections.portfolio;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import com.moneyfarm.R;
import com.moneyfarm.navigation.AbsNavigationFlowActivity;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.portfolio.PortfolioDetailRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioDetailActivity.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0014J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0014J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000eH\u0002¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailActivity;", "Lcom/moneyfarm/navigation/AbsNavigationFlowActivity;", "Lcom/moneyfarm/sections/portfolio/PortfolioDetailRoute;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "replaceFragment", "route", "Lcom/moneyfarm/router/AppRoute$RouteToPortfolioDetail;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioDetailActivity extends AbsNavigationFlowActivity<PortfolioDetailRoute> {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: PortfolioDetailActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u00020\u0005*\u00020\u0006H\u0002J\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/portfolio/PortfolioDetailActivity$Companion;", "", "<init>", "()V", "toArgs", "Lcom/moneyfarm/router/AppRoute$RouteToPortfolioDetail;", "Landroid/content/Intent;", "Landroid/os/Bundle;", "launch", "", "context", "Landroid/content/Context;", "route", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final AppRoute.RouteToPortfolioDetail toArgs(Intent intent) {
            Bundle extras = intent.getExtras();
            AppRoute.RouteToPortfolioDetail args = extras != null ? toArgs(extras) : null;
            if (args != null) {
                return args;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }

        public final AppRoute.RouteToPortfolioDetail toArgs(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "<this>");
            Parcelable parcelable = (Parcelable) BundleCompat.getParcelable(bundle, PortfolioDetailRoute.PARAM_ROUTE, AppRoute.RouteToPortfolioDetail.class);
            if (parcelable != null) {
                return (AppRoute.RouteToPortfolioDetail) parcelable;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }

        public final void launch(Context context, AppRoute.RouteToPortfolioDetail route) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(route, "route");
            context.startActivity(new Intent(context, (Class<?>) PortfolioDetailActivity.class).putExtra(PortfolioDetailRoute.PARAM_ROUTE, route));
        }
    }

    @Override // com.moneyfarm.navigation.AbsNavigationFlowActivity, com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Companion companion = INSTANCE;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        replaceFragment(companion.toArgs(intent));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Companion companion = INSTANCE;
        Intent intent2 = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent2, "getIntent(...)");
        AppRoute.RouteToPortfolioDetail args = companion.toArgs(intent2);
        AppRoute.RouteToPortfolioDetail args2 = companion.toArgs(intent);
        setIntent(intent);
        if (Intrinsics.areEqual(args, args2)) {
            return;
        }
        replaceFragment(args2);
    }

    private final void replaceFragment(AppRoute.RouteToPortfolioDetail route) {
        setGraphById(R.navigation.portfolio_detail_nav, new PortfolioDetailRoute.PortfolioDetail(route));
    }
}
