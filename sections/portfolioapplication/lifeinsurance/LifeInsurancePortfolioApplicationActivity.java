package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.navigation.AbsNavigationFlowActivity;
import com.moneyfarm.navigation.routing.RouteById;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationViewModel;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: LifeInsurancePortfolioApplicationActivity.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\"\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0010H\u0016J\f\u0010\u001e\u001a\u00020\u000e*\u00020\u001fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u00020\bX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationActivity;", "Lcom/moneyfarm/navigation/AbsNavigationFlowActivity;", "Lcom/moneyfarm/navigation/routing/RouteById;", "<init>", "()V", "viewModel", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel;", "restoreSavedInstanceState", "", "getRestoreSavedInstanceState", "()Z", "contactUsBottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "onCreateOptionsMenu", "menu", "Landroid/view/Menu;", "onPrepareOptionsMenu", "onDestinationChanged", "controller", "Landroidx/navigation/NavController;", FirebaseAnalytics.Param.DESTINATION, "Landroidx/navigation/NavDestination;", "arguments", "navigate", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsurancePortfolioApplicationActivity extends AbsNavigationFlowActivity<RouteById> {
    public static final String PORTFOLIO_APPLICATION_ID = "applicationId";
    private LifeInsurancePortfolioApplicationViewModel viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private final boolean restoreSavedInstanceState = true;
    private final ContactUsBottomSheet contactUsBottomSheet = new ContactUsBottomSheet(ContactUsBottomSheet.Holder.LifeInsurance);

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getRestoreSavedInstanceState() {
        return this.restoreSavedInstanceState;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.navigation.AbsNavigationFlowActivity, com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LifeInsurancePortfolioApplicationActivity lifeInsurancePortfolioApplicationActivity = this;
        Function0 function0 = new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ParametersHolder onCreate$lambda$0;
                onCreate$lambda$0 = LifeInsurancePortfolioApplicationActivity.onCreate$lambda$0(LifeInsurancePortfolioApplicationActivity.this);
                return onCreate$lambda$0;
            }
        };
        this.viewModel = (LifeInsurancePortfolioApplicationViewModel) GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(LifeInsurancePortfolioApplicationViewModel.class), lifeInsurancePortfolioApplicationActivity.getViewModelStore(), null, lifeInsurancePortfolioApplicationActivity.getDefaultViewModelCreationExtras(), null, AndroidKoinScopeExtKt.getKoinScope(lifeInsurancePortfolioApplicationActivity), function0, 4, null);
        setGraphById(R.navigation.life_insurance_application_nav, LifeInsurancePortfolioApplicationRoute.Placeholder.INSTANCE);
        setSupportActionBar(getToolbar());
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LifeInsurancePortfolioApplicationActivity.onCreate$lambda$1(LifeInsurancePortfolioApplicationActivity.this, view);
            }
        });
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setTitle((CharSequence) null);
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new LifeInsurancePortfolioApplicationActivity$onCreate$3(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder onCreate$lambda$0(LifeInsurancePortfolioApplicationActivity lifeInsurancePortfolioApplicationActivity) {
        return ParametersHolderKt.parametersOf(lifeInsurancePortfolioApplicationActivity.getIntent().getExtras());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(LifeInsurancePortfolioApplicationActivity lifeInsurancePortfolioApplicationActivity, View view) {
        lifeInsurancePortfolioApplicationActivity.getOnBackPressedDispatcher().onBackPressed();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return this.contactUsBottomSheet.handleMenuItem(this, item.getItemId());
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        getMenuInflater().inflate(R.menu.talk_to_us_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        MenuItem findItem;
        if (menu != null && (findItem = menu.findItem(R.id.action_talk_to_us)) != null) {
            this.contactUsBottomSheet.bind(this, findItem);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // com.moneyfarm.navigation.AbsNavigationFlowActivity, androidx.navigation.NavController.OnDestinationChangedListener
    public void onDestinationChanged(NavController controller, NavDestination destination, Bundle arguments) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Toolbar toolbar = getToolbar();
        if (hasPreviousDestination(controller)) {
            toolbar.setNavigationIcon(R.drawable.ic_navigation_back);
            return;
        }
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("home-08");
        Context context = toolbar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        toolbar.setNavigationIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 0, 0, false, (Integer) null, false, 62, (Object) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigate(LifeInsurancePortfolioApplicationRoute lifeInsurancePortfolioApplicationRoute) {
        NavGraph parent;
        NavDestination currentDestination;
        NavGraph parent2;
        NavController navController = getNavController();
        if (lifeInsurancePortfolioApplicationRoute != lifeInsurancePortfolioApplicationRoute.getParentRoute() || (currentDestination = navController.getCurrentDestination()) == null || (parent2 = currentDestination.getParent()) == null || parent2.getId() != lifeInsurancePortfolioApplicationRoute.getId()) {
            NavDestination currentDestination2 = navController.getCurrentDestination();
            if (currentDestination2 == null || (parent = currentDestination2.getParent()) == null || parent.getId() != lifeInsurancePortfolioApplicationRoute.getParentRoute().getId()) {
                goToRoute(lifeInsurancePortfolioApplicationRoute.getParentRoute(), new LifeInsurancePortfolioApplicationActivity$navigate$1$1(LifeInsuranceNavUtils.INSTANCE));
            }
            NavDestination currentDestination3 = navController.getCurrentDestination();
            if (currentDestination3 == null || currentDestination3.getId() != lifeInsurancePortfolioApplicationRoute.getId()) {
                goToRoute(lifeInsurancePortfolioApplicationRoute, new LifeInsurancePortfolioApplicationActivity$navigate$1$2(LifeInsuranceNavUtils.INSTANCE));
            }
        }
    }

    /* compiled from: LifeInsurancePortfolioApplicationActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u0007*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationActivity$Companion;", "", "<init>", "()V", "PORTFOLIO_APPLICATION_ID", "", "getTargetRoute", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationRoute;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LifeInsurancePortfolioApplicationViewModel$ParentUIState;", "currentDestination", "Landroidx/navigation/NavDestination;", "launch", "", "context", "Landroid/content/Context;", "applicationId", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: LifeInsurancePortfolioApplicationActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[LifeInsuranceEntity.Status.values().length];
                try {
                    iArr[LifeInsuranceEntity.Status.Draft.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.ProposalFilled.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.ProposalEligible.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.ProposalReady.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.ProposalNotEligible.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.ProposalRejected.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.Cancelled.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.ApplicationDraft.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.ApplicationExpired.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.ApplicationReadyToSign.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.ApplicationSigned.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.PaymentCreated.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.PaymentCompleted.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[LifeInsuranceEntity.Status.Converted.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final LifeInsurancePortfolioApplicationRoute getTargetRoute(LiveDataResult<LifeInsurancePortfolioApplicationViewModel.ParentUIState> liveDataResult, NavDestination navDestination) {
            NavGraph parent;
            if (liveDataResult instanceof LiveDataResult.ErrorException) {
                Throwable err = ((LiveDataResult.ErrorException) liveDataResult).getErr();
                if (err instanceof LifeInsurancePortfolioApplicationViewModel.ParentUIError.AmlError) {
                    return new LifeInsurancePortfolioApplicationRoute.ErrorStatus(LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.AmlRequired);
                }
                if (err instanceof LifeInsurancePortfolioApplicationViewModel.ParentUIError.DocumentExpired) {
                    return new LifeInsurancePortfolioApplicationRoute.ErrorStatus(LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.IdDocumentExpired);
                }
                if (err instanceof LifeInsurancePortfolioApplicationViewModel.ParentUIError.DocumentInValidation) {
                    return LifeInsurancePortfolioApplicationRoute.DocumentUpdateSubmitted.INSTANCE;
                }
                return LifeInsurancePortfolioApplicationRoute.Error.INSTANCE;
            }
            if (liveDataResult instanceof LiveDataResult.Failure) {
                return LifeInsurancePortfolioApplicationRoute.Error.INSTANCE;
            }
            if ((liveDataResult instanceof LiveDataResult.Loading) || liveDataResult == null) {
                return LifeInsurancePortfolioApplicationRoute.Placeholder.INSTANCE;
            }
            if (!(liveDataResult instanceof LiveDataResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            LifeInsuranceEntity entity = ((LifeInsurancePortfolioApplicationViewModel.ParentUIState) ((LiveDataResult.Success) liveDataResult).getData()).getEntity();
            LifeInsuranceEntity.Status status = entity != null ? entity.getStatus() : null;
            switch (status == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status.ordinal()]) {
                case -1:
                case 1:
                    return LifeInsurancePortfolioApplicationRoute.Questionnaire.INSTANCE;
                case 0:
                default:
                    throw new NoWhenBranchMatchedException();
                case 2:
                case 3:
                case 4:
                    return LifeInsurancePortfolioApplicationRoute.Questionnaire.Filled.INSTANCE;
                case 5:
                    return new LifeInsurancePortfolioApplicationRoute.ErrorStatus(LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.NotEligible);
                case 6:
                case 7:
                    return new LifeInsurancePortfolioApplicationRoute.ErrorStatus(LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.Generic);
                case 8:
                    return LifeInsurancePortfolioApplicationRoute.Proposal.INSTANCE;
                case 9:
                    return new LifeInsurancePortfolioApplicationRoute.ErrorStatus(LifeInsurancePortfolioApplicationRoute.ErrorStatus.Reason.ApplicationExpired);
                case 10:
                    return LifeInsurancePortfolioApplicationRoute.Contract.INSTANCE;
                case 11:
                    if (navDestination != null && (parent = navDestination.getParent()) != null && parent.getId() == LifeInsurancePortfolioApplicationRoute.Contract.INSTANCE.getId()) {
                        return LifeInsurancePortfolioApplicationRoute.Contract.Signed.INSTANCE;
                    }
                    return LifeInsurancePortfolioApplicationRoute.Funding.INSTANCE;
                case 12:
                case 13:
                    return LifeInsurancePortfolioApplicationRoute.Funding.FundsAdded.INSTANCE;
                case 14:
                    return LifeInsurancePortfolioApplicationRoute.Error.INSTANCE;
            }
        }

        public final void launch(Context context, String applicationId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intent intent = new Intent(context, (Class<?>) LifeInsurancePortfolioApplicationActivity.class);
            intent.putExtra("applicationId", applicationId);
            context.startActivity(intent);
        }
    }
}
