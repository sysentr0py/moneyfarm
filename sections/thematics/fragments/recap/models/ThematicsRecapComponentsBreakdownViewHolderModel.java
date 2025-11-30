package com.moneyfarm.sections.thematics.fragments.recap.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsViewHolderType;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRecapComponentsBreakdownViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapComponentsBreakdownViewHolderModel;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/AbsThematicsRecapViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "components", "", "Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView$ItemUI;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/util/List;)V", "getComponents", "()Ljava/util/List;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapComponentsBreakdownViewHolderModel extends AbsThematicsRecapViewHolderModel {
    public static final int $stable = 8;
    private final List<PortfolioComponentsBreakdownView.ItemUI> components;

    public /* synthetic */ ThematicsRecapComponentsBreakdownViewHolderModel(ViewHolderState viewHolderState, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<PortfolioComponentsBreakdownView.ItemUI> getComponents() {
        return this.components;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapComponentsBreakdownViewHolderModel(ViewHolderState state, List<PortfolioComponentsBreakdownView.ItemUI> components) {
        super(state, 1, "components_breakdown", ThematicsViewHolderType.ComponentsBreakdown.INSTANCE, null, 16, null);
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(components, "components");
        this.components = components;
    }
}
