package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.ViewCompositionStrategy;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.ScreenOnboardingFeesComponentBinding;
import com.moneyfarm.databinding.UiComponentsHorizontalInputTextAndButtonBinding;
import com.moneyfarm.dialogs.bottomsheets.FeesTableBottomSheet;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmThemeKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.composables.WizardFeesComponentKt;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMFees;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellNotification;
import com.moneyfarm.ui.FormItemView;
import com.moneyfarm.ui.InputTextField;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: FeesComponent.kt */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\u0019\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u001a\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/wizard/components/FeesComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/ScreenOnboardingFeesComponentBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/ScreenOnboardingFeesComponentBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mPromoInput", "Lcom/moneyfarm/ui/InputTextField;", "mPromoButton", "Lcom/moneyfarm/ui/ButtonSimple;", "vmFees", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "setPromoCodeInputFieldErrorState", "errorMessage", "", "error", "", "setupPromoCode", "promoCode", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMFees$UiState$PromoCode$Data;", "setupFeesNew", "data", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI$Success;", "pipData", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class FeesComponent extends AbsComponent {
    public static final int $stable = 8;
    private final ScreenOnboardingFeesComponentBinding binding;
    private final ButtonSimple mPromoButton;
    private final InputTextField mPromoInput;
    private VMFees vmFees;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ FeesComponent(ViewGroup viewGroup, ScreenOnboardingFeesComponentBinding screenOnboardingFeesComponentBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, screenOnboardingFeesComponentBinding, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            screenOnboardingFeesComponentBinding = ScreenOnboardingFeesComponentBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(screenOnboardingFeesComponentBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public FeesComponent(ViewGroup viewGroup, ScreenOnboardingFeesComponentBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r3, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.itemView.setId(R.id.wizard_fees_component);
        UiComponentsHorizontalInputTextAndButtonBinding inflate = UiComponentsHorizontalInputTextAndButtonBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()), binding.promo.getContentWrapper(), false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        ButtonSimple buttonSimple = inflate.buttonSimple;
        Intrinsics.checkNotNullExpressionValue(buttonSimple, "buttonSimple");
        this.mPromoButton = buttonSimple;
        buttonSimple.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17673getWizardComponentFeesAddPromoCodeJxLJQgU(), new MfSParam[0]), false, 2, null);
        InputTextField inputTextField = inflate.inputTextField;
        Intrinsics.checkNotNullExpressionValue(inputTextField, "inputTextField");
        this.mPromoInput = inputTextField;
        inputTextField.setOnTextChanged(new Function4() { // from class: com.moneyfarm.sections.wizard.components.FeesComponent$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit _init_$lambda$0;
                _init_$lambda$0 = FeesComponent._init_$lambda$0(FeesComponent.this, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return _init_$lambda$0;
            }
        });
        inputTextField.setOnEditorEnter(new Function0() { // from class: com.moneyfarm.sections.wizard.components.FeesComponent$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit _init_$lambda$1;
                _init_$lambda$1 = FeesComponent._init_$lambda$1(FeesComponent.this);
                return _init_$lambda$1;
            }
        });
        binding.promoCurrent.setStyle(NotificationType.Success.INSTANCE);
        int dimensionPixelSize = binding.getRoot().getResources().getDimensionPixelSize(R.dimen.CommonMargin16);
        FormItemView.setTopContentWrapperMargin$default(binding.promo, Integer.valueOf(dimensionPixelSize), null, Integer.valueOf(dimensionPixelSize), null, 10, null);
        FormItemView.setAssistiveTextMargin$default(binding.promo, Integer.valueOf(dimensionPixelSize), null, Integer.valueOf(dimensionPixelSize), null, 10, null);
        FormItemView formItemView = binding.promo;
        LinearLayout root2 = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        formItemView.setContent(root2);
        binding.promo.collapseBottomIfEmpty(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(FeesComponent feesComponent, CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "<unused var>");
        feesComponent.mPromoButton.setEnabled(!StringsKt.isBlank(feesComponent.mPromoInput.getText()));
        feesComponent.setPromoCodeInputFieldErrorState(null, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(FeesComponent feesComponent) {
        CommonUtils.INSTANCE.closeKeyboard(feesComponent.mPromoInput.getInput());
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMFees) {
            VMFees vMFees = (VMFees) component;
            this.vmFees = vMFees;
            Fragment pageFragment = getParent().getPageFragment();
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(pageFragment), null, null, new FeesComponent$setupComponent$1$1(component, pageFragment, this, null), 3, null);
            this.mPromoButton.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.FeesComponent$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FeesComponent.setupComponent$lambda$3(VMComponent.this, this, view);
                }
            });
            this.binding.promo.setVisibility(8);
            this.binding.btnPromo.setVisibility(4);
            this.binding.btnPromo.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.FeesComponent$$ExternalSyntheticLambda5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FeesComponent.setupComponent$lambda$5(FeesComponent.this, view);
                }
            });
            this.binding.promoCurrent.setVisibility(8);
            vMFees.renderFees();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$3(VMComponent vMComponent, FeesComponent feesComponent, View view) {
        ((VMFees) vMComponent).submitPromoCode(StringsKt.trim((CharSequence) feesComponent.mPromoInput.getText().toString()).toString());
        CommonUtils.INSTANCE.closeKeyboard(feesComponent.itemView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$5(final FeesComponent feesComponent, View view) {
        view.setVisibility(8);
        feesComponent.binding.promo.setVisibility(0);
        feesComponent.itemView.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.wizard.components.FeesComponent$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                FeesComponent.setupComponent$lambda$5$lambda$4(FeesComponent.this);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$5$lambda$4(FeesComponent feesComponent) {
        feesComponent.mPromoInput.showKeyboard(100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPromoCodeInputFieldErrorState(String errorMessage, boolean error) {
        this.binding.promo.setAssistiveText(errorMessage);
        this.binding.promo.setError(error);
        this.mPromoInput.setError(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupPromoCode(VMFees.UiState.PromoCode.Data promoCode) {
        String m12700smithersCeaDx_A;
        if (promoCode != null) {
            CellNotification cellNotification = this.binding.promoCurrent;
            String freeDiscountedAmount = promoCode.getFreeDiscountedAmount();
            if (freeDiscountedAmount == null || (m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17688getWizardComponentFeesPromoDescriptionFreeAmountJxLJQgU(), new MfSParam(MfSParam.Key.Description.INSTANCE, promoCode.getDescription()), new MfSParam(MfSParam.Key.Code.INSTANCE, promoCode.getCode()), new MfSParam(MfSParam.Key.Value.INSTANCE, freeDiscountedAmount))) == null) {
                m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17687getWizardComponentFeesPromoDescriptionJxLJQgU(), new MfSParam(MfSParam.Key.Description.INSTANCE, promoCode.getDescription()), new MfSParam(MfSParam.Key.Code.INSTANCE, promoCode.getCode()));
            }
            cellNotification.setText(m12700smithersCeaDx_A);
            this.binding.promoCurrent.setVisibility(0);
        }
        this.binding.promo.setVisibility(8);
        LinkSimple linkSimple = this.binding.btnPromo;
        MfS.Companion companion = MfS.INSTANCE;
        MfSSmithersKey.Companion companion2 = MfSSmithersKey.INSTANCE;
        linkSimple.setText(companion.m12700smithersCeaDx_A(promoCode != null ? companion2.m17677getWizardComponentFeesChangePromoCodeJxLJQgU() : companion2.m17682getWizardComponentFeesHavePromoCodeJxLJQgU(), new MfSParam[0]));
        this.binding.promo.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(promoCode != null ? MfSSmithersKey.INSTANCE.m17677getWizardComponentFeesChangePromoCodeJxLJQgU() : MfSSmithersKey.INSTANCE.m17678getWizardComponentFeesEnterPromoCodeJxLJQgU(), new MfSParam[0]));
        this.binding.btnPromo.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setupFeesNew(final FeesUtils.FeesUI.Success data, final FeesUtils.FeesUI.Success pipData) {
        this.binding.feesContainer.removeAllViews();
        LinearLayout linearLayout = this.binding.feesContainer;
        Context context = this.binding.feesContainer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setViewCompositionStrategy(ViewCompositionStrategy.DisposeOnViewTreeLifecycleDestroyed.INSTANCE);
        composeView.setContent(ComposableLambdaKt.composableLambdaInstance(-588484820, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.FeesComponent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit unit;
                unit = FeesComponent.setupFeesNew$lambda$12$lambda$11(FeesUtils.FeesUI.Success.this, pipData, (Composer) obj, ((Integer) obj2).intValue());
                return unit;
            }
        }));
        linearLayout.addView(composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupFeesNew$lambda$12$lambda$11(final FeesUtils.FeesUI.Success success, final FeesUtils.FeesUI.Success success2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C172@7436L605,172@7421L620:FeesComponent.kt#g2aha6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-588484820, i, -1, "com.moneyfarm.sections.wizard.components.FeesComponent.setupFeesNew.<anonymous>.<anonymous> (FeesComponent.kt:172)");
            }
            MoneyfarmThemeKt.MoneyfarmTheme(false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1005800536, true, new Function2() { // from class: com.moneyfarm.sections.wizard.components.FeesComponent$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit unit;
                    unit = FeesComponent.setupFeesNew$lambda$12$lambda$11$lambda$10(FeesUtils.FeesUI.Success.this, success2, (Composer) obj, ((Integer) obj2).intValue());
                    return unit;
                }
            }, composer, 54), composer, 24576, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupFeesNew$lambda$12$lambda$11$lambda$10(FeesUtils.FeesUI.Success success, FeesUtils.FeesUI.Success success2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C173@7462L557:FeesComponent.kt#g2aha6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1005800536, i, -1, "com.moneyfarm.sections.wizard.components.FeesComponent.setupFeesNew.<anonymous>.<anonymous>.<anonymous> (FeesComponent.kt:173)");
            }
            Modifier m1225paddingqDBjuR0$default = PaddingKt.m1225paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dimens.Spacing.INSTANCE.m12344getSD9Ej5fM(), 7, null);
            Arrangement.HorizontalOrVertical m1080spacedBy0680j_4 = Arrangement.INSTANCE.m1080spacedBy0680j_4(Dimens.Spacing.INSTANCE.m12342getLD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy columnMeasurePolicy = ColumnKt.columnMeasurePolicy(m1080spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1225paddingqDBjuR0$default);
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
            Updater.m5404setimpl(m5397constructorimpl, columnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1761278514, "C179@7802L73:FeesComponent.kt#g2aha6");
            WizardFeesComponentKt.WizardFeesComponent(success.getData(), SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 48, 0);
            FeesTableBottomSheet.BottomSheetData data = success2 != null ? success2.getData() : null;
            if (data == null) {
                composer.startReplaceGroup(1761390949);
            } else {
                composer.startReplaceGroup(1761390950);
                ComposerKt.sourceInformation(composer, "*180@7925L66");
                WizardFeesComponentKt.WizardFeesComponent(data, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), composer, 48, 0);
            }
            composer.endReplaceGroup();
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
