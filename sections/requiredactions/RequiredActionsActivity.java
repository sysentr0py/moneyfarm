package com.moneyfarm.sections.requiredactions;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.ITrackableScreen;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.requiredactions.RequiredActionsViewModel;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.camera.facedetector.FaceDetectorAvcMLKit;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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

/* compiled from: RequiredActionsActivity.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u000eX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000eX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/requiredactions/RequiredActionsActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "viewModel", "Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/requiredactions/RequiredActionsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "restoreSavedInstanceState", "", "getRestoreSavedInstanceState", "()Z", "edgeToEdgeContent", "getEdgeToEdgeContent", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class RequiredActionsActivity extends MfAbsPinActivity implements ITrackableScreen {
    private final boolean edgeToEdgeContent;
    private final boolean restoreSavedInstanceState;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public RequiredActionsActivity() {
        final RequiredActionsActivity requiredActionsActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<RequiredActionsViewModel>() { // from class: com.moneyfarm.sections.requiredactions.RequiredActionsActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [com.moneyfarm.sections.requiredactions.RequiredActionsViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final RequiredActionsViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = qualifier;
                Function0 function0 = objArr;
                Function0 function02 = objArr2;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function0 == null || (defaultViewModelCreationExtras = (CreationExtras) function0.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(RequiredActionsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function02, 4, null);
            }
        });
        this.restoreSavedInstanceState = true;
        this.edgeToEdgeContent = true;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.RequiredActions;
    }

    private final RequiredActionsViewModel getViewModel() {
        return (RequiredActionsViewModel) this.viewModel.getValue();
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
        RequiredActionsActivity requiredActionsActivity = this;
        getViewModel().getAppRouterNavigationLiveEvent().observe(requiredActionsActivity, new RequiredActionsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.requiredactions.RequiredActionsActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$0;
                onCreate$lambda$0 = RequiredActionsActivity.onCreate$lambda$0(RequiredActionsActivity.this, (AppRoute.RouteTo) obj);
                return onCreate$lambda$0;
            }
        }));
        getViewModel().getShowBottomSheetWithOptionsLiveEvent().observe(requiredActionsActivity, new RequiredActionsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.requiredactions.RequiredActionsActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$2;
                onCreate$lambda$2 = RequiredActionsActivity.onCreate$lambda$2(RequiredActionsActivity.this, (MfViewModel.SelectionDetailedBottomSheetUI) obj);
                return onCreate$lambda$2;
            }
        }));
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mainContent);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(742481394, true, new Function2() { // from class: com.moneyfarm.sections.requiredactions.RequiredActionsActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$9$lambda$8;
                onCreate$lambda$9$lambda$8 = RequiredActionsActivity.onCreate$lambda$9$lambda$8(RequiredActionsActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$9$lambda$8;
            }
        }));
        frameLayout.addView(composeView);
        getViewModel().getActivityEventLiveEvent().observe(requiredActionsActivity, new RequiredActionsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.requiredactions.RequiredActionsActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$10;
                onCreate$lambda$10 = RequiredActionsActivity.onCreate$lambda$10(RequiredActionsActivity.this, (MfViewModel.ActivityEvent) obj);
                return onCreate$lambda$10;
            }
        }));
        getViewModel().fetchActions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(RequiredActionsActivity requiredActionsActivity, AppRoute.RouteTo routeTo) {
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(requiredActionsActivity.getAppRouter(), requiredActionsActivity, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2(RequiredActionsActivity requiredActionsActivity, MfViewModel.SelectionDetailedBottomSheetUI selectionDetailedBottomSheetUI) {
        if (selectionDetailedBottomSheetUI != null) {
            BottomSheetDialog bottomSheetDialog = new BottomSheetDialog();
            FragmentManager supportFragmentManager = requiredActionsActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            BottomSheetDialog.show$default(bottomSheetDialog, supportFragmentManager, (List) selectionDetailedBottomSheetUI.getSelectionDetailedItems(), new BottomSheetDialog.OnItemSelectedListener() { // from class: com.moneyfarm.sections.requiredactions.RequiredActionsActivity$onCreate$2$1$1
                @Override // com.moneyfarm.dialogs.BottomSheetDialog.OnItemSelectedListener
                public void onItemClick(BottomSheetDialog dialog, FormCellSelectionDetailed item) {
                    Intrinsics.checkNotNullParameter(dialog, "dialog");
                    Intrinsics.checkNotNullParameter(item, "item");
                    Function0<Unit> onClick = item.onClick();
                    if (onClick != null) {
                        onClick.invoke();
                    }
                }
            }, selectionDetailedBottomSheetUI.getTitle(), false, (String) null, (ButtonSimple.Style) null, (View.OnClickListener) null, FaceDetectorAvcMLKit.FACE_DETECTION_FRAME_WIDTH, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$9$lambda$8(final RequiredActionsActivity requiredActionsActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C53@2208L410,53@2193L425:RequiredActionsActivity.kt#ffk6nx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(742481394, i, -1, "com.moneyfarm.sections.requiredactions.RequiredActionsActivity.onCreate.<anonymous>.<anonymous> (RequiredActionsActivity.kt:53)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1773893898, true, new Function2() { // from class: com.moneyfarm.sections.requiredactions.RequiredActionsActivity$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$9$lambda$8$lambda$7;
                    onCreate$lambda$9$lambda$8$lambda$7 = RequiredActionsActivity.onCreate$lambda$9$lambda$8$lambda$7(RequiredActionsActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$9$lambda$8$lambda$7;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$9$lambda$8$lambda$7(final RequiredActionsActivity requiredActionsActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2362L43,57@2447L28,58@2535L29,54@2234L362:RequiredActionsActivity.kt#ffk6nx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1773893898, i, -1, "com.moneyfarm.sections.requiredactions.RequiredActionsActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (RequiredActionsActivity.kt:54)");
            }
            String toolbarTitle = requiredActionsActivity.getViewModel().getToolbarTitle();
            ComposerKt.sourceInformationMarkerStart(composer, 389985505, "CC(remember):RequiredActionsActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(requiredActionsActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.requiredactions.RequiredActionsActivity$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreate$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3;
                        onCreate$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3 = RequiredActionsActivity.onCreate$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(RequiredActionsActivity.this);
                        return onCreate$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0 function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 389988210, "CC(remember):RequiredActionsActivity.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(requiredActionsActivity);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.requiredactions.RequiredActionsActivity$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreate$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                        onCreate$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5 = RequiredActionsActivity.onCreate$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(RequiredActionsActivity.this);
                        return onCreate$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RequiredActionsKt.RequiredActions(toolbarTitle, function0, (Function0) rememberedValue2, (RequiredActionsViewModel.UiState) FlowExtKt.collectAsStateWithLifecycle(requiredActionsActivity.getViewModel().getActionsFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7).getValue(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$9$lambda$8$lambda$7$lambda$4$lambda$3(RequiredActionsActivity requiredActionsActivity) {
        requiredActionsActivity.getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$9$lambda$8$lambda$7$lambda$6$lambda$5(RequiredActionsActivity requiredActionsActivity) {
        requiredActionsActivity.getViewModel().fetchActions();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$10(RequiredActionsActivity requiredActionsActivity, MfViewModel.ActivityEvent activityEvent) {
        if (!(activityEvent instanceof MfViewModel.ActivityEvent.FinishActivity)) {
            throw new NoWhenBranchMatchedException();
        }
        requiredActionsActivity.finish();
        return Unit.INSTANCE;
    }

    /* compiled from: RequiredActionsActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/requiredactions/RequiredActionsActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) RequiredActionsActivity.class));
            }
        }
    }
}
