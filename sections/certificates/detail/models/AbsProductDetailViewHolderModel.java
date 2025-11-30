package com.moneyfarm.sections.certificates.detail.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.certificates.detail.viewholder.ProductDetailViewHolderType;
import com.moneyfarm.ui.viewholder.AbsViewHolderModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AbsProductDetailViewHolderModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/models/AbsProductDetailViewHolderModel;", "Lcom/moneyfarm/ui/viewholder/AbsViewHolderModel;", "viewHolderState", "Lcom/moneyfarm/ui/viewholder/ViewHolderState;", "hash", "Ljava/util/UUID;", "viewHolderType", "Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType;", "<init>", "(Lcom/moneyfarm/ui/viewholder/ViewHolderState;Ljava/util/UUID;Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType;)V", "getHash", "()Ljava/util/UUID;", "getViewHolderType", "()Lcom/moneyfarm/sections/certificates/detail/viewholder/ProductDetailViewHolderType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AbsProductDetailViewHolderModel extends AbsViewHolderModel {
    public static final int $stable = 8;
    private final UUID hash;
    private final ProductDetailViewHolderType viewHolderType;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ AbsProductDetailViewHolderModel(ViewHolderState viewHolderState, UUID uuid, ProductDetailViewHolderType productDetailViewHolderType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewHolderState, uuid, productDetailViewHolderType);
        if ((i & 2) != 0) {
            uuid = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID(...)");
        }
    }

    public final UUID getHash() {
        return this.hash;
    }

    public final ProductDetailViewHolderType getViewHolderType() {
        return this.viewHolderType;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbsProductDetailViewHolderModel(ViewHolderState viewHolderState, UUID hash, ProductDetailViewHolderType viewHolderType) {
        super(viewHolderState, 0, r0);
        Intrinsics.checkNotNullParameter(viewHolderState, "viewHolderState");
        Intrinsics.checkNotNullParameter(hash, "hash");
        Intrinsics.checkNotNullParameter(viewHolderType, "viewHolderType");
        String uuid = hash.toString();
        Intrinsics.checkNotNullExpressionValue(uuid, "toString(...)");
        this.hash = hash;
        this.viewHolderType = viewHolderType;
    }
}
