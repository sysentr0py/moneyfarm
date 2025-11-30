package com.moneyfarm.domain.entities.user.taxRelief;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TaxReliefDocument.kt */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"isAccepted", "", "Lcom/moneyfarm/domain/entities/user/taxRelief/TaxReliefDocumentStatus;", "domain_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class TaxReliefDocumentKt {
    public static final boolean isAccepted(TaxReliefDocumentStatus taxReliefDocumentStatus) {
        Intrinsics.checkNotNullParameter(taxReliefDocumentStatus, "<this>");
        return taxReliefDocumentStatus == TaxReliefDocumentStatus.COMPLETED || taxReliefDocumentStatus == TaxReliefDocumentStatus.NOT_ELIGIBLE;
    }
}
