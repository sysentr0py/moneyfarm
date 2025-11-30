package com.moneyfarm.sections.certificates.selection.viewholder;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.EntryGsTalkToConsultantBinding;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionTalkToConsultantModel;
import com.moneyfarm.sections.certificates.shared.viewholders.ProductTalkToConsultantViewBinding;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSelectionTalkToConsultantViewHolder.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionTalkToConsultantViewHolder;", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryGsTalkToConsultantBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryGsTalkToConsultantBinding;)V", "viewBinder", "Lcom/moneyfarm/sections/certificates/shared/viewholders/ProductTalkToConsultantViewBinding;", "setItem", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionTalkToConsultantModel;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSelectionTalkToConsultantViewHolder extends ProductSelectionViewHolder {
    private final ProductTalkToConsultantViewBinding viewBinder;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ProductSelectionTalkToConsultantViewHolder(EntryGsTalkToConsultantBinding entryGsTalkToConsultantBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryGsTalkToConsultantBinding);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ProductSelectionTalkToConsultantViewHolder(EntryGsTalkToConsultantBinding entryGsTalkToConsultantBinding) {
        super(r0, null);
        LinearLayout root = entryGsTalkToConsultantBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.viewBinder = new ProductTalkToConsultantViewBinding(entryGsTalkToConsultantBinding);
    }

    /* compiled from: ProductSelectionTalkToConsultantViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionTalkToConsultantViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionTalkToConsultantViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProductSelectionTalkToConsultantViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryGsTalkToConsultantBinding inflate = EntryGsTalkToConsultantBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ProductSelectionTalkToConsultantViewHolder(inflate, null);
        }
    }

    public final void setItem(ProductSelectionTalkToConsultantModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        handleState(model.getViewHolderState());
        this.viewBinder.setCallback(model.getCallback());
    }
}
