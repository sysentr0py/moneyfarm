package com.moneyfarm.sections.certificates.detail.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.EntryGsProductDetailFeaturesBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailFeaturesViewHolderModel;
import defpackage.isNotAttached;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDetailFeaturesViewHolder.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailFeaturesViewHolder;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryGsProductDetailFeaturesBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryGsProductDetailFeaturesBinding;)V", "setItem", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailFeaturesViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductDetailFeaturesViewHolder extends ProductDetailViewHolder {
    private final EntryGsProductDetailFeaturesBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ProductDetailFeaturesViewHolder(EntryGsProductDetailFeaturesBinding entryGsProductDetailFeaturesBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryGsProductDetailFeaturesBinding);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ProductDetailFeaturesViewHolder(EntryGsProductDetailFeaturesBinding entryGsProductDetailFeaturesBinding) {
        super(r0, null);
        LinearLayout root = entryGsProductDetailFeaturesBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = entryGsProductDetailFeaturesBinding;
        TextView productDetailBannersTitle = entryGsProductDetailFeaturesBinding.productDetailBannersTitle;
        Intrinsics.checkNotNullExpressionValue(productDetailBannersTitle, "productDetailBannersTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(productDetailBannersTitle, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16099getProductDetailGsAdvantagesTitleJxLJQgU(), new MfSParam[0]));
    }

    /* compiled from: ProductDetailFeaturesViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailFeaturesViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailFeaturesViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProductDetailFeaturesViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryGsProductDetailFeaturesBinding inflate = EntryGsProductDetailFeaturesBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ProductDetailFeaturesViewHolder(inflate, null);
        }
    }

    public final void setItem(ProductDetailFeaturesViewHolderModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        super.handleState(model.getState());
        this.binding.features.setItems(model.getStoryCardItems());
    }
}
