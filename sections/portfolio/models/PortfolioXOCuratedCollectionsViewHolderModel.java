package com.moneyfarm.sections.portfolio.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryHomeUIModel;
import com.moneyfarm.sections.instrument.discovery.XOUIStateModel;
import com.moneyfarm.sections.portfolio.models.AbsPortfolioViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioXOCuratedCollectionsViewHolderModel.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/portfolio/models/PortfolioXOCuratedCollectionsViewHolderModel;", "Lcom/moneyfarm/sections/portfolio/models/AbsPortfolioViewHolderModel;", "state", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "portfolioId", "", "product", "Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "collectionsUIModel", "Lcom/moneyfarm/sections/instrument/discovery/XODiscoveryHomeUIModel$SectionUIModel$CuratedCollections;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/lang/String;Lcom/moneyfarm/domain/entities/product/XOProductEntity;Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getPortfolioId", "()Ljava/lang/String;", "getProduct", "()Lcom/moneyfarm/domain/entities/product/XOProductEntity;", "getCollectionsUIModel-PJ4-ZhE", "()Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class PortfolioXOCuratedCollectionsViewHolderModel extends AbsPortfolioViewHolderModel {
    public static final int $stable = 8;
    private final XOUIStateModel<? extends List<? extends XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item>> collectionsUIModel;
    private final String portfolioId;
    private final XOProductEntity product;

    public /* synthetic */ PortfolioXOCuratedCollectionsViewHolderModel(ViewHolderState viewHolderState, String str, XOProductEntity xOProductEntity, XOUIStateModel xOUIStateModel, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, str, xOProductEntity, xOUIStateModel);
    }

    public /* synthetic */ PortfolioXOCuratedCollectionsViewHolderModel(ViewHolderState viewHolderState, String str, XOProductEntity xOProductEntity, XOUIStateModel xOUIStateModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : xOProductEntity, (i & 8) != 0 ? null : xOUIStateModel, null);
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final XOProductEntity getProduct() {
        return this.product;
    }

    /* renamed from: getCollectionsUIModel-PJ4-ZhE, reason: not valid java name */
    public final XOUIStateModel<? extends List<? extends XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item>> m20354getCollectionsUIModelPJ4ZhE() {
        return this.collectionsUIModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PortfolioXOCuratedCollectionsViewHolderModel(ViewHolderState state, String str, XOProductEntity xOProductEntity, XOUIStateModel<? extends List<? extends XODiscoveryHomeUIModel.SectionUIModel.CuratedCollections.Item>> xOUIStateModel) {
        super(state, AbsPortfolioViewHolderModel.Weight.XOCuratedCollections, "xo-curated-collections", PortfolioDetailCardType.XOCuratedCollections, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15636getPortfolioDiscoveryCollectionsCuratedTitleJxLJQgU(), new MfSParam[0]), null, null);
        Intrinsics.checkNotNullParameter(state, "state");
        this.portfolioId = str;
        this.product = xOProductEntity;
        this.collectionsUIModel = xOUIStateModel;
    }
}
