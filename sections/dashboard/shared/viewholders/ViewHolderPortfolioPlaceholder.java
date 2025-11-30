package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.EntryInvestmentsPortfolioPlaceholderBinding;
import com.moneyfarm.sections.dashboard.shared.models.PortfolioPlaceholderRow;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.models.UiModelCta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewHolderPortfolioPlaceholder.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderPortfolioPlaceholder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryInvestmentsPortfolioPlaceholderBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryInvestmentsPortfolioPlaceholderBinding;)V", "setItem", "", "row", "Lcom/moneyfarm/sections/dashboard/shared/models/PortfolioPlaceholderRow;", "onAction", "Lkotlin/Function1;", "Lcom/moneyfarm/ui/models/UiModelCta$Action;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderPortfolioPlaceholder extends RecyclerView.ViewHolder {
    private final EntryInvestmentsPortfolioPlaceholderBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderPortfolioPlaceholder(EntryInvestmentsPortfolioPlaceholderBinding binding) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
    }

    /* compiled from: ViewHolderPortfolioPlaceholder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderPortfolioPlaceholder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderPortfolioPlaceholder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewHolderPortfolioPlaceholder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryInvestmentsPortfolioPlaceholderBinding inflate = EntryInvestmentsPortfolioPlaceholderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ViewHolderPortfolioPlaceholder(inflate);
        }
    }

    public final void setItem(final PortfolioPlaceholderRow row, final Function1<? super UiModelCta.Action, Unit> onAction) {
        Intrinsics.checkNotNullParameter(row, "row");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        this.binding.portfolioPlaceholderInfo.setText(row.getInfo());
        this.binding.portfolioPlaceholderName.setText(row.getTitle());
        ButtonSimple buttonSimple = this.binding.portfolioPlaceholderCta;
        buttonSimple.setStyle(row.getCta().getStyle());
        ButtonSimple.setText$default(buttonSimple, row.getCta().getLabel(), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderPortfolioPlaceholder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHolderPortfolioPlaceholder.setItem$lambda$1$lambda$0(Function1.this, row, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$1$lambda$0(Function1 function1, PortfolioPlaceholderRow portfolioPlaceholderRow, View view) {
        function1.invoke(portfolioPlaceholderRow.getCta().getAction());
    }
}
