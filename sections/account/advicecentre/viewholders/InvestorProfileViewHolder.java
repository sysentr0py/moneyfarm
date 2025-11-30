package com.moneyfarm.sections.account.advicecentre.viewholders;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryAdviceCentreInvestorProfileBinding;
import com.moneyfarm.sections.account.advicecentre.models.HeadingRow;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.models.UiModelCta;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InvestorProfileViewHolder.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/account/advicecentre/viewholders/InvestorProfileViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryAdviceCentreInvestorProfileBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryAdviceCentreInvestorProfileBinding;)V", "bind", "", "row", "Lcom/moneyfarm/sections/account/advicecentre/models/HeadingRow;", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InvestorProfileViewHolder extends RecyclerView.ViewHolder {
    public static final int $stable = 8;
    private final EntryAdviceCentreInvestorProfileBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestorProfileViewHolder(EntryAdviceCentreInvestorProfileBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    public final void bind(HeadingRow row, final Function1<? super UiModelCta.Action, Unit> onAction) {
        boolean z;
        Intrinsics.checkNotNullParameter(row, "row");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        this.binding.investProfileTitle.setTitle(row.getHeadingTitle());
        Integer headingRiskIcon = row.getHeadingRiskIcon();
        if (headingRiskIcon != null) {
            int intValue = headingRiskIcon.intValue();
            ImageView investProfileRiskIcon = this.binding.investProfileRiskIcon;
            Intrinsics.checkNotNullExpressionValue(investProfileRiskIcon, "investProfileRiskIcon");
            isNotAttached.setImageResourceAndHideIfEmpty(investProfileRiskIcon, intValue);
        }
        this.binding.investorProfileRiskLabel.setText(row.getHeadingRiskLabel());
        this.binding.investorProfileRiskText.setText(row.getHeadingRiskText());
        this.binding.investorProfileSuitableTitle.setText(row.getSuitableSectionTitle());
        this.binding.investorProfileSuitableText.setText(row.getSuitableSectionText());
        ButtonSimple buttonSimple = this.binding.startMiFidRedo;
        Intrinsics.checkNotNull(buttonSimple);
        ButtonSimple buttonSimple2 = buttonSimple;
        final UiModelCta showMiFidRedoCta = row.getShowMiFidRedoCta();
        if (showMiFidRedoCta != null) {
            buttonSimple.setStyle(showMiFidRedoCta.getStyle());
            ButtonSimple.setText$default(buttonSimple, showMiFidRedoCta.getLabel(), false, 2, null);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.account.advicecentre.viewholders.InvestorProfileViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    InvestorProfileViewHolder.bind$lambda$3$lambda$2$lambda$1(Function1.this, showMiFidRedoCta, view);
                }
            });
            z = true;
        } else {
            z = false;
        }
        buttonSimple2.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$3$lambda$2$lambda$1(Function1 function1, UiModelCta uiModelCta, View view) {
        function1.invoke(uiModelCta.getAction());
    }
}
