package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMBoolean;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemSelectionDetailedMarkdown;
import com.moneyfarm.ui.SelectionBaseView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BooleanComponent.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/BooleanComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mCell", "Lcom/moneyfarm/ui/CellFormItemSelectionDetailedMarkdown;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class BooleanComponent extends AbsComponent {
    public static final int $stable = 8;
    private final CellFormItemSelectionDetailedMarkdown mCell;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ BooleanComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public BooleanComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r7, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CellFormItemSelectionDetailedMarkdown cellFormItemSelectionDetailedMarkdown = new CellFormItemSelectionDetailedMarkdown(context);
        this.mCell = cellFormItemSelectionDetailedMarkdown;
        this.itemView.setId(R.id.wizard_boolean_component);
        cellFormItemSelectionDetailedMarkdown.collapseTopIfEmpty(true);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailedMarkdown, true, false, false, 6, null);
        cellFormItemSelectionDetailedMarkdown.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.BooleanComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BooleanComponent._init_$lambda$0(BooleanComponent.this, view);
            }
        });
        UiComponentSimpleContainerBinding.bind(this.itemView).contentWrapper.addView(cellFormItemSelectionDetailedMarkdown);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(BooleanComponent booleanComponent, View view) {
        CellFormItemSelectionDetailedMarkdown.showCheckbox$default(booleanComponent.mCell, !r3.isChecked(), false, 2, null);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMBoolean) {
            this.mCell.setMarkdown(component.getMarkdown());
            this.mCell.setOnCheckedChangeListener(new SelectionBaseView.OnCheckedChangeListener() { // from class: com.moneyfarm.sections.wizard.components.BooleanComponent$setupComponent$1
                @Override // com.moneyfarm.ui.SelectionBaseView.OnCheckedChangeListener
                public void onCheckedChanged(boolean checked) {
                    ((VMBoolean) VMComponent.this).setValue(checked);
                }
            });
            CellFormItemSelectionDetailedMarkdown.showCheckbox$default(this.mCell, ((VMBoolean) component).getValue(), false, 2, null);
        }
    }
}
