package com.moneyfarm.sections.portfolio.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.EntryPortfolioDetailSippTransferBinding;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioSippTransfersViewHolderModel;
import defpackage.isNotAttached;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioSippTransfersViewHolder.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioSippTransfersViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailSippTransferBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/moneyfarm/databinding/EntryPortfolioDetailSippTransferBinding;Landroid/view/ViewGroup;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntryPortfolioDetailSippTransferBinding;", "setItem", "", "item", "Lcom/moneyfarm/sections/portfolio/models/PortfolioSippTransfersViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioSippTransfersViewHolder extends AbsPortfolioViewHolder {
    private final EntryPortfolioDetailSippTransferBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioSippTransfersViewHolder(EntryPortfolioDetailSippTransferBinding binding, ViewGroup parent) {
        super(binding.getRoot(), parent);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.binding = binding;
    }

    public final EntryPortfolioDetailSippTransferBinding getBinding() {
        return this.binding;
    }

    /* compiled from: PortfolioSippTransfersViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioSippTransfersViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioSippTransfersViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioSippTransfersViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryPortfolioDetailSippTransferBinding inflate = EntryPortfolioDetailSippTransferBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new PortfolioSippTransfersViewHolder(inflate, parent);
        }
    }

    public final void setItem(final PortfolioSippTransfersViewHolderModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.setItem((AbsPortfolioViewHolderModel) item);
        getTitleView();
        ImageView portfolioSippTransferIcon = this.binding.portfolioSippTransferIcon;
        Intrinsics.checkNotNullExpressionValue(portfolioSippTransferIcon, "portfolioSippTransferIcon");
        isNotAttached.setUniconsIconWithRoundBGAndHideIfEmpty$default(portfolioSippTransferIcon, HugeIcons.INSTANCE.getIcon("telegram"), 0, 0, 0, 0, 30, null);
        this.binding.portfolioSippTransferTitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15588getPortfolioDetailsSippTransfersCardTitleJxLJQgU(), new MfSParam[0]));
        this.binding.portfolioSippTransferSubtitle.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15587getPortfolioDetailsSippTransfersCardSubtitleJxLJQgU(), new MfSParam[0]));
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioSippTransfersViewHolder$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PortfolioSippTransfersViewHolder.setItem$lambda$0(PortfolioSippTransfersViewHolderModel.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$0(PortfolioSippTransfersViewHolderModel portfolioSippTransfersViewHolderModel, View view) {
        portfolioSippTransfersViewHolderModel.getOnClick().invoke();
    }
}
