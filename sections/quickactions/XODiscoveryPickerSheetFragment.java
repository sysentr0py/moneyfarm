package com.moneyfarm.sections.quickactions;

import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.adjust.sdk.Constants;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.components.MfBottomSheetFragment;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.quickactions.XODiscoveryPickerUIModel;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: XODiscoveryPickerSheetFragment.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010 \u001a\u00020!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012¨\u0006#²\u0006\f\u0010$\u001a\u0004\u0018\u00010%X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerSheetFragment;", "Lcom/moneyfarm/ds/components/MfBottomSheetFragment;", "<init>", "()V", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "getAppRouter", "()Lcom/moneyfarm/ds/delegators/AppRouter;", "appRouter$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerSheetViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerSheetViewModel;", "viewModel$delegate", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "getTrackers", "()Lcom/moneyfarm/core/facilities/tracking/Trackers;", "trackers$delegate", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "onCreateDialog", "Landroid/app/Dialog;", "Companion", "app_playStoreRelease", "uiState", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel;"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XODiscoveryPickerSheetFragment extends MfBottomSheetFragment {

    /* renamed from: appRouter$delegate, reason: from kotlin metadata */
    private final Lazy appRouter;

    /* renamed from: trackers$delegate, reason: from kotlin metadata */
    private final Lazy trackers;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public XODiscoveryPickerSheetFragment() {
        final XODiscoveryPickerSheetFragment xODiscoveryPickerSheetFragment = this;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.appRouter = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<AppRouter>() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragment$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.moneyfarm.ds.delegators.AppRouter] */
            @Override // kotlin.jvm.functions.Function0
            public final AppRouter invoke() {
                ComponentCallbacks componentCallbacks = xODiscoveryPickerSheetFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AppRouter.class), qualifier, objArr);
            }
        });
        final XODiscoveryPickerSheetFragment xODiscoveryPickerSheetFragment2 = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier2 = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<XODiscoveryPickerSheetViewModel>() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final XODiscoveryPickerSheetViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier3 = qualifier2;
                Function0 function04 = function0;
                Function0 function05 = function02;
                Function0 function06 = function03;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(XODiscoveryPickerSheetViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier3, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        LazyThreadSafetyMode lazyThreadSafetyMode2 = LazyThreadSafetyMode.SYNCHRONIZED;
        final Object[] objArr2 = 0 == true ? 1 : 0;
        final Object[] objArr3 = 0 == true ? 1 : 0;
        this.trackers = LazyKt.lazy(lazyThreadSafetyMode2, (Function0) new Function0<Trackers>() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragment$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.facilities.tracking.Trackers, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final Trackers invoke() {
                ComponentCallbacks componentCallbacks = xODiscoveryPickerSheetFragment;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Trackers.class), objArr2, objArr3);
            }
        });
    }

    private final AppRouter getAppRouter() {
        return (AppRouter) this.appRouter.getValue();
    }

    private final XODiscoveryPickerSheetViewModel getViewModel() {
        return (XODiscoveryPickerSheetViewModel) this.viewModel.getValue();
    }

    private final Trackers getTrackers() {
        return (Trackers) this.trackers.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public ComposeView onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = inflater.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        return composeView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-1251910056, true, new Function2() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$4;
                onViewCreated$lambda$4 = XODiscoveryPickerSheetFragment.onViewCreated$lambda$4(XODiscoveryPickerSheetFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$4;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4(final XODiscoveryPickerSheetFragment xODiscoveryPickerSheetFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C58@2737L29,60@2824L182,60@2780L226:XODiscoveryPickerSheetFragment.kt#fgoeut");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1251910056, i, -1, "com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragment.onViewCreated.<anonymous> (XODiscoveryPickerSheetFragment.kt:58)");
            }
            XODiscoveryPickerUIModel onViewCreated$lambda$4$lambda$1 = onViewCreated$lambda$4$lambda$1(FlowExtKt.collectAsStateWithLifecycle(xODiscoveryPickerSheetFragment.getViewModel().getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7));
            ComposerKt.sourceInformationMarkerStart(composer, -494716338, "CC(remember):XODiscoveryPickerSheetFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(xODiscoveryPickerSheetFragment) | composer.changedInstance(view);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetFragment$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit onViewCreated$lambda$4$lambda$3$lambda$2;
                        onViewCreated$lambda$4$lambda$3$lambda$2 = XODiscoveryPickerSheetFragment.onViewCreated$lambda$4$lambda$3$lambda$2(XODiscoveryPickerSheetFragment.this, view, (AppRoute) obj, (ITrackableEvent) obj2);
                        return onViewCreated$lambda$4$lambda$3$lambda$2;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            XODiscoveryPickerSheetFragmentKt.access$ShareInvestingDiscoveryPickerSheet(onViewCreated$lambda$4$lambda$1, (Function2) rememberedValue, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$4$lambda$3$lambda$2(XODiscoveryPickerSheetFragment xODiscoveryPickerSheetFragment, View view, AppRoute route, ITrackableEvent iTrackableEvent) {
        Intrinsics.checkNotNullParameter(route, "route");
        AppRouter.navigateTo$default(xODiscoveryPickerSheetFragment.getAppRouter(), ((ComposeView) view).getContext(), route, false, 4, null);
        if (iTrackableEvent != null) {
            xODiscoveryPickerSheetFragment.getTrackers().trackEvent(iTrackableEvent);
        }
        xODiscoveryPickerSheetFragment.dismiss();
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.ds.components.MfBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        BottomSheetDialog bottomSheetDialog = onCreateDialog instanceof BottomSheetDialog ? (BottomSheetDialog) onCreateDialog : null;
        if (bottomSheetDialog != null) {
            isNotAttached.disableCollapsedState(bottomSheetDialog);
        }
        return onCreateDialog;
    }

    /* compiled from: XODiscoveryPickerSheetFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerSheetFragment$Companion;", "", "<init>", "()V", "PickerPlaceholderItems", "", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item;", "getPickerPlaceholderItems$annotations", "getPickerPlaceholderItems", "()Ljava/util/List;", "newInstance", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerSheetFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getPickerPlaceholderItems$annotations() {
        }

        private Companion() {
        }

        public final List<XODiscoveryPickerUIModel.Item> getPickerPlaceholderItems() {
            XODiscoveryPickerUIModel.Item.Portfolio portfolio = new XODiscoveryPickerUIModel.Item.Portfolio(StringsKt.repeat(StringUtils.SPACE, 35), "", "", MfSSmithersKey.INSTANCE.m17584getUndefinedJxLJQgU(), new LiveDataResult.Loading(false, null, 3, null), null);
            return CollectionsKt.listOf((Object[]) new XODiscoveryPickerUIModel.Item.Portfolio[]{portfolio, portfolio});
        }

        public final XODiscoveryPickerSheetFragment newInstance() {
            return new XODiscoveryPickerSheetFragment();
        }
    }

    private static final XODiscoveryPickerUIModel onViewCreated$lambda$4$lambda$1(State<XODiscoveryPickerUIModel> state) {
        return state.getValue();
    }
}
