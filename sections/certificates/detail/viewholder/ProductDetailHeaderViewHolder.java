package com.moneyfarm.sections.certificates.detail.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.EntryGsProductDetailHeaderBinding;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailHeaderViewHolderModel;
import com.moneyfarm.ui.PageView;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductDetailHeaderViewHolder.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailHeaderViewHolder;", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryGsProductDetailHeaderBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryGsProductDetailHeaderBinding;)V", "setItem", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailHeaderViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductDetailHeaderViewHolder extends ProductDetailViewHolder {
    private final EntryGsProductDetailHeaderBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ProductDetailHeaderViewHolder(EntryGsProductDetailHeaderBinding entryGsProductDetailHeaderBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryGsProductDetailHeaderBinding);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ProductDetailHeaderViewHolder(EntryGsProductDetailHeaderBinding entryGsProductDetailHeaderBinding) {
        super(r0, null);
        LinearLayout root = entryGsProductDetailHeaderBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = entryGsProductDetailHeaderBinding;
    }

    /* compiled from: ProductDetailHeaderViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailHeaderViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailHeaderViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProductDetailHeaderViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryGsProductDetailHeaderBinding inflate = EntryGsProductDetailHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ProductDetailHeaderViewHolder(inflate, null);
        }
    }

    public final void setItem(ProductDetailHeaderViewHolderModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        handleState(model.getState());
        this.binding.pageHeader.setIllustration(model.getIllustrationRes());
        this.binding.pageHeader.setTitle(model.getTitle());
        this.binding.pageHeader.setStyle(PageView.Style.PRIMARY);
        this.binding.pageHeader.setTags(model.getTags());
    }
}
