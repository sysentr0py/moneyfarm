package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioCompositionViewHolderModel.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioCompositionViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "headerTitle", "", "internalTitle", "components", "", "Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView$ItemUI;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getInternalTitle", "()Ljava/lang/String;", "getComponents", "()Ljava/util/List;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioCompositionViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final List<PortfolioComponentsBreakdownView.ItemUI> components;
    private final String internalTitle;

    public /* synthetic */ PortfolioCompositionViewHolderModel(ViewHolderState viewHolderState, String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final String getInternalTitle() {
        return this.internalTitle;
    }

    public final List<PortfolioComponentsBreakdownView.ItemUI> getComponents() {
        return this.components;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioCompositionViewHolderModel(ViewHolderState state, String headerTitle, String internalTitle, List<PortfolioComponentsBreakdownView.ItemUI> components) {
        super(state, AbsPortfolioViewHolderModel.Weight.Composition, "portfolio-themes", PortfolioDetailCardType.Composition, headerTitle, null, null);
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
        Intrinsics.checkNotNullParameter(internalTitle, "internalTitle");
        Intrinsics.checkNotNullParameter(components, "components");
        this.internalTitle = internalTitle;
        this.components = components;
    }
}
