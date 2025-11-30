package com.moneyfarm.sections.certificates.detail.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailViewHolderType;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDetailHeaderViewHolderModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0003\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailHeaderViewHolderModel;", "Lcom/moneyfarm/sections/certificates/detail/models/AbsProductDetailViewHolderModel;", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "title", "", "tags", "", "Lcom/moneyfarm/sections/dashboard/shared/models/UiModelTag;", "illustrationRes", "", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/lang/String;Ljava/util/List;I)V", "getTitle", "()Ljava/lang/String;", "getTags", "()Ljava/util/List;", "getIllustrationRes", "()I", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductDetailHeaderViewHolderModel extends AbsProductDetailViewHolderModel {
    public static final int $stable = 8;
    private final int illustrationRes;
    private final List<UiModelTag> tags;
    private final String title;

    public /* synthetic */ ProductDetailHeaderViewHolderModel(ViewHolderState viewHolderState, String str, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? 0 : i);
    }

    public final int getIllustrationRes() {
        return this.illustrationRes;
    }

    public final List<UiModelTag> getTags() {
        return this.tags;
    }

    public final String getTitle() {
        return this.title;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailHeaderViewHolderModel(ViewHolderState viewHolderState, String title, List<UiModelTag> tags, int i) {
        super(viewHolderState, null, ProductDetailViewHolderType.Header.INSTANCE, 2, null);
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.title = title;
        this.tags = tags;
        this.illustrationRes = i;
    }
}
