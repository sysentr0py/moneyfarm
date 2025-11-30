package com.moneyfarm.sections.portfolio.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import com.moneyfarm.databinding.EntryPortfolioDetailAssetAllocationCardBinding;
import com.moneyfarm.domain.entities.portfolio.PortfolioCompositionEntity;
import com.moneyfarm.sections.portfolio.models.PortfolioAssetAllocationViewHolderModel;
import com.moneyfarm.ui.common.ViewHolderAssetAllocation;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioAssetAllocationViewHolder.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioAssetAllocationViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailAssetAllocationCardBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/moneyfarm/databinding/EntryPortfolioDetailAssetAllocationCardBinding;Landroid/view/ViewGroup;)V", "viewHolderAssetAllocation", "Lcom/moneyfarm/ui/common/ViewHolderAssetAllocation;", "setItem", "", "data", "Lcom/moneyfarm/sections/portfolio/models/PortfolioAssetAllocationViewHolderModel;", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioAssetAllocationViewHolder extends AbsPortfolioViewHolder {
    private final ViewHolderAssetAllocation viewHolderAssetAllocation;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioAssetAllocationViewHolder(EntryPortfolioDetailAssetAllocationCardBinding binding, ViewGroup parent) {
        super(binding.getRoot(), parent);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        LinearLayout root = binding.portfolioAssetAllocation.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.viewHolderAssetAllocation = new ViewHolderAssetAllocation(root);
    }

    /* compiled from: PortfolioAssetAllocationViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioAssetAllocationViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioAssetAllocationViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioAssetAllocationViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryPortfolioDetailAssetAllocationCardBinding inflate = EntryPortfolioDetailAssetAllocationCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new PortfolioAssetAllocationViewHolder(inflate, parent);
        }
    }

    public final void setItem(PortfolioAssetAllocationViewHolderModel data, Fragment fragment) {
        List<PortfolioCompositionEntity.Asset> emptyList;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.setItem(data);
        ViewHolderAssetAllocation viewHolderAssetAllocation = this.viewHolderAssetAllocation;
        ViewHolderAssetAllocation.Mode mode = ViewHolderAssetAllocation.Mode.PortfolioDetails;
        PortfolioCompositionEntity portfolioComposition = data.getPortfolioComposition();
        if (portfolioComposition == null || (emptyList = portfolioComposition.getAssets()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        viewHolderAssetAllocation.setItem(fragment, mode, emptyList, null, null, null, data.getMoreButtonLabel(), data.getMoreButtonCallback());
    }
}
