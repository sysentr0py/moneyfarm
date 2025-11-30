package com.moneyfarm.sections.pension;

import android.content.ComponentCallbacks;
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
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.ITrackableScreen;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.facilities.tracking.ViewTracking;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PensionActivity.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 !2\u00020\u00012\u00020\u0002:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\b\u0010\u001f\u001a\u00020 H\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u0016X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u0016X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/pension/PensionActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "<init>", "()V", "viewTracking", "Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "getViewTracking", "()Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "viewTracking$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/moneyfarm/sections/pension/PensionViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/pension/PensionViewModel;", "viewModel$delegate", GsRoute.SELECTED_TAB_KEY, "", "getSelectedTab", "()I", "selectedTab$delegate", "restoreSavedInstanceState", "", "getRestoreSavedInstanceState", "()Z", "edgeToEdgeContent", "getEdgeToEdgeContent", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PensionActivity extends MfAbsPinActivity implements ITrackableScreen {
    public static final String PARAM_SELECTED_TAB = "SELECTED_TAB";
    private final boolean edgeToEdgeContent;
    private final boolean restoreSavedInstanceState;

    /* renamed from: selectedTab$delegate, reason: from kotlin metadata */
    private final Lazy selectedTab;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: viewTracking$delegate, reason: from kotlin metadata */
    private final Lazy viewTracking;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public PensionActivity() {
        final PensionActivity pensionActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.viewTracking = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ViewTracking>() { // from class: com.moneyfarm.sections.pension.PensionActivity$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.facilities.tracking.ViewTracking, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ViewTracking invoke() {
                ComponentCallbacks componentCallbacks = pensionActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ViewTracking.class), qualifier, objArr);
            }
        });
        final PensionActivity pensionActivity2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.NONE;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        final Object[] objArr4 = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<PensionViewModel>() { // from class: com.moneyfarm.sections.pension.PensionActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.pension.PensionViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PensionViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = objArr2;
                Function0 function0 = objArr3;
                Function0 function02 = objArr4;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function0 == null || (defaultViewModelCreationExtras = (CreationExtras) function0.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PensionViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function02, 4, null);
            }
        });
        this.selectedTab = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.pension.PensionActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int selectedTab_delegate$lambda$0;
                selectedTab_delegate$lambda$0 = PensionActivity.selectedTab_delegate$lambda$0(PensionActivity.this);
                return Integer.valueOf(selectedTab_delegate$lambda$0);
            }
        });
        this.restoreSavedInstanceState = true;
        this.edgeToEdgeContent = true;
    }

    private final ViewTracking getViewTracking() {
        return (ViewTracking) this.viewTracking.getValue();
    }

    private final PensionViewModel getViewModel() {
        return (PensionViewModel) this.viewModel.getValue();
    }

    private final int getSelectedTab() {
        return ((Number) this.selectedTab.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int selectedTab_delegate$lambda$0(PensionActivity pensionActivity) {
        return pensionActivity.getIntent().getIntExtra(PARAM_SELECTED_TAB, 0);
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
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(898659042, true, new Function2() { // from class: com.moneyfarm.sections.pension.PensionActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$6$lambda$5;
                onCreate$lambda$6$lambda$5 = PensionActivity.onCreate$lambda$6$lambda$5(PensionActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$6$lambda$5;
            }
        }));
        frameLayout.addView(composeView);
        getViewTracking().registerTracker(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$6$lambda$5(final PensionActivity pensionActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C37@1535L505,37@1520L520:PensionActivity.kt#dl26el");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(898659042, i, -1, "com.moneyfarm.sections.pension.PensionActivity.onCreate.<anonymous>.<anonymous> (PensionActivity.kt:37)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(86075366, true, new Function2() { // from class: com.moneyfarm.sections.pension.PensionActivity$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$6$lambda$5$lambda$4;
                    onCreate$lambda$6$lambda$5$lambda$4 = PensionActivity.onCreate$lambda$6$lambda$5$lambda$4(PensionActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$6$lambda$5$lambda$4;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$6$lambda$5$lambda$4(final PensionActivity pensionActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C38@1577L441,38@1561L457:PensionActivity.kt#dl26el");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(86075366, i, -1, "com.moneyfarm.sections.pension.PensionActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (PensionActivity.kt:38)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(86605062, true, new Function2() { // from class: com.moneyfarm.sections.pension.PensionActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$6$lambda$5$lambda$4$lambda$3;
                    onCreate$lambda$6$lambda$5$lambda$4$lambda$3 = PensionActivity.onCreate$lambda$6$lambda$5$lambda$4$lambda$3(PensionActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$6$lambda$5$lambda$4$lambda$3;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$6$lambda$5$lambda$4$lambda$3(final PensionActivity pensionActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@1712L279,39@1607L385:PensionActivity.kt#dl26el");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(86605062, i, -1, "com.moneyfarm.sections.pension.PensionActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PensionActivity.kt:39)");
            }
            PensionViewModel viewModel = pensionActivity.getViewModel();
            AppRouter appRouter = pensionActivity.getAppRouter();
            int selectedTab = pensionActivity.getSelectedTab();
            ComposerKt.sourceInformationMarkerStart(composer, 1623090557, "CC(remember):PensionActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(pensionActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.PensionActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreate$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                        onCreate$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1 = PensionActivity.onCreate$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(PensionActivity.this);
                        return onCreate$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PensionInfoScreenKt.PensionInfoScreen(viewModel, appRouter, selectedTab, (Function0) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$6$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(PensionActivity pensionActivity) {
        AppRouter.navigateTo$default(pensionActivity.getAppRouter(), pensionActivity, new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.Pension, null, null, false, 14, null), false, 4, null);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.Pension;
    }

    /* compiled from: PensionActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/PensionActivity$Companion;", "", "<init>", "()V", "PARAM_SELECTED_TAB", "", "launch", "", "context", "Landroid/content/Context;", "routeTo", "Lcom/moneyfarm/router/AppRoute$RouteToPension;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: PensionActivity.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AppRoute.RouteToPension.Variant.values().length];
                try {
                    iArr[AppRoute.RouteToPension.Variant.FindCheckAndTransfer.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AppRoute.RouteToPension.Variant.TransferOnly.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, AppRoute.RouteToPension routeTo) {
            Intrinsics.checkNotNullParameter(routeTo, "routeTo");
            if (context != null) {
                Intent intent = new Intent(context, (Class<?>) PensionActivity.class);
                int i = WhenMappings.$EnumSwitchMapping$0[routeTo.getVariant().ordinal()];
                if (i == 1) {
                    intent.putExtra(PensionActivity.PARAM_SELECTED_TAB, 0);
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    intent.putExtra(PensionActivity.PARAM_SELECTED_TAB, 1);
                }
                context.startActivity(intent);
            }
        }
    }
}
