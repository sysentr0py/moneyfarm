package com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.MenuKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.strings.SmithersContext;
import com.moneyfarm.core.strings.SmithersContextKt;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.UniconKt;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.CustomTabActivityOptions;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsuranceNavUtils;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.composable.LifeInsuranceCommon;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsuranceContractSignFragment.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 !2\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0002\u0010\u001fJ\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0002X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractSignFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepFragment;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "<init>", "()V", "viewModel", "getViewModel", "()Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "toolbarTitle", "", "getToolbarTitle", "()Ljava/lang/String;", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "onCreateView", "Landroidx/compose/ui/platform/ComposeView;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Landroid/view/View;", "launchSignatureLink", "()Lkotlin/Unit;", "showFirstanceInfo", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceContractSignFragment extends AbsLifeInsuranceStepFragment<AbsLifeInsuranceStepViewModel> {
    private final ActivityResultLauncher<Intent> launcher;
    private final AbsLifeInsuranceStepViewModel viewModel;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public LifeInsuranceContractSignFragment() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment$$ExternalSyntheticLambda3
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                LifeInsuranceContractSignFragment.launcher$lambda$1(LifeInsuranceContractSignFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.launcher = registerForActivityResult;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected AbsLifeInsuranceStepViewModel getViewModel() {
        return this.viewModel;
    }

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment
    protected String getToolbarTitle() {
        return isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14151getLifeInsuranceBreadcrumbsContractTitleJxLJQgU(), new MfSParam[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launcher$lambda$1(LifeInsuranceContractSignFragment lifeInsuranceContractSignFragment, ActivityResult it) {
        String id;
        Intrinsics.checkNotNullParameter(it, "it");
        LifeInsuranceEntity currentLifeInsuranceEntity = lifeInsuranceContractSignFragment.getParentViewModel().getCurrentLifeInsuranceEntity();
        if (currentLifeInsuranceEntity == null || (id = currentLifeInsuranceEntity.getId()) == null) {
            return;
        }
        lifeInsuranceContractSignFragment.goToRoute(new LifeInsurancePortfolioApplicationRoute.Contract.Confirm(id), new LifeInsuranceContractSignFragment$launcher$1$1$1(LifeInsuranceNavUtils.INSTANCE));
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.UnknownScreen;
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

    @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((ComposeView) view).setContent(ComposableLambdaKt.composableLambdaInstance(-1291542258, true, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit onViewCreated$lambda$10;
                onViewCreated$lambda$10 = LifeInsuranceContractSignFragment.onViewCreated$lambda$10(LifeInsuranceContractSignFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                return onViewCreated$lambda$10;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10(final LifeInsuranceContractSignFragment lifeInsuranceContractSignFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C75@3622L627,75@3607L642:LifeInsuranceContractSignFragment.kt#ieftdf");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1291542258, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment.onViewCreated.<anonymous> (LifeInsuranceContractSignFragment.kt:75)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-908447726, true, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$10$lambda$9;
                    onViewCreated$lambda$10$lambda$9 = LifeInsuranceContractSignFragment.onViewCreated$lambda$10$lambda$9(LifeInsuranceContractSignFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$10$lambda$9;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10$lambda$9(final LifeInsuranceContractSignFragment lifeInsuranceContractSignFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C76@3656L579,76@3640L595:LifeInsuranceContractSignFragment.kt#ieftdf");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-908447726, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment.onViewCreated.<anonymous>.<anonymous> (LifeInsuranceContractSignFragment.kt:76)");
            }
            SmithersContextKt.SmithersContext(null, ComposableLambdaKt.rememberComposableLambda(-1916037838, true, new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit onViewCreated$lambda$10$lambda$9$lambda$8;
                    onViewCreated$lambda$10$lambda$9$lambda$8 = LifeInsuranceContractSignFragment.onViewCreated$lambda$10$lambda$9$lambda$8(LifeInsuranceContractSignFragment.this, view, (Composer) obj, ((Integer) obj2).intValue());
                    return onViewCreated$lambda$10$lambda$9$lambda$8;
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8(final LifeInsuranceContractSignFragment lifeInsuranceContractSignFragment, final View view, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C78@3729L327,86@4101L21,87@4168L27,77@3678L539:LifeInsuranceContractSignFragment.kt#ieftdf");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1916037838, i, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment.onViewCreated.<anonymous>.<anonymous>.<anonymous> (LifeInsuranceContractSignFragment.kt:77)");
            }
            Companion companion = INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1228610329, "CC(remember):LifeInsuranceContractSignFragment.kt#9igjgp");
            boolean changedInstance = composer.changedInstance(lifeInsuranceContractSignFragment) | composer.changedInstance(view);
            Object rememberedValue = composer.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3;
                        onViewCreated$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3 = LifeInsuranceContractSignFragment.onViewCreated$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3(LifeInsuranceContractSignFragment.this, view);
                        return onViewCreated$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3;
                    }
                };
                composer.updateRememberedValue(rememberedValue);
            }
            Function0<Unit> function0 = (Function0) rememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1228621927, "CC(remember):LifeInsuranceContractSignFragment.kt#9igjgp");
            boolean changedInstance2 = composer.changedInstance(lifeInsuranceContractSignFragment);
            LifeInsuranceContractSignFragment$onViewCreated$1$1$1$2$1 rememberedValue2 = composer.rememberedValue();
            if (changedInstance2 || rememberedValue2 == Composer.INSTANCE.getEmpty()) {
                rememberedValue2 = new LifeInsuranceContractSignFragment$onViewCreated$1$1$1$2$1(lifeInsuranceContractSignFragment);
                composer.updateRememberedValue(rememberedValue2);
            }
            Function0<Unit> function02 = (Function0) rememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1228624077, "CC(remember):LifeInsuranceContractSignFragment.kt#9igjgp");
            boolean changedInstance3 = composer.changedInstance(lifeInsuranceContractSignFragment) | composer.changedInstance(view);
            Object rememberedValue3 = composer.rememberedValue();
            if (changedInstance3 || rememberedValue3 == Composer.INSTANCE.getEmpty()) {
                rememberedValue3 = new Function0() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                        onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6 = LifeInsuranceContractSignFragment.onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(LifeInsuranceContractSignFragment.this, view);
                        return onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6;
                    }
                };
                composer.updateRememberedValue(rememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            companion.PageContent(function0, function02, (Function0) rememberedValue3, composer, 3072);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$4$lambda$3(LifeInsuranceContractSignFragment lifeInsuranceContractSignFragment, View view) {
        AppRouter.navigateTo$default(lifeInsuranceContractSignFragment.getAppRouter(), ((ComposeView) view).getContext(), new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.LifeInsurance, null, null, false, 14, null), false, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$10$lambda$9$lambda$8$lambda$7$lambda$6(LifeInsuranceContractSignFragment lifeInsuranceContractSignFragment, View view) {
        lifeInsuranceContractSignFragment.showFirstanceInfo(view);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Unit launchSignatureLink() {
        LifeInsuranceEntity.Application application;
        String signatureUrl;
        LifeInsuranceEntity currentLifeInsuranceEntity = getParentViewModel().getCurrentLifeInsuranceEntity();
        if (currentLifeInsuranceEntity == null || (application = currentLifeInsuranceEntity.getApplication()) == null || (signatureUrl = application.getSignatureUrl()) == null) {
            return null;
        }
        CustomTabsIntent build = new CustomTabsIntent.Builder().build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        Intent intent = build.intent;
        intent.setData(Uri.parse(signatureUrl));
        trackEvent(new TrackableEvent.InsuranceSignatureSelected());
        this.launcher.launch(intent, new CustomTabActivityOptions(build));
        return Unit.INSTANCE;
    }

    private final void showFirstanceInfo(View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BottomSheetContent text = BottomSheetContent.setIcon$default(new BottomSheetContent(context), R.drawable.ic_firstance_logo, null, 2, null).setHeader(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14204x819e5012(), new MfSParam[0])).setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14203x583a3201(), new MfSParam[0]));
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(bottomSheetDialog.showEmpty(childFragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    /* compiled from: LifeInsuranceContractSignFragment.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/contract/LifeInsuranceContractSignFragment$Companion;", "", "<init>", "()V", "PageContent", "", "onContactUs", "Lkotlin/Function0;", "openContractSign", "openFirstanceInfo", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$2(Companion companion, Function0 function0, Function0 function02, Function0 function03, int i, Composer composer, int i2) {
            companion.PageContent(function0, function02, function03, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        private Companion() {
        }

        public final void PageContent(final Function0<Unit> onContactUs, final Function0<Unit> openContractSign, final Function0<Unit> openFirstanceInfo, Composer composer, final int i) {
            int i2;
            Intrinsics.checkNotNullParameter(onContactUs, "onContactUs");
            Intrinsics.checkNotNullParameter(openContractSign, "openContractSign");
            Intrinsics.checkNotNullParameter(openFirstanceInfo, "openFirstanceInfo");
            Composer startRestartGroup = composer.startRestartGroup(193542767);
            ComposerKt.sourceInformation(startRestartGroup, "C(PageContent)N(onContactUs,openContractSign,openFirstanceInfo)119@5540L7,128@6093L1387,121@5581L1913:LifeInsuranceContractSignFragment.kt#ieftdf");
            if ((i & 6) == 0) {
                i2 = (startRestartGroup.changedInstance(onContactUs) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= startRestartGroup.changedInstance(openContractSign) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                i2 |= startRestartGroup.changedInstance(openFirstanceInfo) ? 256 : 128;
            }
            if (!startRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
                startRestartGroup.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(193542767, i2, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment.Companion.PageContent (LifeInsuranceContractSignFragment.kt:118)");
                }
                ProvidableCompositionLocal<SmithersContext> localSmithers = SmithersContextKt.getLocalSmithers();
                ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object consume = startRestartGroup.consume(localSmithers);
                ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                final SmithersContext smithersContext = (SmithersContext) consume;
                int i3 = i2;
                LifeInsuranceCommon.INSTANCE.ExternalFormLaunchScreen(R.drawable.mf_contract_illustration, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14206getLifeInsuranceOnboardingPageContractSignTitleJxLJQgU(), new MfSParam[0]), smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14205getLifeInsuranceOnboardingPageContractSignMarkdownJxLJQgU(), new MfSParam[0]), onContactUs, smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14202xf604d04(), new MfSParam[0]), openContractSign, ComposableLambdaKt.rememberComposableLambda(672481888, true, new Function3() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment$Companion$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Unit PageContent$lambda$1;
                        PageContent$lambda$1 = LifeInsuranceContractSignFragment.Companion.PageContent$lambda$1(SmithersContext.this, openFirstanceInfo, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        return PageContent$lambda$1;
                    }
                }, startRestartGroup, 54), null, startRestartGroup, ((i3 << 12) & 458752) | ((i3 << 9) & 7168) | 102236160, 128);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
                endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment$Companion$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        Unit PageContent$lambda$2;
                        PageContent$lambda$2 = LifeInsuranceContractSignFragment.Companion.PageContent$lambda$2(LifeInsuranceContractSignFragment.Companion.this, onContactUs, openContractSign, openFirstanceInfo, i, (Composer) obj, ((Integer) obj2).intValue());
                        return PageContent$lambda$2;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit PageContent$lambda$1(SmithersContext smithersContext, Function0 function0, ColumnScope ExternalFormLaunchScreen, Composer composer, int i) {
            int i2;
            Intrinsics.checkNotNullParameter(ExternalFormLaunchScreen, "$this$ExternalFormLaunchScreen");
            ComposerKt.sourceInformation(composer, "C129@6115L1347:LifeInsuranceContractSignFragment.kt#ieftdf");
            if ((i & 6) == 0) {
                i2 = i | (composer.changed(ExternalFormLaunchScreen) ? 4 : 2);
            } else {
                i2 = i;
            }
            if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(672481888, i2, -1, "com.moneyfarm.sections.portfolioapplication.lifeinsurance.contract.LifeInsuranceContractSignFragment.Companion.PageContent.<anonymous> (LifeInsuranceContractSignFragment.kt:129)");
                }
                Modifier align = ExternalFormLaunchScreen.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterHorizontally());
                Arrangement.Horizontal m1081spacedByD5KLDUw = Arrangement.INSTANCE.m1081spacedByD5KLDUw(Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), Alignment.INSTANCE.getCenterHorizontally());
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(m1081spacedByD5KLDUw, centerVertically, composer, 48);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, align);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 766043817, "C139@6683L10,137@6522L203,143@6858L45,141@6750L234,152@7379L6,146@7009L431:LifeInsuranceContractSignFragment.kt#ieftdf");
                TextKt.m2626Text4IGK_g(smithersContext.mo10998smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14198getLifeInsuranceOnboardingPageContractSignCaptionJxLJQgU(), new MfSParam[0]), (Modifier) null, 0L, 0L, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, MoneyfarmTheme.INSTANCE.getTypography(composer, MoneyfarmTheme.$stable).getBody2(), composer, 0, 0, 65534);
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_firstance_logo, composer, 0), (String) null, SizeKt.m1259height3ABfNKs(Modifier.INSTANCE, Dp.m8848constructorimpl(14)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, 432, MenuKt.InTransitionDuration);
                UniconKt.m12227UniconfWhpE4E(HugeIcons.INSTANCE.getIcon("information-circle"), null, ClickableKt.m687clickableoSLSa3U$default(SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM()), false, null, null, null, function0, 15, null), MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getAccent().getToken().getSecondary().m12398getLight0d7_KjU(), false, 0, composer, HugeIcons.$stable | 48, 48);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }
    }
}
