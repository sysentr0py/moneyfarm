package com.moneyfarm.sections.thematics.fragments.recap.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.thematics.fragments.recap.models.ThematicsViewHolderType;
import com.moneyfarm.ui.portfolio.PortfolioAssetBreakdownView;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThematicsRecapAssetBreakdownViewHolderModel.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/thematics/fragments/recap/models/ThematicsRecapAssetBreakdownViewHolderModel;", "Lcom/moneyfarm/sections/thematics/fragments/recap/models/AbsThematicsRecapViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "sectionHeader", "", "assetClasses", "", "Lcom/moneyfarm/ui/portfolio/PortfolioAssetBreakdownView$ItemUI;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/lang/String;Ljava/util/List;)V", "getAssetClasses", "()Ljava/util/List;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ThematicsRecapAssetBreakdownViewHolderModel extends AbsThematicsRecapViewHolderModel {
    public static final int $stable = 8;
    private final List<PortfolioAssetBreakdownView.ItemUI> assetClasses;

    public /* synthetic */ ThematicsRecapAssetBreakdownViewHolderModel(ViewHolderState viewHolderState, String str, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17382getThematicsPagePortfolioRecapCompositionTitleJxLJQgU(), new MfSParam[0]) : str, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<PortfolioAssetBreakdownView.ItemUI> getAssetClasses() {
        return this.assetClasses;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThematicsRecapAssetBreakdownViewHolderModel(ViewHolderState state, String sectionHeader, List<PortfolioAssetBreakdownView.ItemUI> assetClasses) {
        super(state, 1, "asset_breakdown", ThematicsViewHolderType.AssetBreakdown.INSTANCE, sectionHeader, null);
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(sectionHeader, "sectionHeader");
        Intrinsics.checkNotNullParameter(assetClasses, "assetClasses");
        this.assetClasses = assetClasses;
    }
}
