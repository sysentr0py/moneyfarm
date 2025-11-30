package com.moneyfarm.sections.thematics.fragments.portfolioSelector;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.models.PortfolioSelectorModel;
import com.moneyfarm.sections.thematics.fragments.portfolioSelector.models.UIPortfolio;
import com.moneyfarm.ui.PortfolioSelector;
import defpackage.TYPE_HEADER;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioSelectorAdapter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0016\u0017\u0018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0014\u0010\t\u001a\u00020\n2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\rH\u0016J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorAdapter$PortfolioSelectorHolder;", "<init>", "()V", "portfolios", "Ljava/util/ArrayList;", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/PortfolioSelectorModel;", "Lkotlin/collections/ArrayList;", "updatePortfolios", "", "", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "getItemCount", "Companion", "PortfolioSelectorHolder", "PortfolioSelectSelectorHolder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioSelectorAdapter extends RecyclerView.Adapter<PortfolioSelectorHolder> {
    public static final int TYPE_PORTFOLIO_SELECTOR = 1;
    private final ArrayList<PortfolioSelectorModel> portfolios = new ArrayList<>();
    public static final int $stable = 8;

    public final void updatePortfolios(List<? extends PortfolioSelectorModel> portfolios) {
        Intrinsics.checkNotNullParameter(portfolios, "portfolios");
        ArrayList<PortfolioSelectorModel> arrayList = this.portfolios;
        arrayList.clear();
        arrayList.addAll(portfolios);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (this.portfolios.get(position) instanceof UIPortfolio) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public PortfolioSelectorHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new PortfolioSelectSelectorHolder(new PortfolioSelector(context, null, 0, 6, null));
        }
        throw new IllegalArgumentException("Not a valid view type");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(PortfolioSelectorHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!(holder instanceof PortfolioSelectSelectorHolder)) {
            throw new NoWhenBranchMatchedException();
        }
        PortfolioSelectorModel portfolioSelectorModel = this.portfolios.get(position);
        Intrinsics.checkNotNull(portfolioSelectorModel, "null cannot be cast to non-null type com.moneyfarm.sections.thematics.fragments.portfolioSelector.models.UIPortfolio");
        ((PortfolioSelectSelectorHolder) holder).bind((UIPortfolio) portfolioSelectorModel);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getGlobalSize() {
        return this.portfolios.size();
    }

    /* compiled from: PortfolioSelectorAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorAdapter$PortfolioSelectorHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorAdapter$PortfolioSelectSelectorHolder;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class PortfolioSelectorHolder extends RecyclerView.ViewHolder {
        public static final int $stable = 8;

        public /* synthetic */ PortfolioSelectorHolder(View view, DefaultConstructorMarker defaultConstructorMarker) {
            this(view);
        }

        private PortfolioSelectorHolder(View view) {
            super(view);
        }
    }

    /* compiled from: PortfolioSelectorAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorAdapter$PortfolioSelectSelectorHolder;", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/PortfolioSelectorAdapter$PortfolioSelectorHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "bind", "", "portfolio", "Lcom/moneyfarm/sections/thematics/fragments/portfolioSelector/models/UIPortfolio;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class PortfolioSelectSelectorHolder extends PortfolioSelectorHolder {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PortfolioSelectSelectorHolder(View view) {
            super(view, null);
            Intrinsics.checkNotNullParameter(view, "view");
            TYPE_HEADER.setRecyclerViewLayoutParamsFill(view);
        }

        public final void bind(UIPortfolio portfolio) {
            Intrinsics.checkNotNullParameter(portfolio, "portfolio");
            View view = this.itemView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ui.PortfolioSelector");
            ((PortfolioSelector) view).setupComponent(portfolio);
        }
    }
}
