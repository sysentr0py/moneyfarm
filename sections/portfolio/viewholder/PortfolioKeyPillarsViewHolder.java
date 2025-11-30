package com.moneyfarm.sections.portfolio.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.EntryPortfolioDetailKeyPillarsBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioKeyPillarsViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioPillarsUIModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioKeyPillarsViewHolder.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00126\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0005\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R>\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioKeyPillarsViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailKeyPillarsBinding;", "onLaunchDiscover", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "portfolioId", "productId", "", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/moneyfarm/databinding/EntryPortfolioDetailKeyPillarsBinding;Lkotlin/jvm/functions/Function2;Landroid/view/ViewGroup;)V", "getBinding", "()Lcom/moneyfarm/databinding/EntryPortfolioDetailKeyPillarsBinding;", "setItem", "item", "Lcom/moneyfarm/sections/portfolio/models/PortfolioKeyPillarsViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioKeyPillarsViewHolder extends AbsPortfolioViewHolder {
    private final EntryPortfolioDetailKeyPillarsBinding binding;
    private final Function2<String, String, Unit> onLaunchDiscover;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public final EntryPortfolioDetailKeyPillarsBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioKeyPillarsViewHolder(EntryPortfolioDetailKeyPillarsBinding binding, Function2<? super String, ? super String, Unit> onLaunchDiscover, ViewGroup parent) {
        super(binding.getRoot(), parent);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(onLaunchDiscover, "onLaunchDiscover");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.binding = binding;
        this.onLaunchDiscover = onLaunchDiscover;
        binding.cta.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15810getPortfolioPillarsSectionCtaJxLJQgU(), new MfSParam[0]));
    }

    /* compiled from: PortfolioKeyPillarsViewHolder.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000726\u0010\b\u001a2\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\t¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioKeyPillarsViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioKeyPillarsViewHolder;", "parent", "Landroid/view/ViewGroup;", "onLaunchDiscover", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "portfolioId", "productId", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioKeyPillarsViewHolder get(ViewGroup parent, Function2<? super String, ? super String, Unit> onLaunchDiscover) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(onLaunchDiscover, "onLaunchDiscover");
            EntryPortfolioDetailKeyPillarsBinding inflate = EntryPortfolioDetailKeyPillarsBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new PortfolioKeyPillarsViewHolder(inflate, onLaunchDiscover, parent);
        }
    }

    public final void setItem(final PortfolioKeyPillarsViewHolderModel item) {
        boolean z;
        Intrinsics.checkNotNullParameter(item, "item");
        super.setItem((AbsPortfolioViewHolderModel) item);
        EntryPortfolioDetailKeyPillarsBinding entryPortfolioDetailKeyPillarsBinding = this.binding;
        LinearLayout root = entryPortfolioDetailKeyPillarsBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        LinearLayout linearLayout = root;
        PortfolioPillarsUIModel uiModel = item.getUiModel();
        if (uiModel != null) {
            View.OnClickListener onClickListener = (item.getPortfolioId() == null || item.getProductId() == null) ? null : new View.OnClickListener() { // from class: com.moneyfarm.sections.portfolio.viewholder.PortfolioKeyPillarsViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioKeyPillarsViewHolder.setItem$lambda$2$lambda$1$lambda$0(PortfolioKeyPillarsViewHolder.this, item, view);
                }
            };
            entryPortfolioDetailKeyPillarsBinding.description.setText(MfS.INSTANCE.m12700smithersCeaDx_A(uiModel.m20343getDescriptionKeyJxLJQgU(), new MfSParam[0]));
            entryPortfolioDetailKeyPillarsBinding.features.setItems(uiModel.getFeatures());
            entryPortfolioDetailKeyPillarsBinding.cta.setOnClickListener(onClickListener);
            z = true;
        } else {
            z = false;
        }
        linearLayout.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setItem$lambda$2$lambda$1$lambda$0(PortfolioKeyPillarsViewHolder portfolioKeyPillarsViewHolder, PortfolioKeyPillarsViewHolderModel portfolioKeyPillarsViewHolderModel, View view) {
        portfolioKeyPillarsViewHolder.onLaunchDiscover.invoke(portfolioKeyPillarsViewHolderModel.getPortfolioId(), portfolioKeyPillarsViewHolderModel.getProductId());
    }
}
