package com.moneyfarm.sections.certificates.selection.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.EntryGsProductSelectionCertificateBinding;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSelectionComplexProductViewHolder.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionComplexProductViewHolder;", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryGsProductSelectionCertificateBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryGsProductSelectionCertificateBinding;)V", "setItem", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSelectionComplexProductViewHolder extends ProductSelectionViewHolder {
    private final EntryGsProductSelectionCertificateBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ProductSelectionComplexProductViewHolder(EntryGsProductSelectionCertificateBinding entryGsProductSelectionCertificateBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryGsProductSelectionCertificateBinding);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ProductSelectionComplexProductViewHolder(EntryGsProductSelectionCertificateBinding entryGsProductSelectionCertificateBinding) {
        super(r0, null);
        LinearLayout root = entryGsProductSelectionCertificateBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = entryGsProductSelectionCertificateBinding;
    }

    /* compiled from: ProductSelectionComplexProductViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionComplexProductViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionComplexProductViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProductSelectionComplexProductViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryGsProductSelectionCertificateBinding inflate = EntryGsProductSelectionCertificateBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ProductSelectionComplexProductViewHolder(inflate, null);
        }
    }

    public final void setItem(ProductSelectionViewHolderModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        handleState(model.getState());
        ProductSelectionBindingUtilsKt.bind(this.binding, model.getComplexProduct(), model.getState() == ViewHolderState.LOADING);
    }
}
