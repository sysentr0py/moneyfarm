package com.moneyfarm.sections.discoverisa;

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

/* compiled from: DiscoverIsaActivity.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u0017B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\u000eX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000eX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/discoverisa/DiscoverIsaActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "Lcom/moneyfarm/core/facilities/tracking/ITrackableScreen;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "viewModel", "Lcom/moneyfarm/sections/discoverisa/DiscoverIsaViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/discoverisa/DiscoverIsaViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "restoreSavedInstanceState", "", "getRestoreSavedInstanceState", "()Z", "edgeToEdgeContent", "getEdgeToEdgeContent", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DiscoverIsaActivity extends MfAbsPinActivity implements ITrackableScreen {
    private final boolean edgeToEdgeContent;
    private final boolean restoreSavedInstanceState;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoverIsaActivity() {
        final DiscoverIsaActivity discoverIsaActivity = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<DiscoverIsaViewModel>() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v3, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.discoverisa.DiscoverIsaViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final DiscoverIsaViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier2 = qualifier;
                Function0 function0 = objArr;
                Function0 function02 = objArr2;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function0 == null || (defaultViewModelCreationExtras = (CreationExtras) function0.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(DiscoverIsaViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(componentActivity), function02, 4, null);
            }
        });
        this.restoreSavedInstanceState = true;
        this.edgeToEdgeContent = true;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.RequiredActions;
    }

    private final DiscoverIsaViewModel getViewModel() {
        return (DiscoverIsaViewModel) this.viewModel.getValue();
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
        getViewModel().getAppRouterNavigationLiveEvent().observe(this, new DiscoverIsaActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onCreate$lambda$0;
                onCreate$lambda$0 = DiscoverIsaActivity.onCreate$lambda$0(DiscoverIsaActivity.this, (AppRoute.RouteTo) obj);
                return onCreate$lambda$0;
            }
        }));
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.mainContent);
        ComposeView composeView = new ComposeView(this, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(148230786, true, new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onCreate$lambda$5$lambda$4;
                onCreate$lambda$5$lambda$4 = DiscoverIsaActivity.onCreate$lambda$5$lambda$4(DiscoverIsaActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                return onCreate$lambda$5$lambda$4;
            }
        }));
        frameLayout.addView(composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(DiscoverIsaActivity discoverIsaActivity, AppRoute.RouteTo routeTo) {
        Intrinsics.checkNotNull(routeTo);
        AppRouter.navigateTo$default(discoverIsaActivity.getAppRouter(), discoverIsaActivity, routeTo, false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$5$lambda$4(final DiscoverIsaActivity discoverIsaActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C36@1394L336,36@1379L351:DiscoverIsaActivity.kt#w8ladp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(148230786, i, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsaActivity.onCreate.<anonymous>.<anonymous> (DiscoverIsaActivity.kt:36)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(531325318, true, new Function2() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onCreate$lambda$5$lambda$4$lambda$3;
                    onCreate$lambda$5$lambda$4$lambda$3 = DiscoverIsaActivity.onCreate$lambda$5$lambda$4$lambda$3(DiscoverIsaActivity.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onCreate$lambda$5$lambda$4$lambda$3;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$5$lambda$4$lambda$3(final DiscoverIsaActivity discoverIsaActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C39@1544L43,40@1647L29,37@1420L288:DiscoverIsaActivity.kt#w8ladp");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(531325318, i, -1, "com.moneyfarm.sections.discoverisa.DiscoverIsaActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (DiscoverIsaActivity.kt:37)");
            }
            String toolbarTitle = discoverIsaActivity.getViewModel().getToolbarTitle();
            ComposerKt.sourceInformationMarkerStart(composer, -497472783, "CC(remember):DiscoverIsaActivity.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(discoverIsaActivity);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.discoverisa.DiscoverIsaActivity$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onCreate$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                        onCreate$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1 = DiscoverIsaActivity.onCreate$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(DiscoverIsaActivity.this);
                        return onCreate$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            DiscoverIsaKt.DiscoverIsa(toolbarTitle, (Function0) rememberedValue, (UiState) FlowExtKt.collectAsStateWithLifecycle(discoverIsaActivity.getViewModel().getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7).getValue(), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$5$lambda$4$lambda$3$lambda$2$lambda$1(DiscoverIsaActivity discoverIsaActivity) {
        discoverIsaActivity.getOnBackPressedDispatcher().onBackPressed();
        return Unit.INSTANCE;
    }

    /* compiled from: DiscoverIsaActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/discoverisa/DiscoverIsaActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) DiscoverIsaActivity.class));
            }
        }
    }
}
