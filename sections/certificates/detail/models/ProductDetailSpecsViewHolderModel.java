package com.moneyfarm.sections.certificates.detail.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailViewHolderType;
import com.moneyfarm.ui.Table;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDetailSpecsViewHolderModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0001#B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J7\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\nHÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0015\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailSpecsViewHolderModel;", "Lcom/moneyfarm/sections/certificates/detail/models/AbsProductDetailViewHolderModel;", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "title", "", "tabsList", "", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailSpecsViewHolderModel$Tab;", "selectedPosition", "", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/lang/String;Ljava/util/List;I)V", "getViewHolderState", "()Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "getTitle", "()Ljava/lang/String;", "getTabsList", "()Ljava/util/List;", "getSelectedPosition", "()I", GsRoute.SELECTED_TAB_KEY, "getSelectedTab", "()Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailSpecsViewHolderModel$Tab;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "Tab", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ProductDetailSpecsViewHolderModel extends AbsProductDetailViewHolderModel {
    public static final int $stable = 8;
    private final int selectedPosition;
    private final List<Tab> tabsList;
    private final String title;
    private final ViewHolderState viewHolderState;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductDetailSpecsViewHolderModel copy$default(ProductDetailSpecsViewHolderModel productDetailSpecsViewHolderModel, ViewHolderState viewHolderState, String str, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            viewHolderState = productDetailSpecsViewHolderModel.viewHolderState;
        }
        if ((i2 & 2) != 0) {
            str = productDetailSpecsViewHolderModel.title;
        }
        if ((i2 & 4) != 0) {
            list = productDetailSpecsViewHolderModel.tabsList;
        }
        if ((i2 & 8) != 0) {
            i = productDetailSpecsViewHolderModel.selectedPosition;
        }
        return productDetailSpecsViewHolderModel.copy(viewHolderState, str, list, i);
    }

    /* renamed from: component1, reason: from getter */
    public final ViewHolderState getViewHolderState() {
        return this.viewHolderState;
    }

    /* renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<Tab> component3() {
        return this.tabsList;
    }

    /* renamed from: component4, reason: from getter */
    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final ProductDetailSpecsViewHolderModel copy(ViewHolderState viewHolderState, String title, List<Tab> tabsList, int selectedPosition) {
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tabsList, "tabsList");
        return new ProductDetailSpecsViewHolderModel(viewHolderState, title, tabsList, selectedPosition);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetailSpecsViewHolderModel)) {
            return false;
        }
        ProductDetailSpecsViewHolderModel productDetailSpecsViewHolderModel = (ProductDetailSpecsViewHolderModel) other;
        return this.viewHolderState == productDetailSpecsViewHolderModel.viewHolderState && Intrinsics.areEqual(this.title, productDetailSpecsViewHolderModel.title) && Intrinsics.areEqual(this.tabsList, productDetailSpecsViewHolderModel.tabsList) && this.selectedPosition == productDetailSpecsViewHolderModel.selectedPosition;
    }

    public int hashCode() {
        return (((((this.viewHolderState.hashCode() * 31) + this.title.hashCode()) * 31) + this.tabsList.hashCode()) * 31) + Integer.hashCode(this.selectedPosition);
    }

    public String toString() {
        return "ProductDetailSpecsViewHolderModel(viewHolderState=" + this.viewHolderState + ", title=" + this.title + ", tabsList=" + this.tabsList + ", selectedPosition=" + this.selectedPosition + ")";
    }

    public final ViewHolderState getViewHolderState() {
        return this.viewHolderState;
    }

    public /* synthetic */ ProductDetailSpecsViewHolderModel(ViewHolderState viewHolderState, String str, List list, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i2 & 2) != 0 ? MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16202getProductDetailGsTableTitleJxLJQgU(), new MfSParam[0]) : str, (i2 & 4) != 0 ? CollectionsKt.emptyList() : list, (i2 & 8) != 0 ? 0 : i);
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<Tab> getTabsList() {
        return this.tabsList;
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailSpecsViewHolderModel(ViewHolderState viewHolderState, String title, List<Tab> tabsList, int i) {
        super(viewHolderState, null, ProductDetailViewHolderType.Specifications.INSTANCE, 2, null);
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(tabsList, "tabsList");
        this.viewHolderState = viewHolderState;
        this.title = title;
        this.tabsList = tabsList;
        this.selectedPosition = i;
    }

    public final Tab getSelectedTab() {
        return this.tabsList.get(this.selectedPosition);
    }

    /* compiled from: ProductDetailSpecsViewHolderModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailSpecsViewHolderModel$Tab;", "", "selectorTitle", "", "tableRows", "Lcom/moneyfarm/ui/Table$SectionModel;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/ui/Table$SectionModel;)V", "getSelectorTitle", "()Ljava/lang/String;", "getTableRows", "()Lcom/moneyfarm/ui/Table$SectionModel;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Tab {
        public static final int $stable = 8;
        private final String selectorTitle;
        private final Table.SectionModel tableRows;

        public Tab(String selectorTitle, Table.SectionModel tableRows) {
            Intrinsics.checkNotNullParameter(selectorTitle, "selectorTitle");
            Intrinsics.checkNotNullParameter(tableRows, "tableRows");
            this.selectorTitle = selectorTitle;
            this.tableRows = tableRows;
        }

        public final String getSelectorTitle() {
            return this.selectorTitle;
        }

        public final Table.SectionModel getTableRows() {
            return this.tableRows;
        }
    }
}
