package com.moneyfarm.sections.transferout;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.R;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.navigation.AbsNavigationFlowActivity;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.transferout.TransferOutRoute;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;

/* compiled from: TranferOutMoneyActivity.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\"\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/transferout/TranferOutMoneyActivity;", "Lcom/moneyfarm/navigation/AbsNavigationFlowActivity;", "Lcom/moneyfarm/sections/transferout/TransferOutRoute;", "<init>", "()V", "mAppRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getMAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "mAppRouter$delegate", "Lkotlin/Lazy;", "mContactUsBottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestinationChanged", "controller", "Landroidx/navigation/NavController;", FirebaseAnalytics.Param.DESTINATION, "Landroidx/navigation/NavDestination;", "arguments", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TranferOutMoneyActivity extends AbsNavigationFlowActivity<TransferOutRoute> {
    public static final String PARAM_PORTFOLIO_ID = "PARAM_PORTFOLIO_ID";

    /* renamed from: mAppRouter$delegate, reason: from kotlin metadata */
    private final Lazy mAppRouter;
    private final ContactUsBottomSheet mContactUsBottomSheet;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public TranferOutMoneyActivity() {
        final TranferOutMoneyActivity tranferOutMoneyActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.mAppRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.transferout.TranferOutMoneyActivity$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = tranferOutMoneyActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
            }
        });
        this.mContactUsBottomSheet = new ContactUsBottomSheet(null, 1, null);
    }

    /* compiled from: TranferOutMoneyActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/transferout/TranferOutMoneyActivity$Companion;", "", "<init>", "()V", "PARAM_PORTFOLIO_ID", "", "launch", "", "context", "Landroid/content/Context;", "portfolioId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, String portfolioId) {
            Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) TranferOutMoneyActivity.class).putExtra("PARAM_PORTFOLIO_ID", portfolioId));
            }
        }
    }

    private final AppRouter getMAppRouter() {
        return (AppRouter) this.mAppRouter.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.navigation.AbsNavigationFlowActivity, com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        String stringExtra = getIntent().getStringExtra("PARAM_PORTFOLIO_ID");
        if (stringExtra == null) {
            stringExtra = "";
        }
        setGraphById(R.navigation.transfer_out_nav, new TransferOutRoute.TranferOutMoney(stringExtra));
    }

    @Override // com.moneyfarm.navigation.AbsNavigationFlowActivity, androidx.navigation.NavController.OnDestinationChangedListener
    public void onDestinationChanged(NavController controller, NavDestination destination, Bundle arguments) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (destination.getId() == R.id.transferOutMoneyFragment) {
            getToolbar().setNavigationIcon(com.moneyfarm.designSystem.R.drawable.ic_navigation_close);
            getToolbar().getMenu().clear();
            getToolbar().inflateMenu(R.menu.transfer_out_menu);
            MenuItem findItem = getToolbar().getMenu().findItem(R.id.action_talk_to_us);
            ContactUsBottomSheet contactUsBottomSheet = this.mContactUsBottomSheet;
            Context context = getToolbar().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            contactUsBottomSheet.bind(context, findItem);
            getToolbar().setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.transferout.TranferOutMoneyActivity$$ExternalSyntheticLambda0
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean onDestinationChanged$lambda$1;
                    onDestinationChanged$lambda$1 = TranferOutMoneyActivity.onDestinationChanged$lambda$1(TranferOutMoneyActivity.this, menuItem);
                    return onDestinationChanged$lambda$1;
                }
            });
            return;
        }
        getToolbar().getMenu().clear();
        getToolbar().setNavigationIcon((Drawable) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onDestinationChanged$lambda$1(TranferOutMoneyActivity tranferOutMoneyActivity, MenuItem menuItem) {
        TranferOutMoneyActivity tranferOutMoneyActivity2 = tranferOutMoneyActivity;
        if (tranferOutMoneyActivity.mContactUsBottomSheet.handleMenuItem(tranferOutMoneyActivity2, menuItem.getItemId())) {
            return true;
        }
        if (menuItem.getItemId() != R.id.action_invite) {
            return false;
        }
        AppRouter.navigateTo$default(tranferOutMoneyActivity.getMAppRouter(), tranferOutMoneyActivity2, new AppRoute.RouteToInvite(), false, 4, null);
        return true;
    }
}
