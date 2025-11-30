package com.moneyfarm.sections.certificates.selection.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionViewHolderModel;
import com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionViewHolderType;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSelectionHeaderViewHolderModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\fHÆ\u0003JG\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010 \u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0006HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionHeaderViewHolderModel;", "Lcom/moneyfarm/sections/certificates/selection/models/AbsProductSelectViewHolderModel;", "title", "", "markdown", "illustrationRes", "", "firstComplexProduct", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct;", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "isEmptyMessageVisible", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct;Lcom/moneyfarm/ui/viewholder/ViewHolderState;Z)V", "getTitle", "()Ljava/lang/String;", "getMarkdown", "getIllustrationRes", "()I", "getFirstComplexProduct", "()Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct;", "getViewHolderState", "()Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class ProductSelectionHeaderViewHolderModel extends AbsProductSelectViewHolderModel {
    public static final int $stable = 8;
    private final ProductSelectionViewHolderModel.ComplexProduct firstComplexProduct;
    private final int illustrationRes;
    private final boolean isEmptyMessageVisible;
    private final String markdown;
    private final String title;
    private final ViewHolderState viewHolderState;

    public static /* synthetic */ ProductSelectionHeaderViewHolderModel copy$default(ProductSelectionHeaderViewHolderModel productSelectionHeaderViewHolderModel, String str, String str2, int i, ProductSelectionViewHolderModel.ComplexProduct complexProduct, ViewHolderState viewHolderState, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = productSelectionHeaderViewHolderModel.title;
        }
        if ((i2 & 2) != 0) {
            str2 = productSelectionHeaderViewHolderModel.markdown;
        }
        if ((i2 & 4) != 0) {
            i = productSelectionHeaderViewHolderModel.illustrationRes;
        }
        if ((i2 & 8) != 0) {
            complexProduct = productSelectionHeaderViewHolderModel.firstComplexProduct;
        }
        if ((i2 & 16) != 0) {
            viewHolderState = productSelectionHeaderViewHolderModel.viewHolderState;
        }
        if ((i2 & 32) != 0) {
            z = productSelectionHeaderViewHolderModel.isEmptyMessageVisible;
        }
        ViewHolderState viewHolderState2 = viewHolderState;
        boolean z2 = z;
        return productSelectionHeaderViewHolderModel.copy(str, str2, i, complexProduct, viewHolderState2, z2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMarkdown() {
        return this.markdown;
    }

    /* renamed from: component3, reason: from getter */
    public final int getIllustrationRes() {
        return this.illustrationRes;
    }

    /* renamed from: component4, reason: from getter */
    public final ProductSelectionViewHolderModel.ComplexProduct getFirstComplexProduct() {
        return this.firstComplexProduct;
    }

    /* renamed from: component5, reason: from getter */
    public final ViewHolderState getViewHolderState() {
        return this.viewHolderState;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsEmptyMessageVisible() {
        return this.isEmptyMessageVisible;
    }

    public final ProductSelectionHeaderViewHolderModel copy(String title, String markdown, int illustrationRes, ProductSelectionViewHolderModel.ComplexProduct firstComplexProduct, ViewHolderState viewHolderState, boolean isEmptyMessageVisible) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        return new ProductSelectionHeaderViewHolderModel(title, markdown, illustrationRes, firstComplexProduct, viewHolderState, isEmptyMessageVisible);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductSelectionHeaderViewHolderModel)) {
            return false;
        }
        ProductSelectionHeaderViewHolderModel productSelectionHeaderViewHolderModel = (ProductSelectionHeaderViewHolderModel) other;
        return Intrinsics.areEqual(this.title, productSelectionHeaderViewHolderModel.title) && Intrinsics.areEqual(this.markdown, productSelectionHeaderViewHolderModel.markdown) && this.illustrationRes == productSelectionHeaderViewHolderModel.illustrationRes && Intrinsics.areEqual(this.firstComplexProduct, productSelectionHeaderViewHolderModel.firstComplexProduct) && this.viewHolderState == productSelectionHeaderViewHolderModel.viewHolderState && this.isEmptyMessageVisible == productSelectionHeaderViewHolderModel.isEmptyMessageVisible;
    }

    public int hashCode() {
        int hashCode = ((((this.title.hashCode() * 31) + this.markdown.hashCode()) * 31) + Integer.hashCode(this.illustrationRes)) * 31;
        ProductSelectionViewHolderModel.ComplexProduct complexProduct = this.firstComplexProduct;
        return ((((hashCode + (complexProduct == null ? 0 : complexProduct.hashCode())) * 31) + this.viewHolderState.hashCode()) * 31) + Boolean.hashCode(this.isEmptyMessageVisible);
    }

    public String toString() {
        return "ProductSelectionHeaderViewHolderModel(title=" + this.title + ", markdown=" + this.markdown + ", illustrationRes=" + this.illustrationRes + ", firstComplexProduct=" + this.firstComplexProduct + ", viewHolderState=" + this.viewHolderState + ", isEmptyMessageVisible=" + this.isEmptyMessageVisible + ")";
    }

    public /* synthetic */ ProductSelectionHeaderViewHolderModel(String str, String str2, int i, ProductSelectionViewHolderModel.ComplexProduct complexProduct, ViewHolderState viewHolderState, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : complexProduct, viewHolderState, (i2 & 32) != 0 ? false : z);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getMarkdown() {
        return this.markdown;
    }

    public final int getIllustrationRes() {
        return this.illustrationRes;
    }

    public final ProductSelectionViewHolderModel.ComplexProduct getFirstComplexProduct() {
        return this.firstComplexProduct;
    }

    public final ViewHolderState getViewHolderState() {
        return this.viewHolderState;
    }

    public final boolean isEmptyMessageVisible() {
        return this.isEmptyMessageVisible;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductSelectionHeaderViewHolderModel(String title, String markdown, int i, ProductSelectionViewHolderModel.ComplexProduct complexProduct, ViewHolderState viewHolderState, boolean z) {
        super(viewHolderState, null, ProductSelectionViewHolderType.Header.INSTANCE, 2, null);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        this.title = title;
        this.markdown = markdown;
        this.illustrationRes = i;
        this.firstComplexProduct = complexProduct;
        this.viewHolderState = viewHolderState;
        this.isEmptyMessageVisible = z;
    }
}
