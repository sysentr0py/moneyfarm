package com.moneyfarm.sections.pension.add;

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
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: AddPensionActivity.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001e2\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0012\u0010\u001c\u001a\u00020\u00172\b\b\u0002\u0010\u001d\u001a\u00020\u0011H\u0002R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u0011X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u0011X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "<init>", "()V", "viewTracking", "Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "getViewTracking", "()Lcom/moneyfarm/core/facilities/tracking/ViewTracking;", "viewTracking$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/pension/add/AddPensionViewModel;", "viewModel$delegate", "restoreSavedInstanceState", "", "getRestoreSavedInstanceState", "()Z", "edgeToEdgeContent", "getEdgeToEdgeContent", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "setResultAndFinish", "shouldCloseParent", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class AddPensionActivity extends MfAbsPinActivity implements ITrackableScreen {
    public static final String STEP_ID = "stepId";
    private final boolean edgeToEdgeContent;
    private final boolean restoreSavedInstanceState;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: viewTracking$delegate, reason: from kotlin metadata */
    private final Lazy viewTracking;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public AddPensionActivity() {
        final AddPensionActivity addPensionActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.viewTracking = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<ViewTracking>() { // from class: com.moneyfarm.sections.pension.add.AddPensionActivity$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.facilities.tracking.ViewTracking, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ViewTracking invoke() {
                ComponentCallbacks componentCallbacks = addPensionActivity;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(ViewTracking.class), qualifier, objArr);
            }
        });
        final AddPensionActivity addPensionActivity2 = this;
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.NONE;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        final Object[] objArr4 = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<AddPensionViewModel>() { // from class: com.moneyfarm.sections.pension.add.AddPensionActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.pension.add.AddPensionViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final AddPensionViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = objArr2;
                Function0 function0 = objArr3;
                Function0 function02 = objArr4;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function0 == null || (defaultViewModelCreationExtras = (CreationExtras) function0.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(AddPensionViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function02, 4, null);
            }
        });
        this.restoreSavedInstanceState = true;
        this.edgeToEdgeContent = true;
    }

    private final ViewTracking getViewTracking() {
        return (ViewTracking) this.viewTracking.getValue();
    }

    private final AddPensionViewModel getViewModel() {
        return (AddPensionViewModel) this.viewModel.getValue();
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
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-851554529, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.AddPensionActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$6$lambda$5;
                onCreate$lambda$6$lambda$5 = AddPensionActivity.onCreate$lambda$6$lambda$5(AddPensionActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$6$lambda$5;
            }
        }));
        frameLayout.addView(composeView);
        getViewTracking().registerTracker(this, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$6$lambda$5(final AddPensionActivity addPensionActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C35@1462L702,35@1447L717:AddPensionActivity.kt#1fgt3a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-851554529, i, -1, "com.moneyfarm.sections.pension.add.AddPensionActivity.onCreate.<anonymous>.<anonymous> (AddPensionActivity.kt:35)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1686909149, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.AddPensionActivity$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$6$lambda$5$lambda$4;
                    onCreate$lambda$6$lambda$5$lambda$4 = AddPensionActivity.onCreate$lambda$6$lambda$5$lambda$4(AddPensionActivity.this, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit onCreate$lambda$6$lambda$5$lambda$4(final AddPensionActivity addPensionActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C36@1504L638,36@1488L654:AddPensionActivity.kt#1fgt3a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1686909149, i, -1, "com.moneyfarm.sections.pension.add.AddPensionActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (AddPensionActivity.kt:36)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1866728381, true, new Function2() { // from class: com.moneyfarm.sections.pension.add.AddPensionActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$6$lambda$5$lambda$4$lambda$3;
                    onCreate$lambda$6$lambda$5$lambda$4$lambda$3 = AddPensionActivity.onCreate$lambda$6$lambda$5$lambda$4$lambda$3(AddPensionActivity.this, (Composer) obj, ((Integer) obj2).intValue());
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
    public static final Unit onCreate$lambda$6$lambda$5$lambda$4$lambda$3(final AddPensionActivity addPensionActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C40@1708L302,46@2066L20,37@1534L582:AddPensionActivity.kt#1fgt3a");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1866728381, i, -1, "com.moneyfarm.sections.pension.add.AddPensionActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddPensionActivity.kt:37)");
            }
            AddPensionViewModel viewModel = addPensionActivity.getViewModel();
            AppRouter appRouter = addPensionActivity.getAppRouter();
            ComposerKt.sourceInformationMarkerStart(composer, 1370362417, "CC(remember):AddPensionActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(addPensionActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.pension.add.AddPensionActivity$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreate$lambda$6$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0;
                        onCreate$lambda$6$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0 = AddPensionActivity.onCreate$lambda$6$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0(AddPensionActivity.this);
                        return onCreate$lambda$6$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1370373591, "CC(remember):AddPensionActivity.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(addPensionActivity);
            AddPensionActivity$onCreate$1$1$1$1$2$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new AddPensionActivity$onCreate$1$1$1$1$2$1(addPensionActivity);
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AddPensionScreenKt.AddPensionScreen(viewModel, appRouter, function0, (Function1) ((KFunction) rememberedValue2), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$6$lambda$5$lambda$4$lambda$3$lambda$1$lambda$0(AddPensionActivity addPensionActivity) {
        AppRouter.navigateTo$default(addPensionActivity.getAppRouter(), addPensionActivity, new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.Pension, null, null, false, 14, null), false, 4, null);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.Pension;
    }

    static /* synthetic */ void setResultAndFinish$default(AddPensionActivity addPensionActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        addPensionActivity.setResultAndFinish(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setResultAndFinish(boolean shouldCloseParent) {
        Intent intent = new Intent();
        intent.putExtra(FindCheckTransferContract.EXTRA_SHOULD_CLOSE_PARENT, shouldCloseParent);
        setResult(-1, intent);
        finish();
    }

    /* compiled from: AddPensionActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/pension/add/AddPensionActivity$Companion;", "", "<init>", "()V", "STEP_ID", "", "launch", "", "context", "Landroid/content/Context;", AnalyticsPropertyKeys.STEP, "Lcom/moneyfarm/router/AppRoute$RouteToFindCheckAndTransferJourney$Step;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context, AppRoute.RouteToFindCheckAndTransferJourney.Step step) {
            Intrinsics.checkNotNullParameter(step, "step");
            if (context != null) {
                Intent intent = new Intent(context, (Class<?>) AddPensionActivity.class);
                intent.putExtra(AddPensionActivity.STEP_ID, step);
                context.startActivity(intent);
            }
        }
    }
}
