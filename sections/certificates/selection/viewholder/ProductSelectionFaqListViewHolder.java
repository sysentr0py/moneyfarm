package com.moneyfarm.sections.certificates.selection.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.EntryGsFaqListBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionFaqListModel;
import defpackage.isNotAttached;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSelectionFaqListViewHolder.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionFaqListViewHolder;", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryGsFaqListBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryGsFaqListBinding;)V", "setItem", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionFaqListModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSelectionFaqListViewHolder extends ProductSelectionViewHolder {
    private final EntryGsFaqListBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ProductSelectionFaqListViewHolder(EntryGsFaqListBinding entryGsFaqListBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryGsFaqListBinding);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ProductSelectionFaqListViewHolder(EntryGsFaqListBinding entryGsFaqListBinding) {
        super(r0, null);
        LinearLayout root = entryGsFaqListBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = entryGsFaqListBinding;
        entryGsFaqListBinding.header.setText(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16790getProductSelectionGsFaqsTitleJxLJQgU(), new MfSParam[0]));
    }

    /* compiled from: ProductSelectionFaqListViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionFaqListViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionFaqListViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProductSelectionFaqListViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryGsFaqListBinding inflate = EntryGsFaqListBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ProductSelectionFaqListViewHolder(inflate, null);
        }
    }

    public final void setItem(ProductSelectionFaqListModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        handleState(model.getState());
        this.binding.faqList.setItems(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), model.getItems());
    }
}
