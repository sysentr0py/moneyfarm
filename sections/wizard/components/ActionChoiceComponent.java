package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.data.legacy.WizardAction;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.wizard.WizardResourceImage;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMActionChoice;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemSelectionDetailedMarkdown;
import com.moneyfarm.ui.SelectionBaseView;
import com.salesforce.marketingcloud.UrlHandler;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ActionChoiceComponent.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016RM\u0010\u000b\u001a5\u0012+\u0012)\u0012\u0004\u0012\u00020\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\f0\r¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u000f0\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/ActionChoiceComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "Lcom/moneyfarm/sections/wizard/components/ActionInvoker;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mInvokeAction", "Lkotlin/Function1;", "Lkotlin/Pair;", "Lcom/moneyfarm/data/legacy/WizardAction;", "", "Lkotlin/ParameterName;", "name", UrlHandler.ACTION, "getMInvokeAction", "()Lkotlin/jvm/functions/Function1;", "setMInvokeAction", "(Lkotlin/jvm/functions/Function1;)V", "mCell", "Lcom/moneyfarm/ui/CellFormItemSelectionDetailedMarkdown;", "setupComponent", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ActionChoiceComponent extends AbsComponent implements ActionInvoker {
    public static final int $stable = 8;
    private final CellFormItemSelectionDetailedMarkdown mCell;
    private Function1<? super Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> mInvokeAction;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ ActionChoiceComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public ActionChoiceComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r9, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.mInvokeAction = new Function1() { // from class: com.moneyfarm.sections.wizard.components.ActionChoiceComponent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit mInvokeAction$lambda$0;
                mInvokeAction$lambda$0 = ActionChoiceComponent.mInvokeAction$lambda$0((Pair) obj);
                return mInvokeAction$lambda$0;
            }
        };
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CellFormItemSelectionDetailedMarkdown cellFormItemSelectionDetailedMarkdown = new CellFormItemSelectionDetailedMarkdown(context);
        this.mCell = cellFormItemSelectionDetailedMarkdown;
        this.itemView.setId(R.id.wizard_action_choice_component);
        CellFormItemSelectionDetailedMarkdown.showChevron$default(cellFormItemSelectionDetailedMarkdown, false, 1, null);
        cellFormItemSelectionDetailedMarkdown.collapseTopIfEmpty(true);
        CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailedMarkdown, true, false, false, 6, null);
        cellFormItemSelectionDetailedMarkdown.setPaddingBottomRes(R.dimen.CommonMargin4);
        binding.contentWrapper.addView(cellFormItemSelectionDetailedMarkdown);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit mInvokeAction$lambda$0(Pair it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.wizard.components.ActionInvoker
    public Function1<Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> getMInvokeAction() {
        return this.mInvokeAction;
    }

    @Override // com.moneyfarm.sections.wizard.components.ActionInvoker
    public void setMInvokeAction(Function1<? super Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>>, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.mInvokeAction = function1;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMActionChoice) {
            VMActionChoice vMActionChoice = (VMActionChoice) component;
            WizardResourceImage resourceImage = component.getResourceImage(vMActionChoice.getOptionId());
            WizardResourceImage.Icon icon = resourceImage.getIcon();
            if (icon != null) {
                CellFormItemSelectionDetailedMarkdown.setUniconsIconWithRoundBG$default(this.mCell, icon.getIconInterface(), icon.getIconColorRes(), icon.getBgColorRes(), null, 8, null);
            } else {
                this.mCell.setIcon(resourceImage.getResourceId());
            }
            this.mCell.setHeader(component.getTitle());
            this.mCell.setFooter(vMActionChoice.getSubtitle());
            List<UiModelTag> badges = vMActionChoice.getBadges();
            if (!badges.isEmpty()) {
                this.mCell.setBadges(badges);
            } else {
                this.mCell.setBadgeText(vMActionChoice.getBadge());
            }
            this.mCell.setStyle(SelectionBaseView.Style.Positive);
            this.mCell.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.ActionChoiceComponent$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ActionChoiceComponent.setupComponent$lambda$6(VMComponent.this, this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$6(VMComponent vMComponent, ActionChoiceComponent actionChoiceComponent, View view) {
        Object obj;
        Iterator<T> it = vMComponent.getManager().getActions().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (Intrinsics.areEqual(((WizardAction) ((Pair) obj).getFirst()).getId(), ((VMActionChoice) vMComponent).getActionId())) {
                    break;
                }
            }
        }
        Pair<WizardAction, ? extends Function1<? super WizardAction, Unit>> pair = (Pair) obj;
        if (pair != null) {
            actionChoiceComponent.getMInvokeAction().invoke(pair);
        }
    }
}
