package com.moneyfarm.sections.certificates.selection.viewholder;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.ViewUtilsKt;
import com.moneyfarm.databinding.EntryGsProductSelectionCertificateBinding;
import com.moneyfarm.ds.components.models.Illustration;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionViewHolderModel;
import com.moneyfarm.ui.InfoMediumCard;
import io.supercharge.shimmerlayout.ShimmerLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductSelectionBindingUtils.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"bind", "", "Lcom/moneyfarm/databinding/EntryGsProductSelectionCertificateBinding;", "complexProduct", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct;", "isLoading", "", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSelectionBindingUtilsKt {
    public static final void bind(EntryGsProductSelectionCertificateBinding entryGsProductSelectionCertificateBinding, ProductSelectionViewHolderModel.ComplexProduct complexProduct, boolean z) {
        InfoMediumCard.Item item;
        InfoMediumCard.Item item2;
        Intrinsics.checkNotNullParameter(entryGsProductSelectionCertificateBinding, "<this>");
        ShimmerLayout certificateSkeletonWrapper = entryGsProductSelectionCertificateBinding.certificateSkeletonWrapper;
        Intrinsics.checkNotNullExpressionValue(certificateSkeletonWrapper, "certificateSkeletonWrapper");
        ViewUtilsKt.applyShimmerEffect(certificateSkeletonWrapper);
        CardView certificateSkeleton = entryGsProductSelectionCertificateBinding.certificateSkeleton;
        Intrinsics.checkNotNullExpressionValue(certificateSkeleton, "certificateSkeleton");
        certificateSkeleton.setVisibility(complexProduct == null && z ? 0 : 8);
        InfoMediumCard certificateItem = entryGsProductSelectionCertificateBinding.certificateItem;
        Intrinsics.checkNotNullExpressionValue(certificateItem, "certificateItem");
        certificateItem.setVisibility(complexProduct != null ? 0 : 8);
        if (complexProduct == null) {
            if (z) {
                entryGsProductSelectionCertificateBinding.certificateSkeletonWrapper.startShimmerAnimation();
                return;
            }
            return;
        }
        InfoMediumCard infoMediumCard = entryGsProductSelectionCertificateBinding.certificateItem;
        entryGsProductSelectionCertificateBinding.certificateSkeletonWrapper.stopShimmerAnimation();
        int m11292constructorimpl = Illustration.Drawable.m11292constructorimpl(R.drawable.ic_dot);
        infoMediumCard.setTags(complexProduct.getTags());
        infoMediumCard.setTitle(complexProduct.getName());
        infoMediumCard.setSubtitle(complexProduct.getSubtitle());
        InfoMediumCard.Item[] itemArr = new InfoMediumCard.Item[4];
        ProductSelectionViewHolderModel.ComplexProduct.ReturnsValue returnsValue = complexProduct.getReturnsValue();
        if (returnsValue != null) {
            String label = returnsValue.getLabel();
            final Function1<View, Unit> onClickInfo = returnsValue.getOnClickInfo();
            item = new InfoMediumCard.Item(Illustration.Drawable.m11291boximpl(m11292constructorimpl), 0, 0, label, new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionBindingUtilsKt$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function1.this.invoke(view);
                }
            }, 6, null);
        } else {
            item = null;
        }
        itemArr[0] = item;
        itemArr[1] = new InfoMediumCard.Item(Illustration.Drawable.m11291boximpl(m11292constructorimpl), 0, 0, complexProduct.getCapitalProtectionType().getLabel(), null, 22, null);
        String reserveDateText = complexProduct.getReserveDateText();
        itemArr[2] = reserveDateText != null ? new InfoMediumCard.Item(Illustration.Drawable.m11291boximpl(m11292constructorimpl), 0, 0, reserveDateText, null, 22, null) : null;
        ProductSelectionViewHolderModel.ComplexProduct.RedemptionTypeContent redemptionType = complexProduct.getRedemptionType();
        if (redemptionType != null) {
            String m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16777getProductSelectionGsCardRedemptionTypeJxLJQgU(), new MfSParam(MfSParam.Key.Type.INSTANCE, MfS.INSTANCE.m12700smithersCeaDx_A(redemptionType.m18452getTypeLabelJxLJQgU(), new MfSParam[0])));
            final Function1<View, Unit> onClickInfo2 = redemptionType.getOnClickInfo();
            item2 = new InfoMediumCard.Item(Illustration.Drawable.m11291boximpl(m11292constructorimpl), 0, 0, m12700smithersCeaDx_A, new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionBindingUtilsKt$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function1.this.invoke(view);
                }
            }, 6, null);
        } else {
            item2 = null;
        }
        itemArr[3] = item2;
        infoMediumCard.setItems(CollectionsKt.listOfNotNull((Object[]) itemArr));
        String m12700smithersCeaDx_A2 = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16760getProductSelectionGsCardCtaJxLJQgU(), new MfSParam[0]);
        final Function1<View, Unit> onClickDiscover = complexProduct.getOnClickDiscover();
        infoMediumCard.setCta(new InfoMediumCard.CallToAction.Primary(m12700smithersCeaDx_A2, false, onClickDiscover != null ? new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.selection.viewholder.ProductSelectionBindingUtilsKt$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function1.this.invoke(view);
            }
        } : null, 2, null));
    }
}
