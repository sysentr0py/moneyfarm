package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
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
import com.moneyfarm.sections.wizard.viewmodels.components.VMIban;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.HeaderSimple;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IbanComponent.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0014H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/IbanComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mHeader", "Lcom/moneyfarm/ui/HeaderSimple;", "mCell", "Lcom/moneyfarm/ui/CellFormItemInputText;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "onLazyValidation", "onIbanChanged", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMIban;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class IbanComponent extends AbsComponent {
    public static final int $stable = 8;
    private final CellFormItemInputText mCell;
    private final HeaderSimple mHeader;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ IbanComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public IbanComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r7, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderSimple headerSimple = new HeaderSimple(context, null, 0, 6, null);
        this.mHeader = headerSimple;
        Context context2 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        CellFormItemInputText cellFormItemInputText = new CellFormItemInputText(context2);
        this.mCell = cellFormItemInputText;
        this.itemView.setId(R.id.wizard_iban_component);
        setup(headerSimple);
        binding.contentWrapper.addView(headerSimple);
        cellFormItemInputText.setId(R.id.wizard_iban_component_iban);
        cellFormItemInputText.setEditorActionNext(null);
        cellFormItemInputText.collapseTopIfEmpty(true);
        cellFormItemInputText.getInput().setInputType(4096);
        cellFormItemInputText.setHintText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17698getWizardComponentIbanHintJxLJQgU(), new MfSParam[0]));
        binding.contentWrapper.addView(cellFormItemInputText);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMIban) {
            HeaderSimple.setSubtitle$default(this.mHeader, component.getTitle(), 0, 2, null);
            VMIban vMIban = (VMIban) component;
            HeaderSimple.setCaption$default(this.mHeader, MfS.INSTANCE.smithers(vMIban.getCaption(), new MfSParam[0]), 0, 2, null);
            setup(this.mCell, vMIban.getValue(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.IbanComponent$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = IbanComponent.setupComponent$lambda$0(IbanComponent.this, component, (CharSequence) obj);
                    return unit;
                }
            });
            if (getParent().singleComponentMode()) {
                CellFormItem.showKeyboard$default(this.mCell, null, 1, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$0(IbanComponent ibanComponent, VMComponent vMComponent, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ibanComponent.onIbanChanged((VMIban) vMComponent);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void onLazyValidation() {
        String obj = this.mCell.getText().toString();
        if (MfStringUtils.INSTANCE.isValidITIBAN(obj) || obj.length() <= 0) {
            return;
        }
        this.mCell.setAssistiveText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17699getWizardComponentIbanWrongFormatJxLJQgU(), new MfSParam[0]));
        this.mCell.setError(true);
    }

    private final void onIbanChanged(VMIban component) {
        this.mCell.setAssistiveText(null);
        this.mCell.setError(false);
        String obj = this.mCell.getText().toString();
        component.setValue(obj);
        if (MfStringUtils.INSTANCE.isValidITIBAN(obj) || obj.length() <= 0) {
            return;
        }
        AbsComponent.lazyValidation$default(this, null, 1, null);
    }
}
