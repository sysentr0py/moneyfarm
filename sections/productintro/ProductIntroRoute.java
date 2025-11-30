package com.moneyfarm.sections.productintro;

import android.os.Bundle;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleKt;
import com.moneyfarm.R;
import com.moneyfarm.navigation.routing.RouteById;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroRoute.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00062\u00020\u0001:\u0002\u0006\u0007B\u0013\b\u0004\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0001\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/productintro/ProductIntroRoute;", "Lcom/moneyfarm/navigation/routing/RouteById;", "id", "", "<init>", "(I)V", "Companion", "ProductIntroDetail", "Lcom/moneyfarm/sections/productintro/ProductIntroRoute$ProductIntroDetail;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class ProductIntroRoute extends RouteById {
    public static final int $stable = 0;
    public static final String PRODUCT_INTRO_TYPE = "productIntroType";

    public /* synthetic */ ProductIntroRoute(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    private ProductIntroRoute(int i) {
        super(i);
    }

    /* compiled from: ProductIntroRoute.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/productintro/ProductIntroRoute$ProductIntroDetail;", "Lcom/moneyfarm/sections/productintro/ProductIntroRoute;", "productIntroType", "Lcom/moneyfarm/sections/productintro/ProductIntroType;", "<init>", "(Lcom/moneyfarm/sections/productintro/ProductIntroType;)V", "getBundle", "Landroid/os/Bundle;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ProductIntroDetail extends ProductIntroRoute {
        public static final int $stable = 0;
        private final ProductIntroType productIntroType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProductIntroDetail(ProductIntroType productIntroType) {
            super(R.id.product_intro_detail, null);
            Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
            this.productIntroType = productIntroType;
        }

        @Override // com.moneyfarm.navigation.routing.RouteById
        public Bundle getBundle() {
            return BundleKt.bundleOf(TuplesKt.to("productIntroType", this.productIntroType));
        }
    }
}
