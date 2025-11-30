package com.moneyfarm.sections.certificates.selection.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryGsProductSelectionCertificateBinding;
import com.moneyfarm.databinding.EntryGsProductSelectionHeaderBinding;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionHeaderViewHolderModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionViewHolderModel;
import com.moneyfarm.ui.PageView;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import defpackage.isNotAttached;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSelectionHeaderViewHolder.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\b\u0010\n\u001a\u00020\u000bH\u0002J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionHeaderViewHolder;", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionViewHolder;", "binding", "Lcom/moneyfarm/databinding/EntryGsProductSelectionHeaderBinding;", "<init>", "(Lcom/moneyfarm/databinding/EntryGsProductSelectionHeaderBinding;)V", "setItem", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionHeaderViewHolderModel;", "createNotificationView", "Landroid/view/View;", "createCertificateView", "complexProduct", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct;", "isLoading", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSelectionHeaderViewHolder extends ProductSelectionViewHolder {
    private final EntryGsProductSelectionHeaderBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ ProductSelectionHeaderViewHolder(EntryGsProductSelectionHeaderBinding entryGsProductSelectionHeaderBinding, DefaultConstructorMarker defaultConstructorMarker) {
        this(entryGsProductSelectionHeaderBinding);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ProductSelectionHeaderViewHolder(EntryGsProductSelectionHeaderBinding entryGsProductSelectionHeaderBinding) {
        super(r0, null);
        LinearLayout root = entryGsProductSelectionHeaderBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = entryGsProductSelectionHeaderBinding;
        entryGsProductSelectionHeaderBinding.pageHeader.setStyle(PageView.Style.TERTIARY);
    }

    /* compiled from: ProductSelectionHeaderViewHolder.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionHeaderViewHolder$Companion;", "", "<init>", "()V", "get", "Lcom/moneyfarm/sections/certificates/selection/viewholder/ProductSelectionHeaderViewHolder;", "parent", "Landroid/view/ViewGroup;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProductSelectionHeaderViewHolder get(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            EntryGsProductSelectionHeaderBinding inflate = EntryGsProductSelectionHeaderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            return new ProductSelectionHeaderViewHolder(inflate, null);
        }
    }

    public final void setItem(ProductSelectionHeaderViewHolderModel model) {
        View createCertificateView;
        Intrinsics.checkNotNullParameter(model, "model");
        handleState(model.getState());
        this.binding.pageHeader.setTitle(model.getTitle());
        this.binding.pageHeader.setMarkdown(model.getMarkdown());
        this.binding.pageHeader.setIllustration(model.getIllustrationRes());
        PageView pageView = this.binding.pageHeader;
        if (model.getState() == ViewHolderState.READY && model.isEmptyMessageVisible()) {
            createCertificateView = createNotificationView();
        } else {
            createCertificateView = createCertificateView(model.getFirstComplexProduct(), model.getState() == ViewHolderState.LOADING);
        }
        pageView.setOverlayView(createCertificateView);
    }

    private final View createNotificationView() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        NotificationView notificationView = new NotificationView(context, null, 0, 6, null);
        NotificationView.setStyle$default(notificationView, NotificationType.Info.INSTANCE, false, false, 6, null);
        notificationView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16787getProductSelectionGsEmptyMessageJxLJQgU(), new MfSParam[0]));
        notificationView.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        NotificationView notificationView2 = notificationView;
        isNotAttached.setupMargins(notificationView2, R.dimen.CommonMargin16);
        return notificationView2;
    }

    private final View createCertificateView(ProductSelectionViewHolderModel.ComplexProduct complexProduct, boolean isLoading) {
        EntryGsProductSelectionCertificateBinding inflate = EntryGsProductSelectionCertificateBinding.inflate(LayoutInflater.from(this.itemView.getContext()), null, false);
        Intrinsics.checkNotNull(inflate);
        ProductSelectionBindingUtilsKt.bind(inflate, complexProduct, isLoading);
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }
}
