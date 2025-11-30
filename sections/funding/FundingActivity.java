package com.moneyfarm.sections.funding;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.ITrackableScreen;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.funding.FundingViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: FundingActivity.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u000eX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000eX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/funding/FundingActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "viewModel", "Lcom/moneyfarm/sections/funding/FundingViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/funding/FundingViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "restoreSavedInstanceState", "", "getRestoreSavedInstanceState", "()Z", "edgeToEdgeContent", "getEdgeToEdgeContent", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class FundingActivity extends MfAbsPinActivity implements ITrackableScreen {
    private final boolean edgeToEdgeContent;
    private final boolean restoreSavedInstanceState;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public FundingActivity() {
        final FundingActivity fundingActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<FundingViewModel>() { // from class: com.moneyfarm.sections.funding.FundingActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.funding.FundingViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final FundingViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = qualifier;
                Function0 function0 = objArr;
                Function0 function02 = objArr2;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function0 == null || (defaultViewModelCreationExtras = (CreationExtras) function0.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(FundingViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function02, 4, null);
            }
        });
        this.restoreSavedInstanceState = true;
        this.edgeToEdgeContent = true;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.Inbox;
    }

    private final FundingViewModel getViewModel() {
        return (FundingViewModel) this.viewModel.getValue();
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getRestoreSavedInstanceState() {
        return this.restoreSavedInstanceState;
    }

    @Override // com.moneyfarm.MfAbsActivity
    protected boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mainContent);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-1996783501, true, new Function2() { // from class: com.moneyfarm.sections.funding.FundingActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$4$lambda$3;
                onCreate$lambda$4$lambda$3 = FundingActivity.onCreate$lambda$4$lambda$3(FundingActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$4$lambda$3;
            }
        }));
        frameLayout.addView(composeView);
        getViewModel().getAppRouterNavigationLiveEvent().observe(this, new FundingActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.funding.FundingActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$5;
                onCreate$lambda$5 = FundingActivity.onCreate$lambda$5(FundingActivity.this, (AppRoute.RouteTo) obj);
                return onCreate$lambda$5;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4$lambda$3(final FundingActivity fundingActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C34@1275L332,34@1260L347:FundingActivity.kt#aqcj7i");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1996783501, i, -1, "com.moneyfarm.sections.funding.FundingActivity.onCreate.<anonymous>.<anonymous> (FundingActivity.kt:34)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1485600119, true, new Function2() { // from class: com.moneyfarm.sections.funding.FundingActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$4$lambda$3$lambda$2;
                    onCreate$lambda$4$lambda$3$lambda$2 = FundingActivity.onCreate$lambda$4$lambda$3$lambda$2(FundingActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$4$lambda$3$lambda$2;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4$lambda$3$lambda$2(final FundingActivity fundingActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C37@1421L43,38@1524L29,35@1301L284:FundingActivity.kt#aqcj7i");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1485600119, i, -1, "com.moneyfarm.sections.funding.FundingActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (FundingActivity.kt:35)");
            }
            String toolbarTitle = fundingActivity.getViewModel().getToolbarTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 1732576802, "CC(remember):FundingActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(fundingActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.funding.FundingActivity$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreate$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                        onCreate$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0 = FundingActivity.onCreate$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(FundingActivity.this);
                        return onCreate$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FundingKt.Funding(toolbarTitle, (Function0) rememberedValue, (FundingViewModel.UiState) FlowExtKt.collectAsStateWithLifecycle(fundingActivity.getViewModel().getFundingFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7).getValue(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$4$lambda$3$lambda$2$lambda$1$lambda$0(FundingActivity fundingActivity) {
        fundingActivity.getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$5(FundingActivity fundingActivity, AppRoute.RouteTo routeTo) {
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(fundingActivity.getAppRouter(), fundingActivity, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }

    /* compiled from: FundingActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/funding/FundingActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) FundingActivity.class));
            }
        }
    }
}
