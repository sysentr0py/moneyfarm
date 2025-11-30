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
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMDate;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemInputText;
import com.moneyfarm.ui.HeaderSimple;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DateComponent.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/DateComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mHeader", "Lcom/moneyfarm/ui/HeaderSimple;", "mCell", "Lcom/moneyfarm/ui/CellFormItemInputText;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "onLazyValidation", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class DateComponent extends AbsComponent {
    public static final int $stable = 8;
    private final CellFormItemInputText mCell;
    private final HeaderSimple mHeader;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ DateComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public DateComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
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
        this.itemView.setId(R.id.wizard_date_component);
        setup(headerSimple);
        binding.contentWrapper.addView(headerSimple);
        cellFormItemInputText.setId(R.id.wizard_date_component_date);
        cellFormItemInputText.collapseTopIfEmpty(true);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemInputText, true, false, false, 6, null);
        binding.contentWrapper.addView(cellFormItemInputText);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMDate) {
            VMDate vMDate = (VMDate) component;
            setupDate(this.mCell, vMDate.getPlatform(), new Function1() { // from class: com.moneyfarm.sections.wizard.components.DateComponent$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = DateComponent.setupComponent$lambda$0(VMComponent.this, (CharSequence) obj);
                    return unit;
                }
            });
            MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
            Object param = component.getParam("minDate");
            Date parseServerDate = mfStringUtils.parseServerDate(param instanceof String ? (String) param : null);
            MfStringUtils mfStringUtils2 = MfStringUtils.INSTANCE;
            Object param2 = component.getParam("maxDate");
            Date parseServerDate2 = mfStringUtils2.parseServerDate(param2 instanceof String ? (String) param2 : null);
            HeaderSimple.setSubtitle$default(this.mHeader, component.getTitle(), 0, 2, null);
            HeaderSimple.setCaption$default(this.mHeader, MfS.INSTANCE.smithers(vMDate.getCaption(), new MfSParam[0]), 0, 2, null);
            if (parseServerDate != null) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(parseServerDate);
                Intrinsics.checkNotNull(calendar);
                vMDate.setMinDate(calendar);
            }
            if (parseServerDate2 != null) {
                Calendar calendar2 = Calendar.getInstance();
                calendar2.setTime(parseServerDate2);
                Intrinsics.checkNotNull(calendar2);
                vMDate.setMaxDate(calendar2);
            }
            Date parseServerDate3 = MfStringUtils.INSTANCE.parseServerDate(vMDate.getValue());
            if (parseServerDate3 != null) {
                Calendar calendar3 = Calendar.getInstance();
                calendar3.setTime(parseServerDate3);
                this.mCell.setText(VMDate.INSTANCE.formatDate(calendar3));
            }
            if (getParent().singleComponentMode()) {
                CellFormItem.showKeyboard$default(this.mCell, null, 1, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupComponent$lambda$0(VMComponent vMComponent, CharSequence it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ((VMDate) vMComponent).setValue(it);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void onLazyValidation() {
        VMComponent mComponent = getMComponent();
        VMDate vMDate = mComponent instanceof VMDate ? (VMDate) mComponent : null;
        if (vMDate == null) {
            return;
        }
        String obj = this.mCell.getText().toString();
        if (vMDate.isNotValid(obj)) {
            this.mCell.setAssistiveText(vMDate.getErrorCopy(obj));
            this.mCell.setError(true);
        }
    }
}
