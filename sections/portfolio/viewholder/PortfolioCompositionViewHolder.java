package com.moneyfarm.sections.portfolio.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.EntryPortfolioDetailThemesCardBinding;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.sections.portfolio.models.PortfolioCompositionViewHolderModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioCompositionViewHolder.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioCompositionViewHolder;", "Lcom/moneyfarm/sections/portfolio/viewholder/AbsPortfolioViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryPortfolioDetailThemesCardBinding;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Lcom/moneyfarm/databinding/EntryPortfolioDetailThemesCardBinding;Landroid/view/ViewGroup;)V", "setItem", "", "data", "Lcom/moneyfarm/sections/portfolio/models/PortfolioCompositionViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioCompositionViewHolder extends AbsPortfolioViewHolder {
    private final EntryPortfolioDetailThemesCardBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioCompositionViewHolder(EntryPortfolioDetailThemesCardBinding binding, ViewGroup parent) {
        super(binding.getRoot(), parent);
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.binding = binding;
    }

    /* compiled from: PortfolioCompositionViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioCompositionViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/portfolio/viewholder/PortfolioCompositionViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PortfolioCompositionViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryPortfolioDetailThemesCardBinding inflate = EntryPortfolioDetailThemesCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new PortfolioCompositionViewHolder(inflate, parent);
        }
    }

    public final void setItem(PortfolioCompositionViewHolderModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.setItem((AbsPortfolioViewHolderModel) data);
        this.binding.portfolioComponentsBreakdown.setup(data.getInternalTitle(), data.getComponents());
    }
}
