package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentFooterBinding;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.databinding.WizardPipBeneficiariesComponentEntryBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMDate;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPipBeneficiaries;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputAmount;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.InputNumericField;
import defpackage.isNotAttached;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PipBeneficiariesComponent.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0017H\u0002J \u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0013H\u0002J\b\u0010\u001e\u001a\u00020\u0013H\u0016J\u001e\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/moneyfarm/sections/wizard/components/PipBeneficiariesComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mDateCells", "", "Lcom/moneyfarm/ui/CellFormItemInputText;", "mPercentageError", "Lcom/moneyfarm/databinding/UiComponentFooterBinding;", "mBtnAdd", "Lcom/moneyfarm/ds/components/LinkSimple;", "mBtnRemove", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "setupBeneficiaries", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipBeneficiaries;", "addBeneficiary", "beneficiary", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMPipBeneficiaries$Beneficiary;", "index", "", "validatePercentage", "onLazyValidation", "setBeneficiary", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PipBeneficiariesComponent extends AbsComponent {
    public static final int $stable = 8;
    private final UiComponentSimpleContainerBinding binding;
    private LinkSimple mBtnAdd;
    private LinkSimple mBtnRemove;
    private final List<CellFormItemInputText> mDateCells;
    private final UiComponentFooterBinding mPercentageError;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ PipBeneficiariesComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public PipBeneficiariesComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r11, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.mDateCells = new ArrayList();
        UiComponentFooterBinding inflate = UiComponentFooterBinding.inflate(LayoutInflater.from(this.itemView.getContext()));
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.mPercentageError = inflate;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.mBtnAdd = new LinkSimple(context);
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.mBtnRemove = new LinkSimple(context2);
        this.itemView.setId(R.id.wizard_pip_beneficiaries_component);
        TextView footer = inflate.footer;
        Intrinsics.checkNotNullExpressionValue(footer, "footer");
        DSExtensionsKt.setTextColorRes(footer, com.moneyfarm.designSystem.R.color.TextLabelNegative);
        inflate.footer.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17746getWizardComponentPipBeneficiaryErrorsWrongPercentageJxLJQgU(), new MfSParam[0]));
        TextView footer2 = inflate.footer;
        Intrinsics.checkNotNullExpressionValue(footer2, "footer");
        isNotAttached.setPaddingRes$default(footer2, Integer.valueOf(R.dimen.CommonMargin16), null, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4), 2, null);
        inflate.getRoot().setVisibility(8);
        LinkSimple linkSimple = this.mBtnAdd;
        isNotAttached.setupPadding(linkSimple, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8));
        linkSimple.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17739getWizardComponentPipBeneficiaryAddPersonJxLJQgU(), new MfSParam[0]));
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.PipBeneficiariesComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PipBeneficiariesComponent.lambda$2$lambda$1(PipBeneficiariesComponent.this, view);
            }
        });
        LinkSimple linkSimple2 = this.mBtnRemove;
        isNotAttached.setupPadding(linkSimple2, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8));
        linkSimple2.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17753getWizardComponentPipBeneficiaryRemovePersonJxLJQgU(), new MfSParam[0]));
        linkSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.PipBeneficiariesComponent$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PipBeneficiariesComponent.lambda$6$lambda$5(PipBeneficiariesComponent.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void lambda$2$lambda$1(PipBeneficiariesComponent pipBeneficiariesComponent, View view) {
        VMComponent mComponent = pipBeneficiariesComponent.getMComponent();
        VMPipBeneficiaries vMPipBeneficiaries = mComponent instanceof VMPipBeneficiaries ? (VMPipBeneficiaries) mComponent : null;
        if (vMPipBeneficiaries != null) {
            vMPipBeneficiaries.setBeneficiary(vMPipBeneficiaries.getBeneficiaries().size(), new VMPipBeneficiaries.Beneficiary((String) null, (String) null, (String) null, (String) null, (String) null, 0, 63, (DefaultConstructorMarker) null));
            pipBeneficiariesComponent.setupBeneficiaries(vMPipBeneficiaries);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final void lambda$6$lambda$5(PipBeneficiariesComponent pipBeneficiariesComponent, View view) {
        VMComponent mComponent = pipBeneficiariesComponent.getMComponent();
        VMPipBeneficiaries vMPipBeneficiaries = mComponent instanceof VMPipBeneficiaries ? (VMPipBeneficiaries) mComponent : null;
        if (vMPipBeneficiaries != null) {
            VMPipBeneficiaries.Beneficiary beneficiary = (VMPipBeneficiaries.Beneficiary) CollectionsKt.lastOrNull((List) vMPipBeneficiaries.getBeneficiaries());
            if (beneficiary != null) {
                vMPipBeneficiaries.removeBeneficiary(beneficiary);
            }
            pipBeneficiariesComponent.setupBeneficiaries(vMPipBeneficiaries);
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMPipBeneficiaries) {
            setupBeneficiaries((VMPipBeneficiaries) component);
        }
    }

    private final void setupBeneficiaries(VMPipBeneficiaries component) {
        this.binding.contentWrapper.removeAllViews();
        this.mDateCells.clear();
        List<VMPipBeneficiaries.Beneficiary> beneficiaries = component.getBeneficiaries();
        int i = 0;
        if (beneficiaries.isEmpty()) {
            VMPipBeneficiaries.Beneficiary beneficiary = new VMPipBeneficiaries.Beneficiary((String) null, (String) null, (String) null, (String) null, (String) null, 0, 63, (DefaultConstructorMarker) null);
            component.setBeneficiary(0, beneficiary);
            addBeneficiary(component, beneficiary, 0);
        } else {
            for (Object obj : beneficiaries) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                addBeneficiary(component, (VMPipBeneficiaries.Beneficiary) obj, i);
                i = i2;
            }
        }
        this.binding.contentWrapper.addView(this.mPercentageError.getRoot());
        validatePercentage();
        if (component.getBeneficiaries().size() > 1) {
            this.binding.contentWrapper.addView(this.mBtnRemove);
        }
        if (component.getBeneficiaries().size() < component.getMaxBeneficiaryNum()) {
            this.binding.contentWrapper.addView(this.mBtnAdd);
        }
        getParent().checkContinue();
    }

    private static final void addBeneficiary$setupCell(CellFormItem cellFormItem) {
        cellFormItem.setEditorActionNext(null);
        cellFormItem.collapseTopIfEmpty(true);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItem, true, false, false, 6, null);
    }

    private final void addBeneficiary(final VMPipBeneficiaries component, final VMPipBeneficiaries.Beneficiary beneficiary, final int index) {
        final WizardPipBeneficiariesComponentEntryBinding inflate = WizardPipBeneficiariesComponentEntryBinding.inflate(LayoutInflater.from(this.binding.contentWrapper.getContext()), this.binding.contentWrapper, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        inflate.pipBeneficiariesTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17750getWizardComponentPipBeneficiaryLabelJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Index.INSTANCE, index + 1)));
        inflate.pipBeneficiariesFirstNameLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17748getWizardComponentPipBeneficiaryFirstNameLabelJxLJQgU(), new MfSParam[0]));
        CellFormItemInputText pipBeneficiariesFirstNameField = inflate.pipBeneficiariesFirstNameField;
        Intrinsics.checkNotNullExpressionValue(pipBeneficiariesFirstNameField, "pipBeneficiariesFirstNameField");
        addBeneficiary$setupCell(pipBeneficiariesFirstNameField);
        inflate.pipBeneficiariesFirstNameField.setText(beneficiary.getFirstName());
        inflate.pipBeneficiariesFirstNameField.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.wizard.components.PipBeneficiariesComponent$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit addBeneficiary$lambda$10;
                addBeneficiary$lambda$10 = PipBeneficiariesComponent.addBeneficiary$lambda$10(VMPipBeneficiaries.Beneficiary.this, this, component, index, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return addBeneficiary$lambda$10;
            }
        });
        inflate.pipBeneficiariesLastNameLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17751getWizardComponentPipBeneficiaryLastNameLabelJxLJQgU(), new MfSParam[0]));
        CellFormItemInputText pipBeneficiariesLastNameField = inflate.pipBeneficiariesLastNameField;
        Intrinsics.checkNotNullExpressionValue(pipBeneficiariesLastNameField, "pipBeneficiariesLastNameField");
        addBeneficiary$setupCell(pipBeneficiariesLastNameField);
        inflate.pipBeneficiariesLastNameField.setText(beneficiary.getLastName());
        inflate.pipBeneficiariesLastNameField.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.wizard.components.PipBeneficiariesComponent$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit addBeneficiary$lambda$11;
                addBeneficiary$lambda$11 = PipBeneficiariesComponent.addBeneficiary$lambda$11(VMPipBeneficiaries.Beneficiary.this, this, component, index, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return addBeneficiary$lambda$11;
            }
        });
        inflate.pipBeneficiariesBirthDateLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17740getWizardComponentPipBeneficiaryBirthDateLabelJxLJQgU(), new MfSParam[0]));
        CellFormItemInputText pipBeneficiariesBirthDateField = inflate.pipBeneficiariesBirthDateField;
        Intrinsics.checkNotNullExpressionValue(pipBeneficiariesBirthDateField, "pipBeneficiariesBirthDateField");
        addBeneficiary$setupCell(pipBeneficiariesBirthDateField);
        Date parseServerDate = MfStringUtils.INSTANCE.parseServerDate(beneficiary.getBirthDate());
        if (parseServerDate != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(parseServerDate);
            inflate.pipBeneficiariesBirthDateField.setText(VMDate.INSTANCE.formatDate(calendar));
        }
        CellFormItemInputText pipBeneficiariesBirthDateField2 = inflate.pipBeneficiariesBirthDateField;
        Intrinsics.checkNotNullExpressionValue(pipBeneficiariesBirthDateField2, "pipBeneficiariesBirthDateField");
        setupDate(pipBeneficiariesBirthDateField2, component.getPlatform(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.PipBeneficiariesComponent$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit addBeneficiary$lambda$13;
                addBeneficiary$lambda$13 = PipBeneficiariesComponent.addBeneficiary$lambda$13(VMPipBeneficiaries.Beneficiary.this, this, component, index, (CharSequence) obj);
                return addBeneficiary$lambda$13;
            }
        });
        List<CellFormItemInputText> list = this.mDateCells;
        CellFormItemInputText pipBeneficiariesBirthDateField3 = inflate.pipBeneficiariesBirthDateField;
        Intrinsics.checkNotNullExpressionValue(pipBeneficiariesBirthDateField3, "pipBeneficiariesBirthDateField");
        list.add(pipBeneficiariesBirthDateField3);
        inflate.pipBeneficiariesBirthPlaceLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17741getWizardComponentPipBeneficiaryBirthTownLabelJxLJQgU(), new MfSParam[0]));
        CellFormItemInputText pipBeneficiariesBirthPlaceField = inflate.pipBeneficiariesBirthPlaceField;
        Intrinsics.checkNotNullExpressionValue(pipBeneficiariesBirthPlaceField, "pipBeneficiariesBirthPlaceField");
        addBeneficiary$setupCell(pipBeneficiariesBirthPlaceField);
        inflate.pipBeneficiariesBirthPlaceField.setText(beneficiary.getBirthTown());
        inflate.pipBeneficiariesBirthPlaceField.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.wizard.components.PipBeneficiariesComponent$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit addBeneficiary$lambda$14;
                addBeneficiary$lambda$14 = PipBeneficiariesComponent.addBeneficiary$lambda$14(VMPipBeneficiaries.Beneficiary.this, this, component, index, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return addBeneficiary$lambda$14;
            }
        });
        inflate.pipBeneficiariesFiscalCodeLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17749getWizardComponentPipBeneficiaryFiscalCodeLabelJxLJQgU(), new MfSParam[0]));
        CellFormItemInputText pipBeneficiariesFiscalCodeField = inflate.pipBeneficiariesFiscalCodeField;
        Intrinsics.checkNotNullExpressionValue(pipBeneficiariesFiscalCodeField, "pipBeneficiariesFiscalCodeField");
        addBeneficiary$setupCell(pipBeneficiariesFiscalCodeField);
        inflate.pipBeneficiariesFiscalCodeField.getInput().setInputType(4096);
        inflate.pipBeneficiariesFiscalCodeField.setText(beneficiary.getFiscalCode());
        inflate.pipBeneficiariesFiscalCodeField.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.wizard.components.PipBeneficiariesComponent$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit addBeneficiary$lambda$15;
                addBeneficiary$lambda$15 = PipBeneficiariesComponent.addBeneficiary$lambda$15(VMPipBeneficiaries.Beneficiary.this, this, component, index, inflate, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return addBeneficiary$lambda$15;
            }
        });
        inflate.pipBeneficiariesPercentageLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17752getWizardComponentPipBeneficiaryPercentageLabelJxLJQgU(), new MfSParam[0]));
        CellFormItemInputAmount pipBeneficiariesPercentageField = inflate.pipBeneficiariesPercentageField;
        Intrinsics.checkNotNullExpressionValue(pipBeneficiariesPercentageField, "pipBeneficiariesPercentageField");
        addBeneficiary$setupCell(pipBeneficiariesPercentageField);
        inflate.pipBeneficiariesPercentageField.setInput(InputNumericField.InputFieldSpec.Percentage.INSTANCE);
        inflate.pipBeneficiariesPercentageField.setText(beneficiary.getPercentage() >= 0 ? String.valueOf(beneficiary.getPercentage()) : null);
        inflate.pipBeneficiariesPercentageField.onTextChanged(new Function4() { // from class: com.moneyfarm.sections.wizard.components.PipBeneficiariesComponent$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit addBeneficiary$lambda$16;
                addBeneficiary$lambda$16 = PipBeneficiariesComponent.addBeneficiary$lambda$16(VMPipBeneficiaries.Beneficiary.this, inflate, this, component, index, (CharSequence) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue());
                return addBeneficiary$lambda$16;
            }
        });
        this.binding.contentWrapper.addView(inflate.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addBeneficiary$lambda$10(VMPipBeneficiaries.Beneficiary beneficiary, PipBeneficiariesComponent pipBeneficiariesComponent, VMPipBeneficiaries vMPipBeneficiaries, int i, CharSequence text, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(text, "text");
        beneficiary.setFirstName(text.toString());
        pipBeneficiariesComponent.setBeneficiary(vMPipBeneficiaries, i, beneficiary);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addBeneficiary$lambda$11(VMPipBeneficiaries.Beneficiary beneficiary, PipBeneficiariesComponent pipBeneficiariesComponent, VMPipBeneficiaries vMPipBeneficiaries, int i, CharSequence text, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(text, "text");
        beneficiary.setLastName(text.toString());
        pipBeneficiariesComponent.setBeneficiary(vMPipBeneficiaries, i, beneficiary);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addBeneficiary$lambda$13(VMPipBeneficiaries.Beneficiary beneficiary, PipBeneficiariesComponent pipBeneficiariesComponent, VMPipBeneficiaries vMPipBeneficiaries, int i, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        String parseServerDate = MfStringUtils.INSTANCE.parseServerDate(VMDate.Companion.isValidDate$default(VMDate.INSTANCE, it, null, null, 6, null) ? VMDate.INSTANCE.getDate(it) : null);
        if (parseServerDate == null) {
            parseServerDate = "";
        }
        beneficiary.setBirthDate(parseServerDate);
        pipBeneficiariesComponent.setBeneficiary(vMPipBeneficiaries, i, beneficiary);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addBeneficiary$lambda$14(VMPipBeneficiaries.Beneficiary beneficiary, PipBeneficiariesComponent pipBeneficiariesComponent, VMPipBeneficiaries vMPipBeneficiaries, int i, CharSequence text, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(text, "text");
        beneficiary.setBirthTown(text.toString());
        pipBeneficiariesComponent.setBeneficiary(vMPipBeneficiaries, i, beneficiary);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addBeneficiary$lambda$15(VMPipBeneficiaries.Beneficiary beneficiary, PipBeneficiariesComponent pipBeneficiariesComponent, VMPipBeneficiaries vMPipBeneficiaries, int i, WizardPipBeneficiariesComponentEntryBinding wizardPipBeneficiariesComponentEntryBinding, CharSequence text, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(text, "text");
        beneficiary.setFiscalCode(text.toString());
        pipBeneficiariesComponent.setBeneficiary(vMPipBeneficiaries, i, beneficiary);
        if (text.length() == 0 || VMPipBeneficiaries.INSTANCE.isFiscalCodeValid(beneficiary.getFiscalCode())) {
            wizardPipBeneficiariesComponentEntryBinding.pipBeneficiariesFiscalCodeField.setError(false);
            wizardPipBeneficiariesComponentEntryBinding.pipBeneficiariesFiscalCodeField.setAssistiveText("");
        } else {
            wizardPipBeneficiariesComponentEntryBinding.pipBeneficiariesFiscalCodeField.setError(true);
            wizardPipBeneficiariesComponentEntryBinding.pipBeneficiariesFiscalCodeField.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17747getWizardComponentPipBeneficiaryErrorsWrongTaxCodeJxLJQgU(), new MfSParam[0]));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addBeneficiary$lambda$16(VMPipBeneficiaries.Beneficiary beneficiary, WizardPipBeneficiariesComponentEntryBinding wizardPipBeneficiariesComponentEntryBinding, PipBeneficiariesComponent pipBeneficiariesComponent, VMPipBeneficiaries vMPipBeneficiaries, int i, CharSequence text, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(text, "text");
        BigDecimal valueOrNull = wizardPipBeneficiariesComponentEntryBinding.pipBeneficiariesPercentageField.getValueOrNull();
        beneficiary.setPercentage(valueOrNull != null ? valueOrNull.intValue() : -1);
        if (beneficiary.getPercentage() < 0 && !StringsKt.isBlank(text)) {
            wizardPipBeneficiariesComponentEntryBinding.pipBeneficiariesPercentageField.getInput().setText((CharSequence) null);
        }
        pipBeneficiariesComponent.setBeneficiary(vMPipBeneficiaries, i, beneficiary);
        if (beneficiary.getPercentage() == 0) {
            wizardPipBeneficiariesComponentEntryBinding.pipBeneficiariesPercentageField.setError(true);
            wizardPipBeneficiariesComponentEntryBinding.pipBeneficiariesPercentageField.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17744xe457a392(), new MfSParam[0]));
        } else if (beneficiary.getPercentage() > 100) {
            wizardPipBeneficiariesComponentEntryBinding.pipBeneficiariesPercentageField.setError(true);
            wizardPipBeneficiariesComponentEntryBinding.pipBeneficiariesPercentageField.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17743x99ff7086(), new MfSParam[0]));
        } else {
            wizardPipBeneficiariesComponentEntryBinding.pipBeneficiariesPercentageField.setError(false);
            wizardPipBeneficiariesComponentEntryBinding.pipBeneficiariesPercentageField.setAssistiveText("");
        }
        pipBeneficiariesComponent.validatePercentage();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
    
        if (r3 != 100) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0062, code lost:
    
        r2 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        r1.setVisibility(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void validatePercentage() {
        VMComponent mComponent = getMComponent();
        VMPipBeneficiaries vMPipBeneficiaries = mComponent instanceof VMPipBeneficiaries ? (VMPipBeneficiaries) mComponent : null;
        if (vMPipBeneficiaries == null) {
            return;
        }
        List<VMPipBeneficiaries.Beneficiary> beneficiaries = vMPipBeneficiaries.getBeneficiaries();
        TextView root = this.mPercentageError.getRoot();
        List<VMPipBeneficiaries.Beneficiary> list = beneficiaries;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int percentage = ((VMPipBeneficiaries.Beneficiary) it.next()).getPercentage();
                if (1 > percentage || percentage >= 101) {
                    break;
                }
            }
        }
        Iterator<T> it2 = list.iterator();
        int i = 0;
        int i2 = 0;
        while (it2.hasNext()) {
            i2 += ((VMPipBeneficiaries.Beneficiary) it2.next()).getPercentage();
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void onLazyValidation() {
        VMComponent mComponent = getMComponent();
        VMPipBeneficiaries vMPipBeneficiaries = mComponent instanceof VMPipBeneficiaries ? (VMPipBeneficiaries) mComponent : null;
        if (vMPipBeneficiaries == null) {
            return;
        }
        int i = 0;
        for (Object obj : vMPipBeneficiaries.getBeneficiaries()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            VMPipBeneficiaries.Beneficiary beneficiary = (VMPipBeneficiaries.Beneficiary) obj;
            CellFormItemInputText cellFormItemInputText = (CellFormItemInputText) CollectionsKt.getOrNull(this.mDateCells, i);
            if (cellFormItemInputText != null) {
                String obj2 = cellFormItemInputText.getText().toString();
                if (beneficiary.getBirthDate().length() == 0 && obj2.length() > 0 && !Intrinsics.areEqual(obj2, VMDate.INSTANCE.dateFormat(vMPipBeneficiaries.getPlatform()))) {
                    cellFormItemInputText.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17745getWizardComponentPipBeneficiaryErrorsWrongDateJxLJQgU(), new MfSParam[0]));
                    cellFormItemInputText.setError(true);
                }
            }
            i = i2;
        }
    }

    public final void setBeneficiary(VMPipBeneficiaries component, int index, VMPipBeneficiaries.Beneficiary beneficiary) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(beneficiary, "beneficiary");
        component.setBeneficiary(index, beneficiary);
        getParent().checkContinue();
    }
}
