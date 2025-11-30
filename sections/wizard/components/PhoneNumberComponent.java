package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPhoneNumber;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputPhone;
import com.moneyfarm.ui.HeaderSimple;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PhoneNumberComponent.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/PhoneNumberComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mCell", "Lcom/moneyfarm/ui/CellFormItemInputPhone;", "mHeader", "Lcom/moneyfarm/ui/HeaderSimple;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PhoneNumberComponent extends AbsComponent {
    public static final int $stable = 8;
    private final CellFormItemInputPhone mCell;
    private final HeaderSimple mHeader;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ PhoneNumberComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public PhoneNumberComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r8, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        final Context context = binding.getRoot().getContext();
        CellFormItemInputPhone cellFormItemInputPhone = new CellFormItemInputPhone(context) { // from class: com.moneyfarm.sections.wizard.components.PhoneNumberComponent$mCell$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNull(context);
            }

            @Override // com.moneyfarm.ui.CellFormItemInputPhone
            /* renamed from: onGetFragment */
            public Fragment get$fragment() {
                return PhoneNumberComponent.this.getParent().getPageFragment();
            }
        };
        this.mCell = cellFormItemInputPhone;
        Context context2 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        HeaderSimple headerSimple = new HeaderSimple(context2, null, 0, 6, null);
        this.mHeader = headerSimple;
        this.itemView.setId(R.id.wizard_phone_number_component);
        setup(headerSimple);
        cellFormItemInputPhone.collapseTopIfEmpty(true);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputPhone, true, false, false, 6, null);
        cellFormItemInputPhone.setEditorActionNext(null);
        binding.contentWrapper.addView(headerSimple);
        binding.contentWrapper.addView(cellFormItemInputPhone);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMPhoneNumber) {
            HeaderSimple.setSubtitle$default(this.mHeader, component.getTitle(), 0, 2, null);
            VMPhoneNumber vMPhoneNumber = (VMPhoneNumber) component;
            setup(this.mCell, vMPhoneNumber.getCountryPrefix(), vMPhoneNumber.getPhoneNumber(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.PhoneNumberComponent$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = PhoneNumberComponent.setupComponent$lambda$1(PhoneNumberComponent.this, component, (CharSequence) obj);
                    return unit;
                }
            });
            if (getParent().singleComponentMode()) {
                CellFormItem.showKeyboard$default(this.mCell, null, 1, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$1(final PhoneNumberComponent phoneNumberComponent, VMComponent vMComponent, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        phoneNumberComponent.mCell.setError(false);
        CharSequence numberText = phoneNumberComponent.mCell.getNumberText();
        VMPhoneNumber vMPhoneNumber = (VMPhoneNumber) vMComponent;
        vMPhoneNumber.setCountryPrefix(StringsKt.isBlank(numberText) ? null : phoneNumberComponent.mCell.getPrefixText().toString());
        vMPhoneNumber.setPhoneNumber(StringsKt.isBlank(numberText) ? null : numberText.toString());
        vMPhoneNumber.setFullPhoneNumber(StringsKt.isBlank(numberText) ? null : phoneNumberComponent.mCell.getText().toString());
        if (numberText.length() > 0 && !MfStringUtils.INSTANCE.isValidPhoneNumber(numberText.toString())) {
            phoneNumberComponent.lazyValidation(new Function0() { // from class: com.moneyfarm.sections.wizard.components.PhoneNumberComponent$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = PhoneNumberComponent.setupComponent$lambda$1$lambda$0(PhoneNumberComponent.this);
                    return unit;
                }
            });
        } else {
            AbsComponent.lazyValidation$default(phoneNumberComponent, null, 1, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$1$lambda$0(PhoneNumberComponent phoneNumberComponent) {
        phoneNumberComponent.mCell.setError(true);
        return Unit.INSTANCE;
    }
}
