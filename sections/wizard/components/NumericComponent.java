package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMNumeric;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputAmount;
import com.moneyfarm.ui.HeaderSimple;
import com.moneyfarm.ui.InputNumericField;
import com.moneyfarm.ui.ScrollableChipsList;
import com.moneyfarm.ui.SelectionDetailedView;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NumericComponent.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0015H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/NumericComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mHeader", "Lcom/moneyfarm/ui/HeaderSimple;", "mCell", "Lcom/moneyfarm/ui/CellFormItemInputAmount;", "singleComponentModeEnabled", "", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "buildSuggestions", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMNumeric;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class NumericComponent extends AbsComponent {
    public static final int SUGGESTIONS_LIMIT = 3;
    private final UiComponentSimpleContainerBinding binding;
    private final CellFormItemInputAmount mCell;
    private final HeaderSimple mHeader;
    public static final int $stable = 8;

    /* compiled from: NumericComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VMNumeric.Type.values().length];
            try {
                iArr[VMNumeric.Type.Currency.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VMNumeric.Type.Percentage.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VMNumeric.Type.Generic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public boolean singleComponentModeEnabled() {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ NumericComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public NumericComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r9, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSimple headerSimple = new HeaderSimple(context, null, 0, 6, null);
        this.mHeader = headerSimple;
        Context context2 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        CellFormItemInputAmount cellFormItemInputAmount = new CellFormItemInputAmount(context2, null, 0, 6, null);
        this.mCell = cellFormItemInputAmount;
        this.itemView.setId(R.id.wizard_numeric_component);
        setup(headerSimple);
        binding.contentWrapper.addView(headerSimple);
        cellFormItemInputAmount.setEditorActionNext(null);
        cellFormItemInputAmount.collapseTopIfEmpty(true);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputAmount, true, false, false, 6, null);
        cellFormItemInputAmount.setInput(InputNumericField.InputFieldSpec.Amount.INSTANCE);
        binding.contentWrapper.addView(cellFormItemInputAmount);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMNumeric) {
            VMNumeric vMNumeric = (VMNumeric) component;
            final VMNumeric.Type type = vMNumeric.getType();
            final String smithers = MfS.INSTANCE.smithers(vMNumeric.getSubtitle(), new MfSParam[0]);
            final int decimalDigits = vMNumeric.getDecimalDigits();
            final double minValue = vMNumeric.getMinValue();
            final double maxValue = vMNumeric.getMaxValue();
            Double defaultValue = vMNumeric.getDefaultValue();
            if (!vMNumeric.getSuggestions().isEmpty()) {
                buildSuggestions(vMNumeric);
            }
            HeaderSimple.setSubtitle$default(this.mHeader, component.getTitle(), 0, 2, null);
            this.mCell.setAssistiveText(smithers);
            this.mCell.setDecimalDigits(decimalDigits);
            int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i == 1) {
                this.mCell.setInput(InputNumericField.InputFieldSpec.Amount.INSTANCE);
            } else if (i == 2) {
                this.mCell.setInput(InputNumericField.InputFieldSpec.Percentage.INSTANCE);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                this.mCell.setInput(InputNumericField.InputFieldSpec.Numeric.INSTANCE);
            }
            CellFormItemInputAmount cellFormItemInputAmount = this.mCell;
            Double value = vMNumeric.getValue();
            if (value == null) {
                value = defaultValue;
            }
            setup(cellFormItemInputAmount, value, new Function1() { // from class: com.moneyfarm.sections.wizard.components.NumericComponent$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = NumericComponent.setupComponent$lambda$0(NumericComponent.this, component, smithers, type, minValue, decimalDigits, maxValue, (CharSequence) obj);
                    return unit;
                }
            });
            if (getParent().singleComponentMode()) {
                ViewGroup.LayoutParams layoutParams = this.binding.contentWrapper.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams).weight = 1.0f;
                CellFormItem.showKeyboard$default(this.mCell, null, 1, null);
            } else {
                ViewGroup.LayoutParams layoutParams2 = this.binding.contentWrapper.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams2).weight = 0.0f;
            }
            View view = this.itemView;
        }
    }

    private static final void setupComponent$setAssistiveText(NumericComponent numericComponent, String str, VMNumeric.Type type, double d, int i, double d2, Double d3) {
        String str2;
        CellFormItemInputAmount cellFormItemInputAmount = numericComponent.mCell;
        if (d3 != null) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (d3.doubleValue() < d) {
                        str2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17632getWizardCommonLowValueJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d, i, false, (RoundingMode) null, (String) null, 24, (Object) null)));
                    } else if (d3.doubleValue() > d2) {
                        str2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17629getWizardCommonHighValueJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d2, i, false, (RoundingMode) null, (String) null, 24, (Object) null)));
                    }
                } else if (d3.doubleValue() < d) {
                    str2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17632getWizardCommonLowValueJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d, i, false, (RoundingMode) null, (String) null, 24, (Object) null) + "%"));
                } else if (d3.doubleValue() > d2) {
                    str2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17629getWizardCommonHighValueJxLJQgU(), new MfSParam(MfSParam.Key.Value.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d2, i, false, (RoundingMode) null, (String) null, 24, (Object) null) + "%"));
                }
            } else if (d3.doubleValue() < d) {
                str2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17631getWizardCommonLowAmountJxLJQgU(), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d, i, false, (RoundingMode) null, (String) null, 28, (Object) null)));
            } else if (d3.doubleValue() > d2) {
                str2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17628getWizardCommonHighAmountJxLJQgU(), new MfSParam(MfSParam.Key.Amount.INSTANCE, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d2, i, false, (RoundingMode) null, (String) null, 28, (Object) null)));
            }
            cellFormItemInputAmount.setAssistiveText(str2);
        }
        str2 = str;
        cellFormItemInputAmount.setAssistiveText(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$0(NumericComponent numericComponent, VMComponent vMComponent, String str, VMNumeric.Type type, double d, int i, double d2, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BigDecimal valueOrNull = numericComponent.mCell.getValueOrNull();
        Double valueOf = valueOrNull != null ? Double.valueOf(valueOrNull.doubleValue()) : null;
        ((VMNumeric) vMComponent).setValue(valueOf);
        boolean booleanValue = vMComponent.getValidator().invoke().booleanValue();
        Double d3 = valueOf;
        setupComponent$setAssistiveText(numericComponent, str, type, d, i, d2, d3);
        numericComponent.mCell.setError((d3 == null || booleanValue) ? false : true);
        return Unit.INSTANCE;
    }

    private final void buildSuggestions(final VMNumeric component) {
        int i;
        final int decimalDigits = component.getDecimalDigits();
        List<Double> suggestions = component.getSuggestions();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(suggestions, 10));
        Iterator<T> it = suggestions.iterator();
        while (it.hasNext()) {
            final double doubleValue = ((Number) it.next()).doubleValue();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SelectionDetailedView selectionDetailedView = new SelectionDetailedView(context, null, 0, 6, null);
            selectionDetailedView.setId(R.id.wizard_numeric_component_suggestions_item);
            SelectionDetailedView.setText$default(selectionDetailedView, MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, new BigDecimal(String.valueOf(doubleValue)), false, null, 6, null), 1, null, 4, null);
            selectionDetailedView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.NumericComponent$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NumericComponent.buildSuggestions$lambda$3$lambda$2$lambda$1(VMNumeric.this, doubleValue, this, decimalDigits, view);
                }
            });
            arrayList.add(selectionDetailedView);
        }
        ArrayList arrayList2 = arrayList;
        ScrollableChipsList scrollableChipsList = new ScrollableChipsList(this.itemView.getContext());
        scrollableChipsList.setId(R.id.wizard_numeric_component_suggestions);
        scrollableChipsList.setLimit(3);
        if (getParent().singleComponentMode()) {
            i = R.dimen.CommonMargin0;
            ViewGroup.LayoutParams layoutParams = scrollableChipsList.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            ((LinearLayout.LayoutParams) layoutParams).weight = 1.0f;
        } else {
            i = R.dimen.CommonMargin16;
        }
        scrollableChipsList.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(i));
        scrollableChipsList.addContents(arrayList2);
        this.binding.contentWrapper.addView(scrollableChipsList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void buildSuggestions$lambda$3$lambda$2$lambda$1(VMNumeric vMNumeric, double d, NumericComponent numericComponent, int i, View view) {
        vMNumeric.trackSuggestion(d);
        numericComponent.mCell.setDecimalDigits(i);
        numericComponent.mCell.setValue(new BigDecimal(String.valueOf(d)));
    }
}
