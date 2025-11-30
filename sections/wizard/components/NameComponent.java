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
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMName;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.HeaderSimple;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.lang3.StringUtils;

/* compiled from: NameComponent.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/NameComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mHeader", "Lcom/moneyfarm/ui/HeaderSimple;", "mFirstNameCell", "Lcom/moneyfarm/ui/CellFormItemInputText;", "mMiddleNameCell", "mLastNameCell", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "validate", "", "cell", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class NameComponent extends AbsComponent {
    public static final int $stable = 8;
    private final CellFormItemInputText mFirstNameCell;
    private final HeaderSimple mHeader;
    private final CellFormItemInputText mLastNameCell;
    private final CellFormItemInputText mMiddleNameCell;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ NameComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public NameComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r11, multiPageComponent);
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
        this.mFirstNameCell = cellFormItemInputText;
        Context context3 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        CellFormItemInputText cellFormItemInputText2 = new CellFormItemInputText(context3);
        this.mMiddleNameCell = cellFormItemInputText2;
        Context context4 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        CellFormItemInputText cellFormItemInputText3 = new CellFormItemInputText(context4);
        this.mLastNameCell = cellFormItemInputText3;
        this.itemView.setId(R.id.wizard_name_component);
        setup(headerSimple);
        binding.contentWrapper.addView(headerSimple);
        cellFormItemInputText.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17704getWizardComponentNameFirstNameJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText, true, false, false, 6, null);
        cellFormItemInputText.setId(R.id.wizard_name_component_name);
        binding.contentWrapper.addView(cellFormItemInputText);
        cellFormItemInputText2.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17706getWizardComponentNameMiddleNameJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText2, true, false, false, 6, null);
        cellFormItemInputText2.setId(R.id.wizard_name_component_middle_name);
        binding.contentWrapper.addView(cellFormItemInputText2);
        cellFormItemInputText3.setLabelText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17705getWizardComponentNameLastNameJxLJQgU(), new MfSParam[0]));
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText3, true, false, false, 6, null);
        cellFormItemInputText3.setId(R.id.wizard_name_component_lastname);
        binding.contentWrapper.addView(cellFormItemInputText3);
        cellFormItemInputText.setEditorActionNext(cellFormItemInputText2);
        cellFormItemInputText2.setEditorActionNext(cellFormItemInputText3);
        cellFormItemInputText3.setEditorActionNext(null);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMName) {
            HeaderSimple.setSubtitle$default(this.mHeader, component.getTitle(), 0, 2, null);
            VMName vMName = (VMName) component;
            setup(this.mFirstNameCell, vMName.getFirstName(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.NameComponent$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = NameComponent.setupComponent$lambda$0(VMComponent.this, this, (CharSequence) obj);
                    return unit;
                }
            });
            setup(this.mMiddleNameCell, vMName.getMiddleName(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.NameComponent$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = NameComponent.setupComponent$lambda$1(VMComponent.this, this, (CharSequence) obj);
                    return unit;
                }
            });
            setup(this.mLastNameCell, vMName.getLastName(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.NameComponent$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = NameComponent.setupComponent$lambda$2(VMComponent.this, this, (CharSequence) obj);
                    return unit;
                }
            });
            if (getParent().singleComponentMode()) {
                CellFormItem.showKeyboard$default(this.mFirstNameCell, null, 1, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$0(VMComponent vMComponent, NameComponent nameComponent, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((VMName) vMComponent).setFirstName(nameComponent.validate(nameComponent.mFirstNameCell));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$1(VMComponent vMComponent, NameComponent nameComponent, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((VMName) vMComponent).setMiddleName(nameComponent.validate(nameComponent.mMiddleNameCell));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$2(VMComponent vMComponent, NameComponent nameComponent, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((VMName) vMComponent).setLastName(nameComponent.validate(nameComponent.mLastNameCell));
        return Unit.INSTANCE;
    }

    private final String validate(CellFormItemInputText cell) {
        String obj = cell.getText().toString();
        String replaceChars = StringUtils.replaceChars(obj, "<>/\\!{}[]()+=£$%@*€¢∞§¶•»|~÷±", (String) null);
        if (!Intrinsics.areEqual(obj, replaceChars)) {
            isNotAttached.vibrate$default(cell, 250L, null, 2, null);
            cell.setText(replaceChars);
        }
        Intrinsics.checkNotNull(replaceChars);
        if (StringsKt.isBlank(replaceChars)) {
            return null;
        }
        return replaceChars;
    }
}
