package com.moneyfarm.sections.certificates.detail.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailViewHolderType;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDetailFeaturesViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailFeaturesViewHolderModel;", "Lcom/moneyfarm/sections/certificates/detail/models/AbsProductDetailViewHolderModel;", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "storyCardItems", "", "Lcom/moneyfarm/ui/FeatureList$Item;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/util/List;)V", "getStoryCardItems", "()Ljava/util/List;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductDetailFeaturesViewHolderModel extends AbsProductDetailViewHolderModel {
    public static final int $stable = 8;
    private final List<FeatureList.Item> storyCardItems;

    public /* synthetic */ ProductDetailFeaturesViewHolderModel(ViewHolderState viewHolderState, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? CollectionsKt.emptyList() : list);
    }

    public final List<FeatureList.Item> getStoryCardItems() {
        return this.storyCardItems;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailFeaturesViewHolderModel(ViewHolderState viewHolderState, List<FeatureList.Item> storyCardItems) {
        super(viewHolderState, null, ProductDetailViewHolderType.Features.INSTANCE, 2, null);
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(storyCardItems, "storyCardItems");
        this.storyCardItems = storyCardItems;
    }
}
