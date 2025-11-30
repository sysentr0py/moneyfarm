package com.moneyfarm.sections.packages;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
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
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.ScreenPackagesBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.packages.composables.PackagesContentKt;
import com.moneyfarm.sections.packages.models.PackagesContentUiState;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: PackagesFragment.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u001a\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0012\u0010\u001b\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e²\u0006\u0010\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020#X\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020#X\u008a\u0084\u0002"}, d2 = {"Lcom/moneyfarm/sections/packages/PackagesFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "binding", "Lcom/moneyfarm/databinding/ScreenPackagesBinding;", "viewModel", "Lcom/moneyfarm/sections/packages/PackagesViewModel;", "getViewModel", "()Lcom/moneyfarm/sections/packages/PackagesViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "contactUsBottomSheet", "Lcom/moneyfarm/sections/contacts/ContactUsBottomSheet;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "customizeToolbar", "toolbar", "Landroidx/appcompat/widget/Toolbar;", "app_playStoreRelease", "state", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/packages/models/PackagesContentUiState;", "loading", "", "error"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PackagesFragment extends MfAbsFragment {
    public static final int $stable = 8;
    private ScreenPackagesBinding binding;
    private final ContactUsBottomSheet contactUsBottomSheet;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public PackagesFragment() {
        final PackagesFragment packagesFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.packages.PackagesFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<PackagesViewModel>() { // from class: com.moneyfarm.sections.packages.PackagesFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.packages.PackagesViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final PackagesViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                Fragment fragment = Fragment.this;
                Qualifier qualifier2 = qualifier;
                Function0 function04 = function0;
                Function0 function05 = function02;
                Function0 function06 = function03;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                }
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(PackagesViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.contactUsBottomSheet = new ContactUsBottomSheet(ContactUsBottomSheet.Holder.Generic);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PackagesViewModel getViewModel() {
        return (PackagesViewModel) this.viewModel.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenPackagesBinding inflate = ScreenPackagesBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNull(inflate);
        this.binding = inflate;
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return onInflateView(root);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        customizeToolbar(getToolbar());
        ScreenPackagesBinding screenPackagesBinding = null;
        MfAbsFragment.setupToolbar$default(this, getViewModel().getTitle(), false, 2, null);
        ScreenPackagesBinding screenPackagesBinding2 = this.binding;
        if (screenPackagesBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenPackagesBinding = screenPackagesBinding2;
        }
        final ComposeView composeView = screenPackagesBinding.packagesContainer;
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(750328479, true, new Function2() { // from class: com.moneyfarm.sections.packages.PackagesFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$19$lambda$18;
                onViewCreated$lambda$19$lambda$18 = PackagesFragment.onViewCreated$lambda$19$lambda$18(PackagesFragment.this, composeView, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$19$lambda$18;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$19$lambda$18(final PackagesFragment packagesFragment, final ComposeView composeView, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2273L29,57@2334L63,58@2427L105,60@2574L59,60@2550L83,64@2673L413,64@2651L435,88@3760L65,88@3739L86:PackagesFragment.kt#c1a9c8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(750328479, i, -1, "com.moneyfarm.sections.packages.PackagesFragment.onViewCreated.<anonymous>.<anonymous> (PackagesFragment.kt:56)");
            }
            final State collectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(packagesFragment.getViewModel().getUiStateFlow(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composer, 0, 7);
            ComposerKt.sourceInformationMarkerStart(composer, -488833698, "CC(remember):PackagesFragment.kt#9igjgp");
            Object rememberedValue = composer.rememberedValue();
            if (rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.packages.PackagesFragment$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean onViewCreated$lambda$19$lambda$18$lambda$3$lambda$2;
                        onViewCreated$lambda$19$lambda$18$lambda$3$lambda$2 = PackagesFragment.onViewCreated$lambda$19$lambda$18$lambda$3$lambda$2(State.this);
                        return Boolean.valueOf(onViewCreated$lambda$19$lambda$18$lambda$3$lambda$2);
                    }
                });
                composer.updateRememberedValue(rememberedValue);
            }
            State state = (State) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -488830680, "CC(remember):PackagesFragment.kt#9igjgp");
            Object rememberedValue2 = composer.rememberedValue();
            if (rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = SnapshotStateKt.derivedStateOf(new Function0() { // from class: com.moneyfarm.sections.packages.PackagesFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        boolean onViewCreated$lambda$19$lambda$18$lambda$6$lambda$5;
                        onViewCreated$lambda$19$lambda$18$lambda$6$lambda$5 = PackagesFragment.onViewCreated$lambda$19$lambda$18$lambda$6$lambda$5(State.this);
                        return Boolean.valueOf(onViewCreated$lambda$19$lambda$18$lambda$6$lambda$5);
                    }
                });
                composer.updateRememberedValue(rememberedValue2);
            }
            State state2 = (State) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean valueOf = Boolean.valueOf(onViewCreated$lambda$19$lambda$18$lambda$4(state));
            ComposerKt.sourceInformationMarkerStart(composer, -488826022, "CC(remember):PackagesFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(packagesFragment);
            PackagesFragment$onViewCreated$1$1$1$1 rememberedValue3 = composer.rememberedValue();
            if (changedInstance || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new PackagesFragment$onViewCreated$1$1$1$1(packagesFragment, state, null);
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(valueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue3, composer, 0);
            Boolean valueOf2 = Boolean.valueOf(onViewCreated$lambda$19$lambda$18$lambda$7(state2));
            ComposerKt.sourceInformationMarkerStart(composer, -488822500, "CC(remember):PackagesFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(packagesFragment);
            PackagesFragment$onViewCreated$1$1$2$1 rememberedValue4 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new PackagesFragment$onViewCreated$1$1$2$1(packagesFragment, state2, null);
                composer.updateRememberedValue(rememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(valueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue4, composer, 0);
            LiveDataResult<PackagesContentUiState> onViewCreated$lambda$19$lambda$18$lambda$1 = onViewCreated$lambda$19$lambda$18$lambda$1(collectAsStateWithLifecycle);
            final LiveDataResult.Success success = onViewCreated$lambda$19$lambda$18$lambda$1 instanceof LiveDataResult.Success ? (LiveDataResult.Success) onViewCreated$lambda$19$lambda$18$lambda$1 : null;
            if (success == null) {
                composer.startReplaceGroup(2026840157);
            } else {
                composer.startReplaceGroup(2026840158);
                ComposerKt.sourceInformation(composer, "*76@3181L522,76@3166L537");
                MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-2019710975, true, new Function2() { // from class: com.moneyfarm.sections.packages.PackagesFragment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15;
                        onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15 = PackagesFragment.onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15(LiveDataResult.Success.this, packagesFragment, composeView, (Composer) obj, ((Integer) obj2).intValue());
                        return onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15;
                    }
                }, composer, 54), composer, 24576, 15);
            }
            composer.endReplaceGroup();
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -488788064, "CC(remember):PackagesFragment.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(packagesFragment);
            PackagesFragment$onViewCreated$1$1$4$1 rememberedValue5 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new PackagesFragment$onViewCreated$1$1$4$1(packagesFragment, null);
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue5, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$19$lambda$18$lambda$3$lambda$2(State state) {
        return onViewCreated$lambda$19$lambda$18$lambda$1(state) instanceof LiveDataResult.Loading;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$19$lambda$18$lambda$6$lambda$5(State state) {
        return (onViewCreated$lambda$19$lambda$18$lambda$1(state) instanceof LiveDataResult.Failure) || (onViewCreated$lambda$19$lambda$18$lambda$1(state) instanceof LiveDataResult.ErrorException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15(final LiveDataResult.Success success, final PackagesFragment packagesFragment, final ComposeView composeView, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C77@3223L458,77@3207L474:PackagesFragment.kt#c1a9c8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2019710975, i, -1, "com.moneyfarm.sections.packages.PackagesFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackagesFragment.kt:77)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1837433567, true, new Function2() { // from class: com.moneyfarm.sections.packages.PackagesFragment$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14;
                    onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14 = PackagesFragment.onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14(LiveDataResult.Success.this, packagesFragment, composeView, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14(LiveDataResult.Success success, final PackagesFragment packagesFragment, final ComposeView composeView, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C81@3442L53,82@3542L83,78@3253L402:PackagesFragment.kt#c1a9c8");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1837433567, i, -1, "com.moneyfarm.sections.packages.PackagesFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackagesFragment.kt:78)");
            }
            PackagesContentUiState packagesContentUiState = (PackagesContentUiState) success.getData();
            Modifier fillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -542092170, "CC(remember):PackagesFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(packagesFragment);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function2() { // from class: com.moneyfarm.sections.packages.PackagesFragment$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14$lambda$11$lambda$10;
                        onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14$lambda$11$lambda$10 = PackagesFragment.onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14$lambda$11$lambda$10(PackagesFragment.this, (String) obj, (String) obj2);
                        return onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14$lambda$11$lambda$10;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function2 function2 = (Function2) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -542088940, "CC(remember):PackagesFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(composeView);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function1() { // from class: com.moneyfarm.sections.packages.PackagesFragment$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12;
                        onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12 = PackagesFragment.onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12(ComposeView.this, (String) obj);
                        return onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            PackagesContentKt.PackagesContent(packagesContentUiState, fillMaxSize$default, function2, (Function1) rememberedValue2, composer, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14$lambda$11$lambda$10(PackagesFragment packagesFragment, String title, String markdown) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        isNotAttached.showInfoSheet(packagesFragment, title, markdown);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$19$lambda$18$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12(ComposeView composeView, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        CommonUtils.Companion companion = CommonUtils.INSTANCE;
        Context context = composeView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommonUtils.Companion.startUrlCustomTab$default(companion, context, url, false, false, true, 0L, 44, null);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.MfAbsFragment
    public void customizeToolbar(final Toolbar toolbar) {
        super.customizeToolbar(toolbar);
        if (toolbar != null) {
            toolbar.inflateMenu(R.menu.talk_to_us_menu);
            MenuItem findItem = toolbar.getMenu().findItem(R.id.action_talk_to_us);
            ContactUsBottomSheet contactUsBottomSheet = this.contactUsBottomSheet;
            Context context = toolbar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            contactUsBottomSheet.bind(context, findItem);
            toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.packages.PackagesFragment$$ExternalSyntheticLambda5
                @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                public final boolean onMenuItemClick(MenuItem menuItem) {
                    boolean customizeToolbar$lambda$22$lambda$21;
                    customizeToolbar$lambda$22$lambda$21 = PackagesFragment.customizeToolbar$lambda$22$lambda$21(PackagesFragment.this, toolbar, menuItem);
                    return customizeToolbar$lambda$22$lambda$21;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean customizeToolbar$lambda$22$lambda$21(PackagesFragment packagesFragment, Toolbar toolbar, MenuItem menuItem) {
        ContactUsBottomSheet contactUsBottomSheet = packagesFragment.contactUsBottomSheet;
        Context context = toolbar.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return contactUsBottomSheet.handleMenuItem(context, menuItem.getItemId());
    }

    private static final LiveDataResult<PackagesContentUiState> onViewCreated$lambda$19$lambda$18$lambda$1(State<? extends LiveDataResult<PackagesContentUiState>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$19$lambda$18$lambda$4(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onViewCreated$lambda$19$lambda$18$lambda$7(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
