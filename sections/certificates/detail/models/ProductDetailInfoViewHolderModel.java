package com.moneyfarm.sections.certificates.detail.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailViewHolderType;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDetailInfoViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailInfoViewHolderModel;", "Lcom/moneyfarm/sections/certificates/detail/models/AbsProductDetailViewHolderModel;", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "text", "", "style", "Lcom/moneyfarm/ds/components/InfoBar$Style;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/lang/String;Lcom/moneyfarm/ds/components/InfoBar$Style;)V", "getText", "()Ljava/lang/String;", "getStyle", "()Lcom/moneyfarm/ds/components/InfoBar$Style;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductDetailInfoViewHolderModel extends AbsProductDetailViewHolderModel {
    public static final int $stable = 8;
    private final InfoBar.Style style;
    private final String text;

    public /* synthetic */ ProductDetailInfoViewHolderModel(ViewHolderState viewHolderState, String str, InfoBar.Style style, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? InfoBar.Style.FEATURE_SECONDARY : style);
    }

    public final InfoBar.Style getStyle() {
        return this.style;
    }

    public final String getText() {
        return this.text;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailInfoViewHolderModel(ViewHolderState viewHolderState, String text, InfoBar.Style style) {
        super(viewHolderState, null, ProductDetailViewHolderType.InfoBar.INSTANCE, 2, null);
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(style, "style");
        this.text = text;
        this.style = style;
    }
}
