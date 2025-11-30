package com.moneyfarm.sections.stories;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.moneyfarm.ds.components.MfBottomSheetFragment;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.stories.IStoriesContentTracking;
import com.moneyfarm.sections.stories.StoriesContentType;
import com.moneyfarm.sections.stories.StoriesContentUIModel;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: StoriesBottomSheetFragment.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0016\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u000b\u001a\u00020\fJ\f\u0010\"\u001a\u00020#*\u00020\fH\u0007R!\u0010\u0004\u001a\u00020\u00058FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/stories/StoriesBottomSheetFragment;", "Lcom/moneyfarm/ds/components/MfBottomSheetFragment;", "<init>", "()V", "viewModel", "Lcom/moneyfarm/sections/stories/StoriesBottomSheetViewModel;", "getViewModel$annotations", "getViewModel", "()Lcom/moneyfarm/sections/stories/StoriesBottomSheetViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "type", "Lcom/moneyfarm/sections/stories/StoriesContentType;", "edgeToEdgeContent", "", "getEdgeToEdgeContent", "()Z", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateDialog", "Landroid/app/Dialog;", "onViewCreated", "", "view", "Landroid/view/View;", "show", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "toContent", "Lcom/moneyfarm/sections/stories/StoriesContentUIModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class StoriesBottomSheetFragment extends MfBottomSheetFragment {
    public static final int $stable = 8;
    private final boolean edgeToEdgeContent;
    private StoriesContentType type;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public static /* synthetic */ void getViewModel$annotations() {
    }

    public StoriesBottomSheetFragment() {
        final StoriesBottomSheetFragment storiesBottomSheetFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        final Qualifier qualifier = null;
        final Function0 function02 = null;
        final Function0 function03 = null;
        this.viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<StoriesBottomSheetViewModel>() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.stories.StoriesBottomSheetViewModel, androidx.lifecycle.ViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final StoriesBottomSheetViewModel invoke() {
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
                return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(StoriesBottomSheetViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
            }
        });
        this.edgeToEdgeContent = true;
    }

    public final StoriesBottomSheetViewModel getViewModel() {
        return (StoriesBottomSheetViewModel) this.viewModel.getValue();
    }

    @Override // com.moneyfarm.ds.components.MfBottomSheetFragment
    protected boolean getEdgeToEdgeContent() {
        return this.edgeToEdgeContent;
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

    @Override // com.moneyfarm.ds.components.MfBottomSheetFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog onCreateDialog = super.onCreateDialog(savedInstanceState);
        BottomSheetDialog bottomSheetDialog = onCreateDialog instanceof BottomSheetDialog ? (BottomSheetDialog) onCreateDialog : null;
        if (bottomSheetDialog != null) {
            bottomSheetDialog.setDismissWithAnimation(true);
            bottomSheetDialog.getBehavior().setDraggable(false);
            isNotAttached.disableCollapsedState(bottomSheetDialog);
        }
        return onCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        StoriesBottomSheetViewModel viewModel = getViewModel();
        StoriesContentType storiesContentType = this.type;
        if (storiesContentType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
            storiesContentType = null;
        }
        viewModel.setData(toContent(storiesContentType));
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(1251758815, true, new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$14;
                onViewCreated$lambda$14 = StoriesBottomSheetFragment.onViewCreated$lambda$14(StoriesBottomSheetFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$14;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14(final StoriesBottomSheetFragment storiesBottomSheetFragment, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C44@1710L787,44@1695L802:StoriesBottomSheetFragment.kt#xgrwfc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1251758815, i, -1, "com.moneyfarm.sections.stories.StoriesBottomSheetFragment.onViewCreated.<anonymous> (StoriesBottomSheetFragment.kt:44)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1908708637, true, new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$14$lambda$13;
                    onViewCreated$lambda$14$lambda$13 = StoriesBottomSheetFragment.onViewCreated$lambda$14$lambda$13(StoriesBottomSheetFragment.this, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$14$lambda$13;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14$lambda$13(final StoriesBottomSheetFragment storiesBottomSheetFragment, Composer composer, int i) {
        StoriesContentUIModel.Hint hint;
        ComposerKt.sourceInformation(composer, "C57@2257L13,58@2306L37,59@2379L25,60@2440L25,45@1728L755:StoriesBottomSheetFragment.kt#xgrwfc");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1908708637, i, -1, "com.moneyfarm.sections.stories.StoriesBottomSheetFragment.onViewCreated.<anonymous>.<anonymous> (StoriesBottomSheetFragment.kt:45)");
            }
            StoriesContentUIModel data = storiesBottomSheetFragment.getViewModel().getData();
            if (storiesBottomSheetFragment.getViewModel().isHintEnabled()) {
                composer.startReplaceGroup(-1266817687);
                ComposerKt.sourceInformation(composer, "51@2066L79");
                String hintPrevLabel = storiesBottomSheetFragment.getViewModel().getHintPrevLabel();
                String hintNextLabel = storiesBottomSheetFragment.getViewModel().getHintNextLabel();
                ComposerKt.sourceInformationMarkerStart(composer, -317953294, "CC(remember):StoriesBottomSheetFragment.kt#9igjgp");
                boolean changedInstance = composer.changedInstance(storiesBottomSheetFragment);
                Object rememberedValue = composer.rememberedValue();
                if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    rememberedValue = new Function0() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetFragment$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit onViewCreated$lambda$14$lambda$13$lambda$4$lambda$3;
                            onViewCreated$lambda$14$lambda$13$lambda$4$lambda$3 = StoriesBottomSheetFragment.onViewCreated$lambda$14$lambda$13$lambda$4$lambda$3(StoriesBottomSheetFragment.this);
                            return onViewCreated$lambda$14$lambda$13$lambda$4$lambda$3;
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                hint = new StoriesContentUIModel.Hint(hintPrevLabel, hintNextLabel, (Function0) rememberedValue);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1266512213);
                composer.endReplaceGroup();
                hint = null;
            }
            ComposerKt.sourceInformationMarkerStart(composer, -317947248, "CC(remember):StoriesBottomSheetFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(storiesBottomSheetFragment);
            Object rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new Function0() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetFragment$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$14$lambda$13$lambda$6$lambda$5;
                        onViewCreated$lambda$14$lambda$13$lambda$6$lambda$5 = StoriesBottomSheetFragment.onViewCreated$lambda$14$lambda$13$lambda$6$lambda$5(StoriesBottomSheetFragment.this);
                        return onViewCreated$lambda$14$lambda$13$lambda$6$lambda$5;
                    }
                };
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0 function0 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -317945656, "CC(remember):StoriesBottomSheetFragment.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(storiesBottomSheetFragment);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function1() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetFragment$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit onViewCreated$lambda$14$lambda$13$lambda$8$lambda$7;
                        onViewCreated$lambda$14$lambda$13$lambda$8$lambda$7 = StoriesBottomSheetFragment.onViewCreated$lambda$14$lambda$13$lambda$8$lambda$7(StoriesBottomSheetFragment.this, ((Integer) obj).intValue());
                        return onViewCreated$lambda$14$lambda$13$lambda$8$lambda$7;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            Function1 function1 = (Function1) rememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -317943332, "CC(remember):StoriesBottomSheetFragment.kt#9igjgp");
            boolean changedInstance4 = composer.changedInstance(storiesBottomSheetFragment);
            Object rememberedValue4 = composer.rememberedValue();
            if (changedInstance4 || rememberedValue4 == Composer.INSTANCE.getEmpty()) {
                rememberedValue4 = new Function0() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetFragment$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$14$lambda$13$lambda$10$lambda$9;
                        onViewCreated$lambda$14$lambda$13$lambda$10$lambda$9 = StoriesBottomSheetFragment.onViewCreated$lambda$14$lambda$13$lambda$10$lambda$9(StoriesBottomSheetFragment.this);
                        return onViewCreated$lambda$14$lambda$13$lambda$10$lambda$9;
                    }
                };
                composer.updateRememberedValue(rememberedValue4);
            }
            Function0 function02 = (Function0) rememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -317941380, "CC(remember):StoriesBottomSheetFragment.kt#9igjgp");
            boolean changedInstance5 = composer.changedInstance(storiesBottomSheetFragment);
            Object rememberedValue5 = composer.rememberedValue();
            if (changedInstance5 || rememberedValue5 == Composer.INSTANCE.getEmpty()) {
                rememberedValue5 = new Function0() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetFragment$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11;
                        onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11 = StoriesBottomSheetFragment.onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11(StoriesBottomSheetFragment.this);
                        return onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11;
                    }
                };
                composer.updateRememberedValue(rememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            StoriesBottomSheetContentKt.StoriesBottomSheetContent(data, hint, function0, function1, function02, (Function0) rememberedValue5, null, 0, composer, 0, 192);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14$lambda$13$lambda$4$lambda$3(StoriesBottomSheetFragment storiesBottomSheetFragment) {
        storiesBottomSheetFragment.getViewModel().disableHint();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14$lambda$13$lambda$6$lambda$5(StoriesBottomSheetFragment storiesBottomSheetFragment) {
        storiesBottomSheetFragment.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14$lambda$13$lambda$8$lambda$7(StoriesBottomSheetFragment storiesBottomSheetFragment, int i) {
        storiesBottomSheetFragment.getViewModel().trackStep(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14$lambda$13$lambda$10$lambda$9(StoriesBottomSheetFragment storiesBottomSheetFragment) {
        storiesBottomSheetFragment.getViewModel().trackNext();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$14$lambda$13$lambda$12$lambda$11(StoriesBottomSheetFragment storiesBottomSheetFragment) {
        storiesBottomSheetFragment.getViewModel().trackPrev();
        return Unit.INSTANCE;
    }

    public final void show(FragmentManager fragmentManager, StoriesContentType type) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        super.show(fragmentManager, Reflection.getOrCreateKotlinClass(type.getClass()).getSimpleName());
    }

    public final StoriesContentUIModel toContent(StoriesContentType storiesContentType) {
        Intrinsics.checkNotNullParameter(storiesContentType, "<this>");
        Function2<? super AppRoute, ? super IStoriesContentTracking.CTA, Unit> function2 = new Function2() { // from class: com.moneyfarm.sections.stories.StoriesBottomSheetFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit content$lambda$18$lambda$17;
                content$lambda$18$lambda$17 = StoriesBottomSheetFragment.toContent$lambda$18$lambda$17(StoriesBottomSheetFragment.this, (AppRoute) obj, (IStoriesContentTracking.CTA) obj2);
                return content$lambda$18$lambda$17;
            }
        };
        if (storiesContentType instanceof StoriesContentType.AdviceAndExecution) {
            StoriesContentUIModel.Companion companion = StoriesContentUIModel.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            return companion.m20905adviceAndExecution8KfIkq4(requireContext, ((StoriesContentType.AdviceAndExecution) storiesContentType).m20899unboximpl(), function2);
        }
        if (storiesContentType instanceof StoriesContentType.Esg) {
            StoriesContentUIModel.Companion companion2 = StoriesContentUIModel.INSTANCE;
            Context requireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext2, "requireContext(...)");
            return companion2.esg(requireContext2, this, function2);
        }
        if (storiesContentType instanceof StoriesContentType.IsaCash) {
            StoriesContentUIModel.Companion companion3 = StoriesContentUIModel.INSTANCE;
            Context requireContext3 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext3, "requireContext(...)");
            return companion3.isaCash(requireContext3, function2);
        }
        if (storiesContentType instanceof StoriesContentType.Jisa) {
            StoriesContentUIModel.Companion companion4 = StoriesContentUIModel.INSTANCE;
            Context requireContext4 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext4, "requireContext(...)");
            return companion4.jisa(requireContext4, function2);
        }
        if (storiesContentType instanceof StoriesContentType.LifeInsurance) {
            StoriesContentUIModel.Companion companion5 = StoriesContentUIModel.INSTANCE;
            Context requireContext5 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext5, "requireContext(...)");
            return companion5.lifeInsurance(requireContext5, (StoriesContentType.LifeInsurance) storiesContentType, function2);
        }
        if (storiesContentType instanceof StoriesContentType.LiquidityPlus) {
            StoriesContentUIModel.Companion companion6 = StoriesContentUIModel.INSTANCE;
            Context requireContext6 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext6, "requireContext(...)");
            return companion6.liquidityPlus(requireContext6, (StoriesContentType.LiquidityPlus) storiesContentType, function2);
        }
        if (storiesContentType instanceof StoriesContentType.RecurringInvestment) {
            StoriesContentUIModel.Companion companion7 = StoriesContentUIModel.INSTANCE;
            Context requireContext7 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext7, "requireContext(...)");
            return companion7.recurringInvestment(requireContext7, function2);
        }
        if (storiesContentType instanceof StoriesContentType.ShareInvesting) {
            StoriesContentUIModel.Companion companion8 = StoriesContentUIModel.INSTANCE;
            Context requireContext8 = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext8, "requireContext(...)");
            return companion8.shareInvesting(requireContext8, (StoriesContentType.ShareInvesting) storiesContentType, function2);
        }
        if (!(storiesContentType instanceof StoriesContentType.Thematics)) {
            throw new NoWhenBranchMatchedException();
        }
        StoriesContentUIModel.Companion companion9 = StoriesContentUIModel.INSTANCE;
        Context requireContext9 = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext9, "requireContext(...)");
        return companion9.thematics(requireContext9, (StoriesContentType.Thematics) storiesContentType, function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit toContent$lambda$18$lambda$17(StoriesBottomSheetFragment storiesBottomSheetFragment, AppRoute appRoute, IStoriesContentTracking.CTA cta) {
        if (cta != null) {
            storiesBottomSheetFragment.getViewModel().trackCta(cta);
        }
        if (appRoute != null) {
            storiesBottomSheetFragment.getViewModel().navigateTo(storiesBottomSheetFragment.getContext(), appRoute);
        }
        storiesBottomSheetFragment.dismissAllowingStateLoss();
        return Unit.INSTANCE;
    }
}
